package eu.kanade.tachiyomi.extension.pt.ink

import android.webkit.CookieManager
import eu.kanade.tachiyomi.source.model.FilterList
import keiyoushi.annotation.Source
import keiyoushi.network.Fetch
import keiyoushi.network.addCookie
import keiyoushi.network.get
import keiyoushi.source.KeiSource
import keiyoushi.source.model.MangasPage
import keiyoushi.source.model.Page
import keiyoushi.source.model.SChapter
import keiyoushi.source.model.SManga
import keiyoushi.source.model.SMangaUpdate
import keiyoushi.utils.parseAs
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.intOrNull
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonPrimitive
import okhttp3.HttpUrl
import okhttp3.HttpUrl.Companion.toHttpUrl
import okhttp3.OkHttpClient

@Source
abstract class Ink : KeiSource() {
    override val imageFetch = Fetch.NONE

    private val universes = listOf("marvel", "dc", "starwars", "disney", "monica", "manga")

    private val universe: String?
        get() = when (name.substringAfterLast(' ').lowercase()) {
            "dc" -> "dc"
            "wars" -> "starwars"
            "disney" -> "disney"
            "mônica" -> "monica"
            "mangás" -> "manga"
            "tudo" -> null
            else -> "marvel"
        }

    override fun getHomeUrl(): String = siteUrl("arcos").toHttpUrl().newBuilder()
        .apply { universe?.let { addQueryParameter("universe", it) } }
        .build()
        .toString()

    override fun OkHttpClient.Builder.configureClient() = addCookie {
        CookieManager.getInstance().getCookie(baseUrl)
            ?.split("; ")
            ?.mapNotNull { cookie ->
                val separator = cookie.indexOf('=')
                if (separator <= 0) return@mapNotNull null
                cookie.substring(0, separator).trim() to cookie.substring(separator + 1).trim()
            }
            .orEmpty()
    }

    override suspend fun getPopularMangaList(page: Int): MangasPage = getArcList(page, "")

    override suspend fun getLatestMangaList(page: Int): MangasPage = getArcList(page, "")

    override suspend fun getSearchMangaList(page: Int, query: String, filters: FilterList): MangasPage = getArcList(page, query)

    private suspend fun getArcList(page: Int, query: String): MangasPage {
        val shelves = (universe?.let(::listOf) ?: universes).map { getShelfPage(page, query, it) }
        return MangasPage(shelves.flatMap { it.mangas }.distinctBy { it.url }, shelves.any { it.hasNextPage })
    }

    private suspend fun getShelfPage(page: Int, query: String, shelf: String): MangasPage {
        val limit = 60
        val offset = (page - 1).coerceAtLeast(0) * limit
        val url = apiUrl("arcs").newBuilder()
            .addQueryParameter("limit", limit.toString())
            .addQueryParameter("offset", offset.toString())
            .addQueryParameter("universe", shelf)
            .apply { if (query.isNotBlank()) addQueryParameter("q", query.trim()) }
            .build()

        val response = client.get(url, Fetch.XHR).parseAs<JsonObject>()
        val arcs = response["arcs"]?.jsonArray.orEmpty().mapNotNull { (it as? JsonObject)?.let(::toManga) }
        val total = response.int("total") ?: arcs.size
        val actualOffset = response.int("offset") ?: offset
        return MangasPage(arcs, hasNextPage = actualOffset + arcs.size < total)
    }

    override suspend fun getMangaByUrl(url: HttpUrl): SManga? {
        if (url.host != baseUrl.toHttpUrl().host || url.pathSegments.firstOrNull() != "arco") return null
        val key = url.pathSegments.getOrNull(1) ?: return null
        return getArc(key)?.let(::toManga)
    }

    override suspend fun getMangaUpdate(
        manga: SManga,
        chapters: List<SChapter>,
        fetchDetails: Boolean,
        fetchChapters: Boolean,
    ): SMangaUpdate {
        val details = getArc(manga.url)
            ?: throw Exception("Arco do Ink não encontrado. Atualize a fonte e tente novamente.")
        val updatedManga = toManga(details) ?: manga
        val comics = details["comics"]?.jsonArray ?: details["items"]?.jsonArray ?: JsonArray(emptyList())
        return SMangaUpdate(updatedManga, comics.mapNotNull { (it as? JsonObject)?.let(::toChapter) }.asReversed())
    }

    override suspend fun getPageList(chapter: SChapter): List<Page> {
        val id = chapter.url.substringAfterLast('/').substringBefore('?')
        val count = chapter.memo["pageCount"]?.jsonPrimitive?.intOrNull
            ?: throw Exception("Atualize a lista de HQs para carregar a quantidade de páginas.")
        if (count <= 0) throw Exception("O Ink não informou páginas para esta HQ.")

        return (0 until count).map { index ->
            Page(index, imageUrl = "$baseUrl/api/comics/$id/pages/$index?img=1")
        }
    }

    override fun getMangaUrl(manga: SManga): String = siteUrl("arco", manga.url)

    override fun getChapterUrl(chapter: SChapter): String = siteUrl("hq", chapter.url.substringAfterLast('/'))

    private suspend fun getArc(key: String): JsonObject? {
        val limit = 60
        var offset = 0
        var firstPage: JsonObject? = null
        val comics = mutableListOf<kotlinx.serialization.json.JsonElement>()
        val seenIds = mutableSetOf<String>()

        while (true) {
            val url = apiUrl("arcs", key).newBuilder()
                .addQueryParameter("limit", limit.toString())
                .addQueryParameter("offset", offset.toString())
                .apply { universe?.let { addQueryParameter("universe", it) } }
                .build()
            val details = try {
                client.get(url, Fetch.XHR).parseAs<JsonObject>()
            } catch (error: Exception) {
                if (firstPage == null) return null
                throw Exception("Falha ao carregar a próxima página de HQs do Ink.", error)
            }
            if (firstPage == null) firstPage = details

            val items = details["comics"]?.jsonArray ?: details["items"]?.jsonArray ?: JsonArray(emptyList())
            val newItems = items.filter { item ->
                val id = (item as? JsonObject)?.string("id")
                id == null || seenIds.add(id)
            }
            comics += newItems

            val total = details.int("count")
            if (total != null && comics.size >= total) break
            if (newItems.isEmpty() && total != null) {
                throw Exception("A paginação do Ink repetiu resultados antes de carregar todas as HQs.")
            }
            if (items.size < limit) {
                if (total != null && comics.size < total) {
                    throw Exception("O Ink informou $total HQs, mas só retornou ${comics.size}. Atualize novamente mais tarde.")
                }
                break
            }
            offset += items.size
        }

        val result = firstPage ?: return null
        val itemsKey = if (result["comics"] != null) "comics" else "items"
        return buildJsonObject {
            result.forEach { (name, value) ->
                if (name == itemsKey) put(name, JsonArray(comics)) else put(name, value)
            }
            if (result[itemsKey] == null) put(itemsKey, JsonArray(comics))
        }
    }

    private fun toManga(value: JsonObject): SManga? {
        val key = value.string("key") ?: return null
        val label = value.string("label") ?: key.substringAfterLast("::")
        val collection = value.string("collectionKey").orEmpty()
        val displayName = if (collection.isBlank() || collection == label) label else "$collection — $label"
        val year = value.int("year")
        val sampleId = value.string("sampleId")

        val description = buildString {
            append("Arco: ").append(label)
            if (collection.isNotBlank() && collection != label) append("\nSérie: ").append(collection)
            year?.let { append("\nAno: ").append(it) }
            value.int("count")?.let { append("\nHQs: ").append(it) }
        }
        return SManga(
            url = key,
            title = if (year != null) "$displayName ($year)" else displayName,
            thumbnailUrl = sampleId?.let { "$baseUrl/api/comics/$it/cover?w=240" },
            description = description,
        )
    }

    private fun toChapter(value: JsonObject): SChapter? {
        val id = value.string("id") ?: return null
        val pageCount = value.int("pageCount") ?: 0
        val issueNumber = value.string("issueLabel")?.removePrefix("#")?.toFloatOrNull()
        return SChapter(
            url = id,
            name = value.string("title") ?: "HQ $id",
            number = issueNumber?.toDouble() ?: Double.NaN,
            memo = buildJsonObject { put("pageCount", JsonPrimitive(pageCount)) },
        )
    }

    private fun siteUrl(vararg segments: String): String = segments.fold(baseUrl.toHttpUrl().newBuilder()) { builder, segment -> builder.addPathSegment(segment) }
        .build()
        .toString()

    private fun apiUrl(vararg segments: String): HttpUrl = (listOf("api") + segments).fold(baseUrl.toHttpUrl().newBuilder()) { builder, segment -> builder.addPathSegment(segment) }
        .build()

    private fun JsonObject.string(name: String): String? = this[name]?.jsonPrimitive?.contentOrNull

    private fun JsonObject.int(name: String): Int? = this[name]?.jsonPrimitive?.intOrNull
}

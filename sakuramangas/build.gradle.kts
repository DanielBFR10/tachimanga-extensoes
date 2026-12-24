import io.github.keiyoushi.gradle.api.ContentWarning

plugins {
    alias(kei.plugins.extension)
}

keiyoushi {
    name = "Sakura Mangás"
    versionCode = 0
    contentWarning = ContentWarning.NSFW

    source {
        name = "Sakura Mangás (experimental)"
        lang = "pt-BR"
        baseUrl = "https://sakuramangas.org"
    }

    deeplink {
        host("sakuramangas.org")
        host("www.sakuramangas.org")
        path("/obras/..*")
    }
}

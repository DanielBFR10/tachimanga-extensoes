import io.github.keiyoushi.gradle.api.ContentWarning

plugins {
    alias(kei.plugins.extension)
}

keiyoushi {
    name = "Ink"
    versionCode = 7
    contentWarning = ContentWarning.MIXED

    source {
        name = "Ink — Marvel"
        lang = "pt-BR"
        baseUrl = "https://www.ink.app.br"
    }

    source {
        name = "Ink — DC"
        lang = "pt-BR"
        baseUrl = "https://www.ink.app.br"
    }

    source {
        name = "Ink — Star Wars"
        lang = "pt-BR"
        baseUrl = "https://www.ink.app.br"
    }

    source {
        name = "Ink — Disney"
        lang = "pt-BR"
        baseUrl = "https://www.ink.app.br"
    }

    source {
        name = "Ink — Turma da Mônica"
        lang = "pt-BR"
        baseUrl = "https://www.ink.app.br"
    }

    source {
        name = "Ink — Mangás"
        lang = "pt-BR"
        baseUrl = "https://www.ink.app.br"
    }

    source {
        name = "Ink — Tudo"
        lang = "pt-BR"
        baseUrl = "https://www.ink.app.br"
    }

    deeplink {
        path("/arco/.*")
        path("/hq/.*")
    }
}

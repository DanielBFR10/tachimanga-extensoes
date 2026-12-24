# Auditoria técnica da extensão Ink

A versão 1.6.3 foi compilada com sucesso. O código define seis fontes, pagina arcos e capítulos em lotes de 60 e verifica falhas e diferenças entre quantidade declarada e recebida. A sessão de autenticação vem do WebView do TachiManga.

A auditoria das estantes contou 2.587 arcos e 46.821 posições de HQ nos arcos, somadas entre coleções; esses números podem repetir HQs e não representam IDs únicos. A loja exibe 71 pacotes, não listados pela extensão v1.6.3. A API da conta foi inspecionada em páginas por arco; a listagem individual completa dos capítulos não foi reconciliada para todos os 2.587 arcos.

Pontos técnicos ainda conhecidos: “popular” e “recente” compartilham a mesma ordenação; não há filtros avançados; o mapeamento de universo depende do nome exato da fonte.


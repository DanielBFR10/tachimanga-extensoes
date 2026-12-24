# Auditoria técnica — Sakura Mangás

## Observado no Edge

Em `/obras/?ordem=3`, a lista de mais lidas mostrou 30 títulos e um botão **Carregar Mais**. A ficha de `/obras/one-piece/` mostrou metadados e dez capítulos iniciais, com outro botão para carregar os demais. O capítulo `/obras/one-piece/1202/` abriu no leitor do site.

O HTML inicial do capítulo não contém as imagens. Elas são carregadas pelo código do leitor, que inclui proteção contra inspeção automatizada e uma verificação própria. Assim, extrair somente as tags `img` do HTML não produz uma lista confiável de páginas.

## O que a extensão cobre

- Navegação paginada do catálogo, pesquisa por texto e abertura de links de obra.
- Ficha da obra e expansão da lista de capítulos.
- Leitura de capítulos cujas imagens ainda são entregues como arquivos de imagem comuns.

## Limites que precisam de teste

- Os capítulos novos em `.bin` criptografado continuam sem leitura, como também registra o [rascunho original](https://github.com/keiyoushi/extensions-source/pull/20918).
- A compilação não comprova execução no TachiManga do iPhone. A fonte usa recursos de WebView e precisa de teste no aplicativo.
- Não foi possível enumerar todo o catálogo nem confirmar todos os capítulos em um telefone. A contagem mostrada nas fichas pode mudar.
- O acesso pode parar por Cloudflare ou pelo limite temporário do próprio site.

Nenhum cookie, login, página de quadrinho ou arquivo salvo do navegador faz parte deste projeto.

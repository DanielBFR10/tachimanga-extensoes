# Auditoria técnica — Sakura Mangás

## Observado no Edge

Em `/obras/?ordem=3`, a lista de mais lidas mostrou 30 títulos e um botão **Carregar Mais**. A ficha de `/obras/one-piece/` mostrou metadados e dez capítulos iniciais, com outro botão para carregar os demais. O capítulo `/obras/one-piece/1202/` abriu no leitor do site.

O HTML inicial do capítulo não contém as imagens. Elas são carregadas pelo código do leitor, que inclui proteção contra inspeção automatizada e uma verificação própria. Assim, extrair somente as tags `img` do HTML não produz uma lista confiável de páginas.

## Inspeção do leitor com REA e Edge

O código `capitulo.v707w.core.js` do leitor tem aproximadamente 1,3 MB e usa ofuscação. A análise estática com [REA](https://github.com/morluto/rea) (`rea-agents` 7.2.0, modo `structure-only`) chegou à fase de interpretação estática, mas excedeu o limite de 30 segundos. A ferramenta classificou a cobertura como parcial; não revelou uma rota reutilizável para as páginas.

No Edge, a leitura do capítulo 24 de *Hikaeme ni Itte mo, Kore wa Ai* carregou. A aba Rede mostrou chamadas `POST` para `__xtron__capitulos__info.php` e `__xtron__capitulos__read.php`, iniciadas pelo script do capítulo. A primeira forneceu metadados como título da obra e número do capítulo. As chamadas enviaram valores de verificação ligados à sessão e ao navegador, incluindo prova, desafio e assinaturas. O leitor depois requisitou páginas numeradas como `001.bin`, `002.bin` etc. Esses arquivos não são imagens comuns. Também havia verificações do Cloudflare. Nenhum CAPTCHA apareceu durante esta inspeção.

Esses dados explicam a falha dos capítulos `.bin` na extensão atual. Capturar o endereço desses arquivos não basta para reproduzir a leitura fora do leitor do site. Os valores observados são temporários e não foram copiados para o projeto. Não há evidência de que um algoritmo ou token estático possa substituí-los.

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


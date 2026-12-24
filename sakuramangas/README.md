# Sakura Mangás para TachiManga — experimental

Fonte em desenvolvimento para `https://sakuramangas.org`. O catálogo, a pesquisa e as fichas usam a página do próprio site em WebView. O leitor de capítulos antigos usa os pedidos de imagem gerados pelo leitor oficial.

## Estado

- Compilação do JAR e do APK: verificada localmente.
- Funcionamento no TachiManga do iPhone: ainda não verificado em um aparelho.
- Capítulos recentes servidos pelo site como arquivos `.bin` criptografados: não suportados por esta versão. A extensão mostra um erro em vez de uma página vazia.
- O site pode exigir verificação humana ou limitar temporariamente o acesso após muitas consultas.

O JAR é o arquivo destinado ao TachiManga no iPhone. O APK é destinado a aplicativos Android. Esta fonte não foi adicionada ao índice principal de extensões enquanto não houver teste no iPhone.

## Origem e mudanças

Baseado no [rascunho público de Starmania](https://github.com/keiyoushi/extensions-source/pull/20918), publicado sob a licença Apache-2.0 do projeto Keiyoushi. Esta cópia adapta o código à API atual `KeiSource`, remove a dependência do Cronet e adiciona paginação ao catálogo.

O projeto completo está no diretório `src/pt/sakuramangas` da árvore de compilação. O arquivo `AUDITORIA.md` registra o que foi observado e o que ainda precisa ser comprovado.

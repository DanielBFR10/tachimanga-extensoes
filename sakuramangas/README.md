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

## Teste no iPhone

1. Baixe o [JAR experimental v1.6.0 — download direto](https://raw.githubusercontent.com/DanielBFR10/tachimanga-extensoes/b8439ea87a65a2435089ba8493d8ca1a5fa8311f/sakuramangas/tachiyomi-pt.sakuramangas-v1.6.0.jar) pelo link direto. Esse endereço está fixado em um commit e não contém token temporário; permanece disponível enquanto o repositório e o arquivo continuarem acessíveis.
2. No TachiManga, abra **Browser → Extensions** e use a opção de adicionar extensão por arquivo. Escolha o `.jar` salvo no app Arquivos.
3. Abra **Sakura Mangás (experimental)** e confira catálogo, pesquisa, lista completa de capítulos e um capítulo antigo. Um capítulo recente em `.bin` deve mostrar a mensagem de não suportado.
4. Se o iPhone mostrar o JAR como ZIP no app Arquivos, preserve o nome com final `.jar` e importe o arquivo dentro do TachiManga; o JAR é um contêiner ZIP e não precisa ser descompactado.

O download público foi conferido e seu hash corresponde ao artefato compilado.

SHA-256 do JAR publicado: `CC0C78B7E1CA3C7686DADA55E5FFFA5F43E4C3A4C243B8A4C421177118183A4E`.

A checagem sintática dos scripts e a compilação de release passaram. O lint do Android não concluiu porque dependências do Google não estavam disponíveis na rede deste ambiente. Isso não substitui um teste no iPhone.

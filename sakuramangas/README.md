# Sakura Mangás para TachiManga — experimental

Fonte em desenvolvimento para `https://sakuramangas.org`. O catálogo, a pesquisa e as fichas usam a página do próprio site em WebView. O leitor de capítulos antigos usa os pedidos de imagem gerados pelo leitor oficial.

## Estado

- JAR e APK v1.6.6: compilados localmente; `lintRelease` passou com zero erros e sete avisos preexistentes.
- Funcionamento no TachiManga do iPhone: ainda não verificado em um aparelho.
- Capítulos recentes servidos pelo site como arquivos `.bin` criptografados: não suportados por esta versão. A extensão mostra um erro em vez de uma página vazia.
- O site pode exigir verificação humana ou limitar temporariamente o acesso após muitas consultas.

O JAR é o arquivo destinado ao TachiManga no iPhone. O APK é destinado a aplicativos Android. A loja fixa da Sakura já está disponível; o teste no TachiManga do iPhone ainda precisa ser confirmado.

## Origem e mudanças

Baseado no [rascunho público de Starmania](https://github.com/keiyoushi/extensions-source/pull/20918), publicado sob a licença Apache-2.0 do projeto Keiyoushi. Esta cópia adapta o código à API atual `KeiSource`, remove a dependência do Cronet e adiciona paginação ao catálogo.

O projeto completo está no diretório `src/pt/sakuramangas` da árvore de compilação. O arquivo `AUDITORIA.md` registra o que foi observado e o que ainda precisa ser comprovado.

## Teste no iPhone

1. Baixe o [JAR experimental v1.6.6 — download direto](https://github.com/DanielBFR10/tachimanga-extensoes/releases/download/sakuramangas-v1.6.6/tachiyomi-pt.sakuramangas-v1.6.6.jar) pelo link direto. O endereço fica fixado no commit que adicionou o JAR.
2. No TachiManga, abra **Browser → Extensions** e use a opção de adicionar extensão por arquivo. Escolha o `.jar` salvo no app Arquivos.
3. Abra **Sakura Mangás (experimental)** e confira catálogo, pesquisa, lista completa de capítulos e um capítulo antigo. Um capítulo recente em `.bin` deve mostrar a mensagem de não suportado.
4. Se o iPhone mostrar o JAR como ZIP no app Arquivos, preserve o nome com final `.jar` e importe o arquivo dentro do TachiManga; o JAR é um contêiner ZIP e não precisa ser descompactado.

O download público foi conferido e seu hash corresponde ao artefato compilado.

SHA-256 do JAR v1.6.6: `081CB8E2F942A014E14A2B3EB1FCFBE683D0C9C81BF7F894AC95F22365892DB6`.

A compilação de release e o lint passaram. A correção da lista de capítulos ainda precisa de confirmação no TachiManga do iPhone.

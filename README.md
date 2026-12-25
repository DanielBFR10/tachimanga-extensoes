# Extensões para Tachimanga
## Links fixos para o Tachimanga

Em **Extension stores → + → By URL**, cole o endereço da loja desejada:

- **Ink:** `https://raw.githubusercontent.com/DanielBFR10/tachimanga-extensoes/refs/heads/main/lojas/ink/index.pb`
- **Jon Domingues:** `https://raw.githubusercontent.com/DanielBFR10/tachimanga-extensoes/refs/heads/main/lojas/jondomingues/index.pb`
- **Sakura Mangás:** `https://raw.githubusercontent.com/DanielBFR10/tachimanga-extensoes/refs/heads/main/lojas/sakuramangas/index.pb`

Cadastre uma vez. As novas versões são publicadas nesses mesmos endereços; não use o link da GitHub Release no app. Se já usa a loja unificada, pode mantê-la em vez de cadastrar as lojas individualmente.

## Índices legados

Adicione os índices pela tela de repositórios de extensões:
- [Jon Domingues](https://raw.githubusercontent.com/DanielBFR10/tachimanga-extensoes/main/jondomingues/index.pb)
- [Ink](https://raw.githubusercontent.com/DanielBFR10/tachimanga-extensoes/main/ink/index.pb)

Os índices são separados para manter o certificado original de cada extensão.

## Loja unificada (iOS)

https://raw.githubusercontent.com/DanielBFR10/tachimanga-extensoes/main/index.pb

A loja unificada usa um certificado diferente dos indices individuais.

## Verificação pós-publicação

Após criar a GitHub Release e enviar o índice, execute: `python verificar-publicacao.py Ink 1.6.8`. Use a versão recém-publicada. A publicação só deve ser anunciada como disponível no app depois que o link fixo servir a versão e o JAR corresponder ao artefato publicado. Não trocar a URL para contornar cache.

## Como atualizar os índices separados

- [Ink](https://raw.githubusercontent.com/DanielBFR10/tachimanga-extensoes/refs/heads/main/lojas/ink/index.pb)
- [Jon Domingues](https://raw.githubusercontent.com/DanielBFR10/tachimanga-extensoes/refs/heads/main/lojas/jondomingues/index.pb)

Essas lojas usam os mesmos pacotes e a mesma assinatura da loja unificada.
Os links anteriores continuam disponiveis. Depois de atualizar o indice unificado,
rode `python separar-lojas.py` e publique os dois indices derivados no mesmo commit.

## Sakura Mangás (experimental)

- [Projeto, auditoria e instruções](sakuramangas/README.md)
- [Baixar JAR experimental v1.6.6 para TachiManga](https://github.com/DanielBFR10/tachimanga-extensoes/releases/download/sakuramangas-v1.6.6/tachiyomi-pt.sakuramangas-v1.6.6.jar)

A loja fixa da Sakura está disponível. O teste no iPhone ainda precisa ser confirmado, e capítulos recentes criptografados não são lidos.

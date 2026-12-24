# Extensões para Tachimanga
Adicione os índices pela tela de repositórios de extensões:
- [Jon Domingues](https://raw.githubusercontent.com/DanielBFR10/tachimanga-extensoes/main/jondomingues/index.pb)
- [Ink](https://raw.githubusercontent.com/DanielBFR10/tachimanga-extensoes/main/ink/index.pb)

Os índices são separados para manter o certificado original de cada extensão.

## Loja unificada (iOS)

https://raw.githubusercontent.com/DanielBFR10/tachimanga-extensoes/main/index.pb

A loja unificada usa um certificado diferente dos indices individuais.

## Verificação pós-publicação

Após criar a GitHub Release e enviar o índice, execute: `python verificar-publicacao.py Ink 1.6.8`. Use a versão recém-publicada. A publicação só deve ser anunciada como disponível no app depois que o link fixo servir a versão e o JAR corresponder ao artefato publicado. Não trocar a URL para contornar cache.

## Lojas individuais com as versoes atuais

- [Ink](https://raw.githubusercontent.com/DanielBFR10/tachimanga-extensoes/refs/heads/main/lojas/ink/index.pb)
- [Jon Domingues](https://raw.githubusercontent.com/DanielBFR10/tachimanga-extensoes/refs/heads/main/lojas/jondomingues/index.pb)

Essas lojas usam os mesmos pacotes e a mesma assinatura da loja unificada.
Os links anteriores continuam disponiveis. Depois de atualizar o indice unificado,
rode `python separar-lojas.py` e publique os dois indices derivados no mesmo commit.

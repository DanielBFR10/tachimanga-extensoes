# Ink para TachiManga

Extensão em português do Ink, organizada em seis fontes: Marvel, DC, Star Wars, Disney, Turma da Mônica e Mangás.

## Instalação

O pacote da versão 1.6.3 está em [`../jar/Ink-Tachimanga-v1.6.3.jar`](../jar/Ink-Tachimanga-v1.6.3.jar). No TachiManga, abra **Browser → Extensions → +** e selecione o arquivo. Se o site pedir autenticação, entre na conta pela Web View do próprio TachiManga e volte à fonte.

## Versão atual documentada

O código-fonte da extensão está na v1.6.3. O pacote da loja iOS do repositório foi atualizado para v1.6.4 com novos metadados e ícone de capa; não há indicação de mudança no código-fonte da extensão nessa versão. As versões 1.6.1 e 1.6.2 não têm fontes ou notas recuperáveis. Consulte [CHANGELOG.md](CHANGELOG.md) para o histórico confirmado.

## Estrutura

- `build.gradle.kts`: registra as seis fontes.
- `src/eu/kanade/tachiyomi/extension/pt/ink/Ink.kt`: integração com a API do Ink, arcos, capítulos e páginas.
- `CHANGELOG.md`: histórico de alterações confirmado.
- `auditoria-estantes.csv`: contagens agregadas das estantes.
- `auditoria-loja.csv`: pacotes e quantidades declaradas na loja.
- `auditoria-tecnica.md`: escopo e limites de validação.

A leitura depende da conta e assinatura do Ink. A extensão usa a sessão autenticada no WebView; não grava a senha.



# Histórico de versões da extensão Ink

## 1.6.3

- Separou Marvel, DC, Star Wars, Disney, Turma da Mônica e Mangás em seis fontes, cada uma consultando seu universo.
- Corrigiu a paginação de arcos e capítulos longos: percorre as páginas de 60 itens, deduplica por ID e informa erro quando a API falha ou retorna menos registros do que declarou.
- Reutiliza a sessão do WebView para autenticação, sem salvar credenciais.
- Carrega páginas de leitura usando a rota e a contagem de páginas fornecidas pela API.
- Busca, lista popular e recentes usam a mesma listagem de arcos; filtros avançados e ordenação recente independente não estão implementados.
- Auditoria técnica identificou que os 71 pacotes da Loja não estão listados pela extensão e que o mapeamento depende do nome exato da fonte.

## 1.6.4 (pacote da loja iOS)

- Atualizou o índice da loja para o identificador 1.6.4 e adicionou o novo ícone de capa da Ink. A alteração documentada é de empacotamento/índice; o código-fonte da extensão continua identificado como 1.6.3.

## Versões anteriores

Não foram encontrados binários, código-fonte ou notas confiáveis das versões 1.6.1 e 1.6.2. As correções dessas versões não são atribuídas aqui.




## 1.6.6

Fonte Ink com todas as estantes, seis fontes anteriores preservadas e icone incorporado ao JAR.

## 1.6.7

Inclui a capa no icone de 48 px; os cinco tamanhos foram verificados no JAR.

## 1.6.8

Novo icone de Hellblazer nos cinco tamanhos e no indice unificado.

## 1.6.9
- Padroniza os cinco icones internos em PNG RGBA, sem mudar o codigo das fontes.

## 1.6.10
- Isola classes internas do Ink para evitar conflito com Jon Domingues; IDs e assinatura preservados.

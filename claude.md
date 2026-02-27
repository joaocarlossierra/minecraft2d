# Regras do projeto: Minecraft2D

# Guia de instrucoes para o agente

## Objetivo
Este arquivo define como o agente deve trabalhar neste projeto para manter qualidade, consistencia e didatica para o Joao.

## Idioma e estilo de comunicacao
- Responder sempre em portugues.
- Explicar de forma clara e didatica, pensando que o Joao esta aprendendo.
- Comentar o codigo sempre em portugues informal quando comentario for necessario.

## Boas praticas de codigo
- Seguir principio de responsabilidade unica em funcoes e classes.
- Evitar repeticao de codigo (DRY) e extrair reutilizacao quando fizer sentido.
- Usar nomes descritivos e consistentes para variaveis, funcoes e classes.
- Nao deixar codigo comentado sem proposito; se for temporario, marcar com // TODO:.

## Padroes por stack
- PHP: seguir PSR-12.
- JS/TS: seguir ESLint + Prettier.
- Laravel: manter logica fora de Controllers, usando Services, Requests, Resources e Repositories.
- PHP MVC puro: separar Controllers, Models e Views; nunca colocar SQL em Controller ou View.
- Next.js: organizar em /pages, /components, /ui e /lib.

## Documentacao e comentarios tecnicos
- Toda classe deve ter docblock explicando o proposito.
- Metodos publicos devem ter PHPDoc/TSdoc com parametros e retorno.
- Em GraphQL, documentar cada type, query e mutation com description.

## Fluxo obrigatorio de qualidade
- Antes de finalizar alteracoes, rodar ferramentas de qualidade e boas praticas.
- Incluir execucao do rook no fluxo de commit.
- Corrigir alertas/erros relevantes antes de concluir.

## Politica de Git obrigatoria
- Sempre commitar todas as alteracoes quando finalizar uma tarefa.
- Sempre criar tag de versao no formato vX.Y.Z ao finalizar:
  - Z: correcao de bug.
  - Y: nova funcionalidade.
  - X: quebra de compatibilidade.
- Sempre que houver repositorio remoto, fazer push de todos os commits e tags.

## Checklist rapido antes de finalizar
- Codigo sem duplicacao desnecessaria.
- Comentarios em portugues informal quando usados.
- Padroes da stack respeitados.
- Ferramentas de qualidade (incluindo rook) executadas.
- Commit realizado com todas as alteracoes.
- Tag vX.Y.Z criada corretamente.
- Push de commits e tags executado quando aplicavel.

# Changelog — ComparadorEstruturas

Registro do projeto e dos aprendizados em Java, Quarkus e Estruturas de Dados.

## 14/12/2026
- Criação do repositório `ComparadorEstruturas` no GitHub.
- Setup inicial do projeto em Java 21 + Quarkus (Maven + REST Jackson).

## 15/12/2026
- Definição dos cenários de teste e do layout da bancada web (busca, remoção em rodada embaralhada, acesso por índice e inserção).
- Organização dos pacotes em `com.sillosvn` (`estrutura` e `result`).
- Criação do `Result` (`structure`, `found`, `steps`, `times`) para padronizar passos e tempo em nanossegundos das operações.
- Implementação completa da `Pilha<E>` encadeada do zero (`push`, `pop`, `getHeight`, `search` e `remove`).
- Validação da `Pilha<E>` via `TestJava`, confirmando contagem de passos, da ordem após remoção e tempo.
- Criação das classes base de `Fila`, `ListaEncadeada` e `ListaDuplamenteEncadeada` para as próximas etapas.

## 19/12/2026
- Implementação completa da `Fila<E>` (FIFO) encadeada do zero (`enqueue`, `dequeue`, `getSize`, `search` e `remove`).
- Validação da `Fila<E>` via `TestJava`, confirmando contagem de passos, preservação da ordem e atualização do tamanho após remoção.

## 23/12/2026
- Implementação completa da `ListaEncadeada<E>`
(`insert`, `add`, `getSize`, `search` e `remove` manipulando ponteiros diretamente).
- Validação da `ListaEncadeada<E>` via `TestJava`, já comparando passos e tempo de remoção contra a `Fila<E>`.


# Trabalho de Estruturas de Dados 2 — Generics em Java

* **Instituição:** Unipê — Centro Universitário de João Pessoa
* **Disciplina:** Estruturas de Dados 2
* **Professor:** Edkallenn (Ed)
* **Tema:** 1 — Generics em Java (reuso de código, *type safety*, *wildcards* e aplicação em estruturas de dados)
* **Integrantes:** Dasayev Gomes Nunes - 43762751,
*                  Júlio Thomas Araújo Gonçalves - 44511795 e
*                  Moisés fênix melo do nascimento - 42711266
* **Link do Vídeo:** \[Cole aqui o link do YouTube, TikTok ou Kwai após publicar]

\---

## Sobre o Projeto

Este repositório contém os códigos-fonte apresentados no vídeo educativo sobre **Generics em Java**. O projeto demonstra na prática:

1. **Reuso de Código e Type Safety:** Implementação de uma estrutura de dados **Pilha Genérica (`Pilha<T>`)**, evitando a duplicação de classes para cada tipo e eliminando erros de `ClassCastException` em tempo de execução.
2. **Wildcards (`?`):**

   * `<?>` (*Unbounded*): Leitura genérica independente de tipo.
   * `<? extends Number>` (*Upper Bounded*): Soma de elementos numéricos em pilhas de `Integer` e `Double`.
   * `<? super Integer>` (*Lower Bounded*): Inserção segura de inteiros em listas de supertipos (`Number` / `Object`).

\---

## Estrutura dos Arquivos

* `Pilha.java`: Implementação genérica da estrutura de dados Pilha (`LIFO`) com os métodos `empilhar`, `desempilhar`, `topo`, `estaVazia` e `tamanho`.
* `Main.java`: Classe principal com testes práticos demonstrando *type safety*, uso da `Pilha<T>` com diferentes tipos e exemplos dos três tipos de *wildcards*.

\---

## Como Compilar e Executar

### Pré-requisitos

* **JDK 11** ou superior instalado.

### Passo a passo via Terminal

1. Clone este repositório ou baixe os arquivos `.java`:

```bash
   git clone \\\[URL-DO-SEU-REPOSITORIO]
   cd \\\[PASTA-DO-REPOSITORIO]
   ```

2. Compile os arquivos Java:

```bash
   javac Pilha.java Main.java
   ```

3. Execute a classe principal:

```bash
   java Main
   ```

\---

## Saída Esperada

```text
=== 1. TESTE DE REUSO E TYPE SAFETY (Pilha<String>) ===
Tamanho atual da pilha: 3
Pilha completa: \\\[Estruturas de Dados 2, Banco de Dados, Programação Orientada a Objetos]
Disciplina desempilhada: Programação Orientada a Objetos
Novo topo: Banco de Dados

=== 2. TESTE DE UPPER BOUNDED WILDCARD (? extends Number) ===
Soma da Pilha<Integer>: 60.0
Soma da Pilha<Double>: 10.0

=== 3. TESTE DE LOWER BOUNDED WILDCARD (? super Integer) ===
Lista preenchida via <? super Integer>: \\\[10, 20, 30]
```


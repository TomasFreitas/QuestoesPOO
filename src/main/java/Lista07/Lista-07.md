# Lista 07 — Questões teóricas

## Questão 1 — Hierarquia das exceções em Java

No topo de tudo fica a classe `Throwable`, de onde saem dois ramos principais: `Exception` e `Error`.
- `Throwable`: É a superclasse de qualquer coisa que possa ser lançada ou capturada como erro/exceção em Java.
- `Error`: Representa problemas graves da JVM ou do ambiente (tipo `OutOfMemoryError` ou `StackOverflowError`). Normalmente o código não deve tentar tratar isso no `catch`, porque o sistema está em um estado crítico.
- `Exception`: São condições excepcionais que a aplicação pode tratar. As que não herdam de `RuntimeException` são *checked exceptions* (o compilador obriga a tratar ou declarar `throws`).
- `RuntimeException`: É uma subclasse de `Exception` para erros que acontecem em tempo de execução (ex: `NullPointerException`, `ArrayIndexOutOfBoundsException`, `ArithmeticException`). São *unchecked exceptions*, então o compilador não exige `try/catch` obrigatório.

## Questão 2 — try-with-resources

É um `try` onde você declara recursos dentro de parênteses, e o Java fecha eles automaticamente no final do bloco (mesmo que dê exceção), sem precisar ficar escrevendo `close()` dentro de um `finally`.
Deve ser usado sempre que você abrir algo que ocupa recurso externo (arquivos, streams, conexões de banco, scanners, etc.).
As interfaces compatíveis são `AutoCloseable` (adicionada no Java 7) e `Closeable` (que estende `AutoCloseable`).

## Questão 3 — Multi-catch (Java 7)

Permite capturar mais de um tipo de exceção no mesmo bloco `catch`, separando por barra vertical `|` (ex: `catch (IOException | SQLException e)`). Evita repetir blocos iguais de tratamento.
O principal cuidado é que a variável da exceção (como `e`) passa a ser implicitamente `final`, então você não pode reatribuir outro valor a ela dentro do `catch`. Além disso, os tipos listados não podem ter relação de herança entre si (por exemplo, não dá para colocar `Exception | IOException`, senão o compilador reclama).

## Questões práticas

| Questão | Implementação |
|---------|---------------|
| Acesso a array com tratamento de índice inválido | [`AcessoArray.java`](AcessoArray.java) |
| Exceção personalizada `IdadeInvalidaException` | [`ValidadorIdade.java`](ValidadorIdade.java) |
| Encadeamento de exceções com `getCause()` | [`EncadeamentoExcecao.java`](EncadeamentoExcecao.java) |

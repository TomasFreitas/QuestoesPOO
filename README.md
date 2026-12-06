# Questões de POO

Resoluções das listas da disciplina de Programação Orientada a Objetos.

| Lista | Conteúdo |
|-------|----------|
| [Lista 01](src/main/java/Lista01) | Entrada/saída, condicionais, laços, vetores. Questões teóricas em [`Lista-01.md`](src/main/java/Lista01/Lista-01.md). |
| [Lista 02](src/main/java/Lista02) | Classes, encapsulamento, abstração. Questões teóricas em [`Lista-02.md`](src/main/java/Lista02/Lista-02.md). |
| [Lista 04](src/main/java/Lista04) | Herança, classes abstratas, polimorfismo. Questões teóricas em [`Lista-04.md`](src/main/java/Lista04/Lista-04.md). |
| [Lista 05](src/main/java/Lista05) | Interfaces, métodos default/static, lambdas. Questões teóricas em [`Lista-05.md`](src/main/java/Lista05/Lista-05.md). |
| [Lista 06](src/main/java/Lista06) | Collections Framework e Streams. Questões teóricas em [`Lista-06.md`](src/main/java/Lista06/Lista-06.md). |
| [Lista 07](src/main/java/Lista07) | Exceções: hierarquia, exceções personalizadas, encadeamento. Questões teóricas em [`Lista-07.md`](src/main/java/Lista07/Lista-07.md). |
| [util](src/main/java/util) | [`Entrada`](src/main/java/util/Entrada.java): leitura de teclado com validação, usada pelas listas 01 e 02. |

## Como executar

```bash
# Lista 01 (menu com as questões 1 a 4)
mvn -q compile exec:java -Dexec.mainClass=Lista01.Main

# Lista 02 (conta corrente e produto)
mvn -q compile exec:java -Dexec.mainClass=Lista02.Main

# Lista 04 (questões 4 e 5)
mvn -q compile exec:java -Dexec.mainClass=Lista04.MainPagamento
mvn -q compile exec:java -Dexec.mainClass=Lista04.MainCombate

# Lista 05 (interfaces e lambdas)
mvn -q compile exec:java -Dexec.mainClass=Lista05.ProcessaDocumentos
mvn -q compile exec:java -Dexec.mainClass=Lista05.Smartphone
mvn -q compile exec:java -Dexec.mainClass=Lista05.TesteOperacao

# Lista 06 (collections e streams)
mvn -q compile exec:java -Dexec.mainClass=Lista06.GerenciadorUsuarios
mvn -q compile exec:java -Dexec.mainClass=Lista06.SimuladorNavegador
mvn -q compile exec:java -Dexec.mainClass=Lista06.ExerciciosStream

# Lista 07 (exceções)
mvn -q compile exec:java -Dexec.mainClass=Lista07.AcessoArray
mvn -q compile exec:java -Dexec.mainClass=Lista07.ValidadorIdade
mvn -q compile exec:java -Dexec.mainClass=Lista07.EncadeamentoExcecao
```

Sem Maven:

```bash
javac -encoding UTF-8 -d target/classes $(find src/main/java -name '*.java')
java -cp target/classes Lista01.Main
```

Projeto compila com `--release 21`.

> **Separador decimal:** `Scanner.nextDouble()` segue o locale do sistema. Em
> `pt_BR` digite `349,90` (vírgula); em `en_US`, `349.90` (ponto).

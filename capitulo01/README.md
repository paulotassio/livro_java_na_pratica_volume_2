# Capítulo 1 — Genéricos

Projeto do NetBeans com os programas do Capítulo 1 de *Java na prática — Volume 2*.
Abra esta pasta no NetBeans com **File → Open Project** e, na primeira vez, use **Build**
para que o Maven baixe as bibliotecas (é preciso internet).

Para executar um programa, abra o arquivo e use **Run File** (Shift+F6).

Os testes JUnit, quando houver, ficam em **Test Packages** e rodam com **Test Project** (Alt+F6).

| Arquivo ou pacote | Onde está no livro | Arquivos | Observação |
|---|---|---|---|
| `Exemplo01.java` | Seção 1.1 — O problema que os genéricos resolvem |  | termina com exceção de propósito |
| `Exemplo02.java` | Seção 1.1 — O problema que os genéricos resolvem |  | não compila de propósito |
| `Exemplo03.java` | Seção 1.1 — O problema que os genéricos resolvem |  |  |
| `Exemplo04.java` | Seção 1.2 — Criando uma classe genérica |  |  |
| `Exemplo05.java` | Seção 1.2 — Criando uma classe genérica |  | não compila de propósito |
| `Exemplo06.java` | Seção 1.3 — Vários parâmetros de tipo e records genéricos |  |  |
| `Exemplo07.java` | Seção 1.3 — Vários parâmetros de tipo e records genéricos |  |  |
| `Exemplo08.java` | Seção 1.4 — Métodos genéricos |  |  |
| `Exemplo09.java` | Seção 1.4 — Métodos genéricos |  |  |
| `Exemplo10.java` | Seção 1.5 — Tipos limitados: extends |  | não compila de propósito |
| `Exemplo11.java` | Seção 1.5 — Tipos limitados: extends |  |  |
| `Exemplo12.java` | Seção 1.5 — Tipos limitados: extends |  |  |
| `Exemplo13.java` | Seção 1.5 — Tipos limitados: extends |  |  |
| `Exemplo14.java` | Seção 1.6 — Curingas: ?, extends e super |  | não compila de propósito |
| `Exemplo15.java` | Seção 1.6 — Curingas: ?, extends e super |  |  |
| `Exemplo16.java` | Seção 1.6 — Curingas: ?, extends e super |  |  |
| `Exemplo17.java` | Seção 1.6 — Curingas: ?, extends e super |  |  |
| `exemplo18/` | Seção 1.7 — Interfaces genéricas | Principal.java, Produto.java, Repositorio.java, RepositorioEmMemoria.java | executar: Principal |
| `Exemplo19.java` | Seção 1.8 — Limitações dos genéricos |  | não compila de propósito |
| `trechos/Trecho01.java` | Seção Exercícios |  | fora do projeto |
| `Questao1.java` | Gabarito, Questão 1 |  |  |
| `Questao2.java` | Gabarito, Questão 2 |  |  |
| `Questao3.java` | Gabarito, Questão 3 |  |  |
| `Questao4.java` | Gabarito, Questão 4 |  |  |
| `Questao5.java` | Gabarito, Questão 5 |  |  |

- Programas de um arquivo só ficam no pacote padrão (`src/main/java/ExemploNN.java` ou com o nome do livro).
- Programas com várias classes ficam cada um no seu pacote (`exemploNN`, `questaoK`); a linha `package`,
  omitida no livro, aparece aqui. Os arquivos FXML e CSS ficam em `src/main/resources/<pacote>/`.
- `trechos/` e `erros-de-compilacao/` ficam fora do projeto de propósito.

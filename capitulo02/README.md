# Capítulo 2 — O Collections Framework

Projeto do NetBeans com os programas do Capítulo 2 de *Java na prática — Volume 2*.
Abra esta pasta no NetBeans com **File → Open Project** e, na primeira vez, use **Build**
para que o Maven baixe as bibliotecas (é preciso internet).

Para executar um programa, abra o arquivo e use **Run File** (Shift+F6).

Os testes JUnit, quando houver, ficam em **Test Packages** e rodam com **Test Project** (Alt+F6).

| Arquivo ou pacote | Onde está no livro | Arquivos | Observação |
|---|---|---|---|
| `trechos/Trecho01.java` | Seção 2.1 — Visão geral |  | fora do projeto |
| `Exemplo01.java` | Seção 2.1 — Visão geral |  | termina com exceção de propósito |
| `Exemplo02.java` | Seção 2.2 — Listas: ArrayList e LinkedList |  |  |
| `Exemplo03.java` | Seção 2.3 — Conjuntos: Set |  |  |
| `Exemplo04.java` | Seção 2.3 — Conjuntos: Set |  |  |
| `Exemplo05.java` | Seção 2.3 — Conjuntos: Set |  |  |
| `Exemplo06.java` | Seção 2.3 — Conjuntos: Set |  |  |
| `Exemplo07.java` | Seção 2.3 — Conjuntos: Set |  |  |
| `Exemplo08.java` | Seção 2.3 — Conjuntos: Set |  |  |
| `Exemplo09.java` | Seção 2.4 — Mapas: Map |  |  |
| `Exemplo10.java` | Seção 2.4 — Mapas: Map |  |  |
| `Exemplo11.java` | Seção 2.4 — Mapas: Map |  |  |
| `Exemplo12.java` | Seção 2.4 — Mapas: Map |  |  |
| `Exemplo13.java` | Seção 2.5 — Filas e pilhas: Queue e Deque |  |  |
| `Exemplo14.java` | Seção 2.5 — Filas e pilhas: Queue e Deque |  |  |
| `Exemplo15.java` | Seção 2.5 — Filas e pilhas: Queue e Deque |  |  |
| `Exemplo16.java` | Seção 2.6 — Comparator e a classe Collections |  |  |
| `Exemplo17.java` | Seção 2.6 — Comparator e a classe Collections |  |  |
| `exemplo18/` | Seção 2.7 — Coleções nos relacionamentos entre objetos | Biblioteca.java, Leitor.java, Livro.java, Principal.java | executar: Principal |
| `Questao1.java` | Gabarito, Questão 1 |  | pede dados ao usuário |
| `Questao2.java` | Gabarito, Questão 2 |  |  |
| `Questao3.java` | Gabarito, Questão 3 |  |  |
| `Questao4.java` | Gabarito, Questão 4 |  |  |
| `Questao5.java` | Gabarito, Questão 5 |  |  |

- Programas de um arquivo só ficam no pacote padrão (`src/main/java/ExemploNN.java` ou com o nome do livro).
- Programas com várias classes ficam cada um no seu pacote (`exemploNN`, `questaoK`); a linha `package`,
  omitida no livro, aparece aqui. Os arquivos FXML e CSS ficam em `src/main/resources/<pacote>/`.
- `trechos/` e `erros-de-compilacao/` ficam fora do projeto de propósito.

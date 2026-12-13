# Capítulo 13 — Mapeamento objeto-relacional com JPA e Hibernate

Projeto do NetBeans com os programas do Capítulo 13 de *Java na prática — Volume 2*.
Abra esta pasta no NetBeans com **File → Open Project** e, na primeira vez, use **Build**
para que o Maven baixe as bibliotecas (é preciso internet).

Para executar um programa, abra o arquivo e use **Run File** (Shift+F6).

Os testes JUnit, quando houver, ficam em **Test Packages** e rodam com **Test Project** (Alt+F6).

| Arquivo ou pacote | Onde está no livro | Arquivos | Observação |
|---|---|---|---|
| `trechos/Trecho01.java` | Seção 13.5 — Gravando, buscando, alterando e excluindo |  | fora do projeto |
| `exemplo01/` | Seção 13.3 — Entidades | Aluno.java, ConsultasJPQL.java, CrudJPA.java, JPA.java | executar: CrudJPA, ConsultasJPQL |
| `trechos/Trecho02.java` | Seção 13.7 — Relacionamentos |  | fora do projeto |
| `exemplo02/` | Seção 13.7 — Relacionamentos | Aluno.java, JPA.java, Relacionamentos.java, Turma.java | executar: Relacionamentos |
| `exemplo03/` | Seção 13.8 — Um DAO com JPA | Aluno.java, AlunoDAO.java, JPA.java, UsandoODAO.java | executar: UsandoODAO |
| `questao1/` | Gabarito, Questão 1 | JPA.java, Livro.java, LivroDAO.java, TestaLivros.java | executar: TestaLivros |
| `questao2/` | Gabarito, Questão 2 | Aluno.java, JPA.java, Situacao.java, TestaSituacao.java | executar: TestaSituacao |
| `questao3/` | Gabarito, Questão 3 | Aluno.java, JPA.java, ResumoDasTurmas.java, Turma.java | executar: ResumoDasTurmas |
| `trechos/Questao5Trecho03.java` | Gabarito, Questão 5 |  | fora do projeto |
| `trechos/Questao5Trecho04.java` | Gabarito, Questão 5 |  | fora do projeto |
| `questao4/` | Gabarito, Questão 4 | ItemPedido.java, JPA.java, Pedido.java, TestaPedido.java | executar: TestaPedido |

- Programas de um arquivo só ficam no pacote padrão (`src/main/java/ExemploNN.java` ou com o nome do livro).
- Programas com várias classes ficam cada um no seu pacote (`exemploNN`, `questaoK`); a linha `package`,
  omitida no livro, aparece aqui. Os arquivos FXML e CSS ficam em `src/main/resources/<pacote>/`.
- As telas do editor visual do NetBeans (JFrame Form e JDialog Form) têm dois arquivos, o `.java` e o `.form`;
  abra o `.java` no NetBeans e use o botão **Design** para ver a tela.
- `trechos/` e `erros-de-compilacao/` ficam fora do projeto de propósito.

# Capítulo 12 — DAO e MVC: um cadastro completo com banco de dados

Projeto do NetBeans com os programas do Capítulo 12 de *Java na prática — Volume 2*.
Abra esta pasta no NetBeans com **File → Open Project** e, na primeira vez, use **Build**
para que o Maven baixe as bibliotecas (é preciso internet).

Para executar um programa, abra o arquivo e use **Run File** (Shift+F6).

Os testes JUnit, quando houver, ficam em **Test Packages** e rodam com **Test Project** (Alt+F6).

| Arquivo ou pacote | Onde está no livro | Arquivos | Observação |
|---|---|---|---|
| `trechos/Questao1Trecho01.java` | Gabarito, Questão 1 |  | fora do projeto |
| `trechos/Questao1Trecho02.java` | Gabarito, Questão 1 |  | fora do projeto |
| `trechos/Questao1Trecho03.java` | Gabarito, Questão 1 |  | fora do projeto |
| `trechos/Questao1Trecho04.java` | Gabarito, Questão 1 |  | fora do projeto |
| `trechos/Questao2Trecho05.java` | Gabarito, Questão 2 |  | fora do projeto |
| `trechos/Questao2Trecho06.java` | Gabarito, Questão 2 |  | fora do projeto |
| `trechos/Questao3Trecho07.java` | Gabarito, Questão 3 |  | fora do projeto |
| `trechos/Questao3Trecho08.java` | Gabarito, Questão 3 |  | fora do projeto |
| `trechos/Questao4Trecho09.java` | Gabarito, Questão 4 |  | fora do projeto |
| `trechos/Questao4Trecho10.java` | Gabarito, Questão 4 |  | fora do projeto |
| `trechos/Questao5Trecho11.java` | Gabarito, Questão 5 |  | fora do projeto |
| `trechos/Questao5Trecho12.java` | Gabarito, Questão 5 |  | fora do projeto |
| `trechos/Questao5Trecho13.java` | Gabarito, Questão 5 |  | fora do projeto |
| `exemplo01/` | telas do editor visual | Conexao.java, DAOException.java, EstadoCivil.java, FormUsuario.java, Senhas.java, Sexo.java, TelaLogin.java, TelaUsuarios.java, Usuario.java, UsuarioDAO.java, UsuarioDAOTest.java | abrir no modo Design: FormUsuario.java, TelaLogin.java, TelaUsuarios.java |

- Programas de um arquivo só ficam no pacote padrão (`src/main/java/ExemploNN.java` ou com o nome do livro).
- Programas com várias classes ficam cada um no seu pacote (`exemploNN`, `questaoK`); a linha `package`,
  omitida no livro, aparece aqui. Os arquivos FXML e CSS ficam em `src/main/resources/<pacote>/`.
- As telas do editor visual do NetBeans (JFrame Form e JDialog Form) têm dois arquivos, o `.java` e o `.form`;
  abra o `.java` no NetBeans e use o botão **Design** para ver a tela.
- `trechos/` e `erros-de-compilacao/` ficam fora do projeto de propósito.

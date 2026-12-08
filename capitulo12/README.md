# Capítulo 12 — DAO e MVC: um cadastro completo com JavaFX

Projeto do NetBeans com os programas do Capítulo 12 de *Java na prática — Volume 2*.
Abra esta pasta no NetBeans com **File → Open Project** e, na primeira vez, use **Build**
para que o Maven baixe as bibliotecas (é preciso internet).

Para executar qualquer programa, abra o arquivo e use **Run File** (Shift+F6). Neste capítulo,
o Run File usa o *plugin* do JavaFX, que também executa os programas sem janela.
O **Run Project** (F6) abre a aplicação indicada em `javafx.mainClass`, no `pom.xml`: `exemplo01.App`.

Os testes JUnit, quando houver, ficam em **Test Packages** e rodam com **Test Project** (Alt+F6).

| Arquivo ou pacote | Onde está no livro | Arquivos | Observação |
|---|---|---|---|
| `exemplo01/` | Seção 12.3 — O modelo | App.java, Conexao.java, DAOException.java, EstadoCivil.java, Login.fxml, LoginController.java, Senhas.java, Sexo.java, Usuario.java, UsuarioDAO.java, UsuarioDAOTest.java, UsuarioForm.fxml, UsuarioFormController.java, Usuarios.fxml, UsuariosController.java | executar: App |
| `trechos/Questao1Trecho01.java` | Gabarito, Questão 1 |  | fora do projeto |
| `trechos/Questao1Trecho02.java` | Gabarito, Questão 1 |  | fora do projeto |
| `trechos/Questao1Trecho03.java` | Gabarito, Questão 1 |  | fora do projeto |
| `trechos/Questao2Trecho04.java` | Gabarito, Questão 2 |  | fora do projeto |
| `trechos/Questao3Trecho05.java` | Gabarito, Questão 3 |  | fora do projeto |
| `trechos/Questao3Trecho06.java` | Gabarito, Questão 3 |  | fora do projeto |
| `trechos/Questao4Trecho07.java` | Gabarito, Questão 4 |  | fora do projeto |
| `trechos/Questao4Trecho08.java` | Gabarito, Questão 4 |  | fora do projeto |
| `trechos/Questao5Trecho09.java` | Gabarito, Questão 5 |  | fora do projeto |
| `trechos/Questao5Trecho10.java` | Gabarito, Questão 5 |  | fora do projeto |
| `trechos/Questao5Trecho11.java` | Gabarito, Questão 5 |  | fora do projeto |

- Programas de um arquivo só ficam no pacote padrão (`src/main/java/ExemploNN.java` ou com o nome do livro).
- Programas com várias classes ficam cada um no seu pacote (`exemploNN`, `questaoK`); a linha `package`,
  omitida no livro, aparece aqui. Os arquivos FXML e CSS ficam em `src/main/resources/<pacote>/`.
- `trechos/` e `erros-de-compilacao/` ficam fora do projeto de propósito.

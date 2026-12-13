# Capítulo 11 — Banco de dados com JDBC

Projeto do NetBeans com os programas do Capítulo 11 de *Java na prática — Volume 2*.
Abra esta pasta no NetBeans com **File → Open Project** e, na primeira vez, use **Build**
para que o Maven baixe as bibliotecas (é preciso internet).

Para executar um programa, abra o arquivo e use **Run File** (Shift+F6).

Os testes JUnit, quando houver, ficam em **Test Packages** e rodam com **Test Project** (Alt+F6).

| Arquivo ou pacote | Onde está no livro | Arquivos | Observação |
|---|---|---|---|
| `trechos/Trecho01.java` | Seção 11.5 — PreparedStatement: comandos com parâmetros |  | fora do projeto |
| `trechos/Trecho02.java` | Seção 11.9 — Outros bancos de dados |  | fora do projeto |
| `TesteConexao.java` | Seção 11.2 — A JDBC e o driver |  |  |
| `CriarBanco.java` | Seção 11.3 — Criando a tabela |  |  |
| `ListarAlunos.java` | Seção 11.4 — Consultando: executeQuery e ResultSet |  |  |
| `Estatisticas.java` | Seção 11.4 — Consultando: executeQuery e ResultSet |  |  |
| `IncluirAluno.java` | Seção 11.5 — PreparedStatement: comandos com parâmetros |  |  |
| `PesquisarAlunos.java` | Seção 11.5 — PreparedStatement: comandos com parâmetros |  |  |
| `AlterarExcluir.java` | Seção 11.6 — Alterando e excluindo |  |  |
| `Transferencia.java` | Seção 11.7 — Transações |  |  |
| `ErrosDoBanco.java` | Seção 11.8 — Tratando os erros do banco |  |  |
| `CriarLivros.java` | Gabarito, Questão 1 |  |  |
| `ConsultarLivros.java` | Gabarito, Questão 2 |  |  |
| `BuscarAlunos.java` | Gabarito, Questão 3 |  |  |
| `AlterarNota.java` | Gabarito, Questão 4 |  |  |
| `Vendas.java` | Gabarito, Questão 5 |  |  |

- Programas de um arquivo só ficam no pacote padrão (`src/main/java/ExemploNN.java` ou com o nome do livro).
- Programas com várias classes ficam cada um no seu pacote (`exemploNN`, `questaoK`); a linha `package`,
  omitida no livro, aparece aqui. Os arquivos FXML e CSS ficam em `src/main/resources/<pacote>/`.
- As telas do editor visual do NetBeans (JFrame Form e JDialog Form) têm dois arquivos, o `.java` e o `.form`;
  abra o `.java` no NetBeans e use o botão **Design** para ver a tela.
- `trechos/` e `erros-de-compilacao/` ficam fora do projeto de propósito.

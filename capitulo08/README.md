# Capítulo 8 — Componentes e organização da tela

Projeto do NetBeans com os programas do Capítulo 8 de *Java na prática — Volume 2*.
Abra esta pasta no NetBeans com **File → Open Project** e, na primeira vez, use **Build**
para que o Maven baixe as bibliotecas (é preciso internet).

Para executar um programa, abra o arquivo e use **Run File** (Shift+F6).

Os testes JUnit, quando houver, ficam em **Test Packages** e rodam com **Test Project** (Alt+F6).

| Arquivo ou pacote | Onde está no livro | Arquivos | Observação |
|---|---|---|---|
| `exemplo01/` | telas do editor visual | Mensagem.java | abrir no modo Design: Mensagem.java |
| `exemplo02/` | telas do editor visual | Pedido.java, PedidoTest.java, TelaPedido.java | abrir no modo Design: TelaPedido.java |
| `questao1/` | telas do editor visual | Inscricao.java | abrir no modo Design: Inscricao.java |
| `questao2/` | telas do editor visual | ContadorDePalavras.java | abrir no modo Design: ContadorDePalavras.java |
| `questao3/` | telas do editor visual | MisturadorDeCores.java | abrir no modo Design: MisturadorDeCores.java |
| `questao4/` | telas do editor visual | CadastroDeSenha.java, ForcaDaSenha.java, ForcaDaSenhaTest.java | abrir no modo Design: CadastroDeSenha.java |

- Programas de um arquivo só ficam no pacote padrão (`src/main/java/ExemploNN.java` ou com o nome do livro).
- Programas com várias classes ficam cada um no seu pacote (`exemploNN`, `questaoK`); a linha `package`,
  omitida no livro, aparece aqui. Os arquivos FXML e CSS ficam em `src/main/resources/<pacote>/`.
- As telas do editor visual do NetBeans (JFrame Form e JDialog Form) têm dois arquivos, o `.java` e o `.form`;
  abra o `.java` no NetBeans e use o botão **Design** para ver a tela.
- `trechos/` e `erros-de-compilacao/` ficam fora do projeto de propósito.

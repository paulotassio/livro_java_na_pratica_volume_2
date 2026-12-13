# Capítulo 16 — Comunicação em rede com sockets

Projeto do NetBeans com os programas do Capítulo 16 de *Java na prática — Volume 2*.
Abra esta pasta no NetBeans com **File → Open Project** e, na primeira vez, use **Build**
para que o Maven baixe as bibliotecas (é preciso internet).

Para executar um programa, abra o arquivo e use **Run File** (Shift+F6).

Os testes JUnit, quando houver, ficam em **Test Packages** e rodam com **Test Project** (Alt+F6).

| Arquivo ou pacote | Onde está no livro | Arquivos | Observação |
|---|---|---|---|
| `ServidorEco.java` | Seção 16.2 — Um servidor TCP |  |  |
| `ClienteEco.java` | Seção 16.3 — Um cliente TCP |  |  |
| `TesteEco.java` | Seção 16.3 — Um cliente TCP |  |  |
| `trechos/Trecho01.java` | Seção 16.5 — Tempo de espera e erros de rede |  | fora do projeto |
| `exemplo01/` | Seção 16.4 — Atendendo vários clientes ao mesmo tempo | ServidorDeComandos.java, TesteComandos.java | executar: ServidorDeComandos, TesteComandos |
| `Exemplo02.java` | Seção 16.6 — UDP: mensagens sem conexão |  |  |
| `trechos/Questao2Trecho02.java` | Gabarito, Questão 2 |  | fora do projeto |
| `trechos/Questao2Trecho03.java` | Gabarito, Questão 2 |  | fora do projeto |
| `questao1/` | Gabarito, Questão 1 | ServidorDeComandos.java, ServidorDeComandosTest.java | executar: ServidorDeComandos |
| `Questao3.java` | Gabarito, Questão 3 |  |  |
| `Questao4.java` | Gabarito, Questão 4 |  |  |
| `Questao5.java` | Gabarito, Questão 5 |  |  |

- Programas de um arquivo só ficam no pacote padrão (`src/main/java/ExemploNN.java` ou com o nome do livro).
- Programas com várias classes ficam cada um no seu pacote (`exemploNN`, `questaoK`); a linha `package`,
  omitida no livro, aparece aqui. Os arquivos FXML e CSS ficam em `src/main/resources/<pacote>/`.
- As telas do editor visual do NetBeans (JFrame Form e JDialog Form) têm dois arquivos, o `.java` e o `.form`;
  abra o `.java` no NetBeans e use o botão **Design** para ver a tela.
- `trechos/` e `erros-de-compilacao/` ficam fora do projeto de propósito.

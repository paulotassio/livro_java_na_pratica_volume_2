# Capítulo 17 — Consumindo serviços da web com HttpClient

Projeto do NetBeans com os programas do Capítulo 17 de *Java na prática — Volume 2*.
Abra esta pasta no NetBeans com **File → Open Project** e, na primeira vez, use **Build**
para que o Maven baixe as bibliotecas (é preciso internet).

Para executar qualquer programa, abra o arquivo e use **Run File** (Shift+F6). Neste capítulo,
o Run File usa o *plugin* do JavaFX, que também executa os programas sem janela.
O **Run Project** (F6) abre a aplicação indicada em `javafx.mainClass`, no `pom.xml`: `exemplo02.App`.

Os testes JUnit, quando houver, ficam em **Test Packages** e rodam com **Test Project** (Alt+F6).

| Arquivo ou pacote | Onde está no livro | Arquivos | Observação |
|---|---|---|---|
| `trechos/Trecho01.java` | Seção 17.2 — Uma requisição GET |  | fora do projeto |
| `trechos/Trecho02.java` | Seção 17.4 — Requisições assíncronas |  | fora do projeto |
| `trechos/Trecho03.java` | Seção 17.5 — Enviando dados: POST |  | fora do projeto |
| `trechos/Trecho04.java` | Seção 17.7 — Bibliotecas de JSON |  | fora do projeto |
| `exemplo01/` | Seção 17.3 — Lendo o JSON | ConsultaCep.java, Endereco.java, Json.java, TesteConsultaCep.java | executar: TesteConsultaCep |
| `exemplo02/` | Seção 17.8 — Uma tela de consulta de CEP | App.java, ConsultaCep.java, Endereco.java, Json.java | executar: App |
| `questao1/` | Gabarito, Questão 1 | BuscaInversa.java, ConsultaCep.java, ConsultaCepTest.java, ConsultarCeps.java, Endereco.java, Json.java | executar: ConsultarCeps, BuscaInversa |
| `Questao4.java` | Gabarito, Questão 4 |  |  |
| `trechos/Questao5Trecho05.java` | Gabarito, Questão 5 |  | fora do projeto |
| `trechos/Questao5Trecho06.java` | Gabarito, Questão 5 |  | fora do projeto |
| `trechos/Questao5Trecho07.java` | Gabarito, Questão 5 |  | fora do projeto |
| `trechos/Questao5Trecho08.java` | Gabarito, Questão 5 |  | fora do projeto |

- Programas de um arquivo só ficam no pacote padrão (`src/main/java/ExemploNN.java` ou com o nome do livro).
- Programas com várias classes ficam cada um no seu pacote (`exemploNN`, `questaoK`); a linha `package`,
  omitida no livro, aparece aqui. Os arquivos FXML e CSS ficam em `src/main/resources/<pacote>/`.
- `trechos/` e `erros-de-compilacao/` ficam fora do projeto de propósito.

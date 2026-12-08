# Java na prática — Volume 2: códigos do livro

Programas, exemplos e respostas dos exercícios do livro **Java na prática — Interfaces gráficas, banco de dados e rede (Volume 2)**, de **P. T. L. Melo**.

## O que você precisa

- **JDK 25** (ou mais recente) e **Apache NetBeans 28** (ou mais recente), como no Volume 1.
- **Internet** na primeira vez que abrir cada projeto: o Maven baixa as bibliotecas usadas no capítulo (JavaFX, driver do SQLite, Hibernate, JUnit).
- Para os capítulos 8 em diante, se quiser editar as telas visualmente, o **Scene Builder** (gluonhq.com/products/scene-builder).

## Como baixar

1. Nesta página, clique no botão verde **Code** e depois em **Download ZIP**.
2. Descompacte o arquivo numa pasta do seu computador (por exemplo, `Documentos\JavaNaPratica2`).

## Como abrir e executar no NetBeans

Cada capítulo é um **projeto do NetBeans** (Maven), com o nome `capituloNN`:

1. No NetBeans, clique em **File → Open Project** e escolha a pasta do capítulo (por exemplo, `capitulo08`).
2. Clique com o botão direito no projeto e escolha **Build**, para baixar as bibliotecas.
3. Para executar um programa, abra o arquivo (em **Source Packages**) e use **Run File** (**Shift+F6**). Nos capítulos com JavaFX, o Run File já está configurado para usar o *plugin* do JavaFX.
4. Para rodar os testes automatizados (pasta **Test Packages**), use **Test Project** (**Alt+F6**).

Os projetos já vêm configurados para mostrar os acentos corretamente na janela Output (arquivo `.mvn/jvm.config` e `nbactions.xml`) e para não mostrar o aviso de acesso nativo do driver do SQLite.

## Como os códigos estão organizados

Dentro de cada `capituloNN/`:

| Onde | O que tem |
|---|---|
| `src/main/java/ExemploNN.java` | programas de um arquivo só (formato compacto), na ordem em que aparecem no capítulo |
| `src/main/java/exemploNN/` | programas com várias classes, cada um no seu pacote (a linha `package`, omitida no livro, aparece aqui) |
| `src/main/resources/exemploNN/` | arquivos FXML e CSS das telas JavaFX |
| `src/test/java/exemploNN/` | testes JUnit |
| `src/main/java/QuestaoK.java` e `questaoK/` | respostas dos exercícios (gabarito) |
| `erros-de-compilacao/` | exemplos que **não compilam de propósito** |
| `trechos/` | trechos citados no texto e códigos dos enunciados de exercícios |
| `README.md` | índice: em que seção do livro está cada exemplo |

Alguns programas que no livro aparecem no formato compacto usam outras classes do mesmo exemplo; como um arquivo compacto não pode ter a linha `package`, aqui eles estão dentro de uma classe, com uma observação no início do arquivo.

Os exemplos de banco de dados criam os arquivos `.db` do SQLite na pasta do projeto. Para recomeçar do zero, basta apagá-los.

## Capítulos

| Pasta | Capítulo |
|---|---|
| [`capitulo01`](capitulo01/) | 1. Genéricos |
| [`capitulo02`](capitulo02/) | 2. O Collections Framework |
| [`capitulo03`](capitulo03/) | 3. Lambdas e interfaces funcionais |
| [`capitulo04`](capitulo04/) | 4. Streams e Optional |
| [`capitulo05`](capitulo05/) | 5. Anotações e reflexão |
| [`capitulo06`](capitulo06/) | 6. Testes automatizados com JUnit |
| [`capitulo07`](capitulo07/) | 7. Primeiros passos com JavaFX |
| [`capitulo08`](capitulo08/) | 8. FXML, Scene Builder e o padrão MVC |
| [`capitulo09`](capitulo09/) | 9. Diálogos, várias janelas, tabelas e estilos |
| [`capitulo10`](capitulo10/) | 10. Swing e o editor visual do NetBeans |
| [`capitulo11`](capitulo11/) | 11. Banco de dados com JDBC |
| [`capitulo12`](capitulo12/) | 12. DAO e MVC: um cadastro completo com JavaFX |
| [`capitulo13`](capitulo13/) | 13. Mapeamento objeto-relacional com JPA e Hibernate |
| [`capitulo14`](capitulo14/) | 14. Threads |
| [`capitulo15`](capitulo15/) | 15. Sincronização e concorrência moderna |
| [`capitulo16`](capitulo16/) | 16. Comunicação em rede com sockets |
| [`capitulo17`](capitulo17/) | 17. Consumindo serviços da web com HttpClient |
| [`capitulo18`](capitulo18/) | 18. Projeto final: um chat com interface gráfica |

## Licença

Os códigos deste repositório estão sob a [licença MIT](LICENSE): você pode copiar, modificar e usar os programas livremente, inclusive em projetos comerciais, mantendo o aviso de direitos autorais. O texto do livro não faz parte desta licença.

Todos os programas foram compilados e executados no Java 25, e as saídas conferidas com as que aparecem no livro.

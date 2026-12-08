/*
 * Java na prática — Volume 2
 * Capítulo 9 — Diálogos, várias janelas, tabelas e estilos
 * Seção 9.2 — Abrindo outras janelas
 * Trecho citado no texto do livro: não é um programa completo.
 */
Parent principal = FXMLLoader.load(getClass().getResource("Principal.fxml"));
botaoEntrar.getScene().setRoot(principal);

/*
 * Java na prática — Volume 2
 * Capítulo 16 — Comunicação em rede com sockets
 * Gabarito — Questão 2
 * Trecho citado no texto do livro: não é um programa completo.
 */
case "INVERTER" -> partes.length > 1 ? new StringBuilder(partes[1]).reverse().toString() : "";
case "AJUDA" -> "Comandos: HORA, SOMA a b, MAIUSCULAS texto, INVERTER texto, AJUDA, SAIR";

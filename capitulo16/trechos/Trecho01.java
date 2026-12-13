/*
 * Java na prática — Volume 2
 * Capítulo 16 — Comunicação em rede com sockets
 * Seção 16.5 — Tempo de espera e erros de rede
 * Trecho citado no texto do livro: não é um programa completo.
 */
Socket socket = new Socket();
socket.connect(new InetSocketAddress("servidor.escola.edu.br", 5000), 3000);
socket.setSoTimeout(10_000);

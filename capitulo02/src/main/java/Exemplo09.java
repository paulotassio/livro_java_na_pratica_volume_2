/*
 * Java na prática — Volume 2
 * Capítulo 2 — O Collections Framework
 * Seção 2.4 — Mapas: Map
 */
void main() {
    Map<String, String> capitais = new HashMap<>();
    capitais.put("PE", "Recife");
    capitais.put("BA", "Salvador");
    capitais.put("CE", "Fortaleza");

    IO.println(capitais.get("BA"));
    IO.println(capitais.get("SP"));
    IO.println(capitais.getOrDefault("SP", "não cadastrada"));
    IO.println("Tem PE? " + capitais.containsKey("PE"));

    capitais.put("PE", "Recife (Veneza Brasileira)");
    capitais.remove("CE");
    IO.println(capitais.size() + " estados: " + capitais);
}

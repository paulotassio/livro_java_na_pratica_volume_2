package exemplo02;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Pedido {

    public static final Map<String, Double> LANCHES = new LinkedHashMap<>();
    public static final Map<String, Double> ADICIONAIS = new LinkedHashMap<>();
    public static final double TAXA_DE_ENTREGA = 6.00;

    static {
        LANCHES.put("X-Burguer", 18.00);
        LANCHES.put("X-Salada", 20.00);
        LANCHES.put("X-Tudo", 27.50);
        LANCHES.put("Misto quente", 9.00);
        ADICIONAIS.put("Bacon", 4.00);
        ADICIONAIS.put("Ovo", 2.50);
        ADICIONAIS.put("Queijo extra", 3.00);
    }

    private final String lanche;
    private final int quantidade;
    private final List<String> adicionais = new ArrayList<>();
    private boolean entrega;

    public Pedido(String lanche, int quantidade) {
        if (!LANCHES.containsKey(lanche)) {
            throw new IllegalArgumentException("Lanche desconhecido: " + lanche);
        }
        if (quantidade < 1) {
            throw new IllegalArgumentException("A quantidade deve ser pelo menos 1.");
        }
        this.lanche = lanche;
        this.quantidade = quantidade;
    }

    public void adicionar(String adicional) {
        if (!ADICIONAIS.containsKey(adicional)) {
            throw new IllegalArgumentException("Adicional desconhecido: " + adicional);
        }
        adicionais.add(adicional);
    }

    public void setEntrega(boolean entrega) {
        this.entrega = entrega;
    }

    public double precoUnitario() {
        double preco = LANCHES.get(lanche);
        for (String a : adicionais) {
            preco += ADICIONAIS.get(a);
        }
        return preco;
    }

    public double total() {
        return precoUnitario() * quantidade + (entrega ? TAXA_DE_ENTREGA : 0);
    }

    public String resumo() {
        StringBuilder sb = new StringBuilder();
        sb.append("%d × %s".formatted(quantidade, lanche));
        if (!adicionais.isEmpty()) {
            sb.append(" com ").append(String.join(", ", adicionais).toLowerCase());
        }
        sb.append("\nPreço de cada lanche: R$ %.2f".formatted(precoUnitario()));
        if (entrega) {
            sb.append("\nTaxa de entrega: R$ %.2f".formatted(TAXA_DE_ENTREGA));
        }
        sb.append("\nTotal: R$ %.2f".formatted(total()));
        return sb.toString();
    }
}

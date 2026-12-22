package transportadora;

public class EntregaExpressa extends FreteBase {

    private String prazo;

    public EntregaExpressa(String nome, String descricao,
            double precoBase, String prazo) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.prazo = prazo;
    }

    @Override
    public double calcularCusto(int km) {
        return precoBase * km;
    }

    // Sobrescrita (override): extra de R$ 1 por unidade (km)
    @Override
    public double calcularCusto(int km, boolean extra) {
        double custo = calcularCusto(km);
        if (extra) {
            custo += 1 * km;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Entrega Expressa";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Prazo: " + prazo);
    }

    public String getPrazo() {
        return prazo;
    }

    public void setPrazo(String prazo) {
        this.prazo = prazo;
    }
}

package lavanderia;

public class LavagemRoupa extends LavagemBase {

    private String tecido;

    public LavagemRoupa(String nome, String descricao,
            double precoBase, String tecido) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.tecido = tecido;
    }

    @Override
    public double calcularCusto(int pecas) {
        return precoBase * pecas;
    }

    // Sobrescrita (override): extra de R$ 3 por unidade (pecas)
    @Override
    public double calcularCusto(int pecas, boolean extra) {
        double custo = calcularCusto(pecas);
        if (extra) {
            custo += 3 * pecas;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Lavagem de Roupa";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Tecido: " + tecido);
    }

    public String getTecido() {
        return tecido;
    }

    public void setTecido(String tecido) {
        this.tecido = tecido;
    }
}

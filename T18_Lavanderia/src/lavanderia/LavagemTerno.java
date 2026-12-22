package lavanderia;

public class LavagemTerno extends LavagemBase {

    private String cor;

    public LavagemTerno(String nome, String descricao,
            double precoBase, String cor) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.cor = cor;
    }

    @Override
    public double calcularCusto(int pecas) {
        return precoBase * pecas;
    }

    // Sobrescrita (override): extra de R$ 12 por unidade (pecas)
    @Override
    public double calcularCusto(int pecas, boolean extra) {
        double custo = calcularCusto(pecas);
        if (extra) {
            custo += 12 * pecas;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Lavagem de Terno";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Cor: " + cor);
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }
}

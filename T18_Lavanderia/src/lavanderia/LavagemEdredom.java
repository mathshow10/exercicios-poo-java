package lavanderia;

public class LavagemEdredom extends LavagemBase {

    private String tamanho;

    public LavagemEdredom(String nome, String descricao,
            double precoBase, String tamanho) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.tamanho = tamanho;
    }

    @Override
    public double calcularCusto(int pecas) {
        return precoBase * pecas;
    }

    // Sobrescrita (override): extra de R$ 10 por unidade (pecas)
    @Override
    public double calcularCusto(int pecas, boolean extra) {
        double custo = calcularCusto(pecas);
        if (extra) {
            custo += 10 * pecas;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Lavagem de Edredom";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Tamanho: " + tamanho);
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }
}

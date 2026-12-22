package delivery;

public class Marmita extends PedidoBase {

    private String prato;

    public Marmita(String nome, String descricao,
            double precoBase, String prato) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.prato = prato;
    }

    @Override
    public double calcularCusto(int quantidade) {
        return precoBase * quantidade;
    }

    // Sobrescrita (override): extra de R$ 6 por unidade (quantidade)
    @Override
    public double calcularCusto(int quantidade, boolean extra) {
        double custo = calcularCusto(quantidade);
        if (extra) {
            custo += 6 * quantidade;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Marmita";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Prato: " + prato);
    }

    public String getPrato() {
        return prato;
    }

    public void setPrato(String prato) {
        this.prato = prato;
    }
}

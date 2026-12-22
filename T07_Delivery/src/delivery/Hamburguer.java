package delivery;

public class Hamburguer extends PedidoBase {

    private String ponto;

    public Hamburguer(String nome, String descricao,
            double precoBase, String ponto) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.ponto = ponto;
    }

    @Override
    public double calcularCusto(int quantidade) {
        return precoBase * quantidade;
    }

    // Sobrescrita (override): extra de R$ 8 por unidade (quantidade)
    @Override
    public double calcularCusto(int quantidade, boolean extra) {
        double custo = calcularCusto(quantidade);
        if (extra) {
            custo += 8 * quantidade;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Hamburguer";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Ponto da Carne: " + ponto);
    }

    public String getPonto() {
        return ponto;
    }

    public void setPonto(String ponto) {
        this.ponto = ponto;
    }
}

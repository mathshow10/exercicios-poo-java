package delivery;

public class Pizza extends PedidoBase {

    private String sabor;

    public Pizza(String nome, String descricao,
            double precoBase, String sabor) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.sabor = sabor;
    }

    @Override
    public double calcularCusto(int quantidade) {
        return precoBase * quantidade;
    }

    // Sobrescrita (override): extra de R$ 10 por unidade (quantidade)
    @Override
    public double calcularCusto(int quantidade, boolean extra) {
        double custo = calcularCusto(quantidade);
        if (extra) {
            custo += 10 * quantidade;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Pizza";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Sabor: " + sabor);
    }

    public String getSabor() {
        return sabor;
    }

    public void setSabor(String sabor) {
        this.sabor = sabor;
    }
}

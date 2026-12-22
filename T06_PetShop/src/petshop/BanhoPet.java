package petshop;

public class BanhoPet extends ServicoPetBase {

    private String porte;

    public BanhoPet(String nome, String descricao,
            double precoBase, String porte) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.porte = porte;
    }

    @Override
    public double calcularCusto(int sessoes) {
        return precoBase * sessoes;
    }

    // Sobrescrita (override): extra de R$ 20 por unidade (sessoes)
    @Override
    public double calcularCusto(int sessoes, boolean extra) {
        double custo = calcularCusto(sessoes);
        if (extra) {
            custo += 20 * sessoes;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Banho";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Porte: " + porte);
    }

    public String getPorte() {
        return porte;
    }

    public void setPorte(String porte) {
        this.porte = porte;
    }
}

package operadora;

public class PlanoInternet extends PlanoBase {

    private String velocidade;

    public PlanoInternet(String nome, String descricao,
            double precoBase, String velocidade) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.velocidade = velocidade;
    }

    @Override
    public double calcularCusto(int meses) {
        return precoBase * meses;
    }

    // Sobrescrita (override): extra de R$ 30 por unidade (meses)
    @Override
    public double calcularCusto(int meses, boolean extra) {
        double custo = calcularCusto(meses);
        if (extra) {
            custo += 30 * meses;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Plano de Internet";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Velocidade: " + velocidade);
    }

    public String getVelocidade() {
        return velocidade;
    }

    public void setVelocidade(String velocidade) {
        this.velocidade = velocidade;
    }
}

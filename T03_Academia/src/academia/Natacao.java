package academia;

public class Natacao extends PlanoBase {

    private String estilo;

    public Natacao(String nome, String descricao,
            double precoBase, String estilo) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.estilo = estilo;
    }

    @Override
    public double calcularCusto(int meses) {
        return precoBase * meses;
    }

    // Sobrescrita (override): extra de R$ 50 por unidade (meses)
    @Override
    public double calcularCusto(int meses, boolean extra) {
        double custo = calcularCusto(meses);
        if (extra) {
            custo += 50 * meses;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Natacao";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Estilo: " + estilo);
    }

    public String getEstilo() {
        return estilo;
    }

    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }
}

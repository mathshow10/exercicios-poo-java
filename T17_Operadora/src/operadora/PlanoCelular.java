package operadora;

public class PlanoCelular extends PlanoBase {

    private String franquia;

    public PlanoCelular(String nome, String descricao,
            double precoBase, String franquia) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.franquia = franquia;
    }

    @Override
    public double calcularCusto(int meses) {
        return precoBase * meses;
    }

    // Sobrescrita (override): extra de R$ 20 por unidade (meses)
    @Override
    public double calcularCusto(int meses, boolean extra) {
        double custo = calcularCusto(meses);
        if (extra) {
            custo += 20 * meses;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Plano de Celular";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Franquia: " + franquia);
    }

    public String getFranquia() {
        return franquia;
    }

    public void setFranquia(String franquia) {
        this.franquia = franquia;
    }
}

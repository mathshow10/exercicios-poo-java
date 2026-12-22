package academia;

public class Pilates extends PlanoBase {

    private String tipoAula;

    public Pilates(String nome, String descricao,
            double precoBase, String tipoAula) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.tipoAula = tipoAula;
    }

    @Override
    public double calcularCusto(int meses) {
        return precoBase * meses;
    }

    // Sobrescrita (override): extra de R$ 60 por unidade (meses)
    @Override
    public double calcularCusto(int meses, boolean extra) {
        double custo = calcularCusto(meses);
        if (extra) {
            custo += 60 * meses;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Pilates";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Tipo de Aula: " + tipoAula);
    }

    public String getTipoAula() {
        return tipoAula;
    }

    public void setTipoAula(String tipoAula) {
        this.tipoAula = tipoAula;
    }
}

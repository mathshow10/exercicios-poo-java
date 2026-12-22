package escola;

public class CursoInformatica extends CursoBase {

    private String software;

    public CursoInformatica(String nome, String descricao,
            double precoBase, String software) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.software = software;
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
        return "Curso de Informatica";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Software: " + software);
    }

    public String getSoftware() {
        return software;
    }

    public void setSoftware(String software) {
        this.software = software;
    }
}

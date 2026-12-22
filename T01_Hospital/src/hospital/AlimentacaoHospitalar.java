package hospital;

public class AlimentacaoHospitalar extends AtendimentoBase {

    private String tipoDieta;

    public AlimentacaoHospitalar(String nome, String descricao,
            double precoBase, String tipoDieta) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.tipoDieta = tipoDieta;
    }

    @Override
    public double calcularCusto(int dias) {
        return precoBase * dias;
    }

    // Sobrescrita (override): extra de R$ 25 por unidade (dias)
    @Override
    public double calcularCusto(int dias, boolean extra) {
        double custo = calcularCusto(dias);
        if (extra) {
            custo += 25 * dias;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Alimentacao Hospitalar";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Tipo de Dieta: " + tipoDieta);
    }

    public String getTipoDieta() {
        return tipoDieta;
    }

    public void setTipoDieta(String tipoDieta) {
        this.tipoDieta = tipoDieta;
    }
}

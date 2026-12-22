package coworking;

public class Auditorio extends EspacoBase {

    private String lugares;

    public Auditorio(String nome, String descricao,
            double precoBase, String lugares) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.lugares = lugares;
    }

    @Override
    public double calcularCusto(int horas) {
        return precoBase * horas;
    }

    // Sobrescrita (override): extra de R$ 60 por unidade (horas)
    @Override
    public double calcularCusto(int horas, boolean extra) {
        double custo = calcularCusto(horas);
        if (extra) {
            custo += 60 * horas;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Auditorio";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Lugares: " + lugares);
    }

    public String getLugares() {
        return lugares;
    }

    public void setLugares(String lugares) {
        this.lugares = lugares;
    }
}

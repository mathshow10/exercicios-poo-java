package coworking;

public class MesaCompartilhada extends EspacoBase {

    private String andar;

    public MesaCompartilhada(String nome, String descricao,
            double precoBase, String andar) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.andar = andar;
    }

    @Override
    public double calcularCusto(int horas) {
        return precoBase * horas;
    }

    // Sobrescrita (override): extra de R$ 5 por unidade (horas)
    @Override
    public double calcularCusto(int horas, boolean extra) {
        double custo = calcularCusto(horas);
        if (extra) {
            custo += 5 * horas;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Mesa Compartilhada";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Andar: " + andar);
    }

    public String getAndar() {
        return andar;
    }

    public void setAndar(String andar) {
        this.andar = andar;
    }
}

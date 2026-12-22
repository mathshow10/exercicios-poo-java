package coworking;

public class SalaReuniao extends EspacoBase {

    private String capacidade;

    public SalaReuniao(String nome, String descricao,
            double precoBase, String capacidade) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.capacidade = capacidade;
    }

    @Override
    public double calcularCusto(int horas) {
        return precoBase * horas;
    }

    // Sobrescrita (override): extra de R$ 20 por unidade (horas)
    @Override
    public double calcularCusto(int horas, boolean extra) {
        double custo = calcularCusto(horas);
        if (extra) {
            custo += 20 * horas;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Sala de Reuniao";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Capacidade: " + capacidade);
    }

    public String getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(String capacidade) {
        this.capacidade = capacidade;
    }
}

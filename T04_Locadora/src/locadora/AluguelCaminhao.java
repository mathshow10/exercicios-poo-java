package locadora;

public class AluguelCaminhao extends LocacaoBase {

    private String capacidade;

    public AluguelCaminhao(String nome, String descricao,
            double precoBase, String capacidade) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.capacidade = capacidade;
    }

    @Override
    public double calcularCusto(int dias) {
        return precoBase * dias;
    }

    // Sobrescrita (override): extra de R$ 120 por unidade (dias)
    @Override
    public double calcularCusto(int dias, boolean extra) {
        double custo = calcularCusto(dias);
        if (extra) {
            custo += 120 * dias;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Aluguel de Caminhao";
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

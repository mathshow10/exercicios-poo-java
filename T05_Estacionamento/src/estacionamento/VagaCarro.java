package estacionamento;

public class VagaCarro extends VagaBase {

    private String placa;

    public VagaCarro(String nome, String descricao,
            double precoBase, String placa) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.placa = placa;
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
        return "Vaga de Carro";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Placa: " + placa);
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }
}

package estacionamento;

public class VagaMoto extends VagaBase {

    private String placa;

    public VagaMoto(String nome, String descricao,
            double precoBase, String placa) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.placa = placa;
    }

    @Override
    public double calcularCusto(int horas) {
        return precoBase * horas;
    }

    // Sobrescrita (override): extra de R$ 2 por unidade (horas)
    @Override
    public double calcularCusto(int horas, boolean extra) {
        double custo = calcularCusto(horas);
        if (extra) {
            custo += 2 * horas;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Vaga de Moto";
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

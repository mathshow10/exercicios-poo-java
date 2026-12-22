package locadora;

public class AluguelMoto extends LocacaoBase {

    private String cilindrada;

    public AluguelMoto(String nome, String descricao,
            double precoBase, String cilindrada) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.cilindrada = cilindrada;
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
        return "Aluguel de Moto";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Cilindrada: " + cilindrada);
    }

    public String getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(String cilindrada) {
        this.cilindrada = cilindrada;
    }
}

package biblioteca;

public class ReservaSalaEstudo extends EmprestimoBase {

    private String sala;

    public ReservaSalaEstudo(String nome, String descricao,
            double precoBase, String sala) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.sala = sala;
    }

    @Override
    public double calcularCusto(int dias) {
        return precoBase * dias;
    }

    // Sobrescrita (override): extra de R$ 5 por unidade (dias)
    @Override
    public double calcularCusto(int dias, boolean extra) {
        double custo = calcularCusto(dias);
        if (extra) {
            custo += 5 * dias;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Reserva de Sala de Estudo";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Sala: " + sala);
    }

    public String getSala() {
        return sala;
    }

    public void setSala(String sala) {
        this.sala = sala;
    }
}

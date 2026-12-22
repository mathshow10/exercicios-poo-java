package agenciaviagens;

public class PacoteNacional extends PacoteBase {

    private String destino;

    public PacoteNacional(String nome, String descricao,
            double precoBase, String destino) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.destino = destino;
    }

    @Override
    public double calcularCusto(int dias) {
        return precoBase * dias;
    }

    // Sobrescrita (override): extra de R$ 100 por unidade (dias)
    @Override
    public double calcularCusto(int dias, boolean extra) {
        double custo = calcularCusto(dias);
        if (extra) {
            custo += 100 * dias;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Pacote Nacional";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Destino: " + destino);
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }
}

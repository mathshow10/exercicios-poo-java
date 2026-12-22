package agenciaviagens;

public class Cruzeiro extends PacoteBase {

    private String navio;

    public Cruzeiro(String nome, String descricao,
            double precoBase, String navio) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.navio = navio;
    }

    @Override
    public double calcularCusto(int dias) {
        return precoBase * dias;
    }

    // Sobrescrita (override): extra de R$ 300 por unidade (dias)
    @Override
    public double calcularCusto(int dias, boolean extra) {
        double custo = calcularCusto(dias);
        if (extra) {
            custo += 300 * dias;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Cruzeiro";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Navio: " + navio);
    }

    public String getNavio() {
        return navio;
    }

    public void setNavio(String navio) {
        this.navio = navio;
    }
}

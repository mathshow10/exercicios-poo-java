package agenciaviagens;

public class PacoteInternacional extends PacoteBase {

    private String pais;

    public PacoteInternacional(String nome, String descricao,
            double precoBase, String pais) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.pais = pais;
    }

    @Override
    public double calcularCusto(int dias) {
        return precoBase * dias;
    }

    // Sobrescrita (override): extra de R$ 250 por unidade (dias)
    @Override
    public double calcularCusto(int dias, boolean extra) {
        double custo = calcularCusto(dias);
        if (extra) {
            custo += 250 * dias;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Pacote Internacional";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Pais: " + pais);
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }
}

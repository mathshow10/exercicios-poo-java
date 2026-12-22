package streaming;

public class StreamingFilmes extends AssinaturaBase {

    private String qualidade;

    public StreamingFilmes(String nome, String descricao,
            double precoBase, String qualidade) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.qualidade = qualidade;
    }

    @Override
    public double calcularCusto(int meses) {
        return precoBase * meses;
    }

    // Sobrescrita (override): extra de R$ 15 por unidade (meses)
    @Override
    public double calcularCusto(int meses, boolean extra) {
        double custo = calcularCusto(meses);
        if (extra) {
            custo += 15 * meses;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Streaming de Filmes";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Qualidade: " + qualidade);
    }

    public String getQualidade() {
        return qualidade;
    }

    public void setQualidade(String qualidade) {
        this.qualidade = qualidade;
    }
}

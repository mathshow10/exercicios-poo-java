package streaming;

public class StreamingJogos extends AssinaturaBase {

    private String plataforma;

    public StreamingJogos(String nome, String descricao,
            double precoBase, String plataforma) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.plataforma = plataforma;
    }

    @Override
    public double calcularCusto(int meses) {
        return precoBase * meses;
    }

    // Sobrescrita (override): extra de R$ 20 por unidade (meses)
    @Override
    public double calcularCusto(int meses, boolean extra) {
        double custo = calcularCusto(meses);
        if (extra) {
            custo += 20 * meses;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Streaming de Jogos";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Plataforma: " + plataforma);
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }
}

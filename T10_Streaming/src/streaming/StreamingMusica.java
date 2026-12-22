package streaming;

public class StreamingMusica extends AssinaturaBase {

    private String planoMusica;

    public StreamingMusica(String nome, String descricao,
            double precoBase, String planoMusica) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.planoMusica = planoMusica;
    }

    @Override
    public double calcularCusto(int meses) {
        return precoBase * meses;
    }

    // Sobrescrita (override): extra de R$ 8 por unidade (meses)
    @Override
    public double calcularCusto(int meses, boolean extra) {
        double custo = calcularCusto(meses);
        if (extra) {
            custo += 8 * meses;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Streaming de Musica";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Plano: " + planoMusica);
    }

    public String getPlanoMusica() {
        return planoMusica;
    }

    public void setPlanoMusica(String planoMusica) {
        this.planoMusica = planoMusica;
    }
}

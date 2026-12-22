package operadora;

public class TvAssinatura extends PlanoBase {

    private String pacote;

    public TvAssinatura(String nome, String descricao,
            double precoBase, String pacote) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.pacote = pacote;
    }

    @Override
    public double calcularCusto(int meses) {
        return precoBase * meses;
    }

    // Sobrescrita (override): extra de R$ 40 por unidade (meses)
    @Override
    public double calcularCusto(int meses, boolean extra) {
        double custo = calcularCusto(meses);
        if (extra) {
            custo += 40 * meses;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "TV por Assinatura";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Pacote: " + pacote);
    }

    public String getPacote() {
        return pacote;
    }

    public void setPacote(String pacote) {
        this.pacote = pacote;
    }
}

package cinema;

public class Sessao3D extends IngressoBase {

    private String filme;

    public Sessao3D(String nome, String descricao,
            double precoBase, String filme) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.filme = filme;
    }

    @Override
    public double calcularCusto(int quantidade) {
        return precoBase * quantidade;
    }

    // Sobrescrita (override): extra de R$ 12 por unidade (quantidade)
    @Override
    public double calcularCusto(int quantidade, boolean extra) {
        double custo = calcularCusto(quantidade);
        if (extra) {
            custo += 12 * quantidade;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Sessao 3D";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Filme: " + filme);
    }

    public String getFilme() {
        return filme;
    }

    public void setFilme(String filme) {
        this.filme = filme;
    }
}

package cinema;

public class Sessao2D extends IngressoBase {

    private String filme;

    public Sessao2D(String nome, String descricao,
            double precoBase, String filme) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.filme = filme;
    }

    @Override
    public double calcularCusto(int quantidade) {
        return precoBase * quantidade;
    }

    // Sobrescrita (override): extra de R$ 10 por unidade (quantidade)
    @Override
    public double calcularCusto(int quantidade, boolean extra) {
        double custo = calcularCusto(quantidade);
        if (extra) {
            custo += 10 * quantidade;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Sessao 2D";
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

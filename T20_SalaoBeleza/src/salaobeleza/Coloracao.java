package salaobeleza;

public class Coloracao extends ServicoBelezaBase {

    private String cor;

    public Coloracao(String nome, String descricao,
            double precoBase, String cor) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.cor = cor;
    }

    @Override
    public double calcularCusto(int sessoes) {
        return precoBase * sessoes;
    }

    // Sobrescrita (override): extra de R$ 40 por unidade (sessoes)
    @Override
    public double calcularCusto(int sessoes, boolean extra) {
        double custo = calcularCusto(sessoes);
        if (extra) {
            custo += 40 * sessoes;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Coloracao";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Cor: " + cor);
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }
}

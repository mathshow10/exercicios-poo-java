package streaming;

/**
 * Classe abstrata que implementa a interface AssinaturaStreaming.
 * Nao pode ser instanciada; guarda o que e comum a todas as subclasses.
 */
public abstract class AssinaturaBase implements AssinaturaStreaming {

    protected String nome;
    protected String descricao;
    protected double precoBase;

    public AssinaturaBase(String nome, String descricao, double precoBase) {
        this.nome = nome;
        this.descricao = descricao;
        this.precoBase = precoBase;
    }

    @Override
    public double calcularCusto(int meses) {
        return precoBase * meses;
    }

    @Override
    public double calcularCusto(int meses, boolean extra) {
        double custo = calcularCusto(meses);
        if (extra) {
            custo += custo * 0.20; // padrao: 20% a mais
        }
        return custo;
    }

    // Metodo abstrato: cada subclasse e obrigada a implementar
    @Override
    public abstract String obterTipo();

    @Override
    public void exibirInfo() {
        System.out.println("Nome: " + nome);
        System.out.println("Descricao: " + descricao);
        System.out.println("Preco Base: R$ " + precoBase);
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getPrecoBase() {
        return precoBase;
    }
}

package oficina;

/**
 * Classe abstrata que implementa a interface ServicoOficina.
 * Nao pode ser instanciada; guarda o que e comum a todas as subclasses.
 */
public abstract class ServicoMecanicoBase implements ServicoOficina {

    protected String nome;
    protected String descricao;
    protected double precoBase;

    public ServicoMecanicoBase(String nome, String descricao, double precoBase) {
        this.nome = nome;
        this.descricao = descricao;
        this.precoBase = precoBase;
    }

    @Override
    public double calcularCusto(int horas) {
        return precoBase * horas;
    }

    @Override
    public double calcularCusto(int horas, boolean extra) {
        double custo = calcularCusto(horas);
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

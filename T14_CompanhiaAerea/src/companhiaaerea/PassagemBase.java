package companhiaaerea;

/**
 * Classe abstrata que implementa a interface PassagemAerea.
 * Nao pode ser instanciada; guarda o que e comum a todas as subclasses.
 */
public abstract class PassagemBase implements PassagemAerea {

    protected String nome;
    protected String descricao;
    protected double precoBase;

    public PassagemBase(String nome, String descricao, double precoBase) {
        this.nome = nome;
        this.descricao = descricao;
        this.precoBase = precoBase;
    }

    @Override
    public double calcularCusto(int passageiros) {
        return precoBase * passageiros;
    }

    @Override
    public double calcularCusto(int passageiros, boolean extra) {
        double custo = calcularCusto(passageiros);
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

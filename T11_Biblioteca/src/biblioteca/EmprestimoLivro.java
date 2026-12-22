package biblioteca;

public class EmprestimoLivro extends EmprestimoBase {

    private String genero;

    public EmprestimoLivro(String nome, String descricao,
            double precoBase, String genero) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.genero = genero;
    }

    @Override
    public double calcularCusto(int dias) {
        return precoBase * dias;
    }

    // Sobrescrita (override): extra de R$ 1 por unidade (dias)
    @Override
    public double calcularCusto(int dias, boolean extra) {
        double custo = calcularCusto(dias);
        if (extra) {
            custo += 1 * dias;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Emprestimo de Livro";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Genero: " + genero);
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }
}

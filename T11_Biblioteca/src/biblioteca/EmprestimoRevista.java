package biblioteca;

public class EmprestimoRevista extends EmprestimoBase {

    private String edicao;

    public EmprestimoRevista(String nome, String descricao,
            double precoBase, String edicao) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.edicao = edicao;
    }

    @Override
    public double calcularCusto(int dias) {
        return precoBase * dias;
    }

    // Sobrescrita (override): extra de R$ 0.5 por unidade (dias)
    @Override
    public double calcularCusto(int dias, boolean extra) {
        double custo = calcularCusto(dias);
        if (extra) {
            custo += 0.5 * dias;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Emprestimo de Revista";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Edicao: " + edicao);
    }

    public String getEdicao() {
        return edicao;
    }

    public void setEdicao(String edicao) {
        this.edicao = edicao;
    }
}

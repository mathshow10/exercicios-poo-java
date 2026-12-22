package escola;

public class ReforcoEscolar extends CursoBase {

    private String disciplina;

    public ReforcoEscolar(String nome, String descricao,
            double precoBase, String disciplina) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.disciplina = disciplina;
    }

    @Override
    public double calcularCusto(int meses) {
        return precoBase * meses;
    }

    // Sobrescrita (override): extra de R$ 50 por unidade (meses)
    @Override
    public double calcularCusto(int meses, boolean extra) {
        double custo = calcularCusto(meses);
        if (extra) {
            custo += 50 * meses;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Reforco Escolar";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Disciplina: " + disciplina);
    }

    public String getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }
}

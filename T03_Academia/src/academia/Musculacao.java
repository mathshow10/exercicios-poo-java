package academia;

public class Musculacao extends PlanoBase {

    private String turno;

    public Musculacao(String nome, String descricao,
            double precoBase, String turno) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.turno = turno;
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
        return "Musculacao";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Turno: " + turno);
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }
}

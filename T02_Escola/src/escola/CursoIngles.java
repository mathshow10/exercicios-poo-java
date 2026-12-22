package escola;

public class CursoIngles extends CursoBase {

    private String nivel;

    public CursoIngles(String nome, String descricao,
            double precoBase, String nivel) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.nivel = nivel;
    }

    @Override
    public double calcularCusto(int meses) {
        return precoBase * meses;
    }

    // Sobrescrita (override): extra de R$ 80 por unidade (meses)
    @Override
    public double calcularCusto(int meses, boolean extra) {
        double custo = calcularCusto(meses);
        if (extra) {
            custo += 80 * meses;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Curso de Ingles";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Nivel: " + nivel);
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }
}

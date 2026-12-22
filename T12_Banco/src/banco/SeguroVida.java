package banco;

public class SeguroVida extends ServicoBancarioBase {

    private String cobertura;

    public SeguroVida(String nome, String descricao,
            double precoBase, String cobertura) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.cobertura = cobertura;
    }

    @Override
    public double calcularCusto(int meses) {
        return precoBase * meses;
    }

    // Sobrescrita (override): extra de R$ 20 por unidade (meses)
    @Override
    public double calcularCusto(int meses, boolean extra) {
        double custo = calcularCusto(meses);
        if (extra) {
            custo += 20 * meses;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Seguro de Vida";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Cobertura: " + cobertura);
    }

    public String getCobertura() {
        return cobertura;
    }

    public void setCobertura(String cobertura) {
        this.cobertura = cobertura;
    }
}

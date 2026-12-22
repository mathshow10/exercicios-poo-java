package oficina;

public class Alinhamento extends ServicoMecanicoBase {

    private String aro;

    public Alinhamento(String nome, String descricao,
            double precoBase, String aro) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.aro = aro;
    }

    @Override
    public double calcularCusto(int horas) {
        return precoBase * horas;
    }

    // Sobrescrita (override): extra de R$ 20 por unidade (horas)
    @Override
    public double calcularCusto(int horas, boolean extra) {
        double custo = calcularCusto(horas);
        if (extra) {
            custo += 20 * horas;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Alinhamento e Balanceamento";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Aro: " + aro);
    }

    public String getAro() {
        return aro;
    }

    public void setAro(String aro) {
        this.aro = aro;
    }
}

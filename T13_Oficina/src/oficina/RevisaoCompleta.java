package oficina;

public class RevisaoCompleta extends ServicoMecanicoBase {

    private String quilometragem;

    public RevisaoCompleta(String nome, String descricao,
            double precoBase, String quilometragem) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.quilometragem = quilometragem;
    }

    @Override
    public double calcularCusto(int horas) {
        return precoBase * horas;
    }

    // Sobrescrita (override): extra de R$ 50 por unidade (horas)
    @Override
    public double calcularCusto(int horas, boolean extra) {
        double custo = calcularCusto(horas);
        if (extra) {
            custo += 50 * horas;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Revisao Completa";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Quilometragem: " + quilometragem);
    }

    public String getQuilometragem() {
        return quilometragem;
    }

    public void setQuilometragem(String quilometragem) {
        this.quilometragem = quilometragem;
    }
}

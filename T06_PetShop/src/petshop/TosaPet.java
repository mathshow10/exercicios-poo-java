package petshop;

public class TosaPet extends ServicoPetBase {

    private String tipoTosa;

    public TosaPet(String nome, String descricao,
            double precoBase, String tipoTosa) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.tipoTosa = tipoTosa;
    }

    @Override
    public double calcularCusto(int sessoes) {
        return precoBase * sessoes;
    }

    // Sobrescrita (override): extra de R$ 25 por unidade (sessoes)
    @Override
    public double calcularCusto(int sessoes, boolean extra) {
        double custo = calcularCusto(sessoes);
        if (extra) {
            custo += 25 * sessoes;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Tosa";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Tipo de Tosa: " + tipoTosa);
    }

    public String getTipoTosa() {
        return tipoTosa;
    }

    public void setTipoTosa(String tipoTosa) {
        this.tipoTosa = tipoTosa;
    }
}

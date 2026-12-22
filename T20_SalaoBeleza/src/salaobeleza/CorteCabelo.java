package salaobeleza;

public class CorteCabelo extends ServicoBelezaBase {

    private String estilo;

    public CorteCabelo(String nome, String descricao,
            double precoBase, String estilo) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.estilo = estilo;
    }

    @Override
    public double calcularCusto(int sessoes) {
        return precoBase * sessoes;
    }

    // Sobrescrita (override): extra de R$ 15 por unidade (sessoes)
    @Override
    public double calcularCusto(int sessoes, boolean extra) {
        double custo = calcularCusto(sessoes);
        if (extra) {
            custo += 15 * sessoes;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Corte de Cabelo";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Estilo: " + estilo);
    }

    public String getEstilo() {
        return estilo;
    }

    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }
}

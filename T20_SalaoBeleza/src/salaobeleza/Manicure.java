package salaobeleza;

public class Manicure extends ServicoBelezaBase {

    private String tipoEsmalte;

    public Manicure(String nome, String descricao,
            double precoBase, String tipoEsmalte) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.tipoEsmalte = tipoEsmalte;
    }

    @Override
    public double calcularCusto(int sessoes) {
        return precoBase * sessoes;
    }

    // Sobrescrita (override): extra de R$ 10 por unidade (sessoes)
    @Override
    public double calcularCusto(int sessoes, boolean extra) {
        double custo = calcularCusto(sessoes);
        if (extra) {
            custo += 10 * sessoes;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Manicure";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Tipo de Esmalte: " + tipoEsmalte);
    }

    public String getTipoEsmalte() {
        return tipoEsmalte;
    }

    public void setTipoEsmalte(String tipoEsmalte) {
        this.tipoEsmalte = tipoEsmalte;
    }
}

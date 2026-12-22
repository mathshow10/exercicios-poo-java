package oficina;

public class TrocaOleo extends ServicoMecanicoBase {

    private String tipoOleo;

    public TrocaOleo(String nome, String descricao,
            double precoBase, String tipoOleo) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.tipoOleo = tipoOleo;
    }

    @Override
    public double calcularCusto(int horas) {
        return precoBase * horas;
    }

    // Sobrescrita (override): extra de R$ 30 por unidade (horas)
    @Override
    public double calcularCusto(int horas, boolean extra) {
        double custo = calcularCusto(horas);
        if (extra) {
            custo += 30 * horas;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Troca de Oleo";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Tipo de Oleo: " + tipoOleo);
    }

    public String getTipoOleo() {
        return tipoOleo;
    }

    public void setTipoOleo(String tipoOleo) {
        this.tipoOleo = tipoOleo;
    }
}

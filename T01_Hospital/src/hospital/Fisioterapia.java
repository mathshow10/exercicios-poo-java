package hospital;

public class Fisioterapia extends AtendimentoBase {

    private String tipoTratamento;

    public Fisioterapia(String nome, String descricao,
            double precoBase, String tipoTratamento) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.tipoTratamento = tipoTratamento;
    }

    @Override
    public double calcularCusto(int dias) {
        return precoBase * dias;
    }

    // Sobrescrita (override): extra de R$ 40 por unidade (dias)
    @Override
    public double calcularCusto(int dias, boolean extra) {
        double custo = calcularCusto(dias);
        if (extra) {
            custo += 40 * dias;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Fisioterapia";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Tipo de Tratamento: " + tipoTratamento);
    }

    public String getTipoTratamento() {
        return tipoTratamento;
    }

    public void setTipoTratamento(String tipoTratamento) {
        this.tipoTratamento = tipoTratamento;
    }
}

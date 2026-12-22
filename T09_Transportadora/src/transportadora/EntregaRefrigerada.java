package transportadora;

public class EntregaRefrigerada extends FreteBase {

    private String temperatura;

    public EntregaRefrigerada(String nome, String descricao,
            double precoBase, String temperatura) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.temperatura = temperatura;
    }

    @Override
    public double calcularCusto(int km) {
        return precoBase * km;
    }

    // Sobrescrita (override): extra de R$ 1.5 por unidade (km)
    @Override
    public double calcularCusto(int km, boolean extra) {
        double custo = calcularCusto(km);
        if (extra) {
            custo += 1.5 * km;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Entrega Refrigerada";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Temperatura: " + temperatura);
    }

    public String getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(String temperatura) {
        this.temperatura = temperatura;
    }
}

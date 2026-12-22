package transportadora;

public class EntregaPadrao extends FreteBase {

    private String tipoCarga;

    public EntregaPadrao(String nome, String descricao,
            double precoBase, String tipoCarga) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.tipoCarga = tipoCarga;
    }

    @Override
    public double calcularCusto(int km) {
        return precoBase * km;
    }

    // Sobrescrita (override): extra de R$ 0.5 por unidade (km)
    @Override
    public double calcularCusto(int km, boolean extra) {
        double custo = calcularCusto(km);
        if (extra) {
            custo += 0.5 * km;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Entrega Padrao";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Tipo de Carga: " + tipoCarga);
    }

    public String getTipoCarga() {
        return tipoCarga;
    }

    public void setTipoCarga(String tipoCarga) {
        this.tipoCarga = tipoCarga;
    }
}

package petshop;

public class HospedagemPet extends ServicoPetBase {

    private String especie;

    public HospedagemPet(String nome, String descricao,
            double precoBase, String especie) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.especie = especie;
    }

    @Override
    public double calcularCusto(int sessoes) {
        return precoBase * sessoes;
    }

    // Sobrescrita (override): extra de R$ 30 por unidade (sessoes)
    @Override
    public double calcularCusto(int sessoes, boolean extra) {
        double custo = calcularCusto(sessoes);
        if (extra) {
            custo += 30 * sessoes;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Hospedagem Pet";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Especie: " + especie);
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }
}

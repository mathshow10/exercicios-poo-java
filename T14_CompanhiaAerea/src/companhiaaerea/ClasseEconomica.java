package companhiaaerea;

public class ClasseEconomica extends PassagemBase {

    private String assento;

    public ClasseEconomica(String nome, String descricao,
            double precoBase, String assento) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.assento = assento;
    }

    @Override
    public double calcularCusto(int passageiros) {
        return precoBase * passageiros;
    }

    // Sobrescrita (override): extra de R$ 150 por unidade (passageiros)
    @Override
    public double calcularCusto(int passageiros, boolean extra) {
        double custo = calcularCusto(passageiros);
        if (extra) {
            custo += 150 * passageiros;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Classe Economica";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Assento: " + assento);
    }

    public String getAssento() {
        return assento;
    }

    public void setAssento(String assento) {
        this.assento = assento;
    }
}

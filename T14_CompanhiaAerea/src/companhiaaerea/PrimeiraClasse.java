package companhiaaerea;

public class PrimeiraClasse extends PassagemBase {

    private String lounge;

    public PrimeiraClasse(String nome, String descricao,
            double precoBase, String lounge) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.lounge = lounge;
    }

    @Override
    public double calcularCusto(int passageiros) {
        return precoBase * passageiros;
    }

    // Sobrescrita (override): extra de R$ 500 por unidade (passageiros)
    @Override
    public double calcularCusto(int passageiros, boolean extra) {
        double custo = calcularCusto(passageiros);
        if (extra) {
            custo += 500 * passageiros;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Primeira Classe";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Lounge: " + lounge);
    }

    public String getLounge() {
        return lounge;
    }

    public void setLounge(String lounge) {
        this.lounge = lounge;
    }
}

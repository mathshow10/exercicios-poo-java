package companhiaaerea;

public class ClasseExecutiva extends PassagemBase {

    private String servicoBordo;

    public ClasseExecutiva(String nome, String descricao,
            double precoBase, String servicoBordo) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.servicoBordo = servicoBordo;
    }

    @Override
    public double calcularCusto(int passageiros) {
        return precoBase * passageiros;
    }

    // Sobrescrita (override): extra de R$ 300 por unidade (passageiros)
    @Override
    public double calcularCusto(int passageiros, boolean extra) {
        double custo = calcularCusto(passageiros);
        if (extra) {
            custo += 300 * passageiros;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Classe Executiva";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Servico de Bordo: " + servicoBordo);
    }

    public String getServicoBordo() {
        return servicoBordo;
    }

    public void setServicoBordo(String servicoBordo) {
        this.servicoBordo = servicoBordo;
    }
}

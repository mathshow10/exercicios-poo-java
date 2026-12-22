package banco;

public class CartaoCredito extends ServicoBancarioBase {

    private String bandeira;

    public CartaoCredito(String nome, String descricao,
            double precoBase, String bandeira) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.bandeira = bandeira;
    }

    @Override
    public double calcularCusto(int meses) {
        return precoBase * meses;
    }

    // Sobrescrita (override): extra de R$ 10 por unidade (meses)
    @Override
    public double calcularCusto(int meses, boolean extra) {
        double custo = calcularCusto(meses);
        if (extra) {
            custo += 10 * meses;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Cartao de Credito";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Bandeira: " + bandeira);
    }

    public String getBandeira() {
        return bandeira;
    }

    public void setBandeira(String bandeira) {
        this.bandeira = bandeira;
    }
}

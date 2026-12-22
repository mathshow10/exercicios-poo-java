package banco;

public class ContaCorrente extends ServicoBancarioBase {

    private String tipoConta;

    public ContaCorrente(String nome, String descricao,
            double precoBase, String tipoConta) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.tipoConta = tipoConta;
    }

    @Override
    public double calcularCusto(int meses) {
        return precoBase * meses;
    }

    // Sobrescrita (override): extra de R$ 5 por unidade (meses)
    @Override
    public double calcularCusto(int meses, boolean extra) {
        double custo = calcularCusto(meses);
        if (extra) {
            custo += 5 * meses;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Conta Corrente";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Tipo de Conta: " + tipoConta);
    }

    public String getTipoConta() {
        return tipoConta;
    }

    public void setTipoConta(String tipoConta) {
        this.tipoConta = tipoConta;
    }
}

package locadora;

public class AluguelCarro extends LocacaoBase {

    private String categoria;

    public AluguelCarro(String nome, String descricao,
            double precoBase, String categoria) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.categoria = categoria;
    }

    @Override
    public double calcularCusto(int dias) {
        return precoBase * dias;
    }

    // Sobrescrita (override): extra de R$ 50 por unidade (dias)
    @Override
    public double calcularCusto(int dias, boolean extra) {
        double custo = calcularCusto(dias);
        if (extra) {
            custo += 50 * dias;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Aluguel de Carro";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Categoria: " + categoria);
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}

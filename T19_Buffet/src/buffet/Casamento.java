package buffet;

public class Casamento extends EventoBase {

    private String estilo;

    public Casamento(String nome, String descricao,
            double precoBase, String estilo) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.estilo = estilo;
    }

    @Override
    public double calcularCusto(int convidados) {
        return precoBase * convidados;
    }

    // Sobrescrita (override): extra de R$ 40 por unidade (convidados)
    @Override
    public double calcularCusto(int convidados, boolean extra) {
        double custo = calcularCusto(convidados);
        if (extra) {
            custo += 40 * convidados;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Casamento";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Estilo: " + estilo);
    }

    public String getEstilo() {
        return estilo;
    }

    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }
}

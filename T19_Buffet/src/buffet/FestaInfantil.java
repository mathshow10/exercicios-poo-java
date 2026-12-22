package buffet;

public class FestaInfantil extends EventoBase {

    private String tema;

    public FestaInfantil(String nome, String descricao,
            double precoBase, String tema) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.tema = tema;
    }

    @Override
    public double calcularCusto(int convidados) {
        return precoBase * convidados;
    }

    // Sobrescrita (override): extra de R$ 15 por unidade (convidados)
    @Override
    public double calcularCusto(int convidados, boolean extra) {
        double custo = calcularCusto(convidados);
        if (extra) {
            custo += 15 * convidados;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Festa Infantil";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Tema: " + tema);
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }
}

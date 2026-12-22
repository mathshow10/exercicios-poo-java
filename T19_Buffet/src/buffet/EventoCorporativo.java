package buffet;

public class EventoCorporativo extends EventoBase {

    private String empresa;

    public EventoCorporativo(String nome, String descricao,
            double precoBase, String empresa) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.empresa = empresa;
    }

    @Override
    public double calcularCusto(int convidados) {
        return precoBase * convidados;
    }

    // Sobrescrita (override): extra de R$ 25 por unidade (convidados)
    @Override
    public double calcularCusto(int convidados, boolean extra) {
        double custo = calcularCusto(convidados);
        if (extra) {
            custo += 25 * convidados;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Evento Corporativo";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Empresa: " + empresa);
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }
}

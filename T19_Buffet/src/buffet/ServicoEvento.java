package buffet;

/**
 * Interface (contrato). Os dois calcularCusto tem o mesmo nome e
 * parametros diferentes: SOBRECARGA (overload).
 */
public interface ServicoEvento {

    double calcularCusto(int convidados);

    double calcularCusto(int convidados, boolean extra);

    String obterTipo();

    void exibirInfo();
}

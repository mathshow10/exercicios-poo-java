package transportadora;

/**
 * Interface (contrato). Os dois calcularCusto tem o mesmo nome e
 * parametros diferentes: SOBRECARGA (overload).
 */
public interface ServicoFrete {

    double calcularCusto(int km);

    double calcularCusto(int km, boolean extra);

    String obterTipo();

    void exibirInfo();
}

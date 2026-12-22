package lavanderia;

/**
 * Interface (contrato). Os dois calcularCusto tem o mesmo nome e
 * parametros diferentes: SOBRECARGA (overload).
 */
public interface ServicoLavanderia {

    double calcularCusto(int pecas);

    double calcularCusto(int pecas, boolean extra);

    String obterTipo();

    void exibirInfo();
}

package petshop;

/**
 * Interface (contrato). Os dois calcularCusto tem o mesmo nome e
 * parametros diferentes: SOBRECARGA (overload).
 */
public interface ServicoPetShop {

    double calcularCusto(int sessoes);

    double calcularCusto(int sessoes, boolean extra);

    String obterTipo();

    void exibirInfo();
}

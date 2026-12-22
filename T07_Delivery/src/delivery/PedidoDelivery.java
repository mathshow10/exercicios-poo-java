package delivery;

/**
 * Interface (contrato). Os dois calcularCusto tem o mesmo nome e
 * parametros diferentes: SOBRECARGA (overload).
 */
public interface PedidoDelivery {

    double calcularCusto(int quantidade);

    double calcularCusto(int quantidade, boolean extra);

    String obterTipo();

    void exibirInfo();
}

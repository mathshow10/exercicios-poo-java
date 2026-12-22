package companhiaaerea;

/**
 * Interface (contrato). Os dois calcularCusto tem o mesmo nome e
 * parametros diferentes: SOBRECARGA (overload).
 */
public interface PassagemAerea {

    double calcularCusto(int passageiros);

    double calcularCusto(int passageiros, boolean extra);

    String obterTipo();

    void exibirInfo();
}

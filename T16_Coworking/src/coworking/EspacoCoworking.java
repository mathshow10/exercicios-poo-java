package coworking;

/**
 * Interface (contrato). Os dois calcularCusto tem o mesmo nome e
 * parametros diferentes: SOBRECARGA (overload).
 */
public interface EspacoCoworking {

    double calcularCusto(int horas);

    double calcularCusto(int horas, boolean extra);

    String obterTipo();

    void exibirInfo();
}

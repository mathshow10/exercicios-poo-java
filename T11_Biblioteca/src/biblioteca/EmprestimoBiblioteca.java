package biblioteca;

/**
 * Interface (contrato). Os dois calcularCusto tem o mesmo nome e
 * parametros diferentes: SOBRECARGA (overload).
 */
public interface EmprestimoBiblioteca {

    double calcularCusto(int dias);

    double calcularCusto(int dias, boolean extra);

    String obterTipo();

    void exibirInfo();
}

package academia;

/**
 * Interface (contrato). Os dois calcularCusto tem o mesmo nome e
 * parametros diferentes: SOBRECARGA (overload).
 */
public interface PlanoAcademia {

    double calcularCusto(int meses);

    double calcularCusto(int meses, boolean extra);

    String obterTipo();

    void exibirInfo();
}

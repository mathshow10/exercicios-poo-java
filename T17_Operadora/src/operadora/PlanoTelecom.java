package operadora;

/**
 * Interface (contrato). Os dois calcularCusto tem o mesmo nome e
 * parametros diferentes: SOBRECARGA (overload).
 */
public interface PlanoTelecom {

    double calcularCusto(int meses);

    double calcularCusto(int meses, boolean extra);

    String obterTipo();

    void exibirInfo();
}

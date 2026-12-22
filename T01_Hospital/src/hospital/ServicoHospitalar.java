package hospital;

/**
 * Interface (contrato). Os dois calcularCusto tem o mesmo nome e
 * parametros diferentes: SOBRECARGA (overload).
 */
public interface ServicoHospitalar {

    double calcularCusto(int dias);

    double calcularCusto(int dias, boolean extra);

    String obterTipo();

    void exibirInfo();
}

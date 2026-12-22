package operadora;

import java.util.Scanner;

/*
 * ENUNCIADO (Operadora de Telecom):
 * Criar a interface PlanoTelecom com os metodos calcularCusto(int meses),
 * calcularCusto(int meses, boolean extra), obterTipo() e exibirInfo().
 * Implementar a interface na classe abstrata PlanoBase, com os atributos
 * nome, descricao e precoBase. Criar as subclasses PlanoInternet, PlanoCelular e TvAssinatura,
 * cada uma com seu atributo especifico: PlanoInternet (velocidade); PlanoCelular (franquia); TvAssinatura (pacote).
 * Por fim, criar OperadoraInteligente com main para solicitar meses de plano
 * e exibir os custos com e sem pacote adicional.
 */
public class OperadoraInteligente {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        PlanoInternet planoInternet = new PlanoInternet(
                "Plano de Internet", "Internet fibra optica", 100.0, "500 Mega");

        PlanoCelular planoCelular = new PlanoCelular(
                "Plano de Celular", "Ligacoes ilimitadas", 60.0, "30 GB");

        TvAssinatura tvAssinatura = new TvAssinatura(
                "TV por Assinatura", "Canais em alta definicao", 120.0, "Esportes");

        System.out.print("Digite o numero de meses de plano: ");
        int meses = scanner.nextInt();

        // POLIMORFISMO: vetor do tipo da interface com objetos das subclasses
        PlanoTelecom[] servicos = { planoInternet, planoCelular, tvAssinatura };

        for (PlanoTelecom servico : servicos) {
            System.out.println("\n================================");
            System.out.println("TIPO: " + servico.obterTipo());
            System.out.println("================================");

            servico.exibirInfo();

            double custoNormal = servico.calcularCusto(meses);
            double custoExtra = servico.calcularCusto(meses, true);

            System.out.println("\nQuantidade de meses: " + meses);
            System.out.printf("Custo sem pacote adicional: R$ %.2f%n", custoNormal);
            System.out.printf("Custo com pacote adicional: R$ %.2f%n", custoExtra);
        }

        scanner.close();
    }
}

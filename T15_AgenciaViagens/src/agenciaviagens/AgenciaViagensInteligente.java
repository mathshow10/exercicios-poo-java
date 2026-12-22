package agenciaviagens;

import java.util.Scanner;

/*
 * ENUNCIADO (Agencia de Viagens):
 * Criar a interface PacoteViagem com os metodos calcularCusto(int dias),
 * calcularCusto(int dias, boolean extra), obterTipo() e exibirInfo().
 * Implementar a interface na classe abstrata PacoteBase, com os atributos
 * nome, descricao e precoBase. Criar as subclasses PacoteNacional, PacoteInternacional e Cruzeiro,
 * cada uma com seu atributo especifico: PacoteNacional (destino); PacoteInternacional (pais); Cruzeiro (navio).
 * Por fim, criar AgenciaViagensInteligente com main para solicitar dias de viagem
 * e exibir os custos com e sem passeios guiados.
 */
public class AgenciaViagensInteligente {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        PacoteNacional pacoteNacional = new PacoteNacional(
                "Pacote Nacional", "Hotel e cafe da manha", 300.0, "Salvador");

        PacoteInternacional pacoteInternacional = new PacoteInternacional(
                "Pacote Internacional", "Hotel, cafe e traslado", 900.0, "Portugal");

        Cruzeiro cruzeiro = new Cruzeiro(
                "Cruzeiro", "Cabine com pensao completa", 1200.0, "Mar Azul");

        System.out.print("Digite o numero de dias de viagem: ");
        int dias = scanner.nextInt();

        // POLIMORFISMO: vetor do tipo da interface com objetos das subclasses
        PacoteViagem[] servicos = { pacoteNacional, pacoteInternacional, cruzeiro };

        for (PacoteViagem servico : servicos) {
            System.out.println("\n================================");
            System.out.println("TIPO: " + servico.obterTipo());
            System.out.println("================================");

            servico.exibirInfo();

            double custoNormal = servico.calcularCusto(dias);
            double custoExtra = servico.calcularCusto(dias, true);

            System.out.println("\nQuantidade de dias: " + dias);
            System.out.printf("Custo sem passeios guiados: R$ %.2f%n", custoNormal);
            System.out.printf("Custo com passeios guiados: R$ %.2f%n", custoExtra);
        }

        scanner.close();
    }
}

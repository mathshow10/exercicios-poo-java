package estacionamento;

import java.util.Scanner;

/*
 * ENUNCIADO (Estacionamento):
 * Criar a interface ServicoEstacionamento com os metodos calcularCusto(int horas),
 * calcularCusto(int horas, boolean extra), obterTipo() e exibirInfo().
 * Implementar a interface na classe abstrata VagaBase, com os atributos
 * nome, descricao e precoBase. Criar as subclasses VagaCarro, VagaMoto e VagaCaminhonete,
 * cada uma com seu atributo especifico: VagaCarro (placa); VagaMoto (placa); VagaCaminhonete (placa).
 * Por fim, criar EstacionamentoInteligente com main para solicitar horas de permanencia
 * e exibir os custos com e sem manobrista.
 */
public class EstacionamentoInteligente {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        VagaCarro vagaCarro = new VagaCarro(
                "Vaga de Carro", "Vaga coberta para carro", 10.0, "ABC-1234");

        VagaMoto vagaMoto = new VagaMoto(
                "Vaga de Moto", "Vaga exclusiva para moto", 5.0, "XYZ-9876");

        VagaCaminhonete vagaCaminhonete = new VagaCaminhonete(
                "Vaga de Caminhonete", "Vaga ampla para utilitarios", 15.0, "DEF-5678");

        System.out.print("Digite o numero de horas de permanencia: ");
        int horas = scanner.nextInt();

        // POLIMORFISMO: vetor do tipo da interface com objetos das subclasses
        ServicoEstacionamento[] servicos = { vagaCarro, vagaMoto, vagaCaminhonete };

        for (ServicoEstacionamento servico : servicos) {
            System.out.println("\n================================");
            System.out.println("TIPO: " + servico.obterTipo());
            System.out.println("================================");

            servico.exibirInfo();

            double custoNormal = servico.calcularCusto(horas);
            double custoExtra = servico.calcularCusto(horas, true);

            System.out.println("\nQuantidade de horas: " + horas);
            System.out.printf("Custo sem manobrista: R$ %.2f%n", custoNormal);
            System.out.printf("Custo com manobrista: R$ %.2f%n", custoExtra);
        }

        scanner.close();
    }
}

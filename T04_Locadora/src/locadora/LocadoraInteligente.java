package locadora;

import java.util.Scanner;

/*
 * ENUNCIADO (Locadora de Veiculos):
 * Criar a interface LocacaoVeiculo com os metodos calcularCusto(int dias),
 * calcularCusto(int dias, boolean extra), obterTipo() e exibirInfo().
 * Implementar a interface na classe abstrata LocacaoBase, com os atributos
 * nome, descricao e precoBase. Criar as subclasses AluguelCarro, AluguelMoto e AluguelCaminhao,
 * cada uma com seu atributo especifico: AluguelCarro (categoria); AluguelMoto (cilindrada); AluguelCaminhao (capacidade).
 * Por fim, criar LocadoraInteligente com main para solicitar dias de aluguel
 * e exibir os custos com e sem seguro total.
 */
public class LocadoraInteligente {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        AluguelCarro aluguelCarro = new AluguelCarro(
                "Aluguel de Carro", "Carro com ar e direcao", 150.0, "Sedan");

        AluguelMoto aluguelMoto = new AluguelMoto(
                "Aluguel de Moto", "Moto com bau e capacete", 80.0, "300cc");

        AluguelCaminhao aluguelCaminhao = new AluguelCaminhao(
                "Aluguel de Caminhao", "Caminhao para mudancas e cargas", 400.0, "8 toneladas");

        System.out.print("Digite o numero de dias de aluguel: ");
        int dias = scanner.nextInt();

        // POLIMORFISMO: vetor do tipo da interface com objetos das subclasses
        LocacaoVeiculo[] servicos = { aluguelCarro, aluguelMoto, aluguelCaminhao };

        for (LocacaoVeiculo servico : servicos) {
            System.out.println("\n================================");
            System.out.println("TIPO: " + servico.obterTipo());
            System.out.println("================================");

            servico.exibirInfo();

            double custoNormal = servico.calcularCusto(dias);
            double custoExtra = servico.calcularCusto(dias, true);

            System.out.println("\nQuantidade de dias: " + dias);
            System.out.printf("Custo sem seguro total: R$ %.2f%n", custoNormal);
            System.out.printf("Custo com seguro total: R$ %.2f%n", custoExtra);
        }

        scanner.close();
    }
}

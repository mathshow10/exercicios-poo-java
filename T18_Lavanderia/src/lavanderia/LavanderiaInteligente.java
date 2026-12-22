package lavanderia;

import java.util.Scanner;

/*
 * ENUNCIADO (Lavanderia):
 * Criar a interface ServicoLavanderia com os metodos calcularCusto(int pecas),
 * calcularCusto(int pecas, boolean extra), obterTipo() e exibirInfo().
 * Implementar a interface na classe abstrata LavagemBase, com os atributos
 * nome, descricao e precoBase. Criar as subclasses LavagemRoupa, LavagemEdredom e LavagemTerno,
 * cada uma com seu atributo especifico: LavagemRoupa (tecido); LavagemEdredom (tamanho); LavagemTerno (cor).
 * Por fim, criar LavanderiaInteligente com main para solicitar pecas
 * e exibir os custos com e sem passar e embalar.
 */
public class LavanderiaInteligente {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        LavagemRoupa lavagemRoupa = new LavagemRoupa(
                "Lavagem de Roupa", "Lavagem comum com secagem", 8.0, "Algodao");

        LavagemEdredom lavagemEdredom = new LavagemEdredom(
                "Lavagem de Edredom", "Lavagem de pecas grandes", 35.0, "Casal");

        LavagemTerno lavagemTerno = new LavagemTerno(
                "Lavagem de Terno", "Lavagem a seco", 40.0, "Preto");

        System.out.print("Digite o numero de pecas: ");
        int pecas = scanner.nextInt();

        // POLIMORFISMO: vetor do tipo da interface com objetos das subclasses
        ServicoLavanderia[] servicos = { lavagemRoupa, lavagemEdredom, lavagemTerno };

        for (ServicoLavanderia servico : servicos) {
            System.out.println("\n================================");
            System.out.println("TIPO: " + servico.obterTipo());
            System.out.println("================================");

            servico.exibirInfo();

            double custoNormal = servico.calcularCusto(pecas);
            double custoExtra = servico.calcularCusto(pecas, true);

            System.out.println("\nQuantidade de pecas: " + pecas);
            System.out.printf("Custo sem passar e embalar: R$ %.2f%n", custoNormal);
            System.out.printf("Custo com passar e embalar: R$ %.2f%n", custoExtra);
        }

        scanner.close();
    }
}

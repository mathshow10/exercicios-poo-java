package delivery;

import java.util.Scanner;

/*
 * ENUNCIADO (Restaurante Delivery):
 * Criar a interface PedidoDelivery com os metodos calcularCusto(int quantidade),
 * calcularCusto(int quantidade, boolean extra), obterTipo() e exibirInfo().
 * Implementar a interface na classe abstrata PedidoBase, com os atributos
 * nome, descricao e precoBase. Criar as subclasses Pizza, Hamburguer e Marmita,
 * cada uma com seu atributo especifico: Pizza (sabor); Hamburguer (ponto); Marmita (prato).
 * Por fim, criar DeliveryInteligente com main para solicitar itens (quantidade)
 * e exibir os custos com e sem adicionais.
 */
public class DeliveryInteligente {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Pizza pizza = new Pizza(
                "Pizza", "Pizza grande assada no forno a lenha", 45.0, "Calabresa");

        Hamburguer hamburguer = new Hamburguer(
                "Hamburguer", "Hamburguer artesanal com fritas", 30.0, "Ao ponto");

        Marmita marmita = new Marmita(
                "Marmita", "Refeicao completa do dia", 25.0, "Feijoada");

        System.out.print("Digite o numero de itens (quantidade): ");
        int quantidade = scanner.nextInt();

        // POLIMORFISMO: vetor do tipo da interface com objetos das subclasses
        PedidoDelivery[] servicos = { pizza, hamburguer, marmita };

        for (PedidoDelivery servico : servicos) {
            System.out.println("\n================================");
            System.out.println("TIPO: " + servico.obterTipo());
            System.out.println("================================");

            servico.exibirInfo();

            double custoNormal = servico.calcularCusto(quantidade);
            double custoExtra = servico.calcularCusto(quantidade, true);

            System.out.println("\nQuantidade de quantidade: " + quantidade);
            System.out.printf("Custo sem adicionais: R$ %.2f%n", custoNormal);
            System.out.printf("Custo com adicionais: R$ %.2f%n", custoExtra);
        }

        scanner.close();
    }
}

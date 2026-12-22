package petshop;

import java.util.Scanner;

/*
 * ENUNCIADO (Pet Shop):
 * Criar a interface ServicoPetShop com os metodos calcularCusto(int sessoes),
 * calcularCusto(int sessoes, boolean extra), obterTipo() e exibirInfo().
 * Implementar a interface na classe abstrata ServicoPetBase, com os atributos
 * nome, descricao e precoBase. Criar as subclasses BanhoPet, TosaPet e HospedagemPet,
 * cada uma com seu atributo especifico: BanhoPet (porte); TosaPet (tipoTosa); HospedagemPet (especie).
 * Por fim, criar PetShopInteligente com main para solicitar sessoes/diarias
 * e exibir os custos com e sem servico extra.
 */
public class PetShopInteligente {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        BanhoPet banhoPet = new BanhoPet(
                "Banho", "Banho com shampoo neutro", 50.0, "Medio");

        TosaPet tosaPet = new TosaPet(
                "Tosa", "Tosa feita por profissional", 70.0, "Higienica");

        HospedagemPet hospedagemPet = new HospedagemPet(
                "Hospedagem Pet", "Hotelzinho com recreacao", 90.0, "Cachorro");

        System.out.print("Digite o numero de sessoes/diarias: ");
        int sessoes = scanner.nextInt();

        // POLIMORFISMO: vetor do tipo da interface com objetos das subclasses
        ServicoPetShop[] servicos = { banhoPet, tosaPet, hospedagemPet };

        for (ServicoPetShop servico : servicos) {
            System.out.println("\n================================");
            System.out.println("TIPO: " + servico.obterTipo());
            System.out.println("================================");

            servico.exibirInfo();

            double custoNormal = servico.calcularCusto(sessoes);
            double custoExtra = servico.calcularCusto(sessoes, true);

            System.out.println("\nQuantidade de sessoes: " + sessoes);
            System.out.printf("Custo sem servico extra: R$ %.2f%n", custoNormal);
            System.out.printf("Custo com servico extra: R$ %.2f%n", custoExtra);
        }

        scanner.close();
    }
}

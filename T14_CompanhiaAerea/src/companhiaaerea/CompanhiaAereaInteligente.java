package companhiaaerea;

import java.util.Scanner;

/*
 * ENUNCIADO (Companhia Aerea):
 * Criar a interface PassagemAerea com os metodos calcularCusto(int passageiros),
 * calcularCusto(int passageiros, boolean extra), obterTipo() e exibirInfo().
 * Implementar a interface na classe abstrata PassagemBase, com os atributos
 * nome, descricao e precoBase. Criar as subclasses ClasseEconomica, ClasseExecutiva e PrimeiraClasse,
 * cada uma com seu atributo especifico: ClasseEconomica (assento); ClasseExecutiva (servicoBordo); PrimeiraClasse (lounge).
 * Por fim, criar CompanhiaAereaInteligente com main para solicitar passageiros
 * e exibir os custos com e sem bagagem extra.
 */
public class CompanhiaAereaInteligente {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ClasseEconomica classeEconomica = new ClasseEconomica(
                "Classe Economica", "Voo com lanche incluso", 800.0, "Janela");

        ClasseExecutiva classeExecutiva = new ClasseExecutiva(
                "Classe Executiva", "Poltrona reclinavel e embarque prioritario", 2500.0, "Refeicao completa");

        PrimeiraClasse primeiraClasse = new PrimeiraClasse(
                "Primeira Classe", "Cabine privativa", 6000.0, "VIP Internacional");

        System.out.print("Digite o numero de passageiros: ");
        int passageiros = scanner.nextInt();

        // POLIMORFISMO: vetor do tipo da interface com objetos das subclasses
        PassagemAerea[] servicos = { classeEconomica, classeExecutiva, primeiraClasse };

        for (PassagemAerea servico : servicos) {
            System.out.println("\n================================");
            System.out.println("TIPO: " + servico.obterTipo());
            System.out.println("================================");

            servico.exibirInfo();

            double custoNormal = servico.calcularCusto(passageiros);
            double custoExtra = servico.calcularCusto(passageiros, true);

            System.out.println("\nQuantidade de passageiros: " + passageiros);
            System.out.printf("Custo sem bagagem extra: R$ %.2f%n", custoNormal);
            System.out.printf("Custo com bagagem extra: R$ %.2f%n", custoExtra);
        }

        scanner.close();
    }
}

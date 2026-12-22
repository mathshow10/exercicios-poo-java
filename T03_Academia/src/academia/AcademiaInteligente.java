package academia;

import java.util.Scanner;

/*
 * ENUNCIADO (Academia Fitness):
 * Criar a interface PlanoAcademia com os metodos calcularCusto(int meses),
 * calcularCusto(int meses, boolean extra), obterTipo() e exibirInfo().
 * Implementar a interface na classe abstrata PlanoBase, com os atributos
 * nome, descricao e precoBase. Criar as subclasses Musculacao, Natacao e Pilates,
 * cada uma com seu atributo especifico: Musculacao (turno); Natacao (estilo); Pilates (tipoAula).
 * Por fim, criar AcademiaInteligente com main para solicitar meses de plano
 * e exibir os custos com e sem personal trainer.
 */
public class AcademiaInteligente {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Musculacao musculacao = new Musculacao(
                "Musculacao", "Acesso a sala de musculacao", 100.0, "Noite");

        Natacao natacao = new Natacao(
                "Natacao", "Aulas na piscina aquecida", 150.0, "Crawl");

        Pilates pilates = new Pilates(
                "Pilates", "Aulas de pilates com instrutor", 200.0, "Solo");

        System.out.print("Digite o numero de meses de plano: ");
        int meses = scanner.nextInt();

        // POLIMORFISMO: vetor do tipo da interface com objetos das subclasses
        PlanoAcademia[] servicos = { musculacao, natacao, pilates };

        for (PlanoAcademia servico : servicos) {
            System.out.println("\n================================");
            System.out.println("TIPO: " + servico.obterTipo());
            System.out.println("================================");

            servico.exibirInfo();

            double custoNormal = servico.calcularCusto(meses);
            double custoExtra = servico.calcularCusto(meses, true);

            System.out.println("\nQuantidade de meses: " + meses);
            System.out.printf("Custo sem personal trainer: R$ %.2f%n", custoNormal);
            System.out.printf("Custo com personal trainer: R$ %.2f%n", custoExtra);
        }

        scanner.close();
    }
}

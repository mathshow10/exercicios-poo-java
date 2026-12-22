package salaobeleza;

import java.util.Scanner;

/*
 * ENUNCIADO (Salao de Beleza):
 * Criar a interface ServicoSalao com os metodos calcularCusto(int sessoes),
 * calcularCusto(int sessoes, boolean extra), obterTipo() e exibirInfo().
 * Implementar a interface na classe abstrata ServicoBelezaBase, com os atributos
 * nome, descricao e precoBase. Criar as subclasses CorteCabelo, Manicure e Coloracao,
 * cada uma com seu atributo especifico: CorteCabelo (estilo); Manicure (tipoEsmalte); Coloracao (cor).
 * Por fim, criar SalaoInteligente com main para solicitar sessoes
 * e exibir os custos com e sem hidratacao.
 */
public class SalaoInteligente {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        CorteCabelo corteCabelo = new CorteCabelo(
                "Corte de Cabelo", "Corte com lavagem", 40.0, "Degrade");

        Manicure manicure = new Manicure(
                "Manicure", "Manicure e pedicure", 35.0, "Gel");

        Coloracao coloracao = new Coloracao(
                "Coloracao", "Coloracao com produtos profissionais", 120.0, "Castanho");

        System.out.print("Digite o numero de sessoes: ");
        int sessoes = scanner.nextInt();

        // POLIMORFISMO: vetor do tipo da interface com objetos das subclasses
        ServicoSalao[] servicos = { corteCabelo, manicure, coloracao };

        for (ServicoSalao servico : servicos) {
            System.out.println("\n================================");
            System.out.println("TIPO: " + servico.obterTipo());
            System.out.println("================================");

            servico.exibirInfo();

            double custoNormal = servico.calcularCusto(sessoes);
            double custoExtra = servico.calcularCusto(sessoes, true);

            System.out.println("\nQuantidade de sessoes: " + sessoes);
            System.out.printf("Custo sem hidratacao: R$ %.2f%n", custoNormal);
            System.out.printf("Custo com hidratacao: R$ %.2f%n", custoExtra);
        }

        scanner.close();
    }
}

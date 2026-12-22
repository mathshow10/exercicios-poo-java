package biblioteca;

import java.util.Scanner;

/*
 * ENUNCIADO (Biblioteca):
 * Criar a interface EmprestimoBiblioteca com os metodos calcularCusto(int dias),
 * calcularCusto(int dias, boolean extra), obterTipo() e exibirInfo().
 * Implementar a interface na classe abstrata EmprestimoBase, com os atributos
 * nome, descricao e precoBase. Criar as subclasses EmprestimoLivro, EmprestimoRevista e ReservaSalaEstudo,
 * cada uma com seu atributo especifico: EmprestimoLivro (genero); EmprestimoRevista (edicao); ReservaSalaEstudo (sala).
 * Por fim, criar BibliotecaInteligente com main para solicitar dias de emprestimo/uso
 * e exibir os custos com e sem entrega em domicilio.
 */
public class BibliotecaInteligente {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        EmprestimoLivro emprestimoLivro = new EmprestimoLivro(
                "Emprestimo de Livro", "Livro do acervo geral", 2.0, "Romance");

        EmprestimoRevista emprestimoRevista = new EmprestimoRevista(
                "Emprestimo de Revista", "Revistas e periodicos", 1.0, "Marco/2026");

        ReservaSalaEstudo reservaSalaEstudo = new ReservaSalaEstudo(
                "Reserva de Sala de Estudo", "Sala silenciosa para grupos", 10.0, "Sala 3");

        System.out.print("Digite o numero de dias de emprestimo/uso: ");
        int dias = scanner.nextInt();

        // POLIMORFISMO: vetor do tipo da interface com objetos das subclasses
        EmprestimoBiblioteca[] servicos = { emprestimoLivro, emprestimoRevista, reservaSalaEstudo };

        for (EmprestimoBiblioteca servico : servicos) {
            System.out.println("\n================================");
            System.out.println("TIPO: " + servico.obterTipo());
            System.out.println("================================");

            servico.exibirInfo();

            double custoNormal = servico.calcularCusto(dias);
            double custoExtra = servico.calcularCusto(dias, true);

            System.out.println("\nQuantidade de dias: " + dias);
            System.out.printf("Custo sem entrega em domicilio: R$ %.2f%n", custoNormal);
            System.out.printf("Custo com entrega em domicilio: R$ %.2f%n", custoExtra);
        }

        scanner.close();
    }
}

package escola;

import java.util.Scanner;

/*
 * ENUNCIADO (Escola de Cursos):
 * Criar a interface CursoEscola com os metodos calcularCusto(int meses),
 * calcularCusto(int meses, boolean extra), obterTipo() e exibirInfo().
 * Implementar a interface na classe abstrata CursoBase, com os atributos
 * nome, descricao e precoBase. Criar as subclasses CursoIngles, CursoInformatica e ReforcoEscolar,
 * cada uma com seu atributo especifico: CursoIngles (nivel); CursoInformatica (software); ReforcoEscolar (disciplina).
 * Por fim, criar EscolaInteligente com main para solicitar meses de curso
 * e exibir os custos com e sem material didatico.
 */
public class EscolaInteligente {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        CursoIngles cursoIngles = new CursoIngles(
                "Curso de Ingles", "Aulas de conversacao e gramatica", 250.0, "Intermediario");

        CursoInformatica cursoInformatica = new CursoInformatica(
                "Curso de Informatica", "Aulas praticas em laboratorio", 180.0, "Excel Avancado");

        ReforcoEscolar reforcoEscolar = new ReforcoEscolar(
                "Reforco Escolar", "Aulas de reforco em grupo", 150.0, "Matematica");

        System.out.print("Digite o numero de meses de curso: ");
        int meses = scanner.nextInt();

        // POLIMORFISMO: vetor do tipo da interface com objetos das subclasses
        CursoEscola[] servicos = { cursoIngles, cursoInformatica, reforcoEscolar };

        for (CursoEscola servico : servicos) {
            System.out.println("\n================================");
            System.out.println("TIPO: " + servico.obterTipo());
            System.out.println("================================");

            servico.exibirInfo();

            double custoNormal = servico.calcularCusto(meses);
            double custoExtra = servico.calcularCusto(meses, true);

            System.out.println("\nQuantidade de meses: " + meses);
            System.out.printf("Custo sem material didatico: R$ %.2f%n", custoNormal);
            System.out.printf("Custo com material didatico: R$ %.2f%n", custoExtra);
        }

        scanner.close();
    }
}

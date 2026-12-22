package oficina;

import java.util.Scanner;

/*
 * ENUNCIADO (Oficina Mecanica):
 * Criar a interface ServicoOficina com os metodos calcularCusto(int horas),
 * calcularCusto(int horas, boolean extra), obterTipo() e exibirInfo().
 * Implementar a interface na classe abstrata ServicoMecanicoBase, com os atributos
 * nome, descricao e precoBase. Criar as subclasses TrocaOleo, Alinhamento e RevisaoCompleta,
 * cada uma com seu atributo especifico: TrocaOleo (tipoOleo); Alinhamento (aro); RevisaoCompleta (quilometragem).
 * Por fim, criar OficinaInteligente com main para solicitar horas de servico
 * e exibir os custos com e sem pecas originais.
 */
public class OficinaInteligente {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        TrocaOleo trocaOleo = new TrocaOleo(
                "Troca de Oleo", "Troca de oleo e filtro", 80.0, "Sintetico");

        Alinhamento alinhamento = new Alinhamento(
                "Alinhamento e Balanceamento", "Alinhamento das quatro rodas", 60.0, "Aro 15");

        RevisaoCompleta revisaoCompleta = new RevisaoCompleta(
                "Revisao Completa", "Revisao geral do veiculo", 150.0, "30.000 km");

        System.out.print("Digite o numero de horas de servico: ");
        int horas = scanner.nextInt();

        // POLIMORFISMO: vetor do tipo da interface com objetos das subclasses
        ServicoOficina[] servicos = { trocaOleo, alinhamento, revisaoCompleta };

        for (ServicoOficina servico : servicos) {
            System.out.println("\n================================");
            System.out.println("TIPO: " + servico.obterTipo());
            System.out.println("================================");

            servico.exibirInfo();

            double custoNormal = servico.calcularCusto(horas);
            double custoExtra = servico.calcularCusto(horas, true);

            System.out.println("\nQuantidade de horas: " + horas);
            System.out.printf("Custo sem pecas originais: R$ %.2f%n", custoNormal);
            System.out.printf("Custo com pecas originais: R$ %.2f%n", custoExtra);
        }

        scanner.close();
    }
}

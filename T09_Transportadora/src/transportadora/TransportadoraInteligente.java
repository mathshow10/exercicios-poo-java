package transportadora;

import java.util.Scanner;

/*
 * ENUNCIADO (Transportadora):
 * Criar a interface ServicoFrete com os metodos calcularCusto(int km),
 * calcularCusto(int km, boolean extra), obterTipo() e exibirInfo().
 * Implementar a interface na classe abstrata FreteBase, com os atributos
 * nome, descricao e precoBase. Criar as subclasses EntregaPadrao, EntregaExpressa e EntregaRefrigerada,
 * cada uma com seu atributo especifico: EntregaPadrao (tipoCarga); EntregaExpressa (prazo); EntregaRefrigerada (temperatura).
 * Por fim, criar TransportadoraInteligente com main para solicitar quilometros (km)
 * e exibir os custos com e sem seguro da carga.
 */
public class TransportadoraInteligente {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        EntregaPadrao entregaPadrao = new EntregaPadrao(
                "Entrega Padrao", "Entrega em ate 5 dias uteis", 2.0, "Caixas");

        EntregaExpressa entregaExpressa = new EntregaExpressa(
                "Entrega Expressa", "Entrega prioritaria", 3.5, "24 horas");

        EntregaRefrigerada entregaRefrigerada = new EntregaRefrigerada(
                "Entrega Refrigerada", "Caminhao com camara fria", 4.0, "-18 graus");

        System.out.print("Digite o numero de quilometros (km): ");
        int km = scanner.nextInt();

        // POLIMORFISMO: vetor do tipo da interface com objetos das subclasses
        ServicoFrete[] servicos = { entregaPadrao, entregaExpressa, entregaRefrigerada };

        for (ServicoFrete servico : servicos) {
            System.out.println("\n================================");
            System.out.println("TIPO: " + servico.obterTipo());
            System.out.println("================================");

            servico.exibirInfo();

            double custoNormal = servico.calcularCusto(km);
            double custoExtra = servico.calcularCusto(km, true);

            System.out.println("\nQuantidade de km: " + km);
            System.out.printf("Custo sem seguro da carga: R$ %.2f%n", custoNormal);
            System.out.printf("Custo com seguro da carga: R$ %.2f%n", custoExtra);
        }

        scanner.close();
    }
}

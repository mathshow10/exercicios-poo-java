package coworking;

import java.util.Scanner;

/*
 * ENUNCIADO (Coworking):
 * Criar a interface EspacoCoworking com os metodos calcularCusto(int horas),
 * calcularCusto(int horas, boolean extra), obterTipo() e exibirInfo().
 * Implementar a interface na classe abstrata EspacoBase, com os atributos
 * nome, descricao e precoBase. Criar as subclasses MesaCompartilhada, SalaReuniao e Auditorio,
 * cada uma com seu atributo especifico: MesaCompartilhada (andar); SalaReuniao (capacidade); Auditorio (lugares).
 * Por fim, criar CoworkingInteligente com main para solicitar horas de uso
 * e exibir os custos com e sem cafe e equipamentos.
 */
public class CoworkingInteligente {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        MesaCompartilhada mesaCompartilhada = new MesaCompartilhada(
                "Mesa Compartilhada", "Mesa em area aberta com wi-fi", 15.0, "2o andar");

        SalaReuniao salaReuniao = new SalaReuniao(
                "Sala de Reuniao", "Sala fechada com TV", 60.0, "10 pessoas");

        Auditorio auditorio = new Auditorio(
                "Auditorio", "Auditorio com som e projetor", 200.0, "80 lugares");

        System.out.print("Digite o numero de horas de uso: ");
        int horas = scanner.nextInt();

        // POLIMORFISMO: vetor do tipo da interface com objetos das subclasses
        EspacoCoworking[] servicos = { mesaCompartilhada, salaReuniao, auditorio };

        for (EspacoCoworking servico : servicos) {
            System.out.println("\n================================");
            System.out.println("TIPO: " + servico.obterTipo());
            System.out.println("================================");

            servico.exibirInfo();

            double custoNormal = servico.calcularCusto(horas);
            double custoExtra = servico.calcularCusto(horas, true);

            System.out.println("\nQuantidade de horas: " + horas);
            System.out.printf("Custo sem cafe e equipamentos: R$ %.2f%n", custoNormal);
            System.out.printf("Custo com cafe e equipamentos: R$ %.2f%n", custoExtra);
        }

        scanner.close();
    }
}

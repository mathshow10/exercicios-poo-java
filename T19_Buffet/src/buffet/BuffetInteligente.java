package buffet;

import java.util.Scanner;

/*
 * ENUNCIADO (Buffet de Eventos):
 * Criar a interface ServicoEvento com os metodos calcularCusto(int convidados),
 * calcularCusto(int convidados, boolean extra), obterTipo() e exibirInfo().
 * Implementar a interface na classe abstrata EventoBase, com os atributos
 * nome, descricao e precoBase. Criar as subclasses FestaInfantil, Casamento e EventoCorporativo,
 * cada uma com seu atributo especifico: FestaInfantil (tema); Casamento (estilo); EventoCorporativo (empresa).
 * Por fim, criar BuffetInteligente com main para solicitar convidados
 * e exibir os custos com e sem decoracao especial.
 */
public class BuffetInteligente {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        FestaInfantil festaInfantil = new FestaInfantil(
                "Festa Infantil", "Buffet com brinquedos e monitores", 45.0, "Super-herois");

        Casamento casamento = new Casamento(
                "Casamento", "Jantar completo e bebidas", 120.0, "Classico");

        EventoCorporativo eventoCorporativo = new EventoCorporativo(
                "Evento Corporativo", "Coffee break e almoco", 80.0, "Tech Ltda");

        System.out.print("Digite o numero de convidados: ");
        int convidados = scanner.nextInt();

        // POLIMORFISMO: vetor do tipo da interface com objetos das subclasses
        ServicoEvento[] servicos = { festaInfantil, casamento, eventoCorporativo };

        for (ServicoEvento servico : servicos) {
            System.out.println("\n================================");
            System.out.println("TIPO: " + servico.obterTipo());
            System.out.println("================================");

            servico.exibirInfo();

            double custoNormal = servico.calcularCusto(convidados);
            double custoExtra = servico.calcularCusto(convidados, true);

            System.out.println("\nQuantidade de convidados: " + convidados);
            System.out.printf("Custo sem decoracao especial: R$ %.2f%n", custoNormal);
            System.out.printf("Custo com decoracao especial: R$ %.2f%n", custoExtra);
        }

        scanner.close();
    }
}

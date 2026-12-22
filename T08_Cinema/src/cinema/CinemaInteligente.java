package cinema;

import java.util.Scanner;

/*
 * ENUNCIADO (Cinema):
 * Criar a interface IngressoCinema com os metodos calcularCusto(int quantidade),
 * calcularCusto(int quantidade, boolean extra), obterTipo() e exibirInfo().
 * Implementar a interface na classe abstrata IngressoBase, com os atributos
 * nome, descricao e precoBase. Criar as subclasses Sessao2D, Sessao3D e SessaoIMAX,
 * cada uma com seu atributo especifico: Sessao2D (filme); Sessao3D (filme); SessaoIMAX (filme).
 * Por fim, criar CinemaInteligente com main para solicitar ingressos (quantidade)
 * e exibir os custos com e sem combo pipoca.
 */
public class CinemaInteligente {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Sessao2D sessao2D = new Sessao2D(
                "Sessao 2D", "Sala tradicional", 25.0, "Aventura na Selva");

        Sessao3D sessao3D = new Sessao3D(
                "Sessao 3D", "Sala com oculos 3D", 35.0, "Mundo Animado");

        SessaoIMAX sessaoIMAX = new SessaoIMAX(
                "Sessao IMAX", "Tela gigante e som imersivo", 50.0, "Viagem Espacial");

        System.out.print("Digite o numero de ingressos (quantidade): ");
        int quantidade = scanner.nextInt();

        // POLIMORFISMO: vetor do tipo da interface com objetos das subclasses
        IngressoCinema[] servicos = { sessao2D, sessao3D, sessaoIMAX };

        for (IngressoCinema servico : servicos) {
            System.out.println("\n================================");
            System.out.println("TIPO: " + servico.obterTipo());
            System.out.println("================================");

            servico.exibirInfo();

            double custoNormal = servico.calcularCusto(quantidade);
            double custoExtra = servico.calcularCusto(quantidade, true);

            System.out.println("\nQuantidade de quantidade: " + quantidade);
            System.out.printf("Custo sem combo pipoca: R$ %.2f%n", custoNormal);
            System.out.printf("Custo com combo pipoca: R$ %.2f%n", custoExtra);
        }

        scanner.close();
    }
}

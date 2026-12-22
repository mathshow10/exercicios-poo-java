package banco;

import java.util.Scanner;

/*
 * ENUNCIADO (Banco Digital):
 * Criar a interface ServicoBancario com os metodos calcularCusto(int meses),
 * calcularCusto(int meses, boolean extra), obterTipo() e exibirInfo().
 * Implementar a interface na classe abstrata ServicoBancarioBase, com os atributos
 * nome, descricao e precoBase. Criar as subclasses ContaCorrente, CartaoCredito e SeguroVida,
 * cada uma com seu atributo especifico: ContaCorrente (tipoConta); CartaoCredito (bandeira); SeguroVida (cobertura).
 * Por fim, criar BancoInteligente com main para solicitar meses de contratacao
 * e exibir os custos com e sem pacote de protecao.
 */
public class BancoInteligente {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ContaCorrente contaCorrente = new ContaCorrente(
                "Conta Corrente", "Conta com cartao de debito", 15.0, "Universitaria");

        CartaoCredito cartaoCredito = new CartaoCredito(
                "Cartao de Credito", "Cartao com programa de pontos", 25.0, "Visa");

        SeguroVida seguroVida = new SeguroVida(
                "Seguro de Vida", "Seguro com assistencia 24h", 60.0, "Morte acidental");

        System.out.print("Digite o numero de meses de contratacao: ");
        int meses = scanner.nextInt();

        // POLIMORFISMO: vetor do tipo da interface com objetos das subclasses
        ServicoBancario[] servicos = { contaCorrente, cartaoCredito, seguroVida };

        for (ServicoBancario servico : servicos) {
            System.out.println("\n================================");
            System.out.println("TIPO: " + servico.obterTipo());
            System.out.println("================================");

            servico.exibirInfo();

            double custoNormal = servico.calcularCusto(meses);
            double custoExtra = servico.calcularCusto(meses, true);

            System.out.println("\nQuantidade de meses: " + meses);
            System.out.printf("Custo sem pacote de protecao: R$ %.2f%n", custoNormal);
            System.out.printf("Custo com pacote de protecao: R$ %.2f%n", custoExtra);
        }

        scanner.close();
    }
}

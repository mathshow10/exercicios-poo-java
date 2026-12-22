package hospital;

import java.util.Scanner;

/*
 * ENUNCIADO (Hospital Inteligente):
 * Criar a interface ServicoHospitalar com os metodos calcularCusto(int dias),
 * calcularCusto(int dias, boolean extra), obterTipo() e exibirInfo().
 * Implementar a interface na classe abstrata AtendimentoBase, com os atributos
 * nome, descricao e precoBase. Criar as subclasses Internacao, Fisioterapia e AlimentacaoHospitalar,
 * cada uma com seu atributo especifico: Internacao (tipoLeito); Fisioterapia (tipoTratamento); AlimentacaoHospitalar (tipoDieta).
 * Por fim, criar HospitalInteligente com main para solicitar dias de internacao/tratamento
 * e exibir os custos com e sem acompanhante.
 */
public class HospitalInteligente {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Internacao internacao = new Internacao(
                "Internacao", "Internacao com equipe medica 24h", 500.0, "Apartamento");

        Fisioterapia fisioterapia = new Fisioterapia(
                "Fisioterapia", "Sessao diaria de fisioterapia", 120.0, "Ortopedica");

        AlimentacaoHospitalar alimentacaoHospitalar = new AlimentacaoHospitalar(
                "Alimentacao Hospitalar", "Refeicoes acompanhadas por nutricionista", 60.0, "Dieta leve");

        System.out.print("Digite o numero de dias de internacao/tratamento: ");
        int dias = scanner.nextInt();

        // POLIMORFISMO: vetor do tipo da interface com objetos das subclasses
        ServicoHospitalar[] servicos = { internacao, fisioterapia, alimentacaoHospitalar };

        for (ServicoHospitalar servico : servicos) {
            System.out.println("\n================================");
            System.out.println("TIPO: " + servico.obterTipo());
            System.out.println("================================");

            servico.exibirInfo();

            double custoNormal = servico.calcularCusto(dias);
            double custoExtra = servico.calcularCusto(dias, true);

            System.out.println("\nQuantidade de dias: " + dias);
            System.out.printf("Custo sem acompanhante: R$ %.2f%n", custoNormal);
            System.out.printf("Custo com acompanhante: R$ %.2f%n", custoExtra);
        }

        scanner.close();
    }
}

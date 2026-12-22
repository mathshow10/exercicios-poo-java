package streaming;

import java.util.Scanner;

/*
 * ENUNCIADO (Plataforma de Streaming):
 * Criar a interface AssinaturaStreaming com os metodos calcularCusto(int meses),
 * calcularCusto(int meses, boolean extra), obterTipo() e exibirInfo().
 * Implementar a interface na classe abstrata AssinaturaBase, com os atributos
 * nome, descricao e precoBase. Criar as subclasses StreamingFilmes, StreamingMusica e StreamingJogos,
 * cada uma com seu atributo especifico: StreamingFilmes (qualidade); StreamingMusica (planoMusica); StreamingJogos (plataforma).
 * Por fim, criar StreamingInteligente com main para solicitar meses de assinatura
 * e exibir os custos com e sem pacote premium.
 */
public class StreamingInteligente {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        StreamingFilmes streamingFilmes = new StreamingFilmes(
                "Streaming de Filmes", "Catalogo de filmes e series", 40.0, "4K");

        StreamingMusica streamingMusica = new StreamingMusica(
                "Streaming de Musica", "Musicas sem anuncios", 22.0, "Familia");

        StreamingJogos streamingJogos = new StreamingJogos(
                "Streaming de Jogos", "Jogos na nuvem", 50.0, "PC");

        System.out.print("Digite o numero de meses de assinatura: ");
        int meses = scanner.nextInt();

        // POLIMORFISMO: vetor do tipo da interface com objetos das subclasses
        AssinaturaStreaming[] servicos = { streamingFilmes, streamingMusica, streamingJogos };

        for (AssinaturaStreaming servico : servicos) {
            System.out.println("\n================================");
            System.out.println("TIPO: " + servico.obterTipo());
            System.out.println("================================");

            servico.exibirInfo();

            double custoNormal = servico.calcularCusto(meses);
            double custoExtra = servico.calcularCusto(meses, true);

            System.out.println("\nQuantidade de meses: " + meses);
            System.out.printf("Custo sem pacote premium: R$ %.2f%n", custoNormal);
            System.out.printf("Custo com pacote premium: R$ %.2f%n", custoExtra);
        }

        scanner.close();
    }
}

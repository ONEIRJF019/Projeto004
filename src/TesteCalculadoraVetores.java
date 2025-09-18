
import java.util.Arrays;

public class TesteCalculadoraVetores {

    public static void main(String[] args) {

        // Vetores teste
        double[] v1 = {1.0, 2.0, 3.0};
        double[] v2 = {4.0, 5.0, 6.0};

        System.out.println("Vetor 1: " + Arrays.toString(v1));
        System.out.println("Vetor 2: " + Arrays.toString(v2));


        double[] somaResultado = VetorUtils.soma(v1, v2);
        System.out.println("Soma: " + Arrays.toString(somaResultado));


        double[] subtracaoResultado = VetorUtils.subtracao(v1, v2);
        System.out.println("Subtração: " + Arrays.toString(subtracaoResultado));


        double produtoEscalarResultado = VetorUtils.produtoEscalar(v1, v2);
        System.out.println("Produto Escalar: " + produtoEscalarResultado);


        System.out.println("\n---");
        System.out.println("Testando exceção com vetores de tamanhos diferentes...");

        // Vetor para forçar erro
        double[] v3 = {1.0, 2.0};


        try {
            // Soma vetor de 3 com o de 2. Esperando erro.
            VetorUtils.soma(v1, v3);

        } catch (IllegalArgumentException e) {

            System.out.println("Erro ao tentar somar vetores: " + e.getMessage());
        }
    }
}

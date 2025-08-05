import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[8];
        double[] mediasBimestrais = new double[4];
        double[] mediasSemestrais = new double[2];
        double mediaFinal;

        // Recebendo as 8 notas
        System.out.println("Digite as 8 notas anuais:");
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }

        // Calculando médias bimestrais
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[i * 2] + notas[i * 2 + 1]) / 2;
        }

        // Calculando médias semestrais
        mediasSemestrais[0] = (mediasBimestrais[0] + mediasBimestrais[1]) / 2;
        mediasSemestrais[1] = (mediasBimestrais[2] + mediasBimestrais[3]) / 2;

        // Calculando média final
        mediaFinal = (mediasSemestrais[0] + mediasSemestrais[1]) / 2;

        // Exibindo resultados
        System.out.println("\nMédias Bimestrais:");
        for (int i = 0; i < mediasBimestrais.length; i++) {
            System.out.println("Bimestre " + (i + 1) + ": " + mediasBimestrais[i]);
        }

        System.out.println("\nMédias Semestrais:");
        System.out.println("1º Semestre: " + mediasSemestrais[0]);
        System.out.println("2º Semestre: " + mediasSemestrais[1]);

        System.out.println("\nMédia Final: " + mediaFinal);
    }
}
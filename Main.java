import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random r = new Random();
        int[] v = new int[10];

        // preencher vetor
        for (int i = 0; i < 10; i++) {
            v[i] = r.nextInt(10) + 1;
        }

        // menor valor
        int menor = v[0];
        for (int i = 1; i < 10; i++) {
            if (v[i] < menor) {
                menor = v[i];
            }
        }

        System.out.println("Menor: " + menor);
    }
}
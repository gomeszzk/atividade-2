package guilhermegomesesamuelfelix;

import java.util.Random;
import java.util.Scanner;

public class ggnsflomago {

    public static void main(String[] args) {
        System.out.println("*************************************");
        System.out.println("*Guilherme Gomes Nunes e Samuel felix - 0024137 e 0023745");
        System.out.println("*Classe GGN - omago");
        System.out.println("*************************************");

        Scanner scanner = new Scanner(System.in);

        Random random = new Random();
        int numeroMagico = random.nextInt(5) + 1;

        int palpite = 0;

        while (palpite != numeroMagico) {
            System.out.print("Tente adivinhar o número mágico (entre 1 e 5): ");
            palpite = scanner.nextInt();

            if (palpite != numeroMagico) {
                System.out.println("O mago ri! Tente novamente...");
            }
        }

        System.out.println("Parabéns, mortal! Você descobriu o número mágico!");

        scanner.close();
    }
}
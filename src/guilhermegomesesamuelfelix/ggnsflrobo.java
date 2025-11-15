package guilhermegomesesamuelfelix;

import java.util.Scanner; 

public class ggnsflrobo {

    public static void main(String[] args) {
      
        System.out.println("*************************************");
        System.out.println("*Guilherme Gomes Nunes e Samuel felix - 0024137 e 0023745");
        System.out.println("*Classe GGN - robo ");
        System.out.println("*************************************");

   
        Scanner scanner = new Scanner(System.in);

     
        System.out.print("Digite o nome do robô: ");
        String nomeRobo = scanner.nextLine();

        
        System.out.print("Digite o número de voltas: ");
        int numeroDeVoltas = scanner.nextInt();

       
        for (int i = 1; i <= numeroDeVoltas; i++) {
            System.out.println(nomeRobo + " completou a volta " + i + "!");
        }

 
        System.out.println("Corrida finalizada! " + nomeRobo + " completou todas as voltas!");

       
        scanner.close();
    }
}

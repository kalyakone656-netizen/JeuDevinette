import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        int nombreSecret = (int)(Math.random() * 100) + 1;
        Scanner sc = new Scanner(System.in);
        int essais = 0;

        System.out.println("Le jeu a commencé !");
        System.out.println("Devine un nombre entre 1 et 100");

        while(essais < 10) {

            System.out.print("Entre un nombre : ");
            int choix = sc.nextInt();
            essais++;

            if(choix > nombreSecret) {
                System.out.println("superieur");
            } else if(choix < nombreSecret) {
                System.out.println("inferieur");
            } else {
                System.out.println("Bravo tu as gagné !");
                break;
            }
        }

        if(essais == 10) {
            System.out.println("Tu as perdu !");
        }
    }
}
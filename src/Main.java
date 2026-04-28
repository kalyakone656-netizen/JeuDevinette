import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        int nombreSecret = (int)(Math.random() * 100) + 1;
        Scanner sc = new Scanner(System.in);
        System.out.println("Le jeu a commencé !");
        System.out.println("Devine un nombre entre 1 et 100");
        while(true) {
            System.out.print("Entre un nombre : ");
            int choix = sc.nextInt();
            if(choix > nombreSecret) {
                System.out.println("superieur");
            } else if(choix < nombreSecret) {
                System.out.println("inferieur");
            }
            if(choix == nombreSecret) {
                System.out.println("Bravo tu as gagné !");
                break;
            }
            int essais = 0;

            while(essais < 10) {
                essais++;
            }
            if(essais == 10) {
                System.out.println("Tu as perdu !");
            }
        }

    }
}
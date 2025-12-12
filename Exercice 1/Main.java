import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print(" Envoie moi ta phrase mon frro : ");
        String texte = scanner.nextLine().toLowerCase();
        
        int nombreVoyelles = 0;
        String voyelles = "aeiouy";
        
        for (int i = 0; i < texte.length(); i++) {
            if (voyelles.indexOf(texte.charAt(i)) != -1) {
                nombreVoyelles++;
            }
        }
        
        System.out.println("Nombre de voyelles : " + nombreVoyelles);
        
        scanner.close();
    }
}
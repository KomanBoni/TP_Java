import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print(" Donne un nmbre n : ");
        int n = scanner.nextInt();
        
        System.out.println("Suite de Fibonacci jusqu'à " + n + " :");
        
        int first = 0;
        int second = 1;
        
        System.out.print(first + " ");
        
        if (n >= 1) {
            System.out.print(second + " ");
        }
        
        int next = first + second;
        
        while (next <= n) {
            System.out.print(next + " ");
            first = second;
            second = next;
            next = first + second;
        }
        
        System.out.println();
        scanner.close();
    }
}

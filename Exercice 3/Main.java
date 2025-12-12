public class Main {
    public static void main(String[] args) {
        Date date = new Date(15, 3, 2024);
        System.out.println(date);
        
        DateEvenement dateEvent = new DateEvenement(25, 12, 2024, "Noël");
        System.out.println(dateEvent);
    }
}
public class MainShape {
    public static void main(String[] args) {
        Circle c1, c2;
        c1 = new Circle(1, 1, 3);
        c2 = new Circle();
        
        System.out.println(c1.toString() + "\n" + c2.toString());
        
        // Test des méthodes setRadius et getRadius
        c2.setRadius(5);
        System.out.println("\nAprès setRadius(5) sur c2 :");
        System.out.println("Rayon de c2 : " + c2.getRadius());
        System.out.println(c2.toString());
    }
}


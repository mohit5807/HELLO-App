public class HelloAppUC3 {
    public static void main(String[] args) {

        // Assign name based on argument availability
        String name = (args.length > 0) ? args[0] : "World";

        // Display greeting
        System.out.println("Hello, " + name + "!");
    }
}
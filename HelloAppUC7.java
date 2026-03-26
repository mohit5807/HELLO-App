public class HelloAppUC7 {
    public static void main(String[] args) {

        // Check if arguments are provided
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {
            String names = String.join(", ", args);
            System.out.println("Hello, " + names + "!");
        }
    }

}

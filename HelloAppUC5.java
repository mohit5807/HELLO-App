public class HelloAppUC5{
    public static void main(String[] args) {

        // Default case
        if (args.length == 0) {
            System.out.println("Hello, World!");
            return;
        }

        // Build comma-separated names using enhanced for loop
        StringBuilder names = new StringBuilder();

        for (String name : args) {
            if (names.length() > 0) {
                names.append(", ");
            }
            names.append(name);
        }

        // Print final greeting
        System.out.println("Hello, " + names.toString() + "!");
    }

}

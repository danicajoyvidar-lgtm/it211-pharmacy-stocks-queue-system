public class Main {
    public static void main(String[] args) {
        try {
            new ConsoleMenu().run();
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
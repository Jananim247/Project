import java.util.*;
import java.util.logging.*;

public class BuilderPattern {
    private static final Logger LOGGER = Logger.getLogger("BuilderPattern");

    static class Pizza {
        private final String size;
        private final String cheese;
        private final List<String> toppings;

        private Pizza(String size, String cheese, List<String> toppings) {
            this.size = size;
            this.cheese = cheese;
            this.toppings = toppings;
        }

        @Override
        public String toString() {
            return "Pizza [" + size + ", Cheese=" + cheese + ", Toppings=" + toppings + "]";
        }

        static class Builder {
            private String size = "Medium";
            private String cheese = "Mozzarella";
            private final List<String> toppings = new ArrayList<>();

            public Builder setSize(String size) { this.size = size; return this; }
            public Builder setCheese(String cheese) { this.cheese = cheese; return this; }
            public Builder addTopping(String topping) { toppings.add(topping); return this; }
            public Pizza build() { return new Pizza(size, cheese, toppings); }
        }
    }

    public static void main(String[] args) {
        // Logging setup
        ConsoleHandler consoleHandler = new ConsoleHandler();
        consoleHandler.setLevel(Level.INFO);
        LOGGER.addHandler(consoleHandler);
        LOGGER.setUseParentHandlers(false);

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                System.out.println("\n--- Pizza Builder ---");
                System.out.println("1 - Build a pizza");
                System.out.println("0 - Exit");
                System.out.print("Choice: ");
                String choice = scanner.nextLine();
                switch (choice) {
                    case "1" -> {
                        Pizza.Builder builder = new Pizza.Builder();
                        System.out.print("Enter size (Small/Medium/Large): ");
                        String size = scanner.nextLine().trim();
                        if (!size.isEmpty()) builder.setSize(size);
                        System.out.print("Enter cheese type (default Mozzarella): ");
                        String cheese = scanner.nextLine().trim();
                        if (!cheese.isEmpty()) builder.setCheese(cheese);
                        while (true) {
                            System.out.print("Add topping (leave blank to finish): ");
                            String topping = scanner.nextLine().trim();
                            if (topping.isEmpty()) break;
                            builder.addTopping(topping);
                        }
                        Pizza pizza = builder.build();
                        System.out.println("Your pizza: " + pizza);
                        LOGGER.info("Pizza built: " + pizza);
                    }
                    case "0" -> running = false;
                    default -> System.out.println("Invalid option");
                }
            }
        }
        LOGGER.info("Pizza Builder exited.");
    }
}

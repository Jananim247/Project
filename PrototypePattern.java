import java.util.*;
import java.util.logging.*;

public class PrototypePattern {
    private static final Logger LOGGER = Logger.getLogger("PrototypePattern");

    static class GameCharacter implements Cloneable {
        private String name;
        private final String role;
        private int health;
        private int attack;

        public GameCharacter(String name, String role, int health, int attack) {
            this.name = Objects.requireNonNull(name);
            this.role = Objects.requireNonNull(role);
            this.health = health;
            this.attack = attack;
        }

        public GameCharacter clone() {
            try { return (GameCharacter) super.clone(); }
            catch (CloneNotSupportedException e) { throw new AssertionError(); }
        }

        public void setName(String name) { this.name = name; }
        public String toString() {
            return role + " " + name + " [HP=" + health + ", ATK=" + attack + "]";
        }
    }

    public static void main(String[] args) {
        // Logging setup
        ConsoleHandler consoleHandler = new ConsoleHandler();
        consoleHandler.setLevel(Level.INFO);
        LOGGER.addHandler(consoleHandler);
        LOGGER.setUseParentHandlers(false);

        Map<String, GameCharacter> prototypes = new HashMap<>();
        prototypes.put("warrior", new GameCharacter("PrototypeWarrior", "Warrior", 150, 50));
        prototypes.put("mage", new GameCharacter("PrototypeMage", "Mage", 100, 80));

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                System.out.println("\nCharacter Prototype Menu:");
                System.out.println("1 - Clone a Warrior");
                System.out.println("2 - Clone a Mage");
                System.out.println("0 - Exit");
                System.out.print("Choice: ");
                String choice = scanner.nextLine();

                switch (choice) {
                    case "1", "2" -> {
                        String key = choice.equals("1") ? "warrior" : "mage";
                        GameCharacter prototype = prototypes.get(key);
                        GameCharacter clone = prototype.clone();
                        System.out.print("Enter name for cloned character: ");
                        String name = scanner.nextLine().trim();
                        if (!name.isEmpty()) clone.setName(name);
                        System.out.println("Created: " + clone);
                        LOGGER.info("Cloned character: " + clone);
                    }
                    case "0" -> running = false;
                    default -> System.out.println("Invalid option");
                }
            }
        }
        LOGGER.info("Prototype Demo exited.");
    }
}

import java.util.*;
import java.util.logging.*;

public class CompositePattern {
    private static final Logger LOGGER = Logger.getLogger("CompositePattern");

    interface FSComponent { void show(int indent); String name(); }

    static class FileLeaf implements FSComponent {
        private final String name;
        public FileLeaf(String name) { this.name = Objects.requireNonNull(name); }
        public void show(int indent) { System.out.println(" ".repeat(indent) + "📄 " + name); }
        public String name() { return name; }
    }

    static class FolderComposite implements FSComponent {
        private final String name;
        private final List<FSComponent> children = new ArrayList<>();
        public FolderComposite(String name) { this.name = Objects.requireNonNull(name); }
        public void add(FSComponent c) { children.add(c); }
        public void show(int indent) {
            System.out.println(" ".repeat(indent) + "📁 " + name);
            for (FSComponent c : children) c.show(indent + 2);
        }
        public String name() { return name; }
    }

    public static void main(String[] args) {
        // Logging
        ConsoleHandler ch = new ConsoleHandler();
        ch.setLevel(Level.INFO);
        LOGGER.addHandler(ch);
        LOGGER.setUseParentHandlers(false);

        FolderComposite root = new FolderComposite("Root");

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                System.out.println("\n--- File System Menu ---");
                System.out.println("1 - Add file");
                System.out.println("2 - Add folder");
                System.out.println("3 - Show structure");
                System.out.println("0 - Exit");
                System.out.print("Choice: ");
                String choice = scanner.nextLine();
                switch (choice) {
                    case "1" -> {
                        System.out.print("Enter file name: ");
                        String fname = scanner.nextLine().trim();
                        if (!fname.isEmpty()) root.add(new FileLeaf(fname));
                        else System.out.println("File name cannot be empty.");
                    }
                    case "2" -> {
                        System.out.print("Enter folder name: ");
                        String fname = scanner.nextLine().trim();
                        if (!fname.isEmpty()) root.add(new FolderComposite(fname));
                        else System.out.println("Folder name cannot be empty.");
                    }
                    case "3" -> root.show(0);
                    case "0" -> running = false;
                    default -> System.out.println("Invalid option");
                }
            }
        }
        LOGGER.info("File System exited.");
    }
}

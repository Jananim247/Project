import java.util.*;
import java.util.logging.*;

public class ProxyPattern {
    private static final Logger LOGGER = Logger.getLogger("ProxyPattern");

    interface Image { void display(); }

    static class RealImage implements Image {
        private final String filename;
        public RealImage(String filename) {
            this.filename = Objects.requireNonNull(filename);
            loadFromDisk();
        }
        private void loadFromDisk() {
            System.out.println("Loading " + filename + " from disk...");
            try { Thread.sleep(300); } catch (InterruptedException ignored) {}
            LOGGER.info("Loaded image: " + filename);
        }
        public void display() { System.out.println("Displaying " + filename); }
    }

    static class ImageProxy implements Image {
        private final String filename;
        private RealImage realImage;
        public ImageProxy(String filename) { this.filename = filename; }
        public void display() {
            if (realImage == null) realImage = new RealImage(filename);
            realImage.display();
        }
    }

    public static void main(String[] args) {
        // Logging
        ConsoleHandler ch = new ConsoleHandler();
        ch.setLevel(Level.INFO);
        LOGGER.addHandler(ch);
        LOGGER.setUseParentHandlers(false);

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                System.out.println("\n--- Lazy Image Viewer ---");
                System.out.println("1 - Display an image");
                System.out.println("0 - Exit");
                System.out.print("Choice: ");
                String choice = scanner.nextLine();
                switch (choice) {
                    case "1" -> {
                        System.out.print("Enter image filename: ");
                        String filename = scanner.nextLine().trim();
                        if (!filename.isEmpty()) {
                            Image img = new ImageProxy(filename);
                            img.display();
                        } else System.out.println("Filename cannot be empty.");
                    }
                    case "0" -> running = false;
                    default -> System.out.println("Invalid option");
                }
            }
        }
        LOGGER.info("Lazy Image Viewer exited.");
    }
}

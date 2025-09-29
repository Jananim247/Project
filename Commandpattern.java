import java.util.Objects;
import java.util.Scanner;
import java.util.concurrent.*;
import java.util.logging.*;

public class Commandpattern {

    private static final Logger LOGGER = Logger.getLogger("CommandPattern");

    interface Command {
        void execute();
    }

    static class Light {
        private final String id;
        private boolean on = false;

        public Light(String id) {
            this.id = Objects.requireNonNull(id);
        }

        public void turnOn() {
            on = true;
            LOGGER.info("Light " + id + " turned ON");
        }

        public void turnOff() {
            on = false;
            LOGGER.info("Light " + id + " turned OFF");
        }

        public boolean isOn() {
            return on;
        }
    }

    static class LightOnCommand implements Command, Runnable {
        private final Light light;

        public LightOnCommand(Light light) {
            this.light = Objects.requireNonNull(light);
        }

        @Override
        public void execute() {
            light.turnOn();
        }

        @Override
        public void run() {
            execute();
        }
    }

    static class LightOffCommand implements Command, Runnable {
        private final Light light;

        public LightOffCommand(Light light) {
            this.light = Objects.requireNonNull(light);
        }

        @Override
        public void execute() {
            light.turnOff();
        }

        @Override
        public void run() {
            execute();
        }
    }

    public static void main(String[] args) {
        // Setup simple console logging
        ConsoleHandler consoleHandler = new ConsoleHandler();
        consoleHandler.setLevel(Level.INFO);
        LOGGER.addHandler(consoleHandler);
        LOGGER.setUseParentHandlers(false);

        Light livingRoomLight = new Light("LivingRoom");

        ExecutorService executor = Executors.newSingleThreadExecutor();

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                System.out.println("\n--- Smart Home Command Menu ---");
                System.out.println("1 - Turn ON light");
                System.out.println("2 - Turn OFF light");
                System.out.println("0 - Exit");
                System.out.print("Enter choice: ");

                String choice = scanner.nextLine();
                switch (choice) {
                    case "1":
                        executor.submit(new LightOnCommand(livingRoomLight));
                        break;
                    case "2":
                        executor.submit(new LightOffCommand(livingRoomLight));
                        break;
                    case "0":
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Unexpected error: " + e.getMessage(), e);
        } finally {
            executor.shutdown();
            try {
                if (!executor.awaitTermination(2, TimeUnit.SECONDS)) {
                    executor.shutdownNow();
                }
            } catch (InterruptedException e) {
                executor.shutdownNow();
                Thread.currentThread().interrupt();
            }
            LOGGER.info("Smart Home Command Pattern Demo exited.");
        }
    }
}

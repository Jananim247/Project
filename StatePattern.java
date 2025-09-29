import java.util.Scanner;
import java.util.logging.*;

public class StatePattern {
    private static final Logger LOGGER = Logger.getLogger("StatePattern");

    interface State {
        void handle();
        State next();
        String name();
    }

    static class Red implements State {
        public void handle() { LOGGER.info("🔴 Stop!"); }
        public State next() { return new Green(); }
        public String name() { return "RED"; }
    }

    static class Green implements State {
        public void handle() { LOGGER.info("🟢 Go!"); }
        public State next() { return new Yellow(); }
        public String name() { return "GREEN"; }
    }

    static class Yellow implements State {
        public void handle() { LOGGER.info("🟡 Caution!"); }
        public State next() { return new Red(); }
        public String name() { return "YELLOW"; }
    }

    static class TrafficLight {
        private State state = new Red();

        public void show() { state.handle(); }
        public void change() { state = state.next(); }
        public String currentState() { return state.name(); }
    }

    public static void main(String[] args) {
        // Logging setup
        ConsoleHandler consoleHandler = new ConsoleHandler();
        consoleHandler.setLevel(Level.INFO);
        LOGGER.addHandler(consoleHandler);
        LOGGER.setUseParentHandlers(false);

        TrafficLight light = new TrafficLight();
        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                System.out.println("\nTraffic Light Menu:");
                System.out.println("1 - Show current state");
                System.out.println("2 - Change to next state");
                System.out.println("0 - Exit");
                System.out.print("Choice: ");
                String choice = scanner.nextLine();
                switch (choice) {
                    case "1" -> System.out.println("Current State: " + light.currentState());
                    case "2" -> {
                        light.change();
                        System.out.println("Changed to: " + light.currentState());
                    }
                    case "0" -> running = false;
                    default -> System.out.println("Invalid option");
                }
            }
        }
        LOGGER.info("Traffic Light exited.");
    }
}

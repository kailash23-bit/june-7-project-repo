import java.util.ArrayList;
import java.util.Scanner;

public class AIAgent {

    private ArrayList<String> memory = new ArrayList<>();

    // Perception (Input)
    public String perceive(String userInput) {
        return userInput;
    }

    // Memory
    public void remember(String information) {
        memory.add(information);
    }

    // Reasoning
    public String reason(String data) {
        data = data.toLowerCase();

        if (data.contains("hello") || data.contains("hi")) {
            return "GREETING";
        } else if (data.contains("weather")) {
            return "WEATHER";
        } else if (data.contains("bye")) {
            return "EXIT";
        } else {
            return "GENERAL";
        }
    }

    // Decision Making
    public String decide(String intent) {
        switch (intent) {
            case "GREETING":
                return "Hello! How can I help you today?";

            case "WEATHER":
                return "I cannot check live weather, but you can connect me to a weather API.";

            case "GENERAL":
                return "I understand your request. Tell me more.";

            case "EXIT":
                return "Goodbye! Have a great day.";

            default:
                return "Sorry, I didn't understand.";
        }
    }

    // Action (Output)
    public void act(String response) {
        System.out.println("Agent: " + response);
    }

    // Complete Agent Cycle
    public void run(String userInput) {
        String data = perceive(userInput);
        remember(data);

        String intent = reason(data);
        String response = decide(intent);

        act(response);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AIAgent agent = new AIAgent();

        System.out.println("=== Simple AI Agent ===");

        while (true) {
            System.out.print("You: ");
            String input = scanner.nextLine();

            agent.run(input);

            if (input.equalsIgnoreCase("bye")) {
                break;
            }
        }

        scanner.close();
    }
}
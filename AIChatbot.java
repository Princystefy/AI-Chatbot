import java.util.Scanner;

public class AIChatbot {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String message;

        System.out.println("================================");
        System.out.println(" AI CHATBOT");
        System.out.println("================================");
        System.out.println("Hello! I am your chatbot.");
        System.out.println("Type 'bye' to exit.");

        while (true) {

            System.out.print("\nYou: ");
            message = sc.nextLine().toLowerCase();

            if (message.contains("hello") ||
                message.contains("hi")) {

                System.out.println("Bot: Hello! How can I help you?");
            }

            else if (message.contains("your name")) {

                System.out.println("Bot: My name is AI Chatbot.");
            }

            else if (message.contains("how are you")) {

                System.out.println("Bot: I am fine! Thank you.");
            }

            else if (message.contains("java")) {

                System.out.println("Bot: Java is a popular programming language.");
            }

            else if (message.contains("help")) {

                System.out.println("Bot: Sure! Ask me a question.");
            }

            else if (message.contains("bye")) {

                System.out.println("Bot: Goodbye! Have a nice day.");
                break;
            }

            else {

                System.out.println("Bot: Sorry, I don't understand.");
            }
        }

        sc.close();
    }
}


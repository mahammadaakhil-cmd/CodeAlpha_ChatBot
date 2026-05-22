import java.util.Scanner;

public class ChatBot {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Java ChatBot Started");

        while (true) {

            System.out.print("You: ");
            String userInput = sc.nextLine().toLowerCase();

            if (userInput.equals("hello")) {
                System.out.println("Bot: Hi!");
            }

            else if (userInput.equals("how are you")) {
                System.out.println("Bot: I am fine.");
            }

            else if (userInput.equals("bye")) {
                System.out.println("Bot: Goodbye!");
                break;
            }
            else if (userInput.equals("i love you")) {
                System.out.println("Bot: I hate you");
            }

            else {
                System.out.println("Bot: I don't understand.");
            }
        }

        sc.close();
    }
}
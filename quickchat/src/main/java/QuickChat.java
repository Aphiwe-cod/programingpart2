import java.util.Scanner;

public class QuickChat {
    private static Scanner scanner = new Scanner(System.in);
    private static boolean isLoggedIn = false;

    public static void main(String[] args) {
        System.out.println("Welcome to QuickChat.");
        
        // Simple login simulation as required
        login();

        if (isLoggedIn) {
            runMenu();
        }
    }

    private static void login() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        
        // For this task, we assume any non-empty login is successful
        if (!username.isEmpty() && !password.isEmpty()) {
            isLoggedIn = true;
            System.out.println("Login successful!");
        } else {
            System.out.println("Login failed. Please try again.");
        }
    }

    private static void runMenu() {
        boolean quit = false;
        while (!quit) {
            System.out.println("\n--- Menu ---");
            System.out.println("1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Quit");
            System.out.print("Choose an option: ");
            
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    handleSendMessages();
                    break;
                case "2":
                    System.out.println("Coming Soon.");
                    break;
                case "3":
                    quit = true;
                    System.out.println("Total messages sent: " + Message.returnTotalMessages());
                    System.out.println("Exiting QuickChat. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void handleSendMessages() {
        System.out.print("How many messages do you wish to enter? ");
        int count;
        try {
            count = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number.");
            return;
        }

        for (int i = 0; i < count; i++) {
            System.out.println("\nEntering details for message " + (i + 1) + ":");
            Message msg = new Message();
            msg.setNumMessagesSent(i);

            // Recipient
            while (true) {
                System.out.print("Enter Recipient Cell Number: ");
                String recipient = scanner.nextLine();
                msg.setRecipient(recipient);
                String result = msg.checkRecipientCell();
                System.out.println(result);
                if (result.equals("Cell phone number successfully captured.")) break;
            }

            // Message Content
            while (true) {
                System.out.print("Enter Message (max 250 chars): ");
                String content = scanner.nextLine();
                msg.setMessageContent(content);
                String result = msg.checkMessageContent();
                if (result.equals("Message ready to send.")) {
                    System.out.println("Message sent");
                    break;
                } else {
                    System.out.println(result);
                }
            }

            msg.createMessageHash();

            // Send/Store/Discard
            System.out.println("\nOptions:");
            System.out.println("1) Send Message");
            System.out.println("2) Store Message to send later");
            System.out.println("0) Disregard Message");
            System.out.print("Choice: ");
            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                Message.storeMessage(msg);
                System.out.println("Message successfully sent.");
                displayMessageDetails(msg);
            } else if (choice.equals("2")) {
                Message.storeMessage(msg);
                System.out.println("Message successfully stored.");
            } else if (choice.equals("0")) {
                System.out.println("Message disregarded.");
            } else {
                System.out.println("Invalid choice, message disregarded.");
            }
        }
        
        System.out.println("\nAll messages processed.");
    }

    private static void displayMessageDetails(Message msg) {
        System.out.println("\n--- Message Details ---");
        System.out.println("Message ID: " + msg.getMessageID());
        System.out.println("Message Hash: " + msg.getMessageHash());
        System.out.println("Recipient: " + msg.getRecipient());
        System.out.println("Message: " + msg.getMessageContent());
    }
}

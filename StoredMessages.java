
import java.util.ArrayList;
import java.util.Scanner;

public class StoredMessages {

    static ArrayList<String> recipients = new ArrayList<>();
    static ArrayList<String> messages = new ArrayList<>();
    static ArrayList<String> messageIDs = new ArrayList<>();
    static ArrayList<String> messageHashes = new ArrayList<>();

    public static void main(String[] args) {

        // Sample data
        try (Scanner scanner = new Scanner(System.in)) {
            // Sample data
            recipients.add("+27123456789");
            messages.add("Hello, how are you?");
            messageIDs.add("MSG001");
            messageHashes.add("AB001");
            
            recipients.add("+27876543210");
            messages.add("Meeting starts at 10am tomorrow.");
            messageIDs.add("MSG002");
            messageHashes.add("CD002");
            
            recipients.add("+27111222333");
            messages.add("Please submit your assignment before Friday.");
            messageIDs.add("MSG003");
            messageHashes.add("EF003");
            
            int choice;
            
            do {
                
                System.out.println("\n===== STORED MESSAGES MENU =====");
                System.out.println("1. Display Senders and Recipients");
                System.out.println("2. Display Longest Message");
                System.out.println("3. Search Message ID");
                System.out.println("4. Search Recipient");
                System.out.println("5. Delete Message Using Hash");
                System.out.println("6. Display Full Report");
                System.out.println("0. Exit");
                
                System.out.print("Choose an option: ");
                choice = scanner.nextInt();
                scanner.nextLine();
                
                switch (choice) {
                    
                    case 1 -> displaySendersAndRecipients();
                        
                    case 2 -> displayLongestMessage();
                        
                    case 3 -> {
                        System.out.print("Enter Message ID: ");
                        String id = scanner.nextLine();
                        searchMessageID(id);
                    }
                        
                    case 4 -> {
                        System.out.print("Enter Recipient Number: ");
                        String recipient = scanner.nextLine();
                        searchRecipient(recipient);
                    }
                        
                    case 5 -> {
                        System.out.print("Enter Message Hash: ");
                        String hash = scanner.nextLine();
                        deleteMessage(hash);
                    }
                        
                    case 6 -> displayReport();
                        
                    case 0 -> System.out.println("Program Ended.");
                        
                    default -> System.out.println("Invalid Choice.");
                }
                
            } while (choice != 0);
        }
    }

    // 2(a)
    public static void displaySendersAndRecipients() {

        System.out.println("\nStored Recipients:");

        for (String recipient : recipients) {
            System.out.println(recipient);
        }
    }

    // 2(b)
    public static void displayLongestMessage() {

        String longest = "";

        for (String msg : messages) {

            if (msg.length() > longest.length()) {
                longest = msg;
            }
        }

        System.out.println("\nLongest Message:");
        System.out.println(longest);
    }

    // 2(c)
    public static void searchMessageID(String id) {

        for (int i = 0; i < messageIDs.size(); i++) {

            if (messageIDs.get(i).equalsIgnoreCase(id)) {

                System.out.println("\nRecipient: " + recipients.get(i));
                System.out.println("Message: " + messages.get(i));
                return;
            }
        }

        System.out.println("Message ID not found.");
    }

    // 2(d)
    public static void searchRecipient(String recipient) {

        boolean found = false;

        for (int i = 0; i < recipients.size(); i++) {

            if (recipients.get(i).equalsIgnoreCase(recipient)) {

                System.out.println("\nMessage Found:");
                System.out.println(messages.get(i));
                found = true;
            }
        }

        if (!found) {
            System.out.println("No messages found.");
        }
    }

    // 2(e)
    public static void deleteMessage(String hash) {

        for (int i = 0; i < messageHashes.size(); i++) {

            if (messageHashes.get(i).equalsIgnoreCase(hash)) {

                messageHashes.remove(i);
                messageIDs.remove(i);
                recipients.remove(i);
                messages.remove(i);

                System.out.println("Message successfully deleted.");
                return;
            }
        }

        System.out.println("Message hash not found.");
    }

    // 2(f)
    public static void displayReport() {

        System.out.println("\n===== FULL MESSAGE REPORT =====");

        for (int i = 0; i < messages.size(); i++) {

            System.out.println("Message ID: " + messageIDs.get(i));
            System.out.println("Message Hash: " + messageHashes.get(i));
            System.out.println("Recipient: " + recipients.get(i));
            System.out.println("Message: " + messages.get(i));
            System.out.println("--------------------------------");
        }
    }
}
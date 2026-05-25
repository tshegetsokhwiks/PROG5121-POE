import java.util.Scanner;

public class QuickChat {
    public static void main(String[] args) {
        // Create a Scanner object to read input from the user
        Scanner scanner = new Scanner(System.in);
        
        // --- Requirement 1: User Login ---
        System.out.println("--- Login ---");
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        
        boolean isLoggedIn = false;
        
        // Check if the user entered both a username and password to simulate a successful login
        if (!username.isEmpty() && !password.isEmpty()) {
            isLoggedIn = true;
            System.out.println("Login successful!\n");
        } else {
            System.out.println("Login failed. You must log in to use QuickChat.");
            // Exit the program early if login fails
            System.exit(0); 
        }

        // Only proceed to the main application if the user is logged in
        if (isLoggedIn) {
            // --- Requirement 2: Welcome Message ---
            System.out.println("Welcome to QuickChat.");
            
            // --- Requirement 5: Define message limit at the start ---
            System.out.print("How many messages do you wish to enter today? ");
            int messageCount = scanner.nextInt();
            
            // Consume the leftover newline character after reading an integer
            scanner.nextLine(); 

            // Variable to control the main menu loop
            boolean isRunning = true;
            
            // --- Requirement 4: Loop until 'quit' is selected ---
            while (isRunning) {
                // --- Requirement 3: Numeric Menu ---
                System.out.println("\nPlease choose a feature:");
                System.out.println("1) Send Messages");
                System.out.println("2) Show recently sent messages");
                System.out.println("3) Quit");
                System.out.print("Select an option (1-3): ");
                
                // Read the user's menu choice
                int choice = scanner.nextInt();
                scanner.nextLine(); 
                
                // Process the user's choice using a switch statement
                switch (choice) {
                    case 1:
                        System.out.println("\n--- Send Messages ---");
                        // Loop exactly the number of times the user defined at the start
                        for (int i = 0; i < messageCount; i++) {
                            System.out.print("Enter message " + (i + 1) + " of " + messageCount + ": ");
                            String message = scanner.nextLine();
                            System.out.println("Message saved: " + message);
                        }
                        break;
                        
                    case 2:
                        // --- Requirement 3b: In-development feature ---
                        System.out.println("Coming Soon.");
                        break;
                        
                    case 3:
                        // --- Requirement 3c & 4: Quit the application ---
                        System.out.println("Logging out. Goodbye!");
                        // Set the boolean to false to break the while loop
                        isRunning = false; 
                        break;
                        
                    default:
                        // Handle invalid menu inputs
                        System.out.println("Invalid option. Please choose 1, 2, or 3.");
                }
            }
        }
        
        // Close the scanner to prevent memory leaks
        scanner.close();
    }
}

package ciphercode;

import java.util.Scanner;

public class Ciphercode {
    private static int idCounter = 1001;
    private static Scanner scanner = new Scanner(System.in);

    private static MessageEncoder encoder = new MessageEncoder();
    private static LinkedList messageList = new LinkedList();
    private static HashTable messageMap = new HashTable();
    private static Stack undoStack = new Stack();
    //private static MessageManager manager = new MessageManager(messageList, messageMap, undoStack, encoder);

    public static void main(String[] args) {
        boolean running = true;

        System.out.println("=========================================================");
        System.out.println("   Welcome to the CipherCode [Secret Agent Code App]   ");
        System.out.println("=========================================================");

        while (running) {
            displayMainMenu();
            int choice = getValidIntInput("Select an option (1-4): ");

            switch (choice) {
                case 1:
                    createNewMessage();
                    break;
                case 2:
                    viewSavedMessages();
                    break;
                case 3:
                    searchMessage();
                    break;
                case 4:
                    System.out.println("\nExiting program. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("\n[Error] Invalid option. Please enter a number between 1 and 4.");
            }
        }
        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n--- MAIN MENU ---");
        // manager.viewSavedMessages();

        System.out.println("1. Create New Encoded Message");
        System.out.println("2. View Saved Messages");
        System.out.println("3. Search Message");
        System.out.println("4. Exit");
    }

    private static String generateUniqueID() {
        return "MSG-" + idCounter;
    }

    // Option 1: Create new encoded message
    private static void createNewMessage() {
        System.out.println("\n--- CREATE NEW MESSAGE ---");
        String newID = generateUniqueID();
        System.out.println("Generated Message ID: " + newID);

        String originalMessage;
        while (true) {
            System.out.print("Enter your message: ");
            originalMessage = scanner.nextLine();

            if (encoder.validateInput(originalMessage)) {
                originalMessage = originalMessage.trim();
                break;
            }
            System.out.println("[Error] Message cannot be empty. Please try again.");
        }

        // Preview encoded result before saving
        String encodedPreview = encoder.encodeMessage(originalMessage);
        System.out.println("\nEncoded Result: " + encodedPreview);

        System.out.print("Save this message? (Y/N): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("Y")) {
            idCounter++; //increament after save
            
            // manager.createNewMessage(newID, originalMessage);

            // Temporary confirmation while waiting for data structure files
            Message msg = new Message(newID, originalMessage, encodedPreview);
            System.out.println("[Temp] Created message:\n" + msg);
        } else {
            System.out.println("Message discarded.");
        }
    }

    // Option 2: View saved messages
    private static void viewSavedMessages() {
        System.out.println("\n--- VIEW SAVED MESSAGES ---");

        // waiting for part org lain
        /*
        manager.viewSavedMessages();

        System.out.print("\nEnter Message ID to view/manage (or press Enter to go back): ");
        String selectedID = scanner.nextLine().trim();

        if (!selectedID.isEmpty()) {
            Message msg = manager.searchMessage(selectedID);
            if (msg != null) {
                handleMessageActions(msg);
            }
        }
        */
        System.out.println("[Info] Waiting for LinkedList, HashTable, and Stack files.");
    }

    // Option 3: Search message by ID
    private static void searchMessage() {
        System.out.println("\n--- SEARCH MESSAGE ---");
        System.out.print("Enter Message ID (e.g., MSG-1001): ");
        String messageID = scanner.nextLine().trim();

        if (!encoder.validateInput(messageID)) {
            System.out.println("[Error] Search ID cannot be empty.");
            return;
        }

        /*
        Message found = manager.searchMessage(messageID);
        if (found != null) {
            System.out.println("\n" + found);
            System.out.print("Manage this message? (Y/N): ");
            if (scanner.nextLine().trim().equalsIgnoreCase("Y")) {
                handleMessageActions(found);
            }
        }
        */
        System.out.println("[Info] Waiting for LinkedList, HashTable, and Stack files.");
    }

    // Submenu: Edit / Undo / Delete
    /*
    private static void handleMessageActions(Message msg) {
        boolean managing = true;
        while (managing) {
            System.out.println("\n--- MESSAGE DETAILS ---");
            System.out.println(msg);
            System.out.println("\nSelect an Action:");
            System.out.println("1. Edit Message");
            System.out.println("2. Undo Last Edit");
            System.out.println("3. Delete Message");
            System.out.println("4. Back to Main Menu");

            int action = getValidIntInput("Enter action (1-4): ");
            switch (action) {
                case 1:
                    System.out.print("Enter updated message: ");
                    String newText = scanner.nextLine().trim();
                    manager.editMessage(msg.getMessageID(), newText);
                    break;
                case 2:
                    manager.undoEdit(msg.getMessageID());
                    break;
                case 3:
                    System.out.print("Confirm Deletion? (Y/N): ");
                    if (scanner.nextLine().trim().equalsIgnoreCase("Y")) {
                        if (manager.deleteMessage(msg.getMessageID())) {
                            managing = false;
                        }
                    }
                    break;
                case 4:
                    managing = false;
                    break;
                default:
                    System.out.println("[Error] Invalid action. Please choose 1-4.");
            }
        }
    }
    */

    private static int getValidIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("[Error] Please enter a valid number.");
            }
        }
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ciphercode;

/**
 *
 * @author ASUS
 */
public class MessageManager {
    private final LinkedList messageList;
    private final HashTable messageMap;
    private final Stack undoStack;
    private final MessageEncoder encoder;

    public MessageManager(LinkedList messageList, HashTable messageMap, Stack undoStack, MessageEncoder encoder) {
        this.messageList = messageList;
        this.messageMap = messageMap;
        this.undoStack = undoStack;
        this.encoder = encoder;
    }

    // Create a new encoded message and store it in both LinkedList and HashTable
    public Message createNewMessage(String messageID, String originalText) {
        if (!encoder.validateInput(originalText)) {
            System.out.println("Invalid message");
            return null;
        }

        String encodedText = encoder.encodeMessage(originalText);
        Message newMessage = new Message(messageID, originalText, encodedText);

        messageList.insert(newMessage);
        messageMap.insert(newMessage);

        System.out.println("Message saved successfully");
        return newMessage;
    }

    // Display all saved messages via LinkedList traversal
    public void viewSavedMessages() {
        messageList.displayAll();
    }

    // Search for a saved message using its unique ID via HashTable
    public Message searchMessage(String messageID) {
        Message found = messageMap.searchByID(messageID);
        if (found != null) {
            System.out.println("Message found");
        } else {
            System.out.println("Message not found");
        }
        return found;
    }

    // Edit an existing message, push old text to UndoStack, and update both structures
    public boolean editMessage(String messageID, String newOriginalText) {
        if (!encoder.validateInput(newOriginalText)) {
            System.out.println("Invalid message");
            return false;
        }

        Message oldMessage = messageMap.searchByID(messageID);
        if (oldMessage == null) {
            System.out.println("Message not found");
            return false;
        }

        // Save previous original text for undo
        undoStack.push(oldMessage.getOriginalText());

        String newEncodedText = encoder.encodeMessage(newOriginalText);
        oldMessage.setOriginalText(newOriginalText);
        oldMessage.setEncodedText(newEncodedText);

        messageList.update(messageID, newOriginalText, newEncodedText);
        messageMap.update(messageID, newOriginalText, newEncodedText);

        System.out.println("Changes saved successfully");
        return true;
    }

    // Undo the latest edit using the Stack and restore in both structures
    public boolean undoEdit(String messageID) {
        if (undoStack.isEmpty()) {
            System.out.println("No previous version available");
            return false;
        }

        String prevOriginal = undoStack.pop();
        String prevEncoded = encoder.encodeMessage(prevOriginal);

        Message msg = messageMap.searchByID(messageID);
        if (msg != null) {
            msg.setOriginalText(prevOriginal);
            msg.setEncodedText(prevEncoded);
            messageList.update(messageID, prevOriginal, prevEncoded);
            messageMap.update(messageID, prevOriginal, prevEncoded);
            System.out.println("Previous message version restored");
            return true;
        }

        return false;
    }

    // Delete a message from both HashTable and LinkedList
    public boolean deleteMessage(String messageID) {
        boolean deletedFromMap = messageMap.delete(messageID);
        boolean deletedFromList = messageList.delete(messageID);

        if (deletedFromMap && deletedFromList) {
            System.out.println("Message deleted successfully");
            return true;
        }

        System.out.println("Message not found");
        return false;
    }
}


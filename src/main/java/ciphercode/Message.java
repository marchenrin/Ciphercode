/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ciphercode;
/**
 *
 * @author farwon imut
 */
public class Message {
    private String messageID;
    private String originalText;
    private String encodedText;

    // Constructor
    public Message(String messageID, String originalText, String encodedText) {
        this.messageID = messageID;
        this.originalText = originalText;
        this.encodedText = encodedText;
    }

    // Getters
    public String getMessageID() {
        return messageID;
    }

    public String getOriginalText() {
        return originalText;
    }

    public String getEncodedText() {
        return encodedText;
    }

    // Setters (used when editing or undoing a message)
    public void setOriginalText(String originalText) {
        this.originalText = originalText;
    }

    public void setEncodedText(String encodedText) {
        this.encodedText = encodedText;
    }

    // Helper method to display message details cleanly
    @Override
    public String toString() {
        return "ID: " + messageID + "\n" +
               "Original Message: " + originalText + "\n" +
               "Encoded Message:  " + encodedText;
    }
}
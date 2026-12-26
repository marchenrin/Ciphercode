/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ciphercode;

/**
 *
 * @author ASUS
 */
public class MessageEncoder {
    // Validate that the input is not null or empty
    public boolean validateInput(String input) {
        if (input == null || input.trim().isEmpty()) {
            return false;
        }
        return true;
    }

    // Encode a single word: move the first letter to the end and append 'y'
    private String encodeWord(String word) {
        if (word.isEmpty()) {
            return "";
        }
        char firstLetter = word.charAt(0);
        String remainingLetters = word.substring(1);
        return remainingLetters + firstLetter + "y";
    }

    // Encode an entire message (supports multi-word input)
    public String encodeMessage(String rawText) {
        if (!validateInput(rawText)) {
            return "";
        }

        // Split the message into words using one or more spaces as the delimiter
        String[] words = rawText.trim().split(" ");
        StringBuilder encodedMessage = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            encodedMessage.append(encodeWord(words[i]));
            // Add a space between encoded words, except after the last word
            if (i < words.length - 1) {
                encodedMessage.append(" ");
            }
        }

        return encodedMessage.toString();
    }
}

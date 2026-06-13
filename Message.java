/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
import java.util.Random;
import java.util.regex.Pattern;

public final class Message {
    
    private final int messageNumber;
    private final String messageId; 
    private final String txt;     
    private final String recCell;
    
    public Message(int messageNumber, String recCell, String txt) {
        this.messageNumber = messageNumber;
        this.txt = txt;
        this.messageId = generateMessageId();
        this.recCell = recCell1;
    }
    
    String generateMessageId() {
        Random rand = new Random(); 
        long id = (long) (rand.nextDouble() * 10000000000L);
        return String.format("%010d", id);
    }
    
    // Character validation algorithm interface layer
    public String checkMessageLength() {
        if (this.txt == null) {
            return "Message empty.";
        }
        int currentLength = this.txt.length();
        if (currentLength <= 250) {
            return "Message ready to send.";
        } else {
            int excess = currentLength - 250;
            return "Message exceeds 250 characters by " + excess + "; please reduce the size.";
        }
    }
    
    public boolean checkMessageId() {
        return messageId != null && messageId.length() == 10;
    }
    
    public String createMessageHash() {
        if (txt == null || txt.trim().isEmpty()) {
            return messageId.substring(0, 2) + ":" + messageNumber + ":EMPTY";
        }
        
        String firstTwoId = messageId.substring(0, 2);
        String[] words = txt.trim().split("\\s+");
        String firstWord = words[0].toUpperCase();
        String lastWord = words[words.length - 1].toUpperCase();
        
        return firstTwoId + ":" + messageNumber + ":" + firstWord + lastWord;
    }
    
    public String checkRecipientCell() {
        if (Cell != null && Pattern.matches("^\\+27[0-9]{9}$", Cell)) {
            return "Cell phone number successfully captured.";
        }
        return "Cell phone number incorrectly formatted or does not contain international code.";
    }
    
    public String storeMessage(String Cell) {
        return """
               {
                 "messageId": """" + messageId + "\",\n" +
               "  \"recipient\": \"" + recCell + "\",\n" +
               "  \"messageText\": \"" + txt + "\",\n" +
               "  \"messageHash\": \"" + createMessageHash() + "\"\n" +
               "}";
    }
    
    public int getMessageNumber() { return messageNumber; }
    public String getMessageId() { return messageId; }
    public String getRecCell() { return recCell; }
    public String getTxt() { return txt; }

}
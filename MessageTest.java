/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchat;

/**
 *
 * @author Maesgo
 */
import org.junit.Test;
import static org.junit.Assert.*;
    
public class MessageTest {
    
    //Test1
    @Test
    public void testChcekMessageID_Valid() {
       
        Message msg = new Message("+27765460403", "Hello");
        assertTrue("Message ID should be valid if <= 10 characters", msg.checkMessageID());
    }
    
    @Test
    public void testCheckMessagesID_Invalid() {
        Message msg = new Messages("+27765460403", "Hello");
        assertTrue(msg.getMessageID().length() <= 10);
        
        @Test
        public void testCheckRecipientCell_Valid() {
        Message msg = new Message("+27765460403", "Hello");
        String result = msg.checkRecipientCell();
        assertEquals("Cell phone number successfully captured.", result);
    }
        
        @Test
        public void testCheckRecipientCell_Invalid() {
        Message msg = new Message("0765460403", "Hello");
        String result = msg.checkRecipientCell();
        assertEquals("Cell number is incorrectly formatted or does not contain an international code. Please correct the number and try again.", result);
    }
        
        @Test
        public void testCheckRecipientCell_TooLong() {
        Message msg = new Message("+27765460403567", "Hello");
        String result = msg.checkRecipientCell();
        assertEquals("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.", result);
    }
    }
}

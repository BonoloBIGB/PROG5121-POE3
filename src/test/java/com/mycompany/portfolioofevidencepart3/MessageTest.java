/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.portfolioofevidencepart3;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
public class MessageTest {
    
    public MessageTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of getMessageID method, of class Message.
     */
    
    @Test
    public void testCheckMessageID() {
        Message msg = new Message("+27834557896",
                "Did you get the cake?",
                1);

        assertTrue(msg.checkMessageID());
    }

    @Test
    public void testValidRecipientCell() {
        Message msg = new Message("+27834557896",
                "Hello",
                1);

        String expected = "Cell phone number successfully captured.";

        assertEquals(expected, msg.checkRecipientCell());
    }

    @Test
    public void testInvalidRecipientCell() {
        Message msg = new Message("0834557896",
                "Hello",
                1);

        String expected =
                "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";

        assertEquals(expected, msg.checkRecipientCell());
    }

    @Test
    public void testMessageLengthValid() {
        Message msg = new Message("+27834557896",
                "Short message",
                1);

        assertEquals("Message ready to send.",
                msg.checkMessageLength());
    }

    @Test
    public void testMessageLengthTooLong() {

        String longMessage = "A".repeat(251);

        Message msg = new Message("+27834557896",
                longMessage,
                1);

        assertEquals(
                "Message exceeds 250 characters by 1; please reduce the size.",
                msg.checkMessageLength());
    }

    @Test
    public void testCreateMessageHash() {

        Message msg = new Message(
                "+27834557896",
                "Did you get the cake",
                1);

        String hash = msg.getMessageHash();

        assertNotNull(hash);
        assertTrue(hash.contains(":1:"));
    }

    @Test
    public void testSendMessage() {

        Message msg = new Message(
                "+27834557896",
                "Hello",
                1);

        String result = msg.SentMessage(1);

        assertEquals("Message successfully sent.", result);
        assertEquals("Sent", msg.getFlag());
    }

    @Test
    public void testStoreMessage() {

        Message msg = new Message(
                "+27834557896",
                "Store this message",
                1);

        String result = msg.SentMessage(3);

        assertEquals("Message successfully stored.", result);
        assertEquals("Stored", msg.getFlag());
    }

    @Test
    public void testDisregardMessage() {

        Message msg = new Message(
                "+27834557896",
                "Ignore this message",
                1);

        String result = msg.SentMessage(2);

        assertEquals("Press 0 to delete the message.", result);
        assertEquals("Disregard", msg.getFlag());
    }

    @Test
    public void testReturnTotalMessages() {

        int before = Message.returnTotalMessages();

        Message msg = new Message(
                "+27834557896",
                "Hello",
                1);

        msg.SentMessage(1);

        int after = Message.returnTotalMessages();

        assertEquals(before + 1, after);
    }

    @Test
    public void testLoadTestData() {

        Message.loadTestData();

        assertTrue(Message.getTotalMessagesSent() >= 2);
        assertTrue(Message.getTotalStoredMessages() >= 2);
        assertTrue(Message.getTotalDisregardedMessages() >= 1);
    }

    @Test
    public void testPrintMessages() {

        Message msg = new Message(
                "+27834557896",
                "Testing print",
                1);

        msg.SentMessage(1);

        String result = Message.printMessages();

        assertNotNull(result);
        assertTrue(result.contains("Testing print"));
    }
}
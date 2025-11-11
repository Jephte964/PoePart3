/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.poepart3;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;    
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MessageReportTest {

    @Test
    public void testSentMessagesArray() {
        MessageReport report = new MessageReport();
        String[] sent = report.getSentMessages();
        assertEquals("Did you get the cake?", sent[0]);
        assertEquals("It is dinner time!", sent[3]);
    }

    @Test
    public void testLongestMessage() {
        MessageReport report = new MessageReport();
        String expected = "Where are you? You are late! I have asked you to be on time.";
        assertEquals(expected, report.getLongestMessage());
    }

    @Test
    public void testSearchByMessageID() {
        MessageReport report = new MessageReport();
        String result = report.searchByMessageID("MSG4");
        assertTrue(result.contains("0838884567"));
        assertTrue(result.contains("It is dinner time!"));
    }

    @Test
    public void testSearchByRecipient() {
        MessageReport report = new MessageReport();
        String[] results = report.searchByRecipient("+27838884567");
        assertEquals("Where are you? You are late! I have asked you to be on time.", results[0]);
        assertEquals("Ok, I am leaving without you.", results[1]);
    }

    @Test
    public void testDeleteByHash() {
        MessageReport report = new MessageReport();
        String message = "Where are you? You are late! I have asked you to be on time.";
        String result = report.deleteByHash(message);
        assertEquals("Message \"" + message + "\" successfully deleted.", result);
    }
}

 


    


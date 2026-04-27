package org.example.service.email;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmailMessageTest {

    @Test
    void testEmailMessageCreation() {
        String to = "recipient@example.com";
        String subject = "Test Subject";
        String body = "Test Body";
        String from = "sender@example.com";

        EmailMessage message = new EmailMessage(to, subject, body, from);

        assertEquals(to, message.getTo());
        assertEquals(subject, message.getSubject());
        assertEquals(body, message.getBody());
        assertEquals(from, message.getFrom());
    }

    @Test
    void testEmailMessageToString() {
        EmailMessage message = new EmailMessage(
                "recipient@example.com",
                "Test Subject",
                "Test Body",
                "sender@example.com"
        );

        String result = message.toString();
        assertNotNull(result);
        assertTrue(result.contains("recipient@example.com"));
        assertTrue(result.contains("Test Subject"));
        assertTrue(result.contains("sender@example.com"));
    }
}


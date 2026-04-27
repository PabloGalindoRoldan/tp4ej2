package org.example.service.email;

/**
 * Email service abstraction
 * Follows dependency inversion principle
 */
public interface EmailService {
    /**
     * Sends an email message
     * @param message the email message to send
     * @return true if successful, false otherwise
     */
    boolean sendEmail(EmailMessage message);
}


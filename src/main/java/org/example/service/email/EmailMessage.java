package org.example.service.email;

/**
 * Data transfer object for email messages
 */
public class EmailMessage {
    private String to;
    private String subject;
    private String body;
    private String from;

    public EmailMessage(String to, String subject, String body, String from) {
        this.to = to;
        this.subject = subject;
        this.body = body;
        this.from = from;
    }

    public String getTo() {
        return to;
    }

    public String getSubject() {
        return subject;
    }

    public String getBody() {
        return body;
    }

    public String getFrom() {
        return from;
    }

    @Override
    public String toString() {
        return "EmailMessage{" +
                "to='" + to + '\'' +
                ", subject='" + subject + '\'' +
                ", from='" + from + '\'' +
                '}';
    }
}


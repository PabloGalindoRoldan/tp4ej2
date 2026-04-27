package org.example.service.email;

import com.google.gson.JsonObject;
import org.apache.hc.client5.http.classic.methods.HttpPost;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.io.entity.StringEntity;

import java.util.Base64;
import java.util.Objects;

/**
 * MailTrap implementation of EmailService
 * Sends emails through MailTrap service API
 */
public class MailTrapEmailService implements EmailService {
    private String apiToken;
    private static final String MAILTRAP_API_URL = "https://send.api.mailtrap.io/api/send";

    public MailTrapEmailService(String apiToken) {
        this.apiToken = Objects.requireNonNull(apiToken, "apiToken cannot be null");
    }

    @Override
    public boolean sendEmail(EmailMessage message) {
        Objects.requireNonNull(message, "message cannot be null");

        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            HttpPost httpPost = new HttpPost(MAILTRAP_API_URL);
            httpPost.setHeader("Authorization", "Bearer " + apiToken);
            httpPost.setHeader("Content-Type", "application/json");

            String jsonPayload = createEmailPayload(message);
            httpPost.setEntity(new StringEntity(jsonPayload));

            return httpClient.execute(httpPost, response -> {
                int statusCode = response.getCode();
                return statusCode >= 200 && statusCode < 300;
            });
        } catch (Exception e) {
            System.err.println("Failed to send email: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    private String createEmailPayload(EmailMessage message) {
        JsonObject mailObject = new JsonObject();
        
        JsonObject fromObject = new JsonObject();
        fromObject.addProperty("email", message.getFrom());
        mailObject.add("from", fromObject);

        JsonObject toObject = new JsonObject();
        toObject.addProperty("email", message.getTo());
        JsonObject toArray = new JsonObject();
        toArray.add("0", toObject);
        mailObject.add("to", toArray);

        mailObject.addProperty("subject", message.getSubject());
        mailObject.addProperty("text", message.getBody());

        return mailObject.toString();
    }
}


package org.example.service.birthday;

import org.example.model.Employee;
import org.example.repository.EmployeeRepository;
import org.example.service.email.EmailMessage;
import org.example.service.email.EmailService;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

/**
 * Implementation of BirthdayGreetingService
 * Orchestrates the business logic for sending birthday greetings
 */
public class DefaultBirthdayGreetingService implements BirthdayGreetingService {
    private EmployeeRepository employeeRepository;
    private EmailService emailService;
    private String senderEmail;

    public DefaultBirthdayGreetingService(EmployeeRepository employeeRepository, 
                                        EmailService emailService,
                                        String senderEmail) {
        this.employeeRepository = Objects.requireNonNull(employeeRepository, "employeeRepository cannot be null");
        this.emailService = Objects.requireNonNull(emailService, "emailService cannot be null");
        this.senderEmail = Objects.requireNonNull(senderEmail, "senderEmail cannot be null");
    }

    @Override
    public int sendBirthdayGreetings() {
        return sendBirthdayGreetings(LocalDate.now());
    }

    /**
     * Sends birthday greetings to employees with birthdays on the given date
     * @param today the date to check for birthdays
     * @return number of greetings sent
     */
    public int sendBirthdayGreetings(LocalDate today) {
        Objects.requireNonNull(today, "today cannot be null");

        List<Employee> employees = employeeRepository.loadAll();
        int greetingsSent = 0;

        for (Employee employee : employees) {
            if (employee.isBirthdayToday(today)) {
                if (sendGreetingToEmployee(employee)) {
                    greetingsSent++;
                }
            }
        }

        return greetingsSent;
    }

    private boolean sendGreetingToEmployee(Employee employee) {
        EmailMessage message = createBirthdayGreeting(employee);
        return emailService.sendEmail(message);
    }

    private EmailMessage createBirthdayGreeting(Employee employee) {
        String subject = "¡Feliz Cumpleaños, " + employee.getFirstName() + "!";
        String body = "Estimado " + employee.getFullName() + ",\n\n" +
                      "En este día especial, queremos desearle un feliz cumpleaños.\n" +
                      "Que tenga un excelente día lleno de alegría y felicidad.\n\n" +
                      "Saludos cordiales,\n" +
                      "Recursos Humanos";

        return new EmailMessage(employee.getEmail(), subject, body, senderEmail);
    }
}


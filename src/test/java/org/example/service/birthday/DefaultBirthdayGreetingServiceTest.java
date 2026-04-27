package org.example.service.birthday;

import org.example.model.Employee;
import org.example.repository.EmployeeRepository;
import org.example.service.email.EmailMessage;
import org.example.service.email.EmailService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DefaultBirthdayGreetingServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private EmailService emailService;

    private DefaultBirthdayGreetingService birthdayGreetingService;
    private String senderEmail = "hr@company.com";

    @BeforeEach
    void setUp() {
        birthdayGreetingService = new DefaultBirthdayGreetingService(
                employeeRepository,
                emailService,
                senderEmail
        );
    }

    @Test
    void testSendBirthdayGreetingsNoEmployees() {
        when(employeeRepository.loadAll()).thenReturn(Collections.emptyList());

        int result = birthdayGreetingService.sendBirthdayGreetings();

        assertEquals(0, result);
        verify(emailService, never()).sendEmail(any());
    }

    @Test
    void testSendBirthdayGreetingsNoMatchingBirthdays() {
        LocalDate today = LocalDate.now();
        Employee employee = new Employee("Doe", "John", today.minusMonths(1), "john@example.com");
        
        when(employeeRepository.loadAll()).thenReturn(Arrays.asList(employee));

        int result = birthdayGreetingService.sendBirthdayGreetings();

        assertEquals(0, result);
        verify(emailService, never()).sendEmail(any());
    }

    @Test
    void testSendBirthdayGreetingsWithMatchingBirthday() {
        LocalDate today = LocalDate.now();
        Employee employee = new Employee("Doe", "John", today.minusYears(30), "john@example.com");
        
        when(employeeRepository.loadAll()).thenReturn(Arrays.asList(employee));
        when(emailService.sendEmail(any())).thenReturn(true);

        int result = birthdayGreetingService.sendBirthdayGreetings();

        assertEquals(1, result);
        verify(emailService, times(1)).sendEmail(any());
    }

    @Test
    void testSendBirthdayGreetingsMultipleEmployeesOneMatches() {
        LocalDate today = LocalDate.now();
        Employee employee1 = new Employee("Young", "Angus", today.minusYears(40), "angus@example.com");
        Employee employee2 = new Employee("Johnson", "Brian", today.minusMonths(1), "brian@example.com");
        
        when(employeeRepository.loadAll()).thenReturn(Arrays.asList(employee1, employee2));
        when(emailService.sendEmail(any())).thenReturn(true);

        int result = birthdayGreetingService.sendBirthdayGreetings();

        assertEquals(1, result);
        verify(emailService, times(1)).sendEmail(any());
    }

    @Test
    void testSendBirthdayGreetingsMultipleEmployeesMultipleMatch() {
        LocalDate today = LocalDate.now();
        Employee employee1 = new Employee("Young", "Angus", today.minusYears(40), "angus@example.com");
        Employee employee2 = new Employee("Johnson", "Brian", today.minusYears(45), "brian@example.com");
        
        when(employeeRepository.loadAll()).thenReturn(Arrays.asList(employee1, employee2));
        when(emailService.sendEmail(any())).thenReturn(true);

        int result = birthdayGreetingService.sendBirthdayGreetings();

        assertEquals(2, result);
        verify(emailService, times(2)).sendEmail(any());
    }

    @Test
    void testSendBirthdayGreetingsBirthdayWithSpecificDate() {
        LocalDate testDate = LocalDate.of(2024, 4, 27);
        Employee employee = new Employee("Doe", "John", LocalDate.of(1990, 4, 27), "john@example.com");
        
        when(employeeRepository.loadAll()).thenReturn(Arrays.asList(employee));
        when(emailService.sendEmail(any())).thenReturn(true);

        int result = birthdayGreetingService.sendBirthdayGreetings(testDate);

        assertEquals(1, result);
        verify(emailService, times(1)).sendEmail(any());
    }

    @Test
    void testEmailMessageContent() {
        LocalDate today = LocalDate.now();
        Employee employee = new Employee("Young", "Angus", today.minusYears(40), "angus@acdc.com");
        
        when(employeeRepository.loadAll()).thenReturn(Arrays.asList(employee));
        when(emailService.sendEmail(any(EmailMessage.class))).thenAnswer(invocation -> {
            EmailMessage message = invocation.getArgument(0);
            assertEquals("angus@acdc.com", message.getTo());
            assertEquals("¡Feliz Cumpleaños, Angus!", message.getSubject());
            assertTrue(message.getBody().contains("Angus"));
            assertEquals("hr@company.com", message.getFrom());
            return true;
        });

        birthdayGreetingService.sendBirthdayGreetings();

        verify(emailService).sendEmail(any());
    }

    @Test
    void testSendBirthdayGreetingsEmailServiceFails() {
        LocalDate today = LocalDate.now();
        Employee employee = new Employee("Doe", "John", today.minusYears(30), "john@example.com");
        
        when(employeeRepository.loadAll()).thenReturn(Arrays.asList(employee));
        when(emailService.sendEmail(any())).thenReturn(false);

        int result = birthdayGreetingService.sendBirthdayGreetings();

        assertEquals(0, result);
    }

    @Test
    void testNullEmployeeRepositoryThrowsException() {
        assertThrows(NullPointerException.class, () ->
                new DefaultBirthdayGreetingService(null, emailService, senderEmail)
        );
    }

    @Test
    void testNullEmailServiceThrowsException() {
        assertThrows(NullPointerException.class, () ->
                new DefaultBirthdayGreetingService(employeeRepository, null, senderEmail)
        );
    }

    @Test
    void testNullSenderEmailThrowsException() {
        assertThrows(NullPointerException.class, () ->
                new DefaultBirthdayGreetingService(employeeRepository, emailService, null)
        );
    }

    @Test
    void testNullTodayParameterThrowsException() {
        assertThrows(NullPointerException.class, () ->
                birthdayGreetingService.sendBirthdayGreetings(null)
        );
    }
}


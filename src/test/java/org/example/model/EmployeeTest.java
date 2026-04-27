package org.example.model;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeTest {

    @Test
    void testEmployeeCreation() {
        LocalDate birthDate = LocalDate.of(1990, 5, 15);
        Employee employee = new Employee("Doe", "John", birthDate, "john@example.com");

        assertEquals("Doe", employee.getLastName());
        assertEquals("John", employee.getFirstName());
        assertEquals(birthDate, employee.getDateOfBirth());
        assertEquals("john@example.com", employee.getEmail());
    }

    @Test
    void testIsBirthdayTodayWhenTrue() {
        LocalDate today = LocalDate.now();
        Employee employee = new Employee("Doe", "John", today, "john@example.com");

        assertTrue(employee.isBirthdayToday(today));
    }

    @Test
    void testIsBirthdayTodayWhenFalse() {
        LocalDate today = LocalDate.now();
        LocalDate birthday = today.minusDays(1);
        Employee employee = new Employee("Doe", "John", birthday, "john@example.com");

        assertFalse(employee.isBirthdayToday(today));
    }

    @Test
    void testIsBirthdayTodayDifferentYearSameMonthDay() {
        LocalDate today = LocalDate.now();
        LocalDate birthday = today.minusYears(25); // Same month and day, different year
        Employee employee = new Employee("Doe", "John", birthday, "john@example.com");

        assertTrue(employee.isBirthdayToday(today));
    }

    @Test
    void testGetFullName() {
        Employee employee = new Employee("Young", "Angus", LocalDate.of(1982, 10, 8), "angus@example.com");
        assertEquals("Young, Angus", employee.getFullName());
    }

    @Test
    void testEmployeeEquality() {
        LocalDate birthDate = LocalDate.of(1990, 5, 15);
        Employee employee1 = new Employee("Doe", "John", birthDate, "john@example.com");
        Employee employee2 = new Employee("Doe", "John", birthDate, "john@example.com");

        assertEquals(employee1, employee2);
    }

    @Test
    void testEmployeeInequality() {
        LocalDate birthDate = LocalDate.of(1990, 5, 15);
        Employee employee1 = new Employee("Doe", "John", birthDate, "john@example.com");
        Employee employee2 = new Employee("Doe", "Jane", birthDate, "jane@example.com");

        assertNotEquals(employee1, employee2);
    }

    @Test
    void testEmployeeHashCode() {
        LocalDate birthDate = LocalDate.of(1990, 5, 15);
        Employee employee1 = new Employee("Doe", "John", birthDate, "john@example.com");
        Employee employee2 = new Employee("Doe", "John", birthDate, "john@example.com");

        assertEquals(employee1.hashCode(), employee2.hashCode());
    }

    @Test
    void testEmployeeToString() {
        LocalDate birthDate = LocalDate.of(1990, 5, 15);
        Employee employee = new Employee("Doe", "John", birthDate, "john@example.com");
        String str = employee.toString();

        assertNotNull(str);
        assertTrue(str.contains("Doe"));
        assertTrue(str.contains("John"));
        assertTrue(str.contains("1990-05-15"));
    }

    @Test
    void testNullLastNameThrowsException() {
        assertThrows(NullPointerException.class, () ->
                new Employee(null, "John", LocalDate.now(), "john@example.com")
        );
    }

    @Test
    void testNullFirstNameThrowsException() {
        assertThrows(NullPointerException.class, () ->
                new Employee("Doe", null, LocalDate.now(), "john@example.com")
        );
    }

    @Test
    void testNullDateOfBirthThrowsException() {
        assertThrows(NullPointerException.class, () ->
                new Employee("Doe", "John", null, "john@example.com")
        );
    }

    @Test
    void testNullEmailThrowsException() {
        assertThrows(NullPointerException.class, () ->
                new Employee("Doe", "John", LocalDate.now(), null)
        );
    }

    @Test
    void testNullTodayParameterThrowsException() {
        Employee employee = new Employee("Doe", "John", LocalDate.now(), "john@example.com");
        assertThrows(NullPointerException.class, () ->
                employee.isBirthdayToday(null)
        );
    }
}


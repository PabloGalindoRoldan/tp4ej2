package org.example.model;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Domain model representing an Employee
 * This is the core model that all other layers depend on
 */
public class Employee {
    private String lastName;
    private String firstName;
    private LocalDate dateOfBirth;
    private String email;

    public Employee(String lastName, String firstName, LocalDate dateOfBirth, String email) {
        this.lastName = Objects.requireNonNull(lastName, "lastName cannot be null");
        this.firstName = Objects.requireNonNull(firstName, "firstName cannot be null");
        this.dateOfBirth = Objects.requireNonNull(dateOfBirth, "dateOfBirth cannot be null");
        this.email = Objects.requireNonNull(email, "email cannot be null");
    }

    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public String getEmail() {
        return email;
    }

    /**
     * Checks if the employee has a birthday today
     * @param today the current date
     * @return true if today is the employee's birthday
     */
    public boolean isBirthdayToday(LocalDate today) {
        Objects.requireNonNull(today, "today cannot be null");
        return dateOfBirth.getMonth() == today.getMonth() && 
               dateOfBirth.getDayOfMonth() == today.getDayOfMonth();
    }

    public String getFullName() {
        return lastName + ", " + firstName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return Objects.equals(lastName, employee.lastName) &&
               Objects.equals(firstName, employee.firstName) &&
               Objects.equals(dateOfBirth, employee.dateOfBirth) &&
               Objects.equals(email, employee.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(lastName, firstName, dateOfBirth, email);
    }

    @Override
    public String toString() {
        return "Employee{" +
                "lastName='" + lastName + '\'' +
                ", firstName='" + firstName + '\'' +
                ", dateOfBirth=" + dateOfBirth +
                ", email='" + email + '\'' +
                '}';
    }
}


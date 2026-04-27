package org.example.repository;

import org.example.model.Employee;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * File-based implementation of EmployeeRepository
 * Reads employees from a text file with format: lastName, firstName, dateOfBirth (yyyy/MM/dd), email
 */
public class FileEmployeeRepository implements EmployeeRepository {
    private String filePath;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy/MM/dd");

    public FileEmployeeRepository(String filePath) {
        this.filePath = Objects.requireNonNull(filePath, "filePath cannot be null");
    }

    @Override
    public List<Employee> loadAll() {
        List<Employee> employees = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue; // Skip empty lines
                
                Employee employee = parseEmployeeLine(line);
                if (employee != null) {
                    employees.add(employee);
                }
            }
        } catch (IOException e) {
            throw new RepositoryException("Failed to read employee file: " + filePath, e);
        }
        return employees;
    }

    private Employee parseEmployeeLine(String line) {
        String[] parts = line.split(",");
        if (parts.length != 4) {
            throw new RepositoryException("Invalid employee line format: " + line);
        }

        String lastName = parts[0].trim();
        String firstName = parts[1].trim();
        String dateStr = parts[2].trim();
        String email = parts[3].trim();

        try {
            LocalDate dateOfBirth = LocalDate.parse(dateStr, DATE_FORMATTER);
            return new Employee(lastName, firstName, dateOfBirth, email);
        } catch (Exception e) {
            throw new RepositoryException("Failed to parse date: " + dateStr, e);
        }
    }
}


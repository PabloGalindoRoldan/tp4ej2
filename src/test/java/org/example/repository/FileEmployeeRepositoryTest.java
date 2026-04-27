package org.example.repository;

import org.example.model.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FileEmployeeRepositoryTest {

    @TempDir
    Path tempDir;

    private FileEmployeeRepository repository;

    @BeforeEach
    void setUp() {
        // Setup will be done per test
    }

    @Test
    void testLoadEmployeesFromFile() throws IOException {
        Path testFile = tempDir.resolve("employees.txt");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(testFile.toFile()))) {
            writer.write("Young, Angus, 1982/10/08, angus@acdc.com\n");
            writer.write("Johnson, Brian, 1975/09/11, brian@acdc.com\n");
        }

        repository = new FileEmployeeRepository(testFile.toString());
        List<Employee> employees = repository.loadAll();

        assertEquals(2, employees.size());
        assertEquals("Young", employees.get(0).getLastName());
        assertEquals("Angus", employees.get(0).getFirstName());
        assertEquals(LocalDate.of(1982, 10, 8), employees.get(0).getDateOfBirth());
        assertEquals("angus@acdc.com", employees.get(0).getEmail());
    }

    @Test
    void testLoadEmployeesSkipsEmptyLines() throws IOException {
        Path testFile = tempDir.resolve("employees.txt");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(testFile.toFile()))) {
            writer.write("Young, Angus, 1982/10/08, angus@acdc.com\n");
            writer.write("\n");
            writer.write("Johnson, Brian, 1975/09/11, brian@acdc.com\n");
        }

        repository = new FileEmployeeRepository(testFile.toString());
        List<Employee> employees = repository.loadAll();

        assertEquals(2, employees.size());
    }

    @Test
    void testLoadEmployeesWithSpaces() throws IOException {
        Path testFile = tempDir.resolve("employees.txt");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(testFile.toFile()))) {
            writer.write("  Young  ,  Angus  ,  1982/10/08  ,  angus@acdc.com  \n");
        }

        repository = new FileEmployeeRepository(testFile.toString());
        List<Employee> employees = repository.loadAll();

        assertEquals(1, employees.size());
        assertEquals("Young", employees.get(0).getLastName());
        assertEquals("Angus", employees.get(0).getFirstName());
    }

    @Test
    void testLoadEmployeesInvalidFormat() throws IOException {
        Path testFile = tempDir.resolve("employees.txt");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(testFile.toFile()))) {
            writer.write("Young, Angus, invalid_date, angus@acdc.com\n");
        }

        repository = new FileEmployeeRepository(testFile.toString());
        assertThrows(RepositoryException.class, repository::loadAll);
    }

    @Test
    void testLoadEmployeesWrongColumnCount() throws IOException {
        Path testFile = tempDir.resolve("employees.txt");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(testFile.toFile()))) {
            writer.write("Young, Angus, 1982/10/08\n"); // Missing email
        }

        repository = new FileEmployeeRepository(testFile.toString());
        assertThrows(RepositoryException.class, repository::loadAll);
    }

    @Test
    void testLoadEmployeesFileNotFound() {
        repository = new FileEmployeeRepository("/nonexistent/path/employees.txt");
        assertThrows(RepositoryException.class, repository::loadAll);
    }

    @Test
    void testNullFilePathThrowsException() {
        assertThrows(NullPointerException.class, () ->
                new FileEmployeeRepository(null)
        );
    }

    @Test
    void testLoadEmptyFile() throws IOException {
        Path testFile = tempDir.resolve("employees.txt");
        testFile.toFile().createNewFile(); // Create empty file

        repository = new FileEmployeeRepository(testFile.toString());
        List<Employee> employees = repository.loadAll();

        assertEquals(0, employees.size());
    }

    @Test
    void testLoadMultipleEmployees() throws IOException {
        Path testFile = tempDir.resolve("employees.txt");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(testFile.toFile()))) {
            writer.write("Smith, John, 1980/01/15, john@example.com\n");
            writer.write("Doe, Jane, 1985/06/20, jane@example.com\n");
            writer.write("Brown, Bob, 1978/12/25, bob@example.com\n");
        }

        repository = new FileEmployeeRepository(testFile.toString());
        List<Employee> employees = repository.loadAll();

        assertEquals(3, employees.size());
        assertTrue(employees.stream().anyMatch(e -> e.getLastName().equals("Smith")));
        assertTrue(employees.stream().anyMatch(e -> e.getLastName().equals("Doe")));
        assertTrue(employees.stream().anyMatch(e -> e.getLastName().equals("Brown")));
    }
}


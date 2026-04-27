package org.example.repository;

import org.example.model.Employee;
import java.util.List;

/**
 * Repository abstraction for accessing employees
 * This follows the dependency inversion principle
 */
public interface EmployeeRepository {
    /**
     * Loads all employees from the data source
     * @return list of employees
     */
    List<Employee> loadAll();
}


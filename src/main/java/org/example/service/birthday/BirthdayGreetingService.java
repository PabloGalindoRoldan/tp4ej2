package org.example.service.birthday;

import org.example.model.Employee;

/**
 * Service abstraction for birthday greeting
 */
public interface BirthdayGreetingService {
    /**
     * Sends birthday greetings to employees with birthdays today
     * @return number of greetings sent
     */
    int sendBirthdayGreetings();
}


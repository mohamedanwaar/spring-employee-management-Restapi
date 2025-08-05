package org.example.cruddemo.ExcptionHandling;

public class EmployeeExption extends RuntimeException {
    public EmployeeExption(String message) {
        super(message);
    }
}

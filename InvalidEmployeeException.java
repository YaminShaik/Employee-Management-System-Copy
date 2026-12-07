package com.ems;

public class InvalidEmployeeException extends Exception {

    public InvalidEmployeeException() {
        super("Invalid Employee ID");
    }
}

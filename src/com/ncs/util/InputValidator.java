package com.ncs.util;

import com.ncs.exception.InvalidInputException;

public class InputValidator {

    // Method to check if a string is null or empty
    public static void validateString(String input, String fieldName) throws InvalidInputException {
        if (input == null || input.trim().isEmpty()) {
            throw new InvalidInputException(fieldName + " cannot be left blank!");
        }
    }
}
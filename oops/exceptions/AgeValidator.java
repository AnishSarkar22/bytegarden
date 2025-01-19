// usage of keywords: 'throws', 'throw', 'try', 'catch', 'finally'
package oops.exceptions;

class CustomException extends Exception {
    public CustomException(String message) {
        super(message);
    }
}

public class AgeValidator {
    // Method that declares it may throw an exception using 'throws'
    public static void validateAge(int age) throws CustomException {
        if (age < 0) {
            throw new CustomException("Age cannot be negative");
        }
        System.out.println("Age is valid: " + age);
    }

    public static void main(String[] args) {
        try {
            // This will throw an exception
            validateAge(-5);
        } catch (CustomException e) {
            System.out.println("Caught exception: " + e.getMessage());
        } finally {
            System.out.println("Finally block always executes");
        }

        System.out.println("Program continues...");
    }
}
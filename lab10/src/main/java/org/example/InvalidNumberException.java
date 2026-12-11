package org.example;

public class InvalidNumberException extends Exception {
    private final int lineNumber;

    public InvalidNumberException(int lineNumber, String message) {
        super("Line " + lineNumber + ": " + message);
        this.lineNumber = lineNumber;
    }

    public InvalidNumberException(String message) {
        super(message);
        this.lineNumber = 0;
    }

    public int getLineNumber() {
        return lineNumber;
    }
}
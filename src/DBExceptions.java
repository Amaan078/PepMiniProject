package com.miniproject.db;

public class DBExceptions {

    public static class InvalidCommandException extends RuntimeException {
        public InvalidCommandException(String message) {
            super(message);
        }
    }

    public static class DatabaseStoppedException extends RuntimeException {
        public DatabaseStoppedException(String message) {
            super(message);
        }
    }

    public static class KeyNotFoundException extends RuntimeException {
        public KeyNotFoundException(String message) {
            super(message);
        }
    }

    public static class InvalidTTLException extends RuntimeException {
        public InvalidTTLException(String message) {
            super(message);
        }
    }
}
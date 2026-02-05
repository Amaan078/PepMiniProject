package com.miniproject.db;

import com.miniproject.db.DBExceptions.InvalidCommandException;
import com.miniproject.db.DBExceptions.InvalidTTLException;

public class CommandParser {

    public static Command parse(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new InvalidCommandException("Empty command");
        }

        String[] parts = input.trim().split("\\s+");
        String action = parts[0].toUpperCase();

        try {
            switch (action) {
                case "STOP":
                    return new Command(CommandType.STOP, null, null, null);
                case "START":
                    return new Command(CommandType.START, null, null, null);
                case "EXIT":
                    return new Command(CommandType.EXIT, null, null, null);
                case "SHOW":
                    return new Command(CommandType.SHOW, null, null, null);

                case "GET":
                    if (parts.length < 2) throw new InvalidCommandException("Usage: GET <key>");
                    return new Command(CommandType.GET, Integer.parseInt(parts[1]), null, null);

                case "DELETE":
                    if (parts.length < 2) throw new InvalidCommandException("Usage: DELETE <key>");
                    return new Command(CommandType.DELETE, Integer.parseInt(parts[1]), null, null);

                case "PUT":
                    if (parts.length < 3) throw new InvalidCommandException("Usage: PUT <key> <value> [ttl]");
                    Integer key = Integer.parseInt(parts[1]);
                    String value = parts[2];
                    Long ttl = null;

                    if (parts.length == 4) {
                        ttl = Long.parseLong(parts[3]);
                        if (ttl <= 0) throw new InvalidTTLException("TTL must be positive");
                    }
                    return new Command(CommandType.PUT, key, value, ttl);

                default:
                    throw new InvalidCommandException("Unknown command: " + action);
            }
        } catch (NumberFormatException e) {
            throw new InvalidCommandException("Key and TTL must be integers.");
        }
    }
}
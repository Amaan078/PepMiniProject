package com.miniproject.db;

import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ThreadSafeDB db = new ThreadSafeDB();
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- In-Memory DB Started ---");
        System.out.println("Commands: PUT <k> <v> [ttl], GET <k>, DELETE <k>, SHOW, STOP, START, EXIT");

        while (true) {
            System.out.print("> ");
            try {
                if (!scanner.hasNextLine()) break;
                String line = scanner.nextLine();

                Command cmd = CommandParser.parse(line);

                if (cmd.type == CommandType.EXIT) {
                    System.out.println("Exiting...");
                    break;
                }

                executeCommand(db, cmd);

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        scanner.close();
    }

    private static void executeCommand(ThreadSafeDB db, Command cmd) {
        switch (cmd.type) {
            case PUT:
                db.put(cmd.key, cmd.value, cmd.ttl);
                System.out.println("OK");
                break;
            case GET:
                Object val = db.get(cmd.key);
                System.out.println(val == null ? "null" : val);
                break;
            case DELETE:
                db.delete(cmd.key);
                System.out.println("OK");
                break;
            case SHOW:
                Map<Integer, Object> allData = db.getAll();
                if (allData.isEmpty()) {
                    System.out.println("Database is empty.");
                } else {
                    allData.forEach((k, v) -> System.out.println(k + " : " + v));
                }
                break;
            case STOP:
                db.stop();
                break;
            case START:
                db.start();
                break;
            default:
                break;
        }
    }
}
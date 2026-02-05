package com.miniproject.db;

import com.miniproject.db.DBExceptions.DatabaseStoppedException;
import java.util.Map;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

public class ThreadSafeDB {
    private final Map<Integer, Entry<Object>> storage = new ConcurrentHashMap<>();
    private volatile boolean running = true;

    public ThreadSafeDB() {
        Thread cleaner = new Thread(this::cleanupLoop);
        cleaner.setDaemon(true);
        cleaner.start();
    }

    public void stop() {
        running = false;
        System.out.println("DB Stopped.");
    }

    public void start() {
        running = true;
        System.out.println("DB Started.");
    }

    private void checkRunning() {
        if (!running) {
            throw new DatabaseStoppedException("Database is stopped. No operations allowed.");
        }
    }

    public void put(Integer key, Object value, Long ttl) {
        checkRunning();
        long finalTTL = (ttl == null) ? -1 : ttl;
        storage.put(key, new Entry<>(value, finalTTL));
    }

    public Object get(Integer key) {
        checkRunning();

        Entry<Object> entry = storage.get(key);
        if (entry == null) return null;

        if (entry.isExpired()) {
            storage.remove(key);
            return null;
        }

        return entry.value;
    }

    public Map<Integer, Object> getAll() {
        checkRunning();
        Map<Integer, Object> result = new HashMap<>();
        for (Integer key : storage.keySet()) {
            Entry<Object> entry = storage.get(key);
            if (entry != null) {
                if (entry.isExpired()) {
                    storage.remove(key);
                } else {
                    result.put(key, entry.value);
                }
            }
        }
        return result;
    }

    public void delete(Integer key) {
        checkRunning();
        storage.remove(key);
    }

    private void cleanupLoop() {
        while (true) {
            try {
                if (running) {
                    for (Integer key : storage.keySet()) {
                        Entry<Object> entry = storage.get(key);
                        if (entry != null && entry.isExpired()) {
                            storage.remove(key);
                        }
                    }
                }
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
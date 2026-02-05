package com.miniproject.db;

enum CommandType {
    PUT, GET, DELETE, STOP, START, EXIT, SHOW
}

class Command {
    CommandType type;
    Integer key;
    Object value;
    Long ttl;

    public Command(CommandType type, Integer key, Object value, Long ttl) {
        this.type = type;
        this.key = key;
        this.value = value;
        this.ttl = ttl;
    }
}

class Entry<T> {
    T value;
    long expiryTime;

    public Entry(T value, long ttlMillis) {
        this.value = value;
        if (ttlMillis > 0) {
            this.expiryTime = System.currentTimeMillis() + ttlMillis;
        } else {
            this.expiryTime = -1;
        }
    }

    public boolean isExpired() {
        if (expiryTime == -1) return false;
        return System.currentTimeMillis() > expiryTime;
    }
}
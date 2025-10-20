package com.example.frisko.Entities;

import lombok.Getter;

@Getter

public enum Status {
    PROCESS("IN PROCESS"),
    TRANSIT("IN TRANSIT"),
    DELIVERED("DELIVERED"),
    CANCELLED("CANCELLED");
    private final String status;

    Status(String status) {
        this.status = status;
    }
}

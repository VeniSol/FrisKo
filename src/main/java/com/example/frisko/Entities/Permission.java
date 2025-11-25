package com.example.frisko.Entities;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum Permission {
    ADMIN("ADMIN"),
    USER("USER"),
    LOGISTICIAN("LOGISTICIAN"),
    DELIVERY("DELIVERY");
    private final String permission;
}

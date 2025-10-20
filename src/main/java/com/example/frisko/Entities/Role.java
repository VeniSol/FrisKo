package com.example.frisko.Entities;

import lombok.Getter;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.HashSet;
import java.util.Set;

@Getter
public enum Role {
    ADMIN(Set.of(Permission.ADMIN, Permission.USER, Permission.LOGISTICIAN, Permission.DELIVERY)),
    USER(Set.of(Permission.USER)),
    LOGISTICIAN(Set.of(Permission.LOGISTICIAN)),
    DELIVERY(Set.of(Permission.DELIVERY));
    private final Set<Permission> permission;

    Role(Set<Permission> permission) {
        this.permission = permission;
    }

    public Set<SimpleGrantedAuthority> getAuthorities() {
        Set<SimpleGrantedAuthority> authorities = new HashSet<>();
        for (Permission permission : getPermission()) {
            authorities.add(new SimpleGrantedAuthority(permission.getPermission()));
        }
        return authorities;
    }
}

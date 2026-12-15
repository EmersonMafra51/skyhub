package br.com.skylanderz.skyhub.user;

import java.util.UUID;

public record UserCredentials(

        UUID id,

        String email,

        String passwordHash,

        Role role,

        boolean active

) {

    @Override
    public String toString() {
        return "UserCredentials[redacted]";
    }
}

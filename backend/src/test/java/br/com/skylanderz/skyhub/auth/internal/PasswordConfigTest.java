package br.com.skylanderz.skyhub.auth.internal;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.assertj.core.api.Assertions.assertThat;

class PasswordConfigTest {

    private final PasswordEncoder passwordEncoder =
            new PasswordConfig().passwordEncoder();

    // TEST 01 - Password hashing

    @Test
    void shouldEncodePassword() {

        String password = "SkyHubTest123!";

        String encodedPassword =
                passwordEncoder.encode(password);

        assertThat(encodedPassword)
                .isNotBlank()
                .isNotEqualTo(password);
    }

    // TEST 02 - Valid password

    @Test
    void shouldMatchCorrectPassword() {

        String password = "SkyHubTest123!";

        String encodedPassword =
                passwordEncoder.encode(password);

        assertThat(
                passwordEncoder.matches(
                        password,
                        encodedPassword
                )
        ).isTrue();
    }

    // TEST 03 - Invalid password

    @Test
    void shouldRejectIncorrectPassword() {

        String encodedPassword =
                passwordEncoder.encode("SkyHubTest123!");

        assertThat(
                passwordEncoder.matches(
                        "WrongPassword",
                        encodedPassword
                )
        ).isFalse();
    }

    // TEST 04 - Random salt

    @Test
    void shouldGenerateDifferentHashesForSamePassword() {

        String password = "SkyHubTest123!";

        String firstHash =
                passwordEncoder.encode(password);

        String secondHash =
                passwordEncoder.encode(password);

        assertThat(firstHash)
                .isNotEqualTo(secondHash);

        assertThat(passwordEncoder.matches(password, firstHash))
                .isTrue();

        assertThat(passwordEncoder.matches(password, secondHash))
                .isTrue();
    }
}
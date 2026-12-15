package br.com.skylanderz.skyhub.user.internal;

import br.com.skylanderz.skyhub.user.Role;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.Locale;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DataJpaTest
@AutoConfigureTestDatabase(
        replace = AutoConfigureTestDatabase.Replace.NONE
)
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EntityManager entityManager;

    // TEST 01 - Persistence

    @Test
    void shouldSaveAndFindUserByEmail() {

        // Arrange
        String email = UUID.randomUUID() + "@example.com";

        User user = new User(
                "Test User",
                email,
                "test-only-hash",
                Role.TEACHER,
                true
        );

        // Act
        User savedUser = userRepository.saveAndFlush(user);

        entityManager.clear();

        User foundUser = userRepository
                .findByEmail(email)
                .orElseThrow();

        // Assert
        assertThat(savedUser.getId()).isNotNull();

        assertThat(foundUser.getId())
                .isEqualTo(savedUser.getId());

        assertThat(foundUser.getName())
                .isEqualTo("Test User");

        assertThat(foundUser.getRole())
                .isEqualTo(Role.TEACHER);

        assertThat(foundUser.isActive()).isTrue();

        assertThat(foundUser.getCreatedAt()).isNotNull();

        assertThat(foundUser.getUpdatedAt()).isNotNull();
    }

    // TEST 02 - Email normalization

    @Test
    void shouldNormalizeEmailBeforeSaving() {

        // Arrange
        String email = UUID.randomUUID() + "@example.com";

        User user = new User(
                "Test Teacher",
                "  " + email.toUpperCase(Locale.ROOT) + "  ",
                "test-only-hash",
                Role.TEACHER,
                true
        );

        // Act
        userRepository.saveAndFlush(user);

        entityManager.clear();

        User foundUser = userRepository
                .findByEmail(email)
                .orElseThrow();

        // Assert
        assertThat(foundUser.getEmail())
                .isEqualTo(email);

        assertThat(userRepository.existsByEmail(email))
                .isTrue();
    }

    // TEST 03 - Email uniqueness

    @Test
    void shouldRejectDuplicateEmail() {

        // Arrange
        String email = UUID.randomUUID() + "@example.com";

        User firstUser = new User(
                "First User",
                email,
                "test-only-hash",
                Role.TEACHER,
                true
        );

        User secondUser = new User(
                "Second User",
                email,
                "test-only-hash",
                Role.ADMIN,
                true
        );

        // Act
        userRepository.saveAndFlush(firstUser);

        // Assert
        assertThatThrownBy(() ->
                userRepository.saveAndFlush(secondUser)
        ).isInstanceOf(DataIntegrityViolationException.class);
    }
}
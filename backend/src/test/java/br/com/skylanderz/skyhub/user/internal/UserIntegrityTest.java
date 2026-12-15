package br.com.skylanderz.skyhub.user.internal;

import br.com.skylanderz.skyhub.user.Role;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.sql.SQLException;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DataJpaTest
@AutoConfigureTestDatabase(
        replace = AutoConfigureTestDatabase.Replace.NONE
)
class UserIntegrityTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EntityManager entityManager;

    @Test
    void shouldRejectInvalidRole() {

        // Arrange
        User user = new User(
                "Test User",
                UUID.randomUUID() + "@example.com",
                "test-only-hash",
                Role.TEACHER,
                true
        );

        userRepository.saveAndFlush(user);

        // Act and Assert
        assertThatThrownBy(() ->
                entityManager.createNativeQuery(
                                """
                                UPDATE users
                                SET role = 'DIRECTOR'
                                WHERE id = :id
                                """
                        )
                        .setParameter("id", user.getId())
                        .executeUpdate()
        )
                .hasRootCauseInstanceOf(SQLException.class)
                .hasStackTraceContaining("ck_users_role");
    }
}
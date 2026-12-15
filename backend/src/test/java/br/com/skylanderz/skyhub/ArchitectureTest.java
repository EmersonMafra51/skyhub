package br.com.skylanderz.skyhub;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

import static org.assertj.core.api.Assertions.assertThat;

class ArchitectureTest {

    @Test
    void shouldRespectModuleBoundaries() {

        // Arrange
        ApplicationModules modules =
                ApplicationModules.of(SkyhubApplication.class);

        // Assert module discovery
        assertThat(modules.getModuleByName("user"))
                .isPresent();

        // Verify architecture
        modules.verify();
    }
}
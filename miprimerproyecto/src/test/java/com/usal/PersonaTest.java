package com.usal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

public class PersonaTest {
    @Test
    void createPersona_ShouldReturnPersona_WhenInputIsValid() {
        // AAA (Arrange, Act, Assert)
        // Arrange
        String input = "Juan,Garcia,25,juan@email.com";
        String delimitador = ",";
        // Act
        Persona persona = Persona.createPersona(input, delimitador);
        // Assert
        assertNotNull(persona);
        assertEquals("Juan", persona.getNombre());
        assertEquals("Garcia", persona.getApellidos());
        assertEquals(25, persona.getEdad());
        assertEquals("juan@email.com", persona.getEmail());
    }
}

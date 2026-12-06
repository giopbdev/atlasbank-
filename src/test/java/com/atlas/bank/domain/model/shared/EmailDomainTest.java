package com.atlas.bank.domain.model.shared;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class EmailDomainTest {

    private static String EMAIL_VALID_FORMAT = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";

    @Test
    @DisplayName("Debe crear email con formato valido")
    void should_create_valid_email() {
        // Given
        String validEmail = "maria@atlas.bank";
        Email email = Email.of(validEmail);
        // When
        // Then
        assertTrue(email.getValue().matches(EMAIL_VALID_FORMAT));
    }

    @Test
    @DisplayName("Debe normailizar a minusculas")
    void should_mormalize_lowercase_email_test() {
        // Given
        String validEmail = "MARIA@Atlas.Bank";
        String normalizeEmail = "maria@atlas.bank";
        // When
        Email email = Email.of(validEmail);
        // When
        // Then
        assertTrue(normalizeEmail.equals(email.getValue()));
    }

    @Test
    @DisplayName("Debe rechazar un email invalido")
    void should_reject_invalid_email_test() {
        // Given
        String invalidEmail = "maria@atlas";
        // When
        // Then
        assertThrows(IllegalArgumentException.class,
                () -> Email.of(invalidEmail));
    }

    @Test
    @DisplayName("Debe rechazar un email nulo")
    void should_reject_null_email_test(){
        //Given
        String invalidEmail = null;
        //When
        //Then
        assertThrows(IllegalArgumentException.class,
               () -> Email.of(invalidEmail)
        );
    }
}

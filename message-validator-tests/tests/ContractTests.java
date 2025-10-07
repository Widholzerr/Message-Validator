package tests;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import src.MessageValidator;

public class ContractTests {

    @Test
    void validMessageShouldReturnTrue() {
        assertTrue(MessageValidator.isValid("Hello9"));
    }

    @Test
    void messageShouldFailWhenContainsSpaces() {
        assertFalse(MessageValidator.isValid("Hello 9"));
    }

    @Test
    void messageShouldFailWhenStartsWithLowercase() {
        assertFalse(MessageValidator.isValid("hello9"));
    }

    @Test
    void messageShouldFailWhenEndsWithoutNumber() {
        assertFalse(MessageValidator.isValid("Hello"));
    }

    @Test
    void messageShouldFailWhenContainsSpecialCharacters() {
        assertFalse(MessageValidator.isValid("Hi@7"));
    }
}

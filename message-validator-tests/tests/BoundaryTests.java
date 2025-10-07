package tests;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import src.MessageValidator;

/**
 * Testes de Fronteira (Boundary Tests) para MessageValidator.
 * 
 * Foca em testar casos extremos e limites da validação de mensagens,
 * complementando os testes de contrato e baseados em propriedades.
 */
public class BoundaryTests {

    @Test
    void nullMessageShouldReturnFalse() {
        assertFalse(MessageValidator.isValid(null));
    }

    @Test
    void emptyStringShouldReturnFalse() {
        assertFalse(MessageValidator.isValid(""));
    }

    @Test
    void singleCharacterUppercaseShouldReturnFalse() {
        assertFalse(MessageValidator.isValid("A"));
    }

    @Test
    void singleCharacterLowercaseShouldReturnFalse() {
        assertFalse(MessageValidator.isValid("a"));
    }

    @Test
    void singleNumberShouldReturnFalse() {
        assertFalse(MessageValidator.isValid("1"));
    }

    @Test
    void minimumValidMessageShouldReturnTrue() {
        assertTrue(MessageValidator.isValid("A1"));
    }

    @Test
    void messageStartingWithNumberShouldReturnFalse() {
        assertFalse(MessageValidator.isValid("1Hello9"));
    }

    @Test
    void messageWithOnlyLettersNoNumberShouldReturnFalse() {
        assertFalse(MessageValidator.isValid("HelloWorld"));
    }

    @Test
    void messageWithOnlyNumbersShouldReturnFalse() {
        assertFalse(MessageValidator.isValid("123456"));
    }

    @Test
    void messageEndingWithZeroShouldReturnTrue() {
        assertTrue(MessageValidator.isValid("Test0"));
    }

    @Test
    void messageEndingWithNineShouldReturnTrue() {
        assertTrue(MessageValidator.isValid("Hello9"));
    }

    @Test
    void longValidMessageShouldReturnTrue() {
        assertTrue(MessageValidator.isValid("ThisIsAVeryLongValidMessageForTesting123"));
    }

    @Test
    void messageWithMixedCaseLettersValidEndingShouldReturnTrue() {
        assertTrue(MessageValidator.isValid("HeLLo7"));
    }

    @Test
    void messageWithConsecutiveNumbersAtEndShouldReturnTrue() {
        assertTrue(MessageValidator.isValid("Test123"));
    }

    @Test
    void messageWithNumberInMiddleButNotAtEndShouldReturnFalse() {
        assertFalse(MessageValidator.isValid("Hel7lo"));
    }

    @Test
    void messageWithUnderscoreShouldReturnFalse() {
        assertFalse(MessageValidator.isValid("Hello_9"));
    }

    @Test
    void messageWithHyphenShouldReturnFalse() {
        assertFalse(MessageValidator.isValid("Hello-9"));
    }

    @Test
    void messageWithDotShouldReturnFalse() {
        assertFalse(MessageValidator.isValid("Hello.9"));
    }

    @Test
    void messageStartingWithAccentedCharacterShouldReturnFalse() {
        assertFalse(MessageValidator.isValid("Ãllo9"));
    }

    @Test
    void veryShortValidMessageShouldReturnTrue() {
        assertTrue(MessageValidator.isValid("Z9"));
    }
}
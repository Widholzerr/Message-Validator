package tests;

import net.jqwik.api.*;
import src.MessageValidator;

public class PropertyBasedTests {

    // Gera strings aleatórias com caracteres válidos e inválidos
    @Property
    boolean validMessagesShouldPass(@ForAll("validMessages") String msg) {
        return MessageValidator.isValid(msg);
    }

    @Property
    boolean invalidMessagesShouldFail(@ForAll("invalidMessages") String msg) {
        return !MessageValidator.isValid(msg);
    }

    @Provide
    Arbitrary<String> validMessages() {
        return Arbitraries.strings()
                .withCharRange('A', 'Z')
                .ofMinLength(2)
                .ofMaxLength(10)
                .map(s -> s.substring(0, 1).toUpperCase() + "Test1");
    }

    @Provide
    Arbitrary<String> invalidMessages() {
        return Arbitraries.of("abc", "Test ", "1234", "Hello!", "A b3");
    }
}

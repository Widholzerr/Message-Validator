package src;

public class MessageValidator {

    /**
     * Valida uma mensagem de acordo com as regras do kata:
     * 1. A mensagem deve conter apenas letras e números.
     * 2. Deve começar com uma letra maiúscula.
     * 3. Deve terminar com um número.
     * 4. Não pode conter espaços ou caracteres especiais.
     *
     * @param message Mensagem a ser validada.
     * @return true se a mensagem for válida, false caso contrário.
     */
    //@ requires message != null;
    //@ ensures \result == (
    //@     message.matches("[A-Z][a-zA-Z0-9]*[0-9]") &&
    //@     !message.contains(" ")
    //@ );
    public static boolean isValid(String message) {
        if (message == null) return false;
        return message.matches("[A-Z][a-zA-Z0-9]*[0-9]") && !message.contains(" ");
    }
}

package exceptions;

// Excepción para cuando el usuario ingresa una opción no válida.
public class InvalidChoiceException extends Exception {

    public InvalidChoiceException(String message) {
        super(message);
}
}
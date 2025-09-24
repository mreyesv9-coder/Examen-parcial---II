package exceptions;

// Excepción cuando un ataque falla por la baja precisión.
public class AttackMissedException extends Exception {

    public AttackMissedException(String message) {
        super(message);
}
}
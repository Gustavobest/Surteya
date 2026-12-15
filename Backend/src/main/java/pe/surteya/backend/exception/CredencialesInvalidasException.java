package pe.surteya.backend.exception;

public class CredencialesInvalidasException extends RuntimeException {
    public CredencialesInvalidasException() {
        super("Los credenciales no coinciden " );
    }
}

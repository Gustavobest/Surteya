package pe.surteya.backend.exception;

public class EmailNoExisteException extends RuntimeException {
    public EmailNoExisteException(String email) {
        super( "El Email : "+ email + " ingresado no existe ");
    }
}

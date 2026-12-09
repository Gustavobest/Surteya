package pe.surteya.backend.exception;

public class CategoriaYaExisteException extends RuntimeException {
    public CategoriaYaExisteException(String nombre) {
        super("La categoría " + nombre + " ya existe");
    }
}

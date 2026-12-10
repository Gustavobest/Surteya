package pe.surteya.backend.exception;

public class CategoriaNoEncontradaException  extends  RuntimeException{
    public CategoriaNoEncontradaException(Long id){
        super("La categoria no fue encontrada con la id "+ id);
    }

}

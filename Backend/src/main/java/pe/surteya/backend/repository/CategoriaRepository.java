package pe.surteya.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.surteya.backend.model.Categoria;
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {


    boolean existsByNombre(String nombre);

    boolean existsByNombreAndIdNot(String nombre, Long id);




}
package pe.surteya.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.surteya.backend.model.Producto;

public interface ProductoRepository extends JpaRepository <Producto , Long> {
}

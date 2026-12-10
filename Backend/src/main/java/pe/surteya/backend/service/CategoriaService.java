package pe.surteya.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.surteya.backend.dto.CategoriaRequest;
import pe.surteya.backend.dto.CategoriaResponse;
import pe.surteya.backend.exception.CategoriaNoEncontradaException;
import pe.surteya.backend.exception.CategoriaYaExisteException;
import pe.surteya.backend.model.Categoria;
import pe.surteya.backend.repository.CategoriaRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public List<CategoriaResponse> listar() {
        return categoriaRepository.findAll()
                .stream()
                .map(CategoriaResponse::from)
                .toList();
    }

    @Transactional
    public CategoriaResponse crear(CategoriaRequest request) {
        if (categoriaRepository.existsByNombre(request.nombre())) {
            throw new CategoriaYaExisteException(request.nombre());
        }

        Categoria categoria = new Categoria();
        categoria.setNombre(request.nombre());
        categoria.setDescripcion(request.descripcion());

        Categoria guardada = categoriaRepository.save(categoria);
        return CategoriaResponse.from(guardada);
    }

    @Transactional
    public  CategoriaResponse obtenerPorId(Long id ){

        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new CategoriaNoEncontradaException(id));
        return CategoriaResponse.from(categoria);

    }

    @Transactional
    public CategoriaResponse editar(Long id, CategoriaRequest request) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new CategoriaNoEncontradaException(id));

        if (categoriaRepository.existsByNombreAndIdNot(request.nombre(), id)) {
            throw new CategoriaYaExisteException(request.nombre());
        }

        categoria.setNombre(request.nombre());
        categoria.setDescripcion(request.descripcion());

        Categoria actualizada = categoriaRepository.save(categoria);
        return CategoriaResponse.from(actualizada);
    }

    @Transactional
    public void borrarPorId(Long id) {

        if(!categoriaRepository.existsById(id)){
            throw new CategoriaNoEncontradaException(id);
        }



        categoriaRepository.deleteById(id);

    }
}

package pe.surteya.backend.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import pe.surteya.backend.dto.CategoriaRequest;
import pe.surteya.backend.dto.CategoriaResponse;
import pe.surteya.backend.service.CategoriaService;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
@RequiredArgsConstructor
public class CategoriaController {

    private final CategoriaService categoriaService;

    @GetMapping
    public List<CategoriaResponse> listar() {
        return categoriaService.listar();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoriaResponse crear(@Valid @RequestBody CategoriaRequest request) {
        return categoriaService.crear(request);
    }

    @GetMapping("/{id}")
    public CategoriaResponse obtenerPorId(@PathVariable Long id){
        return categoriaService.obtenerPorId(id);
    }

    @PutMapping("/{id}")
    public CategoriaResponse editar(@PathVariable Long id,
                                    @Valid @RequestBody CategoriaRequest request) {
        return categoriaService.editar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id){
         categoriaService.borrarPorId(id);
    }
}

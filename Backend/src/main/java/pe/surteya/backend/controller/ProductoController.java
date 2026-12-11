package pe.surteya.backend.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import pe.surteya.backend.dto.ProductoRequest;
import pe.surteya.backend.dto.ProductoResponse;
import pe.surteya.backend.service.ProductoService;

import java.util.List;

@RequestMapping("/api/productos")
@RestController
@RequiredArgsConstructor
public class ProductoController {


    private final ProductoService productoService;

    @GetMapping
    public List<ProductoResponse> Listar(){
        return productoService.listar();
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public ProductoResponse Crear(@Valid @RequestBody ProductoRequest request){

        return productoService.guardar(request);

    }

    @GetMapping("/{id}")
    public ProductoResponse buscarPorId(@PathVariable Long id){

        return productoService.buscarPorId(id);

    }

   @PutMapping("/{id}")
     public ProductoResponse editar(@PathVariable Long id ,@Valid @RequestBody ProductoRequest request ){
        return productoService.editar(request,id);
   }

   @DeleteMapping("/{id}")
   @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id){
        productoService.eliminar(id);
   }



}

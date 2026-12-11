package pe.surteya.backend.service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.surteya.backend.dto.CategoriaResponse;
import pe.surteya.backend.dto.ProductoRequest;
import pe.surteya.backend.dto.ProductoResponse;
import pe.surteya.backend.exception.CategoriaNoEncontradaException;
import pe.surteya.backend.exception.ProductoNoEncontradoException;
import pe.surteya.backend.model.Categoria;
import pe.surteya.backend.model.Producto;
import pe.surteya.backend.repository.CategoriaRepository;
import pe.surteya.backend.repository.ProductoRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    public List<ProductoResponse> listar(){
        return productoRepository.findAll()
                .stream()
                .map(ProductoResponse::from)
                .toList();

    }
    @Transactional
    public ProductoResponse editar(ProductoRequest request, Long id){

           Producto producto = productoRepository.findById(id)
                   .orElseThrow(() -> new ProductoNoEncontradoException(id));


        Categoria categoria = categoriaRepository.findById(request.categoriaId())
                .orElseThrow(() -> new CategoriaNoEncontradaException(request.categoriaId()));

       producto.setNombre(request.nombre());
       producto.setDescripcion(request.descripcion());
       producto.setPrecio(request.precio());
       producto.setStock(request.stock());
       producto.setCategoria(categoria);

       Producto actualizado = productoRepository.save(producto);
       return ProductoResponse.from(actualizado);

    }


    @Transactional
    public ProductoResponse guardar(ProductoRequest request ){


        Categoria categoria = categoriaRepository.findById(request.categoriaId())
                .orElseThrow(() -> new CategoriaNoEncontradaException(request.categoriaId()));

        Producto producto = new Producto();
        producto.setNombre(request.nombre());
        producto.setDescripcion(request.descripcion());
        producto.setPrecio(request.precio());
        producto.setStock(request.stock());
        producto.setCategoria(categoria);

        Producto Guardado = productoRepository.save(producto);

          return ProductoResponse.from(Guardado);

    }



    @Transactional
    public ProductoResponse buscarPorId(Long id){
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNoEncontradoException(id));
        return ProductoResponse.from(producto);
    }


    @Transactional
    public void eliminar( Long id){

        if(!productoRepository.existsById(id)){
            throw new RuntimeException("No se pudo eliminar el producto por que no existe.");
        }
        productoRepository.deleteById(id);
    }





}

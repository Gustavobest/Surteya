package pe.surteya.backend.controller;


import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.surteya.backend.model.Categoria;
import pe.surteya.backend.repository.CategoriaRepository;
import pe.surteya.backend.service.CategoriaService;

import java.util.List;

@RequiredArgsConstructor
@RequestMapping("/api/categorias")
@RestController
public class CategoriaController {

    public final CategoriaService categoriaService;


    @GetMapping
    public List<Categoria> listCategoria(){

        return categoriaService.listCategoria();
    }

}

package pe.surteya.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.surteya.backend.model.Categoria;
import pe.surteya.backend.repository.CategoriaRepository;

import java.util.List;


@RequiredArgsConstructor
@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public  List<Categoria> listCategoria(){


        List<Categoria> existente = categoriaRepository.findAll();

     return  existente;
    }




}

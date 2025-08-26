package com.brenddev.estoque_api.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.brenddev.estoque_api.model.Categoria;
import com.brenddev.estoque_api.repository.CategoriaRepository;

@Service
public class CategoriaService {

    @Autowired 
    private CategoriaRepository categoriaRepository; 

    public CategoriaService(CategoriaRepository categoriaRepository){
        this.categoriaRepository = categoriaRepository;
    }

    public List<Categoria> listarcategoria(){
        return categoriaRepository.findAll();
    }
    public Optional<Categoria> buscar(Long Id){
        return categoriaRepository.findById(Id);
    }
    public Categoria salvCategoria(Categoria categoria){
        return categoriaRepository.save(categoria);
    }
    public void deletar(Long Id){
        categoriaRepository.deleteById(Id);
    }

}

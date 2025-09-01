package com.brenddev.estoqueapi.Service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

import com.brenddev.estoqueapi.model.Categoria;
import com.brenddev.estoqueapi.repository.CategoriaRepository;

@Service
public class CategoriaService {

    private final CategoriaRepository repository; 

    public CategoriaService(CategoriaRepository repository){
        this.repository = repository;
    }

    public List<Categoria> listarTodos(){
        return repository.findAll();
    }
    public Optional<Categoria> buscar(Long id){
        return repository.findById(id);
    }
    public Categoria salvar(Categoria categoria){
        return repository.save(categoria);
    }
    public void deletar(Long id){
        repository.deleteById(id);
    }

}

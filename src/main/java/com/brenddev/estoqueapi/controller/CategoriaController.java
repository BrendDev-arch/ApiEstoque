package com.brenddev.estoqueapi.controller;

import java.util.List;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.brenddev.estoqueapi.Service.CategoriaService;
import com.brenddev.estoqueapi.model.Categoria;


@RestController
@RequestMapping("/categorias")
public class CategoriaController {

   
    private final CategoriaService service;

    public CategoriaController(CategoriaService service){
        this.service = service;
    }

    @GetMapping
    public List<Categoria> listar(){
        return service.listarTodos();
    }

    @GetMapping("/{Id}")
    public ResponseEntity<Categoria> busca(@PathVariable Long id){
        return service.buscar(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());    
    }

    @PostMapping
    public Categoria criarCategoria(@RequestBody Categoria categoria){
        return service.salvar(categoria);
    }

    @PutMapping("/{Id}")
    public ResponseEntity<Categoria> atualizar(@PathVariable Long id, @RequestBody Categoria categoria){
        return service.buscar(id)
                .map(c -> {
                    categoria.setId(id); 
                    return ResponseEntity.ok(service.salvar(categoria));
                })
                .orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/{Id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        if (service.buscar(id).isPresent()) {
            service.deletar(id);
            return ResponseEntity.noContent().build(); 
        }
        return ResponseEntity.notFound().build(); 
    }

}

   



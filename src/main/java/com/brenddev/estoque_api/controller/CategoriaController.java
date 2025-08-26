package com.brenddev.estoque_api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.brenddev.estoque_api.Service.CategoriaService;
import com.brenddev.estoque_api.model.Categoria;


@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService){
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public List<Categoria> listar(){
        return categoriaService.listarcategoria();
    }

    @GetMapping("/{Id}")
    public ResponseEntity<Categoria> busca(@PathVariable Long Id){
        return categoriaService.buscar(Id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());    
    }

    @PostMapping
    public Categoria criarCategoria(@RequestBody Categoria categoria){
        return categoriaService.salvCategoria(categoria);
    }

    @PutMapping("/{Id}")
    public ResponseEntity<Categoria> atualizar(@PathVariable Long Id, @RequestBody Categoria categoria){
        return categoriaService.buscar(Id)
                .map(c -> {
                    categoria.setId(Id); 
                    return ResponseEntity.ok(categoriaService.salvCategoria(categoria));
                })
                .orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/{Id}")
    public ResponseEntity<Void> delete(@PathVariable Long Id){
        if (categoriaService.buscar(Id).isPresent()) {
            categoriaService.deletar(Id);
            return ResponseEntity.noContent().build(); 
        }
        return ResponseEntity.notFound().build(); 
    }

}

   



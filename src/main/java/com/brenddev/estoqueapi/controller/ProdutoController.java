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

import com.brenddev.estoqueapi.Service.ProdutoService;
import com.brenddev.estoqueapi.model.Produto;


@RestController //@RestController → indica que é um controller REST, retorna JSON.
@RequestMapping("/produtos") //@RequestMapping("/produtos") → define a rota base para todos os endpoints(é um endereço (geralmente um URL) que permite que um aplicativo acesse uma função ou recurso específico de outro aplicativo através de uma Interface de Programação de Aplicações (API)) de produtos.
public class ProdutoController {
   
    private final ProdutoService service;

    public ProdutoController(ProdutoService service){
        this.service = service;
    }

    @GetMapping //GET /produtos → retorna a lista de todos os produtos.
    public List<Produto> listarprodutos(){
        return service.listarTodos();
    }

    @GetMapping("/{Id}")
    public ResponseEntity<Produto> buscar(@PathVariable Long id){
        return service.buscarPorID(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
        // GET /produtos/{id} → retorna o produto por ID.
        // Se existir → retorna 200 OK com produto.
        // Se não existir → retorna 404 Not Found.
    }

    @PostMapping
    public Produto criar(@RequestBody Produto produto){
        return service.salvar(produto);
    }
    //POST /produtos → cria um novo produto.
    //@RequestBody → o Spring converte o JSON enviado no body em um objeto Produto.
    @PutMapping("/{Id}")
    public ResponseEntity<Produto> atualizar(@PathVariable Long id, @RequestBody Produto produto) {
        return service.buscarPorID(id)
                .map(p -> {
                    produto.setId(id); 
                    return ResponseEntity.ok(service.salvar(produto));
                })
                .orElse(ResponseEntity.notFound().build());
    }
    //PUT /produtos/{id} → atualiza um produto existente.
    //Primeiro busca o produto → se existir, atualiza → se não, retorna 404.
    @DeleteMapping("/{Id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (service.buscarPorID(id).isPresent()) {
            service.deletar(id);
            return ResponseEntity.noContent().build(); 
        }
        return ResponseEntity.notFound().build(); 
    }
    // ResponseEntity uma classe do Spring usada para retornar respostas HTTP completas de um controller REST.
    // @PathVariable é uma anotação usada para capturar valores que estão na URL da requisição e passá-los como parâmetros para o método do controller.
    // DELETE /produtos/{id} → remove o produto do banco
    // Retorna 204 No Content se deletado ou 404 se não existe.




}

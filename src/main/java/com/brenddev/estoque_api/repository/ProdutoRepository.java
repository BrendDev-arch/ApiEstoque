package com.brenddev.estoque_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.brenddev.estoque_api.model.Produto;

@Repository//@Repository → indica que esta interface é um repositório Spring, responsável por acessar o banco.

/*extends JpaRepository<Produto, Long> → herda métodos prontos para CRUD, como:

save() → salvar ou atualizar produto

findAll() → listar todos

findById() → buscar por ID

deleteById() → deletar por ID */
 
public interface ProdutoRepository extends JpaRepository<Produto,Long>  {

}

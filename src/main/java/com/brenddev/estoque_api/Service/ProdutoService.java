package com.brenddev.estoque_api.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.brenddev.estoque_api.model.Produto;
import com.brenddev.estoque_api.repository.ProdutoRepository;



@Service// @Service → indica que é uma camada de serviço, responsável por regra de negócio, separando do controller.
public class ProdutoService {

    @Autowired // @Autowired → injeta automaticamente o repositório no serviço para acesso ao banco.
    private ProdutoRepository produtoRepository; //private restringe o acesso de membros (variáveis ou métodos) apenas à classe em que são declarados, e final declara que o membro não pode ser modificado após a inicialização (para variáveis) ou que o método não pode ser sobrescrito (para métodos).

    public ProdutoService(ProdutoRepository produtoRepository){  
        this.produtoRepository = produtoRepository;
    }

    public List<Produto> listartodos() {
        return produtoRepository.findAll();
    }
    //Retorna um Optional → pode existir ou não
    public Optional<Produto> buscarPorID(Long Id) {
        return produtoRepository.findById(Id);

    }
    public Produto salvar(Produto produto){
        return produtoRepository.save(produto);
    }
    //Deleta o produto pelo id
    public void deletar(Long Id) {
        produtoRepository.deleteById(Id);
    }

   

}

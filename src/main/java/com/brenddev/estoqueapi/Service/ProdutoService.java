package com.brenddev.estoqueapi.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.brenddev.estoqueapi.model.Produto;
import com.brenddev.estoqueapi.repository.ProdutoRepository;



@Service// @Service → indica que é uma camada de serviço, responsável por regra de negócio, separando do controller.
public class ProdutoService {

    // @Autowired → injeta automaticamente o repositório no serviço para acesso ao banco.
    private final ProdutoRepository repository; //private restringe o acesso de membros (variáveis ou métodos) apenas à classe em que são declarados, e final declara que o membro não pode ser modificado após a inicialização (para variáveis) ou que o método não pode ser sobrescrito (para métodos).

    public ProdutoService( ProdutoRepository repository){
        this.repository = repository;
    }

    public List<Produto> listarTodos() {
        return repository.findAll();
    }
    //Retorna um Optional → pode existir ou não
    public Optional<Produto> buscarPorID(Long id) {
        return repository.findById(id);

    }
    public Produto salvar(Produto produto){
        return repository.save(produto);
    }
    //Deleta o produto pelo id
    public void deletar(Long id) {
        repository.deleteById(id);
    }

}

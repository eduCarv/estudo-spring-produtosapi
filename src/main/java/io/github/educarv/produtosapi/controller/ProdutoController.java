package io.github.educarv.produtosapi.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.github.educarv.produtosapi.model.Produto;
import io.github.educarv.produtosapi.repository.ProdutoRepository;

@RestController // Anotação para indicar que essa classe é um controlador REST, recebe queries HTTP e retorna respostas HTTP.
@RequestMapping("/produtos") // Anotação para indicar o caminho base para as requisições HTTP que serão tratadas por esse controlador.
public class ProdutoController {

    private ProdutoRepository produtoRepository;

    public ProdutoController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }


    /**
     * Enviar dados, salvar dados, criar algum recurso no servidor usamos POST
     * Se não for definido um path, para o método, ele vai assumir o path definido na classe, no caso "/produtos"
     * e qualquer requisição POST para "/produtos" vai ser tratada por esse método.
     */
    @PostMapping 
    public Produto salvar(@RequestBody Produto produto) {
        System.out.println("Produto recebido: " + produto);
        var id = UUID.randomUUID().toString(); //Auto increment manual 
        produto.setId(id);
        produtoRepository.save(produto);
        return produto;
    }


    @GetMapping("/{id}")
    public Produto obterPorId(@PathVariable("id") String id) {
        // Optional<Produto> produtoOptional = produtoRepository.findById(id);
        // return produto.isPresent() ? produto.get() : null;

        return produtoRepository.findById(id).orElse(null);
    }


    @DeleteMapping("/{id}")
    public void excluirProduto(@PathVariable("id") String id) {
        //Em uma aplicaçao real o ideál seria apenas desativar o produto, e não excluir, para manter o histórico de vendas, por exemplo. Algo como:
        // Produto produto = produtoRepository.findById(id).orElse(null);
        // if (produto != null) {
        //     produto.setAtivo(false);
        //     produtoRepository.save(produto);
        // }
        produtoRepository.deleteById(id);
    }


    @PutMapping("/{id}")
    public void atualizarProduto(@PathVariable("id") String id, @RequestBody Produto produto) {
        produto.setId(id);
        produtoRepository.save(produto);
    }

    @GetMapping
    public List<Produto> buscarProdutos(@RequestParam(value = "nome", required = false) String nome) {
        return produtoRepository.findByNome(nome);
    }
}

package io.github.educarv.produtosapi.controller;

import java.util.UUID;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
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
}

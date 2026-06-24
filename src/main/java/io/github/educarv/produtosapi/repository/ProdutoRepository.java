package io.github.educarv.produtosapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import io.github.educarv.produtosapi.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, String> {

}
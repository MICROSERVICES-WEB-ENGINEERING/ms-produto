package com.github.cidarosa.ms.produto.Repositories;

import com.github.cidarosa.ms.produto.entities.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}

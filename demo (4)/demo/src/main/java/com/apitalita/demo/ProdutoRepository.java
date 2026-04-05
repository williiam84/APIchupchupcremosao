package com.apitalita.demo;

import com.apitalita.demo.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    // JpaRepository já tem findById, save, deleteById, findAll etc
}

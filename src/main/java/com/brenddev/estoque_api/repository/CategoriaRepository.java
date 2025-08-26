package com.brenddev.estoque_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.brenddev.estoque_api.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria,Long> {

}

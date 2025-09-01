package com.brenddev.estoqueapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.brenddev.estoqueapi.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria,Long> {

}

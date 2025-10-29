package com.categoria.categoria_server.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.categoria.categoria_server.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer>{

}

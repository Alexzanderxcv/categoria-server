package com.categoria.categoria_server.service;

import java.util.List;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.categoria.categoria_server.model.Categoria;
import com.categoria.categoria_server.repository.CategoriaRepository;

@Service
@RequiredArgsConstructor
public class CategoriaService {
    private final CategoriaRepository categoriaRepository;

    public List<Categoria> listar() {
        return categoriaRepository.findAll();
    }

    public Categoria guardar(Categoria c) {
        return categoriaRepository.save(c);
    }

    public void eliminar(Integer id) {
        categoriaRepository.deleteById(id);
    }

}

package com.gustavo.controle_de_gastos.service;

import com.gustavo.controle_de_gastos.model.Categoria;
import com.gustavo.controle_de_gastos.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public Categoria criar(Categoria categoria){
        if (categoria.getNome() == null || categoria.getNome().isBlank()){
            throw new IllegalArgumentException("O nome da categoria é obrigatorio");
        }
        return categoriaRepository.save(categoria);
    }

    public List<Categoria> listar(){
        return categoriaRepository.findAll();
    }
}

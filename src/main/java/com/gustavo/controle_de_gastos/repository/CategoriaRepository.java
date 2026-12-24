package com.gustavo.controle_de_gastos.repository;

import com.gustavo.controle_de_gastos.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}

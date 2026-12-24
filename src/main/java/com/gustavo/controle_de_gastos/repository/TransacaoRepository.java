package com.gustavo.controle_de_gastos.repository;

import com.gustavo.controle_de_gastos.model.Categoria;
import com.gustavo.controle_de_gastos.model.TipoTransacao;
import com.gustavo.controle_de_gastos.model.Transacao;
import org.springframework.cglib.core.Local;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface TransacaoRepository extends JpaRepository<Transacao, Long> {

    List<Transacao> findByCategoria(Categoria categoria);

    List<Transacao> findByDataBetween(LocalDate inicio, LocalDate fim);

    @Query("SELECT SUM(t.valor) FROM Transacao t " +
            "WHERE t.tipo = :tipo AND t.data BETWEEN :inicio AND :fim")
    BigDecimal somarPorTipo(@Param("tipo")TipoTransacao tipo,
                            @Param("inicio") LocalDate inicio,
                            @Param("fim") LocalDate fim);
}

package com.gustavo.controle_de_gastos.service;

import com.gustavo.controle_de_gastos.model.TipoTransacao;
import com.gustavo.controle_de_gastos.model.Transacao;
import com.gustavo.controle_de_gastos.repository.TransacaoRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

@Service
public class TransacaoService {

    private final TransacaoRepository transacaoRepository;

    public TransacaoService(TransacaoRepository transacaoRepository) {
        this.transacaoRepository = transacaoRepository;
    }

    @Transactional
    public Transacao registrar(Transacao transacao){
        BigDecimal valor = transacao.getValor();

        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("O valor deve ser maior que zero.");
        }
        transacao.setValor(valor.setScale(2, RoundingMode.HALF_UP));
        return transacaoRepository.save(transacao);
    }

    public BigDecimal totalPorTipo(TipoTransacao tipo, LocalDate inicio, LocalDate fim){
        BigDecimal total = transacaoRepository.somarPorTipo(tipo, inicio, fim);
        return total != null ? total : BigDecimal.ZERO;
    }

    public BigDecimal saldo(LocalDate inicio, LocalDate fim){
        BigDecimal receitas = totalPorTipo(TipoTransacao.RECEITA, inicio, fim);
        BigDecimal despesas = totalPorTipo(TipoTransacao.DESPESA, inicio, fim);
        return receitas.subtract(despesas);
    }
}

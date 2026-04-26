package com.logica.financeira.services;

import com.logica.financeira.dtos.response.TopDespesaDTO;
import com.logica.financeira.entities.Transacao;
import com.logica.financeira.entities.enums.TipoTransacao;
import com.logica.financeira.exceptions.ResourceNotFoundException;
import com.logica.financeira.repositories.TransacaoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransacaoService {

    private final TransacaoRepository transacaoRepository;

    public TransacaoService(TransacaoRepository transacaoRepository) {
        this.transacaoRepository = transacaoRepository;
    }

    public List<TopDespesaDTO> obterTopDespesasDoMes(Long usuarioId, YearMonth anoMes) {
        LocalDate inicio = anoMes.atDay(1);
        LocalDate fim = anoMes.atEndOfMonth();

        return transacaoRepository.findByUsuarioIdAndDataBetween(usuarioId, inicio, fim)
                .stream()
                .filter(t -> t.getTipo() == TipoTransacao.DESPESA)
                .sorted(Comparator.comparing(Transacao::getValor).reversed())
                .limit(5)
                .map(t -> new TopDespesaDTO(t.getDescricao(), t.getValor()))
                .collect(Collectors.toList());
    }

    public Transacao registrarTransacao(Transacao transacao) {
        return transacaoRepository.save(transacao);
    }

    public List<Transacao> findAll() {
        return transacaoRepository.findAll();
    }

    public Transacao findById(Long id) {
        return transacaoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transação não encontrada: " + id));
    }

    public Transacao update(Long id, Transacao transacaoDetails) {
        Transacao transacao = findById(id);
        transacao.setDescricao(transacaoDetails.getDescricao());
        transacao.setValor(transacaoDetails.getValor());
        transacao.setData(transacaoDetails.getData());
        transacao.setTipo(transacaoDetails.getTipo());
        return transacaoRepository.save(transacao);
    }

    public void delete(Long id) {
        transacaoRepository.deleteById(id);
    }
}

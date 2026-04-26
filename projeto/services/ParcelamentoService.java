package com.logica.financeira.services;

import com.logica.financeira.dtos.mapper.ParcelamentoDTOMapper;
import com.logica.financeira.dtos.response.ParcelamentoDTO;
import com.logica.financeira.entities.Parcelamento;
import com.logica.financeira.exceptions.ResourceNotFoundException;
import com.logica.financeira.repositories.ParcelamentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ParcelamentoService {

    private final ParcelamentoRepository parcelamentoRepository;
    private final ParcelamentoDTOMapper parcelamentoDTOMapper;

    public ParcelamentoService(ParcelamentoRepository parcelamentoRepository,
                               ParcelamentoDTOMapper parcelamentoDTOMapper) {
        this.parcelamentoRepository = parcelamentoRepository;
        this.parcelamentoDTOMapper = parcelamentoDTOMapper;
    }

    public ParcelamentoDTO findByIdDTO(Long id) {
        return parcelamentoRepository.findById(id)
                .map(parcelamentoDTOMapper)
                .orElseThrow(() -> new ResourceNotFoundException("Parcelamento não encontrado: " + id));
    }

    public List<ParcelamentoDTO> findAllDTO() {
        return parcelamentoRepository.findAll()
                .stream()
                .map(parcelamentoDTOMapper)
                .collect(Collectors.toList());
    }

    public Parcelamento create(Parcelamento parcelamento) {
        return parcelamentoRepository.save(parcelamento);
    }

    public List<Parcelamento> findAll() {
        return parcelamentoRepository.findAll();
    }

    public Parcelamento findById(Long id) {
        return parcelamentoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Parcelamento não encontrado: " + id));
    }

    public Parcelamento update(Long id, Parcelamento parcelamentoDetails) {
        Parcelamento parcelamento = findById(id);
        parcelamento.setValorParcela(parcelamentoDetails.getValorParcela());
        parcelamento.setQuantidadeParcelas(parcelamentoDetails.getQuantidadeParcelas());
        parcelamento.setValorTotal(parcelamentoDetails.getValorTotal());
        return parcelamentoRepository.save(parcelamento);
    }

    public void delete(Long id) {
        parcelamentoRepository.deleteById(id);
    }
}

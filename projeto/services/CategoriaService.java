package com.logica.financeira.services;

import com.logica.financeira.dtos.mapper.CategoriaDTOMapper;
import com.logica.financeira.dtos.response.CategoriaDTO;
import com.logica.financeira.entities.Categoria;
import com.logica.financeira.exceptions.ResourceNotFoundException;
import com.logica.financeira.repositories.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final CategoriaDTOMapper categoriaDTOMapper;

    public CategoriaService(CategoriaRepository categoriaRepository,
                            CategoriaDTOMapper categoriaDTOMapper) {
        this.categoriaRepository = categoriaRepository;
        this.categoriaDTOMapper = categoriaDTOMapper;
    }

    public CategoriaDTO findByIdCategoriaDTO(Long id) {
        return categoriaRepository.findById(id)
                .map(categoriaDTOMapper)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada: " + id));
    }

    public List<CategoriaDTO> findAllDTO() {
        return categoriaRepository.findAll()
                .stream()
                .map(categoriaDTOMapper)
                .collect(Collectors.toList());
    }

    public Categoria create(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }

    public List<Categoria> findAll() {
        return categoriaRepository.findAll();
    }

    public Categoria findById(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada: " + id));
    }

    public Categoria update(Long id, Categoria categoriaDetails) {
        Categoria categoria = findById(id);
        categoria.setNome(categoriaDetails.getNome());
        return categoriaRepository.save(categoria);
    }

    public void delete(Long id) {
        categoriaRepository.deleteById(id);
    }
}

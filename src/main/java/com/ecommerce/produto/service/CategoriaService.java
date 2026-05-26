package com.ecommerce.produto.service;

import com.ecommerce.produto.dto.CategoriaMapper;
import com.ecommerce.produto.dto.CategoriaRequest;
import com.ecommerce.produto.dto.CategoriaResponse;
import com.ecommerce.produto.repository.CategoriaRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final CategoriaMapper categoriaMapper;

    public Integer addCategoria(CategoriaRequest request) {
        var categoria = categoriaMapper.toCategoria(request);
        return categoriaRepository.save(categoria).getId();
    }

    public CategoriaResponse findById(Integer id) {
        return categoriaRepository.findById(id)
                .map(categoriaMapper::toCategoriaResponse)
                .orElseThrow(() -> new EntityNotFoundException("Categoria não encontrada para o id: " + id));
    }

    public List<CategoriaResponse> findAll() {
        return categoriaRepository.findAll()
                .stream()
                .map(categoriaMapper::toCategoriaResponse)
                .collect(Collectors.toList());
    }
}

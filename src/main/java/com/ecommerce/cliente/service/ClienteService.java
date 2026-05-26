package com.ecommerce.cliente.service;

import com.ecommerce.cliente.dto.ClienteMapper;
import com.ecommerce.cliente.dto.ClienteRequest;
import com.ecommerce.cliente.dto.ClienteResponse;
import com.ecommerce.cliente.entity.Cliente;
import com.ecommerce.cliente.exception.ClienteNotFoundException;
import com.ecommerce.cliente.repository.ClienteRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;

    public String addCliente(@Valid ClienteRequest request) {
        var cliente = clienteRepository.save(clienteMapper.toCliente(request));
        return cliente.getId();
    }

    public void updateCliente(ClienteRequest request) {
        var cliente = this.clienteRepository.findById(request.id())
                .orElseThrow(() -> new ClienteNotFoundException(
                        String.format("Erro ao atualizar cliente. Nenhum cliente encontrado para o ID: %s", request.id())
                ));
        mergeCliente(cliente, request);
        this.clienteRepository.save(cliente);
    }

    private void mergeCliente(Cliente cliente, ClienteRequest request) {
        if (StringUtils.hasText(request.nome())) {
            cliente.setNome(request.nome());
        }
        if (StringUtils.hasText(request.sobrenome())) {
            cliente.setSobrenome(request.sobrenome());
        }
        if (StringUtils.hasText(request.email())) {
            cliente.setEmail(request.email());
        }
        if (request.endereco() != null) {
            cliente.setEndereco(request.endereco());
        }
    }

    public List<ClienteResponse> findAllClientes() {
        return this.clienteRepository.findAll()
                .stream()
                .map(this.clienteMapper::toClienteResponse)
                .collect(Collectors.toList());
    }

    public ClienteResponse findById(String id) {
        return this.clienteRepository.findById(id)
                .map(clienteMapper::toClienteResponse)
                .orElseThrow(() -> new ClienteNotFoundException(
                        String.format("Nenhum cliente encontrado para o id: %s", id)
                ));
    }

    public void deleteCliente(String id) {
        this.clienteRepository.deleteById(id);
    }
}

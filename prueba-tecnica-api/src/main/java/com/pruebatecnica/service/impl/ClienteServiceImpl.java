package com.pruebatecnica.service.impl;

import com.pruebatecnica.entity.Cliente;
import com.pruebatecnica.repository.ClienteRepository;
import com.pruebatecnica.service.ClienteService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteServiceImpl(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    @Override
    public Cliente guardar(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    @Override
    public Cliente buscarPorId(Long id) {
        return clienteRepository.findById(id).orElse(null);
    }

    @Override
    public Cliente actualizar(Long id, Cliente cliente) {
        return clienteRepository.findById(id)
                .map(existente -> {
                    existente.setNombre(cliente.getNombre());
                    existente.setTipo(cliente.getTipo());
                    existente.setComentario(cliente.getComentario());
                    return clienteRepository.save(existente);
                }).orElse(null);
    }

    @Override
    public void eliminar(Long id) {
        clienteRepository.deleteById(id);
    }
}

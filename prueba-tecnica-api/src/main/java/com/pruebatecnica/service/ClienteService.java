package com.pruebatecnica.service;

import com.pruebatecnica.entity.Cliente;

import java.util.List;

public interface ClienteService {

    List<Cliente> listarTodos();

    Cliente guardar(Cliente cliente);

    Cliente buscarPorId(Long id);

    Cliente actualizar(Long id, Cliente cliente);

    void eliminar(Long id);

}

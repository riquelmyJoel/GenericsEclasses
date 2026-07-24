package service;

import domain.Cliente;

public interface IClienteService
        extends IGenericService<Cliente, Long> {

    Cliente buscarPorCPF(Long cpf);
}
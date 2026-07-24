package service;

import dao.IClienteDao;
import domain.Cliente;

public class ClienteService
        extends GenericService<Cliente, Long>
        implements IClienteService {

    private IClienteDao clienteDao;

    public ClienteService(IClienteDao clienteDao) {
        super(clienteDao);
        this.clienteDao = clienteDao;
    }

    @Override
    public Cliente buscarPorCPF(Long cpf) {
        return clienteDao.buscarPorCPF(cpf);
    }
}
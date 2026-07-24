package dao;

import dao.generics.IGenericDAO;
import domain.Cliente;

public interface IClienteDao
        extends IGenericDAO<Cliente, Long> {

    Cliente buscarPorCPF(Long cpf);
}
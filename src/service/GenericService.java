package service;

import dao.Persistente;
import dao.TipoChaveNaoEncontradaException;
import dao.generics.IGenericDAO;

import java.io.Serializable;

public abstract class GenericService<T extends Persistente, E extends Serializable>
        implements IGenericService<T, E> {

    private IGenericDAO<T, E> dao;

    public GenericService(IGenericDAO<T, E> dao) {
        this.dao = dao;
    }

    @Override
    public Boolean salvar(T entity)
            throws TipoChaveNaoEncontradaException {

        return dao.cadastrar(entity);
    }

    @Override
    public void excluir(E valor) {
        dao.excluir(valor);
    }

    @Override
    public void alterar(T entity)
            throws TipoChaveNaoEncontradaException {

        dao.alterar(entity);
    }

    @Override
    public T consultar(E valor) {
        return dao.consultar(valor);
    }
}
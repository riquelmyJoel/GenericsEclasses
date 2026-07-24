package dao.generics;

import dao.Persistente;
import dao.TipoChaveNaoEncontradaException;

import java.io.Serializable;
import java.util.Collection;

public interface IGenericDAO<T extends Persistente, E extends Serializable> {

    E getChave(T entity) throws TipoChaveNaoEncontradaException;

    Boolean cadastrar(T entity)
            throws TipoChaveNaoEncontradaException;

    void excluir(E valor);

    void alterar(T entity)
            throws TipoChaveNaoEncontradaException;

    T consultar(E valor);

    Collection<T> buscarTodos();
}
package service;

import dao.Persistente;
import dao.TipoChaveNaoEncontradaException;

import java.io.Serializable;

public interface IGenericService<T extends Persistente, E extends Serializable> {

    Boolean salvar(T entity)
            throws TipoChaveNaoEncontradaException;

    void excluir(E valor);

    void alterar(T entity)
            throws TipoChaveNaoEncontradaException;

    T consultar(E valor);
}
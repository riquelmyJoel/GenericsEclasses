package dao.generics;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import anotacao.TipoChave;
import dao.Persistente;
import dao.TipoChaveNaoEncontradaException;

public abstract class GenericDAO<T extends Persistente, E extends Serializable>
        implements IGenericDAO<T, E> {

    private SingletonMap singletonMap;

    public abstract Class<T> getTipoClasse();

    public abstract void atualizarDados(
            T entity,
            T entityCadastrado
    );

    public GenericDAO() {
        this.singletonMap = SingletonMap.getInstance();
    }

    @Override
    public E getChave(T entity)
            throws TipoChaveNaoEncontradaException {

        Field[] fields = entity.getClass().getDeclaredFields();

        for (Field field : fields) {

            if (field.isAnnotationPresent(TipoChave.class)) {

                TipoChave tipoChave =
                        field.getAnnotation(TipoChave.class);

                String nomeMetodo = tipoChave.value();

                try {

                    Method method =
                            entity.getClass()
                                    .getMethod(nomeMetodo);

                    return (E) method.invoke(entity);

                } catch (
                        NoSuchMethodException |
                        IllegalAccessException |
                        InvocationTargetException e
                ) {

                    throw new TipoChaveNaoEncontradaException(
                            "Chave principal do objeto "
                                    + entity.getClass().getName()
                                    + " não encontrada",
                            e
                    );
                }
            }
        }

        String msg =
                "Chave principal do objeto "
                        + entity.getClass().getName()
                        + " não encontrada";

        throw new TipoChaveNaoEncontradaException(msg);
    }

    @Override
    public Boolean cadastrar(T entity)
            throws TipoChaveNaoEncontradaException {

        Map<E, T> mapaInterno = getMapa();

        E chave = getChave(entity);

        if (mapaInterno.containsKey(chave)) {
            return false;
        }

        mapaInterno.put(chave, entity);

        return true;
    }

    private Map<E, T> getMapa() {

        Map<E, T> mapaInterno =
                (Map<E, T>) singletonMap
                        .getMap()
                        .get(getTipoClasse());

        if (mapaInterno == null) {

            mapaInterno = new HashMap<>();

            singletonMap
                    .getMap()
                    .put(getTipoClasse(), mapaInterno);
        }

        return mapaInterno;
    }

    @Override
    public void excluir(E valor) {

        Map<E, T> mapaInterno = getMapa();

        mapaInterno.remove(valor);
    }

    @Override
    public void alterar(T entity)
            throws TipoChaveNaoEncontradaException {

        Map<E, T> mapaInterno = getMapa();

        E chave = getChave(entity);

        T objetoCadastrado =
                mapaInterno.get(chave);

        if (objetoCadastrado != null) {

            atualizarDados(
                    entity,
                    objetoCadastrado
            );
        }
    }

    @Override
    public T consultar(E valor) {

        Map<E, T> mapaInterno = getMapa();

        return mapaInterno.get(valor);
    }

    @Override
    public Collection<T> buscarTodos() {

        Map<E, T> mapaInterno = getMapa();

        return mapaInterno.values();
    }
}
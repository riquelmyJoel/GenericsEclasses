package dao;

import dao.generics.GenericDAO;
import domain.Cliente;

public class ClienteDaoMock
        extends GenericDAO<Cliente, Long>
        implements IClienteDao {

    @Override
    public Class<Cliente> getTipoClasse() {
        return Cliente.class;
    }

    @Override
    public void atualizarDados(
            Cliente entity,
            Cliente entityCadastrado) {

        entityCadastrado.setNome(entity.getNome());
        entityCadastrado.setCidade(entity.getCidade());
        entityCadastrado.setEndereco(entity.getEndereco());
        entityCadastrado.setEstado(entity.getEstado());
        entityCadastrado.setNumero(entity.getNumero());
        entityCadastrado.setTelefone(entity.getTelefone());
    }

    @Override
    public Cliente buscarPorCPF(Long cpf) {
        return consultar(cpf);
    }
}
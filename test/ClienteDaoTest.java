import dao.ClienteDaoMock;
import dao.IClienteDao;
import dao.TipoChaveNaoEncontradaException;
import domain.Cliente;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class ClienteDaoTest {

    private Cliente cliente;
    private IClienteDao clienteDao;

    public ClienteDaoTest() {
        clienteDao = new ClienteDaoMock();
    }

    @Before
    public void init() throws TipoChaveNaoEncontradaException {

        cliente = new Cliente();

        cliente.setCpf(1231231231L);
        cliente.setNome("joel");
        cliente.setCidade("pau a pique");
        cliente.setEndereco("Rua Fernando");
        cliente.setEstado("bahia");
        cliente.setNumero(123);
        cliente.setTelefone(74999999L);

        // Salva o cliente antes dos testes
        clienteDao.cadastrar(cliente);
    }

    @Test
    public void pesquisarCliente() {

        Cliente clienteConsultado =
                clienteDao.buscarPorCPF(cliente.getCpf());

        Assert.assertNotNull(clienteConsultado);
    }

    @Test
    public void salvarCliente() throws TipoChaveNaoEncontradaException {

        Cliente novoCliente = new Cliente();

        novoCliente.setCpf(99999999999L);
        novoCliente.setNome("Maria");

        Boolean retorno =
                clienteDao.cadastrar(novoCliente);

        Assert.assertTrue(retorno);
    }

    @Test
    public void excluirCliente() {

        clienteDao.excluir(cliente.getCpf());

        Cliente clienteConsultado =
                clienteDao.buscarPorCPF(cliente.getCpf());

        Assert.assertNull(clienteConsultado);
    }

    @Test
    public void alterarCliente() throws TipoChaveNaoEncontradaException {

        cliente.setNome("joel pereira");

        clienteDao.alterar(cliente);

        Cliente clienteConsultado =
                clienteDao.buscarPorCPF(cliente.getCpf());

        Assert.assertEquals(
                "joel pereira",
                clienteConsultado.getNome()
        );
    }
}
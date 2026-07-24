import dao.ClienteDaoMock;
import dao.IClienteDao;
import dao.TipoChaveNaoEncontradaException;
import domain.Cliente;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import service.ClienteService;
import service.IClienteService;

public class ClienteServiceTest {

    private IClienteService clienteService;
    private Cliente cliente;

    public ClienteServiceTest() {

        IClienteDao dao = new ClienteDaoMock();

        clienteService = new ClienteService(dao);
    }

    @Before
    public void init() {

        cliente = new Cliente();

        cliente.setCpf(1231231231L);
        cliente.setNome("joel");
        cliente.setCidade("pau a pique");
        cliente.setEndereco("Rua Fernando");
        cliente.setEstado("bahia");
        cliente.setNumero(123);
        cliente.setTelefone(74999999L);
    }

    @Test
    public void salvarCliente()
            throws TipoChaveNaoEncontradaException {

        Boolean retorno =
                clienteService.salvar(cliente);

        Assert.assertTrue(retorno);
    }

    @Test
    public void pesquisarCliente()
            throws TipoChaveNaoEncontradaException {

        clienteService.salvar(cliente);

        Cliente clienteConsultado =
                clienteService.buscarPorCPF(
                        cliente.getCpf()
                );

        Assert.assertNotNull(clienteConsultado);
    }

    @Test
    public void excluirCliente()
            throws TipoChaveNaoEncontradaException {

        clienteService.salvar(cliente);

        clienteService.excluir(
                cliente.getCpf()
        );

        Cliente clienteConsultado =
                clienteService.buscarPorCPF(
                        cliente.getCpf()
                );

        Assert.assertNull(clienteConsultado);
    }

    @Test
    public void alterarCliente()
            throws TipoChaveNaoEncontradaException {

        clienteService.salvar(cliente);

        cliente.setNome("joel pereira");

        clienteService.alterar(cliente);

        Cliente clienteAlterado =
                clienteService.buscarPorCPF(
                        cliente.getCpf()
                );

        Assert.assertEquals(
                "joel pereira",
                clienteAlterado.getNome()
        );
    }
}
/**
 *
 */
package br.com.glira;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import br.com.glira.dao.ClienteDaoMock;
import br.com.glira.dao.IClienteDAO;
import br.com.glira.domain.Cliente;
import br.com.glira.exceptions.TipoChaveNaoEncontradaException;
import br.com.glira.services.ClienteService;
import br.com.glira.services.IClienteService;

/**
 * @author gabriel.lira
 *
 */
public class ClienteServiceTest {

    private IClienteService clienteService;

    private Cliente cliente;

    public ClienteServiceTest() {
        IClienteDAO dao = new ClienteDaoMock();
        clienteService = new ClienteService(dao);
    }

    @Before
    public void init() {
        cliente = new Cliente();
        cliente.setCpf(12312312312L);
        cliente.setNome("Gabriel");
        cliente.setCidade("São Paulo");
        cliente.setEnd("End");
        cliente.setEstado("SP");
        cliente.setNumero(10);
        cliente.setTel(1199999999L);

    }

    @Test
    public void pesquisarCliente() {
        Cliente clienteConsultado = clienteService.buscarPorCPF(cliente.getCpf());
        Assert.assertNotNull(clienteConsultado);
    }

    @Test
    public void salvarCliente() throws TipoChaveNaoEncontradaException {
        Boolean retorno = clienteService.cadastrar(cliente);

        Assert.assertTrue(retorno);
    }

    @Test
    public void excluirCliente() {
        clienteService.excluir(cliente.getCpf());
    }

    @Test
    public void alterarCliente() throws TipoChaveNaoEncontradaException {
        cliente.setNome("Gabriel Lira");
        clienteService.alterar(cliente);

        Assert.assertEquals("Gabriel Lira", cliente.getNome());
    }
}

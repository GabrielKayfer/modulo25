/**
 *
 */
package br.com.glira;

import static org.junit.Assert.assertTrue;

import java.util.Collection;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import br.com.glira.dao.ClienteDAO;
import br.com.glira.dao.IClienteDAO;
import br.com.glira.dao.generic.SingletonMap;
import br.com.glira.domain.Cliente;
import br.com.glira.exceptions.TipoChaveNaoEncontradaException;

/**
 * @author gabriel.lira
 *
 */
public class ClienteDAOTest {

    private IClienteDAO clienteDao;

    private Cliente cliente;

    public ClienteDAOTest() {
        clienteDao = new ClienteDAO();
    }

    @Before
    public void init() throws TipoChaveNaoEncontradaException {
        SingletonMap.getInstance().clear();
        cliente = new Cliente();
        cliente.setCpf(12312312312L);
        cliente.setNome("Gabriel");
        cliente.setCidade("São Paulo");
        cliente.setEnd("End");
        cliente.setEstado("SP");
        cliente.setNumero(10);
        cliente.setTel(1199999999L);
        clienteDao.cadastrar(cliente);
    }

    @Test
    public void pesquisarCliente() {
        Cliente clienteConsultado = clienteDao.consultar(cliente.getCpf());
        Assert.assertNotNull(clienteConsultado);
    }

    @Test
    public void salvarCliente() throws TipoChaveNaoEncontradaException {
        cliente.setCpf(56565656565L);
        Boolean retorno = clienteDao.cadastrar(cliente);
        Assert.assertTrue(retorno);
    }


    @Test
    public void excluirCliente() {
        clienteDao.excluir(cliente.getCpf());
        Assert.assertNull(clienteDao.consultar(cliente.getCpf()));
    }

    @Test
    public void alterarCliente() throws TipoChaveNaoEncontradaException {
        cliente.setNome("Gabriel Lira");
        clienteDao.alterar(cliente);
        Cliente clienteAtualizado = clienteDao.consultar(cliente.getCpf());
        Assert.assertEquals("Gabriel Lira", clienteAtualizado.getNome());
    }

    @Test
    public void buscarTodos() throws TipoChaveNaoEncontradaException {
        Cliente outroCliente = new Cliente();
        outroCliente.setCpf(56565656565L);
        outroCliente.setNome("Cliente 2");
        outroCliente.setCidade("Sao Paulo");
        outroCliente.setEnd("Rua B");
        outroCliente.setEstado("SP");
        outroCliente.setNumero(20);
        outroCliente.setTel(1188888888L);
        clienteDao.cadastrar(outroCliente);

        Collection<Cliente> list = clienteDao.buscarTodos();
        assertTrue(list != null);
        assertTrue(list.size() == 2);
    }
}

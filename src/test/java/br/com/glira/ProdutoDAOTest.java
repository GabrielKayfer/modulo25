/**
 *
 */
package br.com.glira;

import static org.junit.Assert.assertTrue;

import java.math.BigDecimal;
import java.util.Collection;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import br.com.glira.dao.IProdutoDAO;
import br.com.glira.dao.ProdutoDAO;
import br.com.glira.dao.generic.SingletonMap;
import br.com.glira.domain.Produto;
import br.com.glira.exceptions.TipoChaveNaoEncontradaException;

/**
 * @author gabriel.lira
 *
 */
public class ProdutoDAOTest {

    private IProdutoDAO produtoDao;

    private Produto produto;

    public ProdutoDAOTest() {
        produtoDao = new ProdutoDAO();
    }

    @Before
    public void init() throws TipoChaveNaoEncontradaException {
        SingletonMap.getInstance().clear();
        produto = new Produto();
        produto.setCodigo("A1");
        produto.setDescricao("Produto 1");
        produto.setNome("Produto 1");
        produto.setValor(BigDecimal.TEN);
        produtoDao.cadastrar(produto);
    }

    @Test
    public void pesquisar() {
        Produto produto = this.produtoDao.consultar(this.produto.getCodigo());
        Assert.assertNotNull(produto);
    }

    @Test
    public void salvar() throws TipoChaveNaoEncontradaException {
        produto.setCodigo("A2");
        Boolean retorno = produtoDao.cadastrar(produto);
        Assert.assertTrue(retorno);
    }

    @Test
    public void excluir() {
        produtoDao.excluir(produto.getCodigo());
        Assert.assertNull(produtoDao.consultar(produto.getCodigo()));
    }

    @Test
    public void alterarCliente() throws TipoChaveNaoEncontradaException {
        produto.setNome("Gabriel Lira");
        produtoDao.alterar(produto);

        Produto produtoAtualizado = produtoDao.consultar(produto.getCodigo());
        Assert.assertEquals("Gabriel Lira", produtoAtualizado.getNome());
    }

    @Test
    public void buscarTodos() throws TipoChaveNaoEncontradaException {
        Produto outroProduto = new Produto();
        outroProduto.setCodigo("A2");
        outroProduto.setDescricao("Produto 2");
        outroProduto.setNome("Produto 2");
        outroProduto.setValor(BigDecimal.ONE);
        produtoDao.cadastrar(outroProduto);

        Collection<Produto> list = produtoDao.buscarTodos();
        assertTrue(list != null);
        assertTrue(list.size() == 2);
    }
}

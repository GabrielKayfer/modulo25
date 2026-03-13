/**
 *
 */
package br.com.glira.dao;

import br.com.glira.dao.generic.IGenericDAO;
import br.com.glira.domain.Venda;
import br.com.glira.exceptions.TipoChaveNaoEncontradaException;

/**
 * @author gabriel.lira
 *
 */
public interface IVendaDAO extends IGenericDAO<Venda, String> {

    public void finalizarVenda(Venda venda) throws TipoChaveNaoEncontradaException;
}

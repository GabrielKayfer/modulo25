/**
 *
 */
package br.com.glira.services;

import br.com.glira.dao.IProdutoDAO;
import br.com.glira.domain.Produto;
import br.com.glira.services.generic.GenericService;

/**
 * @author gabriel.lira
 *
 */
public class ProdutoService extends GenericService<Produto, String> implements IProdutoService {

    public ProdutoService(IProdutoDAO dao) {
        super(dao);
    }

}

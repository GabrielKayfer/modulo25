/**
 *
 */
package br.com.glira.services;

import br.com.glira.domain.Cliente;
import br.com.glira.exceptions.TipoChaveNaoEncontradaException;

/**
 * @author gabriel.lira
 *
 */
public interface IClienteService {

    Boolean cadastrar(Cliente cliente) throws TipoChaveNaoEncontradaException;

    Cliente buscarPorCPF(Long cpf);

    void excluir(Long cpf);

    void alterar(Cliente cliente) throws TipoChaveNaoEncontradaException;

}

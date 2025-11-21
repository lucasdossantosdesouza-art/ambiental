/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package br.com.nexen.florestal.facade.insert;

import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;

/**
 *
 * @author Ronaldo
 */
public class FacadeSolicitarRegimeEspecial extends FacadeUpdate {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
    public void beforeExecute(XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

        Pessoa pessoa = (Pessoa) facadeContext.getRequest().getSession(true).getAttribute("FLORESTAL.PESSOA");

        facadeContext.getRequest().setXOId(pessoa.getPkPessoa());
        if(pessoa.getCaf()==null){
            throw new FacadeInfoException("Por favor, realize o seu CAF antes de solicitar o regime especial de pagamento da TMF.");
        }
    }
}

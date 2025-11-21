package br.com.nexen.florestal.facade;

import java.util.HashMap;
import java.util.Map;

import br.com.nexen.florestal.model.Profissao;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.QueryUtil;

public class FacadeUpdateProfissao extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {
		/**
		 * Verifica se existe uma profissao com mesmo nome
		 */
		StringBuilder qry = new StringBuilder();
		qry.append("select obj from Profissao obj ");
		qry.append("where obj.nome = :nome ");
		qry.append("and obj.pkProfissao <> :pkProfissao");
		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("nome",facadeContext.getFields().get("nome") );
		parametros.put("pkProfissao", facadeContext.getRequest().getXOId());
		Profissao profissao = (Profissao) QueryUtil.getSingleResultFromNamedQuery(qry.toString(), parametros);
		if (profissao != null) {
			throw new FacadeInfoException(
					"Já existe uma Profissão com esse nome.");
		}
	}

}

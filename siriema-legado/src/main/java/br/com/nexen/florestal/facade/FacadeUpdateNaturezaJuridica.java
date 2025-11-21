package br.com.nexen.florestal.facade;

import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang.StringUtils;

import br.com.nexen.florestal.model.NaturezaJuridica;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.QueryUtil;

public class FacadeUpdateNaturezaJuridica extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {
		
		if (StringUtils.isEmpty(facadeContext.getFields().get("nome").toString())) {
			throw new FacadeInfoException("É necessário informar o nome");
		}
		/**
		 * Verifica se existe um pais com mesmo nome
		 */
		StringBuilder qry = new StringBuilder();
		qry.append("select obj from NaturezaJuridica obj ");
		qry.append("where obj.nome = :nome ");
		qry.append("and obj.pkNaturezaJuridica <> :pkNaturezaJuridica ");
		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("nome", facadeContext.getFields().get("nome"));
		parametros.put("pkNaturezaJuridica", facadeContext.getFields().get("fkEstado"));
		
		NaturezaJuridica naturezaJuridica = (NaturezaJuridica) QueryUtil.getSingleResult(qry.toString(), parametros);
		if (naturezaJuridica != null) {
			throw new FacadeInfoException(
					"Já existe uma Natureza Jurídica com esse nome.");
		}
	}
}

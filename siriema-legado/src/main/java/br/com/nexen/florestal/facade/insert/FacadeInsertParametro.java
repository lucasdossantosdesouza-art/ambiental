package br.com.nexen.florestal.facade.insert;

import java.util.HashMap;
import java.util.Map;

import br.com.nexen.florestal.model.Parametro;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.FacadeInsert;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.QueryUtil;

public class FacadeInsertParametro extends FacadeInsert{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {
		
		StringBuilder qry = new StringBuilder();
		qry.append("select obj from Parametro obj ");
		qry.append("where obj.nome = :nome ");
		qry.append("and obj.evento.pkEvento = :fkEvento ");
		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("nome",facadeContext.getFields().get("nome").toString());
		Integer fkEvento = new Integer(facadeContext.getFields().get("evento.pkEvento").toString());
//		parametros.put("fkEvento" ,new Integer(facadeContext.getFields().get("evento.pkEvento").toString()));
		parametros.put("fkEvento" ,fkEvento);
				
		Parametro parametroEvento = (Parametro) QueryUtil.getSingleResult(qry.toString(), parametros);
		if (parametroEvento != null) {
			throw new FacadeInfoException("Já existe um parâmetro deste evento com este nome.");
		}
		
	}

}


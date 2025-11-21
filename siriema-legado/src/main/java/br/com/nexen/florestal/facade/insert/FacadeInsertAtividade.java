package br.com.nexen.florestal.facade.insert;

import java.util.Iterator;

import br.com.nexen.florestal.model.Atividade;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.FacadeInsert;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeInsertAtividade extends FacadeInsert {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeErrorException, FacadeException {
		String nome = facadeContext.getFields().get("nome").toString();
		Integer codigo = Integer.valueOf(facadeContext.getFields().get("codigo").toString());
		Integer fkAtividade = Integer.valueOf(facadeContext.getFields().get("atividade.pkAtividade").toString());

		Iterator<Atividade> atividade =  Atividade.findByNomeCodigoAtividade(nome, codigo, fkAtividade);
		
		if (atividade != null && atividade.hasNext()) {
			throw new FacadeInfoException(
					"Já existe uma atividade com esse nome/código.");
		}
	}

	public void afterExecute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeErrorException, FacadeException {
		Atividade atividade = (Atividade) facadeContext.getAttribute(FacadeInsert.PERSISTED_MODEL);
		
		atividade.setCodigo(Integer.valueOf(facadeContext.getFields().get("codigo").toString()));
		atividade.setNome(facadeContext.getFields().get("nome").toString());
		atividade.setAtividade(Atividade.findByPrimaryKey(Integer.valueOf(facadeContext.getFields().get("atividade.pkAtividade").toString())));

	}
}
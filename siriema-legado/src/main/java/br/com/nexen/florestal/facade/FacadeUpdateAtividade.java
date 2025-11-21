package br.com.nexen.florestal.facade;

import java.util.Iterator;

import br.com.nexen.florestal.model.Atividade;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.XContext;

public class FacadeUpdateAtividade extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {

		/**
		 * Verifica se já existe alguma atividade com mesmo nome ou código e que
		 * seja filha do mesmo pai
		 */
		XContext.logger.debug("MAE" + facadeContext.getFields().get("atividade.pkAtividade"));
		
		String nome = facadeContext.getFields().get("nome").toString(); 
		Integer codigo = Integer.valueOf(facadeContext.getFields().get("codigo").toString());
		Integer fkAtividade = Integer.valueOf(facadeContext.getFields().get("atividade.pkAtividade").toString());
		Integer pkAtividade = facadeContext.getRequest().getXOId();
		Iterator<Atividade> atividade = Atividade.findByNomeCodigoAtividadeUpdate(nome, codigo, fkAtividade, pkAtividade);
		
		if (atividade != null && atividade.hasNext()) {
			throw new FacadeInfoException(
					"Já existe uma atividade com esse nome/código.");
		}
	}

}
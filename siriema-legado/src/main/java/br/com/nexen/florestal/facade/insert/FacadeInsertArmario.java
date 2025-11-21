package br.com.nexen.florestal.facade.insert;

/**
 * Facade de insercao da entidade Armário
 */
import java.util.List;

import br.com.nexen.florestal.model.Armario;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeInsert;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeInsertArmario extends FacadeInsert {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see br.com.nexen.xfweb.facade.FacadeInsert#execute(br.com.nexen.xfweb.facade.XFacadeContext)
	 */
	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeWarnException, FacadeInfoException, FacadeErrorException {
		super.execute(facadeContext);
	}

	public void beforeExecute(XFacadeContext facadeContext) throws FacadeInfoException, FacadeErrorException, FacadeException {

		if(facadeContext.getFields().get("nome") == null || facadeContext.getFields().get("nome").toString().equals("")) {
			throw new FacadeWarnException("Nome obrigatório!");
		} 
		
		if(facadeContext.getFields().get("codigo") == null || facadeContext.getFields().get("codigo").toString().equals("")) {
			throw new FacadeWarnException("Código obrigatório!");
		}
		
		if(facadeContext.getFields().get("centroInformacao.pkCentroInformacao") == null || facadeContext.getFields().get("centroInformacao.pkCentroInformacao").toString().equals("")) {
			throw new FacadeWarnException("Centro de Informação obrigatório!");
		} 
		
		String nome = facadeContext.getFields().get("nome").toString(); 
		String codigo = facadeContext.getFields().get("codigo").toString();
		Integer fkCentroInformacao = 0;
		try {
			fkCentroInformacao = Integer.parseInt(facadeContext.getFields().get("centroInformacao.pkCentroInformacao").toString());
		} catch (Exception e) {
			throw new FacadeErrorException("Código do centro de informação inválido!");
		}
		
		List<Armario> listArmario = Armario.findByNomeCodigoCentroInformacao(nome, codigo, fkCentroInformacao);
		
		if (listArmario != null && listArmario.size() > 0) {
			throw new FacadeInfoException("Já existe este armário.");
		}
	}
}
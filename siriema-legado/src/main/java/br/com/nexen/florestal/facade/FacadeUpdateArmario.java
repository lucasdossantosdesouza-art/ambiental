package br.com.nexen.florestal.facade;

/**
 * Facade de insercao da entidade Armário
 */
import java.util.List;

import br.com.nexen.florestal.model.Armario;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeUpdateArmario extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeErrorException, FacadeException {
		
		Integer pkArmario = 0;
		
		if(facadeContext.getRequest().getXOId() == null || facadeContext.getRequest().getXOId().toString().equals("")) {
			throw new FacadeWarnException("Chave do armário obrigatória!");
		} else {
			pkArmario = facadeContext.getRequest().getXOId();
		}
		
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
		
		List<Armario> listArmario = Armario.findByNomeCodigoCentroInformacaoUpdate(pkArmario, nome, codigo, fkCentroInformacao);
		
		if (listArmario != null && listArmario.size() > 0) {
			throw new FacadeInfoException("Já existe este armário.");
		}
	}
}

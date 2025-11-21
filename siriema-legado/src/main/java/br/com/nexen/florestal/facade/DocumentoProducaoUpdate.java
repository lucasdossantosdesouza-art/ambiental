package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.DocumentoProducao;
import br.com.nexen.florestal.model.Imovel;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.NumberUtil;
import br.com.nexen.xfweb.util.Validator;

public class DocumentoProducaoUpdate extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeException, FacadeWarnException {

		Validator.assertRequired(facadeContext.getFields().get("numero"),
				"Favor informar o numero do documento de produção.");
		
//		Validator.assertRequired(facadeContext.getFields().get("porte"),
//		"Favor informar o porte.");

		Validator.assertRequired(facadeContext.getFields()
				.get("imovel.pkImovel"), "Favor informar o imovel.");

		DocumentoProducao documento = DocumentoProducao.findByPrimaryKey(facadeContext
				.getRequest().getXOId());
		DocumentoProducao documento2 = DocumentoProducao.findByNumeroEntidade(
				facadeContext.getFields().get("numero").toString(), documento.getPessoa());

		if (!documento2.getPkDocumentoProducao().equals(documento.getPkDocumentoProducao())) {
			throw new FacadeWarnException("O Documento de Produção ["
					+ facadeContext.getFields().get("numero")
					+ "] já está cadastrado no sistema.");
		}
		Integer fkImovel = new Integer(facadeContext.getFields()
				.get("imovel.pkImovel").toString());

		

		Imovel imovel = documento.getImovel();
		if (imovel != null && imovel.getPkImovel().equals(fkImovel)) {
			Double porte = NumberUtil.convertToDouble(facadeContext.getRequest().getParameter("porte"));
			
			if (porte != null && !porte.equals("")) {
				//imovel.setPorte(porte);
				imovel = facadeContext.getEntityManager().merge(imovel);
				facadeContext.getEntityManager().persist(imovel);
			}
		} else {
			Double porte = NumberUtil.convertToDouble(facadeContext.getRequest().getParameter("porte"));
			if (porte != null && !porte.equals("")) {
				Imovel imovelPagina = Imovel.findByPrimaryKey(fkImovel);
				//imovelPagina.setPorte(porte);
				facadeContext.getEntityManager().persist(imovelPagina);
				documento.setImovel(imovelPagina);
				documento = facadeContext.getEntityManager().merge(documento);
				facadeContext.getEntityManager().persist(documento);
			}
		}
	}
}

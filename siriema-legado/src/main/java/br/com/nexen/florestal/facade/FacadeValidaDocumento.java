package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.Caf;
import br.com.nexen.florestal.model.Cte;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeValidaDocumento extends EmptyFacade {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void execute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeException, FacadeWarnException {
		
		Integer documento = new Integer(facadeContext.getFields().get("documento").toString());
		String codigo = facadeContext.getFields().get("codigo").toString();
		
		/** CASO O TIPO DE DOCUMENTO INFORMADO SEJA CERTIFICADO DO CAF **/
		if (documento.intValue() == 0){
			Caf caf = Caf.findByCodigoSeguranca(codigo);
			if (caf != null && caf.getStatus().intValue() == Caf.ATIVO){
				facadeContext.getRequest().setXDestiny("florestal/ValidacaoDocumentos/CAF.jsp"+ "?OId="
						+ caf.getPkCaf());
			}else{
				facadeContext.getRequest().setXDestiny("florestal/ValidacaoDocumentos/Invalido.jsp");
			}
		}/** CASO O TIPO DE DOCUMENTO INFORMADO SEJA CERTIFICADO DO CTE **/
		else if (documento.intValue() == 1){
			Cte cte = Cte.findByCodigoSeguranca(codigo);
			if (cte != null && cte.getStatus().intValue() == Cte.ATIVO){
				facadeContext.getRequest().setXDestiny("florestal/ValidacaoDocumentos/CTE.jsp"+ "?OId="
						+ cte.getPkCte());
			}else{
				facadeContext.getRequest().setXDestiny("florestal/ValidacaoDocumentos/Invalido.jsp");
			}
		}
		
	}
}

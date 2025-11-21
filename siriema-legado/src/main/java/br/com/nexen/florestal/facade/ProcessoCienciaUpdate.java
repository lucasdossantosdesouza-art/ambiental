package br.com.nexen.florestal.facade;

import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.FacadeUtil;

public class ProcessoCienciaUpdate extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
//	private boolean vemDaView = false;

	@Override
	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {

		Integer idProcesso = new Integer(facadeContext.getFields().get("processo").toString());
		facadeContext.getFields().put("cienciaAlteracaoNome", false);
		facadeContext.getRequest().setXOId(idProcesso);
		facadeContext.getFields().remove("processoCiencia");
		facadeContext.getFields().remove("processo");
		FacadeUtil.sendAjaxMessage(facadeContext, "OK");
//		if(facadeContext.getFields().containsKey("vemDaView")){
//			vemDaView = true;
//			facadeContext.getFields().remove("vemDaView");
//		}
	}
//
//	@Override
//	public void afterExecute(XFacadeContext facadeContext)
//			throws FacadeException, FacadeErrorException, FacadeWarnException,
//			FacadeInfoException {
//		if(vemDaView){
////			String origem = facadeContext.getRequest().getXOrigin();
////			String origemFormatada = origem.replaceAll("/jsp/", "/jsp/servlet/");
////			facadeContext.getRequest().setXDestiny(origemFormatada);
//
//			facadeContext.getRequest().setXDestiny( facadeContext.getRequest().getXDestiny() + "?ModId="
//					+ facadeContext.getRequest().getXModId() );
//
//		}else{
//			String origem = facadeContext.getRequest().getXOrigin();
//			String origemFormatada = origem.replaceAll("/jsp/", "");
//			facadeContext.getRequest().setXDestiny(origemFormatada);			
//		}
//	}
	
}

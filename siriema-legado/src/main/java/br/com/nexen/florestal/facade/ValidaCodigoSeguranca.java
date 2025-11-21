package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.CarimboEletronico;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.XContext;

/**
 *
 * <p>Title: CFLORESTAL - Sistema de Controle Florestal</p>
 * <p>Description: SEMARH - Sistema de Controle Florestal</p>
 * <p>Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004. Copyright (c) 2004</p>
 * <p>Company: Nexen Tecnologia </p>
 * @author not attributable
 * @version 1.0
 */
public class ValidaCodigoSeguranca
    extends EmptyFacade {
  /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

public void execute(XFacadeContext facadeContext
                      
                      ) throws
      FacadeInfoException, FacadeException, FacadeWarnException {

    String codigo = facadeContext.getFields().get("codigoSeguranca").toString();
    String notaFiscal = facadeContext.getFields().get("notaFiscal").toString();

    if (CarimboEletronico.checkCodigoSeguranca(codigo)) {
      XContext.logger.debug("CODIGO SEGURANCA: "+codigo);
      XContext.logger.debug("NOTA FISCAL: "+notaFiscal);

      CarimboEletronico carimboEletronico = CarimboEletronico.findByCodigoSeguranca(codigo);
      XContext.logger.debug("CARIMBO ELETRONICO: "+ carimboEletronico);
      if (carimboEletronico != null){
        XContext.logger.debug("NOTA DO CARIMBO: " +
                              carimboEletronico.getNotaFiscal());
      }

      if (carimboEletronico != null && carimboEletronico.getNotaFiscal().equalsIgnoreCase(notaFiscal)) {
         XContext.logger.debug("URL ERRADA!!!");
        facadeContext.getRequest().setXDestiny("cflorestal/CodigoSeguranca/SearchResult.jsp"
                            + "?OId=" +
                            carimboEletronico.getPkCarimboEletronico());
      }
      else {
        facadeContext.getRequest().setXDestiny(
            "cflorestal/CodigoSeguranca/Denuncia.jsp"
            + "?codigoSeguranca=" + codigo +
            "&notaFiscal=" + notaFiscal);
      }
    }
    else {
      facadeContext.getRequest().setXDestiny(
          "cflorestal/CodigoSeguranca/Denuncia.jsp"
          + "?codigoSeguranca=" + codigo +
          "&notaFiscal=" + notaFiscal);
    }

  }
}

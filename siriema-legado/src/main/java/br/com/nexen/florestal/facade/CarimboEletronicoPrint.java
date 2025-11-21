package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.CarimboEletronico;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;


/**
 *
 * <p>Title: CFLORESTAL - Sistema de Controle Florestal</p>
 * <p>Description: SEMARH - Sistema de Controle Florestal</p>
 * <p>Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004. Copyright (c) 2004</p>
 * <p>Company: Nexen Tecnologia </p>
 * @author not attributable
 * @version 1.0
 */

public class CarimboEletronicoPrint extends EmptyFacade {
  /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

public void execute(XFacadeContext facadeContext
                              
                              ) throws
        FacadeInfoException, FacadeException, FacadeWarnException {

      /**
       * Incrementa quantidade de tentativas de impressão
       */
      CarimboEletronico carimboEletronico = facadeContext.getEntityManager().find(CarimboEletronico.class,facadeContext.getRequest().getXOId());
      Integer nextImpressao = new Integer(carimboEletronico.getImpressao().intValue()+1);
      carimboEletronico.setImpressao(nextImpressao);
      facadeContext.getEntityManager().persist(carimboEletronico);
    }
}

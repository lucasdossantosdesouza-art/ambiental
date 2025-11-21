/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package br.com.nexen.florestal.facade;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;

/**
 *
 * @author dpiva
 */
public class FacadeAprovarRegimeEspecial extends FacadeUpdate {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
    public void beforeExecute(XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

        facadeContext.getFields().put("statusRegimeEspecial", Integer.valueOf(Pessoa.RE_APROVADO));
        Date data = null;
        try {
            data = new SimpleDateFormat("dd/MM/yyyy").parse(facadeContext.getFields().get("dataRegimeEspecial").toString());
        } catch (ParseException ex) {
            Logger.getLogger(FacadeAprovarRegimeEspecial.class.getName()).log(Level.SEVERE, null, ex);
        }
        if(data.before(new Date())){
            throw new FacadeInfoException("A data do regime especial deve ser maior que a data atual");
        }

        
    }



}

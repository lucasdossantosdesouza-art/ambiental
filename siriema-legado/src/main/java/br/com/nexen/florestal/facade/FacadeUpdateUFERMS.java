package br.com.nexen.florestal.facade;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;

import br.com.nexen.florestal.model.UFERMS;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeUpdateUFERMS extends FacadeUpdate{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void beforeExecute(XFacadeContext facadeContext
			)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {

		
		Integer pkUFERMS = facadeContext.getRequest().getXOId();
		
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		
		if (facadeContext.getFields().containsKey("data")
				&& !facadeContext.getFields().get("data").equals("")) {
			try {
				Date date = dateFormat.parse(facadeContext.getFields().get(
						"data").toString());
//				String data = dateFormat.format(date);

				Iterator<?> iter = UFERMS.findByDateAndCodigo(pkUFERMS, date);

				if (iter.hasNext()) {
					throw new FacadeInfoException(
							"Já existe uma UFERMS cadastrada para essa Data! Favor informar uma nova Data!");
				}
			} catch (FacadeInfoException e) {
				throw new FacadeInfoException(
						"Já existe uma UFERMS cadastrada para essa Data! Favor informar uma nova Data!");
			} catch (Exception e) {
				throw new FacadeInfoException(
						"Erro ao converter a data da UFERMS!"
								+ "Verifique a Data ou Contate o administrador do sistema.");
			}
		}
	}
}
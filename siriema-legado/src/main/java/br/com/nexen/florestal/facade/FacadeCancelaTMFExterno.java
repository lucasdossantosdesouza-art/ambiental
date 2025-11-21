package br.com.nexen.florestal.facade;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.GregorianCalendar;

import br.com.nexen.florestal.model.TMF;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.DateUtil;

public class FacadeCancelaTMFExterno extends FacadeCancelaTMF{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeWarnException, FacadeErrorException, FacadeException {
		
		try{
			    SimpleDateFormat dfDate = new SimpleDateFormat(
					"dd/MM/yyyy");
				GregorianCalendar ini = new GregorianCalendar();    
				GregorianCalendar fim = new GregorianCalendar();    
				
				Integer pkTMF = new Integer(facadeContext.getFields().get("pkTMF").toString());
				TMF tmf = TMF.findByPrimaryKey(pkTMF);
				
				ini.setTime(dfDate.parse(DateUtil.getCurrentDateTime()));
				ini.setTime(tmf.getDataEmissao());
			
				long dataAtual = ini.getTimeInMillis();
				long dataEmissao = fim.getTimeInMillis();
				
				long dif = (dataEmissao-dataAtual)/86400000;
				
				if (dif > 2){
					throw new FacadeWarnException(
							"O cancelamento não pode ser efetuado. TMF emitida há dois ou mais dias.");
				}	
		}catch(ParseException ex) {
			throw new FacadeErrorException(
					"Erro de formatação na data de emissão do TMF!"
							+ "\nProcure o administrador do sistema.");
		}			

	}	

}

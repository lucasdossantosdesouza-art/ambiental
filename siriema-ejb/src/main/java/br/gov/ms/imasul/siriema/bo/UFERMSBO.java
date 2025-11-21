package br.gov.ms.imasul.siriema.bo;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Calendar;
import java.util.Date;

import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.entity.UFERMS;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

@Named
public class UFERMSBO extends BaseNonEjbBO<UFERMS> {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public UFERMSBO() {

	}

	public UFERMS getUfermsByData(Date data) throws SGIException {
		try {
			Calendar cal = Calendar.getInstance();
			cal.setTime(data);
			
			String s = String.format("01/%d/%d",cal.get(Calendar.MONTH)+1, cal.get(Calendar.YEAR));
			Date param = DateUtil.get(s);
			
			UFERMS uferms = dao.<UFERMS> runNamedQuery("UFERMS.findAllByData")
					.setParam("data", param).getSingleResult();
			
			if(uferms == null){
				throw new SGIErrorException("Não foi encontrado UFERMS para o período informado ["+s+"].");
			}
			
			return uferms;
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException("Erro inesperado ao recuperar UFERMS por período.");
		}
	}
	
	public Double getValorReal(Date date, Double valorEmUFERMS) {
		DecimalFormat df = new DecimalFormat("#.00");
		df.setRoundingMode(RoundingMode.DOWN);
		Double valorEmReaisDaUferms =  new Double(df.format(getUfermsByData(date).getValor()).replace(",", "."));
		Double valorCalculado = valorEmUFERMS * valorEmReaisDaUferms;
		return new Double(df.format(valorCalculado).replace(",", "."));
	}
}

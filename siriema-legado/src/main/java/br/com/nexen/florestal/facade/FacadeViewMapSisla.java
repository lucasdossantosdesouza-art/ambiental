package br.com.nexen.florestal.facade;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

import org.apache.commons.collections.CollectionUtils;
import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.Empreendimento;
import br.com.nexen.florestal.util.SISLASecurityUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.FacadeUtil;

public class FacadeViewMapSisla extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private static final Logger logger = Logger.getLogger(FacadeViewMapSisla.class);
	
	private String urlSISLA = "";
	
	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		Integer oid = Integer.valueOf(facadeContext.getFields().get("pkEmpreendimento").toString());
		Empreendimento empreendimento = Empreendimento.findByPrimaryKey(oid);
		urlSISLA = facadeContext.getRequest().getHttpRequest().getServletContext().getInitParameter("sisla.properties.URL")+"/sisla/ferramentas_sisla/webservices/visualiza_empreendimento.php?id=";
//		String urlSISLA = buildSISLAURL(empreendimento);
		
		logger.debug("MESSAGE: "+urlSISLA);

		if(isImovelVersao1(empreendimento)){
			FacadeUtil.sendAjaxMessage(facadeContext, urlSISLA+empreendimento.getPkEmpreendimento()+"&ImovelId="+empreendimento.getListImoveis().get(0).getPkImovel());
		}else { //trata tanto para car quanto, empreendimentos sem imovel nem car.
			FacadeUtil.sendAjaxMessage(facadeContext, urlSISLA+empreendimento.getPkEmpreendimento()+"&idCar="+empreendimento.getCar_id());
		}

	}

	private boolean isImovelVersao1(Empreendimento empreendimento) {
		return CollectionUtils.isNotEmpty(empreendimento.getListImoveis()) &&
				empreendimento.getListImoveis().get(0).getVersao() == 1;
	}

	/**
	 * Formato do ID SISLA: yyyyMMddhhmmssx
	 * y: ANO
	 * M: Mes do Ano
	 * d: Dia do Mes
	 * h: hora do dia
	 * m: minuto da hora
	 * s: segundo do minuto
	 * x: PKEmpreendimento
	 * @param empreendimento
	 * @return
	 */
	@SuppressWarnings("unused")
	private String buildSISLAURL(Empreendimento empreendimento){
		
		SimpleDateFormat simpleFormat = new SimpleDateFormat("yyyyMMddHHmmss");
		simpleFormat.setTimeZone(TimeZone.getTimeZone("GMT-3:00"));
		
		String token = simpleFormat.format(new Date());
		
		token = token + empreendimento.getPkEmpreendimento();
		
		SISLASecurityUtil secUtil = new SISLASecurityUtil();
		logger.debug("TOKEN "+token);
		
		token = secUtil.encrypt(token);
		try {
			token = URLEncoder.encode(token, "UTF-8");
		} catch (UnsupportedEncodingException e) {
			logger.error("UTF-8 não suportado para codificação da URL.",e);
		}
		
		logger.debug("CODED: "+token);
		return urlSISLA+token;
	}

	
	
}

package br.com.nexen.florestal.facade;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.Boleto;
import br.com.nexen.florestal.util.GuiaUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.FacadeUtil;
import br.com.nordestefomento.jrimum.utilix.PDFUtil;

public class FacadeImprimirBoleto extends EmptyFacade{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final Logger logger = Logger.getLogger(FacadeImprimirBoleto.class);

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
	
		
		Integer pkBoleto = facadeContext.getRequest().getXOId();
		Boleto boleto = null;
		if(facadeContext.getAttribute("boleto")!=null){
			boleto = (Boleto)facadeContext.getAttribute("boleto");
		} else {
			boleto = Boleto.findByPrimaryKey(pkBoleto, facadeContext.getEntityManager());
		}


		if(boleto.getSituacaoBoleto().equals(Boleto.SituacaoBoleto.CANCELADO)){
			FacadeUtil.sendMessage(facadeContext, "O boleto não pode ser impresso pois sua situação é de cancelado.");
		} 
		
		List<Boleto> boletos = new ArrayList<Boleto>();
		List<Boleto> boletosRelacionados = new ArrayList<Boleto>();

		if (boleto.getBoletoAnterior()==null){
			boletosRelacionados = Boleto.findByBoletoParcelado(pkBoleto, facadeContext.getEntityManager());
		}else{
			Integer fkBoleto = Integer.valueOf(boleto.getBoletoAnterior().getPkBoleto().toString()); 
			boletosRelacionados = Boleto.findByBoletoParcelado(fkBoleto, facadeContext.getEntityManager());
			boleto = Boleto.findByPrimaryKey(fkBoleto, facadeContext.getEntityManager());
		}

		boletos.add(boleto);
		boletos.addAll(boletosRelacionados);
		
		
		try {
			List<byte[]> guiasEmBytes = new ArrayList<byte[]>(10);
			
			for (Boleto bol : boletos) {
				guiasEmBytes.add(GuiaUtil.gerarGuia(bol));
			}
			
			//Gera o pdf como um array de bytes
			byte [] pdf = PDFUtil.mergeFiles(guiasEmBytes); //mandar o arrayList boletos
			
			facadeContext.getResponse().setContentType("application/pdf");
			//Escreve o pdf na saida
			facadeContext.getResponse().getOutputStream().write(pdf);
			facadeContext.getResponse().getOutputStream().flush();
			

		} catch (IOException e) {
			logger.error("Ocorreu um erro de entrada e saída na impressão do boleto.",e);
			throw new FacadeErrorException("Ocorreu um erro não esperado na impressão do boleto. Favor contactar um administrador do sistema.");
		}
	}

	
	
}

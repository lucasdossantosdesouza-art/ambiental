package br.com.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.FonteCaptacaoSubterranea;
import br.gov.ms.imasul.siriema.domain.TipoPontoInterferencia;
import br.gov.ms.imasul.siriema.domain.UnidadeVazao;
import br.gov.ms.imasul.siriema.entity.CaptacaoSubterranea;
import br.gov.ms.imasul.siriema.entity.ConfiguracaoVazaoCaptacao;
import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;

public class DeclaracaoUsoBuilder {
	
	private DeclaracaoUso instancia;
	private ConfiguracaoVazaoCaptacao configuracaoVazaoCaptacao;
	private CaptacaoSubterranea captacaoSubterranea;
	ConfiguracaoVazaoCaptacao configuracaoVazaoCaptacao2;
	
	public DeclaracaoUsoBuilder(){
		instancia = new DeclaracaoUso();
	}
	
	public DeclaracaoUso construir(){
		return instancia;
	}
	
	
	public DeclaracaoUsoBuilder comVazao(Double capacidade, Integer diaMes, Integer horasDia,  Integer minutosDia){
		
	     configuracaoVazaoCaptacao = new ConfiguracaoVazaoCaptacao();
	     configuracaoVazaoCaptacao.setCapacidade(capacidade);
	     configuracaoVazaoCaptacao.setDiaMes(diaMes);
	     configuracaoVazaoCaptacao.setHorasDia(horasDia);
	     configuracaoVazaoCaptacao.setMinutosDia(minutosDia);
	
	     instancia.getConfiguracaoVazaoCaptacoes().add(configuracaoVazaoCaptacao);
	     
	     configuracaoVazaoCaptacao2 = new ConfiguracaoVazaoCaptacao();
	     configuracaoVazaoCaptacao2.setCapacidade(capacidade);
	     configuracaoVazaoCaptacao2.setDiaMes(diaMes);
	     configuracaoVazaoCaptacao2.setHorasDia(horasDia);
	     configuracaoVazaoCaptacao2.setMinutosDia(minutosDia);
	     
	     instancia.getConfiguracaoVazaoCaptacoes().add(configuracaoVazaoCaptacao2);
	     
       
	     return this;
	}
	
	public DeclaracaoUsoBuilder pontoInterferencia(TipoPontoInterferencia tipoPontoInterferencia){
		 captacaoSubterranea = new CaptacaoSubterranea();
	     instancia.setTipoPontoInterferencia(tipoPontoInterferencia);
	     instancia.setPontoInterferencia(captacaoSubterranea);
		 
	     return this;
	}
	
	public DeclaracaoUsoBuilder fonteCaptacao(FonteCaptacaoSubterranea fonteCaptacaoSubterranea){
		  captacaoSubterranea.setFonteCaptacaoSubterranea(fonteCaptacaoSubterranea);
		  
		  return this;
		  
	}
	
	public DeclaracaoUsoBuilder unidadeVazao(UnidadeVazao unidadeVazaoCaptacao){
	    configuracaoVazaoCaptacao.setUnidadeVazaoCaptacao(unidadeVazaoCaptacao);
	    configuracaoVazaoCaptacao2.setUnidadeVazaoCaptacao(unidadeVazaoCaptacao);
	    
	    return this;
	}
		
	
	
}

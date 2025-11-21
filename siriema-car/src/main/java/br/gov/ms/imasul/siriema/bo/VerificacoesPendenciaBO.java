package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.SituacaoPendencia;
import br.gov.ms.imasul.siriema.domain.TipoPendenciaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoPendencia;

import javax.inject.Named;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Named
public class VerificacoesPendenciaBO {
	
	public Boolean verificaSePendenciaEstaVencida(ProcessoAdministrativoPendencia pendencia) {
		Calendar dataVencimento = Calendar.getInstance();
		dataVencimento.setTime(pendencia.getDataCriacao());
		
		if(pendencia.getPrazo() != null) {
			if(pendencia.getTipo().getUnidadePrazo().equals(Calendar.DAY_OF_MONTH)){
				dataVencimento.add(Calendar.DAY_OF_MONTH, pendencia.getPrazo());
			}else if(pendencia.getTipo().getUnidadePrazo().equals(Calendar.MONTH)){
				dataVencimento.add(Calendar.MONTH, pendencia.getPrazo());
			}
			
			if(dataVencimento.getTime().before(new Date())) {
				return true;
			}
		}
		
		return false;
	}
	
	public Boolean verificaSeTipoPendenciaEDocumental(ProcessoAdministrativoPendencia pendencia) {
		if(pendencia.getTipo().equals(TipoPendenciaProcessoAdministrativo.DOCUMENTAL)) {
			return true;
		}
		
		return false;
	}
	
	public Boolean verificaSeTipoPendenciaETransacaoTCRLC(ProcessoAdministrativoPendencia pendencia) {
		if(pendencia.getTipo().equals(TipoPendenciaProcessoAdministrativo.TRANSACAO_TCRLC)
				&& SituacaoPendencia.ABERTA.equals(pendencia.getSituacao())) {
			return true;
		}
		
		return false;
	}
	
	public Boolean verificaSeTipoPendenciaEConflito(ProcessoAdministrativoPendencia pendencia) {
		if(pendencia.getTipo().equals(TipoPendenciaProcessoAdministrativo.CONFLITO)) {
			return true;
		}
		
		return false;
	}

	private boolean verificaSeTipoPendenciaAlternativaCompensacao(ProcessoAdministrativoPendencia pendencia) {
		return TipoPendenciaProcessoAdministrativo.ALTERNATIVA_COMPENSACAO.equals(pendencia.getTipo());
	}

	public boolean verificaSeTipoPendenciaDocumentacaoTCRAE(ProcessoAdministrativoPendencia pendencia) {
		return TipoPendenciaProcessoAdministrativo.DOCUMENTAL_TCRAE.equals(pendencia.getTipo())
				&& SituacaoPendencia.ABERTA.equals(pendencia.getSituacao());
	}

	public boolean verificaSeDeveFicarPendente(List<ProcessoAdministrativoPendencia> pendenciasAbertas) {
		
		for(ProcessoAdministrativoPendencia pendencia: pendenciasAbertas) {
			
			if(pendencia.getOficio() != null || pendencia.getSituacao().equals(SituacaoPendencia.RESOLVIDA)){
				continue;
			}
			
			if(verificaSePendenciaEstaVencida(pendencia)) {
				return true;
			}
						
			if(verificaSeTipoPendenciaETransacaoTCRLC(pendencia)){
				return true;
			}

			if(verificaSeTipoPendenciaEConflito(pendencia)){
				return true;
			}
			
			if(verificaSeTipoPendenciaEDocumental(pendencia)){
				return true;
			}

			if(verificaSeTipoPendenciaAlternativaCompensacao(pendencia)){
				return true;
			}

			if(verificaSeTipoPendenciaDocumentacaoTCRAE(pendencia)){
				return true;
			}

		}
		return false;
	}


}

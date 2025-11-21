package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.dto.CalculoDisHidricaDTO;
import br.gov.ms.imasul.siriema.gis.rio.bo.ArvoreRioBO;
import br.gov.ms.imasul.siriema.util.NumberUtil;

public class CalculoDispHidricaCaptacaoSuperficialAMontanteBO extends CalculoDispHidricaAMontanteBO {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public void calculoColetivoAMontanteCaptacaoSuperficial(CalculoDisHidricaDTO calculoDisHidricaDTO) throws Exception {
		calculoDisHidricaDTO.setArvoreRioBO(new ArvoreRioBO(calculoDisHidricaDTO));
		carregaDeclaracoesUsoAMontante(calculoDisHidricaDTO);
		construirListasAndMapsParaCalculosDeDispHidrica(calculoDisHidricaDTO);
		realizaCalculoColetivoDispHidrica(calculoDisHidricaDTO);
	}

	public void realizaCalculoColetivoDispHidrica(CalculoDisHidricaDTO disHidricaDTO) throws Exception {
		DisponibilidadeHidricaColetivoBO disponibilidadeHidricaColetivoBO = new DisponibilidadeHidricaColetivoBO();
		CalculoColetivoDisponibilidadeHidricaBO coletivoDisHidricaBO = new CalculoColetivoDisponibilidadeHidricaBO();
		
		disHidricaDTO.getMemoriaCalculoCaptacaoSuperficial()
			.setVazaoReferencia(disponibilidadeHidricaColetivoBO.calculoMontanteSaldoInicial(
								disHidricaDTO.getMemoriaCalculoCaptacaoSuperficial(),disHidricaDTO));
		disHidricaDTO.getMemoriaCalculoCaptacaoSuperficial().setComprometimentoIndividual(calculaComprometimentoIndividual(disHidricaDTO));
		disHidricaDTO.getMemoriaCalculoCaptacaoSuperficial().setVazaoIndisponivel(coletivoDisHidricaBO.calcularVazaoIndisponivelTotal(disHidricaDTO));
		disHidricaDTO.getMemoriaCalculoCaptacaoSuperficial().setSomaVazaoIndisponivelMontante(disHidricaDTO.getMemoriaCalculoCaptacaoSuperficial().getVazaoIndisponivel());
		disHidricaDTO.getMemoriaCalculoCaptacaoSuperficial().setVazaoRemanescente(coletivoDisHidricaBO.calcularVazaoRemanescente(disHidricaDTO));
		disponibilidadeHidricaColetivoBO.calculaPercentualColetivo(disHidricaDTO);
	}

	public double calculaComprometimentoIndividual(CalculoDisHidricaDTO disHidricaDTO) {
		return NumberUtil.getDoubleOrZero((disHidricaDTO.getMemoriaCalculoCaptacaoSuperficial().getVazaoRequerida() * 100)
						/ disHidricaDTO.getMemoriaCalculoCaptacaoSuperficial().getVazaoReferencia());
	}
}

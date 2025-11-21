package br.gov.ms.imasul.siriema.builder;

import java.util.List;
import java.util.Map;
import java.util.Random;

import javax.persistence.EntityManager;

import br.gov.ms.imasul.siriema.domain.TipoPontoInterferencia;
import br.gov.ms.imasul.siriema.dto.CalculoDisHidricaDTO;
import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoBarramento;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoCaptacaoSuperficial;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoLancamento;
import br.gov.ms.imasul.siriema.entity.ProcessoOutorgaDeclaracaoUso;
import br.gov.ms.imasul.siriema.gis.rio.bo.ArvoreRioBO;
import br.gov.ms.imasul.siriema.gis.rio.repository.CalculoDispHidricaRepository;
import br.gov.ms.imasul.siriema.util.GeoUtil;

public class CriadorCalculoDisHidricaDTO extends CalculoDisHidricaDTO {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public CriadorCalculoDisHidricaDTO comEmSiriema(EntityManager em) {
		this.setEmSiriema(em);
		return this;
	}
	
	public CriadorCalculoDisHidricaDTO comEmGis(EntityManager em) {
		this.setEmGis(em);
		return this;
	}
	
	public CriadorCalculoDisHidricaDTO comMemoriaCalculoCapSuperficial(MemoriaCalculoCaptacaoSuperficial mccs) {
		this.setMemoriaCalculoCaptacaoSuperficial(mccs);
		return this;
	}
	
	public CriadorCalculoDisHidricaDTO comMemoriaCalculoBarramento(MemoriaCalculoBarramento mcb) {
		this.setMemoriaCalculoBarramento(mcb);
		return this;
	}
	
	public CriadorCalculoDisHidricaDTO comMemoriaCalculoLancamento(MemoriaCalculoLancamento mcl) {
		this.setMemoriaCalculoLancamento(mcl);
		return this;
	}
	
	public CriadorCalculoDisHidricaDTO comDeclaracaoAnalisada(DeclaracaoUso declaracao) {
		this.setDeclaracaoAnalisada(declaracao);
		return this;
	}
	
	public CriadorCalculoDisHidricaDTO comDeclaracaoAJusante(DeclaracaoUso declaracao) {
		this.setDeclaracaoAJusante(declaracao);
		return this;
	}
	
	public CriadorCalculoDisHidricaDTO carregaNumerosDeclaracoesDoProcesso(List<String> numeros) {
		this.setNumerosDeclaracaoesDoProcesso(numeros);
		return this;
	}
	
	public CriadorCalculoDisHidricaDTO carregaMapMontante(Map<DeclaracaoUso, Double> mapMontante) {
		this.setMapMontante(mapMontante);
		return this;
	}
	
	public CriadorCalculoDisHidricaDTO comArvoreRioBO(ArvoreRioBO arvoreRioBO) {
		this.setArvoreRioBO(arvoreRioBO);
		return this;
	}
	
	public CriadorCalculoDisHidricaDTO 
		carregaListaMontanteBarramentoNaoFioDagua(List<ProcessoOutorgaDeclaracaoUso> list) {
		this.setListMontanteBarramentoNaoFioDagua(list);
		return this;
	}
	
	public CriadorCalculoDisHidricaDTO ignorandoBarramento(Boolean ignorar) {
		this.setIgnoreBarramento(ignorar);
		return this;
	}
	
	public CriadorCalculoDisHidricaDTO comGeoUtil(GeoUtil geoUtil) {
		this.setGeoUtil(geoUtil);
		return this;
	}
	
	public CriadorCalculoDisHidricaDTO comCalculoDispHidricaRepository(CalculoDispHidricaRepository repository) {
		this.setCalculoDispHidricaRepository(repository);
		return this;
	}
	
	public CriadorCalculoDisHidricaDTO comVazaoReferenciaEVazaoRequerida(Double vazaoReferencia, Double vazaoRequerida) {
		this.getMemoriaCalculoCaptacaoSuperficial().setVazaoReferencia(vazaoReferencia);
		this.getMemoriaCalculoCaptacaoSuperficial().setVazaoRequerida(vazaoRequerida);
		return this;
	}
	
	public CriadorCalculoDisHidricaDTO comDeclaracoesLancamentoAMontanteComDistancias(Double... distancias) {
		for (Double distancia : distancias) {
			DeclaracaoUso declaracao = new DeclaracaoUso("DURH"+new Random().nextInt());
			declaracao.setTipoPontoInterferencia(TipoPontoInterferencia.LANCAMENTOTRANSPORTEEDISPOSICAOFINALDEEFLUENTES);
			this.getMapMontante().put(declaracao, distancia);
		}
		
		return this;
	}
	
	public CriadorCalculoDisHidricaDTO comDeclaracoesCapSuperficialAMontanteComDistancias(Double... distancias) {
		for (Double distancia : distancias) {
			DeclaracaoUso declaracao = new DeclaracaoUso("DURH"+new Random().nextInt());
			declaracao.setTipoPontoInterferencia(TipoPontoInterferencia.CAPTACAOSUPERFICIAL);
			this.getMapMontante().put(declaracao, distancia);
		}
		
		return this;
	}
	
	public CalculoDisHidricaDTO construir() {
		return new CalculoDisHidricaDTO(
				getEmSiriema(), getEmGis(), getMemoriaCalculoCaptacaoSuperficial(), 
				getMemoriaCalculoBarramento(), getMemoriaCalculoLancamento(), 
				getDeclaracaoAnalisada(), getDeclaracaoAJusante(), getNumerosDeclaracaoesDoProcesso(), 
				getMapMontante(), getMapMontanteLancamento(), getListMontanteCaptacaoSuperficial(), 
				getArvoreRioBO(), getListDURHMontante(), getListMontanteBarramentoNaoFioDagua(), 
				getIgnoreBarramento(), getGeoUtil(), getMemoriaCalculoOriginal(), 
				getDeclaracaoUsoOriginal(), getProcessoOutorga(), getCalculoDispHidricaRepository());
	}
}

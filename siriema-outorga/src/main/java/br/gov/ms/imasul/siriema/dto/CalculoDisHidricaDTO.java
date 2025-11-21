package br.gov.ms.imasul.siriema.dto;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;

import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoBarramento;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoCaptacaoSuperficial;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoLancamento;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoSuperficial;
import br.gov.ms.imasul.siriema.entity.Outorga;
import br.gov.ms.imasul.siriema.entity.ProcessoOutorgaDeclaracaoUso;
import br.gov.ms.imasul.siriema.gis.rio.bo.ArvoreRioBO;
import br.gov.ms.imasul.siriema.gis.rio.repository.CalculoDispHidricaRepository;
import br.gov.ms.imasul.siriema.util.GeoUtil;

public class CalculoDisHidricaDTO implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private EntityManager emSiriema;
	
	private EntityManager emGis;
	
	private MemoriaCalculoCaptacaoSuperficial memoriaCalculoCaptacaoSuperficial;
	
	private MemoriaCalculoBarramento memoriaCalculoBarramento;
	
	private MemoriaCalculoLancamento memoriaCalculoLancamento;
	
	private DeclaracaoUso declaracaoAnalisada;
	
	private DeclaracaoUso declaracaoAJusante;
	
	private List<String> numerosDeclaracaoesDoProcesso;
	
	private Map<DeclaracaoUso, Double> mapMontante;
	
	private Map<MemoriaCalculoLancamento, Double> mapMontanteLancamento;
	
	private List<MemoriaCalculoCaptacaoSuperficial> listMontanteCaptacaoSuperficial;
	
	private ArvoreRioBO arvoreRioBO;
	
	private List<ProcessoOutorgaDeclaracaoUso> listDURHMontante;
	
	private List<ProcessoOutorgaDeclaracaoUso> listMontanteBarramentoNaoFioDagua;
	
	private Boolean ignoreBarramento;
	
	private GeoUtil geoUtil;
	
	private CalculoDispHidricaRepository calculoDispHidricaRepository;
	
	/*
	 * Memória de calculo original que sera usada no Recalculo a montante dos Pontes a jusante da Original.
	 */
	private MemoriaCalculoSuperficial memoriaCalculoOriginal;
	
	/*
	 * Declaração de Uso original que sera usada no Recalculo a montante dos Pontes a jusante da Original.
	 */
	private DeclaracaoUso declaracaoUsoOriginal;
	
	private Outorga processoOutorga;

	private List<DeclaracaoUso> declaracoesUsoQueEstaoNoProcessoDePreRequisito;

	public CalculoDisHidricaDTO() {
		super();
	}

	public CalculoDisHidricaDTO(
			EntityManager emSiriema,
			EntityManager emGis,
			MemoriaCalculoCaptacaoSuperficial memoriaCalculoCaptacaoSuperficial,
			MemoriaCalculoLancamento memoriaCalculoLancamento,
			MemoriaCalculoBarramento memoriaCalculoBarramento,
			DeclaracaoUso declaracaoAnalisada,
			DeclaracaoUso declaracaoAJusante,
			List<String> numerosDeclaracaoesDoProcesso,
			GeoUtil geoUtil,
			Outorga processoOutorga,
			CalculoDispHidricaRepository calculoDispHidricaRepository) {
		super();
		this.emSiriema = emSiriema;
		this.emGis = emGis;
		this.memoriaCalculoCaptacaoSuperficial = memoriaCalculoCaptacaoSuperficial;
		this.memoriaCalculoLancamento = memoriaCalculoLancamento;
		this.memoriaCalculoBarramento = memoriaCalculoBarramento;
		this.declaracaoAnalisada = declaracaoAnalisada;
		this.declaracaoAJusante = declaracaoAJusante;
		this.numerosDeclaracaoesDoProcesso = numerosDeclaracaoesDoProcesso;
		this.geoUtil = geoUtil;
		this.processoOutorga = processoOutorga;
		this.setCalculoDispHidricaRepository(calculoDispHidricaRepository);
	}

	public CalculoDisHidricaDTO(
			EntityManager emSiriema,
			EntityManager emGis,
			MemoriaCalculoCaptacaoSuperficial memoriaCalculoCaptacaoSuperficial,
			MemoriaCalculoBarramento memoriaCalculoBarramento,
			MemoriaCalculoLancamento memoriaCalculoLancamento,
			DeclaracaoUso declaracaoAnalisada,
			DeclaracaoUso declaracaoAJusante,
			List<String> numerosDeclaracaoesDoProcesso,
			Map<DeclaracaoUso, Double> mapMontante,
			Map<MemoriaCalculoLancamento, Double> mapMontanteLancamento,
			List<MemoriaCalculoCaptacaoSuperficial> listMontanteCaptacaoSuperficial,
			ArvoreRioBO arvoreRioBO,
			List<ProcessoOutorgaDeclaracaoUso> listDURHMontante,
			List<ProcessoOutorgaDeclaracaoUso> listMontanteBarramentoNaoFioDagua,
			Boolean ignoreBarramento, GeoUtil geoUtil,
			MemoriaCalculoSuperficial memoriaCalculoOriginal,
			DeclaracaoUso declaracaoUsoOriginal, Outorga processoOutorga,
			CalculoDispHidricaRepository calculoDispHidricaRepository) {
		super();
		this.emSiriema = emSiriema;
		this.emGis = emGis;
		this.memoriaCalculoCaptacaoSuperficial = memoriaCalculoCaptacaoSuperficial;
		this.memoriaCalculoBarramento = memoriaCalculoBarramento;
		this.memoriaCalculoLancamento = memoriaCalculoLancamento;
		this.declaracaoAnalisada = declaracaoAnalisada;
		this.declaracaoAJusante = declaracaoAJusante;
		this.numerosDeclaracaoesDoProcesso = numerosDeclaracaoesDoProcesso;
		this.mapMontante = mapMontante;
		this.mapMontanteLancamento = mapMontanteLancamento;
		this.listMontanteCaptacaoSuperficial = listMontanteCaptacaoSuperficial;
		this.arvoreRioBO = arvoreRioBO;
		this.listDURHMontante = listDURHMontante;
		this.listMontanteBarramentoNaoFioDagua = listMontanteBarramentoNaoFioDagua;
		this.ignoreBarramento = ignoreBarramento;
		this.geoUtil = geoUtil;
		this.memoriaCalculoOriginal = memoriaCalculoOriginal;
		this.declaracaoUsoOriginal = declaracaoUsoOriginal;
		this.processoOutorga = processoOutorga;
		this.setCalculoDispHidricaRepository(calculoDispHidricaRepository);
	}

	public CalculoDisHidricaDTO(
			EntityManager emSiriema,
			EntityManager emGis,
			MemoriaCalculoCaptacaoSuperficial memoriaCalculoCaptacaoSuperficial,
			MemoriaCalculoLancamento memoriaCalculoLancamento,
			MemoriaCalculoBarramento memoriaCalculoBarramento,
			DeclaracaoUso declaracaoAnalisada,
			DeclaracaoUso declaracaoAJusante,
			List<String> numerosDeclaracaoesDoProcesso,
			GeoUtil geoUtil,
			Outorga processoOutorga,
			CalculoDispHidricaRepository calculoDispHidricaRepository,
			List<DeclaracaoUso> declaracoesUsoQueEstaoNoProcessoDePreRequisito) {
		super();
		this.emSiriema = emSiriema;
		this.emGis = emGis;
		this.memoriaCalculoCaptacaoSuperficial = memoriaCalculoCaptacaoSuperficial;
		this.memoriaCalculoLancamento = memoriaCalculoLancamento;
		this.memoriaCalculoBarramento = memoriaCalculoBarramento;
		this.declaracaoAnalisada = declaracaoAnalisada;
		this.declaracaoAJusante = declaracaoAJusante;
		this.numerosDeclaracaoesDoProcesso = numerosDeclaracaoesDoProcesso;
		this.geoUtil = geoUtil;
		this.processoOutorga = processoOutorga;
		this.setCalculoDispHidricaRepository(calculoDispHidricaRepository);
		this.setDeclaracoesUsoQueEstaoNoProcessoDePreRequisito(declaracoesUsoQueEstaoNoProcessoDePreRequisito);
	}

	public EntityManager getEmSiriema() {
		return emSiriema;
	}

	public void setEmSiriema(EntityManager emSiriema) {
		this.emSiriema = emSiriema;
	}

	public EntityManager getEmGis() {
		return emGis;
	}

	public void setEmGis(EntityManager emGis) {
		this.emGis = emGis;
	}

	public MemoriaCalculoCaptacaoSuperficial getMemoriaCalculoCaptacaoSuperficial() {
		return memoriaCalculoCaptacaoSuperficial;
	}

	public void setMemoriaCalculoCaptacaoSuperficial(
			MemoriaCalculoCaptacaoSuperficial memoriaCalculoCaptacaoSuperficial) {
		this.memoriaCalculoCaptacaoSuperficial = memoriaCalculoCaptacaoSuperficial;
	}
	
	public MemoriaCalculoSuperficial getMemoriaCalculoAnalisada() {
		
		if(memoriaCalculoBarramento != null){
			return memoriaCalculoBarramento;
		}
		
		return memoriaCalculoCaptacaoSuperficial == null ? memoriaCalculoLancamento : memoriaCalculoCaptacaoSuperficial;
	}
	
	public void backupMemoriaCalculoAndDeclaracaoOriginal() {
		this.memoriaCalculoOriginal = this.getMemoriaCalculoAnalisada();
		this.declaracaoUsoOriginal = this.getDeclaracaoAnalisada();
	}
	
	public Boolean existeBackupMemoriaCalculoAndDeclaracaoOriginal(){
		return this.memoriaCalculoOriginal != null && this.declaracaoUsoOriginal != null;
	}

	public MemoriaCalculoLancamento getMemoriaCalculoLancamento() {
		return memoriaCalculoLancamento;
	}

	public void setMemoriaCalculoLancamento(
			MemoriaCalculoLancamento memoriaCalculoLancamento) {
		this.memoriaCalculoLancamento = memoriaCalculoLancamento;
	}

	public DeclaracaoUso getDeclaracaoAnalisada() {
		return declaracaoAnalisada;
	}

	public void setDeclaracaoAnalisada(DeclaracaoUso declaracaoAnalisada) {
		this.declaracaoAnalisada = declaracaoAnalisada;
	}

	public DeclaracaoUso getDeclaracaoAJusante() {
		return declaracaoAJusante;
	}

	public void setDeclaracaoAJusante(DeclaracaoUso declaracaoAJusante) {
		this.declaracaoAJusante = declaracaoAJusante;
	}

	public List<String> getNumerosDeclaracaoesDoProcesso() {
		return numerosDeclaracaoesDoProcesso;
	}

	public void setNumerosDeclaracaoesDoProcesso(
			List<String> numerosDeclaracaoesDoProcesso) {
		this.numerosDeclaracaoesDoProcesso = numerosDeclaracaoesDoProcesso;
	}

	public Map<DeclaracaoUso, Double> getMapMontante() {
		return mapMontante;
	}

	public void setMapMontante(Map<DeclaracaoUso, Double> mapMontante) {
		this.mapMontante = mapMontante;
	}

	public Map<MemoriaCalculoLancamento, Double> getMapMontanteLancamento() {
		return mapMontanteLancamento;
	}

	public void setMapMontanteLancamento(Map<MemoriaCalculoLancamento, Double> mapMontanteLancamento) {
		this.mapMontanteLancamento = mapMontanteLancamento;
	}

	public List<MemoriaCalculoCaptacaoSuperficial> getListMontanteCaptacaoSuperficial() {
		return listMontanteCaptacaoSuperficial;
	}

	public void setListMontanteCaptacaoSuperficial(
			List<MemoriaCalculoCaptacaoSuperficial> listMontanteCaptacaoSuperficial) {
		this.listMontanteCaptacaoSuperficial = listMontanteCaptacaoSuperficial;
	}

	public ArvoreRioBO getArvoreRioBO() {
		return arvoreRioBO;
	}

	public void setArvoreRioBO(ArvoreRioBO arvoreRioBO) {
		this.arvoreRioBO = arvoreRioBO;
	}

	public List<ProcessoOutorgaDeclaracaoUso> getListDURHMontante() {
		return listDURHMontante;
	}

	public void setListDURHMontante(List<ProcessoOutorgaDeclaracaoUso> listDURHMontante) {
		this.listDURHMontante = listDURHMontante;
	}

	public List<ProcessoOutorgaDeclaracaoUso> getListMontanteBarramentoNaoFioDagua() {
		return listMontanteBarramentoNaoFioDagua;
	}

	public void setListMontanteBarramentoNaoFioDagua(
			List<ProcessoOutorgaDeclaracaoUso> listMontanteBarramentoNaoFioDagua) {
		this.listMontanteBarramentoNaoFioDagua = listMontanteBarramentoNaoFioDagua;
	}

	public Boolean getIgnoreBarramento() {
		return ignoreBarramento;
	}

	public void setIgnoreBarramento(Boolean ignoreBarramento) {
		this.ignoreBarramento = ignoreBarramento;
	}

	public GeoUtil getGeoUtil() {
		return geoUtil;
	}

	public void setGeoUtil(GeoUtil geoUtil) {
		this.geoUtil = geoUtil;
	}
	
	public void setMemoriaCalculoBarramento(
			MemoriaCalculoBarramento memoriaCalculoBarramento) {
		this.memoriaCalculoBarramento = memoriaCalculoBarramento;
	}
	
	public MemoriaCalculoBarramento getMemoriaCalculoBarramento() {
		return memoriaCalculoBarramento;
	}

	public MemoriaCalculoSuperficial getMemoriaCalculoOriginal() {
		return memoriaCalculoOriginal;
	}

	public void setMemoriaCalculoOriginal(MemoriaCalculoSuperficial memoriaCalculoOriginal) {
		this.memoriaCalculoOriginal = memoriaCalculoOriginal;
	}

	public DeclaracaoUso getDeclaracaoUsoOriginal() {
		return declaracaoUsoOriginal;
	}

	public void setDeclaracaoUsoOriginal(DeclaracaoUso declaracaoUsoOriginal) {
		this.declaracaoUsoOriginal = declaracaoUsoOriginal;
	}

	public Outorga getProcessoOutorga() {
		return processoOutorga;
	}

	public void setProcessoOutorga(Outorga processoOutorga) {
		this.processoOutorga = processoOutorga;
	}

	public CalculoDispHidricaRepository getCalculoDispHidricaRepository() {
		return calculoDispHidricaRepository;
	}

	public void setCalculoDispHidricaRepository(
			CalculoDispHidricaRepository calculoDispHidricaRepository) {
		this.calculoDispHidricaRepository = calculoDispHidricaRepository;
	}

	public List<DeclaracaoUso> getDeclaracoesUsoQueEstaoNoProcessoDePreRequisito() {
		return declaracoesUsoQueEstaoNoProcessoDePreRequisito;
	}

	public void setDeclaracoesUsoQueEstaoNoProcessoDePreRequisito(List<DeclaracaoUso> declaracoesUsoQueEstaoNoProcessoDePreRequisito) {
		this.declaracoesUsoQueEstaoNoProcessoDePreRequisito = declaracoesUsoQueEstaoNoProcessoDePreRequisito;
	}
}

package br.gov.ms.imasul.siriema.entity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.PeriodoReservaLegal;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as repostas da etapa Lista de Verificações da análise Técnica de CAR
 */
@Entity
@Table(name = "f_ListaVerificacoes")
@NamedQueries({
	@NamedQuery(name = "ListaVerificacoes.findAllByCar", query = "Select lista From ListaVerificacoes lista Where lista.car = :car")
})
public class ListaVerificacoes extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private Boolean areaConsolidada;
		
	/**
	 * 
	 */
	private Boolean certificadoIncra;
		
	/**
	 * 
	 */
	private Boolean tituloCotaRL;
		
	/**
	 * 
	 */
	private Double imovelAreaTotal;
		
	/**
	 * 
	 */
	private Double imovelAreaRemanescente;
		
	/**
	 * 
	 */
	private Double preservacaoAreaTotal;
		
	/**
	 * 
	 */
	private Double preservacaoAreaUsoConsolidado;
		
	/**
	 * 
	 */
	private Boolean passivoAPP;
		
	/**
	 * 
	 */
	private Double passivoAPPAreaTotal;
		
	/**
	 * 
	 */
	private Integer passivoAPPAlternativasRegularizacao;
		
	/**
	 * 
	 */
	private Boolean areaRLaprovada;
		
	/**
	 * 
	 */
	private Boolean possuiAreaPropostaTCRAE;
		
	/**
	 * 
	 */
	private Double areaRLSobrepostaAPP;
		
	/**
	 * 
	 */
	private Double areaConsolidadaSobrepostaRL;
		
	/**
	 * 
	 */
	private Boolean possuiPassivoRL;
		
	/**
	 * 
	 */
	private Double passivoRLAreaTotal;
		
	/**
	 * 
	 */
	private Integer passivoRLAlternativasRegularizacao;
		
	/**
	 * 
	 */
	private Boolean possuiAreaUsoRestrito;
		
	/**
	 * 
	 */
	private Boolean possuiMultasAberto;
	
	/**
	 * 
	 */
	private Integer quantidadeRecursoHidricoOcultado;
		
	/**
	 * 
	 */
	private Boolean existeTAC;
	
	private Boolean possuiAreaUsoConsolidada;
	
	private Boolean rlAlternativaRegeneracao;
	
	private Boolean rlAlternativaRecomposicao;
	
	private Boolean rlAlternativaCompensacao;
	
	private Boolean isdenominacao;
	
	private String denominacao;
	
	private String matricula;
	
	private PeriodoReservaLegal periodoRL;
	
	private Boolean recursoHidrico;
	
	private Boolean morros;
	
	private Boolean possuiAreaInclinacao;
	
	private Boolean inseridoUC;
	
	private Boolean inseridoZA;
	
	private Boolean inseridoTerrasIndigenas;
	
	private Boolean appNaoIdentificado;
	
	private Double qtdAreaRLAprovada;
	
	private Boolean areaRLcontempla;
	
	private Integer appLatGrau;

	private Integer appLatMin;

	private BigDecimal appLatSeg;

	private Integer appLongGrau;

	private Integer appLongMin;

	private BigDecimal appLongSeg;
	
	private Double areaCerrado;
	
	private Double areaMataAtlantica;
	
	private Double areaPantanal;
	
	private Boolean isInseridoPantanal;
	
	private Boolean possuiInclinacao;
	
	private Boolean analiseComVistoria;
	
	private String imagensAnalise;
	
	private Boolean areaRemanescenteConfereAnalisada;
	
	private Double areaRemanescenteVegetacaoNativa;
	
	private Boolean possuiPrada;
	
	private Boolean deveCriarPendencias;
	
	private String quaisPendencias;
	
	private Boolean conferePassivosAppInformados;
	
	private Boolean foramCorrigidos;

	private Boolean possuiImoveisLindeirosDeMesmaTitularidade;

//	private Integer passivoAppLatGrau;
//
//	private Integer passivoAppLatMin;
//
//	private Double passivoAppLatSeg;
//
//	private Integer passivoAppLongGrau;
//
//	private Integer passivoAppLongMin;
//
//	private Double passivoAppLongSeg;
	
	private String numeroDocumentoReservaLegal;
	
	private Boolean blocosConfrontantesComApp;
	
	private Boolean areaRlFoiComputadaComoApp;
	
	private Double areaRlComputadaComoApp;

	private Boolean areaUsoRestritoSobrepostaRL;
	
	private Boolean pradaAprovado;
	
	private Boolean comPendenciaOuSem;
	
	private Boolean sobrepoeAreaUmida;
	
	private String observacaoConclusao;
	
	/**
	 * 
	 */
	@JoinColumn(name = "car_id")
	@OneToOne(targetEntity = CAR.class)
	private CAR car;
	

	/**
	 * 
	 */
	@OneToMany(mappedBy = "listaVerificacoes", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<ListaVerficacoesZonaAmortecimento> listaVerficacoesZonaAmortecimentos = new ArrayList<ListaVerficacoesZonaAmortecimento>();

	/**
	 * 
	 */
	@OneToMany(mappedBy = "listaVerificacoes", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<ListaVerificacoesUnidadeConservacao> listaVerificacoesUnidadeConservacoes = new ArrayList<ListaVerificacoesUnidadeConservacao>();
	
	/**
	 * 
	 */
	@OneToMany(mappedBy = "listaVerificacoes", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<ListaVerificacoesBioma> listaVerificacoesBiomas = new ArrayList<ListaVerificacoesBioma>();
	
	private String terrasIndigenas;
	
	/**
	 * 
	 */
	private String numeroMatriculaCertificacao;

	/**
	 * 
	 */
	private String numeroTituloCota;
				
	/**
	 * 
	 */
	public Boolean getAreaConsolidada() {
		return this.areaConsolidada;
	}

	/**
	 * 
	 */
	public void setAreaConsolidada(Boolean AreaConsolidada) {
		this.areaConsolidada = AreaConsolidada;
	}
		
	/**
	 * 
	 */
	public Boolean getCertificadoIncra() {
		return this.certificadoIncra;
	}

	/**
	 * 
	 */
	public void setCertificadoIncra(Boolean CertificadoIncra) {
		this.certificadoIncra = CertificadoIncra;
	}
		
	/**
	 * 
	 */
	public Boolean getTituloCotaRL() {
		return this.tituloCotaRL;
	}

	/**
	 * 
	 */
	public void setTituloCotaRL(Boolean TituloCotaRL) {
		this.tituloCotaRL = TituloCotaRL;
	}
		
	/**
	 * 
	 */
	public Double getImovelAreaTotal() {
		return this.imovelAreaTotal;
	}

	/**
	 * 
	 */
	public void setImovelAreaTotal(Double ImovelAreaTotal) {
		this.imovelAreaTotal = ImovelAreaTotal;
	}
		
	/**
	 * 
	 */
	public Double getImovelAreaRemanescente() {
		return this.imovelAreaRemanescente;
	}

	/**
	 * 
	 */
	public void setImovelAreaRemanescente(Double ImovelAreaRemanescente) {
		this.imovelAreaRemanescente = ImovelAreaRemanescente;
	}
		
	/**
	 * 
	 */
	public Double getPreservacaoAreaTotal() {
		return this.preservacaoAreaTotal;
	}

	/**
	 * 
	 */
	public void setPreservacaoAreaTotal(Double PreservacaoAreaTotal) {
		this.preservacaoAreaTotal = PreservacaoAreaTotal;
	}
		
	/**
	 * 
	 */
	public Double getPreservacaoAreaUsoConsolidado() {
		return this.preservacaoAreaUsoConsolidado;
	}

	/**
	 * 
	 */
	public void setPreservacaoAreaUsoConsolidado(Double PreservacaoAreaUsoConsolidado) {
		this.preservacaoAreaUsoConsolidado = PreservacaoAreaUsoConsolidado;
	}
		
	/**
	 * 
	 */
	public Boolean getPassivoAPP() {
		return this.passivoAPP;
	}

	/**
	 * 
	 */
	public void setPassivoAPP(Boolean passivoAPP) {
		this.passivoAPP = passivoAPP;
	}
		
	/**
	 * 
	 */
	public Double getPassivoAPPAreaTotal() {
		return this.passivoAPPAreaTotal;
	}

	/**
	 * 
	 */
	public void setPassivoAPPAreaTotal(Double PassivoAPPAreaTotal) {
		this.passivoAPPAreaTotal = PassivoAPPAreaTotal;
	}
		
	/**
	 * 
	 */
	public Integer getPassivoAPPAlternativasRegularizacao() {
		return this.passivoAPPAlternativasRegularizacao;
	}

	/**
	 * 
	 */
	public void setPassivoAPPAlternativasRegularizacao(Integer passivoAPPAlternativasRegularizacao) {
		this.passivoAPPAlternativasRegularizacao = passivoAPPAlternativasRegularizacao;
	}
		
	/**
	 * 
	 */
	public Boolean getAreaRLaprovada() {
		return this.areaRLaprovada;
	}

	/**
	 * 
	 */
	public void setAreaRLaprovada(Boolean AreaRLaprovada) {
		this.areaRLaprovada = AreaRLaprovada;
	}
		
	/**
	 * 
	 */
	public Boolean getPossuiAreaPropostaTCRAE() {
		return this.possuiAreaPropostaTCRAE;
	}

	/**
	 * 
	 */
	public void setPossuiAreaPropostaTCRAE(Boolean PossuiAreaPropostaTCRAE) {
		this.possuiAreaPropostaTCRAE = PossuiAreaPropostaTCRAE;
	}
		
	/**
	 * 
	 */
	public Double getAreaRLSobrepostaAPP() {
		return this.areaRLSobrepostaAPP;
	}

	/**
	 * 
	 */
	public void setAreaRLSobrepostaAPP(Double AreaRLSobrepostaAPP) {
		this.areaRLSobrepostaAPP = AreaRLSobrepostaAPP;
	}
		
	/**
	 * 
	 */
	public Double getAreaConsolidadaSobrepostaRL() {
		return this.areaConsolidadaSobrepostaRL;
	}

	/**
	 * 
	 */
	public void setAreaConsolidadaSobrepostaRL(Double AreaConsolidadaSobrepostaRL) {
		this.areaConsolidadaSobrepostaRL = AreaConsolidadaSobrepostaRL;
	}
		
	/**
	 * 
	 */
	public Boolean getPossuiPassivoRL() {
		return this.possuiPassivoRL;
	}

	/**
	 * 
	 */
	public void setPossuiPassivoRL(Boolean PossuiPassivoRL) {
		this.possuiPassivoRL = PossuiPassivoRL;
	}
		
	/**
	 * 
	 */
	public Double getPassivoRLAreaTotal() {
		return this.passivoRLAreaTotal;
	}

	/**
	 * 
	 */
	public void setPassivoRLAreaTotal(Double PassivoRLAreaTotal) {
		this.passivoRLAreaTotal = PassivoRLAreaTotal;
	}
		
	/**
	 * 
	 */
	public Integer getPassivoRLAlternativasRegularizacao() {
		return this.passivoRLAlternativasRegularizacao;
	}

	/**
	 * 
	 */
	public void setPassivoRLAlternativasRegularizacao(Integer PassivoRLAlternativasRegularizacao) {
		this.passivoRLAlternativasRegularizacao = PassivoRLAlternativasRegularizacao;
	}
		
	/**
	 * 
	 */
	public Boolean getPossuiAreaUsoRestrito() {
		return this.possuiAreaUsoRestrito;
	}

	/**
	 * 
	 */
	public void setPossuiAreaUsoRestrito(Boolean PossuiAreaUsoRestrito) {
		this.possuiAreaUsoRestrito = PossuiAreaUsoRestrito;
	}
		
	/**
	 * 
	 */
	public Boolean getPossuiMultasAberto() {
		return this.possuiMultasAberto;
	}

	/**
	 * 
	 */
	public void setPossuiMultasAberto(Boolean PossuiMultasAberto) {
		this.possuiMultasAberto = PossuiMultasAberto;
	}
		
	/**
	 * 
	 */
	public Boolean getExisteTAC() {
		return this.existeTAC;
	}

	/**
	 * 
	 */
	public void setExisteTAC(Boolean ExisteTAC) {
		this.existeTAC = ExisteTAC;
	}
						
	/**
	 * 
	 */
	public CAR getCar() {
		return this.car;
	}

	/**
	 * 
	 */
	public void setCar(CAR Car) {
		this.car = Car;
	}

	public Boolean getRlAlternativaRegeneracao() {
		return rlAlternativaRegeneracao;
	}

	public void setRlAlternativaRegeneracao(Boolean rlAlternativaRegeneracao) {
		this.rlAlternativaRegeneracao = rlAlternativaRegeneracao;
	}

	public Boolean getRlAlternativaRecomposicao() {
		return rlAlternativaRecomposicao;
	}

	public void setRlAlternativaRecomposicao(Boolean rlAlternativaRecomposicao) {
		this.rlAlternativaRecomposicao = rlAlternativaRecomposicao;
	}

	public Boolean getRlAlternativaCompensacao() {
		return rlAlternativaCompensacao;
	}

	public void setRlAlternativaCompensacao(Boolean rlAlternativaCompensacao) {
		this.rlAlternativaCompensacao = rlAlternativaCompensacao;
	}

	public Boolean getIsdenominacao() {
		return isdenominacao;
	}

	public void setIsdenominacao(Boolean isdenominacao) {
		this.isdenominacao = isdenominacao;
	}

	public String getDenominacao() {
		return denominacao;
	}

	public void setDenominacao(String denominacao) {
		this.denominacao = denominacao;
	}

	public String getMatricula() {
		return matricula;
	}

	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}

	public PeriodoReservaLegal getPeriodoRL() {
		return periodoRL;
	}

	public void setPeriodoRL(PeriodoReservaLegal periodoRL) {
		this.periodoRL = periodoRL;
	}

	public Boolean getRecursoHidrico() {
		return recursoHidrico;
	}

	public void setRecursoHidrico(Boolean recursoHidrico) {
		this.recursoHidrico = recursoHidrico;
	}

	public Boolean getMorros() {
		return morros;
	}

	public void setMorros(Boolean morros) {
		this.morros = morros;
	}

	public Boolean getInseridoUC() {
		return inseridoUC;
	}

	public void setInseridoUC(Boolean inseridoUC) {
		this.inseridoUC = inseridoUC;
	}

	public Boolean getInseridoZA() {
		return inseridoZA;
	}

	public void setInseridoZA(Boolean inseridoZA) {
		this.inseridoZA = inseridoZA;
	}

	public Boolean getInseridoTerrasIndigenas() {
		return inseridoTerrasIndigenas;
	}

	public void setInseridoTerrasIndigenas(Boolean inseridoTerrasIndigenas) {
		this.inseridoTerrasIndigenas = inseridoTerrasIndigenas;
	}

	public Boolean getAppNaoIdentificado() {
		return appNaoIdentificado;
	}

	public void setAppNaoIdentificado(Boolean appNaoIdentificado) {
		this.appNaoIdentificado = appNaoIdentificado;
	}

	public Integer getAppLatGrau() {
		return appLatGrau;
	}

	public void setAppLatGrau(Integer appLatGrau) {
		this.appLatGrau = appLatGrau;
	}

	public Integer getAppLatMin() {
		return appLatMin;
	}

	public void setAppLatMin(Integer appLatMin) {
		this.appLatMin = appLatMin;
	}

	public BigDecimal getAppLatSeg() {
		return appLatSeg;
	}

	public void setAppLatSeg(BigDecimal appLatSeg) {
		this.appLatSeg = appLatSeg;
	}

	public Integer getAppLongGrau() {
		return appLongGrau;
	}

	public void setAppLongGrau(Integer appLongGrau) {
		this.appLongGrau = appLongGrau;
	}

	public Integer getAppLongMin() {
		return appLongMin;
	}

	public void setAppLongMin(Integer appLongMin) {
		this.appLongMin = appLongMin;
	}

	public BigDecimal getAppLongSeg() {
		return appLongSeg;
	}

	public void setAppLongSeg(BigDecimal appLongSeg) {
		this.appLongSeg = appLongSeg;
	}

	public Double getQtdAreaRLAprovada() {
		return qtdAreaRLAprovada;
	}

	public void setQtdAreaRLAprovada(Double qtdAreaRLAprovada) {
		this.qtdAreaRLAprovada = qtdAreaRLAprovada;
	}

	public Boolean getAreaRLcontempla() {
		return areaRLcontempla;
	}

	public void setAreaRLcontempla(Boolean areaRLcontempla) {
		this.areaRLcontempla = areaRLcontempla;
	}

	public Double getAreaCerrado() {
		return areaCerrado;
	}

	public void setAreaCerrado(Double areaCerrado) {
		this.areaCerrado = areaCerrado;
	}

	public Double getAreaMataAtlantica() {
		return areaMataAtlantica;
	}

	public void setAreaMataAtlantica(Double areaMataAtlantica) {
		this.areaMataAtlantica = areaMataAtlantica;
	}

	public Double getAreaPantanal() {
		return areaPantanal;
	}

	public void setAreaPantanal(Double areaPantanal) {
		this.areaPantanal = areaPantanal;
	}

	public Boolean getIsInseridoPantanal() {
		return isInseridoPantanal;
	}

	public void setIsInseridoPantanal(Boolean isInseridoPantanal) {
		this.isInseridoPantanal = isInseridoPantanal;
	}

	public Boolean getPossuiInclinacao() {
		return possuiInclinacao;
	}

	public void setPossuiInclinacao(Boolean possuiInclinacao) {
		this.possuiInclinacao = possuiInclinacao;
	}

	public Boolean getAnaliseComVistoria() {
		return analiseComVistoria;
	}

	public void setAnaliseComVistoria(Boolean analiseComVistoria) {
		this.analiseComVistoria = analiseComVistoria;
	}

	public String getImagensAnalise() {
		return imagensAnalise;
	}

	public void setImagensAnalise(String imagensAnalise) {
		this.imagensAnalise = imagensAnalise;
	}

	public Boolean getPossuiAreaUsoConsolidada() {
		return possuiAreaUsoConsolidada;
	}

	public void setPossuiAreaUsoConsolidada(Boolean possuiAreaUsoConsolidada) {
		this.possuiAreaUsoConsolidada = possuiAreaUsoConsolidada;
	}
	
	public List<ListaVerficacoesZonaAmortecimento> getListaVerficacoesZonaAmortecimentos() {
		return listaVerficacoesZonaAmortecimentos;
	}

	public void setListaVerficacoesZonaAmortecimentos(
			List<ListaVerficacoesZonaAmortecimento> listaVerficacoesZonaAmortecimentos) {
		this.listaVerficacoesZonaAmortecimentos = listaVerficacoesZonaAmortecimentos;
	}

	public String getTerrasIndigenas() {
		return terrasIndigenas;
	}

	public void setTerrasIndigenas(String terrasIndigenas) {
		this.terrasIndigenas = terrasIndigenas;
	}
	
	/**
	 * 
	 */
	public List<ListaVerificacoesUnidadeConservacao> getListaVerificacoesUnidadeConservacoes() {
		return listaVerificacoesUnidadeConservacoes;
	}

	public String getNumeroMatriculaCertificacao() {
		return numeroMatriculaCertificacao;
	}

	public void setNumeroMatriculaCertificacao(
			String numeroMatriculaCertificacao) {
		this.numeroMatriculaCertificacao = numeroMatriculaCertificacao;
	}

	public String getNumeroTituloCota() {
		return numeroTituloCota;
	}

	public void setNumeroTituloCota(String numeroTituloCota) {
		this.numeroTituloCota = numeroTituloCota;
	}

	public Boolean getPossuiAreaInclinacao() {
		return possuiAreaInclinacao;
	}

	public void setPossuiAreaInclinacao(Boolean possuiAreaInclinacao) {
		this.possuiAreaInclinacao = possuiAreaInclinacao;
	}
	
	public Boolean getAreaRemanescenteConfereAnalisada() {
		return areaRemanescenteConfereAnalisada;
	}

	public void setAreaRemanescenteConfereAnalisada(
			Boolean areaRemanescenteConfereAnalisada) {
		this.areaRemanescenteConfereAnalisada = areaRemanescenteConfereAnalisada;
	}

	public Double getAreaRemanescenteVegetacaoNativa() {
		return areaRemanescenteVegetacaoNativa;
	}

	public void setAreaRemanescenteVegetacaoNativa(
			Double areaRemanescenteVegetacaoNativa) {
		this.areaRemanescenteVegetacaoNativa = areaRemanescenteVegetacaoNativa;
	}

	public Integer getQuantidadeRecursoHidricoOcultado() {
		return quantidadeRecursoHidricoOcultado;
	}

	public void setQuantidadeRecursoHidricoOcultado(
			Integer quantidadeRecursoHidricoOcultado) {
		this.quantidadeRecursoHidricoOcultado = quantidadeRecursoHidricoOcultado;
	}
	
	/**
	 * 
	 */
	public List<ListaVerificacoesBioma> getListaVerificacoesBiomas() {
		return listaVerificacoesBiomas;
	}

	public Boolean getPossuiPrada() {
		return possuiPrada;
	}

	public void setPossuiPrada(Boolean possuiPrada) {
		this.possuiPrada = possuiPrada;
	}

	public Boolean getDeveCriarPendencias() {
		return deveCriarPendencias;
	}

	public void setDeveCriarPendencias(Boolean deveCriarPendencias) {
		this.deveCriarPendencias = deveCriarPendencias;
	}

	public String getQuaisPendencias() {
		return quaisPendencias;
	}

	public void setQuaisPendencias(String quaisPendencias) {
		this.quaisPendencias = quaisPendencias;
	}

//	public Integer getPassivoAppLatGrau() {
//		return passivoAppLatGrau;
//	}
//
//	public void setPassivoAppLatGrau(Integer passivoAppLatGrau) {
//		this.passivoAppLatGrau = passivoAppLatGrau;
//	}
//
//	public Integer getPassivoAppLatMin() {
//		return passivoAppLatMin;
//	}
//
//	public void setPassivoAppLatMin(Integer passivoAppLatMin) {
//		this.passivoAppLatMin = passivoAppLatMin;
//	}
//
//	public Double getPassivoAppLatSeg() {
//		return passivoAppLatSeg;
//	}
//
//	public void setPassivoAppLatSeg(Double passivoAppLatSeg) {
//		this.passivoAppLatSeg = passivoAppLatSeg;
//	}
//
//	public Integer getPassivoAppLongGrau() {
//		return passivoAppLongGrau;
//	}
//
//	public void setPassivoAppLongGrau(Integer passivoAppLongGrau) {
//		this.passivoAppLongGrau = passivoAppLongGrau;
//	}
//
//	public Integer getPassivoAppLongMin() {
//		return passivoAppLongMin;
//	}
//
//	public void setPassivoAppLongMin(Integer passivoAppLongMin) {
//		this.passivoAppLongMin = passivoAppLongMin;
//	}
//
//	public Double getPassivoAppLongSeg() {
//		return passivoAppLongSeg;
//	}
//
//	public void setPassivoAppLongSeg(Double passivoAppLongSeg) {
//		this.passivoAppLongSeg = passivoAppLongSeg;
//	}

	public Boolean getConferePassivosAppInformados() {
		return conferePassivosAppInformados;
	}

	public void setConferePassivosAppInformados(
			Boolean conferePassivosAppInformados) {
		this.conferePassivosAppInformados = conferePassivosAppInformados;
	}

	public Boolean getForamCorrigidos() {
		return foramCorrigidos;
	}

	public void setForamCorrigidos(Boolean foramCorrigidos) {
		this.foramCorrigidos = foramCorrigidos;
	}

	public String getNumeroDocumentoReservaLegal() {
		return numeroDocumentoReservaLegal;
	}

	public void setNumeroDocumentoReservaLegal(
			String numeroDocumentoReservaLegal) {
		this.numeroDocumentoReservaLegal = numeroDocumentoReservaLegal;
	}

	public Boolean getBlocosConfrontantesComApp() {
		return blocosConfrontantesComApp;
	}

	public void setBlocosConfrontantesComApp(Boolean blocosConfrontantesComApp) {
		this.blocosConfrontantesComApp = blocosConfrontantesComApp;
	}

	public Boolean getAreaRlFoiComputadaComoApp() {
		return areaRlFoiComputadaComoApp;
	}

	public void setAreaRlFoiComputadaComoApp(Boolean areaRlFoiComputadaComoApp) {
		this.areaRlFoiComputadaComoApp = areaRlFoiComputadaComoApp;
	}

	public Double getAreaRlComputadaComoApp() {
		return areaRlComputadaComoApp;
	}

	public void setAreaRlComputadaComoApp(Double areaRlComputadaComoApp) {
		this.areaRlComputadaComoApp = areaRlComputadaComoApp;
	}	
		
	public Boolean getAreaUsoRestritoSobrepostaRL() {
		return areaUsoRestritoSobrepostaRL;
	}

	public void setAreaUsoRestritoSobrepostaRL(
			Boolean areaUsoRestritoSobrepostaRL) {
		this.areaUsoRestritoSobrepostaRL = areaUsoRestritoSobrepostaRL;
	}

	public Boolean getPradaAprovado() {
		return pradaAprovado;
	}

	public void setPradaAprovado(Boolean pradaAprovado) {
		this.pradaAprovado = pradaAprovado;
	}

	public Boolean getComPendenciaOuSem() {
		return comPendenciaOuSem;
	}

	public void setComPendenciaOuSem(Boolean comPendenciaOuSem) {
		this.comPendenciaOuSem = comPendenciaOuSem;
	}

	public Boolean getSobrepoeAreaUmida() {
		return sobrepoeAreaUmida;
	}

	public void setSobrepoeAreaUmida(Boolean sobrepoeAreaUmida) {
		this.sobrepoeAreaUmida = sobrepoeAreaUmida;
	}

	public String getObservacaoConclusao() {
		return observacaoConclusao;
	}

	public void setObservacaoConclusao(String observacaoConclusao) {
		this.observacaoConclusao = observacaoConclusao;
	}

	public Boolean getPossuiImoveisLindeirosDeMesmaTitularidade() {
		return possuiImoveisLindeirosDeMesmaTitularidade;
	}

	public void setPossuiImoveisLindeirosDeMesmaTitularidade(Boolean possuiImoveisLindeirosDeMesmaTitularidade) {
		this.possuiImoveisLindeirosDeMesmaTitularidade = possuiImoveisLindeirosDeMesmaTitularidade;
	}
}
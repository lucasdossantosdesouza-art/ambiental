package br.gov.ms.imasul.siriema.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.imasul.siriema.domain.MetodoInterpretacao;
import br.gov.ms.imasul.siriema.domain.TipoOcorrenciaAquifero;
import br.gov.ms.imasul.siriema.domain.TipoPenetracao;
import br.gov.ms.imasul.siriema.domain.TipoTeste;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_FormularioOutorgaCNAR40")
@NamedQueries({
	@NamedQuery(name = "FormularioOutorgaCNAR40.findAllByDeclaracaoUso", query = "Select a1 From FormularioOutorgaCNAR40 a1 Where a1.declaracaoUso = :declaracaoUso")
})
public class FormularioOutorgaCNAR40 extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public FormularioOutorgaCNAR40() {
		
	}
	
	public FormularioOutorgaCNAR40(Outorga outorga, DeclaracaoUso declaracaoUso) {
		this.declaracaoUso = declaracaoUso;
		this.outorga = outorga;
	}
	
	/**
	 * 
	 */
	private Double numeroSiagas;
		
	/**
	 * 
	 */
	private String naturezaDoPonto;
		
	/**
	 * 
	 */
	@SQLDate(message = " - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataDaInstalacao;
		
	/**
	 * 
	 */
	private Double profundidade;
		
	/**
	 * 
	 */
	private Double alturaBocaTubo;
		
	/**
	 * 
	 */
	private Double cotaTerreno;
		
	/**
	 * 
	 */
	private Double diametroPerfuracao;
		
	/**
	 * 
	 */
	private Double diametroFiltro;
		
	/**
	 * 
	 */
	@JoinColumn(name = "aquiferoExplotado_id")
	@ManyToOne(targetEntity = CorpoDagua.class)
	private CorpoDagua aquiferoExplotado;
		
	/**
	 * 
	 */
	private Double topo;
		
	/**
	 * 
	 */
	private Double base;
		
	/**
	 * 
	 */
	private Double tempoDuracao;
		
	/**
	 * 
	 */
	@SQLDate(message = " - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataTeste;
		
	/**
	 * 
	 */
	private Double nivelDinamico;
		
	/**
	 * 
	 */
	private Double nivelEstatico;
		
	/**
	 * 
	 */
	private Double rebaixamento;
		
	/**
	 * 
	 */
	private Double vazaoEstabilizacao;
		
	/**
	 * 
	 */
	private Double vazaoEspecifica;
		
	/**
	 * 
	 */
	private Double coeficienteArmazenamentoS;
		
	/**
	 * 
	 */
	private Double permeabilidade;
		
	/**
	 * 
	 */
	private Double transmissividade;
		
	/**
	 * 
	 */
	private Double condutividadeHidraulica;
		
	/**
	 * 
	 */
	@SQLDate(message = " - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataColeta;
		
	/**
	 * 
	 */
	@SQLDate(message = " - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataAnalise;
		
	/**
	 * 
	 */
	private Double temperatura;
		
	/**
	 * 
	 */
	private Double codutividadeEletrica;
	
	/**
	 * 
	 */
	private Double std;
	
	/**
	 * 
	 */
	private Double ph;
		
	/**
	 * 
	 */
	private Double coliformesTotais;
		
	/**
	 * 
	 */
	private Double coliformesFecais;
		
	/**
	 * 
	 */
	private Double bicarbonato;
		
	/**
	 * 
	 */
	private Double calcio;
		
	/**
	 * 
	 */
	private Double carbonato;
		
	/**
	 * 
	 */
	private Double cloreto;
		
	/**
	 * 
	 */
	private Double durezaTotal;
		
	/**
	 * 
	 */
	private Double ferroTotal;
		
	/**
	 * 
	 */
	private Double fluoretos;
		
	/**
	 * 
	 */
	private Double nitratosNO3;
		
	/**
	 * 
	 */
	private Double nitratosNO2;
		
	/**
	 * 
	 */
	private Double potassio;
		
	/**
	 * 
	 */
	private Double sodio;
		
	/**
	 * 
	 */
	private Double sulfato;
		
	/**
	 * 
	 */
	private Double magnesio;
		
	/**
	 * 
	 */
	@JoinColumn(name = "declaracaoUso_id")
	@ManyToOne(targetEntity = DeclaracaoUso.class)
	private DeclaracaoUso declaracaoUso;
				
	/**
	 * 
	 */
	@Column(name = "metodoInterpretacao_id")
	@Enumerated(EnumType.ORDINAL)
	private MetodoInterpretacao metodoInterpretacao;
				
	/**
	 * 
	 */
	@Column(name = "penetracao_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoPenetracao penetracao;
				
	/**
	 * 
	 */
	@Column(name = "tipoOcorrencia_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoOcorrenciaAquifero tipoOcorrencia;
				
	/**
	 * 
	 */
	@Column(name = "tipoTeste_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoTeste tipoTeste;
	
	/**
	 * 
	 */
	@JoinColumn(name = "outorga_id")
	@ManyToOne(targetEntity = Outorga.class)
	private Outorga outorga;
				
	/**
	 * 
	 */
	public Double getNumeroSiagas() {
		return this.numeroSiagas;
	}

	/**
	 * 
	 */
	public void setNumeroSiagas(Double numeroSiagas) {
		this.numeroSiagas = numeroSiagas;
	}
		
	/**
	 * 
	 */
	public String getNaturezaDoPonto() {
		return this.naturezaDoPonto;
	}

	/**
	 * 
	 */
	public void setNaturezaDoPonto(String naturezaDoPonto) {
		this.naturezaDoPonto = naturezaDoPonto;
	}
		
	/**
	 * 
	 */
	public Date getDataDaInstalacao() {
		return this.dataDaInstalacao;
	}

	/**
	 * 
	 */
	public void setDataDaInstalacao(Date dataDaInstalacao) {
		this.dataDaInstalacao = dataDaInstalacao;
	}
		
	/**
	 * 
	 */
	public Double getProfundidade() {
		return this.profundidade;
	}

	/**
	 * 
	 */
	public void setProfundidade(Double profundidade) {
		this.profundidade = profundidade;
	}
		
	/**
	 * 
	 */
	public Double getAlturaBocaTubo() {
		return this.alturaBocaTubo;
	}

	/**
	 * 
	 */
	public void setAlturaBocaTubo(Double alturaBocaTubo) {
		this.alturaBocaTubo = alturaBocaTubo;
	}
		
	/**
	 * 
	 */
	public Double getCotaTerreno() {
		return this.cotaTerreno;
	}

	/**
	 * 
	 */
	public void setCotaTerreno(Double cotaTerreno) {
		this.cotaTerreno = cotaTerreno;
	}
		
	/**
	 * 
	 */
	public Double getDiametroPerfuracao() {
		return this.diametroPerfuracao;
	}

	/**
	 * 
	 */
	public void setDiametroPerfuracao(Double diametroPerfuracao) {
		this.diametroPerfuracao = diametroPerfuracao;
	}
		
	/**
	 * 
	 */
	public Double getDiametroFiltro() {
		return this.diametroFiltro;
	}

	/**
	 * 
	 */
	public void setDiametroFiltro(Double diametroFiltro) {
		this.diametroFiltro = diametroFiltro;
	}
		
	/**
	 * 
	 */
	public Double getTopo() {
		return this.topo;
	}

	/**
	 * 
	 */
	public void setTopo(Double topo) {
		this.topo = topo;
	}
		
	/**
	 * 
	 */
	public Double getBase() {
		return this.base;
	}

	/**
	 * 
	 */
	public void setBase(Double base) {
		this.base = base;
	}
		
	/**
	 * 
	 */
	public Double getTempoDuracao() {
		return this.tempoDuracao;
	}

	/**
	 * 
	 */
	public void setTempoDuracao(Double tempoDuracao) {
		this.tempoDuracao = tempoDuracao;
	}
		
	/**
	 * 
	 */
	public Date getDataTeste() {
		return this.dataTeste;
	}

	/**
	 * 
	 */
	public void setDataTeste(Date dataTeste) {
		this.dataTeste = dataTeste;
	}
		
	/**
	 * 
	 */
	public Double getNivelDinamico() {
		return this.nivelDinamico;
	}

	/**
	 * 
	 */
	public void setNivelDinamico(Double nivelDinamico) {
		this.nivelDinamico = nivelDinamico;
	}
		
	/**
	 * 
	 */
	public Double getNivelEstatico() {
		return this.nivelEstatico;
	}

	/**
	 * 
	 */
	public void setNivelEstatico(Double nivelEstatico) {
		this.nivelEstatico = nivelEstatico;
	}
		
	/**
	 * 
	 */
	public Double getRebaixamento() {
		return this.rebaixamento;
	}

	/**
	 * 
	 */
	public void setRebaixamento(Double rebaixamento) {
		this.rebaixamento = rebaixamento;
	}
		
	/**
	 * 
	 */
	public Double getVazaoEstabilizacao() {
		return this.vazaoEstabilizacao;
	}

	/**
	 * 
	 */
	public void setVazaoEstabilizacao(Double vazaoEstabilizacao) {
		this.vazaoEstabilizacao = vazaoEstabilizacao;
	}
		
	/**
	 * 
	 */
	public Double getVazaoEspecifica() {
		return this.vazaoEspecifica;
	}

	/**
	 * 
	 */
	public void setVazaoEspecifica(Double vazaoEspecifica) {
		this.vazaoEspecifica = vazaoEspecifica;
	}
		
	/**
	 * 
	 */
	public Double getCoeficienteArmazenamentoS() {
		return this.coeficienteArmazenamentoS;
	}

	/**
	 * 
	 */
	public void setCoeficienteArmazenamentoS(Double coeficienteArmazenamentoS) {
		this.coeficienteArmazenamentoS = coeficienteArmazenamentoS;
	}
		
	/**
	 * 
	 */
	public Double getPermeabilidade() {
		return this.permeabilidade;
	}

	/**
	 * 
	 */
	public void setPermeabilidade(Double permeabilidade) {
		this.permeabilidade = permeabilidade;
	}
		
	/**
	 * 
	 */
	public Double getTransmissividade() {
		return this.transmissividade;
	}

	/**
	 * 
	 */
	public void setTransmissividade(Double transmissividade) {
		this.transmissividade = transmissividade;
	}
		
	/**
	 * 
	 */
	public Double getCondutividadeHidraulica() {
		return this.condutividadeHidraulica;
	}

	/**
	 * 
	 */
	public void setCondutividadeHidraulica(Double condutividadeHidraulica) {
		this.condutividadeHidraulica = condutividadeHidraulica;
	}
		
	/**
	 * 
	 */
	public Date getDataColeta() {
		return this.dataColeta;
	}

	/**
	 * 
	 */
	public void setDataColeta(Date dataColeta) {
		this.dataColeta = dataColeta;
	}
		
	/**
	 * 
	 */
	public Date getDataAnalise() {
		return this.dataAnalise;
	}

	/**
	 * 
	 */
	public void setDataAnalise(Date dataAnalise) {
		this.dataAnalise = dataAnalise;
	}
		
	/**
	 * 
	 */
	public Double getTemperatura() {
		return this.temperatura;
	}

	/**
	 * 
	 */
	public void setTemperatura(Double temperatura) {
		this.temperatura = temperatura;
	}
		
	/**
	 * 
	 */
	public Double getCodutividadeEletrica() {
		return this.codutividadeEletrica;
	}

	/**
	 * 
	 */
	public void setCodutividadeEletrica(Double codutividadeEletrica) {
		this.codutividadeEletrica = codutividadeEletrica;
	}
		
	/**
	 * 
	 */
	public Double getPh() {
		return this.ph;
	}

	/**
	 * 
	 */
	public void setPh(Double ph) {
		this.ph = ph;
	}
		
	/**
	 * 
	 */
	public Double getColiformesTotais() {
		return this.coliformesTotais;
	}

	/**
	 * 
	 */
	public void setColiformesTotais(Double coliformesTotais) {
		this.coliformesTotais = coliformesTotais;
	}
		
	/**
	 * 
	 */
	public Double getColiformesFecais() {
		return this.coliformesFecais;
	}

	/**
	 * 
	 */
	public void setColiformesFecais(Double coliformesFecais) {
		this.coliformesFecais = coliformesFecais;
	}
		
	/**
	 * 
	 */
	public Double getBicarbonato() {
		return this.bicarbonato;
	}

	/**
	 * 
	 */
	public void setBicarbonato(Double bicarbonato) {
		this.bicarbonato = bicarbonato;
	}
		
	/**
	 * 
	 */
	public Double getCalcio() {
		return this.calcio;
	}

	/**
	 * 
	 */
	public void setCalcio(Double calcio) {
		this.calcio = calcio;
	}
		
	/**
	 * 
	 */
	public Double getCarbonato() {
		return this.carbonato;
	}

	/**
	 * 
	 */
	public void setCarbonato(Double carbonato) {
		this.carbonato = carbonato;
	}
		
	/**
	 * 
	 */
	public Double getCloreto() {
		return this.cloreto;
	}

	/**
	 * 
	 */
	public void setCloreto(Double cloreto) {
		this.cloreto = cloreto;
	}
		
	/**
	 * 
	 */
	public Double getDurezaTotal() {
		return this.durezaTotal;
	}

	/**
	 * 
	 */
	public void setDurezaTotal(Double durezaTotal) {
		this.durezaTotal = durezaTotal;
	}
		
	/**
	 * 
	 */
	public Double getFerroTotal() {
		return this.ferroTotal;
	}

	/**
	 * 
	 */
	public void setFerroTotal(Double ferroTotal) {
		this.ferroTotal = ferroTotal;
	}
		
	/**
	 * 
	 */
	public Double getFluoretos() {
		return this.fluoretos;
	}

	/**
	 * 
	 */
	public void setFluoretos(Double fluoretos) {
		this.fluoretos = fluoretos;
	}
		
	/**
	 * 
	 */
	public Double getNitratosNO3() {
		return this.nitratosNO3;
	}

	/**
	 * 
	 */
	public void setNitratosNO3(Double nitratosNO3) {
		this.nitratosNO3 = nitratosNO3;
	}
		
	/**
	 * 
	 */
	public Double getNitratosNO2() {
		return this.nitratosNO2;
	}

	/**
	 * 
	 */
	public void setNitratosNO2(Double nitratosNO2) {
		this.nitratosNO2 = nitratosNO2;
	}
		
	/**
	 * 
	 */
	public Double getPotassio() {
		return this.potassio;
	}

	/**
	 * 
	 */
	public void setPotassio(Double potassio) {
		this.potassio = potassio;
	}
		
	/**
	 * 
	 */
	public Double getSodio() {
		return this.sodio;
	}

	/**
	 * 
	 */
	public void setSodio(Double sodio) {
		this.sodio = sodio;
	}
		
	/**
	 * 
	 */
	public Double getSulfato() {
		return this.sulfato;
	}

	/**
	 * 
	 */
	public void setSulfato(Double sulfato) {
		this.sulfato = sulfato;
	}
		
	/**
	 * 
	 */
	public Double getMagnesio() {
		return this.magnesio;
	}

	/**
	 * 
	 */
	public void setMagnesio(Double magnesio) {
		this.magnesio = magnesio;
	}
		
	/**
	 * 
	 */
	public DeclaracaoUso getDeclaracaoUso() {
		return this.declaracaoUso;
	}

	/**
	 * 
	 */
	public void setDeclaracaoUso(DeclaracaoUso declaracaoUso) {
		this.declaracaoUso = declaracaoUso;
	}
					
	/**
	 * 
	 */
	public MetodoInterpretacao getMetodoInterpretacao() {
		return this.metodoInterpretacao;
	}

	/**
	 * 
	 */
	public void setMetodoInterpretacao(MetodoInterpretacao metodoInterpretacao) {
		this.metodoInterpretacao = metodoInterpretacao;
	}
					
	/**
	 * 
	 */
	public TipoPenetracao getPenetracao() {
		return this.penetracao;
	}

	/**
	 * 
	 */
	public void setPenetracao(TipoPenetracao penetracao) {
		this.penetracao = penetracao;
	}
					
	/**
	 * 
	 */
	public TipoOcorrenciaAquifero getTipoOcorrencia() {
		return this.tipoOcorrencia;
	}

	/**
	 * 
	 */
	public void setTipoOcorrencia(TipoOcorrenciaAquifero tipoOcorrencia) {
		this.tipoOcorrencia = tipoOcorrencia;
	}
					
	/**
	 * 
	 */
	public TipoTeste getTipoTeste() {
		return this.tipoTeste;
	}

	/**
	 * 
	 */
	public void setTipoTeste(TipoTeste tipoTeste) {
		this.tipoTeste = tipoTeste;
	}

	public Double getStd() {
		return std;
	}

	public void setStd(Double std) {
		this.std = std;
	}

	public CorpoDagua getAquiferoExplotado() {
		return aquiferoExplotado;
	}

	public void setAquiferoExplotado(CorpoDagua aquiferoExplotado) {
		this.aquiferoExplotado = aquiferoExplotado;
	}

	public Outorga getOutorga() {
		return outorga;
	}

	public void setOutorga(Outorga outorga) {
		this.outorga = outorga;
	}
					
}
		
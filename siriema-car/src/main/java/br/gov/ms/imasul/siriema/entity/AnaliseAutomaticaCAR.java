package br.gov.ms.imasul.siriema.entity;

import javax.persistence.*;

import br.gov.ms.sgi.crud.entity.BaseEntity;

import java.util.Date;

/**
 * Entidade que representa o processamento do CAR pos conclusão do mesmo.
 */
@Entity
@Table(name = "f_AnaliseAutomaticaCAR")
@NamedQueries({
	@NamedQuery(name = "AnaliseAutomaticaCAR.findByCAR", query = "Select aa From AnaliseAutomaticaCAR aa where aa.car = :car"),
		@NamedQuery(name = "AnaliseAutomaticaCAR.findById", query = "Select aa From AnaliseAutomaticaCAR aa where aa.id = :id")
})
public class AnaliseAutomaticaCAR extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Verifica se a etapa de verificação de perímetro conflitante foi processada.
	 */
	private Boolean processouEtapaPerimetro;
		
	/**
	 * Verifica se a etapa de integração com o CAR nacional foi realizada.
	 */
	private Boolean processouEtapaCarNacional;
	
	/**
	 * 
	 */
	private String mensagemEtapaPerimetro;
		
	/**
	 * 
	 */
	private String mensagemEtapaReservaLegal;
		
	/**
	 * 
	 */
	private String mensagemEtapaCarNacional;
	
	/**
	 * Identifica a análise que foi feita pós conclusão do CAR.
	 */
	@JoinColumn(name = "car_id")
	@OneToOne(targetEntity = CAR.class)
	private CAR car;


	@Temporal(TemporalType.TIMESTAMP)
	private Date dataUltimoProcessamentoEtapaPerimetro;
	
	
	public AnaliseAutomaticaCAR(){
		this.processouEtapaPerimetro = false;
		this.processouEtapaCarNacional = false;
		this.car = null;
	}
	
	public AnaliseAutomaticaCAR(CAR car){
		this.processouEtapaPerimetro = false;
		this.processouEtapaCarNacional = false;
		this.car = car;
	}
				
	/**
	 * 
	 */
	public Boolean getProcessouEtapaPerimetro() {
		return this.processouEtapaPerimetro;
	}

	/**
	 * 
	 */
	public void setProcessouEtapaPerimetro(Boolean processouEtapaPerimetro) {
		this.processouEtapaPerimetro = processouEtapaPerimetro;
	}
	
	/**
	 * 
	 */
	public Boolean getProcessouEtapaCarNacional() {
		return this.processouEtapaCarNacional;
	}

	/**
	 * 
	 */
	public void setProcessouEtapaCarNacional(Boolean processouEtapaCarNacional) {
		this.processouEtapaCarNacional = processouEtapaCarNacional;
	}
	
	/**
	 * 
	 */
	public String getMensagemEtapaPerimetro() {
		return this.mensagemEtapaPerimetro;
	}

	/**
	 * 
	 */
	public void setMensagemEtapaPerimetro(String mensagemEtapaPerimetro) {
		this.mensagemEtapaPerimetro = mensagemEtapaPerimetro;
	}
		
	/**
	 * 
	 */
	public String getMensagemEtapaReservaLegal() {
		return this.mensagemEtapaReservaLegal;
	}

	/**
	 * 
	 */
	public void setMensagemEtapaReservaLegal(String mensagemEtapaReservaLegal) {
		this.mensagemEtapaReservaLegal = mensagemEtapaReservaLegal;
	}
		
	/**
	 * 
	 */
	public String getMensagemEtapaCarNacional() {
		return this.mensagemEtapaCarNacional;
	}

	/**
	 * 
	 */
	public void setMensagemEtapaCarNacional(String mensagemEtapaCarNacional) {
		this.mensagemEtapaCarNacional = mensagemEtapaCarNacional;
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
	public void setCar(CAR car) {
		this.car = car;
	}

	public Date getDataUltimoProcessamentoEtapaPerimetro() {
		return dataUltimoProcessamentoEtapaPerimetro;
	}

	public void setDataUltimoProcessamentoEtapaPerimetro(Date dataUltimoProcessamentoEtapaPerimetro) {
		this.dataUltimoProcessamentoEtapaPerimetro = dataUltimoProcessamentoEtapaPerimetro;
	}

	public boolean mensagensIsEmpty(){
		if(mensagemEtapaPerimetro == null && mensagemEtapaReservaLegal == null /*&&  mensagemEtapaCarNacional.isEmpty()*/){
			return true;
		}else{
			return false;
		}
	}
}
		
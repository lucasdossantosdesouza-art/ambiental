
package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.MesesAno;
import br.gov.ms.imasul.siriema.domain.SituacaoDeclaracaoTFRM;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa uma Declaração da TFRM - Taxa de Controle, Acompanhamento e Fiscalização das Atividades de Pesquisa, Lavra, Extração, Transporte e de Aproveitamento de Recursos Minerários.
 */
@Entity
@Table(name = "f_DeclaracaoTFRM")
@NamedQueries({
	@NamedQuery(name = "DeclaracaoTFRM.findAll", query = "SELECT a from DeclaracaoTFRM a, PessoaJuridica a1 WHERE a.contribuinte = a1 ORDER BY a.anoReferencia DESC, a.mesReferencia DESC, a1.razaoSocial ASC"),										
	@NamedQuery(name = "DeclaracaoTFRM.findAllByContribuinte", query = "SELECT a from DeclaracaoTFRM a WHERE a.contribuinte = :contribuinte ORDER BY a.anoReferencia DESC, a.mesReferencia DESC"),
	@NamedQuery(name = "DeclaracaoTFRM.findAllByPaga", query = "SELECT a from DeclaracaoTFRM a WHERE a.paga= :paga")
})
public class DeclaracaoTFRM extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final Integer CODIGO_TRIBUTO = 518;
	public static final Calendar DATA_DECRETO = new GregorianCalendar(2013, 03, 26);
	
	/**
	 * Ano de Referência da Declaração da TFRM.
	 */
	private Integer anoReferencia;
		
	/**
	 * Valor da TFRM livre de multas, juros e atualização monetária.
	 */
	private Double valorTFRM;
		
	/**
	 * O total da quantidade extraída e destinada para dentro do Estado de todos os Minérios.
	 */
	private Double totalDentroEstado;
		
	/**
	 * O total da quantidade extraída e destinada para fora do Estado de todos os Minérios.
	 */
	private Double totalForaEstado;
		
	/**
	 * Identifica se a TFRM está Não Paga ou Paga.
	 */
	private Boolean paga;
		
	/**
	 * Identifica o contribuinte da Declaração da TFRM.
	 */
	@JoinColumn(name = "contribuinte_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa contribuinte;
				
	/**
	 * Identifica o DAEMS emitido para pagamento da TFRM.
	 */
	@JoinColumn(name = "daems_id")
	@OneToOne(targetEntity = DAEMS.class)
	private DAEMS daems;
				
	/**
	 * Identifica o mês de referência da Declaração da TFRM.
	 */
	@Column(name = "mesReferencia_id")
	@Enumerated(EnumType.ORDINAL)
	private MesesAno mesReferencia;
				
	/**
	 * Identifica a situação da Declaração da TFRM.
	 */
	@Column(name = "situacao_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoDeclaracaoTFRM situacao;
				
	/**
	 * Identifica o valor da UFERMS vigente no mês de referência da Declaração da TFRM.
	 */
	@JoinColumn(name = "uferms_id")
	@ManyToOne(targetEntity = UFERMS.class)
	private UFERMS uferms;
				
	/**
	 * 
	 */
	public Integer getAnoReferencia() {
		return this.anoReferencia;
	}

	/**
	 * 
	 */
	public void setAnoReferencia(Integer anoReferencia) {
		this.anoReferencia = anoReferencia;
	}
		
	/**
	 * 
	 */
	public Double getValorTFRM() {
		return this.valorTFRM;
	}

	/**
	 * 
	 */
	public void setValorTFRM(Double valorTFRM) {
		this.valorTFRM = valorTFRM;
	}
		
	/**
	 * 
	 */
	public Double getTotalDentroEstado() {
		return this.totalDentroEstado;
	}

	/**
	 * 
	 */
	public void setTotalDentroEstado(Double totalDentroEstado) {
		this.totalDentroEstado = totalDentroEstado;
	}
		
	/**
	 * 
	 */
	public Double getTotalForaEstado() {
		return this.totalForaEstado;
	}

	/**
	 * 
	 */
	public void setTotalForaEstado(Double totalForaEstado) {
		this.totalForaEstado = totalForaEstado;
	}
		
	/**
	 * 
	 */
	public Boolean getPaga() {
		return this.paga;
	}

	/**
	 * 
	 */
	public void setPaga(Boolean paga) {
		this.paga = paga;
	}
		
	/**
	 * 
	 */
	public Pessoa getContribuinte() {
		return this.contribuinte;
	}

	/**
	 * 
	 */
	public void setContribuinte(Pessoa contribuinte) {
		this.contribuinte = contribuinte;
	}
					
	/**
	 * 
	 */
	public DAEMS getDaems() {
		return this.daems;
	}

	/**
	 * 
	 */
	public void setDaems(DAEMS daems) {
		this.daems = daems;
	}
					
	/**
	 * 
	 */
	public MesesAno getMesReferencia() {
		return this.mesReferencia;
	}

	/**
	 * 
	 */
	public void setMesReferencia(MesesAno mesReferencia) {
		this.mesReferencia = mesReferencia;
	}
					
	/**
	 * 
	 */
	public SituacaoDeclaracaoTFRM getSituacao() {
		return this.situacao;
	}

	/**
	 * 
	 */
	public void setSituacao(SituacaoDeclaracaoTFRM situacao) {
		this.situacao = situacao;
	}
					
	/**
	 * 
	 */
	public UFERMS getUferms() {
		return this.uferms;
	}

	/**
	 * 
	 */
	public void setUferms(UFERMS uferms) {
		this.uferms = uferms;
	}
					
	/**
	 * Entidade que representa as Extrações de Minério de uma Declaração da TFRM.
	 */
	@OneToMany(mappedBy = "declaracaoTFRM", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<DeclaracaoMinerio> declaracaoMinerios = new ArrayList<DeclaracaoMinerio>();
	
	/**
	 * 
	 */
	public List<DeclaracaoMinerio> getDeclaracaoMinerios() {
		return declaracaoMinerios;
	}	
	
	/**
	 * Entidade que representa os DAEMS emitidos paga pagamento de uma Declaração da TFRM.
	 */
	@OneToMany(mappedBy = "declaracaoTFRM", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<DeclaracaoTFRMDAEMS> declaracaoTFRMDAEMs = new ArrayList<DeclaracaoTFRMDAEMS>();
	
	/**
	 * 
	 */
	public List<DeclaracaoTFRMDAEMS> getDeclaracaoTFRMDAEMs() {
		return declaracaoTFRMDAEMs;
	}
	
	public String getMesAnoReferencia() {
		String mesAnoReferencia = null;
		try {
			mesAnoReferencia = this.mesReferencia.getValor() + "/" + this.anoReferencia;
		} catch (NullPointerException e) {
			return null;
		}
		return mesAnoReferencia;
	}
}
		
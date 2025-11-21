package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.AttributeOverride;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;
import br.gov.ms.sgi.crud.entity.IBaseEntity;

/**
 * 
 */
@Entity
@Table( name = "f_tipoprocessotipoempreendimento" )
@AttributeOverride(name = "id", column = @Column(name = "pkTipoProcessoTipoEmpreendimento"))
@NamedQueries( {
	@NamedQuery(name = "TipoProcessoTipoEmpreendimento.findAllByTipoProcesso", query = "Select tpte From TipoProcessoTipoEmpreendimento tpte Where tpte.tipoProcesso = :tipoProcesso"),
	@NamedQuery(name = "TipoProcessoTipoEmpreendimento.findByProcesso", query = "Select tpte From TipoProcessoTipoEmpreendimento tpte, Processo p " +
																					"Where p.empreendimento.tipoEmpreendimento = tpte.tipoEmpreendimento " +
																					"and p.id = :processo and p.tipoProcesso = tpte.tipoProcesso")
	})
public class TipoProcessoTipoEmpreendimento extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = TipoProcesso.class)
	@JoinColumn( name = "fkTipoProcesso" )
	private TipoProcesso tipoProcesso;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = TipoEmpreendimento.class)
	@JoinColumn( name = "fkTipoEmpreendimento" )
	private TipoEmpreendimento tipoEmpreendimento;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Relatorio.class )
	@JoinColumn( name = "fkReport" )
	private Relatorio report;

	private int prazoValidadeLicenca;

	public Integer getPkTipoProcessoTipoEmpreendimento() {
		return id;
	}

	public void setPkTipoProcessoTipoEmpreendimento(
			Integer pkTipoProcessoTipoEmpreendimento) {
		this.id = pkTipoProcessoTipoEmpreendimento;
	}

	public TipoProcesso getTipoProcesso() {
		return tipoProcesso;
	}

	public void setTipoProcesso(TipoProcesso tipoProcesso) {
		this.tipoProcesso = tipoProcesso;
	}

	public TipoEmpreendimento getTipoEmpreendimento() {
		return tipoEmpreendimento;
	}

	public void setTipoEmpreendimento(TipoEmpreendimento tipoEmpreendimento) {
		this.tipoEmpreendimento = tipoEmpreendimento;
	}

	public Relatorio getReport() {
		return report;
	}

	public void setReport(Relatorio report) {
		this.report = report;
	}

	public int getPrazoValidadeLicenca() {
		return prazoValidadeLicenca;
	}

	public void setPrazoValidadeLicenca(int prazoValidadeLicenca) {
		this.prazoValidadeLicenca = prazoValidadeLicenca;
	}
	
	/**
	 * Entidade que representa as Condicionnates Gerais associadas a um Tipo de Empreendimento em um Tipo de Processo.
	 */
	@OneToMany(mappedBy = "tipoProcessoTipoEmpreendimento", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<TipoProcessoTipoEmpreendimentoCondicionanteGeral> tipoProcessoTipoEmpreendimentoCondicionanteGerais = new ArrayList<TipoProcessoTipoEmpreendimentoCondicionanteGeral>();
	
	/**
	 * 
	 */
	public List<TipoProcessoTipoEmpreendimentoCondicionanteGeral> getTipoProcessoTipoEmpreendimentoCondicionanteGerais() {
		return tipoProcessoTipoEmpreendimentoCondicionanteGerais;
	}
		
	/**
	 * 
	 */
	@OneToMany(mappedBy = "tipoProcessoTipoEmpreendimento", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<TipoProcessoTipoEmpreendimentoDocumento> tipoProcessoTipoEmpreendimentoDocumentos = new ArrayList<TipoProcessoTipoEmpreendimentoDocumento>();
	
	/**
	 * 
	 */
	public List<TipoProcessoTipoEmpreendimentoDocumento> getTipoProcessoTipoEmpreendimentoDocumentos() {
		return tipoProcessoTipoEmpreendimentoDocumentos;
	}
		
	/**
	 * Entidade que representa os Blocos de Detalhamento associadas a um Tipo de Empreendimento em um Tipo de Processo.
	 */
	@OneToMany(mappedBy = "tipoProcessoTipoEmpreendimento", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<ProcessoEmpreendimentoDetalhamento> processoEmpreendimentoDetalhamentos = new ArrayList<ProcessoEmpreendimentoDetalhamento>();
	
	/**
	 * 
	 */
	public List<ProcessoEmpreendimentoDetalhamento> getProcessoEmpreendimentoDetalhamentos() {
		return processoEmpreendimentoDetalhamentos;
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.entity.BaseEntity#equalsIgnoreId(br.gov.ms.sgi.crud.entity.IBaseEntity)
	 */
	@Override
	public boolean equalsIgnoreId(IBaseEntity obj) {
		TipoProcessoTipoEmpreendimento that = (TipoProcessoTipoEmpreendimento) obj;
		return this.getTipoEmpreendimento().equals(that.getTipoEmpreendimento())
				&& this.getTipoProcesso().equals(that.getTipoProcesso());
	}
	
}

package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.AttributeOverride;
import javax.persistence.AttributeOverrides;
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

import com.fasterxml.jackson.annotation.*;

import br.gov.ms.imasul.siriema.domain.TipoEncaminhamentoEtapa;
import br.gov.ms.imasul.siriema.domain.TipoEtapa;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 *
 */
@Entity
@Table(name = "f_Etapa")
@NamedQueries({
	@NamedQuery(name = "Etapa.findEtapaByFluxoAndTipo", query = "Select e From Etapa e Where e.fluxo = :fluxo and e.tipo = :tipo "),
	@NamedQuery(name = "Etapa.findNextEtapa", query = "Select t.proximaEtapa From Transicao t where t.etapaAnterior = :etapa"),
	@NamedQuery(name = "Etapa.findEtapaAnaliseTecnica", query = "Select e From Etapa e Where e.id = 4"),
	@NamedQuery(name = "Etapa.findAllByTipoProcesso", query = "Select e From TipoProcessoAdministrativo ta, Fluxo f, Etapa e "
															+ "Where ta.fluxo = f and e.fluxo = f "
															+ "and ta = :tipoProcesso"),
		@NamedQuery(name = "Etapa.findCaminhoEEtapaByProcesso", query = "Select c from Caminho c Join c.etapa e where c.processo = :processo and c.dataSaida is null"),
		@NamedQuery(name = "Etapa.findEtapasByNome", query = "Select e from Etapa e where e.nome like :nome"),
		@NamedQuery(name = "Etapa.findEtapasByNomeAndFluxo", query = "Select e from Etapa e JOIN e.fluxo fluxo where e.nome like :nome and fluxo.id = :idFluxo"),

})
@AttributeOverrides({
	@AttributeOverride(name = "id", column = @Column(name = "pkEtapa")),
	@AttributeOverride(name = "tipoEncaminhamento", column = @Column(name = "pessoal"))
})
@JsonIdentityInfo(
		generator = ObjectIdGenerators.PropertyGenerator.class,
		property = "id",
		scope = Etapa.class)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Etapa extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public Etapa() {}
	
	public Etapa(Integer id){
		this.id = id;
	}
	/**
	 * Nome da etapa..
	 */
	private String nome;

	/**
	 * Prazo máximo em que o processo pode permanecer em uma etapa (em dias)..
	 */
	private Integer prazo;

	/**
	 * Ativo..
	 */
	private Boolean ativo;

	/**
	 * Posição de X..
	 */
	private Integer posx;

	/**
	 * Posição de Y..
	 */
	private Integer posy;

	/**
	 * público..
	 */
	private Boolean publico;

	/**
	 * Descrição da versão..
	 */
	private Integer versao;

	/**
	 * Descrição da etapa..
	 */
	private String descricao;
	
	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Fluxo.class)
	@JoinColumn(name = "fkFluxo")
	private Fluxo fluxo;
	
	/**
	 * Representa os Tipos de Encaminhamento para a etapa
	 */
	@Column(name = "pessoal")
	@Enumerated(EnumType.ORDINAL)
	private TipoEncaminhamentoEtapa tipoEncaminhamento;
				
	/**
	 * Tipos de Etapa de Uma Tramitação de um Processo Administrativo
	 */
	@Column(name = "tipo")
	@Enumerated(EnumType.ORDINAL)
	private TipoEtapa tipo;
				
	/**
	 * Valor Parametro dessa Etapa
	 */
	@JoinColumn(name = "fkValorParametro")
	@OneToOne(targetEntity = ValorParametro.class)
	private ValorParametro valorParametro;
	
	/**
	 * @return the pkEtapa
	 */
	public Integer getPkEtapa() {
		return id;
	}

	/**
	 * @param pkEtapa the pkEtapa to set
	 */
	public void setPkEtapa(Integer pkEtapa) {
		this.id = pkEtapa;
	}

	/**
	 * @return the nome
	 */
	public String getNome() {
		return nome;
	}

	/**
	 * @param nome the nome to set
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

	/**
	 * @return the prazo
	 */
	public Integer getPrazo() {
		return prazo;
	}

	/**
	 * @param prazo the prazo to set
	 */
	public void setPrazo(Integer prazo) {
		this.prazo = prazo;
	}

	/**
	 * @return the ativo
	 */
	public Boolean getAtivo() {
		return ativo;
	}

	/**
	 * @param ativo the ativo to set
	 */
	public void setAtivo(Boolean ativo) {
		this.ativo = ativo;
	}

	/**
	 * @return the posx
	 */
	public Integer getPosx() {
		return posx;
	}

	/**
	 * @param posx the posx to set
	 */
	public void setPosx(Integer posx) {
		this.posx = posx;
	}

	/**
	 * @return the posy
	 */
	public Integer getPosy() {
		return posy;
	}

	/**
	 * @param posy the posy to set
	 */
	public void setPosy(Integer posy) {
		this.posy = posy;
	}

	/**
	 * @return the publico
	 */
	public Boolean getPublico() {
		return publico;
	}

	/**
	 * @param publico the publico to set
	 */
	public void setPublico(Boolean publico) {
		this.publico = publico;
	}

	/**
	 * @return the versao
	 */
	public Integer getVersao() {
		return versao;
	}

	/**
	 * @param versao the versao to set
	 */
	public void setVersao(Integer versao) {
		this.versao = versao;
	}

	/**
	 * @return the descricao
	 */
	public String getDescricao() {
		return descricao;
	}

	/**
	 * @param descricao the descricao to set
	 */
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	/**
	 * @return the fluxo
	 */
	public Fluxo getFluxo() {
		return fluxo;
	}

	/**
	 * @param fluxo the fluxo to set
	 */
	public void setFluxo(Fluxo fluxo) {
		this.fluxo = fluxo;
	}
	

	/**
	 * @return the tipoEncaminhamento
	 */
	public TipoEncaminhamentoEtapa getTipoEncaminhamento() {
		return tipoEncaminhamento;
	}

	/**
	 * @param tipoEncaminhamento the tipoEncaminhamento to set
	 */
	public void setTipoEncaminhamento(TipoEncaminhamentoEtapa tipoEncaminhamento) {
		this.tipoEncaminhamento = tipoEncaminhamento;
	}
	
	/**
	 * 
	 */
	public TipoEtapa getTipo() {
		return this.tipo;
	}

	/**
	 * 
	 */
	public void setTipo(TipoEtapa tipo) {
		this.tipo = tipo;
	}
					
	/**
	 * 
	 */
	public ValorParametro getValorParametro() {
		return this.valorParametro;
	}
	
	/**
	 * 
	 */
	public void setValorParametro(ValorParametro valorParametro) {
		this.valorParametro = valorParametro;
	}
					
	/**
	 * Entidade que representa a Trasição de uma etapa para outra.
	 */
	@OneToMany(mappedBy = "etapaAnterior", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
//	@JsonManagedReference(value="transicoesReferencia")
	private List<Transicao> transicoes = new ArrayList<Transicao>();
	
	/**
	 * 
	 */
	public List<Transicao> getTransicoes() {
		return transicoes;
	}
		
	/**
	 * Entidade que representa os Eventos realizados em uma Etapa
	 */
	@OneToMany(mappedBy = "etapa", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<EtapaEvento> etapaEventos = new ArrayList<EtapaEvento>();
	
	/**
	 * 
	 */
	public List<EtapaEvento> getEtapaEventos() {
		return etapaEventos;
	}
		
	/**
	 * Entidade que representa  o Relacionamento Etapa Centro Informação .
	 */
	@OneToMany(mappedBy = "etapa", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<EtapaCentroInformacao> etapaCentroInformacoes = new ArrayList<EtapaCentroInformacao>();
	
	/**
	 * 
	 */
	public List<EtapaCentroInformacao> getEtapaCentroInformacoes() {
		return etapaCentroInformacoes;
	}

}

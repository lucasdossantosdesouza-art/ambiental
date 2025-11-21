package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.AttributeOverride;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.*;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table( name = "f_Fluxo" )
@AttributeOverride(name = "id", column = @Column(name = "pkFluxo"))
@JsonIdentityInfo(
		generator = ObjectIdGenerators.PropertyGenerator.class,
		property = "id",
		scope = Fluxo.class)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Fluxo extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Nome do Class.
	 */
	private String nome;

	/**
	 * Valido..
	 */
	private Integer valido;

	/**
	 * Caminhdo do ícone.
	 */
	private String icone;

	/**
	 * Ativo..
	 */
	private Integer ativo;

	/**
	 * DEscrição do fluxo.
	 */
	@Lob
	@Basic( fetch = FetchType.EAGER )
	private String descricao;

	/**
	 * .
	 */
	public static final int SIM = 1;

	public static final int NAO = 0;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = TipoProcesso.class )
	@JoinColumn( name = "fkTipoProcesso" )
	private TipoProcesso tipoProcesso;

	/**
	 * @return the pkFluxo
	 */
	public Integer getPkFluxo() {
		return id;
	}

	/**
	 * @param pkFluxo the pkFluxo to set
	 */
	public void setPkFluxo(Integer pkFluxo) {
		this.id = pkFluxo;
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
	 * @return the valido
	 */
	public Integer getValido() {
		return valido;
	}

	/**
	 * @param valido the valido to set
	 */
	public void setValido(Integer valido) {
		this.valido = valido;
	}

	/**
	 * @return the icone
	 */
	public String getIcone() {
		return icone;
	}

	/**
	 * @param icone the icone to set
	 */
	public void setIcone(String icone) {
		this.icone = icone;
	}

	/**
	 * @return the ativo
	 */
	public Integer getAtivo() {
		return ativo;
	}

	/**
	 * @param ativo the ativo to set
	 */
	public void setAtivo(Integer ativo) {
		this.ativo = ativo;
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
	 * @return the tipoProcesso
	 */
	public TipoProcesso getTipoProcesso() {
		return tipoProcesso;
	}

	/**
	 * @param tipoProcesso the tipoProcesso to set
	 */
	public void setTipoProcesso(TipoProcesso tipoProcesso) {
		this.tipoProcesso = tipoProcesso;
	}
	
	/**
	 * Entidade que representa as Etapas do Processo Administrativo durante sua Tramitação.
	 */
	@OneToMany(mappedBy = "fluxo", cascade = { CascadeType.PERSIST, CascadeType.REMOVE }, fetch = FetchType.EAGER)
	private List<Etapa> etapas = new ArrayList<Etapa>();
	
	/**
	 * 
	 */
	public List<Etapa> getEtapas() {
		return etapas;
	}
}

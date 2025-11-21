
package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Pólos de Ligação, definidos como as sedes municipais que provocam contingentes significativos de viagens, cargas ou descargas, embarques e desembarques.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "PoloLigacao.findAll", query = "SELECT a FROM PoloLigacao a ORDER BY a.aproximacao.numero ASC, a.nome ASC"),
	@NamedQuery(name = "PoloLigacao.findAllByAproximacao", query = "SELECT a FROM PoloLigacao a WHERE a.aproximacao = :aproximacao ORDER BY a.nome ASC"),
	@NamedQuery(name = "PoloLigacao.findAllByNomeAndAproximacao", query = "SELECT a FROM PoloLigacao a WHERE a.aproximacao = :aproximacao AND a.nome = :nome ORDER BY a.aproximacao.numero ASC, a.nome ASC")
})
@Table(name = "f_PoloLigacao")
public class PoloLigacao extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Nome do Pólo de Ligação.
	 */
	private String nome;
		
	/**
	 * Descrição do Pólo de Ligação.
	 */
	private String descricao;
		
	/**
	 * Identifica em qual Aproximação o Pólo de Ligação foi definido.
	 */
	@JoinColumn(name = "aproximacao_id")
	@ManyToOne(targetEntity = Aproximacao.class)
	private Aproximacao aproximacao;
				
	/**
	 * Identifica a sede Municipal que compõe o Pólo de Ligação.
	 */
	@JoinColumn(name = "municipio_id")
	@ManyToOne(targetEntity = Municipio.class)
	private Municipio municipio;
				
	/**
	 * 
	 */
	public String getNome() {
		return this.nome;
	}

	/**
	 * 
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}
		
	/**
	 * 
	 */
	public String getDescricao() {
		return this.descricao;
	}

	/**
	 * 
	 */
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
		
	/**
	 * 
	 */
	public Aproximacao getAproximacao() {
		return this.aproximacao;
	}

	/**
	 * 
	 */
	public void setAproximacao(Aproximacao aproximacao) {
		this.aproximacao = aproximacao;
	}
					
	/**
	 * 
	 */
	public Municipio getMunicipio() {
		return this.municipio;
	}

	/**
	 * 
	 */
	public void setMunicipio(Municipio municipio) {
		this.municipio = municipio;
	}
					
	/**
	 * Entidade que representa os Municípios que causam alguma influência no Pólo de Ligação.
	 */
	@OneToMany(mappedBy = "poloLigacao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<PoloMunicipioInfluencia> poloMunicipioInfluencias = new ArrayList<PoloMunicipioInfluencia>();
	
	/**
	 * 
	 */
	public List<PoloMunicipioInfluencia> getPoloMunicipioInfluencias() {
		return poloMunicipioInfluencias;
	}
		
}
		
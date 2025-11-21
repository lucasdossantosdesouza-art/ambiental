package br.gov.ms.imasul.siriema.entity;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os diversos materiais utilizados para embasamento da Aproximação,
 */
@Entity
@Table(name = "f_AproximacaoMaterial")
@NamedQueries({
	@NamedQuery(name = "AproximacaoMaterial.findAllByAproximacao", query = "Select a1 From AproximacaoMaterial a1 Where a1.aproximacao = :aproximacao")
})
public class AproximacaoMaterial extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Arquivo digital do material utilizado para embasamento da Aproximação.
	 */
	private String material;
		
	/**
	 * Descritivo do material utilizado.
	 */
	private String descritivo;
		
	/**
	 * Data de inclusão do material armazenada automaticamente na inclusão do material.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataInclusao;
		
	/**
	 * Aproximação em que o Material foi utilizado.
	 */
	@JoinColumn(name = "aproximacao_id")
	@ManyToOne(targetEntity = Aproximacao.class)
	private Aproximacao aproximacao;
				
	/**
	 * Técnico responsável pela inclusão do material.
	 */
	@JoinColumn(name = "tecnicoInclusao_id")
	@ManyToOne(targetEntity = PessoaFisica.class)
	private PessoaFisica tecnicoInclusao;
				
	/**
	 * 
	 */
	public String getMaterial() {
		return this.material;
	}

	/**
	 * 
	 */
	public void setMaterial(String material) {
		this.material = material;
	}
		
	/**
	 * 
	 */
	public String getDescritivo() {
		return this.descritivo;
	}

	/**
	 * 
	 */
	public void setDescritivo(String descritivo) {
		this.descritivo = descritivo;
	}
		
	/**
	 * 
	 */
	public Date getDataInclusao() {
		return this.dataInclusao;
	}

	/**
	 * 
	 */
	public void setDataInclusao(Date dataInclusao) {
		this.dataInclusao = dataInclusao;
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

	public PessoaFisica getTecnicoInclusao() {
		return tecnicoInclusao;
	}

	public void setTecnicoInclusao(PessoaFisica tecnicoInclusao) {
		this.tecnicoInclusao = tecnicoInclusao;
	}
					
}
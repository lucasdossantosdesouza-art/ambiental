package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.TipoDestinacaoAnimal;

/**
 * Entidade que representa o Manejo de Animais do tipo Destinação. 
 */
@Entity
@Table(name = "f_DestinacaoAnimal")
@DiscriminatorValue(value = "desti")
public class DestinacaoAnimal extends ManejoAnimal {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Identifica o Imóvel em que o Animal será solto, quando o Tipo de Destinação for Soltura.
	 */
	@JoinColumn(name = "imovelSoltura_id")
	@ManyToOne(targetEntity = Imovel.class)
	private Imovel imovelSoltura;
				
	/**
	 * Identifica o Local em que o Animal será solto, quando o Tipo de Destinação for Soltura.
	 */
	@JoinColumn(name = "localDestinacao_id")
	@ManyToOne(targetEntity = LocalDestinacaoAnimal.class)
	private LocalDestinacaoAnimal localDestinacao;
				
	/**
	 * Identifica a Pessoa, Fisica ou Jurídica, responsável pela guarda do Animal.
	 */
	@JoinColumn(name = "pessoaResponsavel_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa pessoaResponsavel;
				
	/**
	 * Identifica o Tipo de Destinação do Animal.
	 */
	@Column(name = "tipoDestinacao_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoDestinacaoAnimal tipoDestinacao;
				
	/**
	 * 
	 */
	public Imovel getImovelSoltura() {
		return this.imovelSoltura;
	}

	/**
	 * 
	 */
	public void setImovelSoltura(Imovel imovelSoltura) {
		this.imovelSoltura = imovelSoltura;
	}
					
	/**
	 * 
	 */
	public LocalDestinacaoAnimal getLocalDestinacao() {
		return this.localDestinacao;
	}

	/**
	 * 
	 */
	public void setLocalDestinacao(LocalDestinacaoAnimal localDestinacao) {
		this.localDestinacao = localDestinacao;
	}
					
	/**
	 * 
	 */
	public Pessoa getPessoaResponsavel() {
		return this.pessoaResponsavel;
	}

	/**
	 * 
	 */
	public void setPessoaResponsavel(Pessoa pessoaResponsavel) {
		this.pessoaResponsavel = pessoaResponsavel;
	}
					
	/**
	 * 
	 */
	public TipoDestinacaoAnimal getTipoDestinacao() {
		return this.tipoDestinacao;
	}

	/**
	 * 
	 */
	public void setTipoDestinacao(TipoDestinacaoAnimal tipoDestinacao) {
		this.tipoDestinacao = tipoDestinacao;
	}
					
}
		
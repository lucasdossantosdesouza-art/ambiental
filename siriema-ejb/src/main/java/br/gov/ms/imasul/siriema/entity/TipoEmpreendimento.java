package br.gov.ms.imasul.siriema.entity;

import javax.persistence.*;

import br.gov.ms.sgi.crud.entity.BaseEntity;

@Entity
@Table(name = "f_TipoEmpreendimento")
@AttributeOverride(name = "id", column = @Column(name = "pkTipoEmpreendimento"))
@NamedQueries({
		@NamedQuery(name = "TipoEmpreendimento.findAllAtivos", query = "SELECT te FROM TipoEmpreendimento te WHERE " +
				"te.ativo = true order by te.nome"),
		@NamedQuery(name = "TipoEmpreendimento.findByTipo", query = "SELECT te FROM TipoEmpreendimento te WHERE " +
				"te.ativo = true and te.item = :item")
})
public class TipoEmpreendimento extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Numero do item desse tipo empreendimento na tabela anexa ao manual de
	 * licenciamento
	 */
	private String item;

	/**
	 * Nome do papel do empreendimento do imóvel..
	 */
	private String nome;

	/**
	 * Descrição do papel do empreendimento do imóvel..
	 */
	@Lob
	@Basic(fetch = FetchType.EAGER)
	private String descricao;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Topologia.class)
	@JoinColumn(name = "fkTopologia")
	private Topologia topologia;
	
	/**
	 * Shapefile Obrigatório ou Opcional..
	 */
	private boolean shapefile;

	/**
	 * Sigla do Tipo de Empreendimento
	 */
	private String sigla;

	private boolean ativo;

	private boolean impedeProcesso;
	

	/**
	 * Retorna o valor do pkTipoEmpreendimento.
	 * 
	 * @return Integer
	 */
	public Integer getPkTipoEmpreendimento() {
		return this.id;
	}

	/**
	 * Define o valor do atributo pkTipoEmpreendimentoImovel.
	 * 
	 * @param pkTipoEmpreendimentoImovel
	 *            Integer
	 */
	public void setPkTipoEmpreendimento(Integer pkTipoEmpreendimento) {
		this.id = pkTipoEmpreendimento;
	}

	/**
	 * Retorna o valor do nome.
	 * 
	 * @return String
	 */
	public String getNome() {
		return this.nome;
	}

	/**
	 * Define o valor do atributo nome.
	 * 
	 * @param nome
	 *            String
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

	/**
	 * @param item
	 *            the item to set
	 */
	public void setItem(String item) {
		this.item = item;
	}

	/**
	 * @return the item
	 */
	public String getItem() {
		return item;
	}

	/**
	 * Retorna o valor do descricao.
	 * 
	 * @return String
	 */
	public String getDescricao() {
		return this.descricao;
	}

	/**
	 * Define o valor do atributo descricao.
	 * 
	 * @param descricao
	 *            String
	 */
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Topologia getTopologia() {
		return topologia;
	}

	public void setTopologia(Topologia topologia) {
		this.topologia = topologia;
	}

	public String getNomeTopologia() {
		return this.topologia.getNome();
	}

	public boolean getShapefile() {
		return shapefile;
	}

	public void setShapefile(boolean shapefile) {
		this.shapefile = shapefile;
	}

	public String getSigla() {
		return sigla;
	}

	public void setSigla(String sigla) {
		this.sigla = sigla;
	}

	public boolean isAtivo() {return ativo;	}

	public void setAtivo(boolean ativo) {this.ativo = ativo;}

	public boolean isImpedeProcesso() {
		return impedeProcesso;
	}

	public void setImpedeProcesso(boolean impedeProcesso) {
		this.impedeProcesso = impedeProcesso;
	}
}

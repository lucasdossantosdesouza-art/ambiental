package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonBackReference;

import br.gov.ms.imasul.siriema.domain.TipoRelacaoPessoa;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Esta classe representa a relação entre uma pessoa física ou jurídica e seus
 * representantes. Uma pessoa física pode possuir até um procurador. Uma pessoa
 * jurídica pode possuir até um procurador e dois representantes
 * legais.
 */

@Entity
@Table(name = "f_RelacaoPessoa")
@NamedQueries({
	@NamedQuery(name = "RelacaoPessoa.findAllByPessoa", query = "SELECT a from RelacaoPessoa a Where a.representado = :pessoa"),
	@NamedQuery(name = "RelacaoPessoa.findAllByPessoaAndTipoRelacao", query = "SELECT a from RelacaoPessoa a Where a.representado = :pessoa And a.tipoRelacaoPessoa IN :tipoRelacaoPessoa "
																			+ "ORDER BY a.representante.nomePessoa"),
	@NamedQuery(name = "RelacaoPessoa.findAllPessoaByProcurador", query = "Select p From RelacaoPessoa rp, Pessoa p Where rp.representado = p And rp.representante = :procurador"),
	@NamedQuery(name = "RelacaoPessoa.findAllByRepresentanteAndRepresentados", query = "Select rp From RelacaoPessoa rp Where rp.representante = :procurador And rp.representado in :representados")
})
@AttributeOverride(name = "id", column = @Column(name = "pkRelacaoPessoa"))
public class RelacaoPessoa extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	


	/**
	 * Arquivo que comprove a relação
	 */
	private String arquivo;

	/**
	 * Tipo de Relação entre duas Pessoas.
	 */
	@Column(name = "tipoRelacao")
	@Enumerated(EnumType.ORDINAL)
	private TipoRelacaoPessoa tipoRelacaoPessoa;

	/**
	 * O papel da pessoa referenciada pela chave fkRepresentante é Procurador.
	 */
	/**
	 * @todo Este código foi gerado pelo xFWebBuilder, este atributo deve ter o
	 *       valor inicializado [RelacaoPessoa.PROCURADOR]
	 */
	public static final int PROCURADOR = 0;
	/**
	 * O papel da pessoa referenciada pela chave fkRepresentante é Representante
	 * Legal.
	 */
	/**
	 * @todo Este código foi gerado pelo xFWebBuilder, este atributo deve ter o
	 *       valor inicializado [RelacaoPessoa.REPRESENTANTE_LEGAL]
	 */
	public static final int REPRESENTANTE_LEGAL = 1;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Pessoa.class)
	@JoinColumn(name = "fkRepresentado")
	@JsonBackReference(value = "Pessoa.relacaoPessoas")
	private Pessoa representado;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Pessoa.class)
	@JoinColumn(name = "fkRepresentante")
	@JsonBackReference(value = "RelacaoPessoa.relacaoPessoas")
	private Pessoa representante;
	
	public RelacaoPessoa() {

	}
	
	public RelacaoPessoa(TipoRelacaoPessoa tipoRelacaoPessoa) {
		this();
		this.tipoRelacaoPessoa = tipoRelacaoPessoa;
	}
	
	/**
	 * 
	 */
	public String getArquivo() {
		return this.arquivo;
	}

	/**
	 * 
	 */
	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
	}

	/**
	 * @return the pkRelacaoPessoa
	 */
	public Integer getPkRelacaoPessoa() {
		return this.id;
	}

	/**
	 * @param pkRelacaoPessoa
	 *            the pkRelacaoPessoa to set
	 */
	public void setPkRelacaoPessoa(Integer pkRelacaoPessoa) {
		this.id = pkRelacaoPessoa;
	}

	/**
	 * @return the tipoRelacaoPessoa
	 */
	public TipoRelacaoPessoa getTipoRelacaoPessoa() {
		return tipoRelacaoPessoa;
	}

	/**
	 * @param tipoRelacaoPessoa the tipoRelacaoPessoa to set
	 */
	public void setTipoRelacaoPessoa(TipoRelacaoPessoa tipoRelacaoPessoa) {
		this.tipoRelacaoPessoa = tipoRelacaoPessoa;
	}

	/**
	 * @return the representado
	 */
	public Pessoa getRepresentado() {
		return representado;
	}

	/**
	 * @param representado
	 *            the representado to set
	 */
	public void setRepresentado(Pessoa representado) {
		this.representado = representado;
	}

	/**
	 * @return the representante
	 */
	public Pessoa getRepresentante() {
		return representante;
	}

	/**
	 * @param representante
	 *            the representante to set
	 */
	public void setRepresentante(Pessoa representante) {
		this.representante = representante;
	}
}

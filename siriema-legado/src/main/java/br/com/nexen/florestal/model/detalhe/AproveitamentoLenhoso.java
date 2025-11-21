package br.com.nexen.florestal.model.detalhe;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.florestal.model.Essencia;
import br.com.nexen.florestal.model.Imovel;
import br.com.nexen.florestal.model.Licenca;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade AproveitamentoLenhoso.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Essa entidade representa o bloco de detalhe para solicitação de Aproveitamento Lenhoso no
 * ÓRGÃO AMBIENTAL .
 * </p>
 * <p>
 * 
 * @author Marcelo Cancini de Souza
 * @version 1.1
 * @see AproveitamentoLenhosoDestinoMaterial
 * @see Licenca
 * @see Processo
 * @see Essencia
 * @see Imovel
 */

@Entity
@Table( name = "f_aproveitamentoLenhoso" )
@NamedQuery( name = "findAproveitamentoLenhosoByProcesso", query = "Select al From AproveitamentoLenhoso al Where al.processo.pkProcesso = :pkProcesso" )
public class AproveitamentoLenhoso implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkAproveitamentoLenhoso;

	/**
	 * Área Remanescente do Imóvel..
	 */

	private Double areaRemanescente;

	/**
	 * Outras Áreas Não Passíveis de Supressão Vegetal na Propriedade..
	 */

	private Double outrasAreas;

	/**
	 * Formação Vegetal Autorizada..
	 */

	@Column( length = 80 )
	private String formacaoVegetalAutorizada;

	/**
	 * Área Autorizada para Aproveitamento Lenhoso..
	 */

	private Double areaAutorizada;

	/**
	 * Volume Total Autorizado..
	 */

	private Double volumeTotalAutorizado;

	/**
	 * Enum com os tipos de origem de Material
	 * 
	 */
	public enum OrigemMaterial {
		SUPRESSAO( "Supressão Vegetal" ), CORTE( "Corte Árvore Isolada" ), APROVEITAMENTO(
				"Autor. de Aproveitamento Lenhoso" ), PMFS( "PMFS" ), SECO ("Seco pela Ação do Tempo");

		private final String nome;

		private OrigemMaterial( String nome ) {
			this.nome = nome;
		}

		public String getNome() {
			return this.nome;
		}
	}

	/**
	 * Tipos de Origem do Material Lenhoso
	 */
	@Enumerated( EnumType.ORDINAL )
	private OrigemMaterial origemMaterial;

	/**
	 * Distância da Sede ou da Regional mais próxima ao Imóvel objeto da vistoria..
	 */

	private Integer distanciaImasul;

	private Long numeroArt;
	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Licenca.class )
	@JoinColumn( name = "fklicenca" )
	private Licenca licenca;
	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Processo.class )
	@JoinColumn( name = "fkprocesso" )
	private Processo processo;

	/**
	 * Retorna o valor do pkAproveitamentoLenhoso.
	 * 
	 * @return Integer
	 */
	public Integer getPkAproveitamentoLenhoso() {
		return this.pkAproveitamentoLenhoso;
	}

	/**
	 * Define o valor do atributo pkAproveitamentoLenhoso.
	 * 
	 * @param pkAproveitamentoLenhoso
	 *            Integer
	 */
	public void setPkAproveitamentoLenhoso( Integer pkAproveitamentoLenhoso ) {
		this.pkAproveitamentoLenhoso = pkAproveitamentoLenhoso;
	}

	public Double getAreaRemanescente() {
		return areaRemanescente;
	}

	public void setAreaRemanescente( Double areaRemanescente ) {
		this.areaRemanescente = areaRemanescente;
	}

	public Double getOutrasAreas() {
		return outrasAreas;
	}

	public void setOutrasAreas( Double outrasAreas ) {
		this.outrasAreas = outrasAreas;
	}

	public String getFormacaoVegetalAutorizada() {
		return formacaoVegetalAutorizada;
	}

	public void setFormacaoVegetalAutorizada( String formacaoVegetalAutorizada ) {
		this.formacaoVegetalAutorizada = formacaoVegetalAutorizada;
	}

	public Double getAreaAutorizada() {
		return this.areaAutorizada;
	}

	public void setAreaAutorizada( Double areaAutorizada ) {
		this.areaAutorizada = areaAutorizada;
	}

	public Double getVolumeTotalAutorizado() {
		return volumeTotalAutorizado;
	}

	public void setVolumeTotalAutorizado( Double volumeTotalAutorizado ) {
		this.volumeTotalAutorizado = volumeTotalAutorizado;
	}

	public OrigemMaterial getOrigemMaterial() {
		return origemMaterial;
	}

	public void setOrigemMaterial( OrigemMaterial origemMaterial ) {
		this.origemMaterial = origemMaterial;
	}

	public Integer getDistanciaImasul() {
		return distanciaImasul;
	}

	public void setDistanciaImasul( Integer distanciaImasul ) {
		this.distanciaImasul = distanciaImasul;
	}

	/**
	 * Define o valor do atributo/objeto licenca.
	 * 
	 * @param licenca
	 *            Licenca
	 */
	public void setLicenca( Licenca licenca ) {
		this.licenca = licenca;
	}

	/**
	 * Retorna o valor do objeto licenca.
	 * 
	 * @return Licenca
	 */
	public Licenca getLicenca() {
		return this.licenca;
	}

	/**
	 * Define o valor do atributo/objeto processo.
	 * 
	 * @param processo
	 *            Processo
	 */
	public void setProcesso( Processo processo ) {
		this.processo = processo;
	}

	/**
	 * Retorna o valor do objeto processo.
	 * 
	 * @return Processo
	 */
	public Processo getProcesso() {
		return this.processo;
	}

	public List<AproveitamentoLenhosoDestinoMaterial> getAproveitamentoLenhosoDestinosMateriais() {
		return AproveitamentoLenhosoDestinoMaterial.findAllByAproveitamentoLenhoso( this );
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkAproveitamentoLenhoso = [" + this.pkAproveitamentoLenhoso + "], areaRemanescente = ["
				+ this.areaRemanescente + "], outrasAreas = [" + this.outrasAreas
				+ "], formacaoVegetalAutorizada = [" + this.formacaoVegetalAutorizada
				+ "], areaAutorizada = [" + this.areaAutorizada + "], volumeTotalAutorizado = ["
				+ this.volumeTotalAutorizado + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<AproveitamentoLenhoso> findAll() {
		String order[] = { "volumeTotalAutorizado" };
		return QueryUtil.findAll( AproveitamentoLenhoso.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<AproveitamentoLenhoso> findAll( Filter filter ) {
		return new PageIterator<AproveitamentoLenhoso>( AproveitamentoLenhoso.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return AproveitamentoLenhoso
	 */
	public static AproveitamentoLenhoso findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( AproveitamentoLenhoso.class, pk );
	}

	public static AproveitamentoLenhoso findByProcesso( Processo processo, EntityManager em ) {
		Map<String, Object> map = new Hashtable<String, Object>();
		map.put( "pkProcesso", processo.getPkProcesso() );
		return QueryUtil.getSingleResultFromNamedQuery( "findAproveitamentoLenhosoByProcesso", map, em );
	}

	public Long getNumeroArt() {
		return numeroArt;
	}

	public void setNumeroArt(Long numeroArt) {
		this.numeroArt = numeroArt;
	}

}

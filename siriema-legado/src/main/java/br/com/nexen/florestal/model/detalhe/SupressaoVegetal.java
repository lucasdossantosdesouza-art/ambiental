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
 * Title: Model de representação da entidade SupressaoVegetal.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Essa entidade representa o bloco de detalhe para solicitação de Supressão Vegetal nÓRGÃO AMBIENTAL .
 * </p>
 * <p>
 * 
 * @author Marcelo Cancini de Souza
 * @version 1.1
 * @see SupressaoVegetalDestinoMaterial
 * @see Licenca
 * @see Processo
 * @see Essencia
 * @see Imovel
 */

@Entity
@Table( name = "f_supressaoVegetal" )
@NamedQuery( name = "findSupressaoVegetalByProcesso", query = "Select sv From SupressaoVegetal sv Where sv.processo.pkProcesso = :pkProcesso" )
public class SupressaoVegetal implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkSupressaoVegetal;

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
	 * Área Autorizada da Supressão Vegetal..
	 */

	private Double areaAutorizada;

	/**
	 * Área de Sapecagem (Até 200 ha)..
	 */

	private Double areaSapecagem;

	/**
	 * Área de Supressão Vegetal nos Ultimos 5 anos na mesma matrícula..
	 */

	private Double areaSupressaoCincoAnos;

	/**
	 * Volume Total Autorizado..
	 */

	private Double volumeTotalAutorizado;

	/**
	 * Distância da Sede ou da Regional mais próxima ao Imóvel objeto da vistoria..
	 */

	private Integer distanciaImasul;

	private Double areaVegetacaoArborea;

	private Double areaSubstituicaoPastagem;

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
	 * Retorna o valor do pkSupressaoVegetal.
	 * 
	 * @return Integer
	 */
	public Integer getPkSupressaoVegetal() {
		return this.pkSupressaoVegetal;
	}

	/**
	 * Define o valor do atributo pkSupressaoVegetal.
	 * 
	 * @param pkSupressaoVegetal
	 *            Integer
	 */
	public void setPkSupressaoVegetal( Integer pkSupressaoVegetal ) {
		this.pkSupressaoVegetal = pkSupressaoVegetal;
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

	public Double getAreaSapecagem() {
		return areaSapecagem;
	}

	public void setAreaSapecagem( Double areaSapecagem ) {
		this.areaSapecagem = areaSapecagem;
	}

	public Double getAreaSupressaoCincoAnos() {
		return areaSupressaoCincoAnos;
	}

	public void setAreaSupressaoCincoAnos( Double areaSupressaoCincoAnos ) {
		this.areaSupressaoCincoAnos = areaSupressaoCincoAnos;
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

	public List<SupressaoVegetalDestinoMaterial> getSupressaoVegetalDestinosMateriais() {
		return SupressaoVegetalDestinoMaterial.findAllBySupressaoVegetal( this );
	}

	public Double getAreaVegetacaoArborea() {
		return areaVegetacaoArborea;
	}

	public void setAreaVegetacaoArborea(Double areaVegetacaoArborea) {
		this.areaVegetacaoArborea = areaVegetacaoArborea;
	}

	public Double getAreaSubstituicaoPastagem() {
		return areaSubstituicaoPastagem;
	}

	public void setAreaSubstituicaoPastagem(Double areaSubstituicaoPastagem) {
		this.areaSubstituicaoPastagem = areaSubstituicaoPastagem;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkSupressaoVegetal = [" + this.pkSupressaoVegetal + "], areaRemanescente = ["
				+ this.areaRemanescente + "], outrasAreas = [" + this.outrasAreas
				+ "], formacaoVegetalAutorizada = [" + this.formacaoVegetalAutorizada
				+ "], areaAutorizada = [" + this.areaAutorizada + "], volumeTotalAutorizado = ["
				+ this.volumeTotalAutorizado + "], areaSapecagem = [" + this.areaSapecagem
				+ "], areaSupressaoCincoAnos = [" + this.areaSupressaoCincoAnos + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<SupressaoVegetal> findAll() {
		String order[] = { "volumeTotalAutorizado" };
		return QueryUtil.findAll( SupressaoVegetal.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<SupressaoVegetal> findAll( Filter filter ) {
		return new PageIterator<SupressaoVegetal>( SupressaoVegetal.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return SupressaoVegetal
	 */
	public static SupressaoVegetal findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( SupressaoVegetal.class, pk );
	}

	public static SupressaoVegetal findByProcesso( Processo processo, EntityManager em ) {
		Map<String, Object> map = new Hashtable<String, Object>();
		map.put( "pkProcesso", processo.getPkProcesso() );
		return QueryUtil.getSingleResultFromNamedQuery( "findSupressaoVegetalByProcesso", map, em );
	}

	public Long getNumeroArt() {
		return numeroArt;
	}

	public void setNumeroArt(Long numeroArt) {
		this.numeroArt = numeroArt;
	}
}

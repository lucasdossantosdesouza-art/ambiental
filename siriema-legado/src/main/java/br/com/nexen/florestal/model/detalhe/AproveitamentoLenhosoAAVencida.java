package br.com.nexen.florestal.model.detalhe;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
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
 * Title: Model de representação da entidade AproveitamentoLenhosoAAVencidaAAVencida.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Essa entidade representa o bloco de detalhe para Comunicado de Atividade de Aproveitamento
 * Lenhoso Oriundo de AA Vencidas ou para Uso Externo a Propriedade de Origem.
 * </p>
 * <p>
 * 
 * @author Marcelo Cancini de Souza
 * @version 1.1
 * @see AproveitamentoLenhosoAAVencidaAAVencidaDestinoMaterial
 * @see Licenca
 * @see Processo
 * @see Essencia
 * @see Imovel
 */

@Entity
@Table( name = "f_aproveitamentoLenhosoAAVencida" )
@NamedQuery( name = "findAproveitamentoLenhosoAAVencidaByProcesso", query = "Select alv From AproveitamentoLenhosoAAVencida alv Where alv.processo.pkProcesso = :pkProcesso" )
public class AproveitamentoLenhosoAAVencida implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkAproveitamentoLenhosoAAVencida;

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
	 * Descreve o objetivo do Aproveitamento Lenhoso.
	 */

	@Lob
	@Basic( fetch = FetchType.EAGER )
	private String objetivo;

	/**
	 * Descreve o tipo de Aproveitamento Pretendido .
	 */

	@Lob
	@Basic( fetch = FetchType.EAGER )
	private String tipoAproveitamento;

	/**
	 * Descreve a Metodologia/Cálculo para obtenção da estimativa do volume .
	 */

	@Lob
	@Basic( fetch = FetchType.EAGER )
	private String metodoCalculoVolume;

	/**
	 * Distância da Sede ou da Regional mais próxima ao Imóvel objeto da vistoria..
	 */

	private Integer distanciaImasul;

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

	private Long numeroArt;

	/**
	 * Retorna o valor do pkAproveitamentoLenhosoAAVencida.
	 * 
	 * @return Integer
	 */
	public Integer getPkAproveitamentoLenhosoAAVencida() {
		return this.pkAproveitamentoLenhosoAAVencida;
	}

	/**
	 * Define o valor do atributo pkAproveitamentoLenhosoAAVencida.
	 * 
	 * @param pkAproveitamentoLenhosoAAVencida
	 *            Integer
	 */
	public void setPkAproveitamentoLenhosoAAVencida( Integer pkAproveitamentoLenhosoAAVencida ) {
		this.pkAproveitamentoLenhosoAAVencida = pkAproveitamentoLenhosoAAVencida;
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
		return areaAutorizada;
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

	public String getObjetivo() {
		return objetivo;
	}

	public void setObjetivo( String objetivo ) {
		this.objetivo = objetivo;
	}

	public String getTipoAproveitamento() {
		return tipoAproveitamento;
	}

	public void setTipoAproveitamento( String tipoAproveitamento ) {
		this.tipoAproveitamento = tipoAproveitamento;
	}

	public String getMetodoCalculoVolume() {
		return metodoCalculoVolume;
	}

	public void setMetodoCalculoVolume( String metodoCalculoVolume ) {
		this.metodoCalculoVolume = metodoCalculoVolume;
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

	public List<AproveitamentoLenhosoAAVencidaDestinoMaterial> getAproveitamentoLenhosoAAVencidaDestinosMateriais() {
		return AproveitamentoLenhosoAAVencidaDestinoMaterial.findAllByAproveitamentoLenhosoAAVencida( this );
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkAproveitamentoLenhosoAAVencida = [" + this.pkAproveitamentoLenhosoAAVencida
				+ "], areaRemanescente = [" + this.areaRemanescente + "], outrasAreas = [" + this.outrasAreas
				+ "], formacaoVegetalAutorizada = [" + this.formacaoVegetalAutorizada
				+ "], areaAutorizada = [" + this.areaAutorizada + "], volumeTotalAutorizado = ["
				+ this.volumeTotalAutorizado + "], objetivo = [" + this.objetivo
				+ "], tipoAproveitamento = [" + this.tipoAproveitamento + "]+, metodoCalculoVolume = ["
				+ this.metodoCalculoVolume + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<AproveitamentoLenhosoAAVencida> findAll() {
		String order[] = { "volumeTotalAutorizado" };
		return QueryUtil.findAll( AproveitamentoLenhosoAAVencida.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<AproveitamentoLenhosoAAVencida> findAll( Filter filter ) {
		return new PageIterator<AproveitamentoLenhosoAAVencida>( AproveitamentoLenhosoAAVencida.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return AproveitamentoLenhosoAAVencida
	 */
	public static AproveitamentoLenhosoAAVencida findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( AproveitamentoLenhosoAAVencida.class, pk );
	}

	public static AproveitamentoLenhosoAAVencida findByProcesso( Processo processo, EntityManager em ) {
		Map<String, Object> map = new Hashtable<String, Object>();
		map.put( "pkProcesso", processo.getPkProcesso() );
		return QueryUtil.getSingleResultFromNamedQuery( "findAproveitamentoLenhosoAAVencidaByProcesso", map, em );
	}

	public Long getNumeroArt() {
		return numeroArt;
	}

	public void setNumeroArt(Long numeroArt) {
		this.numeroArt = numeroArt;
	}
}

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
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.florestal.model.Imovel;
import br.com.nexen.florestal.model.Licenca;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade SupressaoVegetalFaixaServidao.
 * </p>
 * <p>
 * Project: AMBIENTAL. Sistema ÓRGÃO AMBIENTAL.
 * </p>
 * <p>
 * Description: Essa entidade representa o bloco de detalhe para solicitação de Supressão Vegetal em Faixa de
 * Servidão de linhas de distribuição de energia elétrica de até 34,5 kV
 * </p>
 * <p>
 * 
 * @author Marcelo Cancini de Souza
 * @version 1.0
 * @see Licenca
 * @see Processo
 * @see Imovel
 */

@Entity
@Table( name = "f_supressaoVegetalFaixaServidao" )
@NamedQuery( name = "findSupressaoVegetalFaixaServidaoByProcesso", query = "Select svfs From SupressaoVegetalFaixaServidao svfs Where svfs.processo.pkProcesso = :pkProcesso" )
public class SupressaoVegetalFaixaServidao implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkSupressaoVegetalFaixaServidao;

	/**
	 * Área Autorizada da Supressão Vegetal..
	 */
	private Double areaAutorizada;

	/**
	 * Atividade Está em UC ou Zona de Amortecimento..
	 */
	@Enumerated( EnumType.ORDINAL )
	private UcZonaAmortecimento ucZonaAmortecimento;

	public enum UcZonaAmortecimento {
		Sim, Não
	}

	/**
	 * Latitude no Datum SAD69 do Ponto Inicial..
	 */
	@Column( length = 20 )
	private String latPI;

	/**
	 * Longitude no Datum SAD69 do Ponto Inicial..
	 */
	@Column( length = 20 )
	private String longPI;

	/**
	 * Latitude no Datum SAD69 do Ponto Final..
	 */
	@Column( length = 20 )
	private String latPF;

	/**
	 * Longitude no Datum SAD69 do Ponto Final..
	 */
	@Column( length = 20 )
	private String longPF;

	/**
	 * Descrição Suscinta dos Trabalhos da Supressao..
	 */
	@Lob
	@Basic( fetch = FetchType.EAGER )
	private String descricaoAtividade;

	/**
	 * Informações Complementares..
	 */
	@Lob
	@Basic( fetch = FetchType.EAGER )
	private String informacaoComplementar;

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
	 * Retorna o valor do pkSupressaoVegetalFaixaServidao.
	 * 
	 * @return Integer
	 */
	public Integer getPkSupressaoVegetalFaixaServidao() {
		return this.pkSupressaoVegetalFaixaServidao;
	}

	/**
	 * Define o valor do atributo pkSupressaoVegetalFaixaServidao.
	 * 
	 * @param pkSupressaoVegetalFaixaServidao
	 *            Integer
	 */
	public void setPkSupressaoVegetalFaixaServidao( Integer pkSupressaoVegetalFaixaServidao ) {
		this.pkSupressaoVegetalFaixaServidao = pkSupressaoVegetalFaixaServidao;
	}

	public Double getAreaAutorizada() {
		return this.areaAutorizada;
	}

	public void setAreaAutorizada( Double areaAutorizada ) {
		this.areaAutorizada = areaAutorizada;
	}

	public UcZonaAmortecimento getUcZonaAmortecimento() {
		return ucZonaAmortecimento;
	}

	public void setUcZonaAmortecimento( UcZonaAmortecimento ucZonaAmortecimento ) {
		this.ucZonaAmortecimento = ucZonaAmortecimento;
	}

	public String getLatPI() {
		return latPI;
	}

	public void setLatPI( String latPI ) {
		this.latPI = latPI;
	}

	public String getLongPI() {
		return longPI;
	}

	public void setLongPI( String longPI ) {
		this.longPI = longPI;
	}

	public String getLatPF() {
		return latPF;
	}

	public void setLatPF( String latPF ) {
		this.latPF = latPF;
	}

	public String getLongPF() {
		return longPF;
	}

	public void setLongPF( String longPF ) {
		this.longPF = longPF;
	}

	public String getDescricaoAtividade() {
		return descricaoAtividade;
	}

	public void setDescricaoAtividade( String descricaoAtividade ) {
		this.descricaoAtividade = descricaoAtividade;
	}

	public String getInformacaoComplementar() {
		return informacaoComplementar;
	}

	public void setInformacaoComplementar( String informacaoComplementar ) {
		this.informacaoComplementar = informacaoComplementar;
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

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkSupressaoVegetalFaixaServidao = [" + this.pkSupressaoVegetalFaixaServidao
				+ "], areaAutorizada = [" + this.areaAutorizada + "], UCZonaAmortecimento = ["
				+ this.ucZonaAmortecimento + "], LatPI = [" + this.latPI + "], LongPI = [" + this.longPI
				+ "], LatPF = [" + this.latPF + "], LongPF = [" + this.longPF + "], descricaoAtividade = ["
				+ this.descricaoAtividade + "], informacaoComplementar = [" + this.informacaoComplementar
				+ "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<SupressaoVegetalFaixaServidao> findAll() {
		String order[] = { "areaAutorizada" };
		return QueryUtil.findAll( SupressaoVegetalFaixaServidao.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe como um PageIterator.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<SupressaoVegetalFaixaServidao> findAll( Filter filter ) {
		return new PageIterator<SupressaoVegetalFaixaServidao>( SupressaoVegetalFaixaServidao.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return SupressaoVegetalFaixaServidao
	 */
	public static SupressaoVegetalFaixaServidao findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( SupressaoVegetalFaixaServidao.class, pk );
	}

	public static SupressaoVegetalFaixaServidao findByProcesso( Processo processo, EntityManager em ) {
		Map<String, Object> map = new Hashtable<String, Object>();
		map.put( "pkProcesso", processo.getPkProcesso() );
		return QueryUtil.getSingleResultFromNamedQuery( "findSupressaoVegetalFaixaServidaoByProcesso", map, em );
	}
	
	public List<SupressaoVegetalFaixaServidaoDestinoMaterial> getSupressaoVegetalFaixaServidaoDestinoMaterial() {
		return SupressaoVegetalFaixaServidaoDestinoMaterial.findAllBySupressaoVegetalFaixaServidao( this );
	}

	public Long getNumeroArt() {
		return numeroArt;
	}

	public void setNumeroArt(Long numeroArt) {
		this.numeroArt = numeroArt;
	}
}

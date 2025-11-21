/**
 * 
 */
package br.com.nexen.florestal.model;

import static javax.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * Classe de dados cartorários do imóvel
 * 
 * @author Daniel Pires Martins
 * @since 23/03/2011
 */
@Entity
@Table(name = "f_cartorioimovel")
@NamedQueries({ @NamedQuery(name = "findCartorioImovelBypkImovel", query = "Select ci From CartorioImovel ci Where ci.imovel.pkImovel = :pkImovel") })
public class CartorioImovel implements Serializable {

	private static final long serialVersionUID = 5778713196102907875L;

	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer pkCartorioImovel;

	/**
	 * @required=yes
	 * @size=20
	 * @displayType=select-one
	 * @mask=SELECTED
	 * @description=Informe o tipo do imóvel
	 * @comment=Código do tipo de imóvel
	 * 
	 * @pdOid 55a9d846-a7d9-42c8-892c-a2bc1d9c7938
	 */
	private int tipoCartorio;

	/** @pdOid a61bd72d-31e5-4c07-8300-e93fbace87b2 */
	public static final int CARTORIO_TITULO = 0;

	/** @pdOid dea65181-1c4b-4511-bce9-edbea9c7626b */
	public static final int CARTORIO_HIPOTECA = 1;

	/**
	 * @required=yes
	 * @size=6
	 * @maxlength=15
	 * @description=Informe o Livro da Escritura do imóvel
	 * @displayType=text
	 * @comment=Livro da Escritura do imóvel rural ou urbano
	 * 
	 * @pdOid a0cd929c-4c0c-49a1-ad2b-c0b3cad9eb4b
	 */
	private String livro;

	/**
	 * @required=yes
	 * @size=6
	 * @maxlength=15
	 * @description=Informe a folha do Livro da Escritura do imóvel
	 * @displayType=text
	 * @comment=Folha do livro da Escritura do imóvel rural ou urbano
	 * @pdOid ec9b7508-7997-42d8-81ed-e7cbd7ef7e24
	 */
	private String folha;

	/**
	 * @required=yes
	 * @size=50
	 * @maxlength=50
	 * @description=Informe o cartório da Escritura do imóvel
	 * @displayType=text
	 * @comment=Cartório da Escritura do imóvel rural ou urbano
	 * 
	 * @pdOid 9c8c233a-268e-4e4e-90f0-1df1a6a562c7
	 */
	private String cartorio;

	/**
	 * @required=yes
	 * @size=6
	 * @maxlength=25
	 * @description=Informe o número da Escritura do imóvel
	 * @displayType=text
	 * @comment=Número da Escritura do imóvel rural ou urbano
	 * 
	 * @pdOid 18cd815a-6649-4899-a6ea-ebd4468612e4
	 */
	private String numero;

	private Double areaTotalDocumentada;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Municipio.class)
	@JoinColumn(name = "fkMunicipio")
	private Municipio municipio;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Imovel.class)
	@JoinColumn(name = "fkImovel")
	private Imovel imovel;

	public Integer getPkCartorioImovel() {
		return pkCartorioImovel;
	}

	public void setPkCartorioImovel(Integer pkCartorioImovel) {
		this.pkCartorioImovel = pkCartorioImovel;
	}

	public int getTipoCartorio() {
		return tipoCartorio;
	}

	public void setTipoCartorio(int tipoCartorio) {
		this.tipoCartorio = tipoCartorio;
	}

	public String getLivro() {
		return livro;
	}

	public void setLivro(String livro) {
		this.livro = livro;
	}

	public String getFolha() {
		return folha;
	}

	public void setFolha(String folha) {
		this.folha = folha;
	}

	public String getCartorio() {
		return cartorio;
	}

	public void setCartorio(String cartorio) {
		this.cartorio = cartorio;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public int getCARTORIO_TITULO() {
		return CARTORIO_TITULO;
	}

	public int getCARTORIO_HIPOTECA() {
		return CARTORIO_HIPOTECA;
	}

	public Imovel getImovel() {
		return imovel;
	}

	public void setImovel(Imovel imovel) {
		this.imovel = imovel;
	}

	public Double getAreaTotalDocumentada() {
		return areaTotalDocumentada;
	}

	public void setAreaTotalDocumentada(Double areaTotalDocumentada) {
		this.areaTotalDocumentada = areaTotalDocumentada;
	}

	public Municipio getMunicipio() {
		return municipio;
	}

	public void setMunicipio(Municipio municipio) {
		this.municipio = municipio;
	}

	public static Iterator<CartorioImovel> findAll() {
		String order[] = { "pkImovel" };
		return QueryUtil.findAll(CartorioImovel.class, order).listIterator();
	}

	public static PageIterator<CartorioImovel> findAll(Filter filter) {
		return new PageIterator<CartorioImovel>(CartorioImovel.class, filter);
	}

	/**
	 * Classe para recuperar a chave primária
	 * 
	 * @param pkCartorioImovel
	 * @return CartorioImovel
	 */
	public static CartorioImovel findByPrimaryKey(Integer pkCartorioImovel) {
		return QueryUtil.find(CartorioImovel.class, pkCartorioImovel);
	}

	/**
	 * Método para recuperar a lista de cartórios pelo imóvel
	 * 
	 * @param pkImovel
	 * @return
	 */
	public static List<CartorioImovel> findByImovel(Integer pkImovel) {
		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("pkImovel", pkImovel);
		return QueryUtil.<CartorioImovel> getResultListFromNamedQuery(
				"findCartorioImovelBypkImovel", parametros);
	}
}
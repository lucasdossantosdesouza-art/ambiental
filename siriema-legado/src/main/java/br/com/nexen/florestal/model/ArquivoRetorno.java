/**
 * 
 */
package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.com.nexen.xfweb.util.QueryUtil;


@Entity
@Table(name = "f_arquivoRetorno")
@NamedQueries( {
		@NamedQuery(name = "findArquivRetornoByPkArquivoRetorno", query = "Select ar From ArquivoRetorno ar "
				+ " Where ar.pkArquivoRetorno = :pkArquivoRetorno"),
		@NamedQuery(name = "findAllArquivoRetorno", query = "Select ar From ArquivoRetorno ar"),
		@NamedQuery(name = "findByNumeroSequencialArquivo", query = "Select ar From ArquivoRetorno ar"
				+" Where ar.numeroSequencialArquivo = :numeroSequencialArquivo"),
		@NamedQuery(name = "findByTipoAndNumeroSequencialArquivo", query = "Select ar From ArquivoRetorno ar"
				+" Where ar.tipo = :tipo And ar.numeroSequencialArquivo = :numeroSequencialArquivo")
})
public class ArquivoRetorno implements Serializable {

	private static final long serialVersionUID = 8126524295155117879L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkArquivoRetorno;
   
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataGeracaoArquivo;
   
	private Integer numeroSequencialArquivo;
   
	private Integer totalRegistro;
   
	private Double valorTotalRegistro  = 0d;
	
	private String tipo;

	public ArquivoRetorno() {
	}
	
	public ArquivoRetorno(String tipo) {
		this.tipo = tipo;
	}
   
	/**
	 * Método para recuperar o objeto da classe ArquivoRetorno pela chave primaria
	 * @param pk
	 * @return retorna o objeto desta classe pela pk
	 */
	
	public static ArquivoRetorno findByPrimaryKey(Integer pk){
		return QueryUtil.find(ArquivoRetorno.class,pk);
	}
	
	public static ArquivoRetorno findByNumeroSequencialArquivo(Integer numeroSequencialArquivo) {
		HashMap<String, Object> param = new HashMap<String, Object>();
		param.put("numeroSequencialArquivo", numeroSequencialArquivo);
		return QueryUtil.<ArquivoRetorno> getSingleResultFromNamedQuery("findByNumeroSequencialArquivo", param);
	}
	
	public static ArquivoRetorno findByTipoAndNumeroSequencialArquivo(String tipo, Integer numeroSequencialArquivo) {
		HashMap<String, Object> param = new HashMap<String, Object>();
		param.put("tipo", tipo);
		param.put("numeroSequencialArquivo", numeroSequencialArquivo);
		return QueryUtil.<ArquivoRetorno> getSingleResultFromNamedQuery("findByTipoAndNumeroSequencialArquivo", param);
	}
	
	/**
	 * @return the pkArquivoRetorno
	 */
	public Integer getPkArquivoRetorno() {
		return pkArquivoRetorno;
	}

	/**
	 * @param pkArquivoRetorno the pkArquivoRetorno to set
	 */
	public void setPkArquivoRetorno(Integer pkArquivoRetorno) {
		this.pkArquivoRetorno = pkArquivoRetorno;
	}

	/**
	 * @return the dataGeracaoArquivo
	 */
	public java.util.Date getDataGeracaoArquivo() {
		return dataGeracaoArquivo;
	}

	/**
	 * @param dataGeracaoArquivo the dataGeracaoArquivo to set
	 */
	public void setDataGeracaoArquivo(java.util.Date dataGeracaoArquivo) {
		this.dataGeracaoArquivo = dataGeracaoArquivo;
	}

	/**
	 * @return the numeroSequencialArquivo
	 */
	public Integer getNumeroSequencialArquivo() {
		return numeroSequencialArquivo;
	}

	/**
	 * @param numeroSequencialArquivo the numeroSequencialArquivo to set
	 */
	public void setNumeroSequencialArquivo(Integer numeroSequencialArquivo) {
		this.numeroSequencialArquivo = numeroSequencialArquivo;
	}

	/**
	 * @return the totalRegistro
	 */
	public Integer getTotalRegistro() {
		return totalRegistro;
	}

	/**
	 * @param totalRegistro the totalRegistro to set
	 */
	public void setTotalRegistro(Integer totalRegistro) {
		this.totalRegistro = totalRegistro;
	}

	/**
	 * @return the valorTotalRegisto
	 */
	public Double getValorTotalRegistro() {
		return valorTotalRegistro;
	}

	/**
	 * @param valorTotalRegistro the valorTotalRegisto to set
	 */
	public void setValorTotalRegistro(Double valorTotalRegistro) {
		this.valorTotalRegistro = valorTotalRegistro;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	/**
	 *
	 */
	@Override
	public String toString() {
		return "ArquivoRetorno [pkArquivoRetorno=" + pkArquivoRetorno
				+ ", dataGeracaoArquivo=" + dataGeracaoArquivo
				+ ", numeroSequencialArquivo=" + numeroSequencialArquivo
				+ ", totalRegistro=" + totalRegistro + ", valorTotalRegistro="
				+ valorTotalRegistro + "]";
	}
	
	
}
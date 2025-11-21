package br.gov.ms.imasul.siriema.integracao.wrapper;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class SicarRetornoWrapper implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private Integer codigoResposta;
	
	private String codigoImovel;
	
	private String codigoImovelComMascara;
	
	private String urlReciboInscricao;
	
	private List<String> mensagensResposta = new ArrayList<String>();
	
	private Integer idtImovel;

	public Integer getCodigoResposta() {
		return codigoResposta;
	}

	public void setCodigoResposta(Integer codigoResposta) {
		this.codigoResposta = codigoResposta;
	}

	public String getCodigoImovel() {
		return codigoImovel;
	}

	public void setCodigoImovel(String codigoImovel) {
		this.codigoImovel = codigoImovel;
	}

	public String getCodigoImovelComMascara() {
		return codigoImovelComMascara;
	}

	public void setCodigoImovelComMascara(String codigoImovelComMascara) {
		this.codigoImovelComMascara = codigoImovelComMascara;
	}

	public String getUrlReciboInscricao() {
		return urlReciboInscricao;
	}

	public void setUrlReciboInscricao(String urlReciboInscricao) {
		this.urlReciboInscricao = urlReciboInscricao;
	}

	public List<String> getMensagensResposta() {
		return mensagensResposta;
	}

	public void setMensagensResposta(List<String> mensagensResposta) {
		this.mensagensResposta = mensagensResposta;
	}

	public Integer getIdtImovel() {
		return idtImovel;
	}

	public void setIdtImovel(Integer idtImovel) {
		this.idtImovel = idtImovel;
	}

	@Override
	public String toString() {
		return "SicarRetornoWrapper [codigoResposta=" + codigoResposta
				+ ", codigoImovel=" + codigoImovel
				+ ", codigoImovelComMascara=" + codigoImovelComMascara
				+ ", urlReciboInscricao=" + urlReciboInscricao
				+ ", mensagensResposta=" + mensagensResposta + ", idtImovel="
				+ idtImovel + "]";
	}
}

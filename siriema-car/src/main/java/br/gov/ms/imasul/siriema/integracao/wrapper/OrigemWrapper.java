package br.gov.ms.imasul.siriema.integracao.wrapper;

import java.io.Serializable;

import br.gov.ms.imasul.siriema.integracao.wrapper.enums.SituacaoCarEnum;

public class OrigemWrapper implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public OrigemWrapper(String codigoProtocolo, String dataProtocolo, SituacaoCarEnum status) {
		this.codigoProtocolo = codigoProtocolo;
		this.dataProtocolo = dataProtocolo;
		this.status = status;
	}

	private final String tipo = "EST";
	
	private String codigoProtocolo;
	
	private String dataProtocolo;
	
	private SituacaoCarEnum status;

	public String getCodigoProtocolo() {
		return codigoProtocolo;
	}

	public void setCodigoProtocolo(String codigoProtocolo) {
		this.codigoProtocolo = codigoProtocolo;
	}

	public String getDataProtocolo() {
		return dataProtocolo;
	}

	public void setDataProtocolo(String dataProtocolo) {
		this.dataProtocolo = dataProtocolo;
	}

	public SituacaoCarEnum getStatus() {
		return status;
	}

	public void setStatus(SituacaoCarEnum status) {
		this.status = status;
	}

	public String getTipo() {
		return tipo;
	}
	
	
}

package br.gov.ms.imasul.siriema.integracao.wrapper;

import java.io.Serializable;
import java.util.List;

public class ReservaLegalWrapper implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public ReservaLegalWrapper(String resposta, List<DadoReservaWrapper> dadosReserva) {
		super();
		this.resposta = resposta;
		this.dadosReserva = dadosReserva;
	}

	private String resposta;
	
	private List<DadoReservaWrapper> dadosReserva;

	public String getResposta() {
		return resposta;
	}

	public void setResposta(String resposta) {
		this.resposta = resposta;
	}

	public List<DadoReservaWrapper> getDadosReserva() {
		return dadosReserva;
	}

	public void setDadosReserva(List<DadoReservaWrapper> dadosReserva) {
		this.dadosReserva = dadosReserva;
	}
}

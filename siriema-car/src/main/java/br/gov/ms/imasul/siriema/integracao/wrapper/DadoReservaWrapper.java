package br.gov.ms.imasul.siriema.integracao.wrapper;

import java.io.Serializable;

public class DadoReservaWrapper implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public DadoReservaWrapper(String numero, String data, String area,
			String reservaDentroImovel, String numeroCAR) {
		super();
		this.numero = numero;
		this.data = data;
		this.area = area;
		this.reservaDentroImovel = reservaDentroImovel;
		this.numeroCAR = numeroCAR;
	}

	private String numero;

	private String data;
	
	private String area;
	
	private String reservaDentroImovel;
	
	private String numeroCAR;

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}

	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}

	public String getReservaDentroImovel() {
		return reservaDentroImovel;
	}

	public void setReservaDentroImovel(String reservaDentroImovel) {
		this.reservaDentroImovel = reservaDentroImovel;
	}

	public String getNumeroCAR() {
		return numeroCAR;
	}

	public void setNumeroCAR(String numeroCAR) {
		this.numeroCAR = numeroCAR;
	}
}

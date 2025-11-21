package br.gov.ms.imasul.siriema.dto.request.blockchain;


public class PradeCarRequestDTO {

	private Integer id;

	/**
	 * Documento que comprove o PRADE.
	 */
	private String documento;
		
	/**
	 * Indentifica se o projeto PRADA é para APP.
	 */
	private Boolean app;
		
	/**
	 * Indentifica se o projeto PRADA é para Reserva Legal.
	 */
	private Boolean reservaLegal;
		
	/**
	 * 
	 */
	public String getDocumento() {
		return this.documento;
	}

	/**
	 * 
	 */
	public void setDocumento(String documento) {
		this.documento = documento;
	}
		
	/**
	 * 
	 */
	public Boolean getApp() {
		return this.app;
	}

	/**
	 * 
	 */
	public void setApp(Boolean app) {
		this.app = app;
	}
		
	/**
	 * 
	 */
	public Boolean getReservaLegal() {
		return this.reservaLegal;
	}

	/**
	 * 
	 */
	public void setReservaLegal(Boolean reservaLegal) {
		this.reservaLegal = reservaLegal;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}
}
		
package br.gov.ms.imasul.siriema.dto.request.blockchain;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import br.gov.ms.imasul.siriema.domain.TipoDocumentoReservaLegal;

public class ProcessoReservaLegalAndamentoCARRequestDTO {

	private Integer id;

	/**
	 * Número do processo de reserva legal Aprovada que se encontra em andamento no imasul 00000/AAAA. Ex: 00113/2012.
	 */
	private String numero;
		
	/**
	 * Tipo do processo de Reserva legal
	 */
	@Enumerated(EnumType.ORDINAL)
	private TipoDocumentoReservaLegal tipoProcesso;
				
	/**
	 * 
	 */
	public String getNumero() {
		return this.numero;
	}

	/**
	 * 
	 */
	public void setNumero(String numero) {
		this.numero = numero;
	}
		
	/**
	 * 
	 */
	public TipoDocumentoReservaLegal getTipoProcesso() {
		return this.tipoProcesso;
	}

	/**
	 * 
	 */
	public void setTipoProcesso(TipoDocumentoReservaLegal tipoProcesso) {
		this.tipoProcesso = tipoProcesso;
	}



	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}
}
		
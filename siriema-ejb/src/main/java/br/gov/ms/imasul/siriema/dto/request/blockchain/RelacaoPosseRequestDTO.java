package br.gov.ms.imasul.siriema.dto.request.blockchain;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import br.gov.ms.imasul.siriema.domain.TipoRelacaoPosse;

public class RelacaoPosseRequestDTO {

	private Integer id;

	/**
	 * Nome da Relação de Posse.
	 */
	private String nome;
	
	/**
	 * Identifica  o Tipo de Relação de Posse.
	 */
	@Enumerated(EnumType.ORDINAL)
	private TipoRelacaoPosse tipo;
	
	/**
	 *  Modelo de Documento para o Tipo de Documento
	 */
	private DocumentoRequestDTO modeloDocumento;

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public TipoRelacaoPosse getTipo() {
		return this.tipo;
	}

	public void setTipo(TipoRelacaoPosse tipo) {
		this.tipo = tipo;
	}


	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public DocumentoRequestDTO getModeloDocumento() {
		return modeloDocumento;
	}

	public void setModeloDocumento(DocumentoRequestDTO modeloDocumento) {
		this.modeloDocumento = modeloDocumento;
	}
}

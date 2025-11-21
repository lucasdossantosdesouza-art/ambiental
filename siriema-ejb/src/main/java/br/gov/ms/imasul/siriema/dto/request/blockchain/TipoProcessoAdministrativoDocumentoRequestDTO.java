package br.gov.ms.imasul.siriema.dto.request.blockchain;

public class TipoProcessoAdministrativoDocumentoRequestDTO {

	/**
	 * Identifica se o Documento é obrigatório
	 */
	private Boolean obrigatorio;

	private Integer id;
		
	/**
	 * Entidade que representa os Documentos associados a um Tipo de Empreendimento em um Tipo de Processo.
	 */
	private DocumentoRequestDTO documento;
				
	/**
	 * Entidade que representa os tipos de processos.
	 */
	private TipoProcessoAdministrativoRequestDTO tipoProcessoAdministrativo;


	public Boolean getObrigatorio() {
		return obrigatorio;
	}

	public void setObrigatorio(Boolean obrigatorio) {
		this.obrigatorio = obrigatorio;
	}

	public DocumentoRequestDTO getDocumento() {
		return documento;
	}

	public void setDocumento(DocumentoRequestDTO documento) {
		this.documento = documento;
	}

	public TipoProcessoAdministrativoRequestDTO getTipoProcessoAdministrativo() {
		return tipoProcessoAdministrativo;
	}

	public void setTipoProcessoAdministrativo(TipoProcessoAdministrativoRequestDTO tipoProcessoAdministrativo) {
		this.tipoProcessoAdministrativo = tipoProcessoAdministrativo;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}
}
		
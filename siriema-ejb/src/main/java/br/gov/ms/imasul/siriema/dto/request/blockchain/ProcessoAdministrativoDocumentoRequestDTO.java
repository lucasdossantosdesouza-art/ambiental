package br.gov.ms.imasul.siriema.dto.request.blockchain;

import br.gov.ms.imasul.siriema.domain.SituacaoProcessoAdministrativoDocumento;
import br.gov.ms.imasul.siriema.domain.TipoDocumentoComplementar;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.util.Date;

@JsonIdentityInfo(
		generator = ObjectIdGenerators.PropertyGenerator.class,
		property = "id")
public class ProcessoAdministrativoDocumentoRequestDTO {

	private Long id;

	private String hashBlockchain;

	private String arquivo;

	private String descricao;

	private Boolean obrigatorio;

	private Boolean anexoAnalise;

	private Boolean anexoClonado;

	private Boolean anexoOriginalAlterado;

	private Date dataAnalise;

	private Date dataEnvio;

	private DocumentoRequestDTO documento;

	private ProcessoAdministrativoRequestDTO processoAdministrativo;

	@Enumerated(EnumType.ORDINAL)
	private SituacaoProcessoAdministrativoDocumento situacao;

	@Enumerated(EnumType.ORDINAL)
	private TipoDocumentoComplementar tipoDocumentoComplementar;

	private PessoaFisicaRequestDTO tecnicoResponsavelAnalise;

	private PessoaRequestDTO pessoa;


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getHashBlockchain() {
		return hashBlockchain;
	}

	public void setHashBlockchain(String hashBlockchain) {
		this.hashBlockchain = hashBlockchain;
	}

	public String getArquivo() {
		return arquivo;
	}

	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Boolean getObrigatorio() {
		return obrigatorio;
	}

	public void setObrigatorio(Boolean obrigatorio) {
		this.obrigatorio = obrigatorio;
	}

	public Boolean getAnexoAnalise() {
		return anexoAnalise;
	}

	public void setAnexoAnalise(Boolean anexoAnalise) {
		this.anexoAnalise = anexoAnalise;
	}

	public Boolean getAnexoClonado() {
		return anexoClonado;
	}

	public void setAnexoClonado(Boolean anexoClonado) {
		this.anexoClonado = anexoClonado;
	}

	public Boolean getAnexoOriginalAlterado() {
		return anexoOriginalAlterado;
	}

	public void setAnexoOriginalAlterado(Boolean anexoOriginalAlterado) {
		this.anexoOriginalAlterado = anexoOriginalAlterado;
	}

	public Date getDataAnalise() {
		return dataAnalise;
	}

	public void setDataAnalise(Date dataAnalise) {
		this.dataAnalise = dataAnalise;
	}

	public Date getDataEnvio() {
		return dataEnvio;
	}

	public void setDataEnvio(Date dataEnvio) {
		this.dataEnvio = dataEnvio;
	}

	public DocumentoRequestDTO getDocumento() {
		return documento;
	}

	public void setDocumento(DocumentoRequestDTO documento) {
		this.documento = documento;
	}

	public SituacaoProcessoAdministrativoDocumento getSituacao() {
		return situacao;
	}

	public void setSituacao(SituacaoProcessoAdministrativoDocumento situacao) {
		this.situacao = situacao;
	}

	public TipoDocumentoComplementar getTipoDocumentoComplementar() {
		return tipoDocumentoComplementar;
	}

	public void setTipoDocumentoComplementar(TipoDocumentoComplementar tipoDocumentoComplementar) {
		this.tipoDocumentoComplementar = tipoDocumentoComplementar;
	}

	public PessoaRequestDTO getPessoa() {
		return pessoa;
	}

	public void setPessoa(PessoaRequestDTO pessoa) {
		this.pessoa = pessoa;
	}

	public PessoaFisicaRequestDTO getTecnicoResponsavelAnalise() {
		return tecnicoResponsavelAnalise;
	}

	public void setTecnicoResponsavelAnalise(PessoaFisicaRequestDTO tecnicoResponsavelAnalise) {
		this.tecnicoResponsavelAnalise = tecnicoResponsavelAnalise;
	}

	public ProcessoAdministrativoRequestDTO getProcessoAdministrativo() {
		return processoAdministrativo;
	}

	public void setProcessoAdministrativo(ProcessoAdministrativoRequestDTO processoAdministrativo) {
		this.processoAdministrativo = processoAdministrativo;
	}
}
		
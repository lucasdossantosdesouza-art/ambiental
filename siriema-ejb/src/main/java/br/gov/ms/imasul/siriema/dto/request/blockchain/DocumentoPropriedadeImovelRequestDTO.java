package br.gov.ms.imasul.siriema.dto.request.blockchain;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.*;

import br.gov.ms.imasul.siriema.entity.DocumentoPropriedadePessoa;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.entity.Orgao;
import br.gov.ms.imasul.siriema.entity.RelacaoPosse;
import org.apache.commons.lang.builder.HashCodeBuilder;

import br.gov.ms.imasul.siriema.domain.TipoCartorio;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.diff.DiffAsValueObject;
import br.gov.ms.sgi.crud.entity.BaseEntity;

public class DocumentoPropriedadeImovelRequestDTO {

	private Integer id;

	private String arquivo;

	@Temporal(TemporalType.TIMESTAMP)
	private Date data;

	private String nomeCartorio;

	private String matriculaCartorio;

	private String livroCartorio;

	private String folhaCartorio;

	private String numeroCCIR;

	private String nirf;

	private Double areaTotal;

	private Boolean perimetroCertificado;

	private String numeroCertificacao;

	private MunicipioRequestDTO municipioCartorio;

	private OrgaoRequestDTO orgao;

	@Enumerated(EnumType.ORDINAL)
	private TipoCartorio tipoCartorio;

	private List<DocumentoPropriedadePessoaRequestDTO> documentoPropriedadePessoas = new ArrayList<DocumentoPropriedadePessoaRequestDTO>();

	private RelacaoPosseRequestDTO relacaoPosse;


	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getArquivo() {
		return arquivo;
	}

	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
	}

	public Date getData() {
		return data;
	}

	public void setData(Date data) {
		this.data = data;
	}

	public String getNomeCartorio() {
		return nomeCartorio;
	}

	public void setNomeCartorio(String nomeCartorio) {
		this.nomeCartorio = nomeCartorio;
	}

	public String getMatriculaCartorio() {
		return matriculaCartorio;
	}

	public void setMatriculaCartorio(String matriculaCartorio) {
		this.matriculaCartorio = matriculaCartorio;
	}

	public String getLivroCartorio() {
		return livroCartorio;
	}

	public void setLivroCartorio(String livroCartorio) {
		this.livroCartorio = livroCartorio;
	}

	public String getFolhaCartorio() {
		return folhaCartorio;
	}

	public void setFolhaCartorio(String folhaCartorio) {
		this.folhaCartorio = folhaCartorio;
	}

	public String getNumeroCCIR() {
		return numeroCCIR;
	}

	public void setNumeroCCIR(String numeroCCIR) {
		this.numeroCCIR = numeroCCIR;
	}

	public String getNirf() {
		return nirf;
	}

	public void setNirf(String nirf) {
		this.nirf = nirf;
	}

	public Double getAreaTotal() {
		return areaTotal;
	}

	public void setAreaTotal(Double areaTotal) {
		this.areaTotal = areaTotal;
	}

	public Boolean getPerimetroCertificado() {
		return perimetroCertificado;
	}

	public void setPerimetroCertificado(Boolean perimetroCertificado) {
		this.perimetroCertificado = perimetroCertificado;
	}

	public String getNumeroCertificacao() {
		return numeroCertificacao;
	}

	public void setNumeroCertificacao(String numeroCertificacao) {
		this.numeroCertificacao = numeroCertificacao;
	}

	public MunicipioRequestDTO getMunicipioCartorio() {
		return municipioCartorio;
	}

	public void setMunicipioCartorio(MunicipioRequestDTO municipioCartorio) {
		this.municipioCartorio = municipioCartorio;
	}

	public OrgaoRequestDTO getOrgao() {
		return orgao;
	}

	public void setOrgao(OrgaoRequestDTO orgao) {
		this.orgao = orgao;
	}

	public TipoCartorio getTipoCartorio() {
		return tipoCartorio;
	}

	public void setTipoCartorio(TipoCartorio tipoCartorio) {
		this.tipoCartorio = tipoCartorio;
	}

	public List<DocumentoPropriedadePessoaRequestDTO> getDocumentoPropriedadePessoas() {
		return documentoPropriedadePessoas;
	}

	public void setDocumentoPropriedadePessoas(List<DocumentoPropriedadePessoaRequestDTO> documentoPropriedadePessoas) {
		this.documentoPropriedadePessoas = documentoPropriedadePessoas;
	}

	public RelacaoPosseRequestDTO getRelacaoPosse() {
		return relacaoPosse;
	}

	public void setRelacaoPosse(RelacaoPosseRequestDTO relacaoPosse) {
		this.relacaoPosse = relacaoPosse;
	}
}
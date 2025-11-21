package br.gov.ms.imasul.siriema.dto.request.blockchain;

import br.gov.ms.imasul.siriema.domain.EtapaAnaliseTecnicaOutorga;
import br.gov.ms.imasul.siriema.domain.SituacaoAnaliseTecnicaOutorga;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.util.Date;

public class AnaliseTecnicaOutorgaRequestDTO {

	private Integer id;


	private String hashBlockchain;

	private Boolean concluida;
		
	private Date dataConclusao;

	/**
	 * Etapa da analise técnica de outorga
	 */
	@Enumerated(EnumType.ORDINAL)
	private EtapaAnaliseTecnicaOutorga etapa;

	/**
	 * Analise Tecnica de outorga
	 */
	private ProcessoOutorgaRequestDTO outorga;

	/**
	 * 
	 */
	@Enumerated(EnumType.ORDINAL)
	private SituacaoAnaliseTecnicaOutorga situacao;

	/**
	 * 
	 */
	private PessoaRequestDTO tecnicoResponsavel;



	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getHashBlockchain() {
		return hashBlockchain;
	}

	public void setHashBlockchain(String hashBlockchain) {
		this.hashBlockchain = hashBlockchain;
	}

	public Boolean getConcluida() {
		return concluida;
	}

	public void setConcluida(Boolean concluida) {
		this.concluida = concluida;
	}

	public Date getDataConclusao() {
		return dataConclusao;
	}

	public void setDataConclusao(Date dataConclusao) {
		this.dataConclusao = dataConclusao;
	}

	public EtapaAnaliseTecnicaOutorga getEtapa() {
		return etapa;
	}

	public void setEtapa(EtapaAnaliseTecnicaOutorga etapa) {
		this.etapa = etapa;
	}

	public SituacaoAnaliseTecnicaOutorga getSituacao() {
		return situacao;
	}

	public void setSituacao(SituacaoAnaliseTecnicaOutorga situacao) {
		this.situacao = situacao;
	}

	public PessoaRequestDTO getTecnicoResponsavel() {
		return tecnicoResponsavel;
	}

	public void setTecnicoResponsavel(PessoaRequestDTO tecnicoResponsavel) {
		this.tecnicoResponsavel = tecnicoResponsavel;
	}

	public ProcessoOutorgaRequestDTO getOutorga() {
		return outorga;
	}

	public void setOutorga(ProcessoOutorgaRequestDTO outorga) {
		this.outorga = outorga;
	}


}
		
package br.gov.ms.imasul.siriema.dto.request.blockchain;

import br.gov.ms.imasul.siriema.domain.EtapaAnaliseTecnicaCAR;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;

public class AnaliseTecnicaCARRequestDTO {

	private Integer id;

	/**
	 * Define se uma etapa já foi ou não conclída.
	 */
	private Boolean concluida;
		
	/**
	 * Analise técnica do car
	 */
	private CARRequestDTO car;
				
	/**
	 * Etapa em que está sendo realizada a analise
	 */
	@Enumerated(EnumType.ORDINAL)
	private EtapaAnaliseTecnicaCAR etapa;
	
	private Date dataConclusao;
	
	public PessoaRequestDTO tecnicoConclusao;

	private List<PendenciaAnaliseTecnicaRequestDTO> pendenciaAnaliseTecnicas = new ArrayList<PendenciaAnaliseTecnicaRequestDTO>();

	public Boolean getConcluida() {
		return concluida;
	}

	public void setConcluida(Boolean concluida) {
		this.concluida = concluida;
	}

	public CARRequestDTO getCar() {
		return car;
	}

	public void setCar(CARRequestDTO car) {
		this.car = car;
	}

	public EtapaAnaliseTecnicaCAR getEtapa() {
		return etapa;
	}

	public void setEtapa(EtapaAnaliseTecnicaCAR etapa) {
		this.etapa = etapa;
	}

	public Date getDataConclusao() {
		return dataConclusao;
	}

	public void setDataConclusao(Date dataConclusao) {
		this.dataConclusao = dataConclusao;
	}

	public PessoaRequestDTO getTecnicoConclusao() {
		return tecnicoConclusao;
	}

	public void setTecnicoConclusao(PessoaRequestDTO tecnicoConclusao) {
		this.tecnicoConclusao = tecnicoConclusao;
	}

	public List<PendenciaAnaliseTecnicaRequestDTO> getPendenciaAnaliseTecnicas() {
		return pendenciaAnaliseTecnicas;
	}

	public void setPendenciaAnaliseTecnicas(List<PendenciaAnaliseTecnicaRequestDTO> pendenciaAnaliseTecnicas) {
		this.pendenciaAnaliseTecnicas = pendenciaAnaliseTecnicas;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}
}
		
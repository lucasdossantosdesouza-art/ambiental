package br.gov.ms.imasul.siriema.dto.request.blockchain;

import java.util.Date;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.imasul.siriema.entity.Caminho;
import br.gov.ms.sgi.crud.entity.BaseEntity;

public class CaminhoRequestDTO {

	private Integer id;

	/**
	 * Comentário do caminho..
	 */
	private String comentario;

	/**
	 * Host do caminho..
	 */
	private String host;

	/**
	 * Data de entrada na etapa..
	 */
	@Temporal( TemporalType.TIMESTAMP )
	private Date dataEntrada;

	/**
	 * Data de saída da etapa..
	 */
	@Temporal( TemporalType.TIMESTAMP )
	private Date dataSaida;

	/**
	 * Data de retenção..
	 */
	@Temporal( TemporalType.TIMESTAMP )
	private Date dataRetencao;

	/**
	 * Publico - Define a Visualidade do Caminho 0 - Não (Não Visualizar o
	 * Caminho) 1 - Sim (Visualizar o Caminho)
	 */
	private Integer publico;

	private PessoaFisicaRequestDTO tecnico;


	private EtapaRequestDTO etapa;

	/**
	 * Define o objeto de referencia.
	 */
	private CentroInformacaoRequestDTO centroInformacao;

	/**
	 * Status do Caminho (Encaminhamento de Processo)
	 */
	@Enumerated( EnumType.ORDINAL )
	private Caminho.StatusEncaminhamento statusEncaminhamento = Caminho.StatusEncaminhamento.PENDENTE;

	/**
	 * Parecer/Comentário de Recusa de um Encaminhamento que não foi Aceito.
	 */
	private String parecerRecusa;


	public String getComentario() {
		return comentario;
	}

	public void setComentario(String comentario) {
		this.comentario = comentario;
	}

	public String getHost() {
		return host;
	}

	public void setHost(String host) {
		this.host = host;
	}

	public Date getDataEntrada() {
		return dataEntrada;
	}

	public void setDataEntrada(Date dataEntrada) {
		this.dataEntrada = dataEntrada;
	}

	public Date getDataSaida() {
		return dataSaida;
	}

	public void setDataSaida(Date dataSaida) {
		this.dataSaida = dataSaida;
	}

	public Date getDataRetencao() {
		return dataRetencao;
	}

	public void setDataRetencao(Date dataRetencao) {
		this.dataRetencao = dataRetencao;
	}

	public Integer getPublico() {
		return publico;
	}

	public void setPublico(Integer publico) {
		this.publico = publico;
	}

	public PessoaFisicaRequestDTO getTecnico() {
		return tecnico;
	}

	public void setTecnico(PessoaFisicaRequestDTO tecnico) {
		this.tecnico = tecnico;
	}

	public EtapaRequestDTO getEtapa() {
		return etapa;
	}

	public void setEtapa(EtapaRequestDTO etapa) {
		this.etapa = etapa;
	}

	public CentroInformacaoRequestDTO getCentroInformacao() {
		return centroInformacao;
	}

	public void setCentroInformacao(CentroInformacaoRequestDTO centroInformacao) {
		this.centroInformacao = centroInformacao;
	}

	public Caminho.StatusEncaminhamento getStatusEncaminhamento() {
		return statusEncaminhamento;
	}

	public void setStatusEncaminhamento(Caminho.StatusEncaminhamento statusEncaminhamento) {
		this.statusEncaminhamento = statusEncaminhamento;
	}

	public String getParecerRecusa() {
		return parecerRecusa;
	}

	public void setParecerRecusa(String parecerRecusa) {
		this.parecerRecusa = parecerRecusa;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}
}

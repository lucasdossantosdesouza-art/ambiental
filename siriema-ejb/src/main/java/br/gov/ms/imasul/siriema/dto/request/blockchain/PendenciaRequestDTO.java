package br.gov.ms.imasul.siriema.dto.request.blockchain;

import java.util.Date;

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

import br.gov.ms.imasul.siriema.domain.SituacaoPendencia;
import br.gov.ms.sgi.crud.entity.BaseEntity;

public class PendenciaRequestDTO {

	/**
	 * 
	 */
	private Integer id;

	/**
	 * Data de Criação da Pendência armazenada automaticamente pelo sistema.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCriacao;

	/**
	 * Descrição da Pendência.
	 */
	private String descricao;

	/**
	 * Título da Pendência.
	 */
	private String titulo;

	/**
	 * Declaração de Uso na qual a Pendência está se referindo.&#xD;&#xA;
	 */
	private DeclaracaoUsoRequestDTO declaracaoUso;
		
	/**
	 * Situação da Pendência.
	 */
	private SituacaoPendencia situacao;
		
	/**
	 * Técnico responsável pela última ação realizada na Pendência.
	 */
	private PessoaFisicaRequestDTO tecnicoAtualizacao;


	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Date getDataCriacao() {
		return dataCriacao;
	}

	public void setDataCriacao(Date dataCriacao) {
		this.dataCriacao = dataCriacao;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public DeclaracaoUsoRequestDTO getDeclaracaoUso() {
		return declaracaoUso;
	}

	public void setDeclaracaoUso(DeclaracaoUsoRequestDTO declaracaoUso) {
		this.declaracaoUso = declaracaoUso;
	}

	public SituacaoPendencia getSituacao() {
		return situacao;
	}

	public void setSituacao(SituacaoPendencia situacao) {
		this.situacao = situacao;
	}

	public PessoaFisicaRequestDTO getTecnicoAtualizacao() {
		return tecnicoAtualizacao;
	}

	public void setTecnicoAtualizacao(PessoaFisicaRequestDTO tecnicoAtualizacao) {
		this.tecnicoAtualizacao = tecnicoAtualizacao;
	}
}
	
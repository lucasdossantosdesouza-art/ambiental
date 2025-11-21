package br.gov.ms.imasul.siriema.dto.request.blockchain;

import java.util.Date;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import br.gov.ms.imasul.siriema.domain.TipoParecer;

public class ParecerProcessoAdministrativoRequestDTO {

	/**
	 * Data do parecer.
	 */
	private Date data;
		
	/**
	 * Arquivo do parecer.
	 */
	private String arquivo;
		
	/**
	 * Texto do parecer.
	 */
	private String observacao;
		
	/**
	 * Identifica se o Parecer esta ativo ou não
	 */
	private Boolean ativo;
	
	/**
	 * Parecer é público ou não?
	 */
	private Boolean publico;
		
	/**
	 * Pessoa responsável pelo parecer do processo
	 */
	private PessoaRequestDTO pessoa;

	/**
	 * Tipo do parecer do Processo Administrativo
	 */
	@Enumerated(EnumType.ORDINAL)
	private TipoParecer tipo;


	public Date getData() {
		return data;
	}

	public void setData(Date data) {
		this.data = data;
	}

	public String getArquivo() {
		return arquivo;
	}

	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
	}

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	public Boolean getAtivo() {
		return ativo;
	}

	public void setAtivo(Boolean ativo) {
		this.ativo = ativo;
	}

	public Boolean getPublico() {
		return publico;
	}

	public void setPublico(Boolean publico) {
		this.publico = publico;
	}

	public PessoaRequestDTO getPessoa() {
		return pessoa;
	}

	public void setPessoa(PessoaRequestDTO pessoa) {
		this.pessoa = pessoa;
	}

	public TipoParecer getTipo() {
		return tipo;
	}

	public void setTipo(TipoParecer tipo) {
		this.tipo = tipo;
	}
}
		
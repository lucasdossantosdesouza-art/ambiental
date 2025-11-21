package br.gov.ms.imasul.siriema.dto.request.blockchain;

import java.util.ArrayList;
import java.util.List;
import javax.persistence.*;
import br.gov.ms.imasul.siriema.entity.Fluxo;
import br.gov.ms.imasul.siriema.domain.CategoriaProcessoAdministrativo;

public class TipoProcessoAdministrativoRequestDTO {

	/**
	 * Nome do tipo de processo.
	 */
	private String nome;
	
	/**
	 * Descrição do tipo de processo Administrativo.
	 */
	private String descricao;
		
	/**
	 * Sigla do tipo de processo.
	 */
	private String sigla;
	
	/**
	 * Prazo de Recebimento do Email de Confirmação.
	 */
	private Integer prazoConfirmacaoEmail;
	
	/**
	 * Prazo para o cumprimento da pendência.
	 */
	private Integer prazo;
	
	/**
	 * Limite para criação de Ofícios de Pendência
	 */
	private Integer limiteOficio;
	
	/**
	 * Categoria do Tipo de Processo
	 */
	@Enumerated(EnumType.ORDINAL)
	private CategoriaProcessoAdministrativo categoria;
				
	/**
	 * Centro Informação do Tipo de Processo
	 */
	private CentroInformacaoRequestDTO centroInformacaoInicial;
				
	/**
	 * Fluxo que irá tramitar o processo Administrativo
	 */
	private FluxoRequestDTO fluxo;
	
	/**
	 * Entidade que representa Documentos exigidos por um Tipo de Processo Administrativo
	 */
	private List<TipoProcessoAdministrativoDocumentoRequestDTO> tipoProcessoAdministrativoDocumentos = new ArrayList<TipoProcessoAdministrativoDocumentoRequestDTO>();

	/**
	 *
	 */
	private boolean ativo;


	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public String getSigla() {
		return sigla;
	}

	public void setSigla(String sigla) {
		this.sigla = sigla;
	}

	public Integer getPrazoConfirmacaoEmail() {
		return prazoConfirmacaoEmail;
	}

	public void setPrazoConfirmacaoEmail(Integer prazoConfirmacaoEmail) {
		this.prazoConfirmacaoEmail = prazoConfirmacaoEmail;
	}

	public Integer getPrazo() {
		return prazo;
	}

	public void setPrazo(Integer prazo) {
		this.prazo = prazo;
	}

	public Integer getLimiteOficio() {
		return limiteOficio;
	}

	public void setLimiteOficio(Integer limiteOficio) {
		this.limiteOficio = limiteOficio;
	}

	public CategoriaProcessoAdministrativo getCategoria() {
		return categoria;
	}

	public void setCategoria(CategoriaProcessoAdministrativo categoria) {
		this.categoria = categoria;
	}

	public CentroInformacaoRequestDTO getCentroInformacaoInicial() {
		return centroInformacaoInicial;
	}

	public void setCentroInformacaoInicial(CentroInformacaoRequestDTO centroInformacaoInicial) {
		this.centroInformacaoInicial = centroInformacaoInicial;
	}

	public FluxoRequestDTO getFluxo() {
		return fluxo;
	}

	public void setFluxo(FluxoRequestDTO fluxo) {
		this.fluxo = fluxo;
	}

	public List<TipoProcessoAdministrativoDocumentoRequestDTO> getTipoProcessoAdministrativoDocumentos() {
		return tipoProcessoAdministrativoDocumentos;
	}

	public void setTipoProcessoAdministrativoDocumentos(List<TipoProcessoAdministrativoDocumentoRequestDTO> tipoProcessoAdministrativoDocumentos) {
		this.tipoProcessoAdministrativoDocumentos = tipoProcessoAdministrativoDocumentos;
	}

	public boolean isAtivo() {
		return ativo;
	}

	public void setAtivo(boolean ativo) {
		this.ativo = ativo;
	}
}
		
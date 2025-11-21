package br.gov.ms.imasul.siriema.dto.request.blockchain;

import java.util.ArrayList;
import java.util.List;

public class FluxoRequestDTO {

	/**
	 * Nome do Class.
	 */
	private String nome;

	/**
	 * Valido..
	 */
	private Integer valido;

	/**
	 * Caminhdo do ícone.
	 */
	private String icone;

	/**
	 * Ativo..
	 */
	private Integer ativo;

	/**
	 * DEscrição do fluxo.
	 */
	private String descricao;

	/**
	 * .
	 */
	public static final int SIM = 1;

	public static final int NAO = 0;

	/**
	 * Define o objeto de referencia.
	 */
	private TipoProcessoRequestDTO tipoProcesso;


	/**
	 * Entidade que representa as Etapas do Processo Administrativo durante sua Tramitação.
	 */
	private List<EtapaRequestDTO> etapas = new ArrayList<EtapaRequestDTO>();


	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Integer getValido() {
		return valido;
	}

	public void setValido(Integer valido) {
		this.valido = valido;
	}

	public String getIcone() {
		return icone;
	}

	public void setIcone(String icone) {
		this.icone = icone;
	}

	public Integer getAtivo() {
		return ativo;
	}

	public void setAtivo(Integer ativo) {
		this.ativo = ativo;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public static int getSIM() {
		return SIM;
	}

	public static int getNAO() {
		return NAO;
	}

	public TipoProcessoRequestDTO getTipoProcesso() {
		return tipoProcesso;
	}

	public void setTipoProcesso(TipoProcessoRequestDTO tipoProcesso) {
		this.tipoProcesso = tipoProcesso;
	}

	public List<EtapaRequestDTO> getEtapas() {
		return etapas;
	}

	public void setEtapas(List<EtapaRequestDTO> etapas) {
		this.etapas = etapas;
	}
}

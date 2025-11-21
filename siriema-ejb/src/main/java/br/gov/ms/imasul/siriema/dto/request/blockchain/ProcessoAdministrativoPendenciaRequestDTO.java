package br.gov.ms.imasul.siriema.dto.request.blockchain;

import java.util.Date;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import br.gov.ms.imasul.siriema.domain.SituacaoPendencia;
import br.gov.ms.imasul.siriema.domain.TipoPendenciaProcessoAdministrativo;

public class ProcessoAdministrativoPendenciaRequestDTO {

	private String titulo;
		
	private Date dataCriacao;
	
	private Date dataRecebimentoAR;
	
	private Date dataFinalizacao;
		
	private String descricao;
	
	private String numeroObjeto;
	
	private Integer ordem;
	
	private Integer prazo;
	
	private String arquivo;
		
	private ProcessoAdministrativoRequestDTO processoAdministrativo;
				
	private PessoaFisicaRequestDTO responsavelCriacao;

	private PessoaFisicaRequestDTO responsavelRecebimentoAR;
				
	@Enumerated(EnumType.ORDINAL)
	private SituacaoPendencia situacao;

	@Enumerated(EnumType.ORDINAL)
	private TipoPendenciaProcessoAdministrativo tipo;
	
	private OficioPendenciaRequestDTO oficio;


	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public Date getDataCriacao() {
		return dataCriacao;
	}

	public void setDataCriacao(Date dataCriacao) {
		this.dataCriacao = dataCriacao;
	}

	public Date getDataRecebimentoAR() {
		return dataRecebimentoAR;
	}

	public void setDataRecebimentoAR(Date dataRecebimentoAR) {
		this.dataRecebimentoAR = dataRecebimentoAR;
	}

	public Date getDataFinalizacao() {
		return dataFinalizacao;
	}

	public void setDataFinalizacao(Date dataFinalizacao) {
		this.dataFinalizacao = dataFinalizacao;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public String getNumeroObjeto() {
		return numeroObjeto;
	}

	public void setNumeroObjeto(String numeroObjeto) {
		this.numeroObjeto = numeroObjeto;
	}

	public Integer getOrdem() {
		return ordem;
	}

	public void setOrdem(Integer ordem) {
		this.ordem = ordem;
	}

	public Integer getPrazo() {
		return prazo;
	}

	public void setPrazo(Integer prazo) {
		this.prazo = prazo;
	}

	public String getArquivo() {
		return arquivo;
	}

	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
	}

	public ProcessoAdministrativoRequestDTO getProcessoAdministrativo() {
		return processoAdministrativo;
	}

	public void setProcessoAdministrativo(ProcessoAdministrativoRequestDTO processoAdministrativo) {
		this.processoAdministrativo = processoAdministrativo;
	}

	public PessoaFisicaRequestDTO getResponsavelCriacao() {
		return responsavelCriacao;
	}

	public void setResponsavelCriacao(PessoaFisicaRequestDTO responsavelCriacao) {
		this.responsavelCriacao = responsavelCriacao;
	}

	public PessoaFisicaRequestDTO getResponsavelRecebimentoAR() {
		return responsavelRecebimentoAR;
	}

	public void setResponsavelRecebimentoAR(PessoaFisicaRequestDTO responsavelRecebimentoAR) {
		this.responsavelRecebimentoAR = responsavelRecebimentoAR;
	}

	public SituacaoPendencia getSituacao() {
		return situacao;
	}

	public void setSituacao(SituacaoPendencia situacao) {
		this.situacao = situacao;
	}

	public TipoPendenciaProcessoAdministrativo getTipo() {
		return tipo;
	}

	public void setTipo(TipoPendenciaProcessoAdministrativo tipo) {
		this.tipo = tipo;
	}

	public OficioPendenciaRequestDTO getOficio() {
		return oficio;
	}

	public void setOficio(OficioPendenciaRequestDTO oficio) {
		this.oficio = oficio;
	}
}
		
/**
 * 
 */
package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.imasul.siriema.domain.ResponsavelRelatorioFotografico;
import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;
import java.util.Date;


@Entity
@Table(name = "f_RelatorioFotografico")
@NamedQueries({
	@NamedQuery(name = "RelatorioFotografico.findAll", query = "Select a From RelatorioFotografico a ")

	})
public class RelatorioFotografico extends BaseEntity {

	@Column(name = "vistoria_imovel")
	private boolean vistoriaImovel;
	@Column(name = "relatorio_fotografico")
	private boolean relatorioFotografico;

	private String descricao;

	private String arquivo;

	@Column(name = "responsavelRelatorioFotografico")
	@Enumerated(EnumType.ORDINAL)
	private ResponsavelRelatorioFotografico responsavelRelatorioFotografico;

	@JoinColumn(name = "laudo_id")
	@ManyToOne(targetEntity = LaudoTecnicoGRF.class)
	private LaudoTecnicoGRF laudoTecnicoGRFFot;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCriacao;

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public String getArquivo() {
		return arquivo;
	}

	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
	}

	public LaudoTecnicoGRF getLaudoTecnicoGRFFot() {
		return laudoTecnicoGRFFot;
	}

	public void setLaudoTecnicoGRFFot(LaudoTecnicoGRF laudoTecnicoGRFFot) {
		this.laudoTecnicoGRFFot = laudoTecnicoGRFFot;
	}

	public boolean isVistoriaImovel() {
		return vistoriaImovel;
	}

	public void setVistoriaImovel(boolean vistoriaImovel) {
		this.vistoriaImovel = vistoriaImovel;
	}

	public boolean isRelatorioFotografico() {
		return relatorioFotografico;
	}

	public void setRelatorioFotografico(boolean relatorioFotografico) {
		this.relatorioFotografico = relatorioFotografico;
	}

	public ResponsavelRelatorioFotografico getResponsavelRelatorioFotografico() {
		return responsavelRelatorioFotografico;
	}

	public void setResponsavelRelatorioFotografico(ResponsavelRelatorioFotografico responsavelRelatorioFotografico) {
		this.responsavelRelatorioFotografico = responsavelRelatorioFotografico;
	}

	public Date getDataCriacao() {
		return dataCriacao;
	}

	public void setDataCriacao(Date dataCriacao) {
		this.dataCriacao = dataCriacao;
	}
}


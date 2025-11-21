/**
 * 
 */
package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;
import java.util.Date;


@Entity
@Table(name = "f_DocumentoSatelite")
@NamedQueries({
	@NamedQuery(name = "findAllDocumentoSatelite", query = "Select d From DocumentoSatelite d ")

	})
public class DocumentoSatelite extends BaseEntity {


	private String descricao;

	private String arquivo;

	@JoinColumn(name = "laudo_id")
	@ManyToOne(targetEntity = LaudoTecnicoGRF.class)
	private LaudoTecnicoGRF laudoTecnicoGRF;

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

	public LaudoTecnicoGRF getLaudoTecnicoGRF() {
		return laudoTecnicoGRF;
	}

	public void setLaudoTecnicoGRF(LaudoTecnicoGRF laudoTecnicoGRF) {
		this.laudoTecnicoGRF = laudoTecnicoGRF;
	}

	public Date getDataCriacao() {
		return dataCriacao;
	}

	public void setDataCriacao(Date dataCriacao) {
		this.dataCriacao = dataCriacao;
	}
}

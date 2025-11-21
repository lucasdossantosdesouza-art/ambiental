package br.gov.ms.imasul.siriema.entity;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.sgi.crud.entity.BaseEntity;

@Entity
@Table(name = "f_DocumentoTecnicoCar")
public class DocumentoTecnicoCar  extends BaseEntity {

	private static final long serialVersionUID = 144048601187046922L;
	private String descricao;
	private String arquivo;
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCriacao;
	@JoinColumn(name = "tecnicocadastrante_id")
	@OneToOne
	private Pessoa tecnicoCadastrante;
	@JoinColumn(name = "car_id")
	@ManyToOne
	private CAR car;
	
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

	public Date getDataCriacao() {
		return dataCriacao;
	}

	public void setDataCriacao(Date dataCriacao) {
		this.dataCriacao = dataCriacao;
	}

	public Pessoa getTecnicoCadastrante() {
		return tecnicoCadastrante;
	}

	public void setTecnicoCadastrante(Pessoa tecnicoCadastrante) {
		this.tecnicoCadastrante = tecnicoCadastrante;
	}

	public CAR getCar() {
		return car;
	}

	public void setCar(CAR car) {
		this.car = car;
	}

	
}

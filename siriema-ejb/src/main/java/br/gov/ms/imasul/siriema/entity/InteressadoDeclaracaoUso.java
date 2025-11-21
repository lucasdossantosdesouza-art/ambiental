

package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.sgi.crud.entity.BaseEntity;
import com.google.gson.annotations.Expose;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "f_InteressadoDeclaracaoUso")
@NamedQueries( {
		@NamedQuery( name = "InteressadoDeclaracaoUso.findByDeclaracaoUsoAndInteressado",
				query = "Select interesseDURH from InteressadoDeclaracaoUso interesseDURH Where interesseDURH.declaracaoUso.id = :declaracaoUsoId and interesseDURH.interessado.id = :interessadoId" ),
		@NamedQuery( name = "InteressadoDeclaracaoUso.findByDeclaracaoUso",
				query = "Select interesseDURH from InteressadoDeclaracaoUso interesseDURH Where interesseDURH.declaracaoUso.id = :declaracaoUsoId" )
})
public class InteressadoDeclaracaoUso extends BaseEntity {

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataInclusao;

	@JoinColumn(name = "durh_id")
	@ManyToOne(targetEntity = DeclaracaoUso.class)
	private DeclaracaoUso declaracaoUso;

	@JoinColumn(name = "interessado_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa interessado;

	@JoinColumn(name = "pessoaResponsavel_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa pessoaResponsavel;

	public InteressadoDeclaracaoUso() {
		super();
		dataInclusao = new Date();
	}

	public InteressadoDeclaracaoUso(DeclaracaoUso declaracaoUso, Pessoa pessoaResponsavel, Pessoa interessado) {
		this();
		this.declaracaoUso = declaracaoUso;
		this.pessoaResponsavel = pessoaResponsavel;
		this.interessado = interessado;
	}

	public DeclaracaoUso getDeclaracaoUso() {
		return declaracaoUso;
	}

	public void setDeclaracaoUso(DeclaracaoUso declaracaoUso) {
		this.declaracaoUso = declaracaoUso;
	}

	public Pessoa getInteressado() {
		return interessado;
	}

	public void setInteressado(Pessoa interessado) {
		this.interessado = interessado;
	}

	public Date getDataInclusao() {
		return dataInclusao;
	}

	public void setDataInclusao(Date dataInclusao) {
		this.dataInclusao = dataInclusao;
	}

	public Pessoa getPessoaResponsavel() {
		return pessoaResponsavel;
	}

	public void setPessoaResponsavel(Pessoa pessoaResponsavel) {
		this.pessoaResponsavel = pessoaResponsavel;
	}
}

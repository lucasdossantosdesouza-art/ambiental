package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa a Memória de Cálculo que vai ser anexada a uma Declaração de Uso na Análise de um Processo Outorga
 * @author fcorrea
 */
@Entity
@Table(name = "f_MemoriaCalculoEmpreendimento")
@NamedQueries({
	@NamedQuery(name = "MemoriaCalculoEmpreendimento.findAllByOutorga", query = "Select m From MemoriaCalculoEmpreendimento m Where m.outorga = :outorga"),
})
public class MemoriaCalculoEmpreendimento extends BaseEntity {
	
	private static final long serialVersionUID = 1L;

	private String descricao;
	
	private String planilha;
	

	@ManyToOne( targetEntity = PessoaFisica.class )
	@JoinColumn( name = "tecnicoResponsavel_id" )
	private PessoaFisica tecnico;
	
	@JoinColumn(name = "processooutorga_id")
	@ManyToOne(targetEntity = Outorga.class)
	private Outorga outorga;
	
	@JoinColumn(name = "declaracaoUso_id")
	@ManyToOne(targetEntity = DeclaracaoUso.class)
	private DeclaracaoUso declaracaoUso;
	
	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public String getPlanilha() {
		return planilha;
	}

	public void setPlanilha(String planilha) {
		this.planilha = planilha;
	}

	public DeclaracaoUso getDeclaracaoUso() {
		return declaracaoUso;
	}

	public void setDeclaracaoUso(DeclaracaoUso declaracaoUso) {
		this.declaracaoUso = declaracaoUso;
	}

	public Outorga getOutorga() {
		return outorga;
	}

	public void setOutorga(Outorga outorga) {
		this.outorga = outorga;
	}

	public PessoaFisica getTecnico() {
		return tecnico;
	}

	public void setTecnico(PessoaFisica tecnico) {
		this.tecnico = tecnico;
	}
	
}

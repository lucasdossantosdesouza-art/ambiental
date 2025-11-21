package br.gov.ms.imasul.siriema.entity;

import java.util.Date;

import javax.persistence.*;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as condicionantes especificas do processo
 */
@Entity
@Table(name = "f_ProcessoAdministrativoCondicionanteEspecifica")
@NamedQueries({
	@NamedQuery(name = "ProcessoAdministrativoCondicionanteEspecifica.findAllByProcesso", query = "Select pace From ProcessoAdministrativoCondicionanteEspecifica pace Where pace.processoAdministrativo = :processo Order By pace.ordem")
})
public class ProcessoAdministrativoCondicionanteEspecifica extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private Integer numero;
		
	/**
	 * 
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCriacao;
		
	/**
	 * 
	 */
	private String descricao;
		
	/**
	 * Processo a que a condicionante faz parte
	 */
	@JoinColumn(name = "processoAdministrativo_id")
	@ManyToOne(targetEntity = ProcessoAdministrativo.class)
	private ProcessoAdministrativo processoAdministrativo;
				
	/**
	 * Tecnico responsável pela criação da condicionante
	 */
	@JoinColumn(name = "responsavelCriacao_id")
	@ManyToOne(targetEntity = PessoaFisica.class)
	private PessoaFisica responsavelCriacao;


	private Integer ordem;
				
	/**
	 * 
	 */
	public Integer getNumero() {
		return this.numero;
	}

	/**
	 * 
	 */
	public void setNumero(Integer numero) {
		this.numero = numero;
	}
		
	/**
	 * 
	 */
	public Date getDataCriacao() {
		return this.dataCriacao;
	}

	/**
	 * 
	 */
	public void setDataCriacao(Date dataCriacao) {
		this.dataCriacao = dataCriacao;
	}
		
	/**
	 * 
	 */
	public String getDescricao() {
		return this.descricao;
	}

	/**
	 * 
	 */
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
		
	/**
	 * 
	 */
	public ProcessoAdministrativo getProcessoAdministrativo() {
		return this.processoAdministrativo;
	}

	/**
	 * 
	 */
	public void setProcessoAdministrativo(ProcessoAdministrativo processoAdministrativo) {
		this.processoAdministrativo = processoAdministrativo;
	}
					
	/**
	 * 
	 */
	public PessoaFisica getResponsavelCriacao() {
		return this.responsavelCriacao;
	}

	/**
	 * 
	 */
	public void setResponsavelCriacao(PessoaFisica responsavelCriacao) {
		this.responsavelCriacao = responsavelCriacao;
	}

	public Integer getOrdem() {
		return ordem;
	}

	public void setOrdem(Integer ordem) {
		this.ordem = ordem;
	}
}
		
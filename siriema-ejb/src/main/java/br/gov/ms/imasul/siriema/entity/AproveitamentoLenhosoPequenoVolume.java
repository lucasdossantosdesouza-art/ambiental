package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.AttributeOverride;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table(name = "f_aproveitamentoLenhosoPequenoVolume")
@AttributeOverride(name = "id", column = @Column(name = "pkAproveitamentoLenhosoPequenoVolume"))
public class AproveitamentoLenhosoPequenoVolume extends BaseEntity implements IBlocoDetalhamento {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private String descricaoAcessoImovel;
		
	/**
	 * 
	 */
	@JoinColumn(name = "fklicenca")
	@ManyToOne(targetEntity = Licenca.class)
	private Licenca licenca;
				
	/**
	 * 
	 */
	@JoinColumn(name = "fkprocesso")
	@ManyToOne(targetEntity = Processo.class)
	private Processo processo;
				
	/**
	 * 
	 */
	public String getDescricaoAcessoImovel() {
		return this.descricaoAcessoImovel;
	}

	/**
	 * 
	 */
	public void setDescricaoAcessoImovel(String descricaoAcessoImovel) {
		this.descricaoAcessoImovel = descricaoAcessoImovel;
	}
		
	/**
	 * 
	 */
	public Licenca getLicenca() {
		return this.licenca;
	}

	/**
	 * 
	 */
	public void setLicenca(Licenca licenca) {
		this.licenca = licenca;
	}
					
	/**
	 * 
	 */
	public Processo getProcesso() {
		return this.processo;
	}

	/**
	 * 
	 */
	public void setProcesso(Processo processo) {
		this.processo = processo;
	}
					
	/**
	 * 
	 */
	@OneToMany(mappedBy = "aproveitamentoLenhosoPequenoVolume", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
	public List<AproveitamentoLenhosoPequenoVolumeQtdeExploravel> aproveitamentoLenhosoPequenoVolumeQtdeExploraveis = new ArrayList<AproveitamentoLenhosoPequenoVolumeQtdeExploravel>();
	
	/**
	 * 
	 */
	public List<AproveitamentoLenhosoPequenoVolumeQtdeExploravel> getAproveitamentoLenhosoPequenoVolumeQtdeExploraveis() {
		return aproveitamentoLenhosoPequenoVolumeQtdeExploraveis;
	}

	public void setAproveitamentoLenhosoPequenoVolumeQtdeExploraveis(
			List<AproveitamentoLenhosoPequenoVolumeQtdeExploravel> aproveitamentoLenhosoPequenoVolumeQtdeExploraveis) {
		this.aproveitamentoLenhosoPequenoVolumeQtdeExploraveis = aproveitamentoLenhosoPequenoVolumeQtdeExploraveis;
	}
		
}
		

package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;
import br.gov.ms.sgi.crud.entity.IBaseEntity;

/**
 * Entidade que representa os Técnicos do ÓRGÃO AMBIENTAL responsáveis por realizar a Coleta.
 */
@Entity
@Table(name = "f_ColetaTecnico")
@NamedQueries({
	@NamedQuery(name = "ColetaTecnico.findAllByColeta", query = "Select a1 From ColetaTecnico a1 Where a1.coleta = :coleta")
})
public class ColetaTecnico extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Entidade que representa a Coleta, definida como o Monitoramento de um Ponto de Monitoramento.
	 */
	@JoinColumn(name = "coleta_id")
	@ManyToOne(targetEntity = Coleta.class)
	private Coleta coleta;
				
	/**
	 * Entidade que representa as Pessoas Físicas que são Técnicos do ÓRGÃO AMBIENTAL.
	 */
	@JoinColumn(name = "tecnico_id")
	@ManyToOne(targetEntity = PessoaFisica.class)
	private PessoaFisica tecnico;
				
	/**
	 * 
	 */
	public Coleta getColeta() {
		return this.coleta;
	}

	/**
	 * 
	 */
	public void setColeta(Coleta coleta) {
		this.coleta = coleta;
	}
					
	/**
	 * 
	 */
	public PessoaFisica getTecnico() {
		return this.tecnico;
	}

	/**
	 * 
	 */
	public void setTecnico(PessoaFisica tecnico) {
		this.tecnico = tecnico;
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.entity.BaseEntity#equalsIgnoreId(br.gov.ms.sgi.crud.entity.IBaseEntity)
	 */
	@Override
	public boolean equalsIgnoreId(IBaseEntity obj) {
		ColetaTecnico that = (ColetaTecnico) obj;
		return (this.getTecnico().equals(that.getTecnico())
				&& this.getColeta().equals(that.getColeta()));
	}
	
}	
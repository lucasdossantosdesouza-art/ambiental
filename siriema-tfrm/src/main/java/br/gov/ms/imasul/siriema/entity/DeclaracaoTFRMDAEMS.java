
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
 * Entidade que representa os DAEMS emitidos paga pagamento de uma Declaração da TFRM.
 */
@Entity
@Table(name = "f_DeclaracaoTFRMDAEMS")
@NamedQueries({
	@NamedQuery(name = "DeclaracaoTFRMDAEMS.findAllByDeclaracaoTFRM", query = "Select a1 From DeclaracaoTFRMDAEMS a1 Where a1.declaracaoTFRM = :declaracaoTFRM")
})
public class DeclaracaoTFRMDAEMS extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Entidade que representa o Documento de Arrecadação Estadual (DAEMS).
	 */
	@JoinColumn(name = "dAEMS_id")
	@ManyToOne(targetEntity = DAEMS.class)
	private DAEMS daems;
				
	/**
	 * Entidade que representa uma Declaração da TFRM - Taxa de Controle, Acompanhamento e Fiscalização das Atividades de Pesquisa, Lavra, Extração, Transporte e de Aproveitamento de Recursos Minerários.
	 */
	@JoinColumn(name = "declaracaoTFRM_id")
	@ManyToOne(targetEntity = DeclaracaoTFRM.class)
	private DeclaracaoTFRM declaracaoTFRM;
				
	
					
	/**
	 * @return the daems
	 */
	public DAEMS getDaems() {
		return daems;
	}

	/**
	 * @param daems the daems to set
	 */
	public void setDaems(DAEMS daems) {
		this.daems = daems;
	}

	/**
	 * 
	 */
	public DeclaracaoTFRM getDeclaracaoTFRM() {
		return this.declaracaoTFRM;
	}

	/**
	 * 
	 */
	public void setDeclaracaoTFRM(DeclaracaoTFRM declaracaoTFRM) {
		this.declaracaoTFRM = declaracaoTFRM;
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.entity.BaseEntity#equalsIgnoreId(br.gov.ms.sgi.crud.entity.IBaseEntity)
	 */
	@Override
	public boolean equalsIgnoreId(IBaseEntity obj) {
		DeclaracaoTFRMDAEMS that = (DeclaracaoTFRMDAEMS) obj;
		return (this.daems.equals(that.getDaems())
				&& this.declaracaoTFRM.equals(that.getDeclaracaoTFRM()));
	}
	
}
		
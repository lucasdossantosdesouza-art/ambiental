package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Transient;

import br.gov.ms.imasul.siriema.domain.MetodoIrrigacao;
import br.gov.ms.imasul.siriema.domain.ReusoAgua;
import br.gov.ms.sgi.crud.entity.BaseEntity;
import br.gov.ms.sgi.crud.entity.IBaseEntity;

/**
 * Entidade que representa os sistemas que um finalidade de Uso tipo Irrigação pode ter.
 */
@Entity
@Table(name = "f_SistemaIrrigacao")
public class SistemaIrrigacao extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String identificacao;
	
	/**
	 * 
	 */
	@Column(name = "metodoIrrigacao_id")
	@Enumerated(EnumType.ORDINAL)
	private MetodoIrrigacao metodoIrrigacao;
				
	/**
	 * 
	 */
	@Column(name = "reusoAgua_id")
	@Enumerated(EnumType.ORDINAL)
	private ReusoAgua reusoAgua;
	
	@Transient
	private UUID uuid;
	
	public SistemaIrrigacao() {
		uuid = UUID.randomUUID();
	}
				
	/**
	 * 
	 */
	public MetodoIrrigacao getMetodoIrrigacao() {
		return this.metodoIrrigacao;
	}

	/**
	 * 
	 */
	public void setMetodoIrrigacao(MetodoIrrigacao metodoIrrigacao) {
		this.metodoIrrigacao = metodoIrrigacao;
	}
					
	/**
	 * 
	 */
	public ReusoAgua getReusoAgua() {
		return this.reusoAgua;
	}

	/**
	 * 
	 */
	public void setReusoAgua(ReusoAgua reusoAgua) {
		this.reusoAgua = reusoAgua;
	}
					
	/**
	 * Entidade que reprenta a associação das Culturas que são irrigadas na Irrigação.
	 */
	@OneToMany(mappedBy = "sistemaIrrigacao",fetch = FetchType.LAZY ,cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<IrrigacaoCultura> irrigacaoCulturas = new ArrayList<IrrigacaoCultura>();
	
	/**
	 * 
	 */
	public List<IrrigacaoCultura> getIrrigacaoCulturas() {
		return irrigacaoCulturas;
	}

	public String getIdentificacao() {
		return identificacao;
	}

	public void setIdentificacao(String identificacao) {
		this.identificacao = identificacao;
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.entity.BaseEntity#equalsIgnoreId(br.gov.ms.sgi.crud.entity.IBaseEntity)
	 */
	@Override
	public boolean equalsIgnoreId(IBaseEntity obj) {
		SistemaIrrigacao that = (SistemaIrrigacao) obj;
		if (this.metodoIrrigacao.equals(that.metodoIrrigacao)
				&& this.reusoAgua.equals(that.reusoAgua)) {
			return true;
		} else if (this.uuid.equals(that.uuid)) {
			return true;
		} else {
			return false;
		}
	}
		
}
		
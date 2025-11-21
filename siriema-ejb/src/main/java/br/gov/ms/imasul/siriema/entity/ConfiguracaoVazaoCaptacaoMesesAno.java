package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.MesesAno;
import br.gov.ms.sgi.crud.entity.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * Entidade que representa os Meses do Ano configurados para uma configuracao de Vazão de Captação.
 */
@Entity
@Table(name = "f_ConfiguracaoVazaoCaptacaoMesesAno")
@NamedQueries({
	@NamedQuery(name = "ConfiguracaoVazaoCaptacaoMesesAno.findAllByConfiguracaoVazaoCaptacao", query = "Select a1 From ConfiguracaoVazaoCaptacaoMesesAno a1 Where a1.configuracaoVazaoCaptacao = :configuracaoVazaoCaptacao")
})
public class ConfiguracaoVazaoCaptacaoMesesAno extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Entidade responsavel pelas vazões de captação
	 */
	@JoinColumn(name = "configuracaoVazaoCaptacao_id")
	@ManyToOne(targetEntity = ConfiguracaoVazaoCaptacao.class)
	private ConfiguracaoVazaoCaptacao configuracaoVazaoCaptacao;
				
	/**
	 * 
	 */
	@Column(name = "mesesAno_id")
	@Enumerated(EnumType.ORDINAL)
	private MesesAno mesesAno;
				
	/**
	 * 
	 */
	public ConfiguracaoVazaoCaptacaoMesesAno() {
	}
	
	/**
	 * 
	 */
	public ConfiguracaoVazaoCaptacaoMesesAno(ConfiguracaoVazaoCaptacao configuracaoVazaoCaptacao, MesesAno mesesAno) {
		this.configuracaoVazaoCaptacao = configuracaoVazaoCaptacao;
		this.mesesAno = mesesAno;
	}
	
	/**
	 * 
	 */
	@JsonIgnore
	public ConfiguracaoVazaoCaptacao getConfiguracaoVazaoCaptacao() {
		return this.configuracaoVazaoCaptacao;
	}

	/**
	 * 
	 */
	public void setConfiguracaoVazaoCaptacao(ConfiguracaoVazaoCaptacao configuracaoVazaoCaptacao) {
		this.configuracaoVazaoCaptacao = configuracaoVazaoCaptacao;
	}
					
	/**
	 * 
	 */
	public MesesAno getMesesAno() {
		return this.mesesAno;
	}

	/**
	 * 
	 */
	public void setMesesAno(MesesAno mesesAno) {
		this.mesesAno = mesesAno;
	}
}
		
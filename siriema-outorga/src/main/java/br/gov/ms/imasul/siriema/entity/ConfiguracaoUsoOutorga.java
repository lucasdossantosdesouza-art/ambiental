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

import br.gov.ms.imasul.siriema.domain.PossuiLicensaAutorizacao;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa um tipo de usuário do processo outorga
 */
@Entity
@Table(name = "f_ConfiguracaoUsoOutorga")
@NamedQueries({
	@NamedQuery(name = "ConfiguracaoUsoOutorga.findAllByTipoProcessoOutorga", query = "Select a1 From ConfiguracaoUsoOutorga a1 Where a1.tipoProcessoOutorga = :tipoProcessoOutorga"),
	@NamedQuery(
	  name = "ConfiguracaoUsoOutorga.findConfiguracaoUsoByAtributos", 
	  query = "Select co From ConfiguracaoUsoOutorga co, TipoProcessoOutorga tp, ConfiguracaoOutorgaPonto cp, ConfiguracaoPontoFinalidade cf"
	  		+ " Where tp = co.tipoProcessoOutorga"
	  		+ " And tp = cp.tipoProcessoOutorga"
	  		+ " And cf.configuracaoOutorgaPonto = cp"
	  		+ " And co.tipoProcessoOutorga = :tipoProcessoOutorga"
	  		+ " And co.usaAgua = :usaAgua And co.possuiLicencaAutorizacaoParaUsoDeAgua = :possuiLicencaAutorizacaoParaUsoDeAgua"
	  		+ " And cp.tipoPontoInterferencia = :tipoPontoInterferencia"
	  		+ "	And cf.tipoFinalidadeUso = :tipoFinalidadeUso"),
	@NamedQuery(
			name = "ConfiguracaoUsoOutorga.findConfiguracaoUsoByAtributosSemFinalidade", 
			query = "Select co From ConfiguracaoUsoOutorga co, TipoProcessoOutorga tp, ConfiguracaoOutorgaPonto cp, ConfiguracaoPontoFinalidade cf"
					+ " Where tp = co.tipoProcessoOutorga"
					+ " And tp = cp.tipoProcessoOutorga"
					+ " And cf.configuracaoOutorgaPonto = cp"
					+ " And co.tipoProcessoOutorga = :tipoProcessoOutorga"
					+ " And co.usaAgua = :usaAgua And co.possuiLicencaAutorizacaoParaUsoDeAgua = :possuiLicencaAutorizacaoParaUsoDeAgua"
					+ " And cp.tipoPontoInterferencia = :tipoPontoInterferencia")
})
public class ConfiguracaoUsoOutorga extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Identifica se o Usuário já faz uso de água.
	 */
	private Boolean usaAgua;
		
	/**
	 * Enum que representa o de Licença/Autorização para o uso de água.
	 */
	@Column(name = "possuiLicencaAutorizacaoParaUsoDeAgua_id")
	@Enumerated(EnumType.ORDINAL)
	private PossuiLicensaAutorizacao possuiLicencaAutorizacaoParaUsoDeAgua;
				
	/**
	 * Tipos de usuário de um processo Outorga
	 */
	@JoinColumn(name = "tipoProcessoOutorga_id")
	@ManyToOne(targetEntity = TipoProcessoOutorga.class)
	private TipoProcessoOutorga tipoProcessoOutorga;
				
	/**
	 * 
	 */
	public Boolean getUsaAgua() {
		return this.usaAgua;
	}

	/**
	 * 
	 */
	public void setUsaAgua(Boolean usaAgua) {
		this.usaAgua = usaAgua;
	}
		
	/**
	 * 
	 */
	public PossuiLicensaAutorizacao getPossuiLicencaAutorizacaoParaUsoDeAgua() {
		return this.possuiLicencaAutorizacaoParaUsoDeAgua;
	}

	/**
	 * 
	 */
	public void setPossuiLicencaAutorizacaoParaUsoDeAgua(PossuiLicensaAutorizacao possuiLicencaAutorizacaoParaUsoDeAgua) {
		this.possuiLicencaAutorizacaoParaUsoDeAgua = possuiLicencaAutorizacaoParaUsoDeAgua;
	}
					
	/**
	 * 
	 */
	public TipoProcessoOutorga getTipoProcessoOutorga() {
		return this.tipoProcessoOutorga;
	}

	/**
	 * 
	 */
	public void setTipoProcessoOutorga(TipoProcessoOutorga tipoProcessoOutorga) {
		this.tipoProcessoOutorga = tipoProcessoOutorga;
	}
					
}
		
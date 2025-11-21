package br.gov.ms.imasul.siriema.entity;

import static br.gov.ms.imasul.siriema.domain.UnidadeVazao.LITROS_POR_SEGUNDO;
import static br.gov.ms.imasul.siriema.domain.UnidadeVazao.METROS_CUBICOS_POR_HORA;
import static br.gov.ms.imasul.siriema.util.Util.formatNumber;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import br.gov.ms.imasul.siriema.domain.UnidadeVazao;
import br.gov.ms.sgi.crud.entity.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * Entidade responsavel pelas vazões de captação
 */
@Entity
@Table(name = "f_ConfiguracaoVazaoCaptacao")
@NamedQueries({
	@NamedQuery(name = "ConfiguracaoVazaoCaptacao.findAllByDeclaracaoUso", query = "Select a1 From ConfiguracaoVazaoCaptacao a1 Where a1.declaracaoUso = :declaracaoUso"),	
	@NamedQuery(name = "ConfiguracaoVazaoCaptacao.findMaxVazaoCaptacaoByDeclaracaoUso", query = "Select c From ConfiguracaoVazaoCaptacao c "
			+ "Where c.declaracaoUso = :declaracaoUso "
			+ "And (CASE WHEN c.unidadeVazaoCaptacao = br.gov.ms.imasul.siriema.domain.UnidadeVazao.LITROS_POR_SEGUNDO THEN c.capacidade ELSE c.capacidade*0.278 END) = "
			+ "(Select MAX(Case When cvc.unidadeVazaoCaptacao = br.gov.ms.imasul.siriema.domain.UnidadeVazao.LITROS_POR_SEGUNDO Then cvc.capacidade Else cvc.capacidade*0.278 End) As vazao "
			+ "From ConfiguracaoVazaoCaptacao cvc Where cvc.declaracaoUso = :declaracaoUso) "
			+ "Order By c.capacidade Desc")
})
public class ConfiguracaoVazaoCaptacao extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Ano em que a vazao de captação Inicia.
	 */
	private Integer anoInicio;
		
	/**
	 * Ano em que a vazao de captação Termina.
	 */
	private Integer anoFim;
		
	/**
	 *  Vazão de Captação  em metros cúbicos
	 */
	private Double capacidade;
	
	private Double vazaoMedia;
	
	/**
	 *  Número de horas que será utilizada a captação por dia
	 */
	private Integer horasDia;
		
	/**
	 * Número da quantidade de dias que será utilizada aquela vazão.
	 */
	private Integer diaMes;
		
	/**
	 *  Número de minutos da horas que será utilizada a captação por dia
	 */
	private Integer minutosDia;
		
	/**
	 *  Vazão de Captação para delcaração de uso
	 */
	@JoinColumn(name = "declaracaoUso_id")
	@ManyToOne(targetEntity = DeclaracaoUso.class)
	private DeclaracaoUso declaracaoUso;
				
	/**
	 * Unidade de medida referente a Vazão de Captação do Ponto de Interferência para a Declaração de Uso.
	 */
	@Column(name = "unidadeVazaoCaptacao_id")
	@Enumerated(EnumType.ORDINAL)
	public UnidadeVazao unidadeVazaoCaptacao;
				
	/**
	 * 
	 */
	public Integer getAnoInicio() {
		return this.anoInicio;
	}

	/**
	 * 
	 */
	public void setAnoInicio(Integer anoInicio) {
		this.anoInicio = anoInicio;
	}
		
	/**
	 * 
	 */
	public Integer getAnoFim() {
		return this.anoFim;
	}

	/**
	 * 
	 */
	public void setAnoFim(Integer anoFim) {
		this.anoFim = anoFim;
	}
		
	public Double getCapacidade() {
		return capacidade;
	}

	public void setCapacidade(Double capacidade) {
		this.capacidade = capacidade;
	}

	/**
	 * 
	 */
	public Integer getHorasDia() {
		return this.horasDia;
	}

	/**
	 * 
	 */
	public void setHorasDia(Integer horasDia) {
		this.horasDia = horasDia;
	}
		
	/**
	 * 
	 */
	public Integer getDiaMes() {
		return this.diaMes;
	}

	/**
	 * 
	 */
	public void setDiaMes(Integer diaMes) {
		this.diaMes = diaMes;
	}
		
	/**
	 * 
	 */
	public Integer getMinutosDia() {
		return this.minutosDia;
	}

	/**
	 * 
	 */
	public void setMinutosDia(Integer minutosDia) {
		this.minutosDia = minutosDia;
	}
		
	/**
	 * 
	 */
	@JsonIgnore
	public DeclaracaoUso getDeclaracaoUso() {
		return this.declaracaoUso;
	}

	/**
	 * 
	 */
	public void setDeclaracaoUso(DeclaracaoUso declaracaoUso) {
		this.declaracaoUso = declaracaoUso;
	}
					
	/**
	 * 
	 */
	public UnidadeVazao getUnidadeVazaoCaptacao() {
		return this.unidadeVazaoCaptacao;
	}

	/**
	 * 
	 */
	public void setUnidadeVazaoCaptacao(UnidadeVazao unidadeVazaoCaptacao) {
		this.unidadeVazaoCaptacao = unidadeVazaoCaptacao;
	}
					
	/**
	 * Entidade que representa os Meses do Ano configurados para uma configuracao de Vazão de Captação.
	 */
	@OneToMany(mappedBy = "configuracaoVazaoCaptacao", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
	private List<ConfiguracaoVazaoCaptacaoMesesAno> configuracaoVazaoCaptacaoMesesAnos = new ArrayList<ConfiguracaoVazaoCaptacaoMesesAno>();
	
	/**
	 * 
	 */
	public List<ConfiguracaoVazaoCaptacaoMesesAno> getConfiguracaoVazaoCaptacaoMesesAnos() {
		return configuracaoVazaoCaptacaoMesesAnos;
	}

	public String getUnidadeCapacidade() {
		return formataVazaoUnidade(getCapacidade());
	}
	
	public String getUnidadeVazaoMedia() {
		return formataVazaoUnidade(getVazaoMedia());
	}

	private String formataVazaoUnidade(Double valorVazao) {
		UnidadeVazao unidadeVazao = this.getUnidadeVazaoCaptacao();
		if (valorVazao != null && unidadeVazao != null) {
			String capacidadeEquipamento = String.format("%s %s", formatNumber(valorVazao), unidadeVazao.getSimbolo() );
			
			switch (unidadeVazao) {
			case LITROS_POR_SEGUNDO:
				capacidadeEquipamento = String.format("%s ou %s %s",
							capacidadeEquipamento,
							formatNumber(valorVazao * METROS_CUBICOS_POR_HORA.getFator()),
							METROS_CUBICOS_POR_HORA.getSimbolo());
				break;
			case METROS_CUBICOS_POR_HORA:
				capacidadeEquipamento = String.format("%s %s ou %s", 
						formatNumber(valorVazao * LITROS_POR_SEGUNDO.getFator()),
							LITROS_POR_SEGUNDO.getSimbolo(), 
							capacidadeEquipamento);
				break;
			}
			
			return capacidadeEquipamento;			
		} else {
			return null;
		}
	}

	public Double getVazaoMedia() {
		return vazaoMedia;
	}

	public void setVazaoMedia(Double vazaoMedia) {
		this.vazaoMedia = vazaoMedia;
	}
	
	
}
package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.sgi.crud.annotation.Unique;
import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;

/**
 * @author lcmaia
 *
 */
@Entity
@Table(name="f_CruzamentoEmpreendimento")
@NamedQueries({@NamedQuery(name = "CruzamentoEmpreendimento.findByEmpreendimento", query =
        "Select cru From CruzamentoEmpreendimento cru Where cru.idEmpreendimento = :emp")})
public class CruzamentoEmpreendimento extends BaseEntity{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


	@Column(name = "id_empreendimento")
	private Integer idEmpreendimento;

	@Column(name = "classe")
	@Enumerated(EnumType.ORDINAL)
	private ClasseAreaImovel classe;

	@Column(name = "valor_area")
	private Double valorArea;

	@Column(name = "porcentagem_area")
	private Double porcentagemArea;

	@Column(name = "descricao_area")
	private String descricaoArea;

	@Column(name = "nome_area")
	private String nomeArea;

	@Column(name = "impeditivo_licenciamento")
	private Boolean impeditivoLicenciamento;

	@Column(name = "valor_area_auc")
	private Double valorAreaAUC;

	@Column(name = "porcentagem_area_auc")
	private Double porcentagemAreaAUC;



	public CruzamentoEmpreendimento(Integer idEmpreendimento, ClasseAreaImovel classe,
									Double valorArea, Double porcentagemArea,
									String descricaoArea, String nomeArea,
									Boolean impeditivoLicenciamento, Double valorAreaAUC,
									Double porcentagemAreaAUC) {
		this.idEmpreendimento = idEmpreendimento;
		this.classe = classe;
		this.valorArea = valorArea;
		this.porcentagemArea = porcentagemArea;
		this.descricaoArea = descricaoArea;
		this.nomeArea = nomeArea;
		this.impeditivoLicenciamento = impeditivoLicenciamento;
		this.valorAreaAUC = valorAreaAUC;
		this.porcentagemAreaAUC = porcentagemAreaAUC;
	}

	public CruzamentoEmpreendimento() {
	}


	public Integer getIdEmpreendimento() {
		return idEmpreendimento;
	}

	public void setIdEmpreendimento(Integer idEmpreendimento) {
		this.idEmpreendimento = idEmpreendimento;
	}

	public ClasseAreaImovel getClasse() {
		return classe;
	}

	public void setClasse(ClasseAreaImovel classe) {
		this.classe = classe;
	}

	public Double getValorArea() {
		return valorArea;
	}

	public void setValorArea(Double valorArea) {
		this.valorArea = valorArea;
	}

	public Double getPorcentagemArea() {
		return porcentagemArea;
	}

	public void setPorcentagemArea(Double porcentagemArea) {
		this.porcentagemArea = porcentagemArea;
	}

	public String getDescricaoArea() {
		return descricaoArea;
	}

	public void setDescricaoArea(String descricaoArea) {
		this.descricaoArea = descricaoArea;
	}

	public String getNomeArea() {
		return nomeArea;
	}

	public void setNomeArea(String nomeArea) {
		this.nomeArea = nomeArea;
	}

	public Boolean getImpeditivoLicenciamento() {
		return impeditivoLicenciamento;
	}

	public void setImpeditivoLicenciamento(Boolean impeditivoLicenciamento) {
		this.impeditivoLicenciamento = impeditivoLicenciamento;
	}

	public Double getValorAreaAUC() {
		return valorAreaAUC;
	}

	public void setValorAreaAUC(Double valorAreaAUC) {
		this.valorAreaAUC = valorAreaAUC;
	}

	public Double getPorcentagemAreaAUC() {
		return porcentagemAreaAUC;
	}

	public void setPorcentagemAreaAUC(Double porcentagemAreaAUC) {
		this.porcentagemAreaAUC = porcentagemAreaAUC;
	}
}

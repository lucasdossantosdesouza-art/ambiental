package br.com.nexen.florestal.model;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.FilterCriteria;
import org.apache.log4j.Logger;

import javax.persistence.*;
import java.io.Serializable;
import java.util.*;

import static javax.persistence.GenerationType.IDENTITY;

@Entity
@Table(name="f_CruzamentoEmpreendimento")
@NamedQueries({
		@NamedQuery(name = "CruzamentoEmpreendimento.findByEmpreendimentoByDescricaoArea",
				query = "Select ce From CruzamentoEmpreendimento ce Where ce.empreendimento.pkEmpreendimento = :pkEmpreendimento" +
						" and ce.descricaoArea = :descricaoArea"),
		@NamedQuery(name = "CruzamentoEmpreendimento.findByEmpreendimentoByAPPAndRL",
				query = "Select ce From CruzamentoEmpreendimento ce " +
						" Where ce.empreendimento.pkEmpreendimento = :pkEmpreendimento"

		)
})
public class CruzamentoEmpreendimento implements Serializable{

	private static final Logger logger = Logger.getLogger(CruzamentoEmpreendimento.class);
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer id;

	@ManyToOne(targetEntity = Empreendimento.class)
	@JoinColumn(name = "id_empreendimento")
	private Empreendimento empreendimento;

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

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Empreendimento getEmpreendimento() {
		return empreendimento;
	}

	public void setEmpreendimento(Empreendimento empreendimento) {
		this.empreendimento = empreendimento;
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

	public static Iterator<CruzamentoEmpreendimento> findAll() {
		String order[] = { "" };
		return QueryUtil.findAll(CruzamentoEmpreendimento.class, order).listIterator();
	}

	@Override
	public String toString() {
		return "CruzamentoEmpreendimento{" +
				"id=" + id +
				", empreendimento=" + empreendimento +
				", classe=" + classe +
				", valorArea=" + valorArea +
				", porcentagemArea=" + porcentagemArea +
				", descricaoArea='" + descricaoArea + '\'' +
				", nomeArea='" + nomeArea + '\'' +
				", impeditivoLicenciamento=" + impeditivoLicenciamento +
				", valorAreaAUC=" + valorAreaAUC +
				", porcentagemAreaAUC=" + porcentagemAreaAUC +
				'}';
	}

	public static CruzamentoEmpreendimento findByEmpreendimentoByDescricaoArea(Filter filter) {
		Map<String, FilterCriteria> parametros = filter.getParameters();
		Map<String, Object> p = new HashMap<String, Object>();
		if (parametros != null && parametros.get("pkEmpreendimento") != null) {
			p.put("pkEmpreendimento", parametros.get("pkEmpreendimento").getValue());
			p.put("descricaoArea", parametros.get("descricaoArea").getValue());
			return QueryUtil.getSingleResultFromNamedQuery(
					"CruzamentoEmpreendimento.findByEmpreendimentoByDescricaoArea", p);
		} else {
			logger.error("[CRUZAMENTO EMPREENDIMENTO] Chave primária do Empreendimento esperado.");
			return null;
		}
	}

	public static Boolean findByEmpreendimentoByAPPAndRL(Integer pkEmpreendimento) {

		Map<String, Object> p = new HashMap<String, Object>();
		if (pkEmpreendimento != null) {
			p.put("pkEmpreendimento", pkEmpreendimento);
			List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos = QueryUtil.getResultListFromNamedQuery(
					"CruzamentoEmpreendimento.findByEmpreendimentoByAPPAndRL", p);
			for ( CruzamentoEmpreendimento cruzamentoEmpreendimento : cruzamentoEmpreendimentos ) {
				if(cruzamentoEmpreendimento
						.getClasse()!= null && Arrays.asList(142, 141, 140, 135, 136, 28, 29, 30, 31, 32, 33, 34, 35).contains(cruzamentoEmpreendimento
						.getClasse().getCodigo())
						&& cruzamentoEmpreendimento.getValorArea() > 0){
					return true;
				}
			}
		} else {
			logger.error("[CRUZAMENTO EMPREENDIMENTO] Chave primária do Empreendimento esperado.");
			return null;
		}
		return false;
	}

}

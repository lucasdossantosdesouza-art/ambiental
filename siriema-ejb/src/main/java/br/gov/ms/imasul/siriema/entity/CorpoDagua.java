package br.gov.ms.imasul.siriema.entity;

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
import javax.persistence.Transient;

import br.gov.ms.imasul.siriema.domain.DominioCorpoDagua;
import br.gov.ms.sgi.crud.entity.BaseEntity;
import com.fasterxml.jackson.annotation.JsonBackReference;

/**
 * Entidade que representa o Corpo D'água.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "CorpoDagua.findAll", query = "SELECT a from CorpoDagua a"),
	@NamedQuery(name = "CorpoDagua.findAllByCorpoDaguaId", query = "SELECT a from CorpoDagua a Where a.corpoDaguaPai.id = :id And a.id != a.corpoDaguaPai.id"),
	@NamedQuery(name = "CorpoDagua.findRootNodes", query = "SELECT a from CorpoDagua a Where a.corpoDaguaPai IS NULL"),
	@NamedQuery(name = "CorpoDagua.findAllAquiferos", query = "SELECT a from CorpoDagua a Where a.tipoCorpoDagua = :aquifero ORDER BY a.nome"),
	@NamedQuery(name = "CorpoDagua.findAllAutoComplete", query = "SELECT a from CorpoDagua a Where a.nome LIKE :nome"),
	@NamedQuery(name = "CorpoDagua.findCorpoDaguaMunicipioByMunicipioCorpoDagua", query = "SELECT cdm from CorpoDaguaMunicipio cdm Where cdm.corpoDagua = :corpoDagua and cdm.municipio = :municipio"),
	@NamedQuery(name = "CorpoDagua.findCorpoDaguaPorTipoCorposDAgua",
			query = "Select cd from CorpoDagua cd " +
					"Where cd.tipoCorpoDagua in (select t from TipoCorpoDagua t where t.slug in :tiposCorposDAguaSlug) Order by cd.nome")
})
@Table(name = "f_CorpoDagua")
public class CorpoDagua extends BaseEntity {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Altimetria do Corpo D'água.
	 */
	private Double altimetria;

	/**
	 * Código Otto do Corpo D'água.
	 */
	private String codigoOtto;

	/**
	 * Extensão do Corpo D'água.
	 */
	private Double extensao;

	/**
	 * Campo de referência na base do SISLA.
	 */
	private Integer geometry;


	private Integer idBacia;

	private Integer idBaciaH;

	/**
	 * Nome do Corpo D'água.
	 */
	private String nome;

	/**
	 * Arquivo shape DBF do Corpo D'água.
	 */
	private String shapeFileDBF;

	/**
	 * Arquivo shape SHP do Corpo D'água.
	 */
	private String shapeFileSHP;

	/**
	 * Arquivo shape SHX do Corpo D'água.
	 */
	private String shapeFileSHX;

	/**
	 * Vazão do Corpo D'água.
	 */
	private Double vazao;
	
	/**
	 * Reserva total explotável
	 */
	private Double reservaTotalExplotavel;
	
	/**
	 * Volume total explotável
	 */
	private Double volumeExplotavelAtual;

	@Column(name = "nom_ue_afl")
	private String nomUeAfl;

	/**
	 * Corpo D'agua onde o Corpo D'água está contido. Por exemplo: Sub-Bacia Rio Verde está contido na Bacia do Paraná.
	 */
	@JoinColumn(name = "corpoDaguaPai_id")
	@ManyToOne(targetEntity = CorpoDagua.class)
	@JsonBackReference
	private CorpoDagua corpoDaguaPai;

	/**
	 * Projeção nos quais os arquivos shape (shp, dbf e shx) se encontram.
	 */
	@JoinColumn(name = "projecaoArquivosShape_id")
	@ManyToOne(targetEntity = Projecao.class)
	private Projecao projecaoArquivosShape;

	/**
	 * Tipo do Corpo D'água.
	 */
	@JoinColumn(name = "tipoCorpoDagua_id")
	@ManyToOne(targetEntity = TipoCorpoDagua.class)
	private TipoCorpoDagua tipoCorpoDagua;

	/**
	 * Unidade de Medida referente a vazão do Corpo D'água.
	 */
	@JoinColumn(name = "unidadeVazao_id")
	@ManyToOne(targetEntity = Unidade.class)
	private Unidade unidadeVazao;

	@Transient
	private String labelAutocomplete;

	@Column(name = "dominioCorpoDagua_id")
	@Enumerated(EnumType.ORDINAL)
	private DominioCorpoDagua dominioCorpoDagua;

	@Transient
	private String nomeComTipo;

	@Transient
	private String municipio;

	@Column(name = "nome_unida")
	private String nomeUnida;

	@Column(name = "rotulo")
	private String rotulo;

	@Column(name = "u_he_afl")
	private String uHeAfl;

	@Column(name = "cls_style")
	private String clsStyle;

	@Column(name = "d_hl_afl")
	private String dHlAfl;

	@Column(name = "l_ue_afl")
	private String litotipo;

	@Column(name = "sigla_unid")
	private String siglaUnid;

	@Transient
	private String DhAflNome;
	/**
	 * 
	 */
	@JoinColumn(name = "padraoQualidade_id")
	@ManyToOne(targetEntity = PadraoQualidade.class)
	public PadraoQualidade padraoQualidade;

	/*
	public String getNomeComTipo() {
		if (this.getNome().equals(this.getNomUeAfl())) {
			return getNome() + " "  + " [" + getTipoCorpoDagua().getNome() + "]";
		} else
		{
			return getNome() + " " + getNomUeAfl() + " [" + getTipoCorpoDagua().getNome() + "]";
		}
	}*/

	/*public String getDhAflNome() {
		final String dh = dHlAfl != null ? dHlAfl.trim() : "";

		final String n  = nomeUnida   != null ? nomeUnida.trim()   : "";

		if (dh.isEmpty()) return n;          // dHlAfl nulo/vazio ? só nome
		if (n.isEmpty())  return dh;         // nome nulo/vazio ? só dHlAfl
		return dh + " - " + n;               // concat
	}*/

	public String getDhAflNome() {
		final String dh     = trimOrEmpty(dHlAfl);     // D_HL_AFL
		final String nomUe  = trimOrEmpty(nomUeAfl);   // NOM_UE_AFL
		final String nome   = trimOrEmpty(nomeUnida);  // NOME_UNIDA
		final String uhe    = trimOrEmpty(uHeAfl);     // U_HE_AFL
		final String cls    = trimOrEmpty(clsStyle);   // CLS_STYLE
		final String rot    = trimOrEmpty(rotulo);     // ROTULO
		StringBuilder sb = new StringBuilder();
		for (String s : new String[]{ dh, nomUe, nome, uhe, cls, rot }) {
			if (s.isEmpty()) continue;         // mantém a inteligência atual
			if (sb.length() > 0) {
				sb.append(' ');
				sb.append('|');
				sb.append(' ');
			}
			sb.append(s);
		}
		return sb.toString();
	}

	private static String trimOrEmpty(String s) {
		return (s == null) ? "" : s.trim();
	}

	public String getNomeComTipo() {
		// Helpers contra NPE
		String nomUeAfl = safe(getNomUeAfl());
		String tipo = (getTipoCorpoDagua() != null && getTipoCorpoDagua().getNome() != null)
				? " [" + getTipoCorpoDagua().getNome() + "]"
				: "";
		// Detecta nível 0 e 1
		// Se você só tem o ID, troque para: boolean nivel0 = getCorpoDaguaPaiId() == null;
		boolean nivel0 = getCorpoDaguaPai() == null;
		boolean nivel1 = getCorpoDaguaPai() != null && getCorpoDaguaPai().getCorpoDaguaPai() == null;

		// Cenários 1 e 2: mostrar apenas NomUeAfl (sem nome e sem tipo)
		//if (nivel0 || nivel1) {
		//	return nomUeAfl;
		//}
		return  nomUeAfl + tipo;

	}

	private static String safe(String s) {
		return s == null ? "" : s;
	}

	public void setNomeComTipo(String nomeComTipo) {
		this.nomeComTipo = nomeComTipo;
	}

	/**
	 *
	 */
	public Double getAltimetria() {
		return this.altimetria;
	}

	/**
	 *
	 */
	public void setAltimetria(Double altimetria) {
		this.altimetria = altimetria;
	}

	/**
	 *
	 */
	public String getCodigoOtto() {
		return this.codigoOtto;
	}

	/**
	 *
	 */
	public void setCodigoOtto(String codigoOtto) {
		this.codigoOtto = codigoOtto;
	}

	/**
	 *
	 */
	public Double getExtensao() {
		return this.extensao;
	}

	/**
	 *
	 */
	public void setExtensao(Double extensao) {
		this.extensao = extensao;
	}

	/**
	 *
	 */
	public Integer getGeometry() {
		return this.geometry;
	}

	/**
	 *
	 */
	public void setGeometry(Integer geometry) {
		this.geometry = geometry;
	}

	/**
	 *
	 */
	public String getNome() {
		return this.nome;
	}

	/**
	 *
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

	/**
	 *
	 */
	public String getShapeFileDBF() {
		return this.shapeFileDBF;
	}

	/**
	 *
	 */
	public void setShapeFileDBF(String shapeFileDBF) {
		this.shapeFileDBF = shapeFileDBF;
	}

	/**
	 *
	 */
	public String getShapeFileSHP() {
		return this.shapeFileSHP;
	}

	/**
	 *
	 */
	public void setShapeFileSHP(String shapeFileSHP) {
		this.shapeFileSHP = shapeFileSHP;
	}

	/**
	 *
	 */
	public String getShapeFileSHX() {
		return this.shapeFileSHX;
	}

	/**
	 *
	 */
	public void setShapeFileSHX(String shapeFileSHX) {
		this.shapeFileSHX = shapeFileSHX;
	}

	/**
	 *
	 */
	public Double getVazao() {
		return this.vazao;
	}

	/**
	 *
	 */
	public void setVazao(Double vazao) {
		this.vazao = vazao;
	}

	/**
	 *
	 */
	public CorpoDagua getCorpoDaguaPai() {
		return this.corpoDaguaPai;
	}

	/**
	 *
	 */
	public void setCorpoDaguaPai(CorpoDagua corpoDaguaPai) {
		this.corpoDaguaPai = corpoDaguaPai;
	}

	/**
	 *
	 */
	public Projecao getProjecaoArquivosShape() {
		return this.projecaoArquivosShape;
	}

	/**
	 *
	 */
	public void setProjecaoArquivosShape(Projecao projecaoArquivosShape) {
		this.projecaoArquivosShape = projecaoArquivosShape;
	}

	/**
	 *
	 */
	public TipoCorpoDagua getTipoCorpoDagua() {
		return this.tipoCorpoDagua;
	}

	/**
	 *
	 */
	public void setTipoCorpoDagua(TipoCorpoDagua tipoCorpoDagua) {
		this.tipoCorpoDagua = tipoCorpoDagua;
	}

	/**
	 *
	 */
	public Unidade getUnidadeVazao() {
		return this.unidadeVazao;
	}

	/**
	 *
	 */
	public void setUnidadeVazao(Unidade unidadeVazao) {
		this.unidadeVazao = unidadeVazao;
	}

	/**
	 * Entidade que representa o Corpo D'água.
	 */
	@OneToMany(mappedBy = "corpoDagua", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<CorpoDaguaMunicipio> municipios = new ArrayList<CorpoDaguaMunicipio>();

	/**
	 *
	 */
	public List<CorpoDaguaMunicipio> getMunicipios() {
		return municipios;
	}

	public String getLabelAutocomplete() {
		String labelAuto;
		labelAuto = nome + " - " + tipoCorpoDagua.getNome();

		if (codigoOtto != null) {
			 labelAuto += " - Código Otto: " + codigoOtto;
		}

		return labelAuto;
	}

	public void setLabelAutocomplete(String labelAutocomplete) {
		this.labelAutocomplete = labelAutocomplete;
	}

	public DominioCorpoDagua getDominioCorpoDagua() {
		return dominioCorpoDagua;
	}

	public void setDominioCorpoDagua(DominioCorpoDagua dominioCorpoDagua) {
		this.dominioCorpoDagua = dominioCorpoDagua;
	}
	

	public Double getReservaTotalExplotavel() {
		return reservaTotalExplotavel;
	}

	public void setReservaTotalExplotavel(Double reservaTotalExplotavel) {
		this.reservaTotalExplotavel = reservaTotalExplotavel;
	}

	public Double getVolumeExplotavelAtual() {
		return volumeExplotavelAtual;
	}

	public void setVolumeExplotavelAtual(Double volumeExplotavelAtual) {
		this.volumeExplotavelAtual = volumeExplotavelAtual;
	}
	
	/**
	 * 
	 */
	public PadraoQualidade getPadraoQualidade() {
		return this.padraoQualidade;
	}

	/**
	 * 
	 */
	public void setPadraoQualidade(PadraoQualidade padraoQualidade) {
		this.padraoQualidade = padraoQualidade;
	}

	public String getMunicipio() {
		return municipio;
	}

	public void setMunicipio(String municipio) {
		this.municipio = municipio;
	}

	/**
	 *
	 */
	public String getNomUeAfl() {
		return this.nomUeAfl;
	}

	public void F(String nomUeAfl1) {
		this.nomUeAfl = nomUeAfl1;
	}

	/**
	 *
	 */
	public String getNomeUnida() {
		return this.nomeUnida;
	}

	/**
	 *
	 */
	public void setNomeUnida(String nomeUnida) {
		this.nomeUnida = nomeUnida;
	}


	public String getRotulo() {
		return this.rotulo;
	}

	public void setRotulo(String rotulo) {
		this.rotulo = rotulo;
	}


	public String getUHeAfl() { return uHeAfl; }
	public void   setUHeAfl(String uHeAfl) { this.uHeAfl = uHeAfl; }

	public String getClsStyle() { return clsStyle; }
	public void   setClsStyle(String clsStyle) { this.clsStyle = clsStyle; }

	public String getDHlAfl() { return dHlAfl; }
	public void   setDHlAfl(String dHlAfl) { this.dHlAfl = dHlAfl; }

	public String getLitotipo() {
		return litotipo;
	}

	public void setLitotipo(String litotipo) {
		this.litotipo = litotipo;
	}

	public String getSiglaUnid() {
		return siglaUnid;
	}

	public void setSiglaUnid(String siglaUnid) {
		this.siglaUnid = siglaUnid;
	}

	public void setNomUeAfl(String nomUeAfl) {
		this.nomUeAfl = nomUeAfl;
	}

	public String getuHeAfl() {
		return uHeAfl;
	}

	public void setuHeAfl(String uHeAfl) {
		this.uHeAfl = uHeAfl;
	}

	public Integer getIdBacia() {
		return idBacia;
	}

	public void setIdBacia(Integer idBacia) {
		this.idBacia = idBacia;
	}

	public Integer getIdBaciaH() {
		return idBaciaH;
	}

	public void setIdBaciaH(Integer idBaciaH) {
		this.idBaciaH = idBaciaH;
	}
}
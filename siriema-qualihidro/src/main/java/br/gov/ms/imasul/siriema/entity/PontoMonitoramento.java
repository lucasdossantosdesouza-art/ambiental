
package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidade que representa os Pontos de Monitoramento, definidos como um local ou uma estação de monitoramento.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "PontoMonitoramento.findAll", query = "SELECT a from PontoMonitoramento a ORDER BY a.numero DESC"),
	@NamedQuery(name = "PontoMonitoramento.findAllCustom", query = "SELECT new br.gov.ms.imasul.siriema.entity.PontoMonitoramento(a.id, a.numero, a.codigoIMASUL) from PontoMonitoramento a ORDER BY a.numero DESC"),
	@NamedQuery(name = "PontoMonitoramento.findByIdCustom", query = "SELECT new br.gov.ms.imasul.siriema.entity.PontoMonitoramento(a.id, a.numero, a.codigoIMASUL) from PontoMonitoramento a where a.id = :id"),
	@NamedQuery(name = "PontoMonitoramento.findAllByPlanoMonitoramento", query = "SELECT pm from PontoMonitoramento pm Where pm.id IN " +
											"(Select c.pontoMonitoramento.id From Coleta c Where c.planoMonitoramento = :planoMonitoramento)"),
	@NamedQuery(name = "PontoMonitoramento.findAllByPlanoMonitoramentoOrder", query = "SELECT pm from PontoMonitoramento pm, Coleta c "
											+" Where pm = c.pontoMonitoramento and c.planoMonitoramento = :planoMonitoramento Order by c.ordem"),
	@NamedQuery(name = "PontoMonitoramento.findAllByNumeroAutoComplete", query = "Select a From PontoMonitoramento a Where a.numero Like :numero"),
	@NamedQuery(name = "PontoMonitoramento.findByNumero", query = "Select a From PontoMonitoramento a Where a.numero = :numero"),
})
@Table(name = "f_PontoMonitoramento")
public class PontoMonitoramento extends BaseEntity {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;


	/**
	 * Numeração sequencial gerada automaticamente pelo sistema seguindo o formato PM00000X.
	 */
	private String numero;

	/**
	 * Código único criado pelo ÓRGÃO AMBIENTAL para identificação do Ponto de Monitoramento.
	 */
	private String codigoIMASUL;

	/**
	 * Código identificador do Ponto de Monitoramento na Agência Nacional de Águas (ANA).
	 */
	private String codigoANA;

	/**
	 * Latitude do Ponto de Monitoramento.
	 */
	private String latitude;

	/**
	 * Longitude do Ponto de Monitoramento.
	 */
	private String longitude;

	/**
	 * Altimetria do Ponto de Monitoramento medida em metros (m).
	 */
	private Double altimetria;

	/**
	 * Descritivo da localização do Ponto de Monitoramento.
	 */
	private String descritivoLocalizacao;

	/**
	 * Ares de drenagem do Ponto de Monitoramento.
	 */
	private Double aresDrenagem;

	/**
	 * Descritivo do acesso ao Ponto de Monitoramento.
	 */
	private String descritivoAcesso;

	/**
	 * Nome do Corpo D'água.
	 */
	private String nomeCorpoDagua;

	/**
	 * Largura do Corpo D'água no local onde se encontra o Ponto de Monitoramento.
	 */
	private Double larguraCorpoDagua;

	/**
	 * Identifica se o local onde se encontra o Ponto de Monitoramento possui Facilidade de Extravasamento.
	 */
	private Boolean facilidadeExtravasamento;

	/**
	 * Identifica se o local onde se encontra o Ponto de Monitoramento possui Corredeiras.
	 */
	private Boolean corredeiras;

	/**
	 * Descrição textual do Uso do Solo na margem direita do Corpo D'água onde se localiza o Ponto de Monitoramento.
	 */
	private String usoSoloMargemDireita;

	/**
	 * Descrição textual do Uso do Solo na margem esquerda do Corpo D'água onde se localiza o Ponto de Monitoramento.
	 */
	private String usoSoloMargemEsquerda;

	/**
	 * Descrição textual dos Equipamentos Instalados no Ponto de Monitoramento.
	 */
	private String equipamentosInstalados;

	/**
	 * Descrição textual dos Lances de Réguas instalados no Ponto de Monitoramento.
	 */
	private String descricaoLancesReguas;

	/**
	 * Amplitude das Réguas de Medição instaladas no Ponto de Monitoramento.
	 */
	private Double amplitudeReguas;

	/**
	 * Zero das Réguas do Ponto de Monitoramento.
	 */
	private String zeroReguas;

	/**
	 * Descrição textual dos Lances de Réguas instalados no Ponto de Monitoramento.
	 */
	private String lancesInstaladosReguas;

	/**
	 * Descrição dos Níveis de Referência das Réguas instaladas no Ponto de Monitoramento.
	 */
	private String niveisReferenciaReguas;

	/**
	 * Descrição textual da Localização da Seção de Medição do Ponto de Monitoramento.
	 */
	private String localizacaoSecaoMedicao;

	/**
	 * Cota de Transbordamento da margem direita do Corpo D'água onde se localiza o Ponto de Monitoramento.
	 */
	private Double cotaTransbordoMargemDireitaMedicao;

	/**
	 * Cota de Transbordamento da margem esquerda do Corpo D'água onde se localiza o Ponto de Monitoramento.
	 */
	private Double cotaTransbordoMargemEsquerdaMedicao;

	/**
	 * Campo que armazena a chave do Ponto de Monitoramento no SISLA.
	 */
	private Integer geometry;

	/**
	 * Identifica qual a Condição da margem direita do Corpo D'água no local onde se encontra o Ponto de Monitoramento.
	 */
	@Column(name = "condicaoMargemDireita_id")
	@Enumerated(EnumType.ORDINAL)
	private CondicaoPontoMonitoramento condicaoMargemDireita;

	/**
	 * Identifica qual a Condição da margem esquerda do Corpo D'água no local onde se encontra o Ponto de Monitoramento.
	 */
	@Column(name = "condicaoMargemEsquerda_id")
	@Enumerated(EnumType.ORDINAL)
	private CondicaoPontoMonitoramento condicaoMargemEsquerda;

	/**
	 * Identifica a Conformação do Corpo D'água no local onde se encontra o Ponto de Monitoramento.
	 */
	@Column(name = "conformacaoCorpoDaguaPonto_id")
	@Enumerated(EnumType.ORDINAL)
	private ConformacaoCorpoDagua conformacaoCorpoDaguaPonto;

	/**
	 * Corpo D'água em que o Ponto de Monitoramento se encontra.
	 */
	@JoinColumn(name = "corpoDagua_id")
	@ManyToOne(targetEntity = CorpoDagua.class)
	private CorpoDagua corpoDagua;

	/**
	 * Identifica se o Ponto de Monitoramento se encontra em um Sistema Lótico ou Lêntico.
	 */
	@Column(name = "especieSistema_id")
	@Enumerated(EnumType.ORDINAL)
	private EspecieSistema especieSistema;

	/**
	 * Forma de Acesso ao Ponto de Monitoramento.
	 */
	@Column(name = "formaAcesso_id")
	@Enumerated(EnumType.ORDINAL)
	private AcessoPontoMonitoramento formaAcesso;

	/**
	 * Identifica como é o Fundo do Corpo D'água no local onde se encontra o Ponto de Monitoramento.
	 */
	@Column(name = "fundoCorpoDagua_id")
	@Enumerated(EnumType.ORDINAL)
	private FundoCorpoDagua fundoCorpoDagua;

	/**
	 * Identifica qual a Localização das Corredeiras encontradas no Ponto de Monitoramento.
	 */
	@Column(name = "localizacaoCorredeiras_id")
	@Enumerated(EnumType.ORDINAL)
	private LocalizacaoCorredeiras localizacaoCorredeiras;

	/**
	 * Identifica em qual Margem está localizada a Seção de Réguas do Ponto de Monitoramento.
	 */
	@Column(name = "margemSecaoReguas_id")
	@Enumerated(EnumType.ORDINAL)
	private Margem margemSecaoReguas;

	/**
	 * Identifica o Medidor de Vazão do Corpo D'água utilizado no Ponto de Monitoramento.
	 */
	@Column(name = "medidorVazao_id")
	@Enumerated(EnumType.ORDINAL)
	private MedidorVazao medidorVazao;

	/**
	 * Município no qual o Ponto de Monitoramento está localizado.
	 */
	@JoinColumn(name = "municipioLocalizacaoPonto_id")
	@ManyToOne(targetEntity = Municipio.class)
	private Municipio municipioLocalizacaoPonto;

	/**
	 * Identifica qual a Natureza do Leito do Corpo D'água no local onde se encontra o Ponto de Monitoramento.
	 */
	@Column(name = "naturezaLeito_id")
	@Enumerated(EnumType.ORDINAL)
	private NaturezaLeito naturezaLeito;

	/**
	 * Projeção utilizada juntamente com a Latitude e Longitude do Ponto de Monitoramento para identificação da sua localização.
	 */
	@JoinColumn(name = "projecaoLocalizacaoPonto_id")
	@ManyToOne(targetEntity = Projecao.class)
	private Projecao projecaoLocalizacaoPonto;

	/**
	 * Identifica qual o Regime do Corpo D'água encontrado no Ponto de Monitoramento.
	 */
	@Column(name = "regimeCorpoDagua_id")
	@Enumerated(EnumType.ORDINAL)
	private RegimeCorpoDagua regimeCorpoDagua;

	@JoinColumn(name = "tipoCorpoDagua_id")
	@ManyToOne(targetEntity = TipoCorpoDagua.class)
	private TipoCorpoDagua tipoCorpoDagua;

	/**
	 * Identifica o Tipo de Efluente que o Ponto de Monitoramento monitora.
	 */
	@Column(name = "tipoEfluente_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoEfluente tipoEfluente;

	/**
	 * Tipo de Sistema ao qual o Ponto de Monitoramento pertence.
	 */
	@Column(name = "tipoSistema_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoSistema tipoSistema;

	/**
	 * Identifica qual a Vegetação da margem direita do Corpo D'água no local onde se encontra o Ponto de Monitoramento.
	 */
	@Column(name = "vegetacaoMargemDireita_id")
	@Enumerated(EnumType.ORDINAL)
	private VegetacaoPontoMonitoramento vegetacaoMargemDireita;

	/**
	 * Identifica qual a Vegetação da margem esquerda do Corpo D'água no local onde se encontra o Ponto de Monitoramento.
	 */
	@Column(name = "vegetacaoMargemEsquerda_id")
	@Enumerated(EnumType.ORDINAL)
	private VegetacaoPontoMonitoramento vegetacaoMargemEsquerda;

	@Transient
	private Integer latGrau;
	@Transient
	private Integer latMin;
	@Transient
	private Double latSeg;
	@Transient
	private Integer longGrau;
	@Transient
	private Integer longMin;
	@Transient
	private Double longSeg;

	public PontoMonitoramento() {

	}

	public PontoMonitoramento(Integer id, String numero, String codigoIMASUL) {
		this.id = id;
		this.numero = numero;
		this.codigoIMASUL = codigoIMASUL;
	}

	public String getNumeroECodigoImasul() {
		if (!"".equals(codigoIMASUL) && codigoIMASUL != null) {
			return getNumero() + " - " + getCodigoIMASUL();
		}
		return numero;
	}

	/**
	 *
	 */
	public String getNumero() {
		return this.numero;
	}

	/**
	 *
	 */
	public void setNumero(String numero) {
		this.numero = numero;
	}

	/**
	 *
	 */
	public String getCodigoIMASUL() {
		return this.codigoIMASUL;
	}

	/**
	 *
	 */
	public void setCodigoIMASUL(String codigoIMASUL) {
		this.codigoIMASUL = codigoIMASUL;
	}

	/**
	 *
	 */
	public String getCodigoANA() {
		return this.codigoANA;
	}

	/**
	 *
	 */
	public void setCodigoANA(String codigoANA) {
		this.codigoANA = codigoANA;
	}

	/**
	 *
	 */
	public String getLatitude() {
		return this.latitude;
	}

	/**
	 *
	 */
	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}

	/**
	 *
	 */
	public String getLongitude() {
		return this.longitude;
	}

	/**
	 *
	 */
	public void setLongitude(String longitude) {
		this.longitude = longitude;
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
	public String getDescritivoLocalizacao() {
		return this.descritivoLocalizacao;
	}

	/**
	 *
	 */
	public void setDescritivoLocalizacao(String descritivoLocalizacao) {
		this.descritivoLocalizacao = descritivoLocalizacao;
	}

	/**
	 *
	 */
	public Double getAresDrenagem() {
		return this.aresDrenagem;
	}

	/**
	 *
	 */
	public void setAresDrenagem(Double aresDrenagem) {
		this.aresDrenagem = aresDrenagem;
	}

	/**
	 *
	 */
	public String getDescritivoAcesso() {
		return this.descritivoAcesso;
	}

	/**
	 *
	 */
	public void setDescritivoAcesso(String descritivoAcesso) {
		this.descritivoAcesso = descritivoAcesso;
	}

	/**
	 *
	 */
	public String getNomeCorpoDagua() {
		return this.nomeCorpoDagua;
	}

	/**
	 *
	 */
	public void setNomeCorpoDagua(String nomeCorpoDagua) {
		this.nomeCorpoDagua = nomeCorpoDagua;
	}

	/**
	 *
	 */
	public Double getLarguraCorpoDagua() {
		return this.larguraCorpoDagua;
	}

	/**
	 *
	 */
	public void setLarguraCorpoDagua(Double larguraCorpoDagua) {
		this.larguraCorpoDagua = larguraCorpoDagua;
	}

	/**
	 *
	 */
	public Boolean getFacilidadeExtravasamento() {
		return this.facilidadeExtravasamento;
	}

	/**
	 *
	 */
	public void setFacilidadeExtravasamento(Boolean facilidadeExtravasamento) {
		this.facilidadeExtravasamento = facilidadeExtravasamento;
	}

	/**
	 *
	 */
	public Boolean getCorredeiras() {
		return this.corredeiras;
	}

	/**
	 *
	 */
	public void setCorredeiras(Boolean corredeiras) {
		this.corredeiras = corredeiras;
	}

	/**
	 *
	 */
	public String getUsoSoloMargemDireita() {
		return this.usoSoloMargemDireita;
	}

	/**
	 *
	 */
	public void setUsoSoloMargemDireita(String usoSoloMargemDireita) {
		this.usoSoloMargemDireita = usoSoloMargemDireita;
	}

	/**
	 *
	 */
	public String getUsoSoloMargemEsquerda() {
		return this.usoSoloMargemEsquerda;
	}

	/**
	 *
	 */
	public void setUsoSoloMargemEsquerda(String usoSoloMargemEsquerda) {
		this.usoSoloMargemEsquerda = usoSoloMargemEsquerda;
	}

	/**
	 *
	 */
	public String getEquipamentosInstalados() {
		return this.equipamentosInstalados;
	}

	/**
	 *
	 */
	public void setEquipamentosInstalados(String equipamentosInstalados) {
		this.equipamentosInstalados = equipamentosInstalados;
	}

	/**
	 *
	 */
	public String getDescricaoLancesReguas() {
		return this.descricaoLancesReguas;
	}

	/**
	 *
	 */
	public void setDescricaoLancesReguas(String descricaoLancesReguas) {
		this.descricaoLancesReguas = descricaoLancesReguas;
	}

	/**
	 *
	 */
	public Double getAmplitudeReguas() {
		return this.amplitudeReguas;
	}

	/**
	 *
	 */
	public void setAmplitudeReguas(Double amplitudeReguas) {
		this.amplitudeReguas = amplitudeReguas;
	}

	/**
	 *
	 */
	public String getZeroReguas() {
		return this.zeroReguas;
	}

	/**
	 *
	 */
	public void setZeroReguas(String zeroReguas) {
		this.zeroReguas = zeroReguas;
	}

	/**
	 *
	 */
	public String getLancesInstaladosReguas() {
		return this.lancesInstaladosReguas;
	}

	/**
	 *
	 */
	public void setLancesInstaladosReguas(String lancesInstaladosReguas) {
		this.lancesInstaladosReguas = lancesInstaladosReguas;
	}

	/**
	 *
	 */
	public String getNiveisReferenciaReguas() {
		return this.niveisReferenciaReguas;
	}

	/**
	 *
	 */
	public void setNiveisReferenciaReguas(String niveisReferenciaReguas) {
		this.niveisReferenciaReguas = niveisReferenciaReguas;
	}

	/**
	 *
	 */
	public String getLocalizacaoSecaoMedicao() {
		return this.localizacaoSecaoMedicao;
	}

	/**
	 *
	 */
	public void setLocalizacaoSecaoMedicao(String localizacaoSecaoMedicao) {
		this.localizacaoSecaoMedicao = localizacaoSecaoMedicao;
	}

	/**
	 *
	 */
	public Double getCotaTransbordoMargemDireitaMedicao() {
		return this.cotaTransbordoMargemDireitaMedicao;
	}

	/**
	 *
	 */
	public void setCotaTransbordoMargemDireitaMedicao(Double cotaTransbordoMargemDireitaMedicao) {
		this.cotaTransbordoMargemDireitaMedicao = cotaTransbordoMargemDireitaMedicao;
	}

	/**
	 *
	 */
	public Double getCotaTransbordoMargemEsquerdaMedicao() {
		return this.cotaTransbordoMargemEsquerdaMedicao;
	}

	/**
	 *
	 */
	public void setCotaTransbordoMargemEsquerdaMedicao(Double cotaTransbordoMargemEsquerdaMedicao) {
		this.cotaTransbordoMargemEsquerdaMedicao = cotaTransbordoMargemEsquerdaMedicao;
	}

	/**
	 *
	 */
	public CondicaoPontoMonitoramento getCondicaoMargemDireita() {
		return this.condicaoMargemDireita;
	}

	/**
	 *
	 */
	public void setCondicaoMargemDireita(CondicaoPontoMonitoramento condicaoMargemDireita) {
		this.condicaoMargemDireita = condicaoMargemDireita;
	}

	/**
	 *
	 */
	public CondicaoPontoMonitoramento getCondicaoMargemEsquerda() {
		return this.condicaoMargemEsquerda;
	}

	/**
	 *
	 */
	public void setCondicaoMargemEsquerda(CondicaoPontoMonitoramento condicaoMargemEsquerda) {
		this.condicaoMargemEsquerda = condicaoMargemEsquerda;
	}

	/**
	 *
	 */
	public ConformacaoCorpoDagua getConformacaoCorpoDaguaPonto() {
		return this.conformacaoCorpoDaguaPonto;
	}

	/**
	 *
	 */
	public void setConformacaoCorpoDaguaPonto(ConformacaoCorpoDagua conformacaoCorpoDaguaPonto) {
		this.conformacaoCorpoDaguaPonto = conformacaoCorpoDaguaPonto;
	}

	/**
	 *
	 */
	public CorpoDagua getCorpoDagua() {
		return this.corpoDagua;
	}

	/**
	 *
	 */
	public void setCorpoDagua(CorpoDagua corpoDagua) {
		this.corpoDagua = corpoDagua;
	}

	/**
	 *
	 */
	public EspecieSistema getEspecieSistema() {
		return this.especieSistema;
	}

	/**
	 *
	 */
	public void setEspecieSistema(EspecieSistema especieSistema) {
		this.especieSistema = especieSistema;
	}

	/**
	 *
	 */
	public AcessoPontoMonitoramento getFormaAcesso() {
		return this.formaAcesso;
	}

	/**
	 *
	 */
	public void setFormaAcesso(AcessoPontoMonitoramento formaAcesso) {
		this.formaAcesso = formaAcesso;
	}

	/**
	 *
	 */
	public FundoCorpoDagua getFundoCorpoDagua() {
		return this.fundoCorpoDagua;
	}

	/**
	 *
	 */
	public void setFundoCorpoDagua(FundoCorpoDagua fundoCorpoDagua) {
		this.fundoCorpoDagua = fundoCorpoDagua;
	}

	/**
	 *
	 */
	public LocalizacaoCorredeiras getLocalizacaoCorredeiras() {
		return this.localizacaoCorredeiras;
	}

	/**
	 *
	 */
	public void setLocalizacaoCorredeiras(LocalizacaoCorredeiras localizacaoCorredeiras) {
		this.localizacaoCorredeiras = localizacaoCorredeiras;
	}

	/**
	 *
	 */
	public Margem getMargemSecaoReguas() {
		return this.margemSecaoReguas;
	}

	/**
	 *
	 */
	public void setMargemSecaoReguas(Margem margemSecaoReguas) {
		this.margemSecaoReguas = margemSecaoReguas;
	}

	/**
	 *
	 */
	public MedidorVazao getMedidorVazao() {
		return this.medidorVazao;
	}

	/**
	 *
	 */
	public void setMedidorVazao(MedidorVazao medidorVazao) {
		this.medidorVazao = medidorVazao;
	}

	/**
	 *
	 */
	public Municipio getMunicipioLocalizacaoPonto() {
		return this.municipioLocalizacaoPonto;
	}

	/**
	 *
	 */
	public void setMunicipioLocalizacaoPonto(Municipio municipioLocalizacaoPonto) {
		this.municipioLocalizacaoPonto = municipioLocalizacaoPonto;
	}

	/**
	 *
	 */
	public NaturezaLeito getNaturezaLeito() {
		return this.naturezaLeito;
	}

	/**
	 *
	 */
	public void setNaturezaLeito(NaturezaLeito naturezaLeito) {
		this.naturezaLeito = naturezaLeito;
	}

	/**
	 *
	 */
	public Projecao getProjecaoLocalizacaoPonto() {
		return this.projecaoLocalizacaoPonto;
	}

	/**
	 *
	 */
	public void setProjecaoLocalizacaoPonto(Projecao projecaoLocalizacaoPonto) {
		this.projecaoLocalizacaoPonto = projecaoLocalizacaoPonto;
	}

	/**
	 *
	 */
	public RegimeCorpoDagua getRegimeCorpoDagua() {
		return this.regimeCorpoDagua;
	}

	/**
	 *
	 */
	public void setRegimeCorpoDagua(RegimeCorpoDagua regimeCorpoDagua) {
		this.regimeCorpoDagua = regimeCorpoDagua;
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
	public TipoEfluente getTipoEfluente() {
		return this.tipoEfluente;
	}

	/**
	 *
	 */
	public void setTipoEfluente(TipoEfluente tipoEfluente) {
		this.tipoEfluente = tipoEfluente;
	}

	/**
	 *
	 */
	public TipoSistema getTipoSistema() {
		return this.tipoSistema;
	}

	/**
	 *
	 */
	public void setTipoSistema(TipoSistema tipoSistema) {
		this.tipoSistema = tipoSistema;
	}

	/**
	 *
	 */
	public VegetacaoPontoMonitoramento getVegetacaoMargemDireita() {
		return this.vegetacaoMargemDireita;
	}

	/**
	 *
	 */
	public void setVegetacaoMargemDireita(VegetacaoPontoMonitoramento vegetacaoMargemDireita) {
		this.vegetacaoMargemDireita = vegetacaoMargemDireita;
	}

	/**
	 *
	 */
	public VegetacaoPontoMonitoramento getVegetacaoMargemEsquerda() {
		return this.vegetacaoMargemEsquerda;
	}

	/**
	 *
	 */
	public void setVegetacaoMargemEsquerda(VegetacaoPontoMonitoramento vegetacaoMargemEsquerda) {
		this.vegetacaoMargemEsquerda = vegetacaoMargemEsquerda;
	}

	/**
	 * Entidade que representa as Demandas definidas como as finalidade de monitoramento dos Pontos de Monitoramento, por exemplo: Rede Básica de Monitoramento do Estado.
	 */
	@OneToMany(mappedBy = "pontoMonitoramento", cascade = { CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE})
	private List<DemandaPontoMonitoramento> demandas = new ArrayList<DemandaPontoMonitoramento>();

	/**
	 *
	 */
	public List<DemandaPontoMonitoramento> getDemandas() {
		return demandas;
	}

	/**
	 * @param demandas the demandas to set
	 */
	public void setDemandas(List<DemandaPontoMonitoramento> demandas) {
		this.demandas = demandas;
	}

	/**
	 * Entidade que representa os Padrões de Qualidade, definidos como os valores de referência que devem ser atingidos para alcançar determinado nível de qualidade.
	 */
	@OneToMany(mappedBy = "pontoMonitoramento", cascade = { CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private List<PontoMonitoramentoPadraoQualidade> padraoQualidades = new ArrayList<PontoMonitoramentoPadraoQualidade>();

	/**
	 *
	 */
	public List<PontoMonitoramentoPadraoQualidade> getPadraoQualidades() {
		return padraoQualidades;
	}

	/**
	 * @return the latGrau
	 */
	public Integer getLatGrau() {
		return latGrau;
	}

	/**
	 * @param latGrau the latGrau to set
	 */
	public void setLatGrau(Integer latGrau) {
		this.latGrau = latGrau;
	}

	/**
	 * @return the latMin
	 */
	public Integer getLatMin() {
		return latMin;
	}

	/**
	 * @param latMin the latMin to set
	 */
	public void setLatMin(Integer latMin) {
		this.latMin = latMin;
	}

	/**
	 * @return the latSeg
	 */
	public Double getLatSeg() {
		return latSeg;
	}

	/**
	 * @param latSeg the latSeg to set
	 */
	public void setLatSeg(Double latSeg) {
		this.latSeg = latSeg;
	}

	/**
	 * @return the longGrau
	 */
	public Integer getLongGrau() {
		return longGrau;
	}

	/**
	 * @param longGrau the longGrau to set
	 */
	public void setLongGrau(Integer longGrau) {
		this.longGrau = longGrau;
	}

	/**
	 * @return the longMin
	 */
	public Integer getLongMin() {
		return longMin;
	}

	/**
	 * @param longMin the longMin to set
	 */
	public void setLongMin(Integer longMin) {
		this.longMin = longMin;
	}

	/**
	 * @return the longSeg
	 */
	public Double getLongSeg() {
		return longSeg;
	}

	/**
	 * @param longSeg the longSeg to set
	 */
	public void setLongSeg(Double longSeg) {
		this.longSeg = longSeg;
	}

	/**
	 * @return the geometry
	 */
	public Integer getGeometry() {
		return geometry;
	}

	/**
	 * @param geometry the geometry to set
	 */
	public void setGeometry(Integer geometry) {
		this.geometry = geometry;
	}

	/**
	 * Ponto de Monitoramento que a Imagem pertence.
	 */
	@OneToMany(mappedBy = "pontoMonitoramento", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<PontoMonitoramentoImagem> pontoMonitoramentoImagems = new ArrayList<PontoMonitoramentoImagem>();

	/**
	 *
	 */
	public List<PontoMonitoramentoImagem> getPontoMonitoramentoImagems() {
		return pontoMonitoramentoImagems;
	}

	public String getNomeCorpoDaguaCompleto() {
		if (corpoDagua != null) {
			return corpoDagua.getNome();
		}
		
		return nomeCorpoDagua;
	}

}
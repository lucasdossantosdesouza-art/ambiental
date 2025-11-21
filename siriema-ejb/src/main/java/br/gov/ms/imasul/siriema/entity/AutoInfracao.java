package br.gov.ms.imasul.siriema.entity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import br.gov.ms.imasul.siriema.domain.FormaCiencia;
import br.gov.ms.imasul.siriema.domain.SituacaoPagamentoAutoInfracao;
import br.gov.ms.imasul.siriema.domain.TipoAutoInfracao;
import br.gov.ms.imasul.siriema.domain.UnidadeMonetaria;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Autos de Infração emitidos.
 */
@Entity
@Table(name = "f_AutoInfracao")
@NamedQueries({
	@NamedQuery(name = "AutoInfracao.findAll", query = "SELECT a FROM AutoInfracao a ORDER BY a.numero DESC"),
	@NamedQuery(name = "AutoInfracao.findAllByLaudoConstatacao", query = "Select a1 From AutoInfracao a1 Where a1.laudoConstatacao = :laudoConstatacao"),
	@NamedQuery(name = "AutoInfracao.findAllBySituacaoPagamento", query = "Select a1 From AutoInfracao a1 Where a1.situacaoPagamento = :situacaoPagamento"),
	@NamedQuery(name = "AutoInfracao.findAllByPessoa", query = "Select a1 From AutoInfracao a1 Where a1.laudoConstatacao.fiscalizacao.pessoaFiscalizada = :pessoa"),
	@NamedQuery(name = "AutoInfracao.findAllNaoPagoComBoletos", query = "SELECT a FROM AutoInfracao a " +
																        "WHERE a.situacaoPagamento != br.gov.ms.imasul.siriema.domain.SituacaoPagamentoAutoInfracao.PAGO " +
																        "AND EXISTS( SELECT ab.id FROM AutoInfracaoBoleto ab WHERE ab.autoInfracao = a)"),
	@NamedQuery(name = "AutoInfracao.findAllDiferentePagoAndNaoSeAplicaComBoletos", query = "SELECT a FROM AutoInfracao a " +
																        "WHERE a.situacaoPagamento != br.gov.ms.imasul.siriema.domain.SituacaoPagamentoAutoInfracao.PAGO " +
																        "AND a.situacaoPagamento != br.gov.ms.imasul.siriema.domain.SituacaoPagamentoAutoInfracao.NAO_SE_APLICA " +
																        "AND EXISTS( SELECT ab.id FROM AutoInfracaoBoleto ab WHERE ab.autoInfracao = a)")
																 
	
})
@NamedNativeQueries({
	@NamedNativeQuery(name = "AutoInfracao.sequenciaAutoInfracao", query = "SELECT NEXT VALUE FOR SequenciaAutoInfracao")
}) 
public class AutoInfracao extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Número de identificação do Auto de Infração.Esse número é gerado e atribuído automaticamente pelo sistema no momento da criação do Auto de Infração seguindo formatação AI20XX/00000X.
	 */
	private String numero;
		
	

	/**
	 * Data e hora da última atualização do valor atual do auto
	 */
	@SQLDate(message = "Data/Hora da Atualização do Último valor da multa - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataUltimaAtualizacaoValorMulta;
	
	/**
	 * Data e hora de emissão do Auto de Infração.
	 */
	@SQLDate(message = "Data/Hora de Emissão - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataHoraEmissao;

	/**
	 * Data e hora da criação do Auto de Infração.
	 */
	@SQLDate(message = "Data/Hora de Criação - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCriacao;

	/**
	 * Data e hora do envio do email do Auto de Infração.
	 */
	@SQLDate(message = "Data/Hora de envio por email do Auto de Infração - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataDeDisponibilizacaoPorEmail;

	/**
	 * Valor Total de Multa do Auto de Infração.
	 */
	private Double valorMulta;
				
	/**
	 * Valor Atual da Multa do Auto de Infração.
	 */
	private Double valorMultaAtual;
	
	/**
	 * Rg da Segunda Testemunha.
	 */
	private String rgSegundaTestemunha;
		
	/**
	 * Nome da Segunda Testemunha.
	 */
	private String segundaTestemunha;
		
	/**
	 * Rg da Primeira Testemunha.
	 */
	private String rgPrimeiraTestemunha;
		
	/**
	 * Nome da Primeira Testemunha.
	 */
	private String primeiraTestemunha;
	
	/**
	 * Data que a Pessoa notificada teve ciência do Auto de Infração.
	 */
	@SQLDate(message = "Data da Ciência - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCiencia;
	
	/**
	 * Laudo de Constatação vinculado ao Auto de Infração.
	 */
	@JoinColumn(name = "laudoConstatacao_id")
	@OneToOne(targetEntity = LaudoConstatacao.class)
	private LaudoConstatacao laudoConstatacao;
				
	/**
	 * Situação do Auto de Infração.
	 */
	@JoinColumn(name = "situacao_id")
	@ManyToOne(targetEntity = SituacaoAutoInfracao.class)
	private SituacaoAutoInfracao situacao;
				
	/**
	 * Centro de Informação do ÓRGÃO AMBIENTAL que emitiu o Auto de Infração.
	 */
	@JoinColumn(name = "centroInformacaoEmissor_id")
	@ManyToOne(targetEntity = CentroInformacao.class)
	private CentroInformacao centroInformacaoEmissor;

	/**
	 * Órgão Responsável pela Emissão do Auto de Infração.
	 */
	@JoinColumn(name = "orgaoEmissor_id")
	@ManyToOne(targetEntity = Orgao.class)
	private Orgao orgaoEmissor;
	
	/**
	 * Identifica se o Auto de Infração é do tipo Advertência ou Multa.
	 */
	@Column(name = "tipo_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoAutoInfracao tipo;
	
	@Transient
	private String descricaoSituacaoPagamento;
	
	@Transient
	private Double valorLiquidoCobrar; 
	
	/**
	 *  Representante Legal da Pessoa autuada.
	 */
	@JoinColumn(name = "representanteLegal_id")
	@ManyToOne(targetEntity = PessoaFisica.class)
	private PessoaFisica representanteLegal;
	
	/**
	 * Identifica a forma pela qual um Autuado tomou ciência de um Auto de Infração.
	 */
	@Column(name = "formaCiencia_id")
	@Enumerated(EnumType.ORDINAL)
	private FormaCiencia formaCiencia;
	
	/**
	 * Identifica se o Auto de Infração é Nulo
	 */
	private Boolean nulo;
				
	
	/**
	 * Número SPI (Sistema de Protocolo Integrado).
	 */
	private String spi;
		
	/**
	 * Identifica a unidade monetária da multa do Auto de Infração.
	 */
	@Column(name = "unidadeValorMulta_id")
	@Enumerated(EnumType.ORDINAL)
	private UnidadeMonetaria unidadeValorMulta;
	
	
	@Column(name = "unidadeValorMultaAtual_id")
	@Enumerated(EnumType.ORDINAL)
	private UnidadeMonetaria unidadeValorMultaAtual;
	
	/**
	 * Situação de Pagamento do Auto de Infração
	 */
	@Column(name = "situacaoPagamento_id")
	@Enumerated(EnumType.ORDINAL)
	public SituacaoPagamentoAutoInfracao situacaoPagamento;
	
	/**
	 * 
	 */
	@JoinColumn(name = "municipioLavratura_id")
	@ManyToOne(targetEntity = Municipio.class)
	private Municipio municipioLavratura;

	/**
	 *
	 */
	private String codigo;

	/**
	 * 
	 */
	@Column(name = "codigoDeSeguranca")
	private String codigoDeSeguranca;

	@Transient
	private String dadosDoEnvioDoEmail;

	@Transient
	private boolean adicionadoAPauta;

	/**
	 *
	 */

	public String getCodigoDeSeguranca() {
		return codigoDeSeguranca;
	}

	/**
	 *
	 */

	public void setCodigoDeSeguranca(String codigoDeSeguranca) {
		this.codigoDeSeguranca = codigoDeSeguranca;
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
	public Date getDataHoraEmissao() {
		return this.dataHoraEmissao;
	}

	/**
	 * 
	 */
	public void setDataHoraEmissao(Date dataHoraEmissao) {
		this.dataHoraEmissao = dataHoraEmissao;
	}
		
	/**
	 * 
	 */
	public Double getValorMulta() {
		return this.valorMulta;
	}

	/**
	 * 
	 */
	public void setValorMulta(Double valorMulta) {
		this.valorMulta = valorMulta;
	}
		
	/**
	 * 
	 */
	public String getSegundaTestemunha() {
		return this.segundaTestemunha;
	}

	/**
	 * 
	 */
	public void setSegundaTestemunha(String segundaTestemunha) {
		this.segundaTestemunha = segundaTestemunha;
	}
		
	
		
	/**
	 * @return the rgSegundaTestemunha
	 */
	public String getRgSegundaTestemunha() {
		return rgSegundaTestemunha;
	}

	/**
	 * @param rgSegundaTestemunha the rgSegundaTestemunha to set
	 */
	public void setRgSegundaTestemunha(String rgSegundaTestemunha) {
		this.rgSegundaTestemunha = rgSegundaTestemunha;
	}

	/**
	 * @return the rgPrimeiraTestemunha
	 */
	public String getRgPrimeiraTestemunha() {
		return rgPrimeiraTestemunha;
	}

	/**
	 * @param rgPrimeiraTestemunha the rgPrimeiraTestemunha to set
	 */
	public void setRgPrimeiraTestemunha(String rgPrimeiraTestemunha) {
		this.rgPrimeiraTestemunha = rgPrimeiraTestemunha;
	}

	/**
	 * 
	 */
	public String getPrimeiraTestemunha() {
		return this.primeiraTestemunha;
	}

	/**
	 * 
	 */
	public void setPrimeiraTestemunha(String primeiraTestemunha) {
		this.primeiraTestemunha = primeiraTestemunha;
	}
		
	/**
	 * 
	 */
	public LaudoConstatacao getLaudoConstatacao() {
		return this.laudoConstatacao;
	}

	/**
	 * 
	 */
	public void setLaudoConstatacao(LaudoConstatacao laudoConstatacao) {
		this.laudoConstatacao = laudoConstatacao;
	}
					
	/**
	 * 
	 */
	public SituacaoAutoInfracao getSituacao() {
		return this.situacao;
	}

	/**
	 * 
	 */
	public void setSituacao(SituacaoAutoInfracao situacao) {
		this.situacao = situacao;
	}
	
	/**
	 * 
	 */
	public PessoaFisica getRepresentanteLegal() {
		return this.representanteLegal;
	}

	/**
	 * 
	 */
	public void setRepresentanteLegal(PessoaFisica representanteLegal) {
		this.representanteLegal = representanteLegal;
	}
					
	public String getSpi() {
		return spi;
	}

	public void setSpi(String spi) {
		this.spi = spi;
	}
	
	public FormaCiencia getFormaCiencia() {
		return formaCiencia;
	}

	public void setFormaCiencia(FormaCiencia formaCiencia) {
		this.formaCiencia = formaCiencia;
	}
	
	public Boolean getNulo() {
		return nulo;
	}

	public void setNulo(Boolean nulo) {
		this.nulo = nulo;
	}
	
	public UnidadeMonetaria getUnidadeValorMulta() {
		return unidadeValorMulta;
	}

	public void setUnidadeValorMulta(UnidadeMonetaria unidadeValorMulta) {
		this.unidadeValorMulta = unidadeValorMulta;
	}

	/**
	 * Entidade que representa os Boletos gerados para o Auto de Infração.
	 */
	@OneToMany(mappedBy = "autoInfracao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<AutoInfracaoBoleto> autoInfracaoBoletos = new ArrayList<AutoInfracaoBoleto>();
	
	/**
	 * 
	 */
	public List<AutoInfracaoBoleto> getAutoInfracaoBoletos() {
		return autoInfracaoBoletos;
	}

	public void setAutoInfracaoBoletos(List<AutoInfracaoBoleto> autoInfracaoBoletos) {
		this.autoInfracaoBoletos = autoInfracaoBoletos;
	}

	/**
	 * @param descricaoSituacaoPagamento the descricaoSituacaoPagamento to set
	 */
	public void setDescricaoSituacaoPagamento(String descricaoSituacaoPagamento) {
		this.descricaoSituacaoPagamento = descricaoSituacaoPagamento;
	}

	/**
	 * @return the dataCiencia
	 */
	public Date getDataCiencia() {
		return dataCiencia;
	}

	/**
	 * @param dataCiencia the dataCiencia to set
	 */
	public void setDataCiencia(Date dataCiencia) {
		this.dataCiencia = dataCiencia;
	}

	/**
	 * @return the centroInformacaoEmissor
	 */
	public CentroInformacao getCentroInformacaoEmissor() {
		return centroInformacaoEmissor;
	}

	/**
	 * @param centroInformacaoEmissor the centroInformacaoEmissor to set
	 */
	public void setCentroInformacaoEmissor(CentroInformacao centroInformacaoEmissor) {
		this.centroInformacaoEmissor = centroInformacaoEmissor;
	}

	/**
	 * @return the orgaoEmissor
	 */
	public Orgao getOrgaoEmissor() {
		return orgaoEmissor;
	}

	/**
	 * @param orgaoEmissor the orgaoEmissor to set
	 */
	public void setOrgaoEmissor(Orgao orgaoEmissor) {
		this.orgaoEmissor = orgaoEmissor;
	}
	
	/**
	 * Entidade que representa os Autos de Infração digitalizados.
	 */
	@OneToMany(mappedBy = "autoInfracao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private List<AutoDigitalizado> autoDigitalizados = new ArrayList<AutoDigitalizado>();
	
	/**
	 * 
	 */
	public List<AutoDigitalizado> getAutoDigitalizados() {
		return autoDigitalizados;
	}

	/**
	 * @return the tipo
	 */
	public TipoAutoInfracao getTipo() {
		return tipo;
	}

	/**
	 * @param tipo the tipo to set
	 */
	public void setTipo(TipoAutoInfracao tipo) {
		this.tipo = tipo;
	}

	/**
	 * Entidade que representa os Técnicos do ÓRGÃO AMBIENTAL que emitiram o Auto de Infração.
	 */
	@OneToMany(mappedBy = "autoInfracao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private List<AutoTecnico> autoTecnicos = new ArrayList<AutoTecnico>();
	
	/**
	 * 
	 */
	public List<AutoTecnico> getAutoTecnicos() {
		return autoTecnicos;
	}

	/**
	 * @param autoTecnicos the autoTecnicos to set
	 */
	public void setAutoTecnicos(List<AutoTecnico> autoTecnicos) {
		this.autoTecnicos = autoTecnicos;
	}
	/**
	 * Representa os Artigos de lei infringidos  a partir do cadastro de Referências Legais
	 */
	@OneToMany(mappedBy = "autoInfracao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private List<AutoInfracaoReferencia> autoInfracaoReferencias = new ArrayList<AutoInfracaoReferencia>();
	
	/**
	 * 
	 */
	public List<AutoInfracaoReferencia> getAutoInfracaoReferencias() {
		return autoInfracaoReferencias;
	}

	public void setAutoInfracaoReferencias(List<AutoInfracaoReferencia> autoInfracaoReferencias) {
		this.autoInfracaoReferencias = autoInfracaoReferencias;
	}

	public SituacaoPagamentoAutoInfracao getSituacaoPagamento() {
		return situacaoPagamento;
	}

	public void setSituacaoPagamento(SituacaoPagamentoAutoInfracao situacaoPagamento) {
		this.situacaoPagamento = situacaoPagamento;
	}

	public Municipio getMunicipioLavratura() {
		return municipioLavratura;
	}

	public void setMunicipioLavratura(Municipio municipioLavratura) {
		this.municipioLavratura = municipioLavratura;
	}

	public Date getDataUltimaAtualizacaoValorMulta() {
		return dataUltimaAtualizacaoValorMulta;
	}

	public void setDataUltimaAtualizacaoValorMulta(
			Date dataUltimaAtualizacaoValorMulta) {
		this.dataUltimaAtualizacaoValorMulta = dataUltimaAtualizacaoValorMulta;
	}

	public Double getValorMultaAtual() {
		return valorMultaAtual;
	}

	public void setValorMultaAtual(Double valorMultaAtual) {
		this.valorMultaAtual = valorMultaAtual;
	}

	public UnidadeMonetaria getUnidadeValorMultaAtual() {
		return unidadeValorMultaAtual;
	}

	public void setUnidadeValorMultaAtual(UnidadeMonetaria unidadeValorMultaAtual) {
		this.unidadeValorMultaAtual = unidadeValorMultaAtual;
	}

	public Double getValorLiquidoCobrar() {
		return valorLiquidoCobrar;
	}

	public void setValorLiquidoCobrar(Double valorLiquidoCobrar) {
		this.valorLiquidoCobrar = valorLiquidoCobrar;
	}

	public Date getDataCriacao() {
		return dataCriacao;
	}

	public void setDataCriacao(Date dataCriacao) {
		this.dataCriacao = dataCriacao;
	}

	public Date getDataDeDisponibilizacaoPorEmail() {
		return dataDeDisponibilizacaoPorEmail;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public void setDataDeDisponibilizacaoPorEmail(Date dataDeDisponibilizacaoPorEmail) {
		this.dataDeDisponibilizacaoPorEmail = dataDeDisponibilizacaoPorEmail;
	}

	public String getDadosDoEnvioDoEmail() {
		this.getDataDeDisponibilizacaoPorEmail();
		Pessoa pessoaFiscalizada = this.getLaudoConstatacao().getFiscalizacao().getPessoaFiscalizada();

		if(pessoaFiscalizada != null){
			PessoaEnderecoCorrespondencia enderecoCorrespondencia = pessoaFiscalizada.getPessoaEnderecoCorrespondenciaAtivo();
			String emailDeCorrespondencia = "";

			if(enderecoCorrespondencia != null){
				emailDeCorrespondencia = ", " +  enderecoCorrespondencia.getEmail();
			}

			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
			String dataDisponibilizacaoPorEmail = "";
			if(this.getDataDeDisponibilizacaoPorEmail() != null ){
				dataDisponibilizacaoPorEmail = formatter.format(this.getDataDeDisponibilizacaoPorEmail());
			}

			return "Encaminhado para o email: " + pessoaFiscalizada.getEmail() + emailDeCorrespondencia + " em " + dataDisponibilizacaoPorEmail;
		}
		return null;
	}

	public boolean isAdicionadoAPauta() {
		return adicionadoAPauta;
	}

	public void setAdicionadoAPauta(boolean adicionadoAPauta) {
		this.adicionadoAPauta = adicionadoAPauta;
	}

	public Double getValorTotalMulta() {
		if (this.getValorMultaAtual() != null && this.getValorMultaAtual() > 0.00) {
			return this.getValorMultaAtual();
		} else
			return this.getValorMulta();
	}
}
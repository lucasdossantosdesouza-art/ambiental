package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.imasul.siriema.domain.SituacaoLaudoConstatacao;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Entidade que representa os Laudos de Constatação emitidos.
 */
@Entity
@Table(name = "f_LaudoConstatacao")
@NamedQueries({
	@NamedQuery(name = "LaudoConstatacao.getOrderedList", query = "SELECT laudo FROM LaudoConstatacao laudo ORDER BY laudo.numero DESC"),
	@NamedQuery(name = "LaudoConstatacao.findAllByFiscalizacao", query = "Select a1 From LaudoConstatacao a1 Where a1.fiscalizacao = :fiscalizacao"),
	@NamedQuery(name = "LaudoConstatacao.findAllByNumero", query = "Select a1 From LaudoConstatacao a1 Where a1.numero LIKE :numero"),
	@NamedQuery(name = "LaudoConstatacao.findAllByPessoaFiscalizada", query = "Select l From LaudoConstatacao l Where l.fiscalizacao.pessoaFiscalizada = :pessoaFiscalizada"),
	@NamedQuery(name = "LaudoConstatacao.findAllByPessoaFiscalizadaSituacao", query = "Select l From LaudoConstatacao l Where l.fiscalizacao.pessoaFiscalizada = :pessoaFiscalizada and l.situacao = :situacao"),
	@NamedQuery(name = "LaudoConstatacao.findAllByPessoaFiscalizadaOuSituacao", query = "Select l From LaudoConstatacao l Where l.fiscalizacao.pessoaFiscalizada = :pessoaFiscalizada and (l.situacao = :situacao or l.id = :laudoConstatacaoId)")
})
@NamedNativeQueries({
	@NamedNativeQuery(name = "LaudoConstatacao.sequenciaLaudoConstatacao", query = "SELECT NEXT VALUE FOR SequenciaLaudoConstatacao")
})
public class LaudoConstatacao extends BaseEntity {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;


	/**
	 * Número de identificação do Laudo de Constatação.Esse número é gerado e atribuído automaticamente pelo sistema no momento da criação do Laudo de Constatação seguindo formatação LC20XX/00000X.
	 */
	private String numero;

	/**
	 * Data e hora de emissão do Laudo de Constatação.
	 */
	@SQLDate(message = "Data/Hora de Emissão - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataHoraEmissao;

	/**
	 * Data que a Pessoa notificada teve ciência do Laudo de Constatação.
	 */
	@SQLDate(message = "Data da Ciência - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCiencia;


	/**
	 * Data e hora da criação do Laudo de Constatação.
	 */
	@SQLDate(message = "Data/Hora de Criação - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCriacao;

	/**
	 * Data e hora do envio do email do Laudo de Constatação.
	 */
	@SQLDate(message = "Data/Hora de envio por email do Laudo de Constatação - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataDeDisponibilizacaoPorEmail;


	/**
	 * Fiscalização vinculada ao Laudo de Constatação.
	 */
	@JoinColumn(name = "fiscalizacao_id")
	@OneToOne(targetEntity = Fiscalizacao.class, cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
	private Fiscalizacao fiscalizacao;

	/**
	 * Situação do Laudo de Constatação.
	 */
	@Column(name = "situacao_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoLaudoConstatacao situacao;

	/**
	 * Centro de Informação do ÓRGÃO AMBIENTAL que emitiu o Laudo de Constatação.
	 */
	@JoinColumn(name = "centroInformacaoEmissor_id")
	@ManyToOne(targetEntity = CentroInformacao.class)
	private CentroInformacao centroInformacaoEmissor;

	/**
	 * Órgão Responsável pela Emissão do Laudo de Constatação.
	 */
	@JoinColumn(name = "orgaoEmissor_id")
	@ManyToOne(targetEntity = Orgao.class)
	private Orgao orgaoEmissor;

	/**
	 *
	 */
	@JoinColumn(name = "municipioLavratura_id")
	@ManyToOne(targetEntity = Municipio.class)
	private Municipio municipioLavratura;

	/**
	 *
	 */

	@Column(name = "codigoDeSeguranca")
	private String codigoDeSeguranca;

	/**
	 *
	 */
	private String codigo;


	@Transient
	private String dadosDoEnvioDoEmail;

	/**
	 *
	 */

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
	public Fiscalizacao getFiscalizacao() {
		return this.fiscalizacao;
	}

	/**
	 *
	 */
	public void setFiscalizacao(Fiscalizacao fiscalizacao) {
		this.fiscalizacao = fiscalizacao;
	}

	/**
	 * Entidade que representa as Notificações emitidas.
	 */
	@OneToMany(mappedBy = "laudoConstatacao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<NotificacaoFiscal> notificacaoFiscais = new ArrayList<NotificacaoFiscal>();

	/**
	 *
	 */
	public List<NotificacaoFiscal> getNotificacaoFiscais() {
		return notificacaoFiscais;
	}

	/**
	 * Entidade que representa os Autos de Infração emitidos.
	 */
	@OneToMany(mappedBy = "laudoConstatacao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<AutoInfracao> autoInfracoes = new ArrayList<AutoInfracao>();

	/**
	 *
	 */
	public List<AutoInfracao> getAutoInfracoes() {
		return autoInfracoes;
	}

	/**
	 *
	 */
	public SituacaoLaudoConstatacao getSituacao() {
		return this.situacao;
	}

	/**
	 *
	 */
	public void setSituacao(SituacaoLaudoConstatacao situacao) {
		this.situacao = situacao;
	}

	/**
	 *
	 */
	public CentroInformacao getCentroInformacaoEmissor() {
		return this.centroInformacaoEmissor;
	}

	/**
	 *
	 */
	public void setCentroInformacaoEmissor(CentroInformacao centroInformacaoEmissor) {
		this.centroInformacaoEmissor = centroInformacaoEmissor;
	}

	/**
	 *
	 */
	public Orgao getOrgaoEmissor() {
		return this.orgaoEmissor;
	}

	/**
	 *
	 */
	public void setOrgaoEmissor(Orgao orgaoEmissor) {
		this.orgaoEmissor = orgaoEmissor;
	}

	/**
	 * Entidade que representa os Laudos de Constatação digitalizados.
	 */
	@OneToMany(mappedBy = "laudoConstatacao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private List<LaudoDigitalizado> laudoDigitalizados = new ArrayList<LaudoDigitalizado>();

	/**
	 *
	 */
	public List<LaudoDigitalizado> getLaudoDigitalizados() {
		return laudoDigitalizados;
	}

	/**
	 * Entidade que representa os Itens de um Laudo de Constatação.
	 */
	@OneToMany(mappedBy = "laudoConstatacao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	@OrderBy("numero ASC")
	private List<ItemLaudoConstatacao> itemLaudoConstatacoes = new ArrayList<ItemLaudoConstatacao>();

	/**
	 *
	 */
	public List<ItemLaudoConstatacao> getItemLaudoConstatacoes() {
		return itemLaudoConstatacoes;
	}

	/**
	 * Entidade que representa os Técnicos do ÓRGÃO AMBIENTAL que emitiram o Laudo de Constatação.
	 */
	@OneToMany(mappedBy = "laudoConstatacao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private List<LaudoTecnico> laudoTecnicos = new ArrayList<LaudoTecnico>();

	/**
	 *
	 */
	public List<LaudoTecnico> getLaudoTecnicos() {
		return laudoTecnicos;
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

	public Municipio getMunicipioLavratura() {
		return municipioLavratura;
	}

	public void setMunicipioLavratura(Municipio municipioLavratura) {
		this.municipioLavratura = municipioLavratura;
	}

	public Date getDataCriacao() {
		return dataCriacao;
	}

	public void setDataCriacao(Date dataCriacao) {
		this.dataCriacao = dataCriacao;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public Date getDataDeDisponibilizacaoPorEmail() {
		return dataDeDisponibilizacaoPorEmail;
	}

	public void setDataDeDisponibilizacaoPorEmail(Date dataDeDisponibilizacaoPorEmail) {
		this.dataDeDisponibilizacaoPorEmail = dataDeDisponibilizacaoPorEmail;
	}

	public String getDadosDoEnvioDoEmail() {
		this.getDataDeDisponibilizacaoPorEmail();
		Pessoa pessoaFiscalizada = this.getFiscalizacao().getPessoaFiscalizada();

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
}
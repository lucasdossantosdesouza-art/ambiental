package br.gov.ms.imasul.siriema.entity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.*;

import br.gov.ms.imasul.siriema.domain.FormaCiencia;
import br.gov.ms.imasul.siriema.domain.SituacaoNotificacao;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Notificações emitidas.
 */
@Entity
@Table(name = "f_NotificacaoFiscal")
@NamedQueries({
	@NamedQuery(name = "NotificacaoFiscal.findAllByLaudoConstatacao", query = "Select a1 From NotificacaoFiscal a1 Where a1.laudoConstatacao = :laudoConstatacao"),
	@NamedQuery(name = "NotificacaoFiscal.findAllByPessoaFiscalizada", query = "Select n1 From NotificacaoFiscal n1 Where n1.laudoConstatacao.fiscalizacao.pessoaFiscalizada = :pessoaFiscalizada"),
	@NamedQuery(name = "NotificacaoFiscal.findAllBySituacao", query = "Select a1 From NotificacaoFiscal a1 Where a1.situacao = :situacao")
})
public class NotificacaoFiscal extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Número de identificação da Notificação.Esse número é gerado e atribuído automaticamente pelo sistema no momento da criação da Notificação seguindo formatação NT20XX/00000X.
	 */
	private String numero;
		
	/**
	 * Data e hora de emissão da Notificação.
	 */
	@SQLDate(message = "Data/Hora de Emissão - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataHoraEmissao;
		
	/**
	 * Data que a Pessoa notificada teve ciência da Notificação.
	 */
	@SQLDate(message = "Data da Ciência - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCiencia;

	/**
	 * Data e hora da criação da Notificação.
	 */
	@SQLDate(message = "Data/Hora de Criação - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCriacao;

	/**
	 * Data e hora do envio do email da Notificação.
	 */
	@SQLDate(message = "Data/Hora de envio por email da Notificação - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataDeDisponibilizacaoPorEmail;

		
	/**
	 * Observações do cumprimento parcial da Notificação.
	 */
	private String observacoes;
		
	/**
	 * Centro de Informação do ÓRGÃO AMBIENTAL que emitiu a Notificação.
	 */
	@JoinColumn(name = "centroInformacaoEmissor_id")
	@ManyToOne(targetEntity = CentroInformacao.class)
	private CentroInformacao centroInformacaoEmissor;
				
	/**
	 * Laudo de Constatação vinculado ao Notificação.
	 */
	@JoinColumn(name = "laudoConstatacao_id")
	@OneToOne(targetEntity = LaudoConstatacao.class)
	private LaudoConstatacao laudoConstatacao;
				
	/**
	 * Órgão Responsável pela Emissão da Notificação.
	 */
	@JoinColumn(name = "orgaoEmissor_id")
	@ManyToOne(targetEntity = Orgao.class)
	private Orgao orgaoEmissor;
				
	/**
	 * Situação da Notificação.
	 */
	@Column(name = "situacao_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoNotificacao situacao;
	
	/**
	 * Identifica a forma pela qual um Notificado tomou ciência de uma Notificação.
	 */
	@Column(name = "formaCiencia_id")
	@Enumerated(EnumType.ORDINAL)
	private FormaCiencia formaCiencia;
	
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

	private String codigo;

	@Transient
	private boolean adicionadoAPauta;

	/**
	 *
	 */

	public String getCodigoDeSeguranca() {
		return codigoDeSeguranca;
	}

	public void setCodigoDeSeguranca(String codigoDeSeguranca) {
		this.codigoDeSeguranca = codigoDeSeguranca;
	}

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
	public Date getDataCiencia() {
		return this.dataCiencia;
	}

	/**
	 * 
	 */
	public void setDataCiencia(Date dataCiencia) {
		this.dataCiencia = dataCiencia;
	}
		
	/**
	 * 
	 */
	public String getObservacoes() {
		return this.observacoes;
	}

	/**
	 * 
	 */
	public void setObservacoes(String observacoes) {
		this.observacoes = observacoes;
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
	 * 
	 */
	public SituacaoNotificacao getSituacao() {
		return this.situacao;
	}

	/**
	 * 
	 */
	public void setSituacao(SituacaoNotificacao situacao) {
		this.situacao = situacao;
	}
	
	/**
	 * 
	 */			
	public FormaCiencia getFormaCiencia() {
		return formaCiencia;
	}

	public void setFormaCiencia(FormaCiencia formaCiencia) {
		this.formaCiencia = formaCiencia;
	}

	/**
	 * Entidade que representa as Notificações digitalizadas.
	 */
	@OneToMany(mappedBy = "notificacaoFiscal", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<NotificacaoDigitalizada> notificacaoDigitalizadas = new ArrayList<NotificacaoDigitalizada>();
	
	/**
	 * 
	 */
	public List<NotificacaoDigitalizada> getNotificacaoDigitalizadas() {
		return notificacaoDigitalizadas;
	}
		
	/**
	 * Entidade que representa as Itens de uma Notificação.
	 */
	@OneToMany(mappedBy = "notificacaoFiscal", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	@OrderBy("numero ASC")
	private List<Nota> notas = new ArrayList<Nota>();

	@Transient
	private String dadosDoEnvioDoEmail;

	/**
	 * 
	 */
	public List<Nota> getNotas() {
		return notas;
	}
		
	/**
	 * Entidade que representa os Técnicos do ÓRGÃO AMBIENTAL que emitiram a Notificação.
	 */
	@OneToMany(mappedBy = "notificacaoFiscal", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<NotificacaoTecnico> notificacaoTecnicos = new ArrayList<NotificacaoTecnico>();
	
	/**
	 * 
	 */
	public List<NotificacaoTecnico> getNotificacaoTecnicos() {
		return notificacaoTecnicos;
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
}
		
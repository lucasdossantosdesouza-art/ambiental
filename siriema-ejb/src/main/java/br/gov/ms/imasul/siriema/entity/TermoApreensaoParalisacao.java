package br.gov.ms.imasul.siriema.entity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.*;

import br.gov.ms.imasul.siriema.domain.NaturezaParalisacao;
import br.gov.ms.imasul.siriema.domain.TipoDoacao;
import br.gov.ms.imasul.siriema.domain.TipoTermo;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que represente os Termos emitidos juntamente com o Auto de Infração quando há apreensão de bens ou paralisação de determinada atividade.
 */
@Entity
@Table(name = "f_TermoApreensaoParalisacao")
@NamedQueries({
	@NamedQuery(name = "TermoApreensaoParalisacao.findAll", query = "Select a1 From TermoApreensaoParalisacao a1 Order By a1.numero DESC"),
	@NamedQuery(name = "TermoApreensaoParalisacao.findAllByTipoTermo",query = "Select a1 From TermoApreensaoParalisacao a1 where a1.tipoTermo= :tipoTermoApreensao AND a1.autoInfracao= :autoInfracaoId Order By a1.numero DESC"),
	@NamedQuery(name = "TermoApreensaoParalisacao.findAllByTermoPai", query = "Select a1 From TermoApreensaoParalisacao a1 " +
						"where a1.termoApreensaoParalisacaoPai.id = :termoApreensaoParalisacaoPaiId"),
	@NamedQuery(name = "TermoApreensaoParalisacao.findAllAutoInfracao",
				query = "select a1 from TermoApreensaoParalisacao a1 where a1.autoInfracao = :autoInfracao")
})
public class TermoApreensaoParalisacao extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Número de identificação do Termo de Apreensão/Paralisação.Esse número é gerado e atribuído automaticamente pelo sistema no momento da criação do Termo seguindo formatação TR20XX/00000X.
	 */
	private String numero;
		
	/**
	 * Número de série do Termo de Apreensão/Paralisação.
	 */
	private String numeroSerie;
		
	/**
	 * Data e hora de emissão do Termo de Apreensão/Paralisação.
	 */
	@SQLDate(message = "Data/Hora de Emissão - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataHoraEmissao;

	/**
	 * Data e hora da criação do Termo de Apreensão/Paralisação.
	 */
	@SQLDate(message = "Data/Hora de Criação - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCriacao;

	/**
	 * Data e hora do envio do email do Termo de Apreensão/Paralisação.
	 */
	@SQLDate(message = "Data/Hora de envio por email do Termo de Apreensão/Paralisação - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataDeDisponibilizacaoPorEmail;

	/**
	 * Local de apreensão ou paralisação.
	 */
	private String local;

	/**
	 * Nome do Contato
	 */
	private String nomeContato;

	/**
	 * Telefone do Contato
	 */
	private String telefoneContato;
		
	/**
	 * Valor Atribuído aos Bens Apreendidos.
	 */
	private Double valorAtribuido;
		
	/**
	 * Justificativa da paralisação.
	 */
	private String justificativa;
		
	/**
	 * Nome da Primeira Testemunha.
	 */
	private String primeiraTestemunha;
		
	/**
	 * CPF da Primeira Testemunha.
	 */
	private String cpfPrimeiraTestemunha;
		
	/**
	 * Nome da Segunda Testemunha.
	 */
	private String segundaTestemunha;
		
	/**
	 * CPF da Segunda Testemunha.
	 */
	private String cpfSegundaTestemunha;
		
	/**
	 * Atividade Principal.
	 */
	private String atividadePrincipal;

	/**
	 * Atividade Paralisada.
	 */
	private String atividadeParalisada;

	/**
	 * Latitude.
	 */
	private String latitude;

	/**
	 * Longitude.
	 */
	private String longitude;

	/**
	 * Código gerado pelo APP.
	 */
	private String codigo;

	/**
	 * Projecao.
	 */
	@JoinColumn(name = "projecao_id")
	@ManyToOne(targetEntity = Projecao.class)
	private Projecao projecao;

	/**
	 * Município vinculado ao Termo de Apreensão/Paralisação.
	 */
	@JoinColumn(name = "municipioApreensao_id")
	@ManyToOne(targetEntity = Municipio.class)
	private Municipio municipioApreensao;
		
	/**
	 * Auto de Infração vinculado ao Termo de Apreensão/Paralisação.
	 */
	@JoinColumn(name = "autoInfracao_id")
	@ManyToOne(targetEntity = AutoInfracao.class)
	private AutoInfracao autoInfracao;
				
	/**
	 * Pessoa física, jurídica ou técnico responsável pela guarda dos Bens Apreendidos.
	 */
	@JoinColumn(name = "responsavel_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa responsavel;
				
	/**
	 * Natureza da Paralisação do Termo.
	 */
	@Column(name = "naturezaParalisacao_id")
	@Enumerated(EnumType.ORDINAL)
	private NaturezaParalisacao naturezaParalisacao;
				
	/**
	 * Tipo do Termo de Apreensão/Paralisação.
	 */
	@Column(name = "tipoTermo_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoTermo tipoTermo;

	/**
	 * Tipo da Doação de Apreensão/Paralisação.
	 */
	@Column(name = "tipoDoacao_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoDoacao tipoDoacao;

	/**
	 * Termo de Apreensão/Paralisação pai.
	 */
	@ManyToOne
	@JoinColumn(name = "termoApreensaoParalisacaoPai_id")
	private TermoApreensaoParalisacao termoApreensaoParalisacaoPai;

	/**
	 * Animais Soltura.
	 */
	@OneToMany(mappedBy = "termoApreensaoParalisacao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private List<AnimalSoltura> animaisSoltura = new ArrayList<>();

	/**
	 * Termo Apreensão Técnico.
	 */
	@OneToMany(mappedBy = "termoApreensaoParalisacao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private List<TermoApreensaoTecnico> termosTecnicos = new ArrayList<>();

	/**
	 * Entidade que representa os Bens Apreendidos nas Fiscalizações ambientais realizadas no estado.
	 */
	@OneToMany(mappedBy = "termoApreensaoParalisacao", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
	private List<BemApreendido> bemApreendidos = new ArrayList<BemApreendido>();


	@ManyToOne
	@JoinColumn(name = "laudoConstatacao_id")
    private LaudoConstatacao laudoConstatacao;

	@OneToMany(mappedBy = "termoApreensaoParalisacao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<TermoAssinaturaFiscal> assinaturasTermo = new ArrayList<>();

	@Column(name = "codigoDeSeguranca")
	private String codigoDeSeguranca;

	@Transient
	private String dadosDoEnvioDoEmail;

	public List<TermoAssinaturaFiscal> getAssinaturasTermo() {
		return assinaturasTermo;
	}

	public void setAssinaturasTermo(List<TermoAssinaturaFiscal> assinaturasTermo) {
		this.assinaturasTermo = assinaturasTermo;
	}

	public String getCodigoDeSeguranca() { return codigoDeSeguranca; }

	public void setCodigoDeSeguranca(String codigoDeSeguranca) { this.codigoDeSeguranca = codigoDeSeguranca; }

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public String getNumeroSerie() {
		return numeroSerie;
	}

	public void setNumeroSerie(String numeroSerie) {
		this.numeroSerie = numeroSerie;
	}

	public Date getDataHoraEmissao() {
		return dataHoraEmissao;
	}

	public void setDataHoraEmissao(Date dataHoraEmissao) {
		this.dataHoraEmissao = dataHoraEmissao;
	}

	public String getLocal() {
		return local;
	}

	public void setLocal(String local) {
		this.local = local;
	}

	public String getNomeContato() {
		return nomeContato;
	}

	public void setNomeContato(String nomeContato) {
		this.nomeContato = nomeContato;
	}

	public String getTelefoneContato() {
		return telefoneContato;
	}

	public void setTelefoneContato(String telefoneContato) {
		this.telefoneContato = telefoneContato;
	}

	public Double getValorAtribuido() {
		return valorAtribuido;
	}

	public void setValorAtribuido(Double valorAtribuido) {
		this.valorAtribuido = valorAtribuido;
	}

	public String getJustificativa() {
		return justificativa;
	}

	public void setJustificativa(String justificativa) {
		this.justificativa = justificativa;
	}

	public String getPrimeiraTestemunha() {
		return primeiraTestemunha;
	}

	public void setPrimeiraTestemunha(String primeiraTestemunha) {
		this.primeiraTestemunha = primeiraTestemunha;
	}

	public String getCpfPrimeiraTestemunha() {
		return cpfPrimeiraTestemunha;
	}

	public void setCpfPrimeiraTestemunha(String cpfPrimeiraTestemunha) {
		this.cpfPrimeiraTestemunha = cpfPrimeiraTestemunha;
	}

	public String getSegundaTestemunha() {
		return segundaTestemunha;
	}

	public void setSegundaTestemunha(String segundaTestemunha) {
		this.segundaTestemunha = segundaTestemunha;
	}

	public String getCpfSegundaTestemunha() {
		return cpfSegundaTestemunha;
	}

	public void setCpfSegundaTestemunha(String cpfSegundaTestemunha) {
		this.cpfSegundaTestemunha = cpfSegundaTestemunha;
	}

	public String getAtividadePrincipal() {
		return atividadePrincipal;
	}

	public void setAtividadePrincipal(String atividadePrincipal) {
		this.atividadePrincipal = atividadePrincipal;
	}

	public String getAtividadeParalisada() {
		return atividadeParalisada;
	}

	public void setAtividadeParalisada(String atividadeParalisada) {
		this.atividadeParalisada = atividadeParalisada;
	}

	public String getLatitude() {
		return latitude;
	}

	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}

	public String getLongitude() {
		return longitude;
	}

	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public Projecao getProjecao() {
		return projecao;
	}

	public void setProjecao(Projecao projecao) {
		this.projecao = projecao;
	}

	public Municipio getMunicipioApreensao() {
		return municipioApreensao;
	}

	public void setMunicipioApreensao(Municipio municipioApreensao) {
		this.municipioApreensao = municipioApreensao;
	}

	public AutoInfracao getAutoInfracao() {
		return autoInfracao;
	}

	public void setAutoInfracao(AutoInfracao autoInfracao) {
		this.autoInfracao = autoInfracao;
	}

	public Pessoa getResponsavel() {
		return responsavel;
	}

	public void setResponsavel(Pessoa responsavel) {
		this.responsavel = responsavel;
	}

	public NaturezaParalisacao getNaturezaParalisacao() {
		return naturezaParalisacao;
	}

	public void setNaturezaParalisacao(NaturezaParalisacao naturezaParalisacao) {
		this.naturezaParalisacao = naturezaParalisacao;
	}

	public TipoTermo getTipoTermo() {
		return tipoTermo;
	}

	public void setTipoTermo(TipoTermo tipoTermo) {
		this.tipoTermo = tipoTermo;
	}

	public TipoDoacao getTipoDoacao() {
		return tipoDoacao;
	}

	public void setTipoDoacao(TipoDoacao tipoDoacao) {
		this.tipoDoacao = tipoDoacao;
	}

	public TermoApreensaoParalisacao getTermoApreensaoParalisacaoPai() {
		return termoApreensaoParalisacaoPai;
	}

	public void setTermoApreensaoParalisacaoPai(TermoApreensaoParalisacao termoApreensaoParalisacaoPai) {
		this.termoApreensaoParalisacaoPai = termoApreensaoParalisacaoPai;
	}

	public List<AnimalSoltura> getAnimaisSoltura() {
		return animaisSoltura;
	}

	public List<TermoApreensaoTecnico> getTermosTecnicos() {
		return termosTecnicos;
	}

	public List<BemApreendido> getBemApreendidos() {
		return bemApreendidos;
	}

	public void setAnimaisSoltura(List<AnimalSoltura> animaisSoltura) {
		this.animaisSoltura = animaisSoltura;
	}

	public void setTermosTecnicos(List<TermoApreensaoTecnico> termosTecnicos) {
		this.termosTecnicos = termosTecnicos;
	}

	public void setBemApreendidos(List<BemApreendido> bemApreendidos) {
		this.bemApreendidos = bemApreendidos;
	}

	public LaudoConstatacao getLaudoConstatacao() {
		return laudoConstatacao;
	}

	public void setLaudoConstatacao(LaudoConstatacao laudoConstatacao) {
		this.laudoConstatacao = laudoConstatacao;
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

	public void setDataDeDisponibilizacaoPorEmail(Date dataDeDisponibilizacaoPorEmail) {
		this.dataDeDisponibilizacaoPorEmail = dataDeDisponibilizacaoPorEmail;
	}

	public String getDadosDoEnvioDoEmail() {
		this.getDataDeDisponibilizacaoPorEmail();
		Pessoa pessoaFiscalizada = this.laudoConstatacao.getFiscalizacao().getPessoaFiscalizada();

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

}
		
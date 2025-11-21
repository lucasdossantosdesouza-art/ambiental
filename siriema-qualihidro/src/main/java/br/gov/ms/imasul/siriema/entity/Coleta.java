package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.imasul.siriema.domain.CondicaoVegetacao;
import br.gov.ms.imasul.siriema.domain.SituacaoColeta;
import br.gov.ms.imasul.siriema.domain.VolumeAgua;
import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * Entidade que representa a Coleta, definida como o Monitoramento de um Ponto de Monitoramento.
 */
@Entity
@Table(name = "f_Coleta")
@NamedQueries({
	@NamedQuery(name = "Coleta.findAllByPlanoMonitoramento", query = "Select a1 From Coleta a1 Left Join a1.pontoMonitoramento a2 Where a1.planoMonitoramento = :planoMonitoramento " +
			" Order By a1.ordem, a2.numero ASC"),
	@NamedQuery(name = "Coleta.findByPlanoPontoMonitoramento", query = "Select a1 From Coleta a1 Where a1.planoMonitoramento = :planoMonitoramento " +
			"and a1.pontoMonitoramento = :pontoMonitoramento"),
	@NamedQuery(name = "Coleta.findById", query = "Select a1 From Coleta a1 Where a1.id = :id"),
	@NamedQuery(name = "Coleta.findAllParametroLaboratorioByPlanoMonitoramento", query = "Select c From Coleta c Left Join c.pontoMonitoramento p " +
			"Where c.planoMonitoramento = :planoMonitoramento and c.id In " +
			"(Select cpm.coleta.id From ColetaParametroMonitoramento cpm Where cpm.parametroMonitoramento.determinacaoValor = :determinacaoValor)" +
			" Order By c.ordem, p.numero ASC"),
	@NamedQuery(name = "Coleta.findAllByPlanoAutorizado", query = "Select a1 From Coleta a1 Where a1.planoMonitoramento.situacao = :situacaoAutorizado Order by a1.numero desc")
})
public class Coleta extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Número de identificação da Coleta.Esse número é gerado e atribuído automaticamente pelo sistema no momento da autorização do Plano de Monitoramento que a Coleta está  incluída.
	 */
	private String numero;
		
	/**
	 * Data e hora de realização da Coleta.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataHoraRealizacao;
		
	/**
	 * Identifica se choveu no momento da Coleta.
	 */
	private Boolean chuvaMomento;
		
	/**
	 * Identifica se choveu nas últimas 24h no local da Coleta.
	 */
	private Boolean chuva24h;

	/**
	 * Data e hora de registro do recebimento ou da justificativa da Coleta no sitema.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataHoraRegistro;
		
	/**
	 * Equipamentos utilizados na Coleta.
	 */
	private String equipamentosUtilizados;
		
	/**
	 * Observações da Coleta.
	 */
	private String observacoes;
		
	/**
	 * Justificativa para caso a Coleta não tenha sido realizada.
	 */
	private String justificativa;
		
	/**
	 * Arquivo correspondente à Ficha de Coleta digitalizada.
	 */
	private String fichaDigitalizada;
		
	/**
	 * Identifica a ordem de coleta dos Pontos de Monitoramento do Plano de Monitoramento.
	 */
	private Integer ordem;

	@Transient
	private Boolean selecionada;

	/**
	 * Identifica a condição da vegetação na margem direita do local da Coleta.
	 */
	@Column(name = "condicaoMargemDireita_id")
	@Enumerated(EnumType.ORDINAL)
	private CondicaoVegetacao condicaoMargemDireita;
				
	/**
	 * Identifica a condição da vegetação na margem direita do local da Coleta.
	 */
	@Column(name = "condicaoMargemEsquerda_id")
	@Enumerated(EnumType.ORDINAL)
	private CondicaoVegetacao condicaoMargemEsquerda;
				
	/**
	 * Plano de Monitoramento em que a Coleta foi agendada.
	 */
	@JoinColumn(name = "planoMonitoramento_id")
	@ManyToOne(targetEntity = PlanoMonitoramento.class)
	private PlanoMonitoramento planoMonitoramento;
				
	/**
	 * Ponto de Monitoramento de realização da Coleta.
	 */
	@JoinColumn(name = "pontoMonitoramento_id")
	@ManyToOne(targetEntity = PontoMonitoramento.class)
	private PontoMonitoramento pontoMonitoramento;
				
	/**
	 * Identifica a Pessoa responsável por realizar a Coleta quando a Unidade Coletadora for de Terceiros.
	 */
	@JoinColumn(name = "responsavelColeta_id")
	@ManyToOne(targetEntity = PessoaFisica.class)
	private PessoaFisica responsavelColeta;
				
	/**
	 * Identifica a Situação da Coleta.
	 */
	@Column(name = "situacao_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoColeta situacao;
				
	/**
	 * Técnico do ÓRGÃO AMBIENTAL responsável pelo registro do recebimento ou justificativa da Coleta no sistema.
	 */
	@JoinColumn(name = "tecnicoRegistro_id")
	@ManyToOne(targetEntity = PessoaFisica.class)
	private PessoaFisica tecnicoRegistro;
				
	/**
	 * Identifica a Unidade Coletora quando o responsável pela Coleta são Terceiros.
	 */
	@JoinColumn(name = "unidadeColetora_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa unidadeColetora;
				
	/**
	 * Identifica o volume de água do Corpo D'água no momento da Coleta.
	 */
	@Column(name = "volumeAgua_id")
	@Enumerated(EnumType.ORDINAL)
	private VolumeAgua volumeAgua;
	
	@Transient
	private UUID uuid;

	public Coleta() {
		uuid = UUID.randomUUID();
		situacao = SituacaoColeta.PENDENTE;
	}
	
	public Coleta(PontoMonitoramento pontoMonitoramento) {
		this();
		this.pontoMonitoramento = pontoMonitoramento;
	}
	
	public UUID getUuid() {
		return uuid;
	}

	public void setUuid(UUID uuid) {
		this.uuid = uuid;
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
	public Date getDataHoraRealizacao() {
		return this.dataHoraRealizacao;
	}

	/**
	 * 
	 */
	public void setDataHoraRealizacao(Date dataHoraRealizacao) {
		this.dataHoraRealizacao = dataHoraRealizacao;
	}
		
	/**
	 * 
	 */
	public Boolean getChuvaMomento() {
		return this.chuvaMomento;
	}

	/**
	 * 
	 */
	public void setChuvaMomento(Boolean chuvaMomento) {
		this.chuvaMomento = chuvaMomento;
	}
		
	/**
	 * 
	 */
	public Boolean getChuva24h() {
		return this.chuva24h;
	}

	/**
	 * 
	 */
	public void setChuva24h(Boolean chuva24h) {
		this.chuva24h = chuva24h;
	}
		
	/**
	 * 
	 */
	public Date getDataHoraRegistro() {
		return this.dataHoraRegistro;
	}

	/**
	 * 
	 */
	public void setDataHoraRegistro(Date dataHoraRegistro) {
		this.dataHoraRegistro = dataHoraRegistro;
	}
		
	/**
	 * 
	 */
	public String getEquipamentosUtilizados() {
		return this.equipamentosUtilizados;
	}

	/**
	 * 
	 */
	public void setEquipamentosUtilizados(String equipamentosUtilizados) {
		this.equipamentosUtilizados = equipamentosUtilizados;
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
	public String getJustificativa() {
		return this.justificativa;
	}

	/**
	 * 
	 */
	public void setJustificativa(String justificativa) {
		this.justificativa = justificativa;
	}
		
	/**
	 * 
	 */
	public String getFichaDigitalizada() {
		return this.fichaDigitalizada;
	}

	/**
	 * 
	 */
	public void setFichaDigitalizada(String fichaDigitalizada) {
		this.fichaDigitalizada = fichaDigitalizada;
	}
		
	/**
	 * 
	 */
	public Integer getOrdem() {
		return this.ordem;
	}

	/**
	 * 
	 */
	public void setOrdem(Integer ordem) {
		this.ordem = ordem;
	}
		
	/**
	 * 
	 */
	public CondicaoVegetacao getCondicaoMargemDireita() {
		return this.condicaoMargemDireita;
	}

	/**
	 * 
	 */
	public void setCondicaoMargemDireita(CondicaoVegetacao condicaoMargemDireita) {
		this.condicaoMargemDireita = condicaoMargemDireita;
	}
					
	/**
	 * 
	 */
	public CondicaoVegetacao getCondicaoMargemEsquerda() {
		return this.condicaoMargemEsquerda;
	}

	/**
	 * 
	 */
	public void setCondicaoMargemEsquerda(CondicaoVegetacao condicaoMargemEsquerda) {
		this.condicaoMargemEsquerda = condicaoMargemEsquerda;
	}
					
	/**
	 * 
	 */
	public PlanoMonitoramento getPlanoMonitoramento() {
		return this.planoMonitoramento;
	}

	/**
	 * 
	 */
	public void setPlanoMonitoramento(PlanoMonitoramento planoMonitoramento) {
		this.planoMonitoramento = planoMonitoramento;
	}
					
	/**
	 * 
	 */
	public PontoMonitoramento getPontoMonitoramento() {
		return this.pontoMonitoramento;
	}

	/**
	 * 
	 */
	public void setPontoMonitoramento(PontoMonitoramento pontoMonitoramento) {
		this.pontoMonitoramento = pontoMonitoramento;
	}
					
	/**
	 * 
	 */
	public PessoaFisica getResponsavelColeta() {
		return this.responsavelColeta;
	}

	/**
	 * 
	 */
	public void setResponsavelColeta(PessoaFisica responsavelColeta) {
		this.responsavelColeta = responsavelColeta;
	}
					
	/**
	 * 
	 */
	public SituacaoColeta getSituacao() {
		return this.situacao;
	}

	/**
	 * 
	 */
	public void setSituacao(SituacaoColeta situacao) {
		this.situacao = situacao;
	}
					
	/**
	 * 
	 */
	public PessoaFisica getTecnicoRegistro() {
		return this.tecnicoRegistro;
	}

	/**
	 * 
	 */
	public void setTecnicoRegistro(PessoaFisica tecnicoRegistro) {
		this.tecnicoRegistro = tecnicoRegistro;
	}
					
	/**
	 * 
	 */
	public Pessoa getUnidadeColetora() {
		return this.unidadeColetora;
	}

	/**
	 * 
	 */
	public void setUnidadeColetora(Pessoa unidadeColetora) {
		this.unidadeColetora = unidadeColetora;
	}
					
	/**
	 * 
	 */
	public VolumeAgua getVolumeAgua() {
		return this.volumeAgua;
	}

	/**
	 * 
	 */
	public void setVolumeAgua(VolumeAgua volumeAgua) {
		this.volumeAgua = volumeAgua;
	}
					
	/**
	 * Entidade que representa as Amostras da Coleta.
	 */
	@OneToMany(mappedBy = "coleta", cascade = { CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	@OrderBy("ordem")
	private List<Amostra> amostras = new ArrayList<Amostra>();
	
	/**
	 * 
	 */
	public List<Amostra> getAmostras() {
		return amostras;
	}
	
	public void setAmostras(List<Amostra> amostras) {
		this.amostras = amostras;
	}
		
	/**
	 * Entidade que representa as Imagens incluídas na Galeria de Fotos da Coleta.
	 */
	@OneToMany(mappedBy = "coleta", cascade = { CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private List<ColetaImagem> coletaImagems = new ArrayList<ColetaImagem>();
	
	/**
	 * 
	 */
	public List<ColetaImagem> getColetaImagems() {
		return coletaImagems;
	}
	
	public void setColetaImagems(List<ColetaImagem> coletaImagems) {
		this.coletaImagems = coletaImagems;
	}
		
	/**
	 * Entidade que representa os Parâmetros de Monitoramento selecionados para Coleta.
	 */
	@OneToMany(mappedBy = "coleta", cascade = { CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private List<ColetaParametroMonitoramento> coletaParametroMonitoramentos = new ArrayList<ColetaParametroMonitoramento>();
	
	/**
	 * 
	 */
	public List<ColetaParametroMonitoramento> getColetaParametroMonitoramentos() {
		return coletaParametroMonitoramentos;
	}
	
	public void setColetaParametroMonitoramentos(
			List<ColetaParametroMonitoramento> coletaParametroMonitoramentos) {
		this.coletaParametroMonitoramentos = coletaParametroMonitoramentos;
	}
		
	/**
	 * Entidade que representa as Demandas atendidas pela Coleta.
	 */
	@OneToMany(mappedBy = "coleta", cascade = { CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private List<ColetaDemanda> coletaDemandas = new ArrayList<ColetaDemanda>();
	
	/**
	 * 
	 */
	public List<ColetaDemanda> getColetaDemandas() {
		return coletaDemandas;
	}
	
	public void setColetaDemandas(List<ColetaDemanda> coletaDemandas) {
		this.coletaDemandas = coletaDemandas;
	}
		
	/**
	 * Entidade que representa os Técnicos do ÓRGÃO AMBIENTAL responsáveis por realizar a Coleta.
	 */
	@OneToMany(mappedBy = "coleta", cascade = { CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private List<ColetaTecnico> coletaTecnicos = new ArrayList<ColetaTecnico>();
	
	/**
	 * 
	 */
	public List<ColetaTecnico> getColetaTecnicos() {
		return coletaTecnicos;
	}

	public void setColetaTecnicos(List<ColetaTecnico> coletaTecnicos) {
		this.coletaTecnicos = coletaTecnicos;
	}

	public Boolean getSelecionada() {
		return selecionada;
	}

	public void setSelecionada(Boolean selecionada) {
		this.selecionada = selecionada;
	}
}
		
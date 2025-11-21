package br.gov.ms.imasul.siriema.entity;

import static javax.persistence.DiscriminatorType.STRING;
import static javax.persistence.InheritanceType.JOINED;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.*;

import org.eclipse.persistence.annotations.Customizer;

import br.gov.ms.sgi.crud.customizer.JPAInheritanceCustomizer;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * 
 */
@Entity
@Table( name = "f_Processo" )
@AttributeOverride(name = "id", column = @Column(name = "pkProcesso"))
@Inheritance(strategy = JOINED)
@DiscriminatorColumn(name = "DTYPE", discriminatorType = STRING, length = 5)
@DiscriminatorValue(value = "proce")
@Customizer(JPAInheritanceCustomizer.class)
@NamedQueries({
	@NamedQuery(name = "Processo.findByNumero", query = "Select p From Processo p Where p.numero = :numero "),
	@NamedQuery(name = "Processo.findAllByEmpreendimento", query = "Select p From Processo p Where p.empreendimento = :empreendimento "),
	@NamedQuery(name = "Processo.findAllByNumeroLicenca", query = "Select distinct l.processo From Licenca l Where l.numeracaoAnual = :numeroLicenca " +
																  "and l.processo.tipoProcesso.sigla = 'TERMO' and l.situacao = br.gov.ms.imasul.siriema.domain.SituacaoLicenca.EMITIDA"),
	@NamedQuery(name = "Processo.findNomeBlocoDetalhamentoByIdProcesso", query = "SELECT processoEmpreendimentoDetalhamento.blocoDetalhamento " +
			" FROM Processo p JOIN p.tipoProcesso tp JOIN p.empreendimento e"+
			"	JOIN e.tipoEmpreendimento te"+
			"	JOIN tp.tipoProcessoTipoEmpreendimentos tipoProcessoTipoEmpreendimentos "+
			"	JOIN tipoProcessoTipoEmpreendimentos.processoEmpreendimentoDetalhamentos processoEmpreendimentoDetalhamento "+
			"	JOIN processoEmpreendimentoDetalhamento.blocoDetalhamento blocoDetalhamento"+
			"		WHERE " +
			"	tp.id = tipoProcessoTipoEmpreendimentos.tipoProcesso.id " +
			"	AND te.id = tipoProcessoTipoEmpreendimentos.tipoEmpreendimento.id" +
			"	AND blocoDetalhamento.id IN " +
			"(SELECT bdAux.id"+
			"				FROM BlocoDetalhamento bdAux"+
			"				WHERE bdAux.model IN ('ExploracaoVegetal', 'SupressaoVegetal',  'AproveitamentoLenhoso', 'AproveitamentoLenhosoAAVencida','SupressaoVegetalFaixaServidao')" +
			"			 )"+
			"		AND p.id LIKE :pkProcesso"),
		@NamedQuery(name = "Processo.findProcessoByEmpreendimento",
				query = "SELECT pr from Processo pr where pr.empreendimento = :empreendimento AND pr.statusProcesso =  br.gov.ms.imasul.siriema.entity.Processo.StatusProcesso.Ativo"),
		@NamedQuery( name = "Processo.findProcessoLicenciamentoByCar",
				query = "Select pr From Processo pr, Empreendimento emp, CAR c, TipoProcesso tp " +
						"Where pr.empreendimento = emp " +
						"and emp.car = c " +
						"and pr.tipoProcesso = tp " +
						"and c = :car " +
						"and tp.emissaoLicenca = br.gov.ms.imasul.siriema.domain.EmissaoLicenca.MANUAL " +
						"and pr.dataFormacao is not null" ),
		@NamedQuery(name = "Processo.findProcessosVinculadosByCar",
				query = "Select pr From Processo pr " +
						"Join pr.empreendimento e " +
						"Join e.car c Where e.car.id = :car " ),
		@NamedQuery(name = "Processo.findProcessosConcluidosByCar",
				query = "Select pr from Processo pr " +
                        "Join pr.empreendimento e " +
                        "Join e.car c Where e.car.id = :car " +
                        "and pr.id in ( " +
						"Select l.processo.id from Licenca l " +
						"where l.situacao in (br.gov.ms.imasul.siriema.domain.SituacaoLicenca.EMITIDA, br.gov.ms.imasul.siriema.domain.SituacaoLicenca.SUSPENSA))"),
        @NamedQuery(name = "Processo.findProcessosEmAndamentoByCar",
                query = "Select pr from Processo pr " +
                        "Join pr.empreendimento e " +
                        "Join e.car c Where e.car.id = :car " +
                        "and pr.id in ( " +
                        "Select l.processo.id from Licenca l " +
                        "where l.situacao not in (br.gov.ms.imasul.siriema.domain.SituacaoLicenca.EMITIDA, br.gov.ms.imasul.siriema.domain.SituacaoLicenca.SUSPENSA))")
})
public class Processo extends BaseEntity {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Número do processo..
	 */
	private String numero;

	/**
	 * Numero spi (Sistema de Protocolo Integrado do Estado)
	 */
	private String spi;

	/**
	 * Data de Formação do Processo
	 */
	@Temporal( TemporalType.TIMESTAMP )
	private Date dataFormacao;

	/**
	 * Status do Processo
	 */
	@Enumerated( EnumType.ORDINAL )
	private StatusProcesso statusProcesso = StatusProcesso.Ativo;

	/**
	 * ENUM do Status do Processo (Para permitir Exclusão de Um PRÉ-PROCESSO) 0
	 * = Inativo 1 = Ativo
	 */
	public enum StatusProcesso {
		Inativo, Ativo
	};

	@Enumerated(EnumType.ORDINAL)
	private StatusPagamento statusPagamento;
	
	public enum StatusPagamento{
		Em_Aberto("Em Aberto"), Pago ("Pago"), Isento("Isento");
		private String nome;
		
		private StatusPagamento(String nome){
			this.setNome(nome);
		}

		public String getNome() {
			return nome;
		}

		public void setNome(String nome) {
			this.nome = nome;
		}
	};
	
	
	/**
	 * Define o objeto de referencia.
	 */
	
	@ManyToOne( targetEntity = Empreendimento.class )
	@JoinColumn( name = "fkEmpreendimento" )
	private Empreendimento empreendimento;

	/**
	 * Define o objeto de referencia.
	 */
	
	@ManyToOne( targetEntity = TipoProcesso.class )
	@JoinColumn( name = "fkTipoProcesso" )
	private TipoProcesso tipoProcesso;

	/**
	 * Define o objeto de referencia.
	 */
	
	@ManyToOne( targetEntity = Caminho.class )
	@JoinColumn( name = "fkCaminho" )
	private Caminho caminho;

	@OneToMany(mappedBy = "processo", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
	private List<PessoaProcesso> processoAdministrativoParticipes = new ArrayList<PessoaProcesso>();

	/**
	 * 
	 */
	private Boolean cienciaAlteracaoNome;

	@OneToMany(mappedBy = "processo", cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
	private List<ProcessoDocumento> processoAdministrativoDocumentos = new ArrayList<ProcessoDocumento>();

	@OneToMany(mappedBy = "processo")
	private List<LicenciamentoAmbiental> licenciamentoAmbiental = new ArrayList<LicenciamentoAmbiental>();
	
	/**
	 * 
	 */
	public Boolean getCienciaAlteracaoNome() {
		return this.cienciaAlteracaoNome;
	}

	/**
	 * 
	 */
	public void setCienciaAlteracaoNome(Boolean cienciaAlteracaoNome) {
		this.cienciaAlteracaoNome = cienciaAlteracaoNome;
	}
	
	/**
	 * @return the pkProcesso
	 */
	public Integer getPkProcesso() {
		return id;
	}

	/**
	 * @param pkProcesso the pkProcesso to set
	 */
	public void setPkProcesso(Integer pkProcesso) {
		this.id = pkProcesso;
	}

	/**
	 * @return the numero
	 */
	public String getNumero() {
		return numero;
	}

	/**
	 * @param numero the numero to set
	 */
	public void setNumero(String numero) {
		this.numero = numero;
	}

	/**
	 * @return the spi
	 */
	public String getSpi() {
		return spi;
	}

	/**
	 * @param spi the spi to set
	 */
	public void setSpi(String spi) {
		this.spi = spi;
	}

	/**
	 * @return the dataFormacao
	 */
	public Date getDataFormacao() {
		return dataFormacao;
	}

	/**
	 * @param dataFormacao the dataFormacao to set
	 */
	public void setDataFormacao(Date dataFormacao) {
		this.dataFormacao = dataFormacao;
	}

	/**
	 * @return the statusProcesso
	 */
	public StatusProcesso getStatusProcesso() {
		return statusProcesso;
	}

	/**
	 * @param statusProcesso the statusProcesso to set
	 */
	public void setStatusProcesso(StatusProcesso statusProcesso) {
		this.statusProcesso = statusProcesso;
	}

	/**
	 * @return the statusPagamento
	 */
	public StatusPagamento getStatusPagamento() {
		return statusPagamento;
	}

	/**
	 * @param statusPagamento the statusPagamento to set
	 */
	public void setStatusPagamento(StatusPagamento statusPagamento) {
		this.statusPagamento = statusPagamento;
	}

	/**
	 * @return the empreendimento
	 */
	public Empreendimento getEmpreendimento() {
		return empreendimento;
	}

	/**
	 * @param empreendimento the empreendimento to set
	 */
	public void setEmpreendimento(Empreendimento empreendimento) {
		this.empreendimento = empreendimento;
	}

	/**
	 * @return the tipoProcesso
	 */
	public TipoProcesso getTipoProcesso() {
		return tipoProcesso;
	}

	/**
	 * @param tipoProcesso the tipoProcesso to set
	 */
	public void setTipoProcesso(TipoProcesso tipoProcesso) {
		this.tipoProcesso = tipoProcesso;
	}

	/**
	 * @return the caminho
	 */
	public Caminho getCaminho() {
		return caminho;
	}

	/**
	 * @param caminho the caminho to set
	 */
	public void setCaminho(Caminho caminho) {
		this.caminho = caminho;
	}

	/**
	 * @return the pessoa
	 */
	public Pessoa getPessoa() {
		return pessoa;
	}

	/**
	 * @param pessoa the pessoa to set
	 */
	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Pessoa.class )
	@JoinColumn( name = "fkPessoa" )
	private Pessoa pessoa;

	public List<PessoaProcesso> getProcessoAdministrativoParticipes() {
		return processoAdministrativoParticipes;
	}

	public void setProcessoAdministrativoParticipes(List<PessoaProcesso> processoAdministrativoParticipes) {
		this.processoAdministrativoParticipes = processoAdministrativoParticipes;
	}

	public List<ProcessoDocumento> getProcessoAdministrativoDocumentos() {
		return processoAdministrativoDocumentos;
	}

	public void setProcessoAdministrativoDocumentos(List<ProcessoDocumento> processoAdministrativoDocumentos) {
		this.processoAdministrativoDocumentos = processoAdministrativoDocumentos;
	}

	public List<LicenciamentoAmbiental> getLicenciamentoAmbiental() {
		return licenciamentoAmbiental;
	}

}
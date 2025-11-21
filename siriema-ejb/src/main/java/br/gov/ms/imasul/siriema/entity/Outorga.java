package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.*;

import br.gov.ms.imasul.siriema.domain.CategoriaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.domain.SituacaoOutorga;
import br.gov.ms.imasul.siriema.domain.SituacaoPagamentoProcesso;
import br.gov.ms.imasul.siriema.domain.SituacaoPortariaOutorga;
import br.gov.ms.imasul.siriema.domain.SituacaoRelatorioOutorga;
import br.gov.ms.imasul.siriema.domain.TipoDesativacaoPoco;
import br.gov.ms.sgi.crud.annotation.SQLDate;

/**
 * Entidade que representa um Processo de Outorga de Uso de Água.
 */
@Entity
@Table(name = "f_ProcessoOutorga")
@DiscriminatorValue(value = "outor")
@NamedQueries({
	@NamedQuery(name = "Outorga.findByNumero", query = "Select o From Outorga o where o.numero = :numero"),
	@NamedQuery(name = "Outorga.findMinhaPauta", query = "Select o From Outorga o "
			+ "Where o.situacaoOutorga In :situacaoOutorga"
			+" And o.situacaoProcesso = :situacaoProcesso"
			+" And o.tramitacaoAtual.tecnico = :tecnico"
			+" Order By o.dataCriacao"),
	@NamedQuery(name = "Outorga.findAllBySituacoesRelatorio", query = "Select o From Outorga o where "
			+ " o.situacaoRelatorioOutorga In :situacoes "),
	@NamedQuery(name = "Outorga.findByNumeroAndNotCanceladoOrRetificadoOrVencida", query = "Select o From Outorga o where o.numero = :numero "
			+ "And o.situacaoOutorga != br.gov.ms.imasul.siriema.domain.SituacaoOutorga.CANCELADO "
			+ "And o.situacaoOutorga != br.gov.ms.imasul.siriema.domain.SituacaoOutorga.RETIFICADO "
			+ "And o.situacaoOutorga != br.gov.ms.imasul.siriema.domain.SituacaoOutorga.VENCIDA "),
	@NamedQuery(name = "Outorga.findByPessoa", query = "Select o From Outorga o "
												 + "Where o.situacaoOutorga != :situacao And o.situacaoOutorga != :situacaoRetificado "
				                                 + "And Exists( Select p From ProcessoAdministrativoParticipe p "
				                                              + " Where p.pessoa = :pessoa "
				                                              + "   And p.processoAdministrativo = o "
				                                              + "   And p.papel.codigo IN ('requerente','procurador','requerente_transferencia')) "
				                                   + "ORDER BY o.numero DESC"),
   	@NamedQuery(name = "Outorga.countByPessoa", query = "Select count(o) From Outorga o "
   													  + "Where o.situacaoOutorga != :situacao And o.situacaoOutorga != :situacaoRetificado "
               									      + "And Exists( Select p From ProcessoAdministrativoParticipe p "
               									   			       + "Where p.pessoa = :pessoa "
               									   			       + "And p.processoAdministrativo = o "
               									   			       + "And p.papel.codigo IN ('requerente','procurador','requerente_transferencia')) "),
   	@NamedQuery(name = "Outorga.getRequerente", query = "Select pe From Pessoa pe, ProcessoAdministrativoParticipe pp "
   													   +"Where pp.pessoa = pe "
   													   + " And pp.processoAdministrativo = :processo "
   													   + " And pp.papel.codigo = 'requerente' "),
	@NamedQuery(name = "Outorga.findAllPendenteAR", query = "Select p From Outorga p "
															+ "Where p.situacaoOutorga = :situacaoOutorga "
															+ "And EXISTS (Select o From OficioPendencia o "
															+ "Where o.processoAdministrativo = p "
															+ "And o.situacao = :situacaoOficio "
															+ "And o.dataRecebimentoAR is NULL) "
															+ "And EXISTS (Select pro From ProcessoAdministrativo pro "
															+ "Where pro = p "
															+ "And pro.situacaoProcesso != :situacaoProcesso)"),
	@NamedQuery(name = "Outorga.findAllPendentePagamento", query = "Select p From Outorga p "
													+ "Where p.situacaoOutorga = :situacaoOutorga AND "
													+ "p.situacaoProcesso = :situacaoProcesso "
													+ "And EXISTS (Select pab From ProcessoAdministrativoBoleto pab, Boleto b "
													+ "Where pab.processoAdministrativo = p "
													+ " And pab.boleto.situacaoBoleto Not In :situacaoBoleto )"),

	@NamedQuery(name = "Outorga.findAllBySituacaoOutorgaAndSituacaoUltimoBoleto", query = "SELECT pab "
													+ "FROM ProcessoAdministrativoBoleto pab "
													+ "WHERE pab.boleto.id = ( "
													+ "	SELECT MAX(pab2.boleto.id) "
													+ "	FROM ProcessoAdministrativoBoleto pab2, Outorga o, Boleto boleto "
													+ "	WHERE pab2.processoAdministrativo = pab.processoAdministrativo "
													+ "	  AND pab2.processoAdministrativo = o "
													+ "	  AND o.situacaoProcesso = :situacaoProcesso "
													+ "	  AND o.situacaoOutorga = :situacaoOutorga"
													+ "	  AND o.situacaoPagamentoProcesso = :situacaoPagamentoProcesso"
													+ "	  AND pab2.boleto = boleto "
													+ "	  AND boleto.situacaoBoleto In :situacaoBoleto ) "),

	@NamedQuery(name = "Outorga.findAllProcessosOutorgasPreRequisitoDeferidoComPortariaEmitida", query = "SELECT DISTINCT o FROM Outorga o "
													+ " JOIN o.tramitacaoAtual t"
													+ " JOIN o.portariasOutorga po"
													+ " JOIN o.processoAdministrativoParticipes pap"
													+ " JOIN pap.processoAdministrativo pa"
													+ " JOIN t.centroInformacao ci"
													+ " JOIN t.etapa e"
													+ " WHERE e.tipo = (:tipoEtapa)"
													+ " AND t.centroInformacao = (:centroInformacao)"
													+ " AND po.situacao = (:situacaoPortaria)"
													+ " AND pap.pessoa = (:pessoa)"
													+ " AND pap.papel = (:papel)"
													+ " AND pa.ativo = true"
													+ " AND pa.referencia is null"
													+ " AND pa.tipoProcesso.id IN ("
													+ "		SELECT dtpo.tipoProcessoOutorgaDependente.id"
													+ "  		FROM DependenciaTipoProcessoOutorga dtpo"
													+ "    		WHERE dtpo.tipoProcessoOutorga = :tipoProcessoOutorga"
													+ "							)"
													+ "	AND ((NOT EXISTS (SELECT od FROM Outorga od WHERE od.processoOutorgaPreventiva = o))"
													+ "	  OR (NOT EXISTS (SELECT od FROM Outorga od WHERE od.processoOutorgaPreventiva = o AND od.situacaoOutorga IN ("
													+ "					 br.gov.ms.imasul.siriema.domain.SituacaoOutorga.CRIADO,"
													+ " 				 br.gov.ms.imasul.siriema.domain.SituacaoOutorga.DEFERIDO,"
													+ " 				 br.gov.ms.imasul.siriema.domain.SituacaoOutorga.PENDENTE,"
													+ " 				 br.gov.ms.imasul.siriema.domain.SituacaoOutorga.RECUSADO,"
													+ "					 br.gov.ms.imasul.siriema.domain.SituacaoOutorga.EM_RETIFICACAO,"
													+ " 				 br.gov.ms.imasul.siriema.domain.SituacaoOutorga.INDEFERIDO))))"),

		@NamedQuery(name = "Outorga.findAllProcessosOutorgasComPortariaVencida", query = "SELECT o FROM Outorga o " +
				" JOIN o.portariasOutorga p " +
                " JOIN o.tipoProcesso tp " +
				" WHERE p.dataValidade <= (:dataAtual) " +
				" AND p.situacao = (:situacaoPortaria) " +
				" AND o.situacaoOutorga = (:situacaoOutorga) " +
				" AND tp.sigla != 'DP' " +
				" AND ((NOT EXISTS (SELECT od FROM Outorga od WHERE od.processoOutorgaPreventiva = o))" +
				" OR (EXISTS (SELECT od FROM Outorga od WHERE od.processoOutorgaPreventiva = o AND od.situacaoOutorga = br.gov.ms.imasul.siriema.domain.SituacaoOutorga.INCOMPLETO)))"),

	@NamedQuery(name = "Outorga.findAllProcessosOutorgasByPreRequisito", query = "SELECT DISTINCT o FROM Outorga o WHERE o.processoOutorgaPreventiva = :processoPreRequisito"),

	@NamedQuery(name = "Outorga.findAllProcessosOutorgasByProcessoTransferido", query = "SELECT DISTINCT o FROM Outorga o WHERE o.processoOutorgaTransferido = :processoTransferido"),

	@NamedQuery(name = "Outorga.findProcessoOutorgaDeferidoByNumero", query = "SELECT DISTINCT o FROM Outorga o " +
			" JOIN o.tramitacaoAtual t" +
			" JOIN o.tipoProcesso tp" +
			" JOIN t.etapa e" +
			" WHERE o.ativo = true" +
			" AND e.tipo = br.gov.ms.imasul.siriema.domain.TipoEtapa.ARQUIVO_DEFERIDO" +
			" AND o.situacaoOutorga = br.gov.ms.imasul.siriema.domain.SituacaoOutorga.DEFERIDO" +
			" AND tp.sigla != 'TRANSF'" +
			"	AND ((NOT EXISTS (SELECT od FROM Outorga od WHERE od.processoOutorgaPreventiva = o))" +
			"	  OR (NOT EXISTS (SELECT od FROM Outorga od WHERE od.processoOutorgaPreventiva = o AND od.situacaoOutorga IN (" +
			"					 br.gov.ms.imasul.siriema.domain.SituacaoOutorga.CRIADO," +
			" 				 	 br.gov.ms.imasul.siriema.domain.SituacaoOutorga.PENDENTE," +
			" 				 	 br.gov.ms.imasul.siriema.domain.SituacaoOutorga.INCOMPLETO," +
			" 				 	 br.gov.ms.imasul.siriema.domain.SituacaoOutorga.RECUSADO," +
			"					 br.gov.ms.imasul.siriema.domain.SituacaoOutorga.EM_RETIFICACAO," +
			" 				 	 br.gov.ms.imasul.siriema.domain.SituacaoOutorga.INDEFERIDO))))" +
			"	AND ((NOT EXISTS (SELECT od FROM Outorga od WHERE od.processoOutorgaTransferido = o))" +
			"	  OR (NOT EXISTS (SELECT od FROM Outorga od WHERE od.processoOutorgaTransferido = o AND od.situacaoOutorga IN (" +
			"					 br.gov.ms.imasul.siriema.domain.SituacaoOutorga.CRIADO," +
			" 				 	 br.gov.ms.imasul.siriema.domain.SituacaoOutorga.PENDENTE," +
			" 				 	 br.gov.ms.imasul.siriema.domain.SituacaoOutorga.INCOMPLETO," +
			" 				 	 br.gov.ms.imasul.siriema.domain.SituacaoOutorga.RECUSADO," +
			"					 br.gov.ms.imasul.siriema.domain.SituacaoOutorga.EM_RETIFICACAO," +
			" 				 	 br.gov.ms.imasul.siriema.domain.SituacaoOutorga.INDEFERIDO))))" +
			" AND o.numero = :numero"),
	@NamedQuery(name = "Outorga.findOutorgaTransferidaByOutorgaTransferencia", query = "SELECT o FROM Outorga o " +
			" WHERE o.referencia = :referencia AND o.situacaoOutorga = br.gov.ms.imasul.siriema.domain.SituacaoOutorga.TRANSFERIDO " +
			" ORDER BY o.id DESC "),
	@NamedQuery(name = "Outorga.findProcessoTransferenciaDeferidoByNumeroProcessoTransferido", query = "SELECT DISTINCT o FROM Outorga o " +
			" JOIN o.tramitacaoAtual t" +
			" JOIN t.etapa e" +
			" JOIN o.processoOutorgaTransferido outorgaTransferida " +
			" WHERE o.ativo = true" +
			" AND e.tipo = br.gov.ms.imasul.siriema.domain.TipoEtapa.ARQUIVO_DEFERIDO" +
			" AND o.situacaoOutorga = br.gov.ms.imasul.siriema.domain.SituacaoOutorga.DEFERIDO" +
			" AND outorgaTransferida.numero = :numeroProcessoTransferido" +
			" ORDER BY o.id DESC "),
	@NamedQuery(name = "Outorga.findProcessoOutorgaDeferidoParaAnexarPortariaByNumero", query = "SELECT DISTINCT o FROM Outorga o " +
			" JOIN o.tramitacaoAtual t" +
			" JOIN o.tipoProcesso tp" +
			" JOIN t.etapa e" +
			" WHERE o.ativo = true" +
			" AND (" +
			"        (e.tipo = br.gov.ms.imasul.siriema.domain.TipoEtapa.ARQUIVO_DEFERIDO " +
			"             AND o.situacaoOutorga = br.gov.ms.imasul.siriema.domain.SituacaoOutorga.DEFERIDO) " +
			"		OR " +
			"         (e.tipo = br.gov.ms.imasul.siriema.domain.TipoEtapa.ARQUIVO_INDEFERIDO " +
			"             AND o.situacaoOutorga = br.gov.ms.imasul.siriema.domain.SituacaoOutorga.INDEFERIDO)" +
			"      )" +
			" AND tp.sigla != 'TRANSF'" +
			" AND o.numero = :numero"),
		@NamedQuery(name = "Outorga.findAllProcessoOutorgaDeferidoByTipoProcesso", query = "SELECT o FROM Outorga o "
				+ " JOIN o.tramitacaoAtual t"
				+ " JOIN o.portariasOutorga po"
				+ " JOIN o.processoAdministrativoParticipes pap"
				+ " JOIN pap.processoAdministrativo pa"
				+ " JOIN t.etapa e"
				+ " WHERE o.ativo = true"
				+ " AND e.tipo = br.gov.ms.imasul.siriema.domain.TipoEtapa.ARQUIVO_DEFERIDO"
				+ " AND o.situacaoOutorga = br.gov.ms.imasul.siriema.domain.SituacaoOutorga.DEFERIDO"
				+ " AND pa.tipoProcesso.id IN (6,7,8,9,11) "),
		@NamedQuery(name = "Outorga.findAllProcessoRenovacaoByPreRequisito", query = "SELECT o FROM Outorga o "
				+ " WHERE o.referencia IS NULL AND o.dataAprovacao IS NOT NULL AND o.processoOutorgaRenovacao = :processoOutorgaRenovacao"),
})
public class Outorga extends ProcessoAdministrativo {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	public Outorga() {
		super();
		this.setCategoria(CategoriaProcessoAdministrativo.OUTORGA);
		this.situacaoOutorga = SituacaoOutorga.INCOMPLETO;
	}

	/**
	 * Especifica em qual passo o cadastro do ProcessoOutorga está atualmente.
	 */
	private Integer passoAtual;

	@SQLDate(message = " - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCumprimento;

	/**
	 * Situação do Processo de Outorga
	 */
	@Column(name = "situacaoOutorga_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoOutorga situacaoOutorga;

	/**
	 * Situação do Relatório Complementar de Outorga
	 */
	@Column(name = "situacaoRelatorioOutorga_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoRelatorioOutorga situacaoRelatorioOutorga;

	/**
	 * Situação do Pagamento do Processo de Outorga
	 */
	@Column(name = "situacaoPagamentoProcesso_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoPagamentoProcesso situacaoPagamentoProcesso;

	@SQLDate(message = " - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataAprovacao;

	@Column(name = "tipoDesativacaoPoco_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoDesativacaoPoco tipoDesativacaoPoco;

	/**
	 * Data de Liberação para retificação da Portaria de Outorga.
	 */
	@SQLDate(message = "Data de Liberação. - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataLiberacao;

	/**
	 * Responsavel pela liberacao da Portaria de Outorga.
	 */
	@JoinColumn(name = "responsavelLiberacao_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa responsavelLiberacao;

	@Column(name = "numeroProtocoloSPI")
	private String numeroProtocoloSPI;

	@Column(name = "possuiProtocoloSPI")
	private Boolean possuiProtocoloSPI;

	@JoinColumn(name = "responsavelAprovacao_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa responsavelAprovacao;

	@Column(name = "arquivosCopiado")
	private Boolean arquivosCopiado;

	@JoinColumn(name = "processoOutorgaPreventiva_id")
	@ManyToOne
    private Outorga processoOutorgaPreventiva;

	@JoinColumn(name = "processoOutorgaTransferido_id")
	@ManyToOne
	private Outorga processoOutorgaTransferido;

	@JoinColumn(name = "processoOutorgaRenovacao_id")
	@ManyToOne
	private Outorga processoOutorgaRenovacao;

	/**
	 *
	 */
	@OneToMany(mappedBy = "processoOutorga", cascade = {CascadeType.PERSIST,CascadeType.MERGE, CascadeType.REMOVE }, orphanRemoval = true)
	private List<ProcessoOutorgaDeclaracaoUso> outorgaDeclaracoesUso = new ArrayList<ProcessoOutorgaDeclaracaoUso>();

	/**
	 * Entidade que representa as Analise tecnica de uma etapa do Processo de Outorga
	 */
	@OneToMany(mappedBy = "outorga", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
	private List<AnaliseTecnicaOutorga> analisesTecnicasOutorga = new ArrayList<AnaliseTecnicaOutorga>();

	/**
	 *
	 */
	@OneToMany(mappedBy = "outorga", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
	private List<PortariaOutorga> portariasOutorga = new ArrayList<PortariaOutorga>();

	@Transient
	private Boolean temLicencaAssinada;

	/**
	 *
	 */
	public Integer getPassoAtual() {
		return passoAtual;
	}

	/**
	 *
	 */
	public void setPassoAtual(Integer passoAtual) {
		this.passoAtual = passoAtual;
	}

	/**
	 *
	 */
	public SituacaoOutorga getSituacaoOutorga() {
		return situacaoOutorga;
	}

	/**
	 *
	 */
	public void setSituacaoOutorga(SituacaoOutorga situacaoOutorga) {
		this.situacaoOutorga = situacaoOutorga;
	}

	public Pessoa getResponsavelAprovacao() {
		return responsavelAprovacao;
	}

	public void setResponsavelAprovacao(Pessoa responsavelAprovacao) {
		this.responsavelAprovacao = responsavelAprovacao;
	}

	/**
	 *
	 */
	public SituacaoPagamentoProcesso getSituacaoPagamentoProcesso() {
		return this.situacaoPagamentoProcesso;
	}

	/**
	 *
	 */
	public void setSituacaoPagamentoProcesso(SituacaoPagamentoProcesso situacaoPagamentoProcesso) {
		this.situacaoPagamentoProcesso = situacaoPagamentoProcesso;
	}

	/**
	 *
	 */
	public List<ProcessoOutorgaDeclaracaoUso> getOutorgaDeclaracoesUso() {
		return outorgaDeclaracoesUso;
	}

	/**
	 *
	 */
	public void setOutorgaDeclaracoesUso(List<ProcessoOutorgaDeclaracaoUso> outorgaDeclaracoesUso) {
		this.outorgaDeclaracoesUso = outorgaDeclaracoesUso;
	}

	/**
	 *
	 */
	public List<PortariaOutorga> getPortariasOutorga() {
		return portariasOutorga;
	}

	/**
	 *
	 */
	public void setPortariasOutorga(List<PortariaOutorga> portariasOutorga) {
		this.portariasOutorga = portariasOutorga;
	}

	/**
	 *
	 */
	public List<AnaliseTecnicaOutorga> getAnalisesTecnicasOutorga() {
		return analisesTecnicasOutorga;
	}

	/**
	 *
	 */
	public void setAnalisesTecnicasOutorga(
			List<AnaliseTecnicaOutorga> analisesTecnicasOutorga) {
		this.analisesTecnicasOutorga = analisesTecnicasOutorga;
	}

	public Date getDataAprovacao() {
		return dataAprovacao;
	}

	/**
	 *
	 */
	public void setDataAprovacao(Date dataAprovacao) {
		this.dataAprovacao = dataAprovacao;
	}

	public Date getDataCumprimento() {
		return dataCumprimento;
	}

	public void setDataCumprimento(Date dataCumprimento) {
		this.dataCumprimento = dataCumprimento;
	}

	public TipoDesativacaoPoco getTipoDesativacaoPoco() {
		return tipoDesativacaoPoco;
	}

	public void setTipoDesativacaoPoco(TipoDesativacaoPoco tipoDesativacaoPoco) {
		this.tipoDesativacaoPoco = tipoDesativacaoPoco;
	}

	public SituacaoRelatorioOutorga getSituacaoRelatorioOutorga() {
		return situacaoRelatorioOutorga;
	}

	public void setSituacaoRelatorioOutorga(
			SituacaoRelatorioOutorga situacaoRelatorioOutorga) {
		this.situacaoRelatorioOutorga = situacaoRelatorioOutorga;
	}

	public Date getDataLiberacao() {
		return dataLiberacao;
	}

	public void setDataLiberacao(Date dataLiberacao) {
		this.dataLiberacao = dataLiberacao;
	}

	public Pessoa getResponsavelLiberacao() {
		return responsavelLiberacao;
	}

	public void setResponsavelLiberacao(Pessoa responsavelLiberacao) {
		this.responsavelLiberacao = responsavelLiberacao;
	}

	public boolean hasPortariaEmitida(){
		for(PortariaOutorga po: portariasOutorga){
			if(po.getSituacao().equals(SituacaoPortariaOutorga.EMITIDA)){
				return true;
			}
		}

		return false;
	}

	/**
	 * @return String com os tipos separados por vírgula
	 */
	public String getDeclaracoesUsoFormatados(){
		List<String> declaracoes = new ArrayList<String>();
		List<ProcessoOutorgaDeclaracaoUso> poduList  = this.outorgaDeclaracoesUso;

		for(ProcessoOutorgaDeclaracaoUso outorgaDeclaracaoUso : poduList){
			declaracoes.add(outorgaDeclaracaoUso.getDeclaracaoUso().getNumero());
		}

		return declaracoes.toString().substring(1, declaracoes.toString().length()-1);
	}

	public Boolean getPossuiProtocoloSPI() {
		return possuiProtocoloSPI;
	}

	public void setPossuiProtocoloSPI(Boolean possuiProtocoloSPI) {
		this.possuiProtocoloSPI = possuiProtocoloSPI;
	}

	public Object clone() throws CloneNotSupportedException {
		return super.clone();
	}

	public Boolean getArquivosCopiado() {
		return arquivosCopiado;
	}

	public void setArquivosCopiado(Boolean arquivosCopiado) {
		this.arquivosCopiado = arquivosCopiado;
	}

	public String getNumeroProtocoloSPI() {
		return numeroProtocoloSPI;
	}

	public void setNumeroProtocoloSPI(String numeroProtocoloSPI) {
		this.numeroProtocoloSPI = numeroProtocoloSPI;
	}

	public boolean possuiProcessoOutorgaPreventiva(){
		return processoOutorgaPreventiva == null ? false : true;
	}public boolean possuiProcessoOutorgaRenovacao(){
		return processoOutorgaRenovacao == null ? false : true;
	}

	public boolean possuiProcessoOutorgaTransferido(){
		return processoOutorgaTransferido == null ? false : true;
	}

    public Outorga getProcessoOutorgaPreventiva() {
        return processoOutorgaPreventiva;
    }

    public void setProcessoOutorgaPreventiva(Outorga processoOutorgaPreventiva) {
        this.processoOutorgaPreventiva = processoOutorgaPreventiva;
    }

	public Outorga getProcessoOutorgaTransferido() {
		return processoOutorgaTransferido;
	}

	public void setProcessoOutorgaTransferido(Outorga processoOutorgaTransferido) {
		this.processoOutorgaTransferido = processoOutorgaTransferido;
	}

	public Boolean getTemLicencaAssinada() {
		return temLicencaAssinada;
	}

	public void setTemLicencaAssinada(Boolean temLicencaAssinada) {
		this.temLicencaAssinada = temLicencaAssinada;
	}

	public Outorga getProcessoOutorgaRenovacao() {
		return processoOutorgaRenovacao;
	}

	public void setProcessoOutorgaRenovacao(Outorga processoOutorgaRenovacao) {
		this.processoOutorgaRenovacao = processoOutorgaRenovacao;
	}
}
package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.javers.core.metamodel.annotation.DiffIgnore;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Entidade que representa um processo administrativo de um Cadastro Ambiental Rural
 * @author Rayner Correa
 * @since 15/10/2013
 * @version 1.0
 */
@Entity
@Table(name = "f_CAR")
@DiscriminatorValue(value = "carro")
@NamedQueries({
	@NamedQuery(name = "CAR.findByImovel", query = "Select c From CAR c where c.imovel = :imovel And c.ativo = true"),
	@NamedQuery(name = "CAR.findByNumeroESituacao", query = "Select c From CAR c where c.ativo = true And c.numero = :numero And c.situacaoCar in :situacaoCar"),
	@NamedQuery(name = "CAR.findByNumero", query = "Select c From CAR c where c.numero = :numero And c.ativo = true"),
	@NamedQuery(name = "CAR.findByPessoa", query = "Select c From CAR c "
				                                  +"Where  c.ativo = true And c.situacaoCar != br.gov.ms.imasul.siriema.domain.SituacaoCar.RETIFICADO "
				                                  + "And Exists( Select p From ProcessoAdministrativoParticipe p "
				                                               + " Where p.pessoa = :pessoa "
				                                               + "   And p.processoAdministrativo = c "
				                                               + "   And p.papel.codigo IN ('requerente','procurador')) "
				                                 + " ORDER BY c.numero DESC"),
   @NamedQuery(name = "CAR.findByPessoaJuridicaDIPU", query = "Select c.id From CAR c "
	          +"Where  c.ativo = true And c.situacaoCar != br.gov.ms.imasul.siriema.domain.SituacaoCar.RETIFICADO And "
	          + " ((Exists( Select p From ProcessoAdministrativoParticipe p "
	                       + " Where p.processoAdministrativo = c "
	                       +" 	 And p.pessoa = :pessoa "
	                       + "   And p.papel.codigo IN ('requerente','procurador'))) Or "
	         +" ( Exists(Select rl From RelacaoPessoa rl"
	          			   +" 	Inner Join PessoaJuridica pj ON pj = rl.representado"
	                       +" Where c.pessoaCadastrante = rl.representante"
	                       +"	And rl.representado = :pessoa"
	          			   +" 	And pj.naturezaJuridica.sigla = 'DIPU'"
	          			   +" 	And pj.permitirVerCarsCadastrante = true )))"
	         + " ORDER BY c.numero DESC"),
	@NamedQuery(name = "CAR.findCountByPessoaJuridicaDIPU", query = "Select count(c.id) From CAR c "
		+"Where  c.ativo = true And c.situacaoCar != br.gov.ms.imasul.siriema.domain.SituacaoCar.RETIFICADO And "
		+ " ((Exists( Select p From ProcessoAdministrativoParticipe p "
		+ " Where p.processoAdministrativo = c "
		+" 	 And p.pessoa = :pessoa "
		+ "   And p.papel.codigo IN ('requerente','procurador'))) Or "
		+" ( Exists(Select rl From RelacaoPessoa rl"
		+" 	Inner Join PessoaJuridica pj ON pj = rl.representado"
		+" Where c.pessoaCadastrante = rl.representante"
		+"	And rl.representado = :pessoa"
		+" 	And pj.naturezaJuridica.sigla = 'DIPU'"
		+" 	And pj.permitirVerCarsCadastrante = true )))"),
   @NamedQuery(name="CAR.findByProcuradorCadastrante", query="Select c From CAR c "
	          +"Where  c.ativo = true And c.situacaoCar != br.gov.ms.imasul.siriema.domain.SituacaoCar.RETIFICADO And "
	          + " ((Exists( Select p From ProcessoAdministrativoParticipe p "
	                       + " Where p.pessoa = :pessoa "
	                       + "   And p.processoAdministrativo = c "
	                       + "   And p.papel.codigo IN ('requerente','procurador')) Or "
	          + " ( Exists( Select rp From RelacaoPessoa rp, PessoaJuridica pj  "
	          +           	 "       Where pj = rp.representado And rp.representante = :pessoa "
	          			   + "       And  pj.naturezaJuridica.sigla = 'DIPU'"
	          			   + "		 And  pj.permitirVerCarsCadastrante = true)"
	                       + "   And c.pessoaCadastrante = :pessoa )))"),
	@NamedQuery(name="CAR.findCountByProcuradorCadastrante", query="Select count(c) From CAR c "
			+"Where  c.ativo = true And c.situacaoCar != br.gov.ms.imasul.siriema.domain.SituacaoCar.RETIFICADO And "
			+ " ((Exists( Select p From ProcessoAdministrativoParticipe p "
			+ " Where p.pessoa = :pessoa "
			+ "   And p.processoAdministrativo = c "
			+ "   And p.papel.codigo IN ('requerente','procurador')) Or "
			+ " ( Exists( Select rp From RelacaoPessoa rp, PessoaJuridica pj  "
			+           	 "       Where pj = rp.representado And rp.representante = :pessoa "
			+ "       And  pj.naturezaJuridica.sigla = 'DIPU'"
			+ "		 And  pj.permitirVerCarsCadastrante = true)"
			+ "   And c.pessoaCadastrante = :pessoa )))"),
   @NamedQuery(name = "CAR.findByAnyPessoa", query = "Select c From CAR c "
									              +"Where Exists( Select p From ProcessoAdministrativoParticipe p "
									                           + " Where p.pessoa = :pessoa And p.processoAdministrativo.ativo = true "
									                           + "   And p.processoAdministrativo = c "
									                           + "   And p.papel.codigo IN ('requerente','procurador','responsavel_tecnico')) "
									               + "ORDER BY c.numero DESC"),
	@NamedQuery(name = "CAR.countByPessoa", query = "Select count(c) From CAR c "
						                           +"Where c.situacaoCar != br.gov.ms.imasul.siriema.domain.SituacaoCar.RETIFICADO And c.ativo = true And "
						                           + " Exists( Select p From ProcessoAdministrativoParticipe p "
						                                       + " Where p.pessoa = :pessoa "
						                                       + "   And p.processoAdministrativo = c "
						                                       + "   And p.papel.codigo IN ('requerente','procurador')) "),
	@NamedQuery(name = "CAR.findAllAreaRemanescenteVegetacaoNativaByCAR", query = "Select a From AreaImovel a Where a.cAR = :car And a.cAR.ativo = true " +
													  "And a.classe = :classe"),
    @NamedQuery(name = "CAR.findByReferencia", query = "Select c From CAR c Where c.referencia = :car "),
    @NamedQuery(name = "CAR.findBySituacaoPagamentoAndSituacaoBoleto", query = "Select DISTINCT c from CAR c, ProcessoAdministrativoBoleto p"
			 + " Where c.id = p.processoAdministrativo.id and c.ativo = true "
			 + " And c.situacaoPagamento = :situacaoPagamento And p.boleto.situacaoBoleto = :situacaoBoleto"),
    @NamedQuery(name = "CAR.findByCodigoSeguranca", query = "Select c From CAR c Where c.ativo = true And c.codigoSeguranca = :codigoSeguranca And c.situacaoCar != br.gov.ms.imasul.siriema.domain.SituacaoCar.RETIFICADO"),
	@NamedQuery(name = "CAR.findAllDiferenteDeSituacao", query = "Select c From CAR c Where c.ativo = true And c.situacaoCar Not In :situacaoCar Order By c.numero DESC"),
	@NamedQuery(name = "CAR.findBySituacaoBoleto", query = "Select c From CAR c Where c.ativo = true And EXISTS("
			+ "Select pab From ProcessoAdministrativoBoleto pab, Boleto b Where pab.boleto = b And b.situacaoBoleto = :situacaoBoleto "
			+ "And pab.id = (Select MAX(pab2.id) from ProcessoAdministrativoBoleto pab2, Boleto b2 where pab2.boleto = b2 "
			+ "And b2.situacaoBoleto = :situacaoBoleto And pab2.processoAdministrativo = c))"),
	@NamedQuery(name = "CAR.findAllCarsAceite", query = "Select c From CAR c Where c.ativo = true And c.tramitacaoAtual.tecnico = :tecnico And c.tramitacaoAtual.dataAceite is not NULL"),
    @NamedQuery(name = "CAR.findAllCarsNaoAceite", query = "Select t.processoAdministrativo From CAR c1, Tramitacao t"+
    																		" Where t.processoAdministrativo = c1 And c1.ativo = true "+
    																		" And t.dataAceite is NULL And t.tecnico = :tecnico "+
    																		" And t.situacao = br.gov.ms.imasul.siriema.domain.SituacaoTramitacao.PENDENTE"+
    																		" And t.dataSaida is NULL"),
    @NamedQuery(name = "CAR.findAllCarsEncaminhados", query = "Select t.processoAdministrativo From CAR c, Tramitacao t"+
																			" Where t.processoAdministrativo = c And c.ativo = true "+
																			" And t.dataAceite is NULL And t.antecessora.tecnico = :tecnico" +
																			" And t.situacao = br.gov.ms.imasul.siriema.domain.SituacaoTramitacao.PENDENTE"),
	@NamedQuery(name = "CAR.findAllCarsPendentesCI", query = "Select c From CAR c Where c.situacaoCar = :situacaoCar And c.ativo = true "),
	@NamedQuery(name = "CAR.findAllBySituacao", query = "Select c From CAR c Where c.situacaoCar In :situacoes And c.ativo = true  "
															+ " order by c.numero"),
	@NamedQuery(name = "CAR.countAllBySituacao", query = "Select COUNT(c) from CAR c where c.ativo = true and c.numero is not null and c.dataInicio is not null and c.situacaoCar not in :situacoes"),
	@NamedQuery(name = "CAR.countAllBySituacaoAndPeriodo", query = "Select COUNT(c)  From CAR c Where c.ativo = true And c.situacaoCar In :situacoes AND c.dataInicio BETWEEN :startDate AND :endDate"),
	@NamedQuery(name = "CAR.findAllPendenteAR", query = "Select c From CAR c "
			+ "Where c.situacaoCar = :situacaoCar And c.ativo = true "
			+ "And EXISTS(Select o From OficioPendencia o "
			+ "Where o.processoAdministrativo = c "
			+ "And o.situacao = :situacaoOficio "
			+ "And o.dataRecebimentoAR is NULL) "),
	@NamedQuery(name = "CAR.countAllDocumentacaoTCRAE", query = "Select count(c) From CAR c "
			+ "WHERE c.situacaoCar = :situacaoCar and ("
			+ "exists (select movDestino.id from MovimentacaoCompensacao movDestino join movDestino.transacaoMovimentacaoCompensacao transacao, SolicitacaoCancelamentoTCRAE solicitacaoCancelamentoTCRAE " +
			"				where movDestino.carDestino.id = c.id and solicitacaoCancelamentoTCRAE.transacaoMovimentacaoCompensacao = movDestino.transacaoMovimentacaoCompensacao" +
			"					and solicitacaoCancelamentoTCRAE.situacaoSolicitacaoCancelamentoTCRAE IN :situacaoSolicitacaoCancelamentoTCRAE) "
			+ "or exists (select cc.id from ContaCorrenteCompensacao cc join cc.tcraeCar tc where cc.car.id = c.id and tc.situacaoTcraeCar = :situacaoTcraeCar ) "
			+ "or exists (select mc.id from MovimentacaoCompensacao mc join mc.transacaoMovimentacaoCompensacao tmc "
			+ "WHERE mc.carDestino.id = c.id and mc.razaoCompensacao = :razaoCompensacao and tmc.situacaoTransacaoMovimentacaoCompensacao = :situacaoTransacaoMovimentacaoCompensacao))"),

	@NamedQuery(name = "CAR.findAllPreProcesso", query = "Select c From CAR c "
			+ "Where c.situacaoCar = :situacaoCar And c.ativo = true "
			+ "And c.situacaoProcesso = :situacaoProcesso "
			+ "And NOT EXISTS(Select pap  From ProcessoAdministrativoPendencia pap Where pap.processoAdministrativo = c And pap.situacao = :situacaoPendencia) "
			+ "And NOT EXISTS(Select ac From AlternativaCompensacaoCar ac Where ac.car = c And ac.tipoAlternativaCompensacaoCar = :tipoAlternativaCompensacaoCar)"),

	@NamedQuery(name = "CAR.getLastReferencia",
				query = "SELECT c FROM CAR c WHERE c.ativo = true And c.id = ("
					  + "	SELECT MAX(r.id) "
					  + "	FROM CAR r "
					  + "	WHERE r.referencia = :car "
					  + ") "),
	@NamedQuery(name = "CAR.findAllByTipoPendenciaAndAlternativaCompensacao",
			query = "SELECT DISTINCT car FROM CAR car , ProcessoAdministrativoPendencia pap, AlternativaCompensacaoCar ac "
					+	" WHERE car = pap.processoAdministrativo"
					+	" AND car = ac.car "
					+	" AND car.referencia IS NULL"
					+	" AND pap.tipo = :tipoPendencia "
					+	" AND pap.situacao = :situacaoPendencia"),
	@NamedQuery(name = "CAR.findCarsComNumeracaoRepetida",
						query = "SELECT car FROM CAR car, ProcessoAdministrativo pa "
								+ "WHERE pa.id = car.id AND pa.numero IN ("
								+ "SELECT paa.numero FROM ProcessoAdministrativo paa, CAR carr "
								+ "WHERE paa.id = carr.id "
								+ "AND paa.numero IS NOT NULL "
								+ "AND pa.referencia IS NULL "
								+ "GROUP BY paa.numero "
								+ "HAVING COUNT(paa) > 1) "
								+ "ORDER BY pa.numero"),
	@NamedQuery(name = "CAR.findCarsSemNumeroEDataInicio",
		query = "SELECT c FROM CAR c WHERE c.situacaoCar = br.gov.ms.imasul.siriema.domain.SituacaoCar.INSCRITO And c.numero IS NULL AND c.dataInicio IS NULL"),
    @NamedQuery(name = "CAR.findAllPendeciaDocumentalTcraeByCarNaoFinalizada",
            query = "SELECT pd FROM ProcessoAdministrativoPendencia  pd " +
                    "left join CAR c on c = pd.processoAdministrativo " +
                    "left join ContaCorrenteCompensacao cc on c = cc.car " +
                    "left join TcraeCar tc on cc.tcraeCar = tc " +
                    "where tc.situacaoTcraeCar = br.gov.ms.imasul.siriema.domain.SituacaoTcraeCar.AGUARDANDODOCUMENTACAO " +
                    "and c.situacaoCar = br.gov.ms.imasul.siriema.domain.SituacaoCar.APROVADO "+
					"and pd.tipo = br.gov.ms.imasul.siriema.domain.TipoPendenciaProcessoAdministrativo.DOCUMENTAL_TCRAE " +
					"and pd.situacao = br.gov.ms.imasul.siriema.domain.SituacaoPendencia.ABERTA"),
		@NamedQuery(name = "CAR.findAllPendenciaDocumentalTransacaoByCarNaoFinalizada",
            query = "SELECT pp FROM ProcessoAdministrativoPendencia  pp " +
                    "inner join CAR c on c = pp.processoAdministrativo " +
                    "inner join MovimentacaoCompensacao m on c = m.carDestino " +
                    "inner join TransacaoMovimentacaoCompensacao tc on m.transacaoMovimentacaoCompensacao = tc " +
                    "where tc.situacaoTransacaoMovimentacaoCompensacao = br.gov.ms.imasul.siriema.domain.SituacaoTransacaoMovimentacaoCompensacao.AGUARDANDODOCUMENTACAO " +
                    "and c.situacaoCar = br.gov.ms.imasul.siriema.domain.SituacaoCar.APROVADO " +
					"and pp.tipo = br.gov.ms.imasul.siriema.domain.TipoPendenciaProcessoAdministrativo.DOCUMENTAL_TCRAE " +
					"and pp.situacao = br.gov.ms.imasul.siriema.domain.SituacaoPendencia.ABERTA " +
                    "and m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.PEDIDO"),
		@NamedQuery(name = "CAR.findByCARAndUnidadeConservacao",
				query = "SELECT c FROM CAR  c " +
						"inner join Imovel i  on c.imovel = i " +
						"inner join ImovelUnidadeConservacao iuc on i = iuc.imovel " +
						"where c = :model"),

		@NamedQuery(name = "CAR.findAllPendenciaDocumentalCancelamentoTcraeAberta",
				query = "SELECT pp FROM ProcessoAdministrativoPendencia  pp " +
						" join  pp.processoAdministrativo car, " +
						" MovimentacaoCompensacao mc   " +
						" join mc.transacaoMovimentacaoCompensacao tc" +
						" join tc.solicitacaoCancelamentoTCRAE sct " +
						"where mc.carDestino = pp.processoAdministrativo" +
						" and sct.situacaoSolicitacaoCancelamentoTCRAE = br.gov.ms.imasul.siriema.domain.SituacaoSolicitacaoCancelamentoTCRAE.AGUARDANDO_DOCUMENTACAO" +
						" and pp.tipo = br.gov.ms.imasul.siriema.domain.TipoPendenciaProcessoAdministrativo.CANCELAMENTO_COMPENSACAO " +
						" and pp.situacao = br.gov.ms.imasul.siriema.domain.SituacaoPendencia.ABERTA " +
						" and mc.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.PEDIDO"),
		@NamedQuery(name = "CAR.findByNumeroAndRequerenteOrProcurador",
				query = "SELECT car FROM CAR car " +
						"join ProcessoAdministrativo pa ON car = pa " +
						"JOIN ProcessoAdministrativoParticipe pap ON pa = pap.processoAdministrativo " +
						"WHERE pap.papel.codigo IN ('requerente','procurador') " +
						"AND pa.numero = :numero " +
						"AND pap.pessoa = :pessoa"),
		@NamedQuery(name = "CAR.findByProcuradorCadastranteResponsavelTecnico", query = "Select c From CAR c "
				+"Where  c.ativo = true And c.situacaoCar != br.gov.ms.imasul.siriema.domain.SituacaoCar.RETIFICADO "
				+ "And Exists( Select p From ProcessoAdministrativoParticipe p "
				+ " Where p.pessoa = :pessoa "
				+ "   And p.processoAdministrativo = c "
				+ "   And p.papel.codigo IN ('requerente','procurador','responsavel_tecnico')) "
				+ " ORDER BY c.numero DESC"),
		@NamedQuery(name = "CAR.findCountByProcuradorCadastranteResponsavelTecnico", query = "Select count(c) From CAR c "
				+"Where  c.ativo = true And c.situacaoCar != br.gov.ms.imasul.siriema.domain.SituacaoCar.RETIFICADO "
				+ "And Exists( Select p From ProcessoAdministrativoParticipe p "
				+ " Where p.pessoa = :pessoa "
				+ "   And p.processoAdministrativo = c "
				+ "   And p.papel.codigo IN ('requerente','procurador','responsavel_tecnico')) ")
})
@NamedNativeQueries({
	@NamedNativeQuery(name = "CAR.sequenciaCAR", query = "SELECT NEXT VALUE FOR SequenciaNumeroCar"),

	@NamedNativeQuery(name = "CAR.sequenciaCAR", query = "SELECT NEXT VALUE FOR SequenciaNumeroCar"),
	@NamedNativeQuery(name = "CAR.possuiSolicitacaoCancelamentoCARDeferida",
			query = "SELECT COUNT(*) FROM f_CAR car" +
			"  JOIN f_DetalhesSolicitacaoCAR dsc ON dsc.carOrigem_id = car.id" +
			"  JOIN f_DetalhesSolicitacao d ON dsc.id = d.id" +
			"  JOIN f_SolicitacaoServico s ON d.id = s.detalhesSolicitacao_id" +
			"  JOIN f_ProcessoAdministrativo paSolicitacao ON s.id = paSolicitacao.id" +
			"  JOIN f_TipoProcessoAdministrativo tipoProcesso on paSolicitacao.tipoProcesso_id = tipoProcesso.id" +
			" WHERE dsc.carOrigem_id = ? AND s.situacaoSolicitacao_id = ? AND tipoProcesso.nome = ?")
})
public class CAR extends ProcessoAdministrativo {

	/**
	 *
	 */
	public CAR() {
		super();
		this.setCategoria(CategoriaProcessoAdministrativo.CAR);
	}

	public CAR(String numero, SituacaoCar situacao, Imovel imovel){
		this.setNumero(numero);
		this.situacaoCar = situacao;
		this.imovel = imovel;
	}

	public CAR(Integer id, String numero, SituacaoCar situacao, Integer imovelId, Integer tramitacaoatualId, String imovelNome,Boolean loteReformaAgraria, String nomeAssentamento, String nomeMunicipioImovel, String etapaNome, String numeroIdentificacao, String nomeIdentificacao, String situacaoAnalise, Integer numeroRelatorio ,String tipoDocumento){
		this.setId(id);
		this.setNumero(numero);
		this.situacaoCar = situacao;

		this.imovel = new Imovel();
		this.imovel.setId(imovelId);
		imovel.setNome(imovelNome);
		imovel.setLoteReformaAgraria(loteReformaAgraria);
		imovel.setNomeAssentamento(nomeAssentamento);

		this.imovel.setMunicipio(new Municipio());
		this.imovel.getMunicipio().setNome(nomeMunicipioImovel);

		this.setTramitacaoAtual(new Tramitacao());
		this.getTramitacaoAtual().setId(tramitacaoatualId);

		this.getTramitacaoAtual().setEtapa(new Etapa());
		this.getTramitacaoAtual().getEtapa().setNome(etapaNome);

		this.numeroIdentificacao = numeroIdentificacao;

		this.nomeIdentificacao = nomeIdentificacao;

		this.situacaoAnalise = situacaoAnalise;

		this.numeroRelatorio = numeroRelatorio;

		this.tipoDocumento = tipoDocumento;
	}

	private String hashBlockchain;


	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Especifica se a tividade foi praticada antes de 22 de julho de 2008.
	 */
	private Boolean possuiAtividadeAnteriorMarco;

	/**
	 * Identifica se o proprietário possui interesse em aderir ao Programa de Regularização Ambiental (PRA)
	 */
	private Boolean aderirPrograma;

	/**
	 * Especifica em qual passo o cadastro do CAR está atualmente.
	 */
	private Integer passoAtual;

	private String codSegurancaTitulo;


	private Boolean possuiRLEmOutroImovelCondominio;


	/**
	 *
	 */
	@JoinColumn(name = "imovel_id")
	@OneToOne(targetEntity = Imovel.class, cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private Imovel imovel;

	@JoinColumn(name = "documentosTecnicoCar_id")
	@OneToMany(mappedBy = "car", cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private List<DocumentoTecnicoCar> documentosTecnicoCar;

	/**
	 *
	 */
	@Column(name = "situacaoCar_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoCar situacaoCar;

	/**
	 * Situacão de Pagamento de um CAR.
	 */
	@Column(name = "situacaoPagamento_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoPagamentoCar situacaoPagamento;

	/**
	 *
	 */
	@JoinColumn(name = "pessoaCadastrante_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa pessoaCadastrante;

	private String arquivoGeorreferenciamento;

	@JoinColumn(name = "projecaoGeorreferenciamento_id")
	@ManyToOne(targetEntity = Projecao.class)
	private Projecao projecaoGeorreferenciamento;

	/**
	 * Entidade que representa a Regularização de Passivo de APP associada a um CAR.
	 */
	@JoinColumn(name = "regularizacaoPassivoApp_id")
	@OneToOne(targetEntity = RegularizacaoPassivoApp.class, cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private RegularizacaoPassivoApp regularizacaoPassivoApp;

	/**
	 * Entidade que representa a Regularização de Passivo de Reserva Legal associada a um CAR.
	 */
	@JoinColumn(name = "regularizacaoPassivoRL_id")
	@OneToOne(targetEntity = RegularizacaoPassivoRL.class, cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private RegularizacaoPassivoRL regularizacaoPassivoRL;

	/**
	 *
	 */
	@JoinColumn(name = "responsavelAprovacao_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa responsavelAprovacao;

	/**
	 *
	 */
	@SQLDate(message = " - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataAprovacao;

	/**
	 *
	 */
	@JoinColumn(name = "sobreposicaoAreaImovel_id")
	@OneToOne(targetEntity = SobreposicaoAreaImovel.class, cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private SobreposicaoAreaImovel sobreposicaoAreaImovel;

	/**
	 * Identifica se o Imóvel possui Títulos de Cota de Reserva Legal emitido pelo ÓRGÃO AMBIENTAL no âmbito do Decreto Nº 12.528 de 2008
	 */
	private Boolean possuiTituloCotaReservaLegal;

	/**
	 *
	 */
	@Column(name = "metodoRecuperacaoAreaRestauracao_id")
	@Enumerated(EnumType.ORDINAL)
	private MetodoRecuperacaoAreaRestauracao metodoRecuperacaoAreaRestauracao;

	/**
	 *
	 */
	@JoinColumn(name = "termoAjusteConduta_id")
	@OneToOne(targetEntity = TermoAjusteConduta.class, cascade = { CascadeType.REMOVE, CascadeType.PERSIST})
	private TermoAjusteConduta termoAjusteConduta;

	/**
	 * Verifica se existe sobreposição do perímetro do Imóvel com outro Imóvel cadastrado e se essa sobreposição é superior a 90% da área total de qualquer um dos Imóveis conflitantes.
	 */
	private Boolean sobrePosicaoAreaTotal;

	/**
	 * Guarda o resultado da etapa de integração com o CAR nacional.
	 */
	private String reciboCarNacional;

	/**
	 * Campo que identifica se Li e aceito os termos e condições do Termo de Adesão ao PRAE.
	 */
	private Boolean aceitoTermoAdesaoPRA;

	/**
	 * Codigo de Segurança de 16 digitos gerado na Conclusão do CAR.
	 */
	private String codigoSeguranca;

	/**
	 * Configuração de Cobrança em que um CAR se encaixa.
	 */
	@JoinColumn(name = "configuracaoCobrancaCAR_id")
	@ManyToOne(targetEntity = ConfiguracaoCobrancaCAR.class)
	private ConfiguracaoCobrancaCAR configuracaoCobrancaCAR;

	/**
	 * Centróide do poligono da área total do imóvel
	 */
	private String centroide;

	/**
	 * Área total georeferrenciada unida de todas as APP do Imóvel em hectare (ha).
	 */
	private Double areaTotalApp;

	@Transient
	private Boolean carCadastranteCertificadoINCRA;

	@Transient
	private Boolean carConflitanteCertificadoINCRA;

	@Transient
	private boolean adicionadoAPauta;

	/**
	 *
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataRetornoSicar;

	/**
	 *
	 */
	private Integer prazoVigenciaTCRAE;

	/**
	 *
	 */
	@Column(name = "temporariedadeTCRAE_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoTemporariedadeTCRAE temporariedadeTCRAE;

	@Column(name = "regimeDeUso_id")
	@Enumerated(EnumType.ORDINAL)
	private RegimeDeUso regimeDeUso;

	@Column(name = "condicaoAnaliseSicar_id")
	@Enumerated(EnumType.ORDINAL)
	private CondicaoAnaliseSicar condicaoAnaliseSicar;

	private Boolean solicitacaoDeCancelamentoDeferida;

	private Boolean mostrarSaldoCotasCRAE;

	/**
	 * Número do Relatório de Título de Cotas
	 */
	private Integer numeroTituloCotas;
	/**
	 * Car bloqueado enquanto o processo a qual ele está vinculado está sendo analisado.
	 */
	private Boolean bloqueadoEdicao;

	/**
	 * Número do processo analisado que bloqueou o CAR
	 */
	private String origemBloqueio;

	/**
	 *
	 */
	@JoinColumn(name = "tecnicoBloqueioEdicao_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa tecnicoBloqueioEdicao;

	@SQLDate(message = " - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataBloqueioEdicao;
	/**
	 *
	 */
	private Double RegimeUsoarea = 0.0d;
	/**
	 *
	 */
	public TermoAjusteConduta getTermoAjusteConduta() {
		return termoAjusteConduta;
	}

	/**
	 *
	 */
	public void setTermoAjusteConduta(TermoAjusteConduta termoAjusteConduta) {
		this.termoAjusteConduta = termoAjusteConduta;
	}

	/**
	 *
	 */
	public Boolean getPossuiAtividadeAnteriorMarco() {
		return this.possuiAtividadeAnteriorMarco;
	}

	/**
	 *
	 */
	public void setPossuiAtividadeAnteriorMarco(Boolean possuiAtividadeAnteriorMarco) {
		this.possuiAtividadeAnteriorMarco = possuiAtividadeAnteriorMarco;
	}

	/**
	 * Identifica se o Imóvel possui possui multas em aberto relativas a supressão irregular de APP, Reserva Legal ou Área de Uso Restrito.
	 */
	private Boolean possuiMultasEmAberto;

	/**
	 * Indentifica se existe algum Termo de Ajuste de Conduta (TAC) aprovado referente a passivos do Imóvel.
	 */
	private Boolean existeTermoAjusteConduta;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataHoraSuspensao;


	@Transient
	private String tipoDocumento;

	@Transient
	private Integer numeroRelatorio;

    @Transient
    private String numeroIdentificacao;

    @Transient
    private String nomeIdentificacao;

    @Transient
    private String situacaoAnalise;


	@Transient
	private Integer recomposicao;


	public Integer getRecomposicao() {
		return recomposicao;
	}

	public void setRecomposicao(Integer recomposicao) {
		this.recomposicao = recomposicao;
	}

	/**
	 *
	 */

	public Imovel getImovel() {
		return this.imovel;
	}

	/**
	 *
	 */
	public void setImovel(Imovel imovel) {
		this.imovel = imovel;
	}

	public Integer getPassoAtual() {
		return passoAtual;
	}

	public void setPassoAtual(Integer passoAtual) {
		this.passoAtual = passoAtual;
	}

	public SituacaoCar getSituacaoCar() {
		return situacaoCar;
	}

	public void setSituacaoCar(SituacaoCar situacaoCar) {
		this.situacaoCar = situacaoCar;
	}

	public Pessoa getPessoaCadastrante() {
		return pessoaCadastrante;
	}

	public void setPessoaCadastrante(Pessoa pessoaCadastrante) {
		this.pessoaCadastrante = pessoaCadastrante;
	}

	public Boolean getAderirPrograma() {
		return aderirPrograma;
	}

	public void setAderirPrograma(Boolean aderirPrograma) {
		this.aderirPrograma = aderirPrograma;
	}

	public String getArquivoGeorreferenciamento() {
		return arquivoGeorreferenciamento;
	}

	public void setArquivoGeorreferenciamento(String arquivoGeorreferenciamento) {
		this.arquivoGeorreferenciamento = arquivoGeorreferenciamento;
	}

	public Projecao getProjecaoGeorreferenciamento() {
		return projecaoGeorreferenciamento;
	}

	public void setProjecaoGeorreferenciamento(Projecao projecaoGeorreferenciamento) {
		this.projecaoGeorreferenciamento = projecaoGeorreferenciamento;
	}

	public RegularizacaoPassivoApp getRegularizacaoPassivoApp() {
		return this.regularizacaoPassivoApp;
	}

	public void setRegularizacaoPassivoApp(RegularizacaoPassivoApp regularizacaoPassivoApp) {
		this.regularizacaoPassivoApp = regularizacaoPassivoApp;
	}

	public RegularizacaoPassivoRL getRegularizacaoPassivoRL() {
		return this.regularizacaoPassivoRL;
	}

	public void setRegularizacaoPassivoRL(RegularizacaoPassivoRL regularizacaoPassivoRL) {
		this.regularizacaoPassivoRL = regularizacaoPassivoRL;
	}

	public Boolean getPossuiTituloCotaReservaLegal() {
		return possuiTituloCotaReservaLegal;
	}

	public void setPossuiTituloCotaReservaLegal(
			Boolean possuiTituloCotaReservaLegal) {
		this.possuiTituloCotaReservaLegal = possuiTituloCotaReservaLegal;
	}

	public SobreposicaoAreaImovel getSobreposicaoAreaImovel() {
		return sobreposicaoAreaImovel;
	}

	public void setSobreposicaoAreaImovel(SobreposicaoAreaImovel sobreposicaoAreaImovel) {
		this.sobreposicaoAreaImovel = sobreposicaoAreaImovel;
	}

	public MetodoRecuperacaoAreaRestauracao getMetodoRecuperacaoAreaRestauracao() {
		return metodoRecuperacaoAreaRestauracao;
	}

	public void setMetodoRecuperacaoAreaRestauracao(
			MetodoRecuperacaoAreaRestauracao metodoRecuperacaoAreaRestauracao) {
		this.metodoRecuperacaoAreaRestauracao = metodoRecuperacaoAreaRestauracao;
	}

	public Boolean getPossuiMultasEmAberto() {
		return possuiMultasEmAberto;
	}

	public void setPossuiMultasEmAberto(Boolean possuiMultasEmAberto) {
		this.possuiMultasEmAberto = possuiMultasEmAberto;
	}

	public Boolean getExisteTermoAjusteConduta() {
		return existeTermoAjusteConduta;
	}

	public void setExisteTermoAjusteConduta(Boolean existeTermoAjusteConduta) {
		this.existeTermoAjusteConduta = existeTermoAjusteConduta;
	}

	public Boolean getSobrePosicaoAreaTotal() {
		return sobrePosicaoAreaTotal;
	}

	public void setSobrePosicaoAreaTotal(Boolean sobrePosicaoAreaTotal) {
		this.sobrePosicaoAreaTotal = sobrePosicaoAreaTotal;
	}

	public String getReciboCarNacional() {
		return reciboCarNacional;
	}

	public void setReciboCarNacional(String reciboCarNacional) {
		this.reciboCarNacional = reciboCarNacional;
	}

	/**
	 * Entidade que representa os Documentos de Reserva Legal associados a um Processo Administrativo.
	 */
	@OneToMany(mappedBy = "cAR", cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private List<DocumentoReservaLegalAprovada> documentoReservaLegalAprovadas = new ArrayList<DocumentoReservaLegalAprovada>();

	/**
	 *
	 */
	public List<DocumentoReservaLegalAprovada> getDocumentoReservaLegalAprovadas() {
		return documentoReservaLegalAprovadas;
	}

	/**
	 * Entidade que representa um documento que comprova a propriedade, posse ou concessão do Imóvel
	 */
	@OneToMany(mappedBy = "cAR", cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private List<DocumentoPropriedadeImovel> documentoPropriedadeImoveis = new ArrayList<DocumentoPropriedadeImovel>();

	/**
	 *
	 */
	public List<DocumentoPropriedadeImovel> getDocumentoPropriedadeImoveis() {
		return documentoPropriedadeImoveis;
	}

	/**
	 * Entidade que representa um documento que comprova Áreas de Servidão Administrativa, Servidão Ambiental e Reserva Particular de Patrimônio Natural (RPPN)
	 */
	@OneToMany(mappedBy = "cAR", cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private List<DocumentoComprobatorioCar> documentoComprobatorioCares = new ArrayList<DocumentoComprobatorioCar>();

	public List<DocumentoComprobatorioCar> getDocumentoComprobatorioCares() {
		return documentoComprobatorioCares;
	}

	/**
	 * Entidade que representa os Áreas de Reserva Legal associados a um CAR.
	 */
	@OrderBy("classe")
	@OneToMany(mappedBy = "cAR", cascade = { CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private List<AreaImovel> areaImoveis = new ArrayList<AreaImovel>();

	/**
	 *
	 */
	public List<AreaImovel> getAreaImoveis() {
		return areaImoveis;
	}

	/**
	 *
	 */
	@OneToMany(mappedBy = "car", cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private List<AlternativaCompensacaoCar> alternativasCompensacaoCar = new ArrayList<AlternativaCompensacaoCar>();

	/**
	 *
	 */
	public List<AlternativaCompensacaoCar> getAlternativasCompensacaoCar() {
		return alternativasCompensacaoCar;
	}

	/**
	 *
	 */
	@OneToMany(mappedBy = "cAR", cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private List<PassivoInfracaoCar> passivoInfracaoCares = new ArrayList<PassivoInfracaoCar>();

	/**
	 *
	 */
	public List<PassivoInfracaoCar> getPassivoInfracaoCares() {
		return passivoInfracaoCares;
	}

	/**
	 * Entidade que representa os possíveis processos de Reserva legal atualmente em andamento no imasul
	 */
	@OneToMany(mappedBy = "cAR", cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private List<ProcessoReservaLegalAndamentoCAR> processosReservaLegalAndamentoCAR = new ArrayList<ProcessoReservaLegalAndamentoCAR>();

	/**
	 *
	 */
	public List<ProcessoReservaLegalAndamentoCAR> getProcessosReservaLegalAndamentoCAR() {
		return processosReservaLegalAndamentoCAR;
	}

	/**
	 *
	 */
	@OneToMany(mappedBy = "cAR", cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private List<PradeCar> pradeCares = new ArrayList<PradeCar>();

	/**
	 *
	 */
	public List<PradeCar> getPradeCares() {
		return pradeCares;
	}

	/**
	 *
	 */
	@DiffIgnore
	@OneToMany(mappedBy = "car", cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private List<ConflitoPerimetroCar> conflitoPerimetroCars = new ArrayList<ConflitoPerimetroCar>();

	/**
	 *
	 */
	public List<ConflitoPerimetroCar> getConflitoPerimetroCars() {
		return conflitoPerimetroCars;
	}

	/**
	 *
	 */
	@OneToMany(mappedBy = "car", cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private List<TituloCotaReservaLegal> titulosCotaReservaLegal = new ArrayList<TituloCotaReservaLegal>();

	/**
	 *
	 */
	public List<TituloCotaReservaLegal> getTitulosCotaReservaLegal() {
		return titulosCotaReservaLegal;
	}

	public String getNomeCompleto(){
		String nomeCompleto = "";
		if(this.getImovel() != null && this.getImovel().getNome() != null)
			nomeCompleto = this.getImovel().getNome();
		if(this.getNumero() != null)
			nomeCompleto = this.getNumero() + " - " + nomeCompleto;
		return nomeCompleto;
	}

	public Boolean isPendencia(){
		Boolean pendencia = false;
		if(this.regularizacaoPassivoApp != null && (this.regularizacaoPassivoApp.getPendenciaPradaAPP() != null &&
													this.regularizacaoPassivoApp.getPendenciaPradaAPP())){
			pendencia = true;
		}
		if(this.regularizacaoPassivoRL != null && ((this.regularizacaoPassivoRL.getPendenciaPradaRL() && this.regularizacaoPassivoRL.getPendenciaPradaRL()) ||
													(this.regularizacaoPassivoRL.getPendenciaAlternativaCompensacaoRL() != null && this.regularizacaoPassivoRL.getPendenciaAlternativaCompensacaoRL()))){
			pendencia = true;
		}
		return pendencia;
	}

	public boolean hasRegularizacaoPassivoAPPSelecionada(){
		if(this.regularizacaoPassivoApp != null){
			if(this.regularizacaoPassivoApp.getRecomposicao() != null && this.regularizacaoPassivoApp.getRecomposicao())
				return true;
			if(this.regularizacaoPassivoApp.getRegeracaoVegetacaoNativa() != null && this.regularizacaoPassivoApp.getRegeracaoVegetacaoNativa())
				return true;
		}
		return false;
	}

	public boolean hasRegularizacaoPassivoRLSelecionada(){
		if(this.regularizacaoPassivoRL != null){
			if(this.regularizacaoPassivoRL.getRecomposicao() != null && this.regularizacaoPassivoRL.getRecomposicao())
				return true;
			if(this.regularizacaoPassivoRL.getRegeracaoVegetacaoNativa() != null && this.regularizacaoPassivoRL.getRegeracaoVegetacaoNativa())
				return true;
			if(this.regularizacaoPassivoRL.getCompensacao() != null && this.regularizacaoPassivoRL.getCompensacao())
				return true;
		}
		return false;
	}

	/**
	 *
	 */
	public Boolean getAceitoTermoAdesaoPRA() {
		return this.aceitoTermoAdesaoPRA;
	}

	/**
	 *
	 */
	public void setAceitoTermoAdesaoPRA(Boolean aceitoTermoAdesaoPRA) {
		this.aceitoTermoAdesaoPRA = aceitoTermoAdesaoPRA;
	}

	/**
	 *
	 */
	public String getCodigoSeguranca() {
		return this.codigoSeguranca;
	}

	/**
	 *
	 */
	public void setCodigoSeguranca(String codigoSeguranca) {
		this.codigoSeguranca = codigoSeguranca;
	}

	/**
	 * @return the configuracaoCobrancaCAR
	 */
	public ConfiguracaoCobrancaCAR getConfiguracaoCobrancaCAR() {
		return configuracaoCobrancaCAR;
	}

	/**
	 * @param configuracaoCobrancaCAR the configuracaoCobrancaCAR to set
	 */
	public void setConfiguracaoCobrancaCAR(
			ConfiguracaoCobrancaCAR configuracaoCobrancaCAR) {
		this.configuracaoCobrancaCAR = configuracaoCobrancaCAR;
	}

	/**
	 * @return the situacaoPagamento
	 */
	public SituacaoPagamentoCar getSituacaoPagamento() {
		return situacaoPagamento;
	}

	/**
	 * @param situacaoPagamento the situacaoPagamento to set
	 */
	public void setSituacaoPagamento(SituacaoPagamentoCar situacaoPagamento) {
		this.situacaoPagamento = situacaoPagamento;
	}

	public Boolean getSubmetidoAnaliseAutomatica(){
		return this.sobrePosicaoAreaTotal != null;
	}

	public String getCentroide() {
		return centroide;
	}

	public void setCentroide(String centroide) {
		this.centroide = centroide;
	}

	public Pessoa getResponsavelAprovacao() {
		return responsavelAprovacao;
	}

	public void setResponsavelAprovacao(Pessoa responsavelAprovacao) {
		this.responsavelAprovacao = responsavelAprovacao;
	}

	public Date getDataAprovacao() {
		return dataAprovacao;
	}

	public void setDataAprovacao(Date dataAprovacao) {
		this.dataAprovacao = dataAprovacao;
	}

	public Double getAreaTotalApp() {
		return areaTotalApp;
	}

	public void setAreaTotalApp(Double areaTotalApp) {
		this.areaTotalApp = areaTotalApp;
	}

	public Date getDataRetornoSicar() {
		return dataRetornoSicar;
	}

	public void setDataRetornoSicar(Date dataRetornoSicar) {
		this.dataRetornoSicar = dataRetornoSicar;
	}

	public Boolean getCarCadastranteCertificadoINCRA() {
		return carCadastranteCertificadoINCRA;
	}

	public void setCarCadastranteCertificadoINCRA(
			Boolean carCadastranteCertificadoINCRA) {
		this.carCadastranteCertificadoINCRA = carCadastranteCertificadoINCRA;
	}

	public Boolean getCarConflitanteCertificadoINCRA() {
		return carConflitanteCertificadoINCRA;
	}

	public void setCarConflitanteCertificadoINCRA(
			Boolean carConflitanteCertificadoINCRA) {
		this.carConflitanteCertificadoINCRA = carConflitanteCertificadoINCRA;
	}

	public Integer getPrazoVigenciaTCRAE() {
		return prazoVigenciaTCRAE;
	}

	public void setPrazoVigenciaTCRAE(Integer prazoVigenciaTCRAE) {
		this.prazoVigenciaTCRAE = prazoVigenciaTCRAE;
	}

	public TipoTemporariedadeTCRAE getTemporariedadeTCRAE() {
		return temporariedadeTCRAE;
	}

	public void setTemporariedadeTCRAE(TipoTemporariedadeTCRAE temporariedadeTCRAE) {
		this.temporariedadeTCRAE = temporariedadeTCRAE;
	}

	public List<DocumentoTecnicoCar> getDocumentosTecnicoCar() {
		return documentosTecnicoCar;
	}

	public RegimeDeUso getRegimeDeUso() {
		return regimeDeUso;
	}

	public void setRegimeDeUso(RegimeDeUso regimeDeUso) {
		this.regimeDeUso = regimeDeUso;
	}

	public String getCodSegurancaTitulo() {
		return codSegurancaTitulo;
	}


	public Integer getNumeroTituloCotas() {
		return numeroTituloCotas;
	}

	public void setNumeroTituloCotas(Integer numeroTituloCotas) {
		this.numeroTituloCotas = numeroTituloCotas;
	}


	public void setCodSegurancaTitulo(String codSegurancaTitulo) {
		this.codSegurancaTitulo = codSegurancaTitulo;
	}


	public Boolean getPossuiRLEmOutroImovelCondominio() {
		return possuiRLEmOutroImovelCondominio;
	}

	public CondicaoAnaliseSicar getCondicaoAnaliseSicar() {
		return condicaoAnaliseSicar;
	}

	public void setCondicaoAnaliseSicar(CondicaoAnaliseSicar condicaoAnaliseSicar) {
		this.condicaoAnaliseSicar = condicaoAnaliseSicar;
	}

	public Boolean getSolicitacaoDeCancelamentoDeferida() {
		return solicitacaoDeCancelamentoDeferida;
	}

	public void setSolicitacaoDeCancelamentoDeferida(Boolean solicitacaoDeCancelamentoDeferida) {
		this.solicitacaoDeCancelamentoDeferida = solicitacaoDeCancelamentoDeferida;
	}

	public void setPossuiRLEmOutroImovelCondominio(Boolean possuiRLEmOutroImovelCondominio) {
		this.possuiRLEmOutroImovelCondominio = possuiRLEmOutroImovelCondominio;
		if (possuiRLEmOutroImovelCondominio != null && possuiRLEmOutroImovelCondominio) {
			setAderirPrograma(false);
		}
	}

	public Boolean getBloqueadoEdicao() {
		return bloqueadoEdicao;
	}

	public void setBloqueadoEdicao(Boolean bloqueadoEdicao) {
		this.bloqueadoEdicao = bloqueadoEdicao;
	}

	public String getOrigemBloqueio() {
		return origemBloqueio;
	}

	public void setOrigemBloqueio(String origemBloqueio) {
		this.origemBloqueio = origemBloqueio;
	}

	public boolean isBloqueadoEdicao() {
		return this.bloqueadoEdicao;
	}

	public Pessoa getTecnicoBloqueioEdicao() {
		return tecnicoBloqueioEdicao;
	}

	public void setTecnicoBloqueioEdicao(Pessoa tecnicoBloqueioEdicao) {
		this.tecnicoBloqueioEdicao = tecnicoBloqueioEdicao;
	}

	public Date getDataBloqueioEdicao() {
		return dataBloqueioEdicao;
	}

	public void setDataBloqueioEdicao(Date dataBloqueioEdicao) {
		this.dataBloqueioEdicao = dataBloqueioEdicao;
	}
	public Double getRegimeUsoarea() {
		return RegimeUsoarea;
	}

	public void setRegimeUsoarea(Double regimeUsoarea) {
		RegimeUsoarea = regimeUsoarea;
	}

	public Boolean getMostrarSaldoCotasCRAE() {
		return mostrarSaldoCotasCRAE;
	}

	public void setMostrarSaldoCotasCRAE(Boolean mostrarSaldoCotasCRAE) {
		this.mostrarSaldoCotasCRAE = mostrarSaldoCotasCRAE;
	}

	public String getTipoDocumento() {
		return tipoDocumento;
	}

	public void setTipoDocumento(String tipoDocumento) {
		this.tipoDocumento = tipoDocumento;
	}

	public Date getDataHoraSuspensao() {
		return dataHoraSuspensao;
	}

	public void setDataHoraSuspensao(Date dataHoraSuspensao) {
		this.dataHoraSuspensao = dataHoraSuspensao;
	}

	public Integer getNumeroRelatorio() {
		return numeroRelatorio;
	}

	public void setNumeroRelatorio(Integer numeroRelatorio) {
		this.numeroRelatorio = numeroRelatorio;
	}

    public String getNumeroIdentificacao() {
        return numeroIdentificacao;
    }

    public void setNumeroIdentificacao(String numeroIdentificacao) {
        this.numeroIdentificacao = numeroIdentificacao;
    }

    public String getNomeIdentificacao() {
        return nomeIdentificacao;
    }

    public void setNomeIdentificacao(String nomeIdentificacao) {
        this.nomeIdentificacao = nomeIdentificacao;
    }

	public String getSituacaoAnalise() {
		return situacaoAnalise;
	}

	public void setSituacaoAnalise(String situacaoAnalise) {
		this.situacaoAnalise = situacaoAnalise;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;

		if (!(o instanceof CAR)) return false;

		CAR car = (CAR) o;

		return new EqualsBuilder()
				.appendSuper(super.equals(o))
				.append(getId(), car.getId())
				.append(getNumero(), car.getNumero())
				.append(getNumeroRelatorio(), car.getNumeroRelatorio())
				.append(getNumeroTituloCotas(), car.getNumeroTituloCotas())
				.isEquals();
	}

	@Override
	public int hashCode() {
		return new HashCodeBuilder(17, 37)
				.appendSuper(super.hashCode())
				.append(getId())
				.append(getNumero())
				.append(getNumeroRelatorio())
				.append(getNumeroTituloCotas())
				.toHashCode();
	}

	public boolean isAdicionadoAPauta() {
		return adicionadoAPauta;
	}

	public void setAdicionadoAPauta(boolean adicionadoAPauta) {
		this.adicionadoAPauta = adicionadoAPauta;
	}

	public String getHashBlockchain() {
		return hashBlockchain;
	}

	public void setHashBlockchain(String hashBlockchain) {
		this.hashBlockchain = hashBlockchain;
	}
}

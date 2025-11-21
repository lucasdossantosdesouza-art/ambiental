package br.gov.ms.imasul.siriema.entity;

import java.util.Date;

import javax.persistence.*;

import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.Bioma;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;
import br.gov.ms.imasul.siriema.domain.TipoTemporariedadeTCRAE;

/**
 * RazaoCompensacao Entidade que representa uma movimentação na conta corrente
 * de alternativa de compensação de um CAR
 */
@Entity
@Table(name = "f_MovimentacaoCompensacao")
@NamedQueries({
		@NamedQuery(name = "MovimentacaoCompensacao.findAllMovimentacoesdoacaoByTipoAndCar", query = "Select m From MovimentacaoCompensacao m where m.carOrigem = :car And m.tipoAlternativaCompensacaoCar = :tipo "
				+ " And m.situacaoMovimentoCompensacao in (br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.PENDENTE,"
				+ " br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.APROVADO, br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO) "
				+ " And m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.DOACAO"),
		@NamedQuery(name = "MovimentacaoCompensacao.findAllMovimentacoesByTransacaoMovimentacaoCompensacao",
				query = "Select m From MovimentacaoCompensacao m Where m.transacaoMovimentacaoCompensacao = :transacao"
						+ " And m.situacaoMovimentoCompensacao = br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.PENDENTE"),
		@NamedQuery(name = "MovimentacaoCompensacao.findAllMovimentacoesPendentesDePedidoByTipoAndCar",
				query = "Select m From MovimentacaoCompensacao m Where (m.carDestino = :car or m.carOrigem = :car)"
						+ " And m.tipoAlternativaCompensacaoCar = :tipo "
						+ " And m.situacaoMovimentoCompensacao = br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.PENDENTE"
						+ " And m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.PEDIDO"),
		@NamedQuery(name = "MovimentacaoCompensacao.findAllMovimentacoesPendentesDeDoacaoByTipoAndCar",
				query = "Select m From MovimentacaoCompensacao m Where (m.carDestino = :car or m.carOrigem = :car)"
						+ " And m.tipoAlternativaCompensacaoCar = :tipo "
						+ " And m.situacaoMovimentoCompensacao = br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.PENDENTE"
						+ " And m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.DOACAO"),
		@NamedQuery(name = "MovimentacaoCompensacao.findAllMovimentacoesPendentesDeDoacaoByTipoAndTcraeCar",
				query = "Select m From MovimentacaoCompensacao m "
						+ " Join m.contaCorrenteConpensacao cc"
						+ " where cc.tcraeCar = :tcraeCar"
						+ " And (m.carDestino = :car or m.carOrigem = :car)"
						+ " And m.tipoAlternativaCompensacaoCar = :tipo "
						+ " And m.situacaoMovimentoCompensacao = br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.PENDENTE"
						+ " And m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.DOACAO"),
		@NamedQuery(name = "MovimentacaoCompensacao.findMovimentacaoPedidoPendenteByCarOrigemAndTipo", query = "Select m From MovimentacaoCompensacao m where m.carDestino = :carDestino "
				+ "And m.tipoAlternativaCompensacaoCar = :tipo "
				+ " And m.situacaoMovimentoCompensacao = br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.PENDENTE"
				+ " And m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.PEDIDO"),
		@NamedQuery(name = "MovimentacaoCompensacao.findMovimentacaoPedidoPendenteByCarOrigemAndTipoAndBioma", query = "Select m From MovimentacaoCompensacao m where m.carDestino = :carDestino "
						+ "And m.tipoAlternativaCompensacaoCar = :tipo "
						+ " And m.situacaoMovimentoCompensacao = br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.PENDENTE"
						+ " And m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.PEDIDO"
						+ " And m.bioma = :bioma "),
		@NamedQuery(name = "MovimentacaoCompensacao.findTodasMovimentacoesdoacaoByTipoAndCar", query = "Select m From MovimentacaoCompensacao m where m.carOrigem = :car And m.tipoAlternativaCompensacaoCar = :tipo "
				+ " And m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.DOACAO"),
		@NamedQuery(name = "MovimentacaoCompensacao.findTodasMovimentacoesdoacaoByTipoAndTcraeCar",
				query = "Select m From MovimentacaoCompensacao m Join m.contaCorrenteConpensacao cc"
				+ " where cc.tcraeCar = :tcraeCar And m.carOrigem = :car And m.tipoAlternativaCompensacaoCar = :tipo"
				+ " And m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.DOACAO"),
		@NamedQuery(name = "MovimentacaoCompensacao.findTodasMovimentacoesPedidoByTipoAndCar", query = "Select m From MovimentacaoCompensacao m where m.carOrigem = :car And m.tipoAlternativaCompensacaoCar = :tipo "
				+ " And m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.PEDIDO"),
		@NamedQuery(name = "MovimentacaoCompensacao.findAllMovimentacoesdoacaoByTipoAndCarAndBioma", query = "Select m From MovimentacaoCompensacao m where m.carOrigem = :car And m.tipoAlternativaCompensacaoCar = :tipo "
				+ " And m.situacaoMovimentoCompensacao in (br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.APROVADO,"
				+ " br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO)"
				+ " And m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.DOACAO"
				+ " And m.bioma = :bioma"),
		@NamedQuery(name = "MovimentacaoCompensacao.findAllMovimentacoesdoacaoByTcraeAndTipoAndCarAndBioma",
				query = "Select m From MovimentacaoCompensacao m Join m.contaCorrenteConpensacao cc"
				+ " where cc.tcraeCar = :tcraeCar And m.carOrigem = :car And m.tipoAlternativaCompensacaoCar = :tipo "
				+ " And m.situacaoMovimentoCompensacao in (br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.APROVADO,"
				+ " br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO)"
				+ " And m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.DOACAO"
				+ " And m.bioma = :bioma"),
		@NamedQuery(name = "MovimentacaoCompensacao.findMovimentacaoPedidoPendenteByCarOrigemAndCarDestinoAndTipoAndBiomaAndSituacaoAndRazao",
				query = "Select m From MovimentacaoCompensacao m where "
						+ " m.carOrigem = :carOrigem  "
						+ " And m.carDestino = :carDestino "
						+ " And m.tipoAlternativaCompensacaoCar = :tipo "
						+ " And m.bioma = :bioma "
						+ " And m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.DOACAO"
						+ " And m.situacaoMovimentoCompensacao in (br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO,"
						+ "br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.PENDENTE,"
						+ "br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.APROVADO)"),
		@NamedQuery(name = "MovimentacaoCompensacao.findMovimentacaoPedidoPendenteByTcraeCARAndCarDestinoAndTipoAndBiomaAndSituacaoAndRazao",
				query = "Select m From MovimentacaoCompensacao m"
						+ " Join m.contaCorrenteConpensacao cc"
						+ " where cc.tcraeCar = :tcraeCar"
						+ " And m.carDestino = :carDestino"
						+ " And m.tipoAlternativaCompensacaoCar = :tipo"
						+ " And m.bioma = :bioma"
						+ " And m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.DOACAO"
						+ " And m.situacaoMovimentoCompensacao in (br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO,"
						+ " br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.PENDENTE,"
						+ " br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.APROVADO)"),
		@NamedQuery(name = "MovimentacaoCompensacao.getCARsDestinoByCAROrigem", query="Select m.carDestino From MovimentacaoCompensacao m " +
																					  " Where m.carOrigem = :carOrigem "
																						+ " And m.tipoAlternativaCompensacaoCar = br.gov.ms.imasul.siriema.domain.TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO "
																						+ " and m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.DOACAO"),
		@NamedQuery(name = "MovimentacaoCompensacao.getByAlternativaCompensacao", query="Select m From MovimentacaoCompensacao m Where m.alternativaCompensacao = :alternativaCompensacao"),
		@NamedQuery(name = "MovimentacaoCompensacao.getComTransacaoAndSolicitacaoByAlternativaCompensacao", query="Select m From MovimentacaoCompensacao m JOIN FETCH m.transacaoMovimentacaoCompensacao transacao JOIN FETCH transacao.solicitacaoCancelamentoTCRAE Where m.alternativaCompensacao = :alternativaCompensacao"),

		@NamedQuery(name = "MovimentacaoCompensacao.getCARsOrigemByCARDestino", query="Select m.carOrigem From MovimentacaoCompensacao m " +
																				   " Where m.carDestino = :carDestino "
																				  + " And m.tipoAlternativaCompensacaoCar = br.gov.ms.imasul.siriema.domain.TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO " +
																					" and m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.PEDIDO" +
																					" and m.situacaoMovimentoCompensacao in (br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO, br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.PENDENTE) "),
		@NamedQuery(name = "MovimentacaoCompensacao.findMovimentacoesByCarAndSituacao", query="Select m From MovimentacaoCompensacao m Where ((m.carOrigem = :car And m.situacaoMovimentoCompensacao in :situacao and m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.DOACAO)"
																							 +"   or (m.carDestino = :car and m.situacaoMovimentoCompensacao in :situacao and m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.PEDIDO))"),
		@NamedQuery(name = "MovimentacaoCompensacao.findMovimentacoesByTransacaoPedidoAndCaminhoRelatorio", query = "Select m From MovimentacaoCompensacao m Where m.carDestino = :carDestino " +
				" And m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.PEDIDO" +
				" And m.transacaoMovimentacaoCompensacao.caminhoRelatorioSolicitacaoCompensacao is null "),
		@NamedQuery(name = "MovimentacaoCompensacao.findMovimentacoesByCarAndSituacaoAndAlternativaCompensacaoCar", query="Select COUNT(m) From MovimentacaoCompensacao m Where m.carDestino = :car AND m.alternativaCompensacao.tipoAlternativaCompensacaoCar =:tipoAlternativaCompensacaoCar  And m.situacaoMovimentoCompensacao in :situacao "),
		@NamedQuery(name = "MovimentacaoCompensacao.findMovimentacoesCompensacaoTCRAEAprovadasByCarOrigem", 
		query = "Select m From MovimentacaoCompensacao m where "
				+ " m.carOrigem = :carOrigem  "
				+ " And m.tipoAlternativaCompensacaoCar = br.gov.ms.imasul.siriema.domain.TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE "
				+ " And m.situacaoMovimentoCompensacao = br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO"
				+ " And m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.DOACAO"),
		@NamedQuery(name = "MovimentacaoCompensacao.findMovimentacoesCompensacaoTCRAEAguardandoAprovacaoAprovadasByCarOrigem",
				query = "Select m From MovimentacaoCompensacao m where "
						+ " m.carOrigem = :carOrigem  "
						+ " And m.tipoAlternativaCompensacaoCar = br.gov.ms.imasul.siriema.domain.TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE "
						+ " And m.situacaoMovimentoCompensacao IN ("
						+ " br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO, "
						+ " br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.APROVADO) "

						+ " And m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.DOACAO"),
		@NamedQuery(name = "MovimentacaoCompensacao.findMovimentacoesCompensacaoTCRLCAguardandoAprovacaoAprovadasByCarOrigem",
				query = "Select m From MovimentacaoCompensacao m where "
						+ " m.carOrigem = :carOrigem  "
						+ " And m.tipoAlternativaCompensacaoCar = br.gov.ms.imasul.siriema.domain.TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO "
						+ " And m.situacaoMovimentoCompensacao IN ("
						+ " br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO, "
						+ " br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.APROVADO) "

						+ " And m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.DOACAO"),
        @NamedQuery(name = "MovimentacaoCompensacao.findPedidoMovimentacoesCompensacaoTCRLCByCarOrigem",
                query = "Select m From MovimentacaoCompensacao m where "
                        + " m.carOrigem = :carOrigem  "
                        + " And m.carDestino = :carDestino"
                        + " And m.tipoAlternativaCompensacaoCar = br.gov.ms.imasul.siriema.domain.TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO "
                        + " And m.situacaoMovimentoCompensacao IN ( br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO , br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.APROVADO)"
                        + " And m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.PEDIDO"),
		@NamedQuery(name = "MovimentacaoCompensacao.findPedidoMovimentacoesCompensacaoTCRAEByCarOrigem",
				query = "Select m From MovimentacaoCompensacao m where "
						+ " m.carOrigem = :carOrigem  "
						+ " And m.carDestino = :carDestino"
						+ " And m.bioma = :bioma  "
						+ " And m.tipoAlternativaCompensacaoCar = br.gov.ms.imasul.siriema.domain.TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE "
						+ " And m.situacaoMovimentoCompensacao IN ( br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO , br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.APROVADO)"
						+ " And m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.PEDIDO"),
		@NamedQuery(name = "MovimentacaoCompensacao.findPedidoMovimentacaoCompensacaoByCarOrigemAndCarDestinoAndRazaoAndTipo",
				query = "Select m From MovimentacaoCompensacao m where m.carOrigem = :carOrigem "
						+ "And m.carDestino = :carDestino "
						+ "And m.razaoCompensacao = :razaoCompensacao "
						+ "And m.tipoAlternativaCompensacaoCar = :tipoAlternativaCompensacaoCar"),
		@NamedQuery(name = "MovimentacaoCompensacao.findMovimentacaoCompensacaoBySituacaoAndTipo",
				query = "Select m From MovimentacaoCompensacao m where (m.carOrigem = :car "
						+ "or m.carDestino = :car) "
						+ "And m.situacaoMovimentoCompensacao in :situacoes "
						+ "And m.tipoAlternativaCompensacaoCar = :tipoAlternativaCompensacaoCar"),
		@NamedQuery(name = "MovimentacaoCompensacao.findMovimentacaoCompensacaoByCarOrigemAndSituacaoAndTipo",
				query = "Select m From MovimentacaoCompensacao m where m.carOrigem = :car "
						+ "And m.situacaoMovimentoCompensacao in :situacoes "
						+ "And m.tipoAlternativaCompensacaoCar = :tipoAlternativaCompensacaoCar"),
		@NamedQuery(name = "MovimentacaoCompensacao.findPedidoMovimentacaoCompensacaoByCarOrigemAndRazaoAndTipo", 
				query = "Select m From MovimentacaoCompensacao m where m.carOrigem = :carOrigem "
						+ "And m.razaoCompensacao = :razaoCompensacao "
						+ "And m.tipoAlternativaCompensacaoCar = :tipoAlternativaCompensacaoCar"),
		@NamedQuery(name = "MovimentacaoCompensacao.findAllMovimentacoesByContaCorrente",
				query = "Select m From MovimentacaoCompensacao m where m.contaCorrenteConpensacao = :conta"
						+ " And m.situacaoMovimentoCompensacao in :situacoes"),
		@NamedQuery(name = "MovimentacaoCompensacao.findAllMovimentacoesByTemporariedadeMaiorQueTCRAE",
				query = "Select m From MovimentacaoCompensacao m where m.contaCorrenteConpensacao = :conta"
						+ " And m.situacaoMovimentoCompensacao in :situacoes " +
						"   And m.duracao > :prazo"),
		@NamedQuery(name = "MovimentacaoCompensacao.countAllMovimentacoesByContaCorrente",
				query = "Select COUNT(m) From MovimentacaoCompensacao m where m.contaCorrenteConpensacao = :conta"
						+ " And m.situacaoMovimentoCompensacao in :situacoes"),
		@NamedQuery(name = "MovimentacaoCompensacao.findMovimentacoesByAlternativaCompensacao",
				query = "Select m From MovimentacaoCompensacao m where m.alternativaCompensacao = :alternativaCompensacao"),
		@NamedQuery(name = "MovimentacaoCompensacao.findMovimentacoesByCarByDoacao",
				query = "Select m From MovimentacaoCompensacao m where m.carOrigem = :carOrigem " +
						"and m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.DOACAO"),
		@NamedQuery(name = "MovimentacaoCompensacao.findMovimentacoesByCarDoacaoPendenteAguardandoAprovacaoECancelado",
				query = "Select distinct m From MovimentacaoCompensacao m where m.carOrigem = :carOrigem " +
						"and m.tipoAlternativaCompensacaoCar = :tipoAlternativaCompensacaoCar " +
						"and m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.DOACAO"),
		@NamedQuery(name = "MovimentacaoCompensacao.findMovimentacoesByCarDoacaoPendenteAguardandoAprovacaoECanceladoTCRAE",
				query = "Select distinct m From MovimentacaoCompensacao m " +
						"join m.contaCorrenteConpensacao c  " +
						"join c.tcraeCar tcraeCar " +
						"where tcraeCar = :tcraeCar " +
						"and m.carOrigem = :carOrigem " +
						"and m.tipoAlternativaCompensacaoCar = :tipoAlternativaCompensacaoCar " +
						"and m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.DOACAO"),
		@NamedQuery(name = "MovimentacaoCompensacao.findMovimentacoesDoacaoAprovadasOrAguardandoAprovacaoByCar",
				query = "Select m From MovimentacaoCompensacao m where m.carOrigem = :carOrigem " +
						"and m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.DOACAO " +
						"and (m.situacaoMovimentoCompensacao = br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO " +
						"or m.situacaoMovimentoCompensacao = br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.APROVADO)"),
		@NamedQuery(name = "MovimentacaoCompensacao.findMovimentacoesDoacaoAprovadasOrAguardandoAprovacaoByTcraeCar",
				query = "Select m From MovimentacaoCompensacao m " +
						"join m.contaCorrenteConpensacao c  " +
						"join c.tcraeCar tcraeCar " +
						"where tcraeCar = :tcraeCar " +
						"and m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.DOACAO " +
						"and (m.situacaoMovimentoCompensacao = br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO " +
						"or m.situacaoMovimentoCompensacao = br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.APROVADO)"),
		@NamedQuery(name = "MovimentacaoCompensacao.findMovimentacoesDoacaoByTcraeCar",
				query = "Select m From MovimentacaoCompensacao m " +
						"join m.contaCorrenteConpensacao c  " +
						"join c.tcraeCar tcraeCar " +
						"where tcraeCar = :tcraeCar " +
						"and m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.DOACAO"),
		@NamedQuery(name= "MovimentacaoCompensacao.findAllMovimentacoesByTransacao",
				query = "Select m From MovimentacaoCompensacao m where m.transacaoMovimentacaoCompensacao = :transacao"),
		@NamedQuery(name = "MovimentacaoCompensacao.findMovimentacoesByCarBeneficiarioPendentes",
                query = "Select m From MovimentacaoCompensacao m Where (m.carDestino = :car or m.carOrigem = :car)"
                        + " And m.tipoAlternativaCompensacaoCar = br.gov.ms.imasul.siriema.domain.TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE "
                        + " And m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.PEDIDO"),
		@NamedQuery(name = "MovimentacaoCompensacao.findMovimentacoesByCar",
				query = "Select m From MovimentacaoCompensacao m Where m.carDestino = :car or m.carOrigem = :car"),
		@NamedQuery(name = "MovimentacaoCompensacao.findMovimentacoesAndTransacoesAlternativaCompensacaoByCar",
				query = "Select m From MovimentacaoCompensacao m " +
						"	join m.transacaoMovimentacaoCompensacao tmc " +
						"	Where m.carDestino = :carDestino"),
		@NamedQuery(name = "MovimentacaoCompensacao.findMovimentacoesByContas",
				query = "Select m From MovimentacaoCompensacao m where m.contaCorrenteConpensacao In :contas"),
		@NamedQuery(name = "MovimentacaoCompensacao.findAllByCarOrigemAndCarDestinoAndTipoAlternativaAndRazaoAndBioma",
				query = "Select m From MovimentacaoCompensacao m " +
				"where m.carOrigem = :carOrigem and m.carDestino = :carDestino And m.tipoAlternativaCompensacaoCar = :tipoAlternativa "
				+ " And m.razaoCompensacao = :razao"
				+ " And m.bioma = :bioma"),
		@NamedQuery(name = "MovimentacaoCompensacao.findMovimentacoesByContaCorrentePessoa",
				query = "Select m From MovimentacaoCompensacao m where m.contaCorrentePessoaOrigem = :contaCorrentePessoa"
				+ " And m.situacaoMovimentoCompensacao in :situacoes"
				+ " And m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.DOACAO"),
		@NamedQuery(name = "MovimentacaoCompensacao.findAllMovimentacoesByCARAndSituacaoMovimentacaoCompensacaoDiferenteDeCancelado",
				query = "Select m From MovimentacaoCompensacao m Where (m.carDestino = :car or m.carOrigem = :car) " +
						"And m.situacaoMovimentoCompensacao != br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.CANCELADO"),
        @NamedQuery(name = "MovimentacaoCompensacao.findAllMovimentacoesByCarAndTcraeSituacao",
                query = "Select m From MovimentacaoCompensacao m "
                        +" join m.contaCorrenteConpensacao c  "
                        +" join c.tcraeCar tcrae"
                        +"	Where ((m.carOrigem = :car And m.situacaoMovimentoCompensacao in :situacao and m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.DOACAO)"
                        +"    or (m.carDestino = :car and m.situacaoMovimentoCompensacao in :situacao and m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.PEDIDO))"
                        +" and tcrae.situacaoTcraeCar not in (br.gov.ms.imasul.siriema.domain.SituacaoTcraeCar.EXCLUIDO, br.gov.ms.imasul.siriema.domain.SituacaoTcraeCar.RECUSADO)"),
        @NamedQuery(name = "MovimentacaoCompensacao.findByTcraeAndSituacaoTransacao",
                query = "Select m From MovimentacaoCompensacao m "
                        +"join m.contaCorrenteConpensacao c  "
                        +"join m.transacaoMovimentacaoCompensacao t "
                        +"where c.tcraeCar = :tcraeCar and "
                        +"m.situacaoMovimentoCompensacao not in (br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.CANCELADO, "
                        +" br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.VENCIDO) "),
        @NamedQuery(name = "MovimentacaoCompensacao.findMovimentacoesExclusao",
                query = "select m from MovimentacaoCompensacao m "
                        +"join MovimentacaoCompensacao mco on m.transacaoMovimentacaoCompensacao = mco.transacaoMovimentacaoCompensacao "
                        +"join ContaCorrenteCompensacao cc on cc = mco.contaCorrenteConpensacao "
                        +"join TcraeCar tc on cc.tcraeCar = tc "
                        +"where tc = :tcraeCar"),
		@NamedQuery(name = "MovimentacaoCompensacao.findByContaAndTcrae",
                query = "select m from MovimentacaoCompensacao m "
                        +"join ContaCorrenteCompensacao cc on cc = m.contaCorrenteConpensacao "
                        +"join TcraeCar tc on cc.tcraeCar = tc "
                        +"where tc = :tcraeCar"),
		@NamedQuery(name = "MovimentacaoCompensacao.findMovimentacaoPedidoPendenteByCarOrigemAndCarDestinoAndTipo",
				query = "Select m From MovimentacaoCompensacao m where "
						+ " m.carOrigem = :carOrigem  "
						+ " And m.carDestino = :carDestino "
						+ " And m.tipoAlternativaCompensacaoCar = :tipo "
						+ " And m.bioma = :bioma"),
@NamedQuery(name = "MovimentacaoCompensacao.findAllMovimentacoesdoacaoPendenteByTipoAndCar",
		query = "Select m From MovimentacaoCompensacao m Where (m.carDestino = :car or m.carOrigem = :car)"
				+ " And m.tipoAlternativaCompensacaoCar = :tipo "
				+ " And m.situacaoMovimentoCompensacao = br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.PENDENTE"
				+ " And m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.DOACAO"),
		@NamedQuery(name = "MovimentacaoCompensacao.findMovimentacoesByCarAndTipoTCRLC",
				query = "Select m From MovimentacaoCompensacao m Where (m.carDestino = :car or m.carOrigem = :car)"
						+ " And m.tipoAlternativaCompensacaoCar = br.gov.ms.imasul.siriema.domain.TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO "),
		@NamedQuery(name = "MovimentacaoCompensacao.findMovimentacaoDoacaoByMovimentacaoPedido",
				query = "Select m From MovimentacaoCompensacao m Where m.carOrigem = :carOrigem"
						+ " And m.carDestino = :carDestino"
						+ " And m.transacaoMovimentacaoCompensacao = :transacaoMovimentacaoCompensacao"
						+ " And m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.DOACAO"),
		@NamedQuery(name = "MovimentacaoCompensacao.findCarDoadorContaCorrenteCompensacaobyCarPedido",
				query = "Select m.carOrigem From MovimentacaoCompensacao m "
						+ " Where m.situacaoMovimentoCompensacao = br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.PENDENTE"
						+ " And m.carDestino = :model "
						+ " And m.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.DOACAO"
						+ " And m.contaCorrenteConpensacao is not null"),
		@NamedQuery(name = "MovimentacaoCompensacao.findMovimentacaoByNumeroRelatorioTransacaoMovimentacaoCompensacao",
				query = " select mc from MovimentacaoCompensacao mc " +
						"   inner join  TransacaoMovimentacaoCompensacao tmc on mc.transacaoMovimentacaoCompensacao = tmc " +
						" where tmc.numeroRelatorio = :numeroRelatorio"),
		@NamedQuery(name = "MovimentacaoCompensacao.findResponsavelCompensacaoTransferenciaByTransacao",
				query = " select ccp.pessoa from MovimentacaoCompensacao mc" +
						" join mc.contaCorrentePessoaOrigem ccp" +
						" where mc.transacaoMovimentacaoCompensacao = :transacaoMovimentacaoCompensacao" +
						" and mc.razaoCompensacao = br.gov.ms.imasul.siriema.domain.RazaoCompensacao.DOACAO")

})
@NamedNativeQueries({
	@NamedNativeQuery(name = "MovimentacaoCompensacao.sequenciaTermoTcrae", query = "SELECT NEXT VALUE FOR SequenciaTermoTcrae")
})

public class MovimentacaoCompensacao extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	private Double valor;

	/**
	 * 
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCriacao;

	/**
	 * 
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataAprovacao;
	
	/**
	 * 
	 */
	@SQLDate(message = " - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCancelamento;
	
	/**
	 * 
	 */
	private Integer duracao;

	@Column(name = "tipoTemporariedadeTcrae_id")
	@Enumerated
	private TipoTemporariedadeTCRAE tipoTemporariedadeTCRAE;

	/**
	 * 
	 */
	private Integer numeroTermo;
	
	/**
	 * 
	 */
	private String codigoSeguranca;
	
	/**
	 * 
	 */
	@JoinColumn(name = "carOrigem_id")
	@ManyToOne(targetEntity = CAR.class)
	private CAR carOrigem;

	/**
	 * 
	 */
	@JoinColumn(name = "carDestino_id")
	@ManyToOne(targetEntity = CAR.class)
	private CAR carDestino;

	/**
	 * 
	 */
	@JoinColumn(name = "bioma_id")
	@ManyToOne(targetEntity = Bioma.class)
	private Bioma bioma;

	/**
	 * 
	 */
	@JoinColumn(name = "fitofisionomia_id")
	@ManyToOne(targetEntity = Fitofisionomia.class)
	private Fitofisionomia fitofisionomia;

	/**
	 * 
	 */
	@Column(name = "tipoAlternativaCompensacao_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoAlternativaCompensacaoCar tipoAlternativaCompensacaoCar;

	/**
	 * 
	 */
	@Column(name = "razaoCompensacao_id")
	@Enumerated(EnumType.ORDINAL)
	private RazaoCompensacao razaoCompensacao;

	/**
	 * 
	 */
	@Column(name = "situacaoMovimentoCompensacao_id")
	@Enumerated(EnumType.ORDINAL)
	private SituacaoMovimentoCompensacao situacaoMovimentoCompensacao;
	
	/**
	 * 
	 */
	@Column(name = "razaoCancelamento_id")
	@Enumerated(EnumType.ORDINAL)
	private RazaoCancelamentoCompensacao razaoCancelamento;

	/**
	 * 
	 */
	@JoinColumn(name = "contaCorrenteCompensacao_id")
	@ManyToOne(targetEntity = ContaCorrenteCompensacao.class)
	private ContaCorrenteCompensacao contaCorrenteConpensacao;

	@JoinColumn(name = "contaCorrentePessoaOrigem_id")
	@ManyToOne
	private ContaCorrentePessoa contaCorrentePessoaOrigem;

	@JoinColumn(name = "alternativaCompensacao_id")
	@OneToOne(targetEntity = AlternativaCompensacaoCar.class)
	private AlternativaCompensacaoCar alternativaCompensacao;
	
	@JoinColumn(name = "responsavelcancelamento_id")
	@OneToOne(targetEntity = PessoaFisica.class)
	private PessoaFisica responsavelCancelamento;
	
	private String arquivo;
	
	@JoinColumn(name = "responsaveltermotcrae_id")
	@OneToOne(targetEntity = PessoaFisica.class)
	private Pessoa reponsavelTermoTCRAE;
	
	@SQLDate(message = " - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataHoraAnexoTermoTCRAE;

	/**
	 * Relacionamento com tabela de relatorio de compensação
	 */
	@JoinColumn(name = "transacaoMovimentacaoCompensacao_id")
	@ManyToOne(targetEntity = TransacaoMovimentacaoCompensacao.class, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
	private TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao;

	public MovimentacaoCompensacao(Double valor, Date dataCriacao,
			CAR carOrigem, Bioma bioma,
			TipoAlternativaCompensacaoCar tipoAlternativaCompensacaoCar,
			RazaoCompensacao razaoCompensacao,
			SituacaoMovimentoCompensacao situacaoMovimentoCompensacao,
			TipoTemporariedadeTCRAE tipoTemporariedadeTCRAE,
			Integer duracao, TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao) {
		super();
		this.valor = valor;
		this.dataCriacao = dataCriacao;
		this.carOrigem = carOrigem;
		this.bioma = bioma;
		this.tipoAlternativaCompensacaoCar = tipoAlternativaCompensacaoCar;
		this.razaoCompensacao = razaoCompensacao;
		this.situacaoMovimentoCompensacao = situacaoMovimentoCompensacao;
		this.tipoTemporariedadeTCRAE = tipoTemporariedadeTCRAE;
		this.duracao = duracao;
		this.transacaoMovimentacaoCompensacao = transacaoMovimentacaoCompensacao;
	}

	public MovimentacaoCompensacao() {
		super();
	}

	public MovimentacaoCompensacao(AlternativaCompensacaoCar alternativaCompensacao) {
		super();
		this.carOrigem = alternativaCompensacao.getCarCompensacao();
		this.carDestino = alternativaCompensacao.getCAR();
		this.tipoAlternativaCompensacaoCar = alternativaCompensacao.getTipoAlternativaCompensacaoCar();
		this.valor = alternativaCompensacao.getQuantidadeCotas();
		this.duracao = alternativaCompensacao.getDuracao();
		this.tipoTemporariedadeTCRAE = alternativaCompensacao.getTipoTemporariedadeTCRAE();
		this.bioma = alternativaCompensacao.getBioma();
		this.alternativaCompensacao = alternativaCompensacao;

	}

	/**
	 * 
	 */
	public Double getValor() {
		return this.valor;
	}

	/**
	 * 
	 */
	public void setValor(Double valor) {
		this.valor = valor;
	}

	/**
	 * 
	 */
	public Date getDataCriacao() {
		return this.dataCriacao;
	}

	/**
	 * 
	 */
	public void setDataCriacao(Date dataCriacao) {
		this.dataCriacao = dataCriacao;
	}

	/**
	 * 
	 */
	public Date getDataAprovacao() {
		return this.dataAprovacao;
	}

	/**
	 * 
	 */
	public void setDataAprovacao(Date dataAprovacao) {
		this.dataAprovacao = dataAprovacao;
	}

	/**
	 * 
	 */
	public Integer getDuracao() {
		return this.duracao;
	}

	/**
	 * 
	 */
	public void setDuracao(Integer duracao) {
		this.duracao = duracao;
	}

	public CAR getCarOrigem() {
		return carOrigem;
	}

	public void setCarOrigem(CAR carOrigem) {
		this.carOrigem = carOrigem;
	}

	public CAR getCarDestino() {
		return carDestino;
	}

	public void setCarDestino(CAR carDestino) {
		this.carDestino = carDestino;
	}

	public Bioma getBioma() {
		return bioma;
	}

	public void setBioma(Bioma bioma) {
		this.bioma = bioma;
	}

	public Fitofisionomia getFitofisionomia() {
		return fitofisionomia;
	}

	public void setFitofisionomia(Fitofisionomia fitofisionomia) {
		this.fitofisionomia = fitofisionomia;
	}

	public TipoAlternativaCompensacaoCar getTipoAlternativaCompensacaoCar() {
		return tipoAlternativaCompensacaoCar;
	}

	public void setTipoAlternativaCompensacaoCar(
			TipoAlternativaCompensacaoCar tipoAlternativaCompensacaoCar) {
		this.tipoAlternativaCompensacaoCar = tipoAlternativaCompensacaoCar;
	}

	public RazaoCompensacao getRazaoCompensacao() {
		return razaoCompensacao;
	}

	public void setRazaoCompensacao(RazaoCompensacao razaoCompensacao) {
		this.razaoCompensacao = razaoCompensacao;
	}

	public SituacaoMovimentoCompensacao getSituacaoMovimentoCompensacao() {
		return situacaoMovimentoCompensacao;
	}

	public void setSituacaoMovimentoCompensacao(
			SituacaoMovimentoCompensacao situacaoMovimentoCompensacao) {
		this.situacaoMovimentoCompensacao = situacaoMovimentoCompensacao;
	}

	public RazaoCancelamentoCompensacao getRazaoCancelamento() {
		return this.razaoCancelamento;
	}

	public void setRazaoCancelamento(RazaoCancelamentoCompensacao razaoCancelamento) {
		this.razaoCancelamento = razaoCancelamento;
	}

	public ContaCorrenteCompensacao getContaCorrenteConpensacao() {
		return contaCorrenteConpensacao;
	}

	public void setContaCorrenteConpensacao(
			ContaCorrenteCompensacao contaCorrenteConpensacao) {
		this.contaCorrenteConpensacao = contaCorrenteConpensacao;
	}
	
	public AlternativaCompensacaoCar getAlternativaCompensacao() {
		return alternativaCompensacao;
	}

	public void setAlternativaCompensacao(
			AlternativaCompensacaoCar alternativaCompensacao) {
		this.alternativaCompensacao = alternativaCompensacao;
	}

	public Date getDataCancelamento() {
		return dataCancelamento;
	}

	public void setDataCancelamento(Date dataCancelamento) {
		this.dataCancelamento = dataCancelamento;
	}

	public PessoaFisica getResponsavelCancelamento() {
		return responsavelCancelamento;
	}

	public void setResponsavelCancelamento(PessoaFisica responsavelCancelamento) {
		this.responsavelCancelamento = responsavelCancelamento;
	}

	public String getArquivo() {
		return arquivo;
	}

	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
	}

	public Pessoa getReponsavelTermoTCRAE() {
		return reponsavelTermoTCRAE;
	}

	public void setReponsavelTermoTCRAE(Pessoa reponsavelTermoTCRAE) {
		this.reponsavelTermoTCRAE = reponsavelTermoTCRAE;
	}

	public Date getDataHoraAnexoTermoTCRAE() {
		return dataHoraAnexoTermoTCRAE;
	}

	public void setDataHoraAnexoTermoTCRAE(Date dataHoraAnexoTermoTCRAE) {
		this.dataHoraAnexoTermoTCRAE = dataHoraAnexoTermoTCRAE;
	}
		
	public Integer getNumeroTermo() {
		return numeroTermo;
	}

	public void setNumeroTermo(Integer numeroTermo) {
		this.numeroTermo = numeroTermo;
	}

	public String getCodigoSeguranca() {
		return codigoSeguranca;
	}

	public void setCodigoSeguranca(String codigoSeguranca) {
		this.codigoSeguranca = codigoSeguranca;
	}

	public void setTipoTemporariedadeTCRAE(TipoTemporariedadeTCRAE tipoTemporariedadeTCRAE) {
		this.tipoTemporariedadeTCRAE = tipoTemporariedadeTCRAE;
	}

	public TipoTemporariedadeTCRAE getTipoTemporariedadeTCRAE() {
		return tipoTemporariedadeTCRAE;
	}

	public TransacaoMovimentacaoCompensacao getTransacaoMovimentacaoCompensacao() {
		return transacaoMovimentacaoCompensacao;
	}

	public void setTransacaoMovimentacaoCompensacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao) {
		this.transacaoMovimentacaoCompensacao = transacaoMovimentacaoCompensacao;
	}

	public ContaCorrentePessoa getContaCorrentePessoaOrigem() {
		return contaCorrentePessoaOrigem;
	}

	public void setContaCorrentePessoaOrigem(ContaCorrentePessoa contaCorrentePessoaOrigem) {
		this.contaCorrentePessoaOrigem = contaCorrentePessoaOrigem;
	}
}

package br.gov.ms.imasul.siriema.repository;

import br.gov.ms.imasul.siriema.domain.RazaoCompensacao;
import br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao;
import br.gov.ms.imasul.siriema.domain.TipoAlternativaCompensacaoCar;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.util.NumberUtil;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import org.apache.commons.collections.CollectionUtils;

import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;
import javax.persistence.Query;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

public class  MovimentacaoCompensacaoRepository extends BaseNonEjbBO<MovimentacaoCompensacao> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings("unchecked")
	public List<MovimentacaoCompensacao> findAllMovimentacoesDoacao(CAR model,TipoAlternativaCompensacaoCar tipo){
		
		Query query = dao.createNamedQuery("MovimentacaoCompensacao.findTodasMovimentacoesdoacaoByTipoAndCar")
						.setParameter("car", model)
						.setParameter("tipo", tipo);
		
		try {
			return query.getResultList();
		} catch (NoResultException e) {
			return new ArrayList<MovimentacaoCompensacao>();
		} catch (Exception e) {
			throw e;
		}
	}

	public List<MovimentacaoCompensacao> findAllMovimentacoesDoacao(TcraeCar tcraeCar,TipoAlternativaCompensacaoCar tipo){

		Query query = dao.createNamedQuery("MovimentacaoCompensacao.findTodasMovimentacoesdoacaoByTipoAndTcraeCar")
				.setParameter("tcraeCar", tcraeCar)
				.setParameter("car", tcraeCar.getCar())
				.setParameter("tipo", tipo);

		try {
			return query.getResultList();
		} catch (NoResultException e) {
			return new ArrayList<MovimentacaoCompensacao>();
		} catch (Exception e) {
			throw e;
		}
	}

	@SuppressWarnings("unchecked")
	public List<MovimentacaoCompensacao> findAllMovimentacoesByTransacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao) {

		Query query = dao.createNamedQuery("MovimentacaoCompensacao.findAllMovimentacoesByTransacao")
				.setParameter("transacao", transacaoMovimentacaoCompensacao);

		try {
			return query.getResultList();
		} catch (NoResultException e) {
			return new ArrayList<MovimentacaoCompensacao>();
		} catch (Exception e) {
			throw e;
		}
	}

	@SuppressWarnings("unchecked")
	public List<MovimentacaoCompensacao> findAllMovimentacoesPedido(CAR model, TipoAlternativaCompensacaoCar tipo) {

		Query query = dao.createNamedQuery("MovimentacaoCompensacao.findTodasMovimentacoesPedidoByTipoAndCar")
				.setParameter("car", model)
				.setParameter("tipo", tipo);

		try {
			return query.getResultList();
		} catch (NoResultException e) {
			return new ArrayList<MovimentacaoCompensacao>();
		} catch (Exception e) {
			throw e;
		}
	}
	
	@SuppressWarnings("unchecked")
	public List<CAR> getCARsDestinoByCAROrigem(CAR carOrigem) {
		try {
			return dao.createNamedQuery("MovimentacaoCompensacao.getCARsDestinoByCAROrigem").setParameter("carOrigem", carOrigem).getResultList();
		} catch (Exception e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na atualização dos dados.");
		}
	}

	@SuppressWarnings("unchecked")
	public List<CAR> getCARsOrigemByCARDestino(CAR carDestino) {
		try {
			return dao.createNamedQuery("MovimentacaoCompensacao.getCARsOrigemByCARDestino").setParameter("carDestino", carDestino).getResultList();
		} catch (Exception e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na atualização dos dados.");
		}
	}

	@SuppressWarnings("unchecked")
	public List<MovimentacaoCompensacao> findAllMovimentacoesDoacaoByTipoAndBioma(CAR model, TipoAlternativaCompensacaoCar tipo, Bioma bioma) {

		Query query = dao.createNamedQuery("MovimentacaoCompensacao.findAllMovimentacoesdoacaoByTipoAndCarAndBioma")
				.setParameter("car", model)
				.setParameter("tipo", tipo)
				.setParameter("bioma", bioma);

		try {
			return query.getResultList();
		} catch (NoResultException e) {
			return new ArrayList<MovimentacaoCompensacao>();
		} catch (Exception e) {
			throw e;
		}
	}

	@SuppressWarnings("unchecked")
	public List<MovimentacaoCompensacao> findMovimentacoesByContaCorrentePessoaAndSituacoes(ContaCorrentePessoa contaCorrentePessoa,
																								  EnumSet<SituacaoMovimentoCompensacao> situacoes){

		Query query = dao.createNamedQuery("MovimentacaoCompensacao.findMovimentacoesByContaCorrentePessoa")
				.setParameter("contaCorrentePessoa", contaCorrentePessoa)
				.setParameter("situacoes", situacoes);
		try {
			return query.getResultList();
		} catch (NoResultException e) {
			return new ArrayList<MovimentacaoCompensacao>();
		} catch (Exception e) {
			throw e;
		}
	}


	public List<MovimentacaoCompensacao> findAllMovimentacoesDoacaoByTcraeAndTipoAndBioma(TcraeCar tcraeCar,TipoAlternativaCompensacaoCar tipo, Bioma bioma){

		Query query = dao.createNamedQuery("MovimentacaoCompensacao.findAllMovimentacoesdoacaoByTcraeAndTipoAndCarAndBioma")
				.setParameter("tcraeCar", tcraeCar)
				.setParameter("car", tcraeCar.getCar())
				.setParameter("tipo", tipo)
				.setParameter("bioma", bioma);
		try {
			return query.getResultList();
		} catch (NoResultException e) {
			return new ArrayList<MovimentacaoCompensacao>();
		} catch (Exception e) {
			throw e;
		}
	}

	@SuppressWarnings("unchecked")
	public List<MovimentacaoCompensacao> getMovimentacoesByCarAndSituacao(CAR model, EnumSet<SituacaoMovimentoCompensacao> movimentacoes) {
		try {
			Query query = dao.createNamedQuery("MovimentacaoCompensacao.findMovimentacoesByCarAndSituacao");
			query.setParameter("car", model);
			query.setParameter("situacao", movimentacoes);
			return query.getResultList();
		} catch (Exception e) {
			logger.error("Ocorreu um erro ao consultar o metodo getMovimentacoesByCarAndSituacao.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na busca dos dados.");
		}
	}

	public List<MovimentacaoCompensacao> getMovimentacoesByTransacaoPedidoAndCaminhoRelatorio(CAR carDestino) {
		try {
			Query query = dao.createNamedQuery("MovimentacaoCompensacao.findMovimentacoesByTransacaoPedidoAndCaminhoRelatorio");
			query.setParameter("carDestino", carDestino);
			return query.getResultList();
		} catch (Exception e) {
			logger.error("Ocorreu um erro inesperado na busca dos dados.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na atualização dos dados.");
		}
	}

	@SuppressWarnings("unchecked")
	public int getMovimentacoesByCarAndSituacaoAndAlternativaCompensacaoCar(CAR model, EnumSet<SituacaoMovimentoCompensacao> movimentacoes, TipoAlternativaCompensacaoCar tipoAlternativaCompensacaoCar) {
		try {
			Query query = dao.createNamedQuery("MovimentacaoCompensacao.findMovimentacoesByCarAndSituacaoAndAlternativaCompensacaoCar");
			query.setParameter("car", model);
			query.setParameter("tipoAlternativaCompensacaoCar", tipoAlternativaCompensacaoCar);
			query.setParameter("situacao", movimentacoes);
			return ((Long) query.getSingleResult()).intValue();
		} catch (Exception e) {
			logger.error("Ocorreu um erro inesperado na busca dos dado.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na busca dos dados.");
		}
	}

	@SuppressWarnings("unchecked")
	public List<MovimentacaoCompensacao> findMovimentacoesCompensacaoTCRAEAprovadasByCarOrigem(CAR car) {
		List<MovimentacaoCompensacao> movimentacoes = null;
		Query query = dao.createNamedQuery("MovimentacaoCompensacao.findMovimentacoesCompensacaoTCRAEAprovadasByCarOrigem")
				.setParameter("carOrigem", car);

		try {
			movimentacoes = query.getResultList();
		} catch (NoResultException e) {
			movimentacoes = new ArrayList<MovimentacaoCompensacao>();
		} catch (Exception e) {
			throw e;
		}

		return movimentacoes;
	}

	public List<MovimentacaoCompensacao> findMovimentacoesCompensacaoTCRAEAguardandoAprovacaoAprovadasByCarOrigem(CAR car) {
		List<MovimentacaoCompensacao> movimentacoes = null;
		Query query = dao.createNamedQuery("MovimentacaoCompensacao.findMovimentacoesCompensacaoTCRAEAguardandoAprovacaoAprovadasByCarOrigem")
				.setParameter("carOrigem", car);

		try {
			movimentacoes = query.getResultList();
		} catch (NoResultException e) {
			movimentacoes = new ArrayList<MovimentacaoCompensacao>();
		} catch (Exception e) {
			throw e;
		}

		return movimentacoes;
	}

	public MovimentacaoCompensacao findPedidoMovimentacoesCompensacaoTCRAEByCarOrigem(CAR car, CAR carDestino, Bioma bioma) {
		MovimentacaoCompensacao movimentacao = null;
		Query query = dao.createNamedQuery("MovimentacaoCompensacao.findPedidoMovimentacoesCompensacaoTCRAEByCarOrigem")
				.setParameter("carOrigem", car)
				.setParameter("carDestino", carDestino)
				.setParameter("bioma", bioma);

		try {
			movimentacao = (MovimentacaoCompensacao) query.getSingleResult();
		} catch (NonUniqueResultException e) {
			movimentacao = (MovimentacaoCompensacao) query.getResultList().get(0);
		} catch (NoResultException e) {
			movimentacao = null;
		} catch (Exception e) {
			throw e;
		}

		return movimentacao;
	}
	public MovimentacaoCompensacao findPedidoMovimentacoesCompensacaoTCRLCByCarOrigem(CAR car, CAR carDestino) {
		MovimentacaoCompensacao movimentacao = null;
		Query query = dao.createNamedQuery("MovimentacaoCompensacao.findPedidoMovimentacoesCompensacaoTCRLCByCarOrigem")
				.setParameter("carOrigem", car)
				.setParameter("carDestino", carDestino);

		try {
			movimentacao = (MovimentacaoCompensacao) query.getSingleResult();
		} catch (NonUniqueResultException e) {
			movimentacao = (MovimentacaoCompensacao) query.getResultList().get(0);
		} catch (NoResultException e) {
			movimentacao = null;
		} catch (Exception e) {
			throw e;
		}

		return movimentacao;
	}

	public MovimentacaoCompensacao findPedidoMovimentacaoCompensacaoByCarOrigemAndCarDestinoAndRazaoAndTipo(
			CAR carOrigem, CAR carDestino,
			RazaoCompensacao razaoCompensacao,
			TipoAlternativaCompensacaoCar alternativaCompensacao) {

		MovimentacaoCompensacao movimentacao = null;
		Query query = dao.createNamedQuery("MovimentacaoCompensacao.findPedidoMovimentacaoCompensacaoByCarOrigemAndCarDestinoAndRazaoAndTipo")
				.setParameter("carOrigem", carOrigem)
				.setParameter("carDestino", carDestino)
				.setParameter("razaoCompensacao", razaoCompensacao)
				.setParameter("tipoAlternativaCompensacaoCar", alternativaCompensacao);

		try {
			movimentacao = (MovimentacaoCompensacao) query.getSingleResult();
		} catch (NonUniqueResultException e) {
			movimentacao = (MovimentacaoCompensacao) query.getResultList().get(0);
		} catch (NoResultException e) {
			movimentacao = null;
		} catch (Exception e) {
			throw e;
		}
		return movimentacao;
	}

	public List<MovimentacaoCompensacao> findMovimentacaoCompensacaoBySituacaoAndTipo(
			CAR car,
			EnumSet<SituacaoMovimentoCompensacao> situacaoCompensacoes,
			TipoAlternativaCompensacaoCar tipoAlternativaCompensacao) {
		try {
			Query query = dao.createNamedQuery("MovimentacaoCompensacao.findMovimentacaoCompensacaoBySituacaoAndTipo");
			query.setParameter("car", car);
			query.setParameter("situacoes", situacaoCompensacoes);
			query.setParameter("tipoAlternativaCompensacaoCar", tipoAlternativaCompensacao);
			return query.getResultList();
		} catch (Exception e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na atualização dos dados.");
		}
	}

	public List<MovimentacaoCompensacao> findMovimentacaoCompensacaoByCarOrigemAndSituacaoAndTipo(
			CAR car,
			EnumSet<SituacaoMovimentoCompensacao> situacaoCompensacoes,
			TipoAlternativaCompensacaoCar tipoAlternativaCompensacao) {
		try {
			Query query = dao.createNamedQuery("MovimentacaoCompensacao.findMovimentacaoCompensacaoByCarOrigemAndSituacaoAndTipo");
			query.setParameter("car", car);
			query.setParameter("situacoes", situacaoCompensacoes);
			query.setParameter("tipoAlternativaCompensacaoCar", tipoAlternativaCompensacao);
			return query.getResultList();
		} catch (Exception e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na atualização dos dados.");
		}
	}

	@SuppressWarnings("unchecked")
	public List<MovimentacaoCompensacao> findAllByContaCorrente(ContaCorrenteCompensacao conta) {
		List<MovimentacaoCompensacao> movimentacoes = null;
		Query query = dao.createQuery("Select m From MovimentacaoCompensacao m Where m.contaCorrenteConpensacao = :conta");
		try {
			query.setParameter("conta", conta);
			movimentacoes = query.getResultList();
		} catch (NoResultException e) {
			movimentacoes = new ArrayList<MovimentacaoCompensacao>();
		} catch (Exception e) {
			throw e;
		}

		return movimentacoes;
	}

	@SuppressWarnings("unchecked")
	public List<MovimentacaoCompensacao> findPedidoMovimentacaoCompensacaoByCarOrigemAndRazaoAndTipo(
			CAR carOrigem, RazaoCompensacao razaoCompensacao,
			TipoAlternativaCompensacaoCar alternativaCompensacao) {

		List<MovimentacaoCompensacao> movimentacoes = null;
		try {
			Query query = dao.createNamedQuery("MovimentacaoCompensacao.findPedidoMovimentacaoCompensacaoByCarOrigemAndRazaoAndTipo")
					.setParameter("carOrigem", carOrigem)
					.setParameter("razaoCompensacao", razaoCompensacao)
					.setParameter("tipoAlternativaCompensacaoCar", alternativaCompensacao);


			movimentacoes = query.getResultList();
		} catch (NoResultException e) {
			movimentacoes = null;
		} catch (Exception e) {
			throw e;
		}
		return movimentacoes;
	}

	public List<MovimentacaoCompensacao> findAllMovimentacoesByTemporariedadeMaiorQueTCRAE(ContaCorrenteCompensacao contaCorrenteCompensacao, int prazo) {

		Query query = dao
				.createNamedQuery("MovimentacaoCompensacao.findAllMovimentacoesByTemporariedadeMaiorQueTCRAE")
				.setParameter("conta", contaCorrenteCompensacao)
				.setParameter("situacoes",
						EnumSet.of(
								SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO,
								SituacaoMovimentoCompensacao.APROVADO,
								SituacaoMovimentoCompensacao.PENDENTE))
				.setParameter("prazo", prazo);

		try {
			return query.getResultList();
		} catch (NoResultException e) {
			return new ArrayList<MovimentacaoCompensacao>();
		} catch (Exception e) {
			throw e;
		}
	}


	@SuppressWarnings("unchecked")
	public List<MovimentacaoCompensacao> findAllMovimentacoesAtivas(ContaCorrenteCompensacao contaCorrenteCompensacao) {

		Query query = dao
				.createNamedQuery("MovimentacaoCompensacao.findAllMovimentacoesByContaCorrente")
				.setParameter("conta", contaCorrenteCompensacao)
				.setParameter("situacoes",
						EnumSet.of(
								SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO,
								SituacaoMovimentoCompensacao.APROVADO,
								SituacaoMovimentoCompensacao.PENDENTE));

		try {
			return query.getResultList();
		} catch (NoResultException e) {
			return new ArrayList<MovimentacaoCompensacao>();
		} catch (Exception e) {
			throw e;
		}
	}


	public int countAllMovimentacoesAtivas(ContaCorrenteCompensacao contaCorrenteCompensacao) {
		try {
			Query query = dao
					.createNamedQuery("MovimentacaoCompensacao.countAllMovimentacoesByContaCorrente")
					.setParameter("conta", contaCorrenteCompensacao)
					.setParameter("situacoes",
							EnumSet.of(
									SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO,
									SituacaoMovimentoCompensacao.APROVADO,
									SituacaoMovimentoCompensacao.PENDENTE));
			return ((Long) query.getSingleResult()).intValue();
		} catch (NoResultException e) {
			return 0;
		} catch (Exception e) {
			throw e;
		}
	}

	public Double getSomaDasAreas(ContaCorrenteCompensacao contaCorrenteCompensacao, EnumSet<SituacaoMovimentoCompensacao> situacoes) {

		if (!contaCorrenteCompensacao.isPersistent()) {
			return 0d;
		}

		Double valor = new Double(0);

		Query query = dao.createQuery("Select SUM(m.valor) "
				+ " From MovimentacaoCompensacao m "
				+ " Where m.contaCorrenteConpensacao = :conta "
				+ "	And m.situacaoMovimentoCompensacao in :situacoes")
				.setParameter("situacoes", situacoes)
				.setParameter("conta", contaCorrenteCompensacao);

		try {
			valor = (Double) query.getSingleResult();
			return NumberUtil.getDoubleOrZero(valor);
		} catch (NoResultException e) {
			logger.error(e.getMessage(), e);
			return 0d;
		} catch (Exception e) {
			throw e;
		}
	}

	public MovimentacaoCompensacao findMovimentacoesByAlternativaCompensacao(AlternativaCompensacaoCar alternativaCompensacao) {
		Query query = dao
				.createNamedQuery("MovimentacaoCompensacao.findMovimentacoesByAlternativaCompensacao")
				.setParameter("alternativaCompensacao", alternativaCompensacao);

		try {
			return (MovimentacaoCompensacao) query.getSingleResult();
		} catch (NoResultException e) {
			return null;
		} catch (Exception e) {
			throw e;
		}
	}

	public List<MovimentacaoCompensacao> buscaMovimentacoesDoacaoPendenteByTipoAndTcraeCar(TcraeCar tcraeCar, TipoAlternativaCompensacaoCar tipo) {
		return dao.createNamedQuery("MovimentacaoCompensacao.findAllMovimentacoesPendentesDeDoacaoByTipoAndTcraeCar")
				.setParameter("tcraeCar", tcraeCar)
				.setParameter("car", tcraeCar.getCar())
				.setParameter("tipo", tipo)
				.getResultList();
	}

	@SuppressWarnings("unchecked")
	public List<MovimentacaoCompensacao> buscaMovimentacoesDoacaoPendenteByTipoAndCar(CAR carDoador, TipoAlternativaCompensacaoCar tipo) {
		return dao.createNamedQuery("MovimentacaoCompensacao.findAllMovimentacoesPendentesDeDoacaoByTipoAndCar")
				.setParameter("car", carDoador)
				.setParameter("tipo", tipo)
				.getResultList();
	}

	public List<MovimentacaoCompensacao> buscaMovimentacoesPedidoPendenteByTipoAndCar(CAR car, TipoAlternativaCompensacaoCar tipo) {
		return dao.createNamedQuery("MovimentacaoCompensacao.findAllMovimentacoesPendentesDePedidoByTipoAndCar")
				.setParameter("car", car)
				.setParameter("tipo", tipo)
				.getResultList();
	}

	public MovimentacaoCompensacao buscaMovimentacaoPedidoPendente(MovimentacaoCompensacao movimentacaoCompensacao) {
		MovimentacaoCompensacao movimentacao;

		Query query;

		if (movimentacaoCompensacao.getBioma() != null) {
			query = dao.createNamedQuery("MovimentacaoCompensacao.findMovimentacaoPedidoPendenteByCarOrigemAndTipoAndBioma")
					.setParameter("carDestino", movimentacaoCompensacao.getCarDestino())
					.setParameter("tipo", movimentacaoCompensacao.getTipoAlternativaCompensacaoCar())
					.setParameter("bioma", movimentacaoCompensacao.getBioma());
		} else {
			query = dao.createNamedQuery("MovimentacaoCompensacao.findMovimentacaoPedidoPendenteByCarOrigemAndTipo")
					.setParameter("carDestino", movimentacaoCompensacao.getCarDestino())
					.setParameter("tipo", movimentacaoCompensacao.getTipoAlternativaCompensacaoCar());
		}

		try {
			movimentacao = (MovimentacaoCompensacao) query.getSingleResult();
		} catch (NoResultException e) {
			movimentacao = null;
		} catch (NonUniqueResultException e) {
			movimentacao = (MovimentacaoCompensacao) query.getResultList().get(
					0);
		} catch (Exception e) {
			throw e;
		}

		return movimentacao;
	}

	@SuppressWarnings("unchecked")
	public List<MovimentacaoCompensacao> aprovadasOuAguardandoAprovacao(
			ContaCorrenteCompensacao contaCorrenteCompensacao) {

		Query query = dao
				.createNamedQuery("MovimentacaoCompensacao.findAllMovimentacoesByContaCorrente")
				.setParameter("conta", contaCorrenteCompensacao)
				.setParameter("situacoes",
						EnumSet.of(
								SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO,
								SituacaoMovimentoCompensacao.APROVADO));

		try {
			return query.getResultList();
		} catch (NoResultException e) {
			return new ArrayList<MovimentacaoCompensacao>();
		} catch (Exception e) {
			throw e;
		}
	}

	public MovimentacaoCompensacao buscaMovimentacaoByAlternavivaCompensacao(AlternativaCompensacaoCar alternativaCompensacaoCar) {
		MovimentacaoCompensacao movimentacao;

		Query query = dao.createNamedQuery("MovimentacaoCompensacao.getByAlternativaCompensacao").setParameter("alternativaCompensacao", alternativaCompensacaoCar);

		try {
			movimentacao = (MovimentacaoCompensacao) query.getSingleResult();
		} catch (NoResultException e) {
			movimentacao = null;
		} catch (NonUniqueResultException e) {
			movimentacao = (MovimentacaoCompensacao) query.getResultList().get(
					0);
		} catch (Exception e) {
			throw e;
		}

		return movimentacao;
	}

	public MovimentacaoCompensacao buscarMovimentacaoComTransacaoAndSolicitacaoByAlternativaCompensacao(AlternativaCompensacaoCar alternativaCompensacaoCar) {
		MovimentacaoCompensacao movimentacao;

		Query query = dao.createNamedQuery("MovimentacaoCompensacao.getComTransacaoAndSolicitacaoByAlternativaCompensacao").setParameter("alternativaCompensacao", alternativaCompensacaoCar);

		try {
			movimentacao = (MovimentacaoCompensacao) query.getSingleResult();
		} catch (NoResultException e) {
			movimentacao = null;
		} catch (NonUniqueResultException e) {
			movimentacao = (MovimentacaoCompensacao) query.getResultList().get(
					0);
		} catch (Exception e) {
			throw e;
		}

		return movimentacao;
	}

	public Integer getNumeroTermoTcrae(MovimentacaoCompensacao transacao) {
		Query query = dao.createNamedQuery("MovimentacaoCompensacao.sequenciaTermoTcrae");
		Long numeroTermo = (Long) query.getSingleResult();
		return numeroTermo.intValue();

	}

	public List<MovimentacaoCompensacao> findMovimentacoesByCarByDoacao(CAR car) {
		Query query = dao.createNamedQuery("MovimentacaoCompensacao.findMovimentacoesByCarByDoacao");
		return query.setParameter("carOrigem", car).getResultList();
	}

	public List<MovimentacaoCompensacao> findMovimentacoesDoacaoAprovadasOrAguardandoAprovacaoByCar(CAR car) {
		Query query = dao.createNamedQuery("MovimentacaoCompensacao.findMovimentacoesDoacaoAprovadasOrAguardandoAprovacaoByCar");
		return query.setParameter("carOrigem", car).getResultList();
	}

	public List<MovimentacaoCompensacao> findAllMovimentacoesByCARAndSituacaoMovimentacaoCompensacaoCancelado(CAR car) {
		Query query = dao.createNamedQuery("MovimentacaoCompensacao.findAllMovimentacoesByCARAndSituacaoMovimentacaoCompensacaoDiferenteDeCancelado");
		return query.setParameter("car", car).getResultList();
	}

	public List<MovimentacaoCompensacao> findMovimentacoesDoacaoByTcraeCar(TcraeCar tcraeCar) {
		Query query = dao.createNamedQuery("MovimentacaoCompensacao.findMovimentacoesDoacaoByTcraeCar");
		return query.setParameter("tcraeCar", tcraeCar).getResultList();
	}

	public List<MovimentacaoCompensacao> findMovimentacoesDoacaoAprovadasOrAguardandoAprovacaoByTcraeCar(TcraeCar tcraeCar) {
		Query query = dao.createNamedQuery("MovimentacaoCompensacao.findMovimentacoesDoacaoAprovadasOrAguardandoAprovacaoByTcraeCar");
		return query.setParameter("tcraeCar", tcraeCar).getResultList();
	}

	public List<MovimentacaoCompensacao> findAllByCarAndSituacaoMovimentacaoCompensacao(CAR model, SituacaoMovimentoCompensacao compensacao){
		List<MovimentacaoCompensacao> movimentacoes = null;
		Query query = dao.createQuery("Select m From MovimentacaoCompensacao m Where m.carDestino = :car And m.situacaoMovimentoCompensacao = :compensacao");
		try {
			query.setParameter("car", model);
			query.setParameter("compensacao", compensacao);
			movimentacoes = query.getResultList();
		} catch (NoResultException e) {
			movimentacoes = new ArrayList<>();
		} catch (Exception e) {
			throw e;
		}

		return movimentacoes;
	}

	public List<MovimentacaoCompensacao> findMovimentacoesByCarBeneficiarioPendentes(CAR car) {

		try {
			return dao.createNamedQuery("MovimentacaoCompensacao.findMovimentacoesByCarBeneficiarioPendentes")
					.setParameter("car", car).getResultList();
		} catch (NoResultException e) {
			return new ArrayList<MovimentacaoCompensacao>();
		} catch (Exception e) {
			throw e;
		}
	}

	public MovimentacaoCompensacao findMovimentacaoPedidoPendenteByTcraeCARAndCarDestinoAndTipoAndBiomaAndSituacaoAndRazao(TcraeCar tcraeCar, CAR carDestino, Bioma bioma, TipoAlternativaCompensacaoCar tipo) {
		Query query = null;
		try {
			query = dao.createNamedQuery("MovimentacaoCompensacao.findMovimentacaoPedidoPendenteByTcraeCARAndCarDestinoAndTipoAndBiomaAndSituacaoAndRazao")
					.setParameter("tcraeCar", tcraeCar)
					.setParameter("carDestino", carDestino)
					.setParameter("bioma", bioma)
					.setParameter("tipo", tipo);
			return (MovimentacaoCompensacao) query.getSingleResult();
		} catch (NoResultException e) {
			return null;
		} catch (Exception e) {
			throw e;
		}
	}

	public List<MovimentacaoCompensacao> findMovimentacaoCompensacaoByTransacaoMovimentacaoCompensacao(TransacaoMovimentacaoCompensacao transacao) {
		try {
			Query query = dao.createNamedQuery("MovimentacaoCompensacao.findAllMovimentacoesByTransacaoMovimentacaoCompensacao");
			query.setParameter("transacao", transacao);
			return query.getResultList();
		} catch (Exception e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na atualização dos dados.");
		}
	}

	public List<MovimentacaoCompensacao> findMovimentacoesByCarDoacaoTCRAE(CAR carOrigem, TipoAlternativaCompensacaoCar tipoAlternativaCompensacaoCar) {
		try {
			Query query = dao.createNamedQuery("MovimentacaoCompensacao.findMovimentacoesByCarDoacaoPendenteAguardandoAprovacaoECancelado");
			query.setParameter("carOrigem", carOrigem);
			query.setParameter("tipoAlternativaCompensacaoCar", tipoAlternativaCompensacaoCar);
			return query.getResultList();
		} catch (Exception e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na atualização dos dados.");
		}
	}

	public List<MovimentacaoCompensacao> findMovimentacoesByCarDoacaoTCRAE(TcraeCar tcraeCar, TipoAlternativaCompensacaoCar tipoAlternativaCompensacaoCar) {
		try {
			Query query = dao.createNamedQuery("MovimentacaoCompensacao.findMovimentacoesByCarDoacaoPendenteAguardandoAprovacaoECanceladoTCRAE");
			query.setParameter("tcraeCar", tcraeCar);
			query.setParameter("carOrigem", tcraeCar.getCar());
			query.setParameter("tipoAlternativaCompensacaoCar", tipoAlternativaCompensacaoCar);
			return query.getResultList();
		} catch (Exception e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na atualização dos dados.");
		}
	}

	public List<MovimentacaoCompensacao> findMovimentacoesAndTransacoesAlternativaCompensacaoByCar(CAR carDestino) {
		try {
			Query query = dao.createNamedQuery("MovimentacaoCompensacao.findMovimentacoesAndTransacoesAlternativaCompensacaoByCar");
			query.setParameter("carDestino", carDestino);
			return query.getResultList();
		} catch (Exception e) {
			logger.error("Ocorreu um erro de persistência.", e);
			throw new SGIErrorException("Ocorreu um erro inesperado na atualização dos dados.");
		}
	}

	public List<MovimentacaoCompensacao> findAllByRazaoCompensacao(RazaoCompensacao razaoCompensacao) {
		List<MovimentacaoCompensacao> movimentacoes = null;
		Query query = dao.createQuery("Select m " +
				" From MovimentacaoCompensacao m " +
				" Where m.tipoAlternativaCompensacaoCar = br.gov.ms.imasul.siriema.domain.TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE" +
				" AND m.razaoCompensacao = :razaoCompensacao" +
				" AND m.transacaoMovimentacaoCompensacao is null");
		try {
			query.setParameter("razaoCompensacao", razaoCompensacao);
			movimentacoes = query.setMaxResults(20).getResultList();
		} catch (NoResultException e) {
			movimentacoes = new ArrayList<>();
		} catch (Exception e) {
			throw e;
		}

		return movimentacoes;
	}

	@SuppressWarnings("unchecked")
	public List<MovimentacaoCompensacao> findAllByCarOrigemAndCarDestinoAndTipoAlternativaAndRazaoAndBioma(CAR carOrigem,
																										   CAR carDestino, TipoAlternativaCompensacaoCar tipoAlternativa, RazaoCompensacao razao, Bioma bioma) {

		Query query = dao.createNamedQuery("MovimentacaoCompensacao.findAllByCarOrigemAndCarDestinoAndTipoAlternativaAndRazaoAndBioma")
				.setParameter("carOrigem", carOrigem)
				.setParameter("carDestino", carDestino)
				.setParameter("tipoAlternativa", tipoAlternativa)
				.setParameter("razao", razao)
				.setParameter("bioma", bioma);

		try {
			return query.getResultList();
		} catch (NoResultException e) {
			return new ArrayList<MovimentacaoCompensacao>();
		} catch (Exception e) {
			throw e;
		}
	}

	public List<MovimentacaoCompensacao> findMovimentacoesByContas(List<ContaCorrenteCompensacao> contas) {
		List<MovimentacaoCompensacao> movimentacoes = null;
		try{
			if(CollectionUtils.isNotEmpty(contas)){
				movimentacoes = dao.<MovimentacaoCompensacao> runNamedQuery("MovimentacaoCompensacao.findMovimentacoesByContas")
						.setParam("contas", contas)
						.getResultList();
			}

			return movimentacoes;

		}catch (Exception e) {
			throw new SGIErrorException("Ocorreu um erro inesperado na busca dos dados.");
		}
	}

	public List<MovimentacaoCompensacao> findByTcraeAndSituacaoTransacao(TcraeCar tcraeCar){

		Query query = dao.createNamedQuery("MovimentacaoCompensacao.findByTcraeAndSituacaoTransacao")
				.setParameter("tcraeCar", tcraeCar);

		try {
			return query.getResultList();
		} catch (NoResultException e) {
			return new ArrayList<MovimentacaoCompensacao>();
		} catch (Exception e) {
			throw e;
		}
	}

	public List<MovimentacaoCompensacao> findMovimentacoesExclusao(TcraeCar tcraeCar){

		Query query = dao.createNamedQuery("MovimentacaoCompensacao.findMovimentacoesExclusao")
				.setParameter("tcraeCar", tcraeCar);

		try {
			return query.getResultList();
		} catch (NoResultException e) {
			return new ArrayList<MovimentacaoCompensacao>();
		} catch (Exception e) {
			throw e;
		}
	}

	public List<MovimentacaoCompensacao> findByContaAndTcrae(TcraeCar tcraeCar){

		Query query = dao.createNamedQuery("MovimentacaoCompensacao.findByContaAndTcrae")
				.setParameter("tcraeCar", tcraeCar);

		try {
			return query.getResultList();
		} catch (NoResultException e) {
			return new ArrayList<MovimentacaoCompensacao>();
		} catch (Exception e) {
			throw e;
		}
	}

    public MovimentacaoCompensacao findMovimentacaoPedidoPendenteByCarOrigemAndCarDestinoAndTipo(CAR carOrigem, CAR carDestino,
																								 Bioma bioma, TipoAlternativaCompensacaoCar tipo) {
		Query query = null;
		try {
			query = dao.createNamedQuery("MovimentacaoCompensacao.findMovimentacaoPedidoPendenteByCarOrigemAndCarDestinoAndTipo")
					.setParameter("carOrigem", carOrigem)
					.setParameter("carDestino", carDestino)
					.setParameter("bioma", bioma)
					.setParameter("tipo", tipo)	;
			return (MovimentacaoCompensacao) query.getSingleResult();
		} catch (NoResultException e) {
			return null;
		} catch (Exception e) {
			throw e;
		}
    }


	@SuppressWarnings("unchecked")
	public List<MovimentacaoCompensacao> buscaMovimentacoesDoacaoPendente(CAR carDoador, TipoAlternativaCompensacaoCar tipo) {
		return dao.createNamedQuery("MovimentacaoCompensacao.findAllMovimentacoesdoacaoPendenteByTipoAndCar")
				.setParameter("car", carDoador)
				.setParameter("tipo", tipo)
				.getResultList();
	}

	public List<MovimentacaoCompensacao> findMovimentacoesByCarAndTipoTCRLC(CAR car) {
		Query query = null;
		try {
			 query =  dao.createNamedQuery("MovimentacaoCompensacao.findMovimentacoesByCarAndTipoTCRLC")
					.setParameter("car", car);
			return (List<MovimentacaoCompensacao>) query.getResultList();
		} catch (NoResultException e) {
			return null;
		} catch (Exception e) {
			throw e;
		}
	}

    public MovimentacaoCompensacao findMovimentacaoDoacaoByMovimentacaoPedido(MovimentacaoCompensacao movimentacaoCompensacaoPedido) {
		Query query = dao
				.createNamedQuery("MovimentacaoCompensacao.findMovimentacaoDoacaoByMovimentacaoPedido")
				.setParameter("carOrigem", movimentacaoCompensacaoPedido.getCarOrigem())
				.setParameter("carDestino", movimentacaoCompensacaoPedido.getCarDestino())
				.setParameter("transacaoMovimentacaoCompensacao", movimentacaoCompensacaoPedido.getTransacaoMovimentacaoCompensacao());
		try {
			return (MovimentacaoCompensacao) query.getSingleResult();
		} catch (NoResultException e) {
			return null;
		} catch (Exception e) {
			throw e;
		}

    }

    public List<CAR> findCarDoadorContaCorrenteCompensacaobyCarPedido(CAR model) {
		Query query = null;
		try {
			query =  dao.createNamedQuery("MovimentacaoCompensacao.findCarDoadorContaCorrenteCompensacaobyCarPedido")
					.setParameter("model", model);
			return (List<CAR>) query.getResultList();
		} catch (NoResultException e) {
			return null;
		} catch (Exception e) {
			throw e;
		}
	}

	public List<MovimentacaoCompensacao> findMovimentacaoByNumeroRelatorioTransacaoMovimentacaoCompensacao(Integer numeroRelatorio) {
		Query query = null;
		try {
			query =  dao.createNamedQuery("MovimentacaoCompensacao.findMovimentacaoByNumeroRelatorioTransacaoMovimentacaoCompensacao")
					.setParameter("numeroRelatorio", numeroRelatorio);
			return (List<MovimentacaoCompensacao>) query.getResultList();
		} catch (NoResultException e) {
			return null;
		} catch (Exception e) {
			throw e;
		}
	}

	public Pessoa findResponsavelCompensacaoTransferenciaByTransacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao) {
		Query query = dao
				.createNamedQuery("MovimentacaoCompensacao.findResponsavelCompensacaoTransferenciaByTransacao")
				.setParameter("transacaoMovimentacaoCompensacao", transacaoMovimentacaoCompensacao);
		try {
			return (Pessoa) query.getSingleResult();
		} catch (NoResultException e) {
			return null;
		} catch (Exception e) {
			throw e;
		}
	}

	public List<MovimentacaoCompensacao> findMovimentacoesCompensacaoTCRLCAguardandoAprovacaoAprovadasByCarOrigem(CAR car) {
		List<MovimentacaoCompensacao> movimentacoes = null;
		Query query = dao.createNamedQuery("MovimentacaoCompensacao.findMovimentacoesCompensacaoTCRLCAguardandoAprovacaoAprovadasByCarOrigem")
				.setParameter("carOrigem", car);
		try {
			movimentacoes = query.getResultList();
		} catch (NoResultException e) {
			movimentacoes = new ArrayList<MovimentacaoCompensacao>();
		} catch (Exception e) {
			throw e;
		}

		return movimentacoes;
	}
}
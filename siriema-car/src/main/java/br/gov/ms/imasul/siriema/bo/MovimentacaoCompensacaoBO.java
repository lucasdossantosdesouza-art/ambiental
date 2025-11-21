package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.bo.rule.TransacaoMovimentacaoCompensacaoBO;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.entity.Bioma;
import br.gov.ms.imasul.siriema.exception.AlternativaCompensacaoInvalidaException;
import br.gov.ms.imasul.siriema.repository.MovimentacaoCompensacaoRepository;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.apache.commons.beanutils.BeanUtils;

import javax.ejb.*;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import javax.validation.ConstraintViolationException;
import java.util.ArrayList;
import java.util.Date;
import java.util.EnumSet;
import java.util.List;

@Default
@Stateless
@LocalBean
public class MovimentacaoCompensacaoBO extends BaseBO<MovimentacaoCompensacao> {

	@EJB
	private ICarBO carBO;

	@EJB
	private IPendenciaCarBO pendenciaCarBO;

	@Inject
	private MovimentacaoCompensacaoRepository movimentacaoRepository;

	@EJB
	private TransacaoMovimentacaoCompensacaoBO transacaoMovimentacaoCompensacaoBO;

	@EJB
	private PendenciaTransacaoBO pendenciasTransacaoBO;


	public MovimentacaoCompensacaoBO() {
	}

	public void cancelaDoacaoAndPedidoMovimentacoesCompensacaoTCRAE(MovimentacaoCompensacao movimentacaoCompensacao, RazaoCancelamentoCompensacao razaoCancelamentoCompensacao, PessoaFisica pessoaLogada) throws Exception {
		MovimentacaoCompensacao movimentacaoCompensacaoPedido = movimentacaoRepository
				.findPedidoMovimentacoesCompensacaoTCRAEByCarOrigem(
						movimentacaoCompensacao.getCarOrigem(),
						movimentacaoCompensacao.getCarDestino(),
						movimentacaoCompensacao.getBioma());

		movimentacaoCompensacaoPedido.setRazaoCancelamento(razaoCancelamentoCompensacao);
		movimentacaoCompensacaoPedido.getTransacaoMovimentacaoCompensacao().setSituacaoTransacaoMovimentacaoCompensacao(
				SituacaoTransacaoMovimentacaoCompensacao.CANCELADA);
		movimentacaoCompensacao.setRazaoCancelamento(razaoCancelamentoCompensacao);
		movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().setSituacaoTransacaoMovimentacaoCompensacao(
				SituacaoTransacaoMovimentacaoCompensacao.CANCELADA);
		cancelarMovimentacaoCompensacao(movimentacaoCompensacao, pessoaLogada);
		cancelarMovimentacaoCompensacao(movimentacaoCompensacaoPedido, pessoaLogada);
		movimentacaoCompensacao.getCarDestino().setSituacaoCar(SituacaoCar.PENDENTE);

	}

	public void cancelaDoacaoAndPedidoMovimentacoesCompensacaoTCRLC(MovimentacaoCompensacao movimentacaoCompensacao,
																	RazaoCancelamentoCompensacao razaoCancelamentoCompensacao,
																	PessoaFisica pessoaLogada) throws Exception {

		MovimentacaoCompensacao movimentacaoCompensacaoPedido = movimentacaoRepository
				.findPedidoMovimentacoesCompensacaoTCRLCByCarOrigem(
						movimentacaoCompensacao.getCarOrigem(),
						movimentacaoCompensacao.getCarDestino());

		movimentacaoCompensacaoPedido.setRazaoCancelamento(razaoCancelamentoCompensacao);
		movimentacaoCompensacaoPedido.setSituacaoMovimentoCompensacao(SituacaoMovimentoCompensacao.CANCELADO);

		movimentacaoCompensacao.setRazaoCancelamento(razaoCancelamentoCompensacao);
		movimentacaoCompensacao.setSituacaoMovimentoCompensacao(SituacaoMovimentoCompensacao.CANCELADO);

		cancelarMovimentacaoCompensacao(movimentacaoCompensacao, pessoaLogada);
		cancelarMovimentacaoCompensacao(movimentacaoCompensacaoPedido, pessoaLogada);
	}

	public void cancelarMovimentacaoCompensacao(MovimentacaoCompensacao movimentacao, PessoaFisica pessoaLogada) throws Exception {
		if (movimentacao != null) {
			movimentacao.setResponsavelCancelamento(pessoaLogada);
			movimentacao.setDataCancelamento(new Date());
			movimentacao.setSituacaoMovimentoCompensacao(SituacaoMovimentoCompensacao.CANCELADO);
			save(movimentacao);
		}
	}

	public List<MovimentacaoCompensacao> getMovimentacoesByCarAndSituacao(CAR model, EnumSet<SituacaoMovimentoCompensacao> movimentacoes) {
		return movimentacaoRepository.getMovimentacoesByCarAndSituacao(model, movimentacoes);
	}

	public List<MovimentacaoCompensacao> findMovimentacaoCompensacaoBySituacaoAndTipo(CAR car,
																					  EnumSet<SituacaoMovimentoCompensacao> situacaoCompensacoes, TipoAlternativaCompensacaoCar tipoAlternativaCompensacao) {
		return movimentacaoRepository.findMovimentacaoCompensacaoBySituacaoAndTipo(car, situacaoCompensacoes, tipoAlternativaCompensacao);
	}

	public void aprovarMovimentacoesAguardandoAprovacaoByTipoCompensacao(CAR car, EnumSet<TipoAlternativaCompensacaoCar> tipoCompensacao) {
		List<MovimentacaoCompensacao> movimentacoes = movimentacaoRepository.findAllByCarAndSituacaoMovimentacaoCompensacao(car, SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO);
		for (MovimentacaoCompensacao movimentacao : movimentacoes) {
			if (tipoCompensacao.contains(movimentacao.getTipoAlternativaCompensacaoCar())) {
				movimentacao.setSituacaoMovimentoCompensacao(SituacaoMovimentoCompensacao.APROVADO);
				movimentacao.setDataAprovacao(new Date());
				save(movimentacao);
			}
		}
	}

	public String getSituacaoByAlternativaCompensacao(AlternativaCompensacaoCar alternativa) {
		MovimentacaoCompensacao movimentacao = movimentacaoRepository.findMovimentacoesByAlternativaCompensacao(alternativa);
		if (movimentacao != null && movimentacao.getSituacaoMovimentoCompensacao() != null) {
			return movimentacao.getSituacaoMovimentoCompensacao().getValor();
		} else {
			return "";
		}
	}

	public List<MovimentacaoCompensacao> getListMovimentacaoDoacao(CAR model) {
		return movimentacaoRepository.findAllMovimentacoesDoacao(model, TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE);
	}

	public void saveAnexoTermoTCRAE(MovimentacaoCompensacao movimentacaoCompensacao, Pessoa pessoa) {
		if (movimentacaoCompensacao != null) {
			movimentacaoCompensacao.setReponsavelTermoTCRAE(pessoa);
			movimentacaoCompensacao.setDataHoraAnexoTermoTCRAE(new Date());
			save(movimentacaoCompensacao);
		}
	}

	public Integer getNumeroTermoTcrae(MovimentacaoCompensacao movimentacaoCompensacao) {
		Integer numeroTermo = transacaoMovimentacaoCompensacaoBO.getNumeroRelatorio();
        movimentacaoCompensacao.setNumeroTermo(numeroTermo);
        save(movimentacaoCompensacao);
		return numeroTermo;
	}

	public void saveNumeroQRCode(MovimentacaoCompensacao movimentacaoCompensacao) {
		save(movimentacaoCompensacao);
	}

	public List<MovimentacaoCompensacao> findMovimentacoesByCarByDoacao(CAR car) {
		return movimentacaoRepository.findMovimentacoesByCarByDoacao(car);
	}

	public boolean validaAlternativaCompensacaoTCRLC(CAR carBeneficiario, CAR carDoador, Double areaTCRLCBeneficiado) throws AlternativaCompensacaoInvalidaException {
		if (carBeneficiario != null && carDoador != null) {
			if (carDoador.getNumero().equals(carBeneficiario.getNumero())) {
				throw new AlternativaCompensacaoInvalidaException("Não é possível solicitar Reserva Legal em Condomínio para você mesmo. Tente novamente inserindo o número de outro CAR.");
			}
			if (!EnumSet.of(SituacaoCar.INSCRITO, SituacaoCar.APROVADO, SituacaoCar.PENDENTE).contains(carDoador.getSituacaoCar())) {
				throw new AlternativaCompensacaoInvalidaException("O CAR informado não está apto para sua solicitação, verifique a situação do CAR detentor do condomínio");
			}
			if (!contemClasseCondominio(carDoador.getAreaImoveis())) {
				throw new AlternativaCompensacaoInvalidaException("O CAR informado não possui Reserva Legal em Condomínio.");
			}
			List<MovimentacaoCompensacao> movimentacoesPedidoCarDoador = carBO.getAllMovimentacoesPedidoTCRLC(carDoador);
			for (MovimentacaoCompensacao movimentacaoCompensacao : movimentacoesPedidoCarDoador) {
				if (movimentacaoCompensacao.getCarDestino().getId().equals(carBeneficiario.getId())) {
					throw new AlternativaCompensacaoInvalidaException("Não é permitido informar mais uma alternativa para um mesmo CAR detentor da Reserva Legal em Condomínio. " +
							"Para realizar essa ação você deve remover a alternativa já adicionada para esse detentor da Reserva Legal em Condomínio " +
							"e adicionar uma nova com a quantidade de hectares desejada.");
				}
			}

			ContaCorrenteCompensacao contaCorrenteCarDoador = carBO.getSaldoCompensacaoCarTCRLC(carDoador);
			if (!carBO.existeSaldoContaCorrenteCompensacaoTCRLC(contaCorrenteCarDoador, getMovimentacoesDoacaoAprovadasOrAguardandoAprovacaoByCar(carDoador), areaTCRLCBeneficiado)) {
				throw new AlternativaCompensacaoInvalidaException("O CAR informado não possui área suficiente para sua solicitação.");
			}

			return true;
		}
		return false;
	}

	public boolean contemClasseCondominio(List<AreaImovel> areasImovel) {
//		for (AreaImovel areaImovel : areasImovel) {
//			if (ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_RESERVA_LEGAL_EM_CONDOMINIO.equals(areaImovel.getClasse())) {
//				return true;
//			}
//		}
		return false;
	}

	private List<MovimentacaoCompensacao> getMovimentacoesDoacaoAprovadasOrAguardandoAprovacaoByCar(CAR car) {
		return carBO.getMovimentacoesDoacaoAprovadasOrAguardandoAprovacaoByCar(car);
	}

    public List<MovimentacaoCompensacao> findMovimentacoesByCarBeneficiarioPendentes(CAR car) {
        return movimentacaoRepository.findMovimentacoesByCarBeneficiarioPendentes(car);
    }

	public List<MovimentacaoCompensacao> findAllMovimentacoesDoacao(CAR model, TipoAlternativaCompensacaoCar tipo) {
		return movimentacaoRepository.findAllMovimentacoesDoacao(model, tipo);
	}

	public List<MovimentacaoCompensacao> findAllMovimentacoesDoacao(TcraeCar tcraeCar, TipoAlternativaCompensacaoCar tipo) {
		return movimentacaoRepository.findAllMovimentacoesDoacao(tcraeCar, tipo);
	}

	public List<MovimentacaoCompensacao> findAllMovimentacoesByTransacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao) {
		return movimentacaoRepository.findAllMovimentacoesByTransacao(transacaoMovimentacaoCompensacao);
	}

	public List<MovimentacaoCompensacao> findAllMovimentacoesPedido(CAR model, TipoAlternativaCompensacaoCar tipo) {
		return movimentacaoRepository.findAllMovimentacoesPedido(model, tipo);
	}

	public int getMovimentacoesByCarAndSituacaoAndAlternativaCompensacaoCar(CAR model, EnumSet<SituacaoMovimentoCompensacao> movimentacoes,
																			TipoAlternativaCompensacaoCar tipoAlternativaCompensacaoCar) {
		return movimentacaoRepository.getMovimentacoesByCarAndSituacaoAndAlternativaCompensacaoCar(model, movimentacoes,
				tipoAlternativaCompensacaoCar);
	}

	public List<MovimentacaoCompensacao> findMovimentacoesCompensacaoTCRAEAprovadasByCarOrigem(CAR car) {
		return movimentacaoRepository.findMovimentacoesCompensacaoTCRAEAprovadasByCarOrigem(car);
	}

	public MovimentacaoCompensacao findPedidoMovimentacaoCompensacaoByCarOrigemAndCarDestinoAndRazaoAndTipo(
			CAR carOrigem, CAR carDestino,
			RazaoCompensacao razaoCompensacao,
			TipoAlternativaCompensacaoCar alternativaCompensacao) {
		return movimentacaoRepository.findPedidoMovimentacaoCompensacaoByCarOrigemAndCarDestinoAndRazaoAndTipo(
			carOrigem, carDestino, razaoCompensacao, alternativaCompensacao);
	}

	public List<MovimentacaoCompensacao> findPedidoMovimentacaoCompensacaoByCarOrigemAndRazaoAndTipo(
			CAR carOrigem, RazaoCompensacao razaoCompensacao,
			TipoAlternativaCompensacaoCar alternativaCompensacao) {
		return movimentacaoRepository.findPedidoMovimentacaoCompensacaoByCarOrigemAndRazaoAndTipo(carOrigem, razaoCompensacao, alternativaCompensacao);
	}

	public List<MovimentacaoCompensacao> findAllMovimentacoesAtivas(ContaCorrenteCompensacao contaCorrenteCompensacao) {
		return movimentacaoRepository.findAllMovimentacoesAtivas(contaCorrenteCompensacao);
	}

	public List<MovimentacaoCompensacao> buscaMovimentacoesDoacaoPendenteByTipoAndCar(CAR carDoador, TipoAlternativaCompensacaoCar tipo) {
		return movimentacaoRepository.buscaMovimentacoesDoacaoPendenteByTipoAndCar(carDoador, tipo);
	}

	public MovimentacaoCompensacao buscaMovimentacaoPedidoPendente(MovimentacaoCompensacao movimentacaoCompensacao) {
		return movimentacaoRepository.buscaMovimentacaoPedidoPendente(movimentacaoCompensacao);
	}

	public List<MovimentacaoCompensacao> aprovadasOuAguardandoAprovacao(ContaCorrenteCompensacao contaCorrenteCompensacao) {
		return movimentacaoRepository.aprovadasOuAguardandoAprovacao(contaCorrenteCompensacao);
	}

	public MovimentacaoCompensacao buscaMovimentacaoByAlternavivaCompensacao(AlternativaCompensacaoCar alternativaCompensacaoCar) {
		return movimentacaoRepository.buscaMovimentacaoByAlternavivaCompensacao(alternativaCompensacaoCar);
	}

	public MovimentacaoCompensacao buscarMovimentacaoComTransacaoAndSolicitacaoByAlternativaCompensacao(AlternativaCompensacaoCar alternativaCompensacaoCar) {
		return movimentacaoRepository.buscaMovimentacaoByAlternavivaCompensacao(alternativaCompensacaoCar);
	}

	public List<MovimentacaoCompensacao> findAllByCarAndSituacaoMovimentacaoCompensacao(CAR model, SituacaoMovimentoCompensacao compensacao) {
		return movimentacaoRepository.findAllByCarAndSituacaoMovimentacaoCompensacao(model, compensacao);
	}

	public MovimentacaoCompensacao findMovimentacoesByAlternativaCompensacao(AlternativaCompensacaoCar alternativaCompensacao) {
		return movimentacaoRepository.findMovimentacoesByAlternativaCompensacao(alternativaCompensacao);
	}

	public List<CAR> getCARsOrigemByCARDestino(CAR carDestino){
		return movimentacaoRepository.getCARsOrigemByCARDestino(carDestino);
	}

	public MovimentacaoCompensacao findMovimentacaoPedidoPendenteByTcraeCARAndCarDestinoAndTipoAndBiomaAndSituacaoAndRazao(TcraeCar tcraeCar, CAR carDestino, Bioma bioma, TipoAlternativaCompensacaoCar tipo) {
		return movimentacaoRepository.findMovimentacaoPedidoPendenteByTcraeCARAndCarDestinoAndTipoAndBiomaAndSituacaoAndRazao(tcraeCar, carDestino, bioma, tipo);
	}

	public List<MovimentacaoCompensacao> findMovimentacoesDoacaoAprovadasOrAguardandoAprovacaoByCar(CAR car) {
		return movimentacaoRepository.findMovimentacoesDoacaoAprovadasOrAguardandoAprovacaoByCar(car);
	}

	public List<MovimentacaoCompensacao> findMovimentacoesDoacaoByTcraeCar(TcraeCar tcraeCar) {
		return movimentacaoRepository.findMovimentacoesDoacaoByTcraeCar(tcraeCar);
	}

	public List<MovimentacaoCompensacao> findMovimentacoesDoacaoAprovadasOrAguardandoAprovacaoByTcraeCar(TcraeCar tcraeCar) {
		return movimentacaoRepository.findMovimentacoesDoacaoAprovadasOrAguardandoAprovacaoByTcraeCar(tcraeCar);
	}

	public List<MovimentacaoCompensacao> findAllMovimentacoesDoacaoByTipoAndBioma(CAR model,TipoAlternativaCompensacaoCar tipo, Bioma bioma) {
		return movimentacaoRepository.findAllMovimentacoesDoacaoByTipoAndBioma(model, tipo, bioma);
	}

	public List<MovimentacaoCompensacao> findAllByContaCorrente(ContaCorrenteCompensacao conta) {
		return movimentacaoRepository.findAllByContaCorrente(conta);
	}

	public int countAllMovimentacoesAtivas(ContaCorrenteCompensacao contaCorrenteCompensacao) {
		return movimentacaoRepository.countAllMovimentacoesAtivas(contaCorrenteCompensacao);
	}

	public Double getSomaDasAreas(ContaCorrenteCompensacao contaCorrenteCompensacao, EnumSet<SituacaoMovimentoCompensacao> situacoes) {
		return movimentacaoRepository.getSomaDasAreas(contaCorrenteCompensacao, situacoes);
	}

	public void deleteMovimentacoesPendente(
			ContaCorrenteCompensacao contaCorrenteToRemoveMovimentacoesPendente) {
		//TODO: REFACTOR BUSINESS
		try {
			dao.getEntityManager().createQuery("Delete From MovimentacaoCompensacao m Where m.contaCorrenteConpensacao = :conta "
					+ " And m.situacaoMovimentoCompensacao = br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.PENDENTE")
					.setParameter("conta", contaCorrenteToRemoveMovimentacoesPendente).executeUpdate();
		} catch (Exception e) {
			throw e;
		}
	}

	public void deleteMovimentacoesPendenteByTransacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao) {
		//TODO: REFACTOR BUSINESS
		try {
			dao.getEntityManager().createQuery("Delete From MovimentacaoCompensacao m Where m.transacaoMovimentacaoCompensacao = :transacao "
					+ " And m.situacaoMovimentoCompensacao = br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao.PENDENTE")
					.setParameter("transacao", transacaoMovimentacaoCompensacao).executeUpdate();
		} catch (Exception e) {
			throw e;
		}
	}

	public List<MovimentacaoCompensacao> findMovimentacoesAndTransacoesAlternativaCompensacaoByCar(CAR carDestino) {
		return movimentacaoRepository.findMovimentacoesAndTransacoesAlternativaCompensacaoByCar(carDestino);
	}

	public List<MovimentacaoCompensacao> findAllBySituacaoMovimentacaoCompensacao(RazaoCompensacao razaoCompensacao) {
		return movimentacaoRepository.findAllByRazaoCompensacao(razaoCompensacao);
	}

	public List<MovimentacaoCompensacao> findAllByCarOrigemAndCarDestinoAndTipoAlternativaAndRazaoAndBioma(CAR carOrigem,
			CAR carDestino, TipoAlternativaCompensacaoCar tipoAlternativa, RazaoCompensacao razao, Bioma bioma){

		return movimentacaoRepository.findAllByCarOrigemAndCarDestinoAndTipoAlternativaAndRazaoAndBioma(carOrigem, carDestino,
				tipoAlternativa, razao, bioma);
	}

	public MovimentacaoCompensacao clonaMovimentacaoCompensacao(MovimentacaoCompensacao original){
		MovimentacaoCompensacao clonada;

		try{
			 clonada = (MovimentacaoCompensacao) BeanUtils.cloneBean(original);
			resetCopiaMovimentacaoCompensacao(clonada);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		return clonada;
	}

	private MovimentacaoCompensacao resetCopiaMovimentacaoCompensacao(MovimentacaoCompensacao bean) {
		super.resetAttrBean(bean, "id");
		return bean;
	}

	public List<MovimentacaoCompensacao> getMovimentacoesByCARAndSituacaoMovimentacaoCompensacaoCanceladoCAR(CAR car){
		return movimentacaoRepository.findAllMovimentacoesByCARAndSituacaoMovimentacaoCompensacaoCancelado(car);
	}

	public List<MovimentacaoCompensacao> findByTcraeAndSituacaoTransacao(TcraeCar tcraeCar) {
		return movimentacaoRepository.findByTcraeAndSituacaoTransacao(tcraeCar);
	}

	public List<MovimentacaoCompensacao> findMovimentacoesExclusao(TcraeCar tcraeCar) {
		return movimentacaoRepository.findMovimentacoesExclusao(tcraeCar);
	}

	public List<MovimentacaoCompensacao> findByContaAndTcrae(TcraeCar tcraeCar) {
		return movimentacaoRepository.findByContaAndTcrae(tcraeCar);
	}

	public void aprovarMovimentacoesCondominio(CAR carDoador) {
		List<MovimentacaoCompensacao> movimentacoesPendentesCarDoador =
				movimentacaoRepository.buscaMovimentacoesDoacaoPendente(carDoador,
						TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO);

		List<MovimentacaoCompensacao> movimentacoesContinuamPendentes = new ArrayList<MovimentacaoCompensacao>();

		for (MovimentacaoCompensacao movimentacaoCompensacao : movimentacoesPendentesCarDoador) {
			if (!confirmaDoacao(movimentacaoCompensacao)) {
				movimentacoesContinuamPendentes.add(movimentacaoCompensacao);
			}
		}

		String detalhesDescricaoPendencia = pendenciasTransacaoBO.geraDetalhesCarsPendentesCompensacao(movimentacoesContinuamPendentes);

		for (MovimentacaoCompensacao movimentacaoCompensacao : movimentacoesContinuamPendentes) {
			pendenciasTransacaoBO.criaPendencia(movimentacaoCompensacao, movimentacaoCompensacao.getCarOrigem(), detalhesDescricaoPendencia);
		}
	}


	private boolean confirmaDoacao(MovimentacaoCompensacao movimentacaoCompensacao) {
		MovimentacaoCompensacao movimentacaoCompensacaoPedido = movimentacaoRepository.buscaMovimentacaoPedidoPendente(movimentacaoCompensacao);

		if (movimentacaoCompensacaoPedido == null
				|| (!movimentacaoCompensacao.getValor().equals(movimentacaoCompensacaoPedido.getValor()))
				|| (!movimentacaoCompensacao.getCarOrigem().equals(movimentacaoCompensacaoPedido.getCarOrigem()))) {
			return false;
		} else {
			aprovaMovimentacao(movimentacaoCompensacao, movimentacaoCompensacaoPedido);
			return true;
		}
	}


	private void aprovaMovimentacao(MovimentacaoCompensacao movimentacaoCompensacao,
									MovimentacaoCompensacao movimentacaoCompensacaoPedido) {

		movimentacaoCompensacaoPedido.setSituacaoMovimentoCompensacao(SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO);
		movimentacaoCompensacao.setSituacaoMovimentoCompensacao(SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO);
		save(movimentacaoCompensacao);
		save(movimentacaoCompensacaoPedido);
	}

	public List<MovimentacaoCompensacao> findMovimentacoesByCarAndTipoTCRLC(CAR car) {
		return movimentacaoRepository.findMovimentacoesByCarAndTipoTCRLC(car);
	}

	public MovimentacaoCompensacao findMovimentacaoDoacaoByMovimentacaoPedido(MovimentacaoCompensacao movimentacaoCompensacaoPedido) {
		return movimentacaoRepository.findMovimentacaoDoacaoByMovimentacaoPedido(movimentacaoCompensacaoPedido);
	}

    public List<CAR> findCarDoadorContaCorrenteCompensacaobyCarPedido(CAR model) {
		return movimentacaoRepository.findCarDoadorContaCorrenteCompensacaobyCarPedido(model);
    }

	public List<MovimentacaoCompensacao> findMovimentacaoByNumeroRelatorioTransacaoMovimentacaoCompensacao(Integer numeroRelatorio) {
		return movimentacaoRepository.findMovimentacaoByNumeroRelatorioTransacaoMovimentacaoCompensacao(numeroRelatorio);
	}

	public Pessoa findResponsavelCompensacaoTransferenciaByTransacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao) {
		return movimentacaoRepository.findResponsavelCompensacaoTransferenciaByTransacao(transacaoMovimentacaoCompensacao);
	}

	@Override
	public MovimentacaoCompensacao save(MovimentacaoCompensacao model) throws SGIException, ConstraintViolationException {
		MovimentacaoCompensacao movimentacaoCompensacao = super.save(model);
		dao.flush();
		return movimentacaoCompensacao;
	}

	public MovimentacaoCompensacao buscarMovimentacaoCompensacaoPeloID(MovimentacaoCompensacao mc){
		try {
			return dao.findById(MovimentacaoCompensacao.class, mc.getId());
		}catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}

}
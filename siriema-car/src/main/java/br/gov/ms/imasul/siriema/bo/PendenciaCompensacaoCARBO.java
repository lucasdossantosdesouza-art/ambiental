package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.bo.rule.ContaCorrenteTCRAEBO;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.repository.MovimentacaoCompensacaoRepository;
import org.apache.commons.collections.CollectionUtils;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import javax.inject.Named;
import java.util.EnumSet;
import java.util.List;

@Default
@Stateless
public class PendenciaCompensacaoCARBO extends BasePendenciaCARBO {

	@Inject
	@Named(value = "contaCorrenteTCRAEBO")
	ContaCorrenteTCRAEBO contaCorrenteTCRAEBO;

	@Inject
	MovimentacaoCompensacaoRepository movimentacaoCompensacaoRepository;

	@EJB
	ICarBO carBO;

	@EJB
	ITcraeCarBO tcraeCarBO;

	private static final long serialVersionUID = 1L;

	@TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
	public void processar(CAR model){
		/*
		 * 4.CAR Inscrito e que possui Alternativa de Compensação de
		 * Reserva Legal com tipo Aquisição de Cotas de Reserva
		 * Ambiental Estadual vinculada a um CAR que ainda nãoo está
		 * Aprovado
		 */

		for (AlternativaCompensacaoCar alternativaCompensacaoCar : carBO.getAlternativasCompensacaoCarComTransacao(model)) {
			if (ehCRAE(alternativaCompensacaoCar) && validaSituacaoTcrae(alternativaCompensacaoCar)) {

				if (tcraecarNaoEstaAprovado(alternativaCompensacaoCar)) {// vinculada  a um TCRAE  que ainda não está Aprovado
					List<ProcessoAdministrativoPendencia> pendenciasTCRAE = pendenciaCarRepository.getPendenciasAbertasByTipo(
							model,EnumSet.of(TipoPendenciaProcessoAdministrativo.TCRAE));
					if (pendenciasTCRAE.isEmpty()) {
						ProcessoAdministrativoPendencia pendencia = criaPendencia(model);
						save(pendencia);
						break;
					}
				}
			}
		}
		processaResolucaoPendenciaTCRAE(model);
	}

	private boolean validaSituacaoTcrae(AlternativaCompensacaoCar alternativaCompensacaoCar) {

		if (alternativaCompensacaoCar.getTransacaoMovimentacaoCompensacao() != null){

			return !EnumSet.of(SituacaoTransacaoMovimentacaoCompensacao.CANCELADA, SituacaoTransacaoMovimentacaoCompensacao.RECUSADA)
					.contains(alternativaCompensacaoCar.getTransacaoMovimentacaoCompensacao().getSituacaoTransacaoMovimentacaoCompensacao());

		}else {
			return false;
		}
	}

	private void processaResolucaoPendenciaTCRAE(CAR model) {

		List<MovimentacaoCompensacao> movimentacaoCompensacaoList =
				movimentacaoCompensacaoRepository.getMovimentacoesByCarAndSituacao(model,
						EnumSet.of(SituacaoMovimentoCompensacao.PENDENTE, SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO));
		List<ContaCorrenteCompensacao> contasCorrenteCompensacao = contaCorrenteTCRAEBO.contaCorrenteCompensacaoRepository.findByCAR(model);

		List<ProcessoAdministrativoPendencia> pendenciasTCRAE = model.getProcessoAdministrativoPendencias();

		if (CollectionUtils.isNotEmpty(pendenciasTCRAE) &&
			(CollectionUtils.isNotEmpty(contasCorrenteCompensacao) || CollectionUtils.isEmpty(movimentacaoCompensacaoList))){
			resolvePendenciaCar(model, TipoPendenciaProcessoAdministrativo.TCRAE);
		}
	}

	public ProcessoAdministrativoPendencia criaPendencia(CAR model) {
		ProcessoAdministrativoPendencia pendencia = createPendencia(model,TipoPendenciaProcessoAdministrativo.TCRAE);
		pendencia.setTitulo("Aguardando Análise de Título de Cotas de Reserva Ambiental Estadual");
		pendencia.setDescricao("Pendência gerada automaticamente pelo sistema: A análise deste CAR" +
				" e a aprovação da compensação de reserva legal solicitada só poderão ser realizados" +
				" após a validação do CAR do imóvel detentor do Título de Cotas de Reserva Ambiental Estadual - TCRAE.");
		return pendencia;
	}

	public boolean ehCRAE(
			AlternativaCompensacaoCar alternativaCompensacaoCar) {
			return EnumSet.of(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE)
					.contains(alternativaCompensacaoCar.getTipoAlternativaCompensacaoCar());
	}

	public boolean tcraecarNaoEstaAprovado(AlternativaCompensacaoCar alternativaCompensacaoCar) {
		if(alternativaCompensacaoCar.getTransacaoMovimentacaoCompensacao() == null) {
			return false;
		}
		TcraeCar tcraeCar = tcraeCarBO.findTcraeCarByTransacaoMovimentacaoCompensacao(alternativaCompensacaoCar.
				getTransacaoMovimentacaoCompensacao());
		return tcraeCar != null && !SituacaoTcraeCar.REGULAR.equals(tcraeCar.getSituacaoTcraeCar());
	}
}

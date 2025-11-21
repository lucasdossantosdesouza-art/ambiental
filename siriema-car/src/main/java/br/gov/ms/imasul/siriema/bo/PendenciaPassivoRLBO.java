package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao;
import br.gov.ms.imasul.siriema.domain.TipoPendenciaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.repository.ContaCorrenteCompensacaoRepository;
import br.gov.ms.imasul.siriema.repository.MovimentacaoCompensacaoRepository;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import org.apache.commons.collections.CollectionUtils;

import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import java.util.EnumSet;
import java.util.List;

@Default
@Stateless
public class PendenciaPassivoRLBO extends BasePendenciaCARBO {

	@Inject
	MovimentacaoCompensacaoRepository movimentacaoCompensacaoRepository;

	@Inject
	ContaCorrenteCompensacaoRepository contaCorrenteCompensacaoRepository;

	private static final long serialVersionUID = 1L;

	@TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
	public void processar(CAR model){

		/*
		 * 2.CAR com pendência de entrega de PRADA de Reserva Legal ou
		 * pendência de entrega de proposta de compensação de Reserva Legal
		 */

		if(!ObjectUtil.allNotNull(model,model.getRegularizacaoPassivoRL(),model.getRegularizacaoPassivoRL().getCompensacao())){
			List<ProcessoAdministrativoPendencia> processoAdministrativoPendencias = model.getProcessoAdministrativoPendencias();

			for (ProcessoAdministrativoPendencia pendencia : processoAdministrativoPendencias){
				if(TipoPendenciaProcessoAdministrativo.PASSIVO_DE_RESERVA_LEGAL.equals(pendencia.getTipo())){
					resolvePendenciaPassivoRL(model);
				}
			}
			return;
		}

		List<MovimentacaoCompensacao> movimentacaoCompensacaoList =
				movimentacaoCompensacaoRepository.getMovimentacoesByCarAndSituacao(model,
						EnumSet.of(SituacaoMovimentoCompensacao.PENDENTE, SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO, SituacaoMovimentoCompensacao.APROVADO));

		List<ContaCorrenteCompensacao> contaCorrenteCompensacaoList = contaCorrenteCompensacaoRepository.findByCAR(model);



		if (temPendenciaRL(model) ||
				CollectionUtils.isEmpty(movimentacaoCompensacaoList)
				&& CollectionUtils.isEmpty(contaCorrenteCompensacaoList)
				&& (model.getRegularizacaoPassivoRL().getCompensacao() && isUnidadeConservacao(model.getAlternativasCompensacaoCar())))  {
			createPendenciaPassivoRL(model);
		} else {
			resolvePendenciaPassivoRL(model);
		}
	}

	private boolean isUnidadeConservacao(List<AlternativaCompensacaoCar> alternativas) {
		if(CollectionUtils.isNotEmpty(alternativas)) {
			for (AlternativaCompensacaoCar alternativaCompensacaoCar : alternativas) {
				if(alternativaCompensacaoCar.getUnidadeConservacao() != null) {
					return false;
				}
			}
		}
		return true;
	}

	public boolean temPendenciaRL(CAR model) {
		return model.getRegularizacaoPassivoRL() != null
				&& model.getRegularizacaoPassivoRL().hasPendencia()
				&& (model.getPossuiRLEmOutroImovelCondominio() != null && !model.getPossuiRLEmOutroImovelCondominio());
	}

	public void createPendenciaPassivoRL(CAR model) {
		List<ProcessoAdministrativoPendencia> pendenciasRL = pendenciaCarRepository.getPendenciasAbertasByTipo(
						model,
						EnumSet.of(TipoPendenciaProcessoAdministrativo.PASSIVO_DE_RESERVA_LEGAL));
		if (pendenciasRL.isEmpty()) {
			ProcessoAdministrativoPendencia pendencia = criaPendenciaRL(model);
			save(pendencia);
		}
	}

	public ProcessoAdministrativoPendencia criaPendenciaRL(CAR model) {
		ProcessoAdministrativoPendencia pendencia = createPendencia(
				model,
				TipoPendenciaProcessoAdministrativo.PASSIVO_DE_RESERVA_LEGAL);
		pendencia.setTitulo("Apresentação da Proposta de Regularização do Passivo de Reserva Legal");
		pendencia.setDescricao("Pendência gerada automaticamente pelo sistema: "
						+ "	A análise técnica desse CAR está condicionada a apresentação da(s) proposta(s) de regularização de passivo de Reserva Legal"
						+ " no prazo de "
						+ getPrazoAlternativaRL(model)
						+ " meses. Caso a proposta não seja entregue no prazo, o CAR será automaticamente identificado como Pendente.");
		
		String prazo = getPrazoAlternativaRL(model);
		pendencia.setPrazo(prazo != "" ? Integer.parseInt(prazo) : null);
		return pendencia;
	}

	private void resolvePendenciaPassivoRL(CAR model) {
		resolvePendenciaCar(model,TipoPendenciaProcessoAdministrativo.PASSIVO_DE_RESERVA_LEGAL);
	}
}

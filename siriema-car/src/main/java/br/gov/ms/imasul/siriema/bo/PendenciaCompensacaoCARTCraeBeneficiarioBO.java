package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.bo.rule.ContaCorrenteTCRAEBO;
import br.gov.ms.imasul.siriema.bo.rule.TransacaoMovimentacaoCompensacaoBO;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.MovimentacaoCompensacao;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoPendencia;
import br.gov.ms.imasul.siriema.entity.TransacaoMovimentacaoCompensacao;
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
public class PendenciaCompensacaoCARTCraeBeneficiarioBO extends BasePendenciaCARBO {

	@Inject
	@Named(value = "contaCorrenteTCRAEBO")
	ContaCorrenteTCRAEBO contaCorrenteTCRAEBO;

	@Inject
	MovimentacaoCompensacaoRepository movimentacaoRepository;

	@EJB
	TransacaoMovimentacaoCompensacaoBO transacaoMovimentacaoCompensacaoBO;

	private static final long serialVersionUID = 1L;

	@TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
	public void processar(CAR model) {
		List<MovimentacaoCompensacao> movimentacaoCompensacaolist = buscaMovimentacaoCompensacoesPorCar(model);
		if(CollectionUtils.isNotEmpty(movimentacaoCompensacaolist) ) {
			List<TransacaoMovimentacaoCompensacao> transacaoMovimentacaoCompensacaos =
					transacaoMovimentacaoCompensacaoBO.findAtivaByCAR(model);

			if(CollectionUtils.isNotEmpty(transacaoMovimentacaoCompensacaos) ) {
				for (TransacaoMovimentacaoCompensacao transacao : transacaoMovimentacaoCompensacaos) {
					if(transacao.getCaminhoRelatorioSolicitacaoCompensacao() == null
                            && verificaSePossuiPendenciaAbertaDocumentalTcrae(model)) {
							criaPendencia(model, RazaoCompensacao.PEDIDO);
					}
					if (SituacaoTransacaoMovimentacaoCompensacao.AGUARDANDODOCUMENTACAO.
							equals(transacao.getSituacaoTransacaoMovimentacaoCompensacao())
							&& transacao.getCaminhoRelatorioTermoCompensacao() == null) {
						criaPendencia(model, RazaoCompensacao.PEDIDO);
					}
				}
			}
		}
	}

	private boolean verificaSePossuiPendenciaAbertaDocumentalTcrae(CAR model) {
		List<ProcessoAdministrativoPendencia> pendencias = model.getProcessoAdministrativoPendencias();
		for (ProcessoAdministrativoPendencia pendencia : pendencias) {
            if (TipoPendenciaProcessoAdministrativo.DOCUMENTAL_TCRAE.equals(pendencia.getTipo())
                    && SituacaoPendencia.ABERTA.equals(pendencia.getSituacao())) {
				return false;
            }
        }
		return true;
	}

	private List<MovimentacaoCompensacao> buscaMovimentacaoCompensacoesPorCar(CAR model){
		return movimentacaoRepository.findMovimentacaoCompensacaoBySituacaoAndTipo(model,
				EnumSet.of(SituacaoMovimentoCompensacao.PENDENTE,
					       SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO,
						   SituacaoMovimentoCompensacao.APROVADO),
				TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE);
	}

	public void criaPendencia(CAR model, RazaoCompensacao razaoCompensacao) {
		ProcessoAdministrativoPendencia pendencia = createPendencia(model, TipoPendenciaProcessoAdministrativo.DOCUMENTAL_TCRAE);
		pendencia.setTitulo(razaoCompensacao.getTituloPendenciaDocumentalTCRAEByRazaoCompensacao(razaoCompensacao));
		pendencia.setDescricao(razaoCompensacao.getDescricaoPendenciaDocumentalTCRAEByRazaoCompensacao(razaoCompensacao));
		save(pendencia);
	}

}

package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.bo.rule.ContaCorrenteTCRAEBO;
import br.gov.ms.imasul.siriema.domain.RazaoCompensacao;
import br.gov.ms.imasul.siriema.domain.SituacaoPendencia;
import br.gov.ms.imasul.siriema.domain.TipoPendenciaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.ContaCorrenteCompensacao;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoPendencia;
import br.gov.ms.imasul.siriema.entity.TcraeCar;
import br.gov.ms.imasul.siriema.repository.TcraeCarRepository;
import org.apache.commons.collections.CollectionUtils;

import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import javax.inject.Named;
import java.util.List;

@Default
@Stateless
public class PendenciaCompensacaoCARTCraeDoadorBO extends BasePendenciaCARBO {

	@Inject
	@Named(value = "contaCorrenteTCRAEBO")
	ContaCorrenteTCRAEBO contaCorrenteTCRAEBO;

	@Inject
	TcraeCarRepository tcraeCarRepository;

	private static final long serialVersionUID = 1L;

	@TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
	public void processar(CAR model) {
		List<ContaCorrenteCompensacao> contaCorrenteCompensacao = contaCorrenteTCRAEBO.contaCorrenteCompensacaoRepository.findByCAR(model);

		if (CollectionUtils.isNotEmpty(contaCorrenteCompensacao)) {

			TcraeCar tcraeCar = tcraeCarRepository.buscaTcraeCarByCar(model);
			if (tcraeCar != null && tcraeCar.getCaminhoRelatorioSolicitacaoTituloCotas() != null) {
				return;
			}

			List<ProcessoAdministrativoPendencia> processoAdministrativoPendencias =
					pendenciaCarRepository.findAllByProcessoAndSituacaoAndTipo(
							model, SituacaoPendencia.ABERTA, TipoPendenciaProcessoAdministrativo.DOCUMENTAL_TCRAE);

			if (CollectionUtils.isEmpty(processoAdministrativoPendencias)) {
				criaPendencia(model, RazaoCompensacao.DOACAO);
			}
		}
	}

	public void criaPendencia(CAR model, RazaoCompensacao razaoCompensacao) {
		ProcessoAdministrativoPendencia pendencia = createPendencia(model, TipoPendenciaProcessoAdministrativo.DOCUMENTAL_TCRAE);
		pendencia.setTitulo(razaoCompensacao.getTituloPendenciaDocumentalTCRAEByRazaoCompensacao(razaoCompensacao));
		pendencia.setDescricao(razaoCompensacao.getDescricaoPendenciaDocumentalTCRAEByRazaoCompensacao(razaoCompensacao));
		save(pendencia);
	}
}

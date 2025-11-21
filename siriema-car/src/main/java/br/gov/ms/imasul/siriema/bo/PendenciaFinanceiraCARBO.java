package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.SituacaoPagamentoCar;
import br.gov.ms.imasul.siriema.domain.TipoPendenciaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoPendencia;

import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.enterprise.inject.Default;
import java.util.EnumSet;
import java.util.List;

@Default
@Stateless
public class PendenciaFinanceiraCARBO extends BasePendenciaCARBO {

	private static final long serialVersionUID = 1L;

	@TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
	public void processar(CAR model){
		/*
		 * 3.CAR Inscrito e com situação de pagamento Pendente: criar
		 * Pendência
		 */
		if (estaPendenteDePagamento(model)) {
			createPendenciaFinanceira(model);
		}
	}

	public boolean estaPendenteDePagamento(CAR model) {
		return SituacaoPagamentoCar.PENDENTE.equals(model
				.getSituacaoPagamento());
	}

	private void createPendenciaFinanceira(CAR model) {
		List<ProcessoAdministrativoPendencia> pendenciasFinanceiras = pendenciaCarRepository
				.getPendenciasAbertasByTipo(model, EnumSet
						.of(TipoPendenciaProcessoAdministrativo.FINANCEIRO));
		if (pendenciasFinanceiras.isEmpty()) {
			ProcessoAdministrativoPendencia pendencia = criaPendencia(model);
			save(pendencia);
		}
	}

	public ProcessoAdministrativoPendencia criaPendencia(CAR model) {
		ProcessoAdministrativoPendencia pendencia = createPendencia(model,
				TipoPendenciaProcessoAdministrativo.FINANCEIRO);
		pendencia.setTitulo("Boleto de custas processuais");
		pendencia
				.setDescricao("Pendência gerada automaticamente pelo sistema: "
						+ "A análise técnica desse CAR está condicionada ao pagamento do Boleto que deverá ser realizada no prazo de 90 dias. "
						+ "Caso o pagamento não seja identificado, o CAR será automaticamente identificado como Pendente.");
		pendencia.setPrazo(90);
		return pendencia;
	}
}

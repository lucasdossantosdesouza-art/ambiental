package br.gov.ms.imasul.siriema.bo;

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
public class PendenciaPassivoAppBO extends BasePendenciaCARBO {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
	public void processar(CAR model){
		/*
		 * 1.CAR com pendência de entrega de PRADA de APP
		 */
		if(model != null) {
			if (temPendenciaAPP(model)) {
				createPendenciaPassivoAPP(model);
			} else {
				resolvePendenciaPassivoAPP(model);
			}
		}
	}

	public boolean temPendenciaAPP(CAR model) {
		return model.getRegularizacaoPassivoApp() != null
				&& model.getRegularizacaoPassivoApp().hasPendencia();
	}

	private void createPendenciaPassivoAPP(CAR model) {
		List<ProcessoAdministrativoPendencia> pendenciasAPP = pendenciaCarRepository.getPendenciasAbertasByTipo(model, EnumSet
						.of(TipoPendenciaProcessoAdministrativo.PASSIVO_DE_APP));
		if (pendenciasAPP.isEmpty()) {
			ProcessoAdministrativoPendencia pendencia = criaPendencia(model);
			save(pendencia);
		}
	}

	public ProcessoAdministrativoPendencia criaPendencia(CAR model) {
		ProcessoAdministrativoPendencia pendencia = createPendencia(model,
				TipoPendenciaProcessoAdministrativo.PASSIVO_DE_APP);
		pendencia.setTitulo("Apresentação da Proposta de Regularização do Passivo de APP");
		pendencia.setDescricao("Pendência gerada automaticamente pelo sistema: "
						+ "A análise técnica desse CAR está condicionada a apresentação da proposta de regularização de passivo de APP no prazo de "
						+ getPrazoAlternativaAPP(model)
						+ " meses. Caso a proposta não seja entregue no prazo, "
						+ "o CAR será automaticamente identificado como Pendente.");
		Integer prazo = getPrazoAlternativaAPP(model) != "" ? Integer
				.valueOf(getPrazoAlternativaAPP(model)) : null;
		pendencia.setPrazo(prazo);
		return pendencia;
	}

	private void resolvePendenciaPassivoAPP(CAR model) {
		resolvePendenciaCar(model,
		TipoPendenciaProcessoAdministrativo.PASSIVO_DE_APP);
	}
	
}

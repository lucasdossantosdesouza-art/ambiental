package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.repository.PendenciaCarRepository;
import br.gov.ms.sgi.crud.bo.BaseBO;
import org.apache.commons.collections.CollectionUtils;

import javax.ejb.*;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import java.util.Date;
import java.util.EnumSet;
import java.util.List;

@Default
@Stateless
@LocalBean
public class PendenciaFinanceiraTcraeCarBO extends BaseBO<ProcessoAdministrativoPendencia> {

	private static final long serialVersionUID = 1L;

	@EJB
	ITcraeCarBO tcraeCarBO;

	@EJB
	ICarBO carBO;

	@Inject
	PendenciaCarRepository pendenciaCarRepository;

	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public void processar(TcraeCar tcraeCar){
		/*
		 * 3.CAR Inscrito e com situação de pagamento Pendente: criar
		 * Pendência
		 */
		if (estaPendenteDePagamento(tcraeCar)) {
			createPendenciaFinanceira(tcraeCar);
		}
	}

	public boolean estaPendenteDePagamento(TcraeCar tcraeCar) {
		return SituacaoPagamentoTcrae.PENDENTE.equals(tcraeCar
				.getSituacaoPagamentoTcrae());
	}

	private void createPendenciaFinanceira(TcraeCar tcraeCar) {
		List<ProcessoAdministrativoPendencia> pendenciasFinanceiras = pendenciaCarRepository
				.getPendenciasAbertasByTipo(tcraeCar.getCar(), EnumSet
						.of(TipoPendenciaProcessoAdministrativo.FINANCEIRO_TCRAE));
		if (pendenciasFinanceiras.isEmpty()) {
			ProcessoAdministrativoPendencia pendencia = criaPendencia(tcraeCar);
			tcraeCar.getCar().getProcessoAdministrativoPendencias().add(pendencia);
			saveAllWithoutFlush(tcraeCar.getCar().getProcessoAdministrativoPendencias()) ;
		}
	}

	public ProcessoAdministrativoPendencia criaPendencia(TcraeCar tcraeCar) {
		ProcessoAdministrativoPendencia pendencia = createPendencia(tcraeCar,
				TipoPendenciaProcessoAdministrativo.FINANCEIRO_TCRAE);
		pendencia.setTitulo("Boleto de custas processuais");
		pendencia
				.setDescricao("Pendência gerada automaticamente pelo sistema:\n "+
							  "A reanálise técnica desse CAR, devido a instituição de Título de Cotas (TCRAE), "+
							  "está condicionada ao pagamento do Boleto que deverá ser realizada no prazo de 90 dias." +
							  "Caso o pagamento não seja identificado, o CAR será automaticamente identificado como Pendente." +
							  "Para saber mais, verifique a situação de pagamento do TCRAE em Detalhes e/ou" +
							  "em Imprimir > Boleto > TCRAE");
		pendencia.setPrazo(90);
		return pendencia;
	}

	public ProcessoAdministrativoPendencia createPendencia(TcraeCar tcraeCar,
														   TipoPendenciaProcessoAdministrativo tipo) {
		ProcessoAdministrativoPendencia pendencia = new ProcessoAdministrativoPendencia(
				tcraeCar.getCar(), tipo);
		pendencia.setSituacao(SituacaoPendencia.ABERTA);

		// processo iniciado
		if (pendencia.getProcessoAdministrativo().getDataInicio() != null) {
			// data da criação das pendencias tera a mesma data de inicio do
			// processo administrativo
			pendencia.setDataCriacao(pendencia.getProcessoAdministrativo()
					.getDataInicio());

		} else {
			// data atual sera data de criacao da pendencia
			pendencia.setDataCriacao(new Date());
		}

		pendencia.setProcessoAdministrativo(tcraeCar.getCar());

		return pendencia;
	}

	public void resolvePendenciaFinanceiraTcrae(CAR car) {
		if (!existePendenciaFinanceiraTcrae(car)) {
			carBO.resolvePendenciaCar(car, TipoPendenciaProcessoAdministrativo.FINANCEIRO_TCRAE);
		}
	}

	public boolean existePendenciaFinanceiraTcrae(CAR car) {
		List<TcraeCar> tcraeCars = tcraeCarBO.findAllByCAR(car);
		if (CollectionUtils.isNotEmpty(tcraeCars)) {
			for (TcraeCar tcrae : tcraeCars) {
				for (ProcessoAdministrativoBoleto processoAdministrativoBoleto : tcrae.getProcessoAdministrativoBoletosTcrae()) {
					if (SituacaoBoleto.EMITIDO.equals(processoAdministrativoBoleto.getBoleto().getSituacaoBoleto())) {
						return true;
					}
				}
			}
		}
		return false;
	}
}

package br.com.nexen.florestal.facade.insert;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.Map;

import br.com.nexen.florestal.bo.ProcessoBO;
import br.com.nexen.florestal.model.detalhe.ReflorestamentoLicenciavel;
import br.com.nexen.florestal.model.detalhe.ReflorestamentoLicenciavelPlantio;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.NumberUtil;
import br.com.nexen.xfweb.util.Validator;

public class FacadePersistReflorestamentoLicenciavel extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings("unchecked")
	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");
		Map<String, Object> blocosDetalhamento = (Map<String, Object>) facadeContext
				.getRequest().getSession().getAttribute("blocosDetalhamento");

		if (blocosDetalhamento == null) {
			blocosDetalhamento = facadeContext.getFields();
		}

		Validator.assertRequired(blocosDetalhamento
				.get("ReflorestamentoLicenciavel_areaProjetoReflorestamento"),
				"área do Projeto de Reflorestamento Obrigatoria.");
		Validator.assertRequired(blocosDetalhamento
				.get("ReflorestamentoLicenciavel_numeroMudaProjeto"),
				"Número de Mudas do Projeto Obrigatório.");
		Validator.assertRequired(blocosDetalhamento
				.get("ReflorestamentoLicenciavel_dataInicioPlantio"),
				"Data de Início do Plantio Obrigatória.");
		Validator.assertRequired(blocosDetalhamento
				.get("ReflorestamentoLicenciavel_dataFimPlantio"),
				"Data de Término do Plantio Obrigatória.");
		Validator
				.assertRequired(
						blocosDetalhamento
								.get("ReflorestamentoLicenciavel_distanciao ÓRGÃO Ambiental"),
						"Distância da Sede (ou Regional) Órgão Ambiental mais próxima ao Imóvel Sujeito a Vistoria Obrigatória.");

		// Validação da data de início e término. A data final não pode ser
		// menor que a data de início.
		try {
			Date dataInicioPlantio = simpleDateFormat.parse(blocosDetalhamento
					.get("ReflorestamentoLicenciavel_dataInicioPlantio")
					.toString());
			Date dataFimPlantio = simpleDateFormat.parse(blocosDetalhamento
					.get("ReflorestamentoLicenciavel_dataFimPlantio")
					.toString());
			if (blocosDetalhamento.get(
					"ReflorestamentoLicenciavel_tipoExploracao").toString() != null
					|| !blocosDetalhamento
							.get("ReflorestamentoLicenciavel_tipoExploracao")
							.toString().equals("")) {
				Integer tipoExploracao = new Integer(blocosDetalhamento.get(
						"ReflorestamentoLicenciavel_tipoExploracao").toString());
				if (ReflorestamentoLicenciavel.TipoExploracao.CORTE_RASO
						.ordinal() != tipoExploracao
						& (blocosDetalhamento
								.get("ReflorestamentoLicenciavel_porcentagemCorte")
								.toString().equals("") || NumberUtil
								.convertToDouble(
										blocosDetalhamento
												.get("ReflorestamentoLicenciavel_porcentagemCorte")
												.toString()).equals(0d))) {
					throw new FacadeInfoException(
							"A Porcentagem de Corte deve ser informada para o Tipo de Exploração que foi selecionado.");
				}
			}
			if (dataFimPlantio.before(dataInicioPlantio)) {
				throw new FacadeInfoException(
						"A data de início do plantio deve ser maior que a data do término.");
			}
		} catch (ParseException e) {
			throw new FacadeErrorException("Data de início/término inválida!");
		}
	}

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		ReflorestamentoLicenciavel reflorestamentoLicenciavel = (ReflorestamentoLicenciavel) facadeContext
				.getAttribute(ProcessoBO.PERSISTED_MODEL);

		if (reflorestamentoLicenciavel.getLicenca() == null) {
			/**
			 * Persiste o plantio
			 */
			persistePlantio(facadeContext, reflorestamentoLicenciavel);
		}
	}

	@SuppressWarnings("unchecked")
	private void persistePlantio(XFacadeContext facadeContext,
			ReflorestamentoLicenciavel reflorestamentoLicenciavel) {
		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);
		Collection<ReflorestamentoLicenciavelPlantio> reflorestamentoLicenciavelPlantioEssencias = (Collection<ReflorestamentoLicenciavelPlantio>) session
				.get("essenciasPlantio");

		if (reflorestamentoLicenciavelPlantioEssencias != null) {
			for (ReflorestamentoLicenciavelPlantio reflorestamentoLicenciavelPlantio : reflorestamentoLicenciavelPlantioEssencias) {
				reflorestamentoLicenciavelPlantio
						.setReflorestamentoLicenciavel(reflorestamentoLicenciavel);
				facadeContext.getEntityManager().persist(
						reflorestamentoLicenciavelPlantio);
			}
		}
	}


}

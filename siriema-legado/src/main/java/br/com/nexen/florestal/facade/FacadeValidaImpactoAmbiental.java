package br.com.nexen.florestal.facade;

import java.text.SimpleDateFormat;
import java.util.Date;

import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.NumberUtil;
import br.com.nexen.xfweb.util.Validator;

public class FacadeValidaImpactoAmbiental extends EmptyFacade{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {

		// Valida o requerente
		Validator.assertRequiredAtLeast(
				"Favor Informar o requerente do processo.", facadeContext
						.getFields().get("nomeRequerente"), facadeContext
						.getFields().get("requerente.pkPessoa"));

		// A, B1, B2, B3, B7 e D
		// Demais serão obrigatorias quando forem diferentes de supressão
		// vegetal

		Validator.assertRequired(facadeContext.getFields().get(
				"tipoEmpreendimento"), "Tipo de empreendimento obrigatório!");

		Integer tipoEmpreendimento = Integer.valueOf(facadeContext.getFields()
				.get("tipoEmpreendimento").toString());

		Validator.assertRequired(facadeContext.getFields().get(
				"valorInvestimento"), "Valor do ivestimento obrigatório!");
		Validator.assertRequired(facadeContext.getFields()
				.get("numeroProcesso"), "Número do processo obrigatório!");

		Validator.assertRequired(facadeContext.getFields().get("questaoA1"),
				"Questão A1 obrigatória!");

		// Questao B3 é um somatorio mesmo quando é supressao vegetal
		facadeContext.getFields().put(
				"questaoB3",
				NumberUtil.convertToString(this
						.getSomatorioQuestaoB3(facadeContext),3,3));

		// Diferente de Supreesão Vegetal
		if (tipoEmpreendimento != 1) {
			Validator.assertRequired(
					facadeContext.getFields().get("questaoA2"),
					"Questão A2 obrigatória!");
			Validator.assertRequired(
					facadeContext.getFields().get("questaoA3"),
					"Questão A3 obrigatória!");
			Validator.assertRequired(
					facadeContext.getFields().get("questaoA4"),
					"Questão A4 obrigatória!");
			Validator.assertRequired(
					facadeContext.getFields().get("questaoA5"),
					"Questão A5 obrigatória!");
		}

		Validator.assertRequired(facadeContext.getFields().get("questaoB1_1"),
				"Questão B1.1 obrigatória!");
		Validator.assertRequired(facadeContext.getFields().get("questaoB1_2"),
				"Questão B1.2 obrigatória!");
		Validator.assertRequired(facadeContext.getFields().get("questaoB2"),
				"Questão B2 obrigatória!");
		// Validator.assertRequired(facadeContext.getFields().get("questaoB3"),
		// "Questão B3 obrigatória!");

		// Diferente de Supreesão Vegetal
		if (tipoEmpreendimento != 1) {
			facadeContext.getFields().put(
					"questaoB4",
					NumberUtil.convertToString(this
							.getSomatorioQuestaoB4(facadeContext),3,3));

			facadeContext.getFields().put(
					"questaoB5_1",
					NumberUtil.convertToString(this
							.getSomatorioQuestaoB5_1(facadeContext),3,3));

			facadeContext.getFields().put(
					"questaoB5_2",
					NumberUtil.convertToString(this
							.getSomatorioQuestaoB5_2(facadeContext),3,3));

			Validator.assertRequired(facadeContext.getFields().get(
					"questaoB5_3"), "Questão B5.3 obrigatória!");

			facadeContext.getFields().put(
					"questaoB6_2",
					NumberUtil.convertToString(this
							.getSomatorioQuestaoB6_2(facadeContext),3,3));

			facadeContext.getFields().put(
					"questaoB6_3",
					NumberUtil.convertToString(this
							.getSomatorioQuestaoB6_3(facadeContext),3,3));
		}

		facadeContext.getFields().put(
				"questaoB6",
				NumberUtil.convertToString(this
						.getSomatorioQuestaoB6(facadeContext),3,3));

		Validator.assertRequired(facadeContext.getFields().get("questaoB7"),
				"Questão B7 obrigatória!");

		// Diferente de Supreesão Vegetal
		if (tipoEmpreendimento != 1) {
			Validator.assertRequired(facadeContext.getFields().get(
					"questaoC2_1"), "Questão C2.1 obrigatória!");
			Validator.assertRequired(facadeContext.getFields().get(
					"questaoC2_2"), "Questão C2.2 obrigatória!");
			Validator.assertRequired(facadeContext.getFields().get(
					"questaoC2_3"), "Questão C2.3 obrigatória!");
			Validator.assertRequired(facadeContext.getFields().get(
					"questaoC2_4"), "Questão C2.4 obrigatória!");
			Validator.assertRequired(facadeContext.getFields().get(
					"questaoC2_5"), "Questão C2.5 obrigatória!");
		}

		Validator.assertRequired(facadeContext.getFields().get("questaoD1_1"),
				"Questão D1.1 obrigatória!");
		Validator.assertRequired(facadeContext.getFields().get("questaoD1_2"),
				"Questão D1.2 obrigatória!");

		Pessoa pessoa = Pessoa.findByUser(facadeContext.getRequest()
				.getLoginUser().getPkUser());
		if (pessoa != null) {
			facadeContext.getFields().put("pessoa.pkPessoa",
					pessoa.getPkPessoa());
		} else {
			throw new FacadeErrorException(
					"Não foi possível recuperar o usuário desta operação!");
		}

		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");

		// Recupera a data do sistema para incluir no banco de dados.
		facadeContext.getFields().put("dataCadastro", sdf.format(new Date()));

	}
	

	/**
	 * Método para somar as questões B 4
	 * 
	 * @param facadeContext
	 * @return Double Somatório das questões B 4
	 */
	private Double getSomatorioQuestaoB3(XFacadeContext facadeContext) {
		Double questaoB3_1 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB3_1"));
		Double questaoB3_2 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB3_2"));
		Double questaoB3_3 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB3_3"));
		Double questaoB3_4 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB3_4"));
		Double questaoB3_5 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB3_5"));
		Double questaoB3_6 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB3_6"));
		return questaoB3_1 + questaoB3_2 + questaoB3_3 + questaoB3_4
				+ questaoB3_5 + questaoB3_6;
	}

	/**
	 * Método para somar as questões B 4
	 * 
	 * @param facadeContext
	 * @return Double Somatório das questões B 4
	 */
	private Double getSomatorioQuestaoB4(XFacadeContext facadeContext) {
		Double questaoB4_1 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB4_1"));
		Double questaoB4_2 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB4_2"));
		Double questaoB4_3 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB4_3"));
		Double questaoB4_4 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB4_4"));
		Double questaoB4_5 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB4_5"));
		return questaoB4_1 + questaoB4_2 + questaoB4_3 + questaoB4_4
				+ questaoB4_5;
	}

	/**
	 * Método para somar as questões B 5.1
	 * 
	 * @param facadeContext
	 * @return Double Somatório das questões B 5.1
	 */
	private Double getSomatorioQuestaoB5_1(XFacadeContext facadeContext) {
		Double questaoB5_1_1 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB5_1_1"));
		Double questaoB5_1_2 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB5_1_2"));
		Double questaoB5_1_3 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB5_1_3"));
		Double questaoB5_1_4 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB5_1_4"));
		Double questaoB5_1_5 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB5_1_5"));
		Double questaoB5_1_6 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB5_1_6"));
		Double questaoB5_1_7 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB5_1_7"));
		return questaoB5_1_1 + questaoB5_1_2 + questaoB5_1_3 + questaoB5_1_4
				+ questaoB5_1_5 + questaoB5_1_6 + questaoB5_1_7;
	}

	/**
	 * Método para somar as questões B 5.2
	 * 
	 * @param facadeContext
	 * @return Double Somatório das questões B 5.2
	 */
	private Double getSomatorioQuestaoB5_2(XFacadeContext facadeContext) {
		Double questaoB5_2_1 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB5_2_1"));
		Double questaoB5_2_2 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB5_2_2"));
		Double questaoB5_2_3 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB5_2_3"));
		Double questaoB5_2_4 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB5_2_4"));
		Double questaoB5_2_5 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB5_2_5"));
		Double questaoB5_2_6 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB5_2_6"));
		return questaoB5_2_1 + questaoB5_2_2 + questaoB5_2_3 + questaoB5_2_4
				+ questaoB5_2_5 + questaoB5_2_6;
	}

	/**
	 * Método para somar as questões B 6
	 * 
	 * @param facadeContext
	 * @return Double Somatório das questões B 6
	 */
	private Double getSomatorioQuestaoB6(XFacadeContext facadeContext) {
		Double questaoB6_1 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB6_1"));
		Double questaoB6_2 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB6_2"));
		Double questaoB6_3 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB6_3"));
		return questaoB6_1 + questaoB6_2 + questaoB6_3;
	}

	/**
	 * Método para somar as questões B 6.2
	 * 
	 * @param facadeContext
	 * @return Double Somatório das questões B 6.2
	 */
	private Double getSomatorioQuestaoB6_2(XFacadeContext facadeContext) {
		Double questaoB6_2_1 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB6_2_1"));
		Double questaoB6_2_2 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB6_2_2"));
		Double questaoB6_2_3 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB6_2_3"));
		Double questaoB6_2_4 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB6_2_4"));
		Double questaoB6_2_5 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB6_2_5"));
		Double questaoB6_2_6 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB6_2_6"));
		return questaoB6_2_1 + questaoB6_2_2 + questaoB6_2_3 + questaoB6_2_4
				+ questaoB6_2_5 + questaoB6_2_6;
	}

	/**
	 * Método para somar as questões B 6.3
	 * 
	 * @param facadeContext
	 * @return Double Somatório das questões B 6.3
	 */
	private Double getSomatorioQuestaoB6_3(XFacadeContext facadeContext) {
		Double questaoB6_3_1 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB6_3_1"));
		Double questaoB6_3_2 = ifNullEqualZero(facadeContext.getFields().get(
				"questaoB6_3_2"));
		return questaoB6_3_1 + questaoB6_3_2;
	}

	/**
	 * Método para converter nulo para valor 0(Zero)
	 * 
	 * @param valor
	 * @return
	 */
	private Double ifNullEqualZero(Object valor) {
		return (valor == null ? 0.0 : NumberUtil.convertToDouble(valor
				.toString()));
	}

	
}

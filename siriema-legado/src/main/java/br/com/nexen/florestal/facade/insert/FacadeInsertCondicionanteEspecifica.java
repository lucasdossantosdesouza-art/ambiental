package br.com.nexen.florestal.facade.insert;

import br.com.nexen.florestal.model.CondicionanteEspecifica;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeInsert;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.Validator;

public class FacadeInsertCondicionanteEspecifica extends FacadeInsert {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {

		Validator.assertRequired(facadeContext.getFields().get("numero"),
				"Favor informar o número da condicionante específica.");
		Validator.assertRequired(facadeContext.getFields().get(
				"processo.pkProcesso"),
				"Favor informar o processo da condicionante específica.");
		Integer numero = Integer.valueOf(facadeContext.getFields()
				.get("numero").toString());
		Integer pkProcesso = Integer.valueOf(facadeContext.getFields().get(
				"processo.pkProcesso").toString());
		Integer pkLicenca=null;
		CondicionanteEspecifica condicionanteEspecifica;

		if (facadeContext.getFields().containsKey("licenca.pkLicenca")
				&& !facadeContext.getFields().get("licenca.pkLicenca").equals(
						"")) {
			pkLicenca = Integer.valueOf(facadeContext.getFields().get(
					"licenca.pkLicenca").toString());
		}

		if (pkLicenca == null) {
			condicionanteEspecifica = CondicionanteEspecifica
					.findByNumeroProcesso(numero, pkProcesso);
		} else {
			condicionanteEspecifica = CondicionanteEspecifica
					.findByNumeroLicenca(numero, pkLicenca);
		}

		if (condicionanteEspecifica != null) {
			throw new FacadeInfoException(
					"Já existe uma condicionante de número "
							+ numero
							+ ", favor informar um outro número para sua condicionante.");
		}

		Pessoa pessoa = (Pessoa) facadeContext.getRequest().getSession()
				.getAttribute("FLORESTAL.PESSOA");

		/**
		 * Registra o tecnico que cadastrou a condicionante.
		 */
		if (!(pessoa.isTecnico())) {
			throw new FacadeInfoException(
					"Apenas um técnico pode cadastrar uma condicionante.");
		}

		/**
		 * Verifica se o Processo já está Formado para poder Incluir
		 * Condicionantes
		 */
		Processo processo = Processo.findByPrimaryKey(pkProcesso);
		if ((pkProcesso != null) && (processo.getNumero().contains("PRE"))) {
			throw new FacadeInfoException(
					"Apenas processos já formados podem receber condicionantes especificas.");
		}

		facadeContext.getFields().put("tecnico.pkPessoa", pessoa.getPkPessoa());

		/**
		 * Verifica se a Condicionante Espec. pertence a Licença que já foi
		 * emitida (Alteração de Liceça Emitida (No quesito Condicionantes
		 * Espec.) por Decisão Motivada pelo Instituto) Por tanto, Salvara as
		 * Condicionantes Espec. apenas para a Licença, não ficando disponivel a
		 * mesma no Processo.
		 */

		if (pkLicenca != null) {
			facadeContext.getFields().put("processo.pkProcesso", null);
		}
	}

}

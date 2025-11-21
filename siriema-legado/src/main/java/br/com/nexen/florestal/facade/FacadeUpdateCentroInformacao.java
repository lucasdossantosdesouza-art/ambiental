package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.CentroInformacao;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeUpdateCentroInformacao extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeErrorException, FacadeException {

		/**
		 * Verifica se já existe alguma atividade com mesmo nome ou código e que
		 * seja filha do mesmo pai
		 */

		// Criteria criteriaNome = new Criteria();
		// criteriaNome.addEqualTo("nome",
		// facadeContext.getFields().get("nome"));
		// criteriaNome.addEqualTo("fkCentroInformacao",
		// facadeContext.getFields().get("fkCentroInformacao"));
		// criteriaNome.addNotEqualTo("pkCentroInformacao",
		// facadeContext.getRequest().getXOId());
		String nome = (String) facadeContext.getFields().get("nome");
		Integer fkCentroInformacao = (Integer) facadeContext.getFields().get(
				"fkCentroInformacao");

		CentroInformacao centroInformacaoNome = (CentroInformacao) CentroInformacao
				.findByNomeCentroInformacao(nome, fkCentroInformacao);

		if (centroInformacaoNome != null) {
			throw new FacadeInfoException(
					"Já existe um Centro de Informacao com esse Nome.");
		}

		// Criteria criteriaCodigo = new Criteria();
		// criteriaCodigo.addEqualTo("codigo",
		// facadeContext.getFields().get("codigo"));
		// criteriaCodigo.addEqualTo("fkCentroInformacao",
		// facadeContext.getFields().get("fkCentroInformacao"));
		// criteriaCodigo.addNotEqualTo("pkCentroInformacao",
		// facadeContext.getRequest().getXOId());
		try {
			Integer codigo = Integer.valueOf(facadeContext.getFields().get(
					"codigo").toString());
			if (codigo <= 0) {
				throw new FacadeInfoException("Código Deve ser Maior que Zero.");
			}

			// Integer pkCentroInformacao = (Integer)
			// facadeContext.getFields().get("fkCentroInformacao");

			// CentroInformacao centroInformacaoCodigo = (CentroInformacao)
			// QueryBuilder.findObject(CentroInformacao.class, criteriaCodigo,
			// broker);

			CentroInformacao centroInformacaoCodigo = CentroInformacao
					.findByCodigoCentroInformacao(codigo, fkCentroInformacao);

			if (centroInformacaoCodigo != null
					&& !centroInformacaoCodigo.getPkCentroInformacao().equals(
							facadeContext.getRequest().getXOId())) {
				throw new FacadeInfoException(
						"Já existe um Centro de Informacao com esse Código.");
			}
		} catch (java.lang.NumberFormatException e) {
			throw new FacadeInfoException("Código Inválido.");

		}

	}

}

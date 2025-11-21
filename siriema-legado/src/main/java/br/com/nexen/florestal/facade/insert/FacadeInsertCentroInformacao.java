package br.com.nexen.florestal.facade.insert;

import br.com.nexen.florestal.model.CentroInformacao;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.FacadeInsert;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeInsertCentroInformacao extends FacadeInsert {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeErrorException, FacadeException {

		String nome = (String) facadeContext.getFields().get("nome");
		Integer fkCentroInformacao = Integer.valueOf(facadeContext.getFields().get(
				"centroInformacao.pkCentroInformacao").toString());
		// criteriaNome.addEqualTo("fkCentroInformacao", facadeContext.getFields().get("fkCentroInformacao"));
		// CentroInformacao centroInformacaoNome = (CentroInformacao) QueryBuilder.findObject(CentroInformacao.class, criteriaNome, broker);
		CentroInformacao centroInformacaoNome = CentroInformacao.findByNomeCentroInformacao(nome, fkCentroInformacao);

		if (centroInformacaoNome != null) {
			throw new FacadeInfoException(
					"Já existe um Centro de Informacao com esse Nome.");
		}

		// criteriaCodigo.addEqualTo("codigo",facadeContext.getFields().get("codigo"));
		
		try {
			Integer codigo = Integer.valueOf(facadeContext.getFields().get("codigo").toString());
			if (codigo <=0) {
				throw new FacadeInfoException(
						"Código Deve ser Maior que Zero.");
			}
		// criteriaCodigo.addEqualTo("fkCentroInformacao", facadeContext.getFields().get("fkCentroInformacao"));

		// CentroInformacao centroInformacaoCodigo = (CentroInformacao) QueryBuilder.findObject(CentroInformacao.class, criteriaCodigo,broker);
		CentroInformacao centroInformacaoCodigo = CentroInformacao.findByCodigoCentroInformacao(codigo, fkCentroInformacao);

		if (centroInformacaoCodigo != null) {
			throw new FacadeInfoException(
					"Já existe um Centro de Informacao com esse Código.");
		}
		}catch (java.lang.NumberFormatException e){
			throw new FacadeInfoException(
			"Código Inválido.");

		
		}

	}

}

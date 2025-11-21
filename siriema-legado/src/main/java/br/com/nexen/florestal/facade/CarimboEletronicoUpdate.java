package br.com.nexen.florestal.facade;

import java.util.StringTokenizer;

import br.com.nexen.florestal.model.CarimboEletronico;
import br.com.nexen.florestal.model.DocumentoProducao;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class CarimboEletronicoUpdate extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext

	) throws FacadeInfoException, FacadeException, FacadeWarnException {
		String notaFiscal = "";
		if (facadeContext.getFields().get("notaFiscal") != null) {
			notaFiscal = facadeContext.getFields().get("notaFiscal").toString();

			/**
			 * Formatando e validando nota fiscal, para que não existam notas
			 * formadas apenas por zeros e fazendo com que todas comecem com
			 * pelo menos um zero
			 */
			if (notaFiscal.length() < 10) {
				int dif = 10 - notaFiscal.length();
				for (int i = 0; i < dif; i++) {
					notaFiscal = "0" + notaFiscal;
				}
			}
			StringTokenizer sTNota = new StringTokenizer(notaFiscal, "0");
			if (!sTNota.hasMoreTokens()) {
				throw new FacadeWarnException(
						" O número da nota fiscal não é válido.");
			}
			facadeContext.getFields().put("notaFiscal", notaFiscal);
		}

		// procura o remetente atraves do documento de producao
		CarimboEletronico carimboEletronico = facadeContext.getEntityManager()
				.find(CarimboEletronico.class,
						facadeContext.getRequest().getXOId());

		DocumentoProducao dp = carimboEletronico.getDocumentoProducao();

		CarimboEletronico carimboEletronicoDuplicado = CarimboEletronico.findByNotaFiscalStatusNotaFiscalEntidadeDocumentoProducao(notaFiscal, CarimboEletronico.StatusNotaFiscal.Usada, dp.getPessoa());

		if (carimboEletronicoDuplicado != null) {
			throw new FacadeWarnException(
					"Já existe carimbo eletrônico cadastrado para a nota fiscal: "
							+ notaFiscal);
		}

	}

}

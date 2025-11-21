package br.com.nexen.florestal.facade.insert;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;

import javax.persistence.EntityManager;

import br.com.nexen.florestal.model.Cte;
import br.com.nexen.florestal.model.PagamentoCTE;
import br.com.nexen.florestal.util.CalendarioUtil;
import br.com.nexen.florestal.util.PagamentoTrimestralCTEUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.XContext;

public class FacadeGeraPagamentoTrimestralCTE extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Este método é responsável por gerar um pagamentoCTE para o CTE, caso o
	 * mesmo ainda não tenha sido gerado.
	 */
	public void execute(XFacadeContext facadeContext
			)
			throws FacadeWarnException, FacadeErrorException, FacadeException {

		SimpleDateFormat ftMonth = new SimpleDateFormat("MM");
		SimpleDateFormat ftYear = new SimpleDateFormat("yyyy");
		Integer mes = new Integer(ftMonth.format(new Date()));
		Integer ano = new Integer(ftYear.format(new Date()));
		Integer trimestre = CalendarioUtil.getTrimestreMes(mes - 1);
		
		try {
			EntityManager broker = facadeContext.getEntityManager();
			Iterator<?> iCte = Cte.findAllAprovados(broker);

			while (iCte.hasNext()) {
				Cte cte = (Cte) iCte.next();
				XContext.logger.debug(cte.toString());

//				Pessoa pessoa = cte.getPessoa();

//				XWebServiceIBAMAUtil.atualizaDados(pessoa.getNumeroIdentificacao(), broker);

				XContext.logger
						.debug("EXECUTOU O ATUALIZA DADOS DE XWEBSERVICEIBAMA");

				if (PagamentoTrimestralCTEUtil.pagaTributoTFAE(cte, broker)) {
					PagamentoCTE pagamentoCTE = PagamentoCTE
							.findByCTEAnoTrimestre(cte.getPkCte(), ano,
									trimestre, broker);
					if (pagamentoCTE == null) {
						pagamentoCTE = new PagamentoCTE(cte, ano, trimestre);
						XContext.logger.debug("PAGAMENTOCTE = ["
								+ pagamentoCTE.toString() + "]");
						facadeContext.getEntityManager().persist(pagamentoCTE);
					}
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
			XContext.logger
					.error("Erro ao executar o JOB de geração de pagamento trimestral do CTE");
		}
	}
}

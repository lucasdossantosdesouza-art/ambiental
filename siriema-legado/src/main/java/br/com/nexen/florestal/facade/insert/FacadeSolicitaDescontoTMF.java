package br.com.nexen.florestal.facade.insert;

import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.StringTokenizer;

import br.com.nexen.florestal.model.Caf;
import br.com.nexen.florestal.model.DescontoSolicitadoTMF;
import br.com.nexen.florestal.model.TipoDescontoTMF;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.NumberUtil;
import br.com.nexen.xfweb.util.XContext;

public class FacadeSolicitaDescontoTMF extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext)	throws FacadeWarnException, FacadeErrorException, FacadeInfoException {

		/**
		 * Cria varios registros DescontoSolicitadoTMF a partir dos campos
		 * recebidos: fkCaf: associa ao caf total: string no formato
		 * x1*y1|x2*y2|x3*y3|, onde: - cada | separa registros diferentes a
		 * serem inseridos - cada * separa a pkTipoDescontoTMF (x) e o valor do
		 * desconto (y) Todos os descontos é inserido com o status PENDENTE.
		 */

		Integer anoReferencia = new Integer(facadeContext.getFields().get("anoReferencia").toString());
//		Integer fkCaf = new Integer(facadeContext.getFields().get("fkCaf").toString());
		String listaDescontos = facadeContext.getRequest().getParameter("total").toString();
		Calendar calendario = GregorianCalendar.getInstance();

		if (listaDescontos != null && listaDescontos != "") {

			if (anoReferencia > calendario.get(Calendar.YEAR)) {				
				throw new FacadeInfoException("Não é permitido cadastrar desconto para anos futuros!");			
			} else {				
				StringTokenizer listaValores;				
				StringTokenizer token;				
				Integer fkTipoDescontoTMF = 0;				
				Double valor = 0d;				
				Double valorMaximoPercentual = NumberUtil.convertToDouble(XContext.VariableModule.getVariableByName("VALOR.MAXIMO.DESCONTO.TMF"));					
				listaValores = new StringTokenizer(listaDescontos, "|");								
				while (listaValores.hasMoreTokens()) {						
					token = new StringTokenizer(listaValores.nextToken(), "*");					
					fkTipoDescontoTMF = new Integer(token.nextToken());					
					TipoDescontoTMF tipoDescontoTMF = TipoDescontoTMF.findByPrimaryKey(fkTipoDescontoTMF);					
					if (tipoDescontoTMF != null) {
						valor += tipoDescontoTMF.getPercentual();
						}				
					}

				if (valor > valorMaximoPercentual) {					
					throw new FacadeInfoException("O percentual de descontos solicitados ultrapassou o "									
													+ "percentual máximo ("+valorMaximoPercentual+ "%), o qual você tem direito de solicitar para o ano referência "									
													+ anoReferencia + ".");				
					}			
				}
			}
//		Criteria criteria = new Criteria();				
//		criteria.addEqualTo("fkCaf", fkCaf);				
//		criteria.addEqualTo("anoReferencia", anoReferencia);				
//		Iterator iter = QueryBuilder.findAll(DescontoSolicitadoTMF.class,criteria);				
//		Iterator<DescontoSolicitadoTMF> iter = DescontoSolicitadoTMF.findDescontoSolicitadoTMFByFkCafAndAnoReferencia(fkCaf, anoReferencia);
//		while (iter.hasNext()) {
//			DescontoSolicitadoTMF descontoSolicitadoTMF = (DescontoSolicitadoTMF) iter.next();
//			valor += NumberUtil.convertToDouble(descontoSolicitadoTMF.getTipoDescontoTMF().getPercentual());
//		}								

	}

	public void execute(XFacadeContext facadeContext
			)
			throws FacadeWarnException, FacadeErrorException {

		/**
		 * Cria varios registros DescontoSolicitadoTMF a partir dos campos
		 * recebidos: fkCaf: associa ao caf total: string no formato
		 * x1*y1|x2*y2|x3*y3|, onde: - cada | separa registros diferentes a
		 * serem inseridos - cada * separa a pkTipoDescontoTMF (x) e o valor do
		 * desconto (y) Todos os descontos é inserido com o status PENDENTE.
		 */

		Integer fkCaf = new Integer(facadeContext.getFields().get("fkCaf").toString());
		String listaDescontos = facadeContext.getRequest().getParameter("total").toString();
		Integer anoReferencia = new Integer(facadeContext.getFields().get("anoReferencia")
				.toString());

		if (listaDescontos != null && listaDescontos != "") {

			StringTokenizer token;
			StringTokenizer listaValores;
			Integer fkTipoDescontoTMF;
			Double valor = null;

			listaValores = new StringTokenizer(listaDescontos, "|");

			while (listaValores.hasMoreTokens()) {

				token = new StringTokenizer(listaValores.nextToken(), "*");

				fkTipoDescontoTMF = new Integer(token.nextToken());
				valor = NumberUtil.convertToDouble(token.nextToken().toString());

				DescontoSolicitadoTMF descontoSolicitadoTMF = new DescontoSolicitadoTMF();

				descontoSolicitadoTMF.setCaf(Caf.findByPrimaryKey(fkCaf));
				descontoSolicitadoTMF.setTipoDescontoTMF(TipoDescontoTMF
						.findByPrimaryKey(fkTipoDescontoTMF));
				descontoSolicitadoTMF.setStatus(new Integer(
						DescontoSolicitadoTMF.PENDENTE));
				descontoSolicitadoTMF.setAnoReferencia(anoReferencia);
				descontoSolicitadoTMF.setValor(valor);
				facadeContext.getEntityManager().persist(descontoSolicitadoTMF);
				facadeContext.getEntityManager().flush();
			}
		}
		facadeContext.getRequest().setXDestiny("externo/DescontoSolicitadoTMF/SolicitacaoDone.jsp");
	}

}

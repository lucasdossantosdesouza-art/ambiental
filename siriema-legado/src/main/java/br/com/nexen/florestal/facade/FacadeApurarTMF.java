package br.com.nexen.florestal.facade;



import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.Apuracao;
import br.com.nexen.florestal.model.Caf;
import br.com.nexen.florestal.model.TMF;
import br.com.nexen.florestal.model.Apuracao.StatusPagamento;
import br.com.nexen.florestal.util.DataUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.NumberUtil;

/**
 * Esse facade implementa o caso de uso
 * 
 * @author Ronaldo
 * 
 */
public class FacadeApurarTMF extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final Logger logger = Logger.getLogger(FacadeApurarTMF.class);

	@Override
	public void execute(XFacadeContext facadeContext
			)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {
		SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");

		String dataInicio = facadeContext.getFields().get("dataInicio").toString();

		String dataFim = facadeContext.getFields().get("dataFim").toString();
		
		String dataVencimento = facadeContext.getFields().get("dataVencimento").toString();

		Integer fkCaf = Integer.valueOf(facadeContext.getFields().get("fkCaf").toString());

		Double valorTotalProdutos = NumberUtil.convertToDouble(
				facadeContext.getFields().get("valorTotalProdutos").toString());

		Double valorTotalDesconto = NumberUtil.convertToDouble(
				facadeContext.getFields().get("valorTotalDesconto").toString());

		Double valorDevido = NumberUtil.convertToDouble(
				facadeContext.getFields().get("valorDevido").toString());

		String dataEmissao = format.format(new Date());

		StatusPagamento statusPagamento = StatusPagamento.NAO_PAGO;

		/**
		 * Cria a apuracoa
		 */
		Apuracao apuracao = new Apuracao();
		apuracao.setDataInicio(DataUtil.getData(dataInicio));
		apuracao.setDataFim(DataUtil.getData(dataFim));
		apuracao.setDataVencimento(DataUtil.getData(dataVencimento));
		apuracao.setCaf(Caf.findByPrimaryKey(fkCaf));
		apuracao.setValorTotalProdutos(valorTotalProdutos);
		apuracao.setValorTotalDesconto(valorTotalDesconto);
		apuracao.setValorDevido(valorDevido);
		apuracao.setDataEmissao(DataUtil.getData(dataEmissao));
		apuracao.setStatusPagamento(statusPagamento);
		apuracao.setStatusImpressao(Apuracao.PENDENTE);

		/**
		 * Coloca a apuracao na sessao de usuario para confirmação do usuário.
		 */
		facadeContext.getRequest().getSession().setAttribute("apuracao", apuracao);

		List<TMF> tmfs = new ArrayList<TMF>(50);

		Iterator<TMF> iter;

		try {
			iter = TMF.findPosPagasByPeriodo(format.parse(dataInicio), format.parse(dataFim), fkCaf);
		} catch (ParseException e) {
			logger.error("Ocorreu um problema no parsing das datas",e);
			throw new FacadeErrorException("Ocorreu um problema com as datas de apuração, favor procurar um administrador do sistema.");
		}

		while (iter.hasNext()) {
			TMF tmf = (TMF) iter.next();
			tmfs.add(tmf);
		}
		facadeContext.getRequest().getSession().setAttribute("listatmf", tmfs);

		facadeContext.getRequest().setXDestiny("externo/Apuracao/Confirma.jsp");

	}
}

package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.PessoaProcesso;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.model.Report;
import br.com.nexen.xfweb.util.FacadeUtil;
import br.com.nexen.xfweb.util.ReportUtil;

public class FacadeImprimirEtiqueta extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {

		Integer pkPessoaProcesso = facadeContext.getRequest().getXOId();
		PessoaProcesso pessoaProcesso = PessoaProcesso.findByPrimaryKey(pkPessoaProcesso);
		Processo processo = pessoaProcesso.getProcesso();

		if (processo.getNumero().contains("PRE")) {
			FacadeUtil.sendMessage(facadeContext,"Processo Não Formado! Para Imprimir a Etiqueta do Processo é Necessário Formá-lo Primeiro!");
		} else {
			Report report = Report.findByName("Etiqueta");
			String reportPath = ReportUtil.getReportURLWithoutContext(report);
			reportPath = reportPath + "&pkProcesso_on="+ processo.getPkProcesso();
			facadeContext.getRequest().setXDestiny(reportPath);
		}
	}
}

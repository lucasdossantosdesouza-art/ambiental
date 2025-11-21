package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.PessoaProcesso;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.model.Report;
import br.com.nexen.xfweb.util.ReportUtil;

public class FacadeImprimeRequerimento extends EmptyFacade{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {

		PessoaProcesso pessoaProcesso = PessoaProcesso.findByPrimaryKey(facadeContext.getRequest().getXOId());
		
		Report report = Report.findByName("PréProcesso Ambiental");
		String reportPath = ReportUtil.getReportURLWithoutContext(report);
		
		reportPath = reportPath+"&pkProcesso_on="+pessoaProcesso.getProcesso().getPkProcesso();
		facadeContext.getRequest().setXDestiny(reportPath);

	}
	
	

}

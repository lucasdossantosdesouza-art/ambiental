package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.PessoaProcesso;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.model.Report;
import br.com.nexen.xfweb.util.FacadeUtil;
import br.com.nexen.xfweb.util.ReportUtil;

public class FacadeImprimeCertificadoFormalizado extends EmptyFacade{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {

		PessoaProcesso pessoaProcesso = PessoaProcesso.findByPrimaryKey(facadeContext.getRequest().getXOId());

		if(pessoaProcesso.getProcesso().getDataFormacao()==null){
			FacadeUtil.sendMessage(facadeContext, "Este processo não foi formalizado.");
			return;
		}
		
		Report report = Report.findByName("Certificado Processo Ambiental Formalizado");
		String reportPath = ReportUtil.getReportURLWithoutContext(report);
		
		reportPath = reportPath+"&pkProcesso_on="+pessoaProcesso.getProcesso().getPkProcesso();
		facadeContext.getRequest().setXDestiny(reportPath);

	}
	
	

}

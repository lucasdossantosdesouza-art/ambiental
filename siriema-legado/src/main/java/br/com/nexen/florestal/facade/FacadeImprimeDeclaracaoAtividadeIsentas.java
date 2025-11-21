package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.DeclaracaoAtividadeIsentas;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.model.Report;
import br.com.nexen.xfweb.util.ReportUtil;
import br.com.nexen.xfweb.util.XMessage;

public class FacadeImprimeDeclaracaoAtividadeIsentas extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		DeclaracaoAtividadeIsentas declaracaoAtividadeIsentas = null;
		if (facadeContext.getAttribute("declaracaoAtividadeIsentas") == null) {

			declaracaoAtividadeIsentas = DeclaracaoAtividadeIsentas
					.findByPrimaryKey(facadeContext.getRequest().getXOId());
		} else {
			declaracaoAtividadeIsentas = (DeclaracaoAtividadeIsentas) facadeContext
					.getAttribute("declaracaoAtividadeIsentas");
		}

		Report report = Report
				.findByName("Relatório de Declaração de Atividade Isentas");
		String reportPath = ReportUtil.getReportURLWithoutContext(report);

		reportPath = reportPath + "&pkDeclaracaoAtividadeIsentas_on="
				+ declaracaoAtividadeIsentas.getPkDeclaracaoAtividadeIsentas();

		if (declaracaoAtividadeIsentas.getStatus().intValue() == DeclaracaoAtividadeIsentas.CANCELADO) {
			reportPath = "core/CloseWindow.jsp";
			String msg = "Esta Declaração não pode ser impressa, pois ela foi Cancelada.";
			new XMessage(XMessage.INFO, msg, facadeContext);
		}

		facadeContext.getRequest().setXDestiny(reportPath);

	}

}

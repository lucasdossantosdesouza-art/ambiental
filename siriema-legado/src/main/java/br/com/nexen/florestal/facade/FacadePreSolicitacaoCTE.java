package br.com.nexen.florestal.facade;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import br.com.nexen.florestal.model.Cte;
import br.com.nexen.florestal.model.CteAtividadePotencialmentePoluidora;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaJuridica;
import br.com.nexen.florestal.model.PessoaJuridicaPorte;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.servlet.XRequest;

public class FacadePreSolicitacaoCTE extends EmptyFacade {

/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings("unchecked")
	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		XRequest request = facadeContext.getRequest();
		Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute(
				"FLORESTAL.PESSOA");
		List<PessoaJuridicaPorte> portes = null;
		if (pessoa instanceof PessoaJuridica) {
			portes = PessoaJuridicaPorte
					.findByPessoaJuridica((PessoaJuridica) pessoa);
		}
		List<CteAtividadePotencialmentePoluidora> atividades = new ArrayList<CteAtividadePotencialmentePoluidora>(5);
		Cte cte = Cte.findByPessoa(pessoa.getPkPessoa());
		if (cte != null) {
			// Vai pegar as atividades
			atividades = CteAtividadePotencialmentePoluidora.findByCte(cte);
		} 
		
		if(request.getSession().getAttribute("atividades")!=null){
			atividades.addAll((Collection<CteAtividadePotencialmentePoluidora>)request.getSession().getAttribute("atividades"));
		}
		
		request.getHttpRequest().setAttribute("tipoJuridica", Pessoa.JURIDICA);
		request.getHttpRequest().setAttribute("pessoa", pessoa);
		request.getHttpRequest().setAttribute("atividades", atividades);
		request.getHttpRequest().setAttribute("portes", portes);

		// try{
		// PessoaImpl pessoaWS =
		// XWebServiceIBAMAUtil.conectaPessoaConsultaIBAMA(numeroCpfCnpj, "NC");
		// regularidade =
		// XWebServiceIBAMAUtil.getRegularidadePessoaIBAMA(pessoaWS);
		// atividades =
		// XWebServiceIBAMAUtil.getAtividadesPPPessoaIBAMA(pessoaWS);
		// portes = XWebServiceIBAMAUtil.getPortesPessoaIBAMA(pessoaWS);
		// } catch (Exception e) {
		// response.sendRedirect("ServicoIndisponivel.jsp");
		// }

	}

}

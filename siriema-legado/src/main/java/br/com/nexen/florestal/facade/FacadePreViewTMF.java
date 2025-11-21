package br.com.nexen.florestal.facade;

import java.util.List;

import br.com.nexen.florestal.model.Caf;
import br.com.nexen.florestal.model.DescontoTMF;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.florestal.model.PessoaJuridica;
import br.com.nexen.florestal.model.ProdutoTMF;
import br.com.nexen.florestal.model.TMF;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.servlet.XRequest;

public class FacadePreViewTMF extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {

		XRequest request = facadeContext.getRequest();
		
		TMF tmf = TMF.findByPrimaryKey(request.getXOId());
		Caf cafDestinatario = tmf.getDestinatario();
		Caf cafRemetente = tmf.getRemetente();
		List<ProdutoTMF> iProdutos = ProdutoTMF.findByTMF(tmf.getPkTMF());
		List<DescontoTMF> iDescontos = DescontoTMF.findByTMF(tmf.getPkTMF());
		String destinatario = "";
		String remetente = "";
		if(cafDestinatario.getPessoa().getTipo() == Pessoa.FISICA){
			PessoaFisica pessoaFisica = PessoaFisica.findByPrimaryKey(cafDestinatario.getPessoa().getPkPessoa());
			destinatario = "CPF:"+pessoaFisica.getCpf()+" / "+pessoaFisica.getNome();
		}else{
			PessoaJuridica pessoaJuridica = PessoaJuridica.findByPrimaryKey(cafDestinatario.getPessoa().getPkPessoa());
			destinatario = "CNPJ:"+pessoaJuridica.getCnpj()+" / "+pessoaJuridica.getRazaoSocial();
		}
		if(cafRemetente.getPessoa().getTipo() == Pessoa.FISICA){
			PessoaFisica pessoaFisica = PessoaFisica.findByPrimaryKey(cafRemetente.getPessoa().getPkPessoa());
			remetente = "CPF:"+pessoaFisica.getCpf()+" / "+pessoaFisica.getNome();
		}else{
			PessoaJuridica pessoaJuridica = PessoaJuridica.findByPrimaryKey(cafRemetente.getPessoa().getPkPessoa());
			remetente = "CNPJ:"+pessoaJuridica.getCnpj()+" / "+pessoaJuridica.getRazaoSocial();
		}

		request.getHttpRequest().setAttribute("cafDestinatario", cafDestinatario);
		request.getHttpRequest().setAttribute("cafRemetente", cafRemetente);
		request.getHttpRequest().setAttribute("iProdutos", iProdutos);
		request.getHttpRequest().setAttribute("iDescontos", iDescontos);
		request.getHttpRequest().setAttribute("destinatario", destinatario);
		request.getHttpRequest().setAttribute("remetente", remetente);
		request.getHttpRequest().setAttribute("tmf", tmf);
		
		request.setXDestiny("florestal/TMF/Detalhe.jsp?OId="+facadeContext.getRequest().getXOId()+"&ModId="+facadeContext.getRequest().getXModId());
		
	}

}

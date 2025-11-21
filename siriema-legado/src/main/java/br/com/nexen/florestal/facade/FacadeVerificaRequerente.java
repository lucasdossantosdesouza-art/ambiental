package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.florestal.model.PessoaJuridica;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeVerificaRequerente extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		
		String url = "externo/Processo/";
		
		Integer tipoIdentificacao = Integer.valueOf(facadeContext.getFields().get("tipoRequerente").toString());
		Pessoa pessoa = null;
		switch (tipoIdentificacao.intValue()) {
		case Pessoa.CPF:
			pessoa = PessoaFisica.findByIdentificacao(facadeContext.getFields().get("cpf").toString());
			break;
		case Pessoa.PASSAPORTE:
			pessoa = PessoaFisica.findByIdentificacao(facadeContext.getFields().get("passaporte").toString());
			break;
		case Pessoa.CNPJ:
			pessoa = PessoaJuridica.findByIdentificacao(facadeContext.getFields().get("cnpj").toString());
			break;
		case Pessoa.ID_ESTRANGEIRA:
			String tipoIdentificacaoEstrangeira = facadeContext.getFields().get("tipoIdentificacaoEstrangeira").toString();
			pessoa = PessoaJuridica.findByIdentificacao(
					facadeContext.getFields().get("identificacaoEstrangeira").toString(), "%"+tipoIdentificacaoEstrangeira+"%");
			break;
		
		}
		if (pessoa != null){
			facadeContext.getRequest().getSession().setAttribute("pessoa", pessoa);
			facadeContext.getRequest().setXDestiny(url+"combo-requerente.jsp?frame=iframeRequerente&name=pessoa.nome");
		}
	}
}

package br.com.nexen.florestal.facade;

import java.util.Map;

import br.com.nexen.florestal.facade.insert.FacadeProcessoEtapa1;
import br.com.nexen.florestal.model.Empreendimento;
import br.com.nexen.florestal.model.Papel;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.florestal.model.PessoaJuridica;
import br.com.nexen.florestal.model.PessoaProcesso;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.florestal.model.TipoEmpreendimento;
import br.com.nexen.florestal.model.TipoProcesso;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeProcessoVoltarEtapa1 extends EmptyFacade {
	
 
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void execute(XFacadeContext facadeContext)	throws FacadeInfoException, FacadeErrorException, FacadeException, FacadeWarnException {
		
		Map<String, Object> blocosDetalhamento = facadeContext.getFields();
		facadeContext.getRequest().getSession().setAttribute("blocosDetalhamento", blocosDetalhamento);
		
		//Recupera os objetos necessários para montar a página
		Processo processo = (Processo) facadeContext.getRequest().getSession().getAttribute("processo");
		PessoaProcesso reqProcesso = (PessoaProcesso) facadeContext.getRequest().getSession().getAttribute("reqProcesso");
//		PessoaProcesso usuProcesso = (PessoaProcesso) facadeContext.getRequest().getSession().getAttribute("usuProcesso");
		String[] participantes = (String[]) facadeContext.getRequest().getSession().getAttribute("participantes");
		Empreendimento empreendimento = processo.getEmpreendimento();
		TipoProcesso tipoProcesso = processo.getTipoProcesso();
		TipoEmpreendimento tipoEmpreendimento = empreendimento.getTipoEmpreendimento();
		Papel papel = null;
//		Pessoa pessoa = usuProcesso.getPessoa();

//		String requerenteProcesso =  (String) facadeContext.getRequest().getSession().getAttribute("requerenteProcesso");
		String tipoRequerente = null;
//		if(requerenteProcesso.equals("0")){
			tipoRequerente = (String) facadeContext.getRequest().getSession().getAttribute("tipoRequerente");
			papel = reqProcesso.getPapel();
//			pessoa = usuProcesso.getPessoa();
			Pessoa pessoa = reqProcesso.getPessoa();
			facadeContext.getFields().put("papel.pkPapel", papel.getPkPapel().toString());
			Integer tipoIdentificacao = Integer.valueOf(tipoRequerente);
			PessoaFisica pf = null;
			PessoaJuridica pj = null;
			switch (tipoIdentificacao.intValue()) {
			case Pessoa.CPF:
				pf = PessoaFisica.findByPrimaryKey(pessoa.getPkPessoa());
				facadeContext.getFields().put("cpf", pf.getCpf() +" - "+ pf.getNome());
				break;
			case Pessoa.PASSAPORTE:
				pf = PessoaFisica.findByPrimaryKey(pessoa.getPkPessoa());
				facadeContext.getFields().put("passaporte", pf.getPassaporte() +" - "+ pf.getNome());
				break;
			case Pessoa.CNPJ:
				pj = PessoaJuridica.findByPrimaryKey(pessoa.getPkPessoa());
				facadeContext.getFields().put("cnpj", pj.getCnpj() +" - "+ pj.getRazaoSocial());
				break;
			case Pessoa.ID_ESTRANGEIRA:
				pj = PessoaJuridica.findByPrimaryKey(pessoa.getPkPessoa());
				facadeContext.getFields().put("cnpj", pj.getIdentificacaoEstrangeira() +" - "+ pj.getRazaoSocial());
				break;
			}
		

	
		//Atribui os valores
		facadeContext.getFields().put("pessoa.pkPessoa", pessoa.getPkPessoa().toString());
		facadeContext.getFields().put("tipoEmpreendimento.pkTipoEmpreendimento", tipoEmpreendimento.getPkTipoEmpreendimento().toString());
		facadeContext.getFields().put("tipoProcesso.pkTipoProcesso", tipoProcesso.getPkTipoProcesso().toString());
		facadeContext.getFields().put("empreendimento.PkEmpreendimento", empreendimento.getPkEmpreendimento().toString());
		facadeContext.getFields().put("participantes", participantes);
	//	facadeContext.getFields().put("requerenteProcesso", requerenteProcesso);
		facadeContext.getFields().put("tipoRequerente", tipoRequerente);
		facadeContext.getRequest().getParameterMap().putAll(facadeContext.getFields());
		
		//monta os combos da etapa1
		new FacadeProcessoEtapa1().montaCombosAjax(facadeContext);
		
	}
}


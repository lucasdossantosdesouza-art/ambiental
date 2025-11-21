/**
 * 
 */
package br.com.nexen.florestal.facade;

import java.util.Date;

import br.com.nexen.florestal.model.Boleto;
import br.com.nexen.florestal.model.MovimentoBoleto;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.florestal.util.DataUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.NumberUtil;
import br.com.nexen.xfweb.util.Validator;

/**
 * @author Rayner Correa
 * @since 16/08/2013
 */
public class FacadeDarBaixaBoleto extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/*
	 * (non-Javadoc)
	 * @see br.com.nexen.xfweb.facade.EmptyFacade#beforeExecute(br.com.nexen.xfweb.facade.
	 * XFacadeContext)
	 */
	@Override
	public void beforeExecute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		
		Validator.assertRequired(facadeContext.getRequest().getXOId(),
				"Código de identificação do boleto obrigatório!");
		
		PessoaFisica tecnico = (PessoaFisica) PessoaFisica.findByUser(facadeContext.getRequest().getLoginUser()
				.getPkUser());
		if (tecnico != null) {
			facadeContext.getFields().put("tecnico.pkPessoa", tecnico.getPkPessoa());
			facadeContext.getFields().put("centroInformacao.pkCentroInformacao",
					tecnico.getPropriedadesTecnico().getCentroInformacao().getPkCentroInformacao());
		} else {
			throw new FacadeErrorException(
					"Não foi possível recuperar o usuário desta operação!");
		}
		Boleto boleto = Boleto.findByPrimaryKey(facadeContext.getRequest().getXOId());
		
		// Situação de pago
		facadeContext.getFields().put("situacaoBoleto", 1);
		facadeContext.getFields().put("valorPago", NumberUtil.convertToString(boleto.getValorReal()));
		facadeContext.setAttribute("tecnico", tecnico);
	}

	@Override
	public void afterExecute(XFacadeContext facadeContext)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {
		
		String justificativa = facadeContext.getRequest().getParameter("justificativa");
		String dataCredito =  facadeContext.getRequest().getParameter("dataCredito");
		PessoaFisica t = (PessoaFisica)facadeContext.getAttribute("tecnico");
		Boleto boleto = (Boleto) facadeContext.getAttribute(FacadeUpdate.PERSISTED_MODEL);
		Date hoje  = new Date();
		
		MovimentoBoleto movimento = new MovimentoBoleto();
		movimento.setBoleto(boleto);
		movimento.setPessoa(t);
		movimento.setStatusMovimento(MovimentoBoleto.StatusMovimento.Credito);
		movimento.setSituacaoMovimento(MovimentoBoleto.SituacaoMovimento.Baixado);
		movimento.setValorMovimento(boleto.getValorReal());
		movimento.setDataCadastro(hoje);
		movimento.setDataMovimento(hoje);
		movimento.setDataCredito(DataUtil.getData(dataCredito));
		movimento.setObservacao(justificativa);
		
		facadeContext.getEntityManager().persist(movimento);
	}
	
	
}

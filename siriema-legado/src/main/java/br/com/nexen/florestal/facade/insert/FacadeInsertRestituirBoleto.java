/**
 * 
 */
package br.com.nexen.florestal.facade.insert;

import java.util.Date;

import br.com.nexen.florestal.model.Boleto;
import br.com.nexen.florestal.model.JustificativaBoleto;
import br.com.nexen.florestal.model.MovimentoBoleto;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.NumberUtil;
import br.com.nexen.xfweb.util.Validator;

/**
 * @author Daniel Pires Martins
 * @since 13/12/2010
 */
public class FacadeInsertRestituirBoleto extends EmptyFacade {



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
		Validator.assertRequired(facadeContext.getFields().get("valorMovimento"),
				"O valor da restituição é obrigatório!");
		Validator.assertRequired(facadeContext.getFields().get("observacaoMovimento"),
				"Justificativa da restituição obrigatória!");
		if (facadeContext.getFields().get("observacaoMovimento").toString().length() > 8000) {
			Integer tamSobrando = facadeContext.getFields().get("observacaoMovimento")
					.toString().length() - 8000;
			throw new FacadeErrorException(
					"O campo Observação permite até 8.000 caracteres, diminua "
							+ tamSobrando + " letras!");
		}

		PessoaFisica tecnico = (PessoaFisica) PessoaFisica.findByUser(facadeContext.getRequest().getLoginUser()
				.getPkUser());
		tecnico = facadeContext.getEntityManager().merge(tecnico);
		Validator.assertNotNull(tecnico,
				"Não foi possível recuperar o usuário desta operação!");

		Boleto boleto = Boleto.findByPrimaryKey(facadeContext.getRequest().getXOId());
		boleto = facadeContext.getEntityManager().merge(boleto);
		Validator
				.assertNotNull(boleto, "Boleto não encontrado, contate o administrador!");
		
		facadeContext.setAttribute("boleto", boleto);
		facadeContext.setAttribute("tecnico", tecnico);

	}

	/*
	 * (non-Javadoc)
	 * @see
	 * br.com.nexen.xfweb.facade.EmptyFacade#execute(br.com.nexen.xfweb.facade.XFacadeContext
	 * )
	 */
	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		Boleto boleto = (Boleto)facadeContext.getAttribute("boleto");
		PessoaFisica tecnico = (PessoaFisica)facadeContext.getAttribute("tecnico");
		MovimentoBoleto movimentoBoleto = new MovimentoBoleto();
		movimentoBoleto.setBoleto(boleto);
		movimentoBoleto.setDataCadastro(new Date());
		movimentoBoleto.setPessoa(tecnico);
		movimentoBoleto.setDataMovimento(boleto.getDataEmissao());
		movimentoBoleto
				.setSituacaoMovimento(MovimentoBoleto.SituacaoMovimento.Restituido);
		movimentoBoleto.setStatusMovimento(MovimentoBoleto.StatusMovimento.Debito);
		movimentoBoleto.setValorMovimento(NumberUtil.convertToDouble(facadeContext
				.getFields().get("valorMovimento").toString()));
		String observacao = facadeContext.getFields().get("observacaoMovimento") != null ? facadeContext.getFields().get("observacaoMovimento").toString() : null;
		movimentoBoleto.setObservacao(observacao);
		facadeContext.getEntityManager().persist(movimentoBoleto);

		JustificativaBoleto justificativaBoleto = new JustificativaBoleto();
		justificativaBoleto.setBoleto(boleto);
		justificativaBoleto.setDataCadastro(new Date());
		justificativaBoleto.setObservacao(observacao);
		justificativaBoleto.setPessoa(tecnico);
		facadeContext.getEntityManager().persist(justificativaBoleto);
	}
}

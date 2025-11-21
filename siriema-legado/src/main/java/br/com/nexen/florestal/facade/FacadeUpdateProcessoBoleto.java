/**
 * 
 */
package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.Boleto;
import br.com.nexen.florestal.model.Etapa;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.Validator;

/**
 * @author Daniel Pires Martins
 * @since 06/12/2010
 */
public class FacadeUpdateProcessoBoleto extends FacadeUpdate {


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

		Validator.assertRequired(facadeContext.getFields().get("processo.pkProcesso"),
				"O novo processo a ser vinculado é obrigatório!");
		Boleto boleto = Boleto.findByPrimaryKey(facadeContext.getRequest().getXOId());
		
		if(boleto.getProcesso()!=null){
			boolean naoPodeDesvincular = boleto.getProcesso().getStatusProcesso().equals(Processo.StatusProcesso.Ativo) && boleto.getSituacaoBoleto().equals(Boleto.SituacaoBoleto.PAGO); 
			naoPodeDesvincular = naoPodeDesvincular && (!boleto.getProcesso().getCaminho().getEtapa().getTipo().equals(Etapa.ARQUIVO_INDEFERIDO)); 
			if(naoPodeDesvincular){
				throw new FacadeInfoException("O processo precisa estar cancelado ou indeferido para ser desvinculado de um boleto pago.");
			}
		}
		
		facadeContext.setAttribute("boleto", boleto);
	}

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeWarnException, FacadeInfoException, FacadeErrorException {
		
		Boleto boleto  = (Boleto) facadeContext.getAttribute("boleto");
		
		boleto = facadeContext.getEntityManager().merge(boleto);
		
		Processo novo = Processo.findByPrimaryKey(Integer.valueOf(facadeContext.getFields().get("processo.pkProcesso").toString()));
		novo = facadeContext.getEntityManager().merge(novo);
		boleto.setProcesso(novo);
		if(boleto.getSituacaoBoleto().equals(Boleto.SituacaoBoleto.PAGO)){
			novo.setStatusPagamento(Processo.StatusPagamento.Pago);
		}
		
	}
	
	

}

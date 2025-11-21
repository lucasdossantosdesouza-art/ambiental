package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.ProcessoDocumento;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.FacadeUtil;
import br.com.nexen.xfweb.util.Validator;

import java.util.Date;

/**
 * Classe para gerenciar a exclusão do processo/documento
 * 
 * @author Daniel Pires Martins
 * @since 20/04/2011
 */
public class FacadeDeleteProcessoDocumento extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void beforeExecute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		Validator.assertRequired(facadeContext.getRequest().getXOId(),
				"Código do processo/documento obrigatório!");
	}

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException {
		String model = facadeContext.getRequest().getParameter("XFWEB_MODEL");
		if(!model.equals("")) {
			super.execute(facadeContext);
		}
		Integer OId = facadeContext.getRequest().getXOId();
		ProcessoDocumento processoDocumento = ProcessoDocumento.findByPrimaryKey(OId);
		if(processoDocumento.getArquivo() != null) {
			FacadeUtil.sendMessage(facadeContext, "Não é permitido excluir documento do processo que já tenha um arquivo anexado!");
			return;
		}
		facadeContext.getRequest().getHttpRequest().setAttribute("ModId", facadeContext.getRequest().getXModId());

	}

	@Override
	public void afterExecute(XFacadeContext facadeContext) 	throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {
		String justificativaExclusao = String.valueOf(facadeContext.getRequest().getParameterMap().get("justificativaExclusao_on"));

		if (justificativaExclusao != null && !justificativaExclusao.equalsIgnoreCase("null")) {
			Pessoa pessoaLogada = (Pessoa) facadeContext.getRequest().getSession().getAttribute("FLORESTAL.PESSOA");
			ProcessoDocumento processoDocumento = (ProcessoDocumento) facadeContext.getAttribute(FacadeUpdate.PERSISTED_MODEL);
			processoDocumento.setJustificativaExclusao(justificativaExclusao);
			processoDocumento.setAtivo(false);
			processoDocumento.setDataExclusao(new Date());
			processoDocumento.setResponsalvelExclusao(pessoaLogada);
			facadeContext.getEntityManager().persist(processoDocumento);

			facadeContext.getRequest().getParameterMap().put("justificativaExclusao_on", null);
		}
	}
}

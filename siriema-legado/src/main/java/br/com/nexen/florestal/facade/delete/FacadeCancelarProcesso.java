package br.com.nexen.florestal.facade.delete;

import java.util.List;

import br.com.nexen.florestal.model.Licenca;
import br.com.nexen.florestal.model.PessoaProcesso;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.florestal.model.TipoProcesso;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeCancelarProcesso extends EmptyFacade{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		
		PessoaProcesso pessoaProcesso = PessoaProcesso.findByPrimaryKey(facadeContext.getRequest().getXOId());
		Processo processo = pessoaProcesso.getProcesso();

		if(processo.getTipoProcesso().getEmissaoLicenca().equals(TipoProcesso.EmissaoLicenca.Manual)){
			throw new FacadeInfoException("Somente processo de emissão automática de licença podem ser cancelados dessa forma.");
		}
		
		// faz o merge
		processo = facadeContext.getEntityManager().merge(processo);
		//cancela o processo
		processo.setStatusProcesso(Processo.StatusProcesso.Inativo);
		
		//busca as licencas
		List<Licenca> licencas = Licenca.findAllByProcesso(processo);
		for (Licenca licenca : licencas) {
			//cancela
			licenca.setSituacao(Licenca.Situacao.Cancelada);
			
			//faz o merge
			licenca = facadeContext.getEntityManager().merge(licenca);
		}
	}

}

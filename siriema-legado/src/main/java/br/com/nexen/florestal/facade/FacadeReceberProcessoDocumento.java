package br.com.nexen.florestal.facade;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import br.com.nexen.florestal.model.Documento;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.florestal.model.ProcessoDocumento;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeReceberProcessoDocumento extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


	public void afterExecute(XFacadeContext facadeContext) throws FacadeInfoException, FacadeErrorException, FacadeException, FacadeWarnException {
		ProcessoDocumento processoDocumento = (ProcessoDocumento) facadeContext.getAttribute(FacadeUpdate.PERSISTED_MODEL);

		if(processoDocumento.getArquivo() == null){
			processoDocumento.setStatus(0);
			processoDocumento.setDataRecebimento(null);

		}else{
			processoDocumento.setStatus(1);
			processoDocumento.setDataRecebimento(new Date());
		}

		Pessoa pessoa = (Pessoa) facadeContext.getRequest().getSession().getAttribute("FLORESTAL.PESSOA");
		if (pessoa.isTecnico()) {
			PessoaFisica tecnico = (PessoaFisica) pessoa;
			processoDocumento.setTecnico(tecnico);
		}
		processoDocumento = facadeContext.getEntityManager().merge(processoDocumento);
		facadeContext.getEntityManager().persist(processoDocumento);

	}

}

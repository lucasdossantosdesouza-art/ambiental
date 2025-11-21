/**
 * 
 */
package br.com.nexen.florestal.facade.insert;

import br.com.nexen.florestal.model.Documento;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.florestal.model.ProcessoDocumento;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeInsert;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.Validator;

import java.util.Date;

/**
 * Classe para inclusão do Processo/Documento
 * 
 * @author Daniel Pires Martins
 * @since 20/04/2011
 */
public class FacadeInsertProcessoDocumento extends FacadeInsert {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void beforeExecute(XFacadeContext facadeContext) throws FacadeException{
		Validator.assertRequired(facadeContext.getFields().get("processo.pkProcesso"),
				"Processo obrigatório!");
		Validator.assertRequired(facadeContext.getFields().get("documento.pkDocumento"),
				"Documento obrigatório!");


		if (facadeContext.getFields().get("status").equals("1")){
            Validator.assertRequired(facadeContext.getFields().get("arquivo"),
                    "Arquivo obrigatório!");
        }

		PessoaFisica tecnico = (PessoaFisica) PessoaFisica.findByUser(facadeContext.getRequest().getLoginUser().getPkUser());
		if (tecnico != null) {
			facadeContext.getFields().put("tecnico.pkPessoa", tecnico.getPkPessoa());
		} else {
			throw new FacadeErrorException("Não foi possível recuperar o técnico desta operação!");
		}
	}

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException{
		PessoaFisica tecnico = (PessoaFisica) PessoaFisica.findByUser(facadeContext.getRequest().getLoginUser().getPkUser());
		ProcessoDocumento processoDocumento = new ProcessoDocumento();
		processoDocumento.setDocumento(Documento.findByPrimaryKey(
				Integer.valueOf(facadeContext.getFields().get("documento.pkDocumento").toString())));
		processoDocumento.setProcesso(Processo.findByPrimaryKey(
				Integer.valueOf(facadeContext.getFields().get("processo.pkProcesso").toString())));
		processoDocumento.setStatus(Integer.valueOf((String) facadeContext.getFields().get("status")));
		processoDocumento.setDataCriacao(new Date());
		processoDocumento.setTecnico(tecnico);
		if (facadeContext.getFields().get("status").equals("0")){
			processoDocumento.setDataRecebimento(null);
			processoDocumento.setArquivo(null);
		}else{
			processoDocumento.setDataRecebimento(new Date());
			processoDocumento.setArquivo(facadeContext.getFields().get("arquivo").toString());
			processoDocumento.setDataCriacao(new Date());
		}

		facadeContext.getEntityManager().persist(processoDocumento);

	}
}

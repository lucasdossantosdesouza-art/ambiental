/**
 * 
 */
package br.com.nexen.florestal.facade.insert;

import br.com.nexen.florestal.bo.LicencaBO;
import br.com.nexen.florestal.model.Licenca;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeInsert;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.Validator;

/**
 * Classe para inclusão da licença
 * 
 * @author Daniel Pires Martins
 * @since 17/03/2011
 */
public class FacadeInsertLicenca extends FacadeInsert {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void beforeExecute(XFacadeContext facadeContext) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		LicencaBO licencaBO = new LicencaBO(facadeContext);

		Validator.assertRequired(facadeContext.getFields().get("processo.pkProcesso"), "Processo obrigatório.");

		// Recuperar as informações do processo
		Processo processo = Processo.findByPrimaryKey(Integer.valueOf(facadeContext.getFields().get("processo.pkProcesso").toString()));

		Validator.assertNotNull(processo, "Processo não encontrado.");

		// faz as validacoes para insercao da licenca
		licencaBO.validaInsercaoLicenca(processo);

		facadeContext.setAttribute("processo", processo);
		facadeContext.setAttribute("licencaBO", licencaBO);

	}

	public void execute(XFacadeContext facadeContext) throws FacadeErrorException {
		LicencaBO licencaBO = (LicencaBO) facadeContext.getAttribute("licencaBO");
		Processo processo = (Processo) facadeContext.getAttribute("processo");

		Licenca licenca = licencaBO.criarLicencaManual(processo);
		facadeContext.setAttribute("licenca", licenca);
	}

}

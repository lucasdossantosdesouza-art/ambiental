/**
 * 
 */
package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.CondicionanteEspecifica;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.model.Module;
import br.com.nexen.xfweb.util.SecurityUtil;
import br.com.nexen.xfweb.util.Validator;

/**
 * Classe de alteração da condicionante específica
 * 
 * @author Daniel Pires Martins
 * @since 14/03/2011
 */
public class FacadeUpdateCondicionanteEspecifica extends EmptyFacade {

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void beforeExecute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		
		Pessoa pessoa = (Pessoa) facadeContext.getRequest().getSession()
				.getAttribute("FLORESTAL.PESSOA");

		Validator.assertRequired(facadeContext.getFields().get("numero"), "Número obrigatório.");
		Validator.assertRequired(facadeContext.getFields().get("texto"), "Texto obrigatório.");
		Validator.assertRequired(facadeContext.getFields().get("titulo"), "Título obrigátorio!");

		CondicionanteEspecifica condicionanteEspecifica = CondicionanteEspecifica.findByPrimaryKey(facadeContext
				.getRequest().getXOId());

		// 1. Verificar se já existe uma condicionante com o mesmo número
		Integer pkProcesso;
		Integer pkLicenca ;
		if (null==condicionanteEspecifica.getProcesso()){
			pkProcesso = null;}
			else{
				pkProcesso=condicionanteEspecifica.getProcesso().getPkProcesso();
			}
		
		if (null==condicionanteEspecifica.getLicenca()){
			pkLicenca = null;}
		else{
			pkLicenca = condicionanteEspecifica.getLicenca().getPkLicenca();
		}
	
		if (this.isDuplicated(Integer.valueOf(facadeContext.getFields().get("numero").toString()),
				facadeContext.getRequest().getXOId(),pkProcesso,pkLicenca)){
			throw new FacadeWarnException("Condicionante já cadastrada, tente com outro número.");
		}
		
		if (pessoa != null) {
			// 2. Verificar se o técnico que está alterando a condicionante é o
			// mesmo que a cadastrou
			if (!this.isOwner(pessoa.getPkPessoa(), condicionanteEspecifica)) {
				// 3. Caso não seja, o sistema deve verificar se o técnico possui
				// permissão para alterar condicionantes de outros técnicos
				Module module = Module.findByPrimaryKey(facadeContext.getRequest().getXModId());
				if (!SecurityUtil.isRevisor(facadeContext, module)) {
					throw new FacadeWarnException("Usuário sem permissão de alteração.");
				}
			}
		} else {
			throw new FacadeWarnException("Usuário sem permissão.");
		}
		facadeContext.setAttribute("condicionanteEspecifica", condicionanteEspecifica);
	}

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException, FacadeErrorException,
			FacadeWarnException, FacadeInfoException {

		Pessoa pessoa = (Pessoa) facadeContext.getRequest().getSession().getAttribute("FLORESTAL.PESSOA");
		CondicionanteEspecifica condicionanteEspecifica = (CondicionanteEspecifica) facadeContext.getAttribute("condicionanteEspecifica");
		if(pessoa.isTecnico()){
			PessoaFisica tecnico = (PessoaFisica)pessoa;
			condicionanteEspecifica.setTecnico(tecnico);
		}
		condicionanteEspecifica.setNumero(Integer.valueOf(facadeContext.getFields().get("numero").toString()));
		condicionanteEspecifica.setTexto(facadeContext.getFields().get("texto").toString());
		condicionanteEspecifica.setTitulo(facadeContext.getFields().get("titulo").toString());

		facadeContext.getEntityManager().merge(condicionanteEspecifica);
		facadeContext.getRequest().setXDestiny(
				"/florestal/CondicionanteEspecifica/Edit.jsp?saved=ok");
	}

	/**
	 * Método para verificar se o registro está sendo duplicado
	 * 
	 * @param numero
	 * @param pkCondicionanteEspecifica
	 * @param pkProcesso
	 * @param pkLicenca
	 * @return boolean
	 */
	private boolean isDuplicated(Integer numero, Integer pkCondicionanteEspecifica, Integer pkProcesso, Integer pkLicenca) {
		CondicionanteEspecifica condicionanteEspecifica;
		if (pkLicenca==null){
			condicionanteEspecifica = CondicionanteEspecifica.findByNumeroAndProcessoUpdate(numero, pkCondicionanteEspecifica, pkProcesso);
		}else{
			condicionanteEspecifica = CondicionanteEspecifica.findByNumeroAndLicencaUpdate(numero, pkCondicionanteEspecifica, pkLicenca);
		}
		if (condicionanteEspecifica == null) {
			return false;
		}
		return true;
	}

	/**
	 * Método para verificar se o usuário de alteração eh o mesmo de inclusão.
	 * 
	 * @param pkPessoa
	 * @return boolean
	 */
	private boolean isOwner(Integer pkPessoa, CondicionanteEspecifica condicionanteEspecifica) {
		if (condicionanteEspecifica != null && pkPessoa > 0) {
			return condicionanteEspecifica.getTecnico().getPkPessoa().equals(pkPessoa);
		}
		return false;
	}
}

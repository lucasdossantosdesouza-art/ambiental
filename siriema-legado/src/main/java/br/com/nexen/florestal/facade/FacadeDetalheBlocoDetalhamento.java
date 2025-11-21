package br.com.nexen.florestal.facade;

import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.beanutils.MethodUtils;
import org.apache.log4j.Level;

import br.com.nexen.florestal.model.BlocoDetalhamento;
import br.com.nexen.florestal.model.Empreendimento;
import br.com.nexen.florestal.model.PessoaProcesso;
import br.com.nexen.florestal.model.TipoEmpreendimento;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.servlet.XRequest;
import br.com.nexen.xfweb.util.XContext;

/**
 * @author Daniel Pires Martins
 * @since 05/05/2010
 * 
 * Funcionamento desta classe
 * O módulo de detalhamento do processo necessita que o sistema carregue objetos 
 * dinamicamente.
 * Estes objetos serão cadastrados no banco de dados, e quando um usuário solicitar 
 * os detalhes do processo, 
 * a rotina irá consultar todos os objetos e montará uma Aba (Detalhes do Processo) 
 * com os objetos carregados do banco de dados.
 * A rotina carregará todos os objetos para cada arquivo de detalhe exibido, porém 
 * cada arquivo jsp 
 * recuperará apenas os objetos que forem necessários de dentro do request.
 */
public class FacadeDetalheBlocoDetalhamento extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see br.com.nexen.xfweb.facade.EmptyFacade#execute(br.com.nexen.xfweb.facade.XFacadeContext)
	 */
	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		
		Map<String, Object> listaObjetos = new HashMap<String, Object>();
		
		Integer pkProcesso = Integer.valueOf(facadeContext.getRequest().getParameter("OId"));
		
		PessoaProcesso pessoaProcesso = PessoaProcesso.findByPrimaryKey(pkProcesso);
		if(pessoaProcesso != null) {
			Empreendimento empreendimento = pessoaProcesso.getProcesso().getEmpreendimento();
			
			TipoEmpreendimento tipoEmpreendimento = empreendimento.getTipoEmpreendimento();
			List<BlocoDetalhamento> blocos = BlocoDetalhamento.findAllPorTipoEmpreendimento(tipoEmpreendimento.getPkTipoEmpreendimento());
			for (BlocoDetalhamento blocoDetalhamento : blocos) {
				String className = XContext.getXContext().lookupModelClass(blocoDetalhamento.getModel());
				try {
					Class<?> cls = Class.forName(className);
					Object bean = MethodUtils.invokeExactStaticMethod(cls, "findByPkProcesso", pessoaProcesso.getProcesso().getPkProcesso());
					listaObjetos.put(blocoDetalhamento.getModel(), bean);
				} catch (IllegalArgumentException e) {
					XContext.logger.log(Level.ERROR, "Erro ao passar parâmentro para receuprar informações, contate o administrador! " + e.getMessage());
				} catch (SecurityException e) {
					XContext.logger.log(Level.ERROR, "Erro de segurança, contate o administrador! " + e.getMessage());
				} catch (ClassNotFoundException e) {
					XContext.logger.log(Level.ERROR, "Erro, classe não encontrada, contate o administrador! " + e.getMessage());
				} catch (IllegalAccessException e) {
					XContext.logger.log(Level.ERROR, "Erro ao acessar método, contate o administrador! " + e.getMessage());
				} catch (InvocationTargetException e) {
					XContext.logger.log(Level.ERROR, "Erro ao invocar método, contate o administrador! " + e.getMessage());
				} catch (NoSuchMethodException e) {
					XContext.logger.log(Level.ERROR, "Erro, método não encontrado, contate o administrador! " + e.getMessage());
				} 
			}
		}
		
		facadeContext.getRequest().getHttpRequest().setAttribute("detalhe", listaObjetos);
		facadeContext.getRequest().setRedirectType(XRequest.REDIRECT);
	}
}

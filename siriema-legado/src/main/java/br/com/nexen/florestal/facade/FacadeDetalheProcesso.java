/**
 * 
 */
package br.com.nexen.florestal.facade;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import br.com.nexen.florestal.model.*;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.util.XMessage;
import org.apache.commons.collections.CollectionUtils;
import org.apache.log4j.Logger;

import br.com.nexen.florestal.bo.ProcessoBO;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;

/**
 * @author Daniel Pires Martins
 * @since 04/02/2010
 */
public class FacadeDetalheProcesso extends EmptyFacade {

	 /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@SuppressWarnings("unused")
	private static final Logger logger = Logger.getLogger(FacadeDetalheProcesso.class);
	private static final String urlSISLA = "http://sisla.imasul.ms.gov.br/sisla/ferramentas_sisla/webservices/visualiza_empreendimento.php?token=";


	/*
	 * (non-Javadoc)
	 * @see
	 * br.com.nexen.xfweb.facade.EmptyFacade#execute(br.com.nexen.xfweb.facade
	 * .XFacadeContext)
	 */
	@Override
	public void execute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		PessoaProcesso pessoaProcesso = null;
		List<BlocoDetalhamento> blocos = null;
		Map<String, Object> listaObjetos = new HashMap<String, Object>();
		ProcessoBO processoBO = new ProcessoBO( facadeContext );

		Integer oId = facadeContext.getRequest().getXOId();
		if ( oId != null && oId > 0 ) {
			pessoaProcesso = PessoaProcesso.findByPrimaryKey( oId );
			if ( pessoaProcesso != null ) {
				Processo processo = pessoaProcesso.getProcesso();
				Empreendimento empreendimento = processo.getEmpreendimento();
				TipoEmpreendimento tipoEmpreendimento = empreendimento.getTipoEmpreendimento();
				Pessoa pessoa = (Pessoa) facadeContext.getRequest().getSession().getAttribute( "FLORESTAL.PESSOA" );

//				**Esse trecho de código foi comentado pois essa mensageme estava soprepondo todas as outras mensagens de validação do processo, causando problemas em diversos processos. **
// 				**Verificar para mudar onde ela é exibida. **
//				if(tipoEmpreendimento.getImpedeProcesso()!= null && tipoEmpreendimento.getImpedeProcesso()
//						&& (processo.getCaminho().getTecnico() != null && processo.getCaminho().getTecnico().getPkPessoa().equals( pessoa.getPkPessoa() ))
//						&& (processo.getCaminho().getEtapa() != null && processo.getCaminho().getEtapa().getNome().equals( "Análise Técnica" ))){
//					String msg = "Para verificar a sobreposição do empreendimento com APP e Reservas Legal, acesse "
//							+ "a tela de Detalhes do empreendimento e clique em Reprocessar Sobreposições.";
//					new XMessage(XMessage.INFO, msg, facadeContext);
//				}

				blocos = BlocoDetalhamento.findPorTipoEmpreendimentoTipoProcesso( processo.getTipoProcesso(), tipoEmpreendimento );
				for ( BlocoDetalhamento blocoDetalhamento : blocos ) {

					/*
					 * (non-Javadoc) 
					 * Carrega os dados basicos do bloco de detalhamento
					 */
					Object detalhe = processoBO.carregaBlocoDetalhamento( blocoDetalhamento, processo, listaObjetos );

					if ( detalhe != null ) {
						/*
						 * (non-Javadoc)
						 * Disponibiliza o objeto recem carregado do bloco de detalhe para
						 * seu facade utilizar.
						 */
						facadeContext.setAttribute( ProcessoBO.PERSISTED_MODEL, detalhe );
					}

					/*
					 * (non-Javadoc)
					 * Chamada os facades especificos de cada bloco para carregar demais
					 * informacoes necessesarias
					 */
					processoBO.chamaFacadeLoad( blocoDetalhamento );
				}
			}
		}
		
		facadeContext.getRequest().getHttpRequest().setAttribute( "blocos", blocos );
		facadeContext.getRequest().getHttpRequest().setAttribute( "processo", pessoaProcesso );
		facadeContext.getRequest().getHttpRequest().setAttribute( "detalhe", listaObjetos );
		facadeContext.getRequest().getHttpRequest().setAttribute( "urlSISLA", urlSISLA );

		facadeContext.getRequest().getHttpRequest().setAttribute( "temPendenciaAberta",
			PendenciaProcesso.temPendencia(pessoaProcesso.getProcesso().getPkProcesso(), 0));

		// Adiciona o ModId no endereco do redirect
		facadeContext.getRequest().setXDestiny( facadeContext.getRequest().getXDestiny() + "?ModId="
				+ facadeContext.getRequest().getXModId() );

		carregaDocumentos(facadeContext, pessoaProcesso);

	}

	private void carregaDocumentos(XFacadeContext facadeContext, PessoaProcesso pessoaProcesso) {
		List<ProcessoDocumento> processoDocumentos = ProcessoDocumento.findAllByProcesso(pessoaProcesso.getProcesso());
		Map<String, ProcessoDocumento> map = new Hashtable<String, ProcessoDocumento>();
		if(CollectionUtils.isNotEmpty(processoDocumentos)) {
			for (ProcessoDocumento processoDocumento : processoDocumentos) {

				processoDocumento.setDocObrigatorio(validaObrigatoriedade(processoDocumento));

				map.put(processoDocumento.getKeyDocumentoParticipante(), processoDocumento);
			}
		}
		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);
		session.put("documentos", map);
	}

	private boolean validaObrigatoriedade(ProcessoDocumento processoDocumento){
		if(processoDocumento.getProcesso()!=null && processoDocumento.getProcesso().getTipoProcesso()!=null){

			Integer fkTipoProcesso = processoDocumento.getProcesso().getTipoProcesso().getPkTipoProcesso();

			if(processoDocumento.getProcesso().getEmpreendimento()!=null){
				Integer fkTipoEmpreendimento = processoDocumento.getProcesso().getEmpreendimento().getTipoEmpreendimento().getPkTipoEmpreendimento();
				TipoProcessoTipoEmpreendimentoDocumento tipoProcessoTipoEmpreendimentoDocumento = TipoProcessoTipoEmpreendimentoDocumento.
						findByTipoProcessoTipoEmpreendimentobyDocumento(fkTipoProcesso, fkTipoEmpreendimento, processoDocumento.getDocumento().getPkDocumento());
				if(tipoProcessoTipoEmpreendimentoDocumento!=null){
					return tipoProcessoTipoEmpreendimentoDocumento.isDocObrigatorio();
				}
			}

			if(processoDocumento.getDocumento()!=null && processoDocumento.getDocumento().getPkDocumento()!=null){
				TipoProcessoDocumento tipoProcessoDocumento = TipoProcessoDocumento.findTipoProcessoDocumentoByTipoProcessoAndDocumento(fkTipoProcesso, processoDocumento.getDocumento().getPkDocumento());
				return tipoProcessoDocumento != null ? tipoProcessoDocumento.isDocObrigatorio() : false;
			}

		}
		return true;

	}
	
}

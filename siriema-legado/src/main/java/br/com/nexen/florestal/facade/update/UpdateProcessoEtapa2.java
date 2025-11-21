package br.com.nexen.florestal.facade.update;

import java.util.*;

import br.com.nexen.florestal.bo.ProcessoBO;
import br.com.nexen.florestal.facade.insert.FacadeProcessoEtapa1;
import br.com.nexen.florestal.model.*;
import br.com.nexen.florestal.util.BeanUtil;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.XFacadeContext;
import org.apache.commons.collections.CollectionUtils;

public class UpdateProcessoEtapa2 extends FacadeProcessoEtapa1 {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	// private static final Logger logger = Logger
	// .getLogger(UpdateProcessoEtapa2.class);
	@Override
	public void beforeExecute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		Processo processo = (Processo) facadeContext.getRequest().getSession().getAttribute( "processo" );

		// Tipo Empreendimento
		Integer pkTipoEmpreendimento =
				Integer.valueOf( (String) facadeContext.getFields().get( "tipoEmpreendimento.pkTipoEmpreendimento" ) );

		// Tipo Processo
		Integer pkTipoProcesso =
				Integer.valueOf( facadeContext.getFields().get( "tipoProcesso.pkTipoProcesso" ).toString() );

		boolean mudouBlocoDetalhamento =
				( !processo.getTipoProcesso().getPkTipoProcesso().equals( pkTipoProcesso ) )
						|| ( !processo.getEmpreendimento().getTipoEmpreendimento().getPkTipoEmpreendimento().equals( pkTipoEmpreendimento ) );
		if ( mudouBlocoDetalhamento ) {
			SessionCollectionUtil session = new SessionCollectionUtil( facadeContext );
			List<BlocoDetalhamento> blocos =
					BlocoDetalhamento.findPorTipoEmpreendimentoTipoProcesso( processo.getTipoProcesso(), processo.getEmpreendimento().getTipoEmpreendimento() );
			session.put( "blocosAntigos", blocos );
		}

		Pessoa pessoa =
				Pessoa.findPessoaByPrimaryKey( Integer.valueOf( facadeContext.getFields().get( "pessoa.pkPessoa" ).toString() ) );
		SessionCollectionUtil session = new SessionCollectionUtil( facadeContext );
		session.put( "pessoa", pessoa );

		facadeContext.getRequest().getHttpRequest().setAttribute( "ModId", facadeContext.getRequest().getXModId() );

		super.execute( facadeContext );

		handleInformativo( facadeContext, processo );
		// navega para o informativo e montar os
		// documentos na memoria

        facadeContext.getRequest().getHttpRequest()
                .setAttribute("ModId", facadeContext.getRequest().getXModId());

	}

	private void handleInformativo( XFacadeContext facadeContext, Processo processo ) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		// pega os documentos da sessao
		Map<String, ProcessoDocumento> processoDocumentos = getProcessoDocumentos( facadeContext );

		atualizaProcessosDocumentos(facadeContext, processoDocumentos, processo);

		SessionCollectionUtil session = new SessionCollectionUtil( facadeContext );

		session.put( "documentos", processoDocumentos );
	}


	private void atualizaProcessosDocumentos(XFacadeContext facadeContext, Map<String, ProcessoDocumento> processoDocumentos, Processo processo) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {

		final List<PessoaProcesso> pessoasProcessosTela = montaListaParticipante(facadeContext, processo, new ArrayList<String>());
		final List<PessoaProcesso> pessoasDoProcessoDB = PessoaProcesso.findPessoaProcessoByProcesso(processo);

		// Pega os documentos do tipo  de processo
		List<Documento> documentos = getDocumentosFromTipoProcessoParaPessoaGRF(processo, Pessoa.FISICA);
		documentos.addAll(getDocumentosFromTipoProcessoParaPessoaGRF(processo, Pessoa.JURIDICA));

		removeProcessosDocumentosQuandoParticipanteForRemovido(processoDocumentos, pessoasProcessosTela, pessoasDoProcessoDB);
		criaDocumentosTipoProcessoParaPessoaGRF(facadeContext, processoDocumentos, processo, pessoasProcessosTela, documentos);
	}

	private void removeProcessosDocumentosQuandoParticipanteForRemovido(Map<String, ProcessoDocumento> processoDocumentos, List<PessoaProcesso> pessoasProcessosTela, List<PessoaProcesso> pessoasDoProcessoDB) {
		List<Integer> pkPessoasProcessosTela = new ArrayList<Integer>();

		for(PessoaProcesso pessoaProcessoTela : pessoasProcessosTela){
			if(pessoaProcessoTela.getPkPessoaProcesso()!=null) {
				pkPessoasProcessosTela.add(pessoaProcessoTela.getPkPessoaProcesso());
			}
		}

		if(CollectionUtils.isNotEmpty(pessoasDoProcessoDB)) {
			for (PessoaProcesso pessoaProcessoDB : pessoasDoProcessoDB) {
				if (pessoaProcessoDB.getPkPessoaProcesso() != null && !pkPessoasProcessosTela.contains(pessoaProcessoDB.getPkPessoaProcesso())
						&& !pessoaProcessoDB.getProcesso().getPessoa().getPkPessoa().equals(pessoaProcessoDB.getPessoa().getPkPessoa())) {
					removeProcessosDocumentosQuandoParticipanteForRemovido(processoDocumentos, pessoaProcessoDB);
				}
			}
		}
	}

	private void removeProcessosDocumentosQuandoParticipanteForRemovido(Map<String,ProcessoDocumento> processoDocumentos, PessoaProcesso pessoaProcessoDB) {
		for(Iterator<Map.Entry<String, ProcessoDocumento>> iteratorProcessoDocumentoARemover = processoDocumentos.entrySet().iterator(); iteratorProcessoDocumentoARemover.hasNext(); ) {
			Map.Entry<String, ProcessoDocumento> processoDocumento = iteratorProcessoDocumentoARemover.next();

			if(processoDocumento.getValue().getPessoaGRF() != null && processoDocumento.getValue().getPessoaGRF().getPkPessoa().equals(pessoaProcessoDB.getPessoa().getPkPessoa())){
				iteratorProcessoDocumentoARemover.remove();
			}
		}
	}

	private void criaDocumentosTipoProcessoParaPessoaGRF(XFacadeContext facadeContext,Map<String, ProcessoDocumento> processoDocumentos, Processo processo, List<PessoaProcesso> pessoasProcessos, List<Documento> documentos) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		final Pessoa pessoaLogada = (Pessoa) facadeContext.getRequest().getSession().getAttribute("FLORESTAL.PESSOA");
		boolean usuarioLogadoEstaAdicionadoAoProcesso = pessoaLogada.getPkPessoa().equals(processo.getPessoa().getPkPessoa());

		for (PessoaProcesso participanteProcesso : pessoasProcessos) {
			if(participanteProcesso.getPkPessoaProcesso()==null) {
				for ( Iterator<Documento> iterator = documentos.iterator(); iterator.hasNext(); ) {
					Documento documento = iterator.next();
					if((participanteProcesso.getPessoa().getTipo() == Pessoa.FISICA && documento.getRequeridoPF() == 1) ||
							(participanteProcesso.getPessoa().getTipo() == Pessoa.JURIDICA && documento.getRequeridoPJ() == 1)) {
						adicionaDocumentoPessoaGRFByDocumento(processoDocumentos, processo, documento, participanteProcesso.getPessoa());
						if (!usuarioLogadoEstaAdicionadoAoProcesso && pessoaLogada.getPkPessoa().equals(participanteProcesso.getPessoa().getPkPessoa())) {
							usuarioLogadoEstaAdicionadoAoProcesso = true;
						}
					}
				}
			}
		}

		if(!usuarioLogadoEstaAdicionadoAoProcesso){
			adicionaDocumentosPessoaGRFParaUsuarioLogadoTornandoProcurador(processoDocumentos, processo, documentos, pessoaLogada);
		}

	}

	private void adicionaDocumentosPessoaGRFParaUsuarioLogadoTornandoProcurador(Map<String,ProcessoDocumento> processoDocumentos, Processo processo, List<Documento> documentos, Pessoa pessoaLogada) {
		for ( Iterator<Documento> iterator = documentos.iterator(); iterator.hasNext(); ) {
			Documento documento = iterator.next();
			if((pessoaLogada.getTipo() == Pessoa.FISICA && documento.getRequeridoPF() == 1) ||
							(pessoaLogada.getTipo() == Pessoa.JURIDICA && documento.getRequeridoPJ() == 1)){
				adicionaDocumentoPessoaGRFByDocumento(processoDocumentos, processo, documento, pessoaLogada);
			}
		}
	}

	private void adicionaDocumentoPessoaGRFByDocumento(Map<String,ProcessoDocumento> processoDocumentos, Processo processo, Documento documento, Pessoa pessoa) {
		ProcessoDocumento pd = new ProcessoDocumento();
		Date today = new Date();
		pd.setDocumento( documento );
		pd.setProcesso( processo );
		pd.setDocObrigatorio(true);
		pd.setPessoaGRF(pessoa);
		pd.setDataCriacao(today);

		processoDocumentos.put( pd.getKeyDocumentoParticipante(), pd );
	}



	private List<PessoaProcesso> montaListaParticipante(
			XFacadeContext facadeContext, Processo processo,
			List<String> participantesProcesso) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);

		// Participantes do processo
		String[] participantes = (String[]) session.get("participantes");
		List<PessoaProcesso> pessoas = new ArrayList<PessoaProcesso>();

		if (participantes != null) {
			for (int i = 0; i < participantes.length; i++) {
				String[] values = participantes[i].split("#");
				Integer pkParticipante = Integer.valueOf(values[0]);
				Integer pkPapel = Integer.valueOf(values[1]);
				Pessoa participante = Pessoa.findPessoaByPrimaryKey(Integer.valueOf(pkParticipante));
				Papel papel = Papel.findByPrimaryKey(pkPapel);

				PessoaProcesso participanteProcesso = BeanUtil.firstNonNull(PessoaProcesso.findByPessoaProcesso(participante, processo), new PessoaProcesso(processo,participante,papel));
				participantesProcesso.add(participante.getNumeroIdentificacao() + " - " + participanteProcesso.getPapel().getNome());
				pessoas.add(participanteProcesso);
			}
		}
		return pessoas;
	}

	private List<Documento> getDocumentosFromTipoProcessoParaPessoaGRF(Processo processo, Integer tipoRequerente ){
		if(tipoRequerente == 0){
			return TipoProcessoDocumento.findByTipoProcessoPessoaFisicaGRF(processo.getTipoProcesso().getPkTipoProcesso());
		} else {
			return TipoProcessoDocumento.findByTipoProcessoPessoJuridicaGRF(processo.getTipoProcesso().getPkTipoProcesso());
		}
	}

	private Map<String, ProcessoDocumento> getProcessoDocumentos( XFacadeContext facadeContext ) {
		SessionCollectionUtil session = new SessionCollectionUtil( facadeContext );
		Map<String, ProcessoDocumento> processoDocumentos =
				(Map<String, ProcessoDocumento>) session.get( "documentos" );
		if ( processoDocumentos == null ) {
			processoDocumentos = new Hashtable<String, ProcessoDocumento>();
			session.put( "documentos", processoDocumentos );
		}
		return processoDocumentos;
	}

	@Override
	public void afterExecute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		SessionCollectionUtil session = new SessionCollectionUtil( facadeContext );

		Map<String, Object> listaObjetos = new HashMap<String, Object>();

		/**
		 * Pega o processo da sessao
		 */
		Processo processo = (Processo) session.get( "processo" );

		ProcessoBO processoBO = new ProcessoBO( facadeContext );

		/**
		 * Pega os blocos de detalhe desse processo
		 */
		List<BlocoDetalhamento> blocos =
				BlocoDetalhamento.findPorTipoEmpreendimentoTipoProcesso( processo.getTipoProcesso(), processo.getEmpreendimento().getTipoEmpreendimento() );

		/**
		 * Executa os facades de load do bloco de detalhamento
		 */
		for ( BlocoDetalhamento blocoDetalhamento : blocos ) {
			/**
			 * Carrega os dados basicos do bloco de detalhamento
			 */
			Object detalhe = processoBO.carregaBlocoDetalhamento( blocoDetalhamento, processo, listaObjetos );

			/**
			 * Disponibiliza o objeto recem carregado do bloco de detalhe para
			 * seu facade utilizar.
			 */
			facadeContext.setAttribute( ProcessoBO.PERSISTED_MODEL, detalhe );

			/**
			 * Chamada os facades especificos de cada bloco para carregar demais
			 * informacoes necessesarias
			 */
			processoBO.chamaFacadeLoad( blocoDetalhamento );
		}
		facadeContext.getRequest().getHttpRequest().setAttribute( "detalhe", listaObjetos );

	}
	

}

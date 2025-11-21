package br.com.nexen.florestal.facade.insert;

import br.com.nexen.florestal.model.*;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import org.apache.commons.collections.CollectionUtils;

import java.util.*;

public class FacadeProcessoEtapa2 extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void beforeExecute( XFacadeContext facadeContext ) throws FacadeInfoException, FacadeErrorException, FacadeException, FacadeWarnException {

		Map<String, Object> blocosDetalhamento = facadeContext.getFields();
		facadeContext.getRequest().getSession().setAttribute( "blocosDetalhamento", blocosDetalhamento );

		Processo processo = (Processo) facadeContext.getRequest().getSession().getAttribute( "processo" );

		verificaTipoEmpreendimentoSetaAreaInformada(blocosDetalhamento, processo);

		// navega para o informativo e montar os
		// documentos na memoria
		handleInformativo( facadeContext, processo );
		}

	private void verificaTipoEmpreendimentoSetaAreaInformada(Map<String, Object> blocosDetalhamento, Processo processo) {
		String areaAutorizada = processo.getEmpreendimento().getAreaInformada().toString();
		areaAutorizada = areaAutorizada.replace(".", ",");
		switch (processo.getEmpreendimento().getTipoEmpreendimento().getItem()){
			case "9.7.2":
				blocosDetalhamento.put("AproveitamentoLenhoso_areaAutorizada", areaAutorizada);
				break;
			case "9.8.2":
				blocosDetalhamento.put("ExploracaoVegetal_areaAutorizada", areaAutorizada);
				break;
			case "9.10.3":
			case "9.10.4":
			case "9.10.5":
			case "9.10.6":
			case "9.10.7":
				blocosDetalhamento.put("SupressaoVegetal_areaAutorizada", areaAutorizada);
				break;
			case "9.10.8":
				blocosDetalhamento.put("SupressaoVegetalFaixaServidao_areaAutorizada", areaAutorizada);
				break;
			case "9.11.1":
			case "9.11.2":
			case "9.11.3":
			case "9.11.4":
			case "9.11.5":
			case "9.11.6":
			case "9.11.7":
			case "9.11.8":
			case "9.11.9":
				blocosDetalhamento.put("ComunicadoQueima_areaTotalQueimaControlada", areaAutorizada);
				break;
			case "9.13.0":
				blocosDetalhamento.put("Prade_areaProjeto", areaAutorizada);
				break;
			case "9.14.1":
				blocosDetalhamento.put("ManejoFlorestal_areaAutorizada", areaAutorizada);
				break;
			case "9.9.0":
			case "9.9.1":
				blocosDetalhamento.put("Reflorestamento_areaAutorizadaCorte", areaAutorizada);
				break;
			case "9.12.2":
				blocosDetalhamento.put("Ccrf_areaProjetoReflorestamento", areaAutorizada);
				break;
			default:
				return;

		}
	}

	private void handleInformativo( XFacadeContext facadeContext, Processo processo ) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		// pega os documentos da sessao
		Map<String, ProcessoDocumento> processoDocumentos = getProcessoDocumentos( facadeContext );

		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);
		
		// Pega o tipo do requerente
		String tipoRequerente = session.get("tipoRequerente").toString();
		
		//se esta vazio e a primeira vez que passa por esse passo.
		if (processoDocumentos.isEmpty()) {
			// cria os documentos do tipo de processo
			criaDocumentosTipoProcesso(processoDocumentos, processo, tipoRequerente);

			final List<String> participantesProcesso = new ArrayList<String>();
			final List<PessoaProcesso> pessoaProcessos = montaListaParticipante(facadeContext, processo, participantesProcesso);

			List<Integer> pessoasPks = new ArrayList<Integer>();
			for (PessoaProcesso pessoaProcesso: pessoaProcessos){
				pessoasPks.add(pessoaProcesso.getPessoa().getPkPessoa());
			}

			Pessoa requerenteTela = ((PessoaProcesso)session.get("reqProcesso")).getPessoa();
			removeRequerenteAlterado(processoDocumentos, processo, requerenteTela);
			processo.setPessoa(requerenteTela);
			criaDocumentosTipoProcessoParaPessoaGRF(facadeContext, processoDocumentos, processo, tipoRequerente);
			// cria os documentos do tipo de empreendimento
			criaDocumentosTipoProcessoTipoEmpreendimento(processoDocumentos, processo, tipoRequerente);
		}

		facadeContext.getRequest().setXDestiny( "/externo/Informativo/Etapa3.jsp" );

	}

	private void removeRequerenteAlterado(Map<String, ProcessoDocumento> processoDocumentos, Processo processo, Pessoa requerenteTela) {
		if(processo.getPessoa()!=null && !requerenteTela.getPkPessoa().equals(processo.getPessoa().getPkPessoa())) {
			removeProcessosDocumentosQuandoParticipanteForRemovido(processoDocumentos, processo.getPessoa().getPkPessoa());
		}
	}

	private void removeProcessosDocumentosQuandoParticipanteForRemovido(Map<String,ProcessoDocumento> processoDocumentos, Integer pkRequerente) {
		for(Iterator<Map.Entry<String, ProcessoDocumento>> iteratorProcessoDocumentoARemover = processoDocumentos.entrySet().iterator(); iteratorProcessoDocumentoARemover.hasNext(); ) {
			Map.Entry<String, ProcessoDocumento> processoDocumento = iteratorProcessoDocumentoARemover.next();

			if(processoDocumento.getValue().getPessoaGRF() != null && processoDocumento.getValue().getPessoaGRF().getPkPessoa().equals(pkRequerente)){
				iteratorProcessoDocumentoARemover.remove();
			}
		}
	}

	@SuppressWarnings( "unchecked" )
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

	private void criaDocumentosTipoProcesso(Map<String, ProcessoDocumento> processoDocumentos, Processo processo, String tipoRequerente) {
		// Pega os documentos do tipo  de processo
		List<TipoProcessoDocumento> tipoProcessoDocumentos = getDocumentosFromTipoProcesso(processo, tipoRequerente);

		// Criar os documentos desse tipo de processo para o processo em
		// solicitacao
		for ( Iterator<TipoProcessoDocumento> iterator = tipoProcessoDocumentos.iterator(); iterator.hasNext(); ) {
			TipoProcessoDocumento tipoProcessoDocumento = iterator.next();
			ProcessoDocumento pd = new ProcessoDocumento();
			pd.setDocumento(tipoProcessoDocumento.getDocumento());
			pd.setProcesso(processo);
			pd.setPrioritarioOrdenacao(processo.getPkProcesso() == null);
			pd.setDocObrigatorio(tipoProcessoDocumento.isDocObrigatorio());
			processoDocumentos.put( pd.getKeyDocumentoParticipante(), pd );
		}
	}

	private void criaDocumentosTipoProcessoParaPessoaGRF(XFacadeContext facadeContext,Map<String, ProcessoDocumento> processoDocumentos, Processo processo, String tipoRequerente) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		// Pega os documentos do tipo  de processo
		List<Documento> documentos = getDocumentosFromTipoProcessoParaPessoaGRF(processo, tipoRequerente);
		Pessoa pessoaLogada = (Pessoa) facadeContext.getRequest().getSession().getAttribute("FLORESTAL.PESSOA");

		// Criar os documentos desse tipo de processo para o processo em solicitacao
		for ( Iterator<Documento> iterator = documentos.iterator(); iterator.hasNext(); ) {
			Documento documento = iterator.next();
			adicionaDocumentoPessoaGRFParaRequerente(processoDocumentos, processo, documento, processo.getPessoa());

			List<String> participantesProcesso = new ArrayList<String>();
			List<PessoaProcesso> pessoas = montaListaParticipante(facadeContext, processo, participantesProcesso);

			if(!verificaUsuarioLogadoEstaNoProcesso(facadeContext, pessoaLogada, processo.getPessoa(), pessoas)){
				pessoas.add(adicionarUsuarioLogadoNoProcesso(pessoaLogada, processo, facadeContext));
			}

//			Ao realizar uma solicitação de processo no login de um usuário em que o mesmo não é REQUERENTE ou RESPONSÁVEL TÉCNICO o sistema insere a pessoa do login automaticamente como PROCURADOR

			for (PessoaProcesso participanteProcesso : pessoas) {
				adicionaDocumentoPessoaGRFParaRequerente(processoDocumentos, processo, documento, participanteProcesso.getPessoa());
			}
		}
	}

	private boolean verificaUsuarioLogadoEstaNoProcesso(XFacadeContext facadeContext, Pessoa pessoaLogada, Pessoa requerente, List<PessoaProcesso> pessoaProcessos) {
		boolean usuarioLogadoEstaAdicionadoAoProcesso = pessoaLogada.getPkPessoa().equals(requerente.getPkPessoa());

		if(!usuarioLogadoEstaAdicionadoAoProcesso && CollectionUtils.isNotEmpty(pessoaProcessos)){
			for (PessoaProcesso pessoaProcesso : pessoaProcessos) {
				if(pessoaLogada.getPkPessoa().equals(pessoaProcesso.getPessoa().getPkPessoa())){
					usuarioLogadoEstaAdicionadoAoProcesso = true;
					break;
				}
			}
		}

		return usuarioLogadoEstaAdicionadoAoProcesso;
	}

	private PessoaProcesso adicionarUsuarioLogadoNoProcesso(Pessoa pessoaLogada, Processo processo, XFacadeContext facadeContext) {
		Papel papelProcurador = Papel.findByCodigo("procurador");

		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);

		adicionaParticipanteNoEscopoDeSessao(pessoaLogada, papelProcurador, session);
		adicionaParticipanteProcessoNoescopoDeSessao(pessoaLogada, papelProcurador, session);

		PessoaProcesso pessoaProcesso = new PessoaProcesso();
		pessoaProcesso.setPessoa(pessoaLogada);
		pessoaProcesso.setProcesso(processo);
		pessoaProcesso.setPapel(papelProcurador);

		return pessoaProcesso;
	}

	private void adicionaParticipanteProcessoNoescopoDeSessao(Pessoa pessoaLogada, Papel papelProcurador, SessionCollectionUtil session) {
		List<String> participantesProcesso = (List<String>)session.get("participantesProcesso");
		participantesProcesso.add(pessoaLogada.getNomePessoa() + " - " + papelProcurador.getNome());
		session.put("participantesProcesso", participantesProcesso);
	}

	private void adicionaParticipanteNoEscopoDeSessao(Pessoa pessoaLogada, Papel papelProcurador, SessionCollectionUtil session) {
		String[] participantes = (String[]) session.get("participantes");
		List<String> participesString = new ArrayList<>();

		if (participantes != null){
			participesString = new ArrayList<String>(Arrays.asList(participantes));
		}

		String userLoggin = pessoaLogada.getPkPessoa().toString()+"#"+papelProcurador.getPkPapel().toString();
		participesString.add(userLoggin);
		session.put("participantes",  Arrays.asList(participesString.toArray()).toArray(new String[participesString.toArray().length]));
	}

	private void adicionaDocumentoPessoaGRFParaRequerente(Map<String,ProcessoDocumento> processoDocumentos, Processo processo, Documento documento, Pessoa pessoa) {
		if((documento.getRequeridoPF().intValue() == 1 && pessoa instanceof PessoaFisica) || (documento.getRequeridoPJ().intValue() == 1 && pessoa instanceof PessoaJuridica)) {
			Date hoje = new Date();
			ProcessoDocumento pd = new ProcessoDocumento();
			pd.setDocumento(documento);
			pd.setProcesso(processo);
			pd.setDocObrigatorio(true);
			pd.setPessoaGRF(pessoa);
			pd.setDataCriacao(hoje);
			processoDocumentos.put(pd.getKeyDocumentoParticipante(), pd);
		}
	}


	private void criaDocumentosTipoProcessoTipoEmpreendimento(Map<String, ProcessoDocumento> processoDocumentos, Processo processo, String tipoRequerente) {
		
		// Pega os documentos do tipo de processo
		List<TipoProcessoTipoEmpreendimentoDocumento> tipoProcessoDocumentos = getDocumentosFromTipoProcessoTipoEmpreendimento(processo, tipoRequerente);

		// Criar os documentos desse tipo de processo para o processo em
		// solicitacao
		for ( Iterator<TipoProcessoTipoEmpreendimentoDocumento> iterator = tipoProcessoDocumentos.iterator(); iterator.hasNext(); ) {
			TipoProcessoTipoEmpreendimentoDocumento tipoProcessoDocumento = iterator.next();
			ProcessoDocumento pd = new ProcessoDocumento();
			pd.setDocumento(tipoProcessoDocumento.getDocumento());
			pd.setProcesso(processo);
			pd.setDocObrigatorio(tipoProcessoDocumento.isDocObrigatorio());
			pd.setPrioritarioOrdenacao(processo.getPkProcesso() == null);
			processoDocumentos.put(pd.getKeyDocumentoParticipante(), pd);
		}
	}

	private List<TipoProcessoDocumento> getDocumentosFromTipoProcesso(Processo processo, String tipoRequerente ){
		if(tipoRequerente.equalsIgnoreCase("0")){
			return TipoProcessoDocumento.findByTipoProcessoPessoFisica(processo.getTipoProcesso().getPkTipoProcesso());
		} else {
			return TipoProcessoDocumento.findByTipoProcessoPessoJuridica(processo.getTipoProcesso().getPkTipoProcesso());
		}
	}

	private List<Documento> getDocumentosFromTipoProcessoParaPessoaGRF(Processo processo, String tipoRequerente ){
		List<Documento> documentos = new ArrayList<>();
		documentos.addAll(TipoProcessoDocumento.findByTipoProcessoPessoaFisicaGRF(processo.getTipoProcesso().getPkTipoProcesso()));
		documentos.addAll(TipoProcessoDocumento.findByTipoProcessoPessoJuridicaGRF(processo.getTipoProcesso().getPkTipoProcesso()));
		return documentos;
	}

	
	private List<TipoProcessoTipoEmpreendimentoDocumento> getDocumentosFromTipoProcessoTipoEmpreendimento(Processo processo, String tipoRequerente ){
		if(tipoRequerente.equalsIgnoreCase("0")){
			return TipoProcessoTipoEmpreendimentoDocumento.findAllByTipoProcessoTipoEmpreendimentoPessoaFisica(processo.getTipoProcesso().getPkTipoProcesso(), processo.getEmpreendimento().getTipoEmpreendimento().getPkTipoEmpreendimento());
		} else {
			return TipoProcessoTipoEmpreendimentoDocumento.findAllByTipoProcessoTipoEmpreendimentoPessoaJuridica(processo.getTipoProcesso().getPkTipoProcesso(), processo.getEmpreendimento().getTipoEmpreendimento().getPkTipoEmpreendimento());
		}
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
				PessoaProcesso participanteProcesso = new PessoaProcesso();
				participanteProcesso.setProcesso(processo);
				participanteProcesso.setPessoa(participante);
				participanteProcesso.setPapel(papel);

				participantesProcesso.add(participante.getNumeroIdentificacao() + " - " + participanteProcesso.getPapel().getNome());
				pessoas.add(participanteProcesso);
			}
		}
		return pessoas;
	}
}

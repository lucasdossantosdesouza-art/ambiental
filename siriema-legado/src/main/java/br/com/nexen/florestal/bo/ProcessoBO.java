package br.com.nexen.florestal.bo;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Query;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.apache.commons.beanutils.MethodUtils;
import org.apache.commons.beanutils.PropertyUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.BlocoDetalhamento;
import br.com.nexen.florestal.model.Caminho;
import br.com.nexen.florestal.model.Caminho.StatusEncaminhamento;
import br.com.nexen.florestal.model.Documento;
import br.com.nexen.florestal.model.Empreendimento;
import br.com.nexen.florestal.model.Etapa;
import br.com.nexen.florestal.model.Papel;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.florestal.model.PessoaProcesso;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.florestal.model.Processo.StatusProcesso;
import br.com.nexen.florestal.model.ProcessoDocumento;
import br.com.nexen.florestal.model.TipoProcesso;
import br.com.nexen.florestal.model.TipoProcesso.EmissaoLicenca;
import br.com.nexen.florestal.model.TipoProcessoTipoEmpreendimentoDocumento;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.XFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.model.Sequence;
import br.com.nexen.xfweb.util.FacadeUtil;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.XContext;

public class ProcessoBO {

	private static Logger logger = Logger.getLogger(ProcessoBO.class);
	public static final String PERSISTED_MODEL = "PERSISTED_MODEL";
	private final XFacadeContext facadeContext;

	public ProcessoBO(XFacadeContext facadeContext) {
		this.facadeContext = facadeContext;
	}

	@SuppressWarnings("unchecked")
	public void insert(Processo processo) throws FacadeWarnException,
			FacadeErrorException {
		TipoProcesso tipoProcesso = processo.getTipoProcesso();

		/**
		 * Seta a ID do processo
		 */
		if (tipoProcesso.getEmissaoLicenca().equals(EmissaoLicenca.Manual)) {
			processo.setNumero("PRE"
					+ Sequence.getSequence("Processo", "numero",
							facadeContext.getEntityManager()).getNextValue(
							facadeContext.getEntityManager()));
		} else {
			processo.setNumero(Sequence.getSequence("Processo", "numero",
					facadeContext.getEntityManager()).getNextValue(
					facadeContext.getEntityManager()));
		}

		processo.setStatusProcesso(StatusProcesso.Ativo);

		/**
		 * Persiste o processo
		 */
		Pessoa requerente = persisteProcesso(processo);

		/**
		 * Verifica se as demais pessoas do processo possuem CAF/CTE (quando
		 * necessário)
		 */
		List<PessoaProcesso> pessoas = (List<PessoaProcesso>) facadeContext
				.getRequest().getSession(true).getAttribute("pessoas");
		verificaCAF(pessoas, tipoProcesso);

		/**
		 * Cria as demais pessoas associadas na listagem
		 */
		criaAssociacaoPessoas(pessoas, processo, requerente);

		/**
		 * Insere em ProcessoDocumento: - cada documento que está associado ao
		 * tipo de processo escolhido com status PENDENTE
		 */
		criaDocumentos(processo);

		/**
		 * Insere em Caminho: - um registro que possui a fkEtapa como a etapa do
		 * fluxo associado ao tipo de processo escolhido, que possua o tipo
		 * PRE_PROCESSO
		 */
		criaPrimeiroCaminho(processo);

		/**
		 * Para cada bloco de detalhamento associado ao tipo de processo: - Seta
		 * no model correspondente o valor de cada campo existente com o valor
		 * preenchido no formulario. Obs: para isso, cada campo do bloco deve
		 * possuir o seguinte nome: "nomedomodel"_"nomedocampo"
		 */
		persisteBlocosDetalhamento(processo);

		// Retira todos os objetos usados da sessão
		cleanUp();

	}

	@SuppressWarnings("unchecked")
	public void update(Processo processo) throws FacadeInfoException,
			FacadeException {

		/**
		 * Atualiza as pessoas associadas na listagem, (Exclui as Antigas e Salva a que esta na Listagem Aual)
		 */
		PessoaProcesso requerenteProcesso = null;
		Pessoa usuarioProcesso = null;
		Pessoa requerente = null;

		removePessoaProcesso(processo);

//		List<PessoaProcesso> pessoasExclusao = PessoaProcesso.findPessoaProcessoByPkProcesso(processo.getPkProcesso());
//		for (PessoaProcesso pessoaExcluir : pessoasExclusao) {
//				this.facadeContext.getEntityManager().remove(pessoaExcluir);
//			}
		
		List<PessoaProcesso> pessoas = (List<PessoaProcesso>) facadeContext
				.getRequest().getSession(true).getAttribute("pessoas");

		if (facadeContext.getRequest().getSession().getAttribute("reqProcesso") != null) {
			requerenteProcesso = (PessoaProcesso) facadeContext.getRequest()
					.getSession().getAttribute("reqProcesso");
			requerenteProcesso.setProcesso(processo);
			facadeContext.getEntityManager().persist(requerenteProcesso);
		} else {
			usuarioProcesso = (Pessoa) facadeContext.getRequest().getSession()
					.getAttribute("usuProcesso");
		}
		requerente = (requerenteProcesso != null ? requerenteProcesso
				.getPessoa() : usuarioProcesso);

		criaAssociacaoPessoas(pessoas, processo, requerente);

		
//		if(processo.getDataFormacao()==null){

			/**
			 * Remove todas as associacoes de documento a processo
			 */
			removeDocumentos(processo);
//		}

		/**
		 * Remove os blocos de detalhamento do processo
		 */
		removeBlocosDetalhamento(processo);

		/**
		 * Remove os blocos antigos do processo
		 */
		removeBlocosDetalhamentoAntigos(processo);

		/**
		 * Insere em ProcessoDocumento: - cada documento que está associado ao
		 * tipo de processo escolhido com status PENDENTE
		 */
//		if(processo.getDataFormacao()==null){
		criaDocumentos(processo);
//		}

		/**
		 * Para cada bloco de detalhamento associado ao tipo de processo: - Seta
		 * no model correspondente o valor de cada campo existente com o valor
		 * preenchido no formulario. Obs: para isso, cada campo do bloco deve
		 * possuir o seguinte nome: "nomedomodel"_"nomedocampo"
		 */
		persisteBlocosDetalhamento(processo);

		// Retira todos os objetos usados da sessão
		cleanUp();
	}

	@SuppressWarnings("unchecked")
	private void removeBlocosDetalhamentoAntigos(Processo processo)
			throws FacadeErrorException, FacadeWarnException,
			FacadeInfoException, FacadeException {
		SessionCollectionUtil session = new SessionCollectionUtil(
				this.facadeContext);
		/**
		 * Pega os blocos antigos de detalhe desse processo
		 */
		List<BlocoDetalhamento> blocos = (List<BlocoDetalhamento>) session
				.get("blocosAntigos");
		if (blocos != null) {
			/**
			 * Remove os blocos de detalhamento
			 */
			for (BlocoDetalhamento blocoDetalhamento : blocos) {
				Object detalhamento = carregaBlocoDetalhamento(
						blocoDetalhamento, processo);

				chamaFacadeDelete(blocoDetalhamento, detalhamento);

				if (detalhamento != null) {
					this.facadeContext.getEntityManager().remove(detalhamento);
				}
			}
		}
	}

	private void removeBlocosDetalhamento(Processo processo)
			throws FacadeErrorException, FacadeWarnException,
			FacadeInfoException, FacadeException {
		/**
		 * Pega os blocos de detalhe desse processo
		 */
		List<BlocoDetalhamento> blocos = BlocoDetalhamento
				.findPorTipoEmpreendimentoTipoProcesso(processo
						.getTipoProcesso(), processo.getEmpreendimento()
						.getTipoEmpreendimento());
		/**
		 * Remove os blocos de detalhamento
		 */
		for (BlocoDetalhamento blocoDetalhamento : blocos) {
			Object detalhamento = carregaBlocoDetalhamento(blocoDetalhamento,
					processo);

			chamaFacadeDelete(blocoDetalhamento, detalhamento);

			if (detalhamento != null) {
				this.facadeContext.getEntityManager().remove(detalhamento);
			}
		}
	}

	public Object carregaBlocoDetalhamento(BlocoDetalhamento blocoDetalhamento,
			Processo processo, Map<String, Object> listaObjetos) {
		String className = XContext.getXContext().lookupModelClass(
				blocoDetalhamento.getModel());
		try {

			Class<?> cls = Class.forName(className);

			Object model = null;
			Map<String, Object> map = new HashMap<String, Object>(1);
			map.put("processo.pkProcesso", processo.getPkProcesso());
			model = QueryUtil.find(cls, map,
					this.facadeContext.getEntityManager());
			if (model == null) {
				model = cls.newInstance();
			} else {
				listaObjetos.put(blocoDetalhamento.getModel(), model);
			}
			return model;

		} catch (IllegalArgumentException e) {
			logger.error("Erro ao passar parâmetro para recuperar informações, contate o administrador! "
					+ e.getMessage());
		} catch (SecurityException e) {
			logger.error("Erro de segurança, contate o administrador! "
					+ e.getMessage());
		} catch (ClassNotFoundException e) {
			logger.error("Erro, classe não encontrada, contate o administrador! "
					+ e.getMessage());
		} catch (IllegalAccessException e) {
			logger.error("Erro ao acessar método, contate o administrador! "
					+ e.getMessage());
		} catch (InstantiationException e) {
			logger.error("Erro ao instanciar o objeto do tipo da classe esperada!"
					+ e.getMessage());
		} finally {
			logger.debug("Carregando bloco de detalhamento em ["+blocoDetalhamento.getUrl()+"]");
		}
		return null;
	}

	public Object carregaBlocoDetalhamento(BlocoDetalhamento blocoDetalhamento,
			Processo processo) {
		String className = XContext.getXContext().lookupModelClass(
				blocoDetalhamento.getModel());
		try {

			Class<?> cls = Class.forName(className);
			Object bean = MethodUtils.invokeExactStaticMethod(cls,
					"findByProcesso", new Object[] { processo,
							this.facadeContext.getEntityManager() },
					new Class[] { Processo.class, EntityManager.class });
			return bean;
		} catch (IllegalArgumentException e) {
			logger.error("Erro ao passar parâmetro para receuprar informações, contate o administrador! "
					+ e.getMessage());
		} catch (SecurityException e) {
			logger.error("Erro de segurança, contate o administrador! "
					+ e.getMessage());
		} catch (ClassNotFoundException e) {
			logger.error("Erro, classe não encontrada, contate o administrador! "
					+ e.getMessage());
		} catch (IllegalAccessException e) {
			logger.error("Erro ao acessar método, contate o administrador! "
					+ e.getMessage());
		} catch (InvocationTargetException e) {
			logger.error("Erro ao invocar método, contate o administrador! "
					+ e.getMessage());
		} catch (NoSuchMethodException e) {
			logger.error("Erro, método não encontrado, contate o administrador! "
					+ e.getMessage());
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	public void chamaFacadeLoad(BlocoDetalhamento blocoDetalhamento)
			throws FacadeErrorException, FacadeWarnException,
			FacadeInfoException, FacadeException {
		String loadFacade = "";
		try {

			loadFacade = blocoDetalhamento.getLoadFacade();
			if (StringUtils.isNotEmpty(loadFacade)) {
				Class<XFacade> clsLoadFacade = (Class<XFacade>) Class
						.forName(XContext.getXContext().getFacade(loadFacade));
				XFacade facade = clsLoadFacade.newInstance();
				facade.beforeExecute(facadeContext);
				facade.execute(facadeContext);
				facade.afterExecute(facadeContext);
			}

		} catch (InstantiationException e) {
			logger.error("Ocorreu um erro de instanciação no facade ["
					+ loadFacade + "].", e);
		} catch (IllegalAccessException e) {
			logger.error(
					"O construtor da classe ["
							+ XContext.getXContext().getFacade(loadFacade)
							+ "] está definido como privado ou a classe não possui um construtor sem paramêtros.",
					e);
		} catch (ClassNotFoundException e) {
			logger.error(
					"A classe [" + XContext.getXContext().getFacade(loadFacade)
							+ "] não foi encontrada.", e);
		}
	}

	@SuppressWarnings("unchecked")
	private void chamaFacadeDelete(BlocoDetalhamento blocoDetalhamento,
			Object detalhamento) throws FacadeErrorException,
			FacadeWarnException, FacadeInfoException, FacadeException {
		String loadFacade = "";
		/**
		 * Coloca a entidade do bloco a disposicao do facade delete
		 */
		this.facadeContext.setAttribute(PERSISTED_MODEL, detalhamento);

		try {

			loadFacade = blocoDetalhamento.getDeleteFacade();
			if (StringUtils.isNotEmpty(loadFacade)) {
				Class<XFacade> clsLoadFacade = (Class<XFacade>) Class
						.forName(XContext.getXContext().getFacade(loadFacade));
				XFacade facade = clsLoadFacade.newInstance();
				facade.beforeExecute(this.facadeContext);
				facade.execute(this.facadeContext);
				facade.afterExecute(this.facadeContext);
			}

		} catch (InstantiationException e) {
			logger.error("Ocorreu um erro de instanciação no facade ["
					+ loadFacade + "].", e);
		} catch (IllegalAccessException e) {
			logger.error(
					"O construtor da classe ["
							+ XContext.getXContext().getFacade(loadFacade)
							+ "] está definido como privado ou a classe não possui um construtor sem paramêtros.",
					e);
		} catch (ClassNotFoundException e) {
			logger.error(
					"A classe [" + XContext.getXContext().getFacade(loadFacade)
							+ "] não foi encontrada.", e);
		}
	}

	private Pessoa persisteProcesso(Processo processo) throws FacadeWarnException {
		PessoaProcesso requerenteProcesso = null;
		Pessoa usuarioProcesso = null;
		Pessoa requerente = null;
		TipoProcesso tipoProcesso = processo.getTipoProcesso();

		/**
		 * Checa se o processo deve ser criado como pago ou não
		 */
		if(processo.getStatusPagamento()==null){
			if (tipoProcesso.getCobranca().equals(
					TipoProcesso.Cobranca.Emissao_Boleto)) {
				processo.setStatusPagamento(Processo.StatusPagamento.Em_Aberto);
			} else {
				processo.setStatusPagamento(Processo.StatusPagamento.Pago);
			}
		}

		/**
		 * Persiste o Processo
		 */
		if (!facadeContext.getEntityManager().contains(processo)
				&& processo.getPkProcesso() != null) {
			Caminho caminho = processo.getCaminho();
													
			if (caminho.getEtapa().getTipo().equals(Etapa.PRE_PROCESSO)) {
				// Altera a Data de Entrada, caso seja um pre processo,
				// do Processo, pois
				// o mesmo foi Editado pelo
				// Requerente
				caminho.setDataEntrada(new Date()); 
													
				caminho.setHost(facadeContext.getRequest().getRemoteAddr());
				caminho = facadeContext.getEntityManager().merge(caminho);
				processo = facadeContext.getEntityManager().merge(processo);
			}
		} else {
			facadeContext.getEntityManager().persist(processo);
		}

		if (facadeContext.getRequest().getSession().getAttribute("reqProcesso") != null) {
			requerenteProcesso = (PessoaProcesso) facadeContext.getRequest()
					.getSession().getAttribute("reqProcesso");
			requerenteProcesso.setProcesso(processo);
			// requerenteProcesso = facadeContext.getEntityManager().merge(
			// requerenteProcesso);
			facadeContext.getEntityManager().persist(requerenteProcesso);

		} else {
			usuarioProcesso = (Pessoa) facadeContext.getRequest().getSession()
					.getAttribute("usuProcesso");
		}
		requerente = (requerenteProcesso != null ? requerenteProcesso
				.getPessoa() : usuarioProcesso);

		if (tipoProcesso.getDependencia().equals(TipoProcesso.CTE)) {
			if (requerente.getCte() == null) {
				throw new FacadeWarnException(
						"O requerente do Processo deve possuir um CTE.");
			}
		} else if (tipoProcesso.getDependencia().equals(TipoProcesso.CAF)) {
			if (requerente.getCaf() == null) {
				throw new FacadeWarnException(
						"O requerente do Processo deve possuir um CAF.");
			}
		}
		return requerente;
	}

	private void verificaCAF(List<PessoaProcesso> pessoas,
			TipoProcesso tipoProcesso) throws FacadeWarnException {
		for (ListIterator<PessoaProcesso> iter = pessoas.listIterator(); iter
				.hasNext();) {
			PessoaProcesso pp = iter.next();
			if (pp.getPapel().getDependencia().equals(Papel.SIM)) {
				if ((tipoProcesso.getDependencia().equals(TipoProcesso.CTE))
						&& (pp.getPessoa().getCte() == null)) {
					throw new FacadeWarnException("O "
							+ pp.getPessoa().getNomePessoa() + " - "
							+ pp.getPapel().getNome()
							+ " do Processo deve possuir um CTE.");
				} else if (tipoProcesso.getDependencia().equals(
						TipoProcesso.CAF)
						&& (pp.getPessoa().getCaf() == null)) {
					throw new FacadeWarnException("O <b>"
							+ pp.getPessoa().getNomePessoa() + " - "
							+ pp.getPapel().getNome()
							+ "</b> do Processo deve possuir um CAF.");

				}
			}
		}
	}

	private void criaAssociacaoPessoas(List<PessoaProcesso> pessoas,
			Processo processo, Pessoa requerente) {
		boolean logadoComoResponsavel = false;
		Pessoa pessoa = (Pessoa) facadeContext.getRequest().getSession()
				.getAttribute("FLORESTAL.PESSOA");

		for (ListIterator<PessoaProcesso> iter = pessoas.listIterator(); iter
				.hasNext();) {
			PessoaProcesso pessoaProcesso = iter.next();
			if (pessoaProcesso.getPessoa().getPkPessoa()
					.equals(pessoa.getPkPessoa())) {
				logadoComoResponsavel = true;
			}
			pessoaProcesso.setProcesso(processo);
			pessoaProcesso = facadeContext.getEntityManager().merge(
					pessoaProcesso);
			facadeContext.getEntityManager().persist(pessoaProcesso);
		}

		if (!logadoComoResponsavel && !requerente.getPkPessoa().equals(pessoa.getPkPessoa())) {
			PessoaProcesso pessoaProcesso = new PessoaProcesso();
			pessoaProcesso.setProcesso(processo);
			pessoaProcesso.setPessoa(pessoa);
			pessoaProcesso.setPapel(Papel.findByCodigo("PROCURADOR"));
			pessoaProcesso = facadeContext.getEntityManager().merge(
					pessoaProcesso);
			facadeContext.getEntityManager().persist(pessoaProcesso);
		}
	}

	private void removePessoaProcesso(Processo processo) {
		String queryString = "Delete From PessoaProcesso pp Where pp.processo.pkProcesso = :pkProcesso";
		Query query = this.facadeContext.getEntityManager().createQuery(
				queryString);
		query.setParameter("pkProcesso", processo.getPkProcesso());
		query.executeUpdate();
	}

	private void removeDocumentos(Processo processo) {
		String queryString = "Delete From ProcessoDocumento pd Where pd.processo.pkProcesso = :pkProcesso";
		Query query = this.facadeContext.getEntityManager().createQuery(
				queryString);
		query.setParameter("pkProcesso", processo.getPkProcesso());
		query.executeUpdate();
	}

	private void criaDocumentos(Processo processo) {
		criaDocumentosInformativo(processo, processo.getDataFormacao()!=null);
	}

	@SuppressWarnings("unchecked")
	private void criaDocumentosInformativo(Processo processo, boolean formado) {
		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);
		Map<String, ProcessoDocumento> documentos = (Map<String, ProcessoDocumento>) new SessionCollectionUtil(facadeContext)
				.get("documentos");
		for (ProcessoDocumento processoDocumento : documentos.values()) {
			if (processo.getPkProcesso() == null){
				processoDocumento.setDataCriacao(new Date());
			}

			if (processo.getPkProcesso() != null && processoDocumento.getDataCriacao() == null){
				processoDocumento.setDataCriacao(new Date());
			}

			if (processo.getTipoProcesso().getEmissaoLicenca().equals(EmissaoLicenca.Manual)) {
				if(!formado || (formado && processoDocumento.getStatus() == null)){
					processoDocumento.setStatus(ProcessoDocumento.PENDENTE);
				}

			} else {
				processoDocumento.setStatus(processoDocumento.getArquivo() == null ? ProcessoDocumento.PENDENTE : ProcessoDocumento.APROVADO);
			}

			this.facadeContext.getEntityManager().persist(processoDocumento);
		}
	}

	private void criaDocumentosProcesso(Processo processo) {
		Iterator<Documento> iDocumentos = processo.getTipoProcesso()
				.getDocumentos();
		Iterator<TipoProcessoTipoEmpreendimentoDocumento> iDocumentosTipoProcessoTipoEmpreendimento = TipoProcessoTipoEmpreendimentoDocumento
				.findAllByTipoProcessoTipoEmpreendimento(
						processo.getTipoProcesso(),
						processo.getEmpreendimento().getTipoEmpreendimento())
				.listIterator();
		PessoaProcesso requerenteProcesso = null;
		Pessoa usuarioProcesso = null;
		Pessoa requerente = null;

		if (facadeContext.getRequest().getSession().getAttribute("reqProcesso") != null) {
			requerenteProcesso = (PessoaProcesso) facadeContext.getRequest()
					.getSession().getAttribute("reqProcesso");
		} else {
			usuarioProcesso = (Pessoa) facadeContext.getRequest().getSession()
					.getAttribute("usuProcesso");
		}

		requerente = (requerenteProcesso != null ? requerenteProcesso
				.getPessoa() : usuarioProcesso);

		boolean tipoDocumentoPF = requerente instanceof PessoaFisica;

		/**
		 * grava os Documentos do Tipo Processo
		 *
		 */
		while (iDocumentos.hasNext()) {
			Documento documento = iDocumentos.next();
			if (tipoDocumentoPF) {
				if (documento.getRequeridoPF().equals(1)) {
					ProcessoDocumento processoDocumento = new ProcessoDocumento();
					processoDocumento.setDocumento(documento);
					processoDocumento.setProcesso(processo);
					processoDocumento.setStatus(ProcessoDocumento.PENDENTE);
					processoDocumento = facadeContext.getEntityManager().merge(
							processoDocumento);
					facadeContext.getEntityManager().persist(processoDocumento);
				}
			} else {
				if (documento.getRequeridoPJ().equals(1)) {
					ProcessoDocumento processoDocumento = new ProcessoDocumento();
					processoDocumento.setDocumento(documento);
					processoDocumento.setProcesso(processo);
					processoDocumento.setStatus(ProcessoDocumento.PENDENTE);
					processoDocumento = facadeContext.getEntityManager().merge(
							processoDocumento);
					facadeContext.getEntityManager().persist(processoDocumento);
				}
			}
		}

		/**
		 * grava os Documentos do TipoProcessoTipoEmpreendimento
		 *
		 */
		if (iDocumentosTipoProcessoTipoEmpreendimento != null) {

			while (iDocumentosTipoProcessoTipoEmpreendimento.hasNext()) {
				Documento documento = iDocumentosTipoProcessoTipoEmpreendimento
						.next().getDocumento();
				if (documento != null) {
					if (tipoDocumentoPF) {
						if (documento.getRequeridoPF().equals(1)) {
							ProcessoDocumento processoDocumento = new ProcessoDocumento();
							processoDocumento.setDocumento(documento);
							processoDocumento.setProcesso(processo);
							processoDocumento
									.setStatus(ProcessoDocumento.PENDENTE);
							processoDocumento = facadeContext
									.getEntityManager()
									.merge(processoDocumento);
							facadeContext.getEntityManager().persist(
									processoDocumento);
						}
					} else {
						if (documento.getRequeridoPJ().equals(1)) {
							ProcessoDocumento processoDocumento = new ProcessoDocumento();
							processoDocumento.setDocumento(documento);
							processoDocumento.setProcesso(processo);
							processoDocumento
									.setStatus(ProcessoDocumento.PENDENTE);
							processoDocumento = facadeContext
									.getEntityManager()
									.merge(processoDocumento);
							facadeContext.getEntityManager().persist(
									processoDocumento);
						}
					}
				}
			}

		}

	}

	private void criaPrimeiroCaminho(Processo processo) {
		Caminho caminho = new Caminho();
		caminho.setDataEntrada(new Date());

		// Caso o processo seja automatico, deve pegar a etapa unica do fluxo
		if (processo.getTipoProcesso().getEmissaoLicenca()
				.equals(EmissaoLicenca.Automatico)) {
			List<Etapa> result = Etapa.findEtapaByFkFluxoAndTipoAndAtivo(
					processo.getTipoProcesso().getFluxo().getPkFluxo(),
					Etapa.UNICA, Etapa.SIM);
			if (result != null && !result.isEmpty()) {
				caminho.setEtapa(result.listIterator().next());
			} else {
				caminho.setEtapa(processo.getTipoProcesso().getFluxo()
						.getEtapaInicial());
			}
		} else {
			caminho.setEtapa(processo.getTipoProcesso().getFluxo()
					.getEtapaInicial());
		}
		caminho.setProcesso(processo);
		caminho.setHost(facadeContext.getRequest().getRemoteAddr());
		caminho.setComentario("Processo Eletrônico criado.");
		caminho.setPublico(0);
		caminho.setStatusEncaminhamento(StatusEncaminhamento.ACEITO);
		facadeContext.getEntityManager().persist(caminho);
		facadeContext.getEntityManager().flush();
		processo.setCaminho(caminho);

	}

	@SuppressWarnings("unchecked")
	private void persisteBlocosDetalhamento(Processo processo)
			throws FacadeErrorException {
		Empreendimento empreendimento = processo.getEmpreendimento();

		List<BlocoDetalhamento> blocos = BlocoDetalhamento
				.findPorTipoEmpreendimentoTipoProcesso(
						processo.getTipoProcesso(),
						empreendimento.getTipoEmpreendimento());
		Iterator<BlocoDetalhamento> iBlocos = blocos.iterator();
		// Recupera os valores setados nas páginas de bloco de detalhamento
		Map<String, Object> blocosDetalhamento = (Map<String, Object>) facadeContext
				.getRequest().getSession().getAttribute("blocosDetalhamento");
		try {
			while (iBlocos.hasNext()) {
				BlocoDetalhamento blocoDetalhamento = iBlocos.next();
				/** RECUPERA A CLASSE MODEL */
				String modelName = blocoDetalhamento.getModel();

				/**
				 * RECUPERA O FACADE
				 */
				String facadeName = blocoDetalhamento.getPersistFacade();
				boolean facadeExists = facadeName != null
						&& !facadeName.equals("");
				XFacade facade = null;
				if (facadeExists) {
					/** Faz um lookup no contexto para pegar a classe do model */
					String facadeClass = XContext.getXContext().getFacade(
							facadeName);

					/**
					 * Instacia o facade
					 */
					Class<XFacade> clsFacade = (Class<XFacade>) Class
							.forName(facadeClass);
					facade = clsFacade.newInstance();
				}

				/** Faz um lookup no contexto para pegar a classe do model */
				String modelClass = XContext.getXContext().lookupModelClass(
						modelName);

				logger.debug("MODEL(Insert): " + modelName + " [" + modelClass
						+ "]");

				/** Instancia o model e pega seus métodos declarados */
				Class<?> cls = Class.forName(modelClass);

				Object model = null;
				// model = MethodUtils.invokeExactStaticMethod(cls,
				// "findByProcesso", new Object[] {
				// processo, this.facadeContext.getEntityManager() }, new
				// Class[] {
				// Processo.class, EntityManager.class });
				Map<String, Object> map = new HashMap<String, Object>(1);
				map.put("processo.pkProcesso", processo.getPkProcesso());
				model = QueryUtil.find(cls, map,
						this.facadeContext.getEntityManager());
				if (model == null) {
					model = cls.newInstance();
				}

				String field = "";

				Object value = null;
				String[] values = null;
				Collection<Object> params = new ArrayList<Object>(10);

				for (Iterator<String> iter = blocosDetalhamento.keySet()
						.iterator(); iter.hasNext();) {
					field = iter.next();
					if (field.startsWith(modelName + "_")) {
						field = field.split("_")[1];

						String fieldName = FacadeUtil.getFirstField(field);
						Field clsField = cls.getDeclaredField(fieldName);

						/** Caso NAO seja uma coleção */
						if (!clsField.isAnnotationPresent(OneToMany.class)
								&& !clsField
										.isAnnotationPresent(ManyToOne.class)) {
							if (blocosDetalhamento.get(field) != null
									&& clsField
											.isAnnotationPresent(Temporal.class)) {
								if (clsField.getAnnotation(Temporal.class)
										.value().equals(TemporalType.TIMESTAMP)) {
									SimpleDateFormat format = new SimpleDateFormat(
											"dd/MM/yyyy HH:mm");
									if (blocosDetalhamento.get(field)
											.toString().length() == 10) {
										String tmp = blocosDetalhamento.get(
												field).toString();
										tmp = tmp + " 00:00";
										value = format.parse(tmp);
									} else {
										value = format.parse(blocosDetalhamento
												.get(field).toString());
									}
								}
							} else {
								// Pega o valor do campo passado no form
								value = FacadeUtil.getRealValue(
								// facadeContext.getFields().get(modelName+"_"+field),
								// clsField.getType());
										blocosDetalhamento.get(modelName + "_"
												+ field), clsField.getType());
							}
						} else if (clsField
								.isAnnotationPresent(OneToMany.class)) {
							/** Caso seja uma coleção */
							/** pega o tipo do campo */
							OneToMany oneToMany = clsField
									.getAnnotation(OneToMany.class);
							values = (String[]) blocosDetalhamento.get(field);
							Class<?> itemType = oneToMany.targetEntity();
							logger.debug("QTD de parametros: " + values.length);
							for (int i = 0; i < values.length; i++) {
								if (!values[i].equals("")) {
									value = facadeContext.getEntityManager()
											.find(itemType, values[i]);
									params.add(value);
								}
							}
						} else if (clsField
								.isAnnotationPresent(ManyToOne.class)) {
							ManyToOne manyToOne = clsField
									.getAnnotation(ManyToOne.class);
							Class<?> targetEntity = manyToOne.targetEntity();
							Field clsPkField = FacadeUtil.getLastField(
									targetEntity, field);

							/**
							 * Pega a fk pela PK passada
							 */
							value = FacadeUtil.getRealValue(
									blocosDetalhamento.get(modelName + "_"
											+ field), clsPkField.getType());

							/**
							 * Transforma a fk em um objeto da classe
							 */
							if (value != null) {
								value = facadeContext.getEntityManager().find(
										targetEntity, value);
							}
						}

						/**
						 * Torna a primeira letra do campo maiscula para seguir
						 * o padrao javabean
						 */
						PropertyUtils
								.setSimpleProperty(model, fieldName, value);
					}
				}

				/**
				 * Seta o processo relacionado ao bloco de detalhamento
				 */
				PropertyUtils.setSimpleProperty(model, "processo", processo);
				facadeContext.getEntityManager().persist(model);

				if (facadeExists) {
					/**
					 * Executa o facade do Bloco de detalhamento
					 */
					facadeContext.setAttribute(ProcessoBO.PERSISTED_MODEL,
							model);
					facade.beforeExecute(facadeContext);
					facade.execute(facadeContext);
					facade.afterExecute(facadeContext);
				}
			}
		} catch (InvocationTargetException e) {
			logger.error("Ocorreu uma exceção no objeto alvo da invocação", e);
			throw new FacadeErrorException(
					"Ocorreu um erro na requisição do processo. Por favor contactar um administrador do sistema.");
		} catch (IllegalArgumentException e) {
			logger.error(
					"Ocorreu uma exceção na invocação, os argumentos passados são inválidos.",
					e);
			throw new FacadeErrorException(
					"Ocorreu um erro na requisição do processo. Por favor contactar um administrador do sistema.");
		} catch (SecurityException e) {
			logger.error("Ocorreu uma exceção de segurança.", e);
			throw new FacadeErrorException(
					"Ocorreu um erro na requisição do processo. Por favor contactar um administrador do sistema.");
		} catch (NoSuchMethodException e) {
			logger.error("O metódo invocado não existe.", e);
			throw new FacadeErrorException(
					"Ocorreu um erro na requisição do processo. Por favor contactar um administrador do sistema.");
		} catch (IllegalAccessException e) {
			logger.error("O metódo acessado não é público.", e);
			throw new FacadeErrorException(
					"Ocorreu um erro na requisição do processo. Por favor contactar um administrador do sistema.");
		} catch (InstantiationException e) {
			logger.error("Ocorreu uma exceção de instanciação.", e);
			throw new FacadeErrorException(
					"Ocorreu um erro na requisição do processo. Por favor contactar um administrador do sistema.");
		} catch (ClassNotFoundException e) {
			logger.error("A classe não foi encontrada.", e);
			throw new FacadeErrorException(
					"Ocorreu um erro na requisição do processo. Por favor contactar um administrador do sistema.");
		} catch (NoSuchFieldException e) {
			logger.error("O campo procurado não existe.", e);
			throw new FacadeErrorException(
					"Ocorreu um exceção na fábrica de models");
		} catch (FacadeInfoException e) {
			logger.error(e.getMessage(), e);
			throw new FacadeErrorException(e.getMessage());
		} catch (FacadeWarnException e) {
			logger.error(e.getMessage(), e);
			throw new FacadeErrorException(e.getMessage());
		} catch (Exception e) {
			logger.error("Ocorreu um ExceptionError - Verifique.", e);
			throw new FacadeErrorException(
					"Ocorreu um erro na requisição do processo! Verifique os dados digitados! Se persistir o erro, por favor contacte um administrador do sistema.");
		}

	}

	/**
	 * Faz a limpeza
	 */
	private void cleanUp() {
		this.facadeContext.getRequest().getSession()
				.setAttribute("requerenteProcesso", null);
		this.facadeContext.getRequest().getSession()
				.setAttribute("tipoRequerente", null);
		this.facadeContext.getRequest().getSession()
				.setAttribute("processo", null);
		this.facadeContext.getRequest().getSession()
				.setAttribute("reqProcesso", null);
		this.facadeContext.getRequest().getSession()
				.setAttribute("usuProcesso", null);
		this.facadeContext.getRequest().getSession()
				.setAttribute("participes", null);
		this.facadeContext.getRequest().getSession()
				.setAttribute("participantesProcesso", null);
		this.facadeContext.getRequest().getSession()
				.setAttribute("pessoas", null);
		this.facadeContext.getRequest().getSession()
				.setAttribute("blocosDetalhamento", null);
		this.facadeContext.getRequest().getSession()
				.setAttribute("blocos", null);

		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);
		session.cleanAll();

	}

}

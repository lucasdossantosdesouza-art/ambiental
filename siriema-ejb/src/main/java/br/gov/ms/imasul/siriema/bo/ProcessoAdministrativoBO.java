package br.gov.ms.imasul.siriema.bo;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Date;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import javax.persistence.NoResultException;

import br.gov.ms.imasul.siriema.entity.*;
import org.apache.commons.beanutils.PropertyUtils;
import org.jfree.util.Log;

import br.gov.ms.imasul.siriema.annotation.PessoaLoggedIn;
import br.gov.ms.imasul.siriema.domain.SituacaoBoleto;
import br.gov.ms.imasul.siriema.domain.SituacaoOficioPendencia;
import br.gov.ms.imasul.siriema.domain.SituacaoPendencia;
import br.gov.ms.imasul.siriema.domain.SituacaoProcesso;
import br.gov.ms.imasul.siriema.domain.SituacaoTramitacao;
import br.gov.ms.imasul.siriema.domain.TipoPendenciaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.domain.TipoTramitacao;
import br.gov.ms.imasul.siriema.mail.MailSenderUtil;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.dao.query.BaseQuery;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.dao.query.DefaultSorting;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;

/**
 *
 */
@Default
@Stateless(name = "ProcessoAdministrativoBO")
@Local(IProcessoAdministrativoBO.class)
public class ProcessoAdministrativoBO extends BaseBO<ProcessoAdministrativo> implements IProcessoAdministrativoBO {
	
	static final String SUFIXO_NUMERO_PROCESSO = "PRE";
	@Inject PapelBO papelBO;
	@Inject GrupoBO grupoBO;
	@Inject @PessoaLoggedIn IPessoa pessoaLoggedIn;
	
	@EJB ITramitacaoBO tramitacaoBO;
	@EJB IBaseBO<ProcessoAdministrativoDocumento> processoAdministrativoDocumentoBO; 
	@EJB IBaseBO<ParecerProcessoAdministrativo> parecerProcessoAdministrativoBO;
	@EJB ICentroInformacaoBO centroInformacaoBO;
	@EJB IProcessoAdministrativoPendenciaBO processoAdministrativoPendenciaBO;
	@EJB IOficioPendenciaBO oficioPendenciaBO;
	@EJB IBaseBO<ProcessoAdministrativoCondicionanteEspecifica> condicionanteEspecificaBO;
	@EJB ITipoProcessoAdministrativoBO tipoProcessoAdministrativoBO;
	
	/**
	 * 
	 */
	@Override
	public List<Tramitacao> getTramitacoes(ProcessoAdministrativo model) throws SGIException {
		try {
			return dao.<Tramitacao> runNamedQuery("Tramitacao.findAllByProcessoAdministrativo")
						.setParam("processoAdministrativo", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	@Override
	public Tramitacao getTramitacaoByParecerRecusaNotNull(ProcessoAdministrativo model) throws SGIException {
		try {
			return dao.<Tramitacao> runNamedQuery("Tramitacao.findByProcessoAndParecerRecusaNotNull")
						.setParam("processoAdministrativo", model).getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 * 
	 */
	private void deleteTramitacoes(ProcessoAdministrativo model) throws SGIException {
		try {
			dao.deleteCollection(model, Tramitacao.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getTramitacoes().clear();
	}

	/**
	 * 
	 */
	private void insertTramitacoes(ProcessoAdministrativo model, List<Tramitacao> list) throws SGIException {
		deleteTramitacoes(model);

		for (Tramitacao item : list) {
			item.setProcessoAdministrativo(model);
	        if (!model.getTramitacoes().contains(item)) {
	        	model.getTramitacoes().add(item);
	        }
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<ProcessoAdministrativoParticipe> getProcessoAdministrativoParticipes(ProcessoAdministrativo model) throws SGIException {
		try {
			return dao.<ProcessoAdministrativoParticipe> runNamedQuery("ProcessoAdministrativoParticipe.findAllByProcessoAdministrativo")
						.setParam("processoAdministrativo", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 * 
	 */
	@Override
	public List<Pessoa> getPessoas(ProcessoAdministrativo model) throws SGIException {
		try {
			List<Pessoa> pairs = new ArrayList<Pessoa>();
			for (ProcessoAdministrativoParticipe item : getProcessoAdministrativoParticipes(model)) {
				pairs.add(item.getPessoa());
			}
			return pairs;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	private void deleteProcessoAdministrativoParticipes(ProcessoAdministrativo model) throws SGIException {
		try {
			dao.deleteCollection(model, ProcessoAdministrativoParticipe.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getProcessoAdministrativoParticipes().clear();
	}

	/**
	 * @throws NoSuchMethodException 
	 * @throws InvocationTargetException 
	 * @throws IllegalAccessException 
	 * 
	 */
	@Override
	public void insertProcessoAdministrativoParticipes(ProcessoAdministrativo model, List<ProcessoAdministrativoParticipe> list) throws SGIException, IllegalAccessException, InvocationTargetException, NoSuchMethodException {
		deleteProcessoAdministrativoParticipes(model);

		for (ProcessoAdministrativoParticipe item : list) {
			item.setProcessoAdministrativo(model);
	        if (!model.getProcessoAdministrativoParticipes().contains(item)) {
	        	PropertyUtils.setProperty(item, "id", null);
	        	model.getProcessoAdministrativoParticipes().add(item);
	        }
		}
		//esta validação passa a ser feita na aba documentação
		/*if (model.getProcessoAdministrativoParticipes().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}*/
	}
	
	/**
	 * 
	 */
	@Override
	public List<ProcessoAdministrativoDocumento> getProcessoAdministrativoDocumentos(ProcessoAdministrativo model) throws SGIException {
		try {
			return dao.<ProcessoAdministrativoDocumento> runNamedQuery("ProcessoAdministrativoDocumento.findAllByProcessoAdministrativo")
						.setParam("processoAdministrativo", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<ParecerProcessoAdministrativo> getParecerProcessoAdministrativos(ProcessoAdministrativo model) throws SGIException {
		try {
			return dao.<ParecerProcessoAdministrativo> runNamedQuery("ParecerProcessoAdministrativo.findAllByProcessoAdministrativo")
						.setParam("processoAdministrativo", model).getResultList();
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}
		
	/**
	 * 
	 */
	@Override
	public List<Documento> getDocumentos(ProcessoAdministrativo model) throws SGIException {
		try {
			List<Documento> pairs = new ArrayList<Documento>();
			for (ProcessoAdministrativoDocumento item : getProcessoAdministrativoDocumentos(model)) {
				pairs.add(item.getDocumento());
			}
			return pairs;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deleteProcessoAdministrativoDocumentos(ProcessoAdministrativo model) throws SGIException {
		try {
			dao.deleteCollection(model, ProcessoAdministrativoDocumento.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getProcessoAdministrativoDocumentos().clear();
	}

	/**
	 * 
	 */
	private void insertProcessoAdministrativoDocumentos(ProcessoAdministrativo model, List<ProcessoAdministrativoDocumento> list) throws SGIException {
		deleteProcessoAdministrativoDocumentos(model);

		for (ProcessoAdministrativoDocumento item : list) {
			item.setProcessoAdministrativo(model);
	        if (!model.getProcessoAdministrativoDocumentos().contains(item)) {
	        	model.getProcessoAdministrativoDocumentos().add(item);
	        }
		}
	}
	
	/**
	 * 
	 */
	@Audited
	@Override
	public ProcessoAdministrativo save(ProcessoAdministrativo model, 
		List<ProcessoAdministrativoParticipe> processoAdministrativoParticipes,
		List<ProcessoAdministrativoDocumento> processoAdministrativoDocumentos) throws SGIException {
		try {
			model = super.save(model);
			
			insertProcessoAdministrativoParticipes(model, processoAdministrativoParticipes);
    	
			insertProcessoAdministrativoDocumentos(model, processoAdministrativoDocumentos);
    	
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<Papel> getPapelByPessoa(ProcessoAdministrativo model, Pessoa pessoa) throws SGIException {
		try {
			List<Papel> papeis = new ArrayList<Papel>();
			for (ProcessoAdministrativoParticipe item : getProcessoAdministrativoParticipes(model)) {
				if (item.getPessoa().equals(pessoa)) {
					papeis.add(item.getPapel());
				}
			}
			return papeis;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<ProcessoAdministrativoParticipe> getProcessoAdministrativoParticipesByPapel(ProcessoAdministrativo model, Papel papel) throws SGIException {
		try {
			return dao.<ProcessoAdministrativoParticipe> runNamedQuery("ProcessoAdministrativoParticipe.findAllByProcessoAdministrativoAndPapel")
						.setParam("processoAdministrativo", model)
						.setParam("papel", papel).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<Pessoa> getRequerentes(ProcessoAdministrativo model) throws SGIException {
		try {
			Papel papel = papelBO.getRequerente();
			List<Pessoa> pairs = new ArrayList<Pessoa>();
			for (ProcessoAdministrativoParticipe item : getProcessoAdministrativoParticipesByPapel(model, papel)) {
				pairs.add(item.getPessoa());
			}
			return pairs;
		} catch (Exception e) {
			Log.error(e);
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public Pessoa getRequerente(ProcessoAdministrativo model) throws SGIException {
		try {
			Papel papel = papelBO.getRequerente();
			List<Pessoa> requerentes = new ArrayList<Pessoa>();
			for (ProcessoAdministrativoParticipe item : getProcessoAdministrativoParticipesByPapel(model, papel)) {
				requerentes.add(item.getPessoa());
			}
			if (requerentes.size() > 1) return null;

			return requerentes.get(0);
		} catch (Exception e) {
			Log.error(e);
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public Pessoa getRequerenteTransferencia(ProcessoAdministrativo model) throws SGIException {
		try {
			Papel papel = papelBO.getRequerenteTransferencia();
			List<Pessoa> requerentes = new ArrayList<Pessoa>();
			for (ProcessoAdministrativoParticipe item : getProcessoAdministrativoParticipesByPapel(model, papel)) {
				requerentes.add(item.getPessoa());
			}
			if (requerentes.size() > 1) return null;

			return requerentes.get(0);
		} catch (Exception e) {
			Log.error(e);
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<Pessoa> getProcuradores(ProcessoAdministrativo model) throws SGIException {
		try {
			Papel papel = papelBO.getProcurador();
			List<Pessoa> pairs = new ArrayList<Pessoa>();
			for (ProcessoAdministrativoParticipe item : getProcessoAdministrativoParticipesByPapel(model, papel)) {
				pairs.add(item.getPessoa());
			}
			return pairs;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<ProcessoAdministrativo> getProcessoAdministrativoByReferencia(ProcessoAdministrativo model) throws SGIException {
		try {
			return dao.<ProcessoAdministrativo> runNamedQuery("ProcessoAdministrativo.findByReferencia")
						.setParam("processoAdministrativo", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<ProcessoAdministrativo> findProcessosByPessoaAndPapel(Pessoa pessoa, Papel papel){
		try {
			return dao.<ProcessoAdministrativo> runNamedQuery("ProcessoAdministrativo.findAllByPessoaAndPapel")
					.setParam("pessoa", pessoa)
					.setParam("papel", papel).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<ProcessoAdministrativo> findAllByFilters(
			Map<String, Object> filters) throws SGIException {
		try {
			return findAllByFilters(filters, 0, Integer.MAX_VALUE);
		} catch (SGIException e) {
			throw e;
		}
	}

	@Override
	public ProcessoAdministrativoParticipe getProcessoByPapelRequerente(
			ProcessoAdministrativo model) throws SGIException {
		try{
			return dao.<ProcessoAdministrativoParticipe> runNamedQuery("ProcessoAdministrativoParticipe.findProcessoByPapelRequerente")
						.setParam("processoAdministrativo", model).getSingleResult();
		}catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public ProcessoAdministrativo save(
			ProcessoAdministrativo model,
			List<ProcessoAdministrativoParticipe> processoAdministrativoParticipes)
			throws SGIException {
		try {
			insertProcessoAdministrativoParticipes(model, processoAdministrativoParticipes);
			model = super.save(model);

			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 * 
	 */
	@Audited
	@Override
	public ProcessoAdministrativo save(ProcessoAdministrativo model, 
		List<Tramitacao> tramitacoes,
		List<ProcessoAdministrativoParticipe> processoAdministrativoParticipes,
		List<ProcessoAdministrativoDocumento> processoAdministrativoDocumentos) throws SGIException {
		try {
			model = super.save(model);
			
			insertTramitacoes(model, tramitacoes);
    	
			insertProcessoAdministrativoParticipes(model, processoAdministrativoParticipes);
    	
			insertProcessoAdministrativoDocumentos(model, processoAdministrativoDocumentos);
    	
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<Tramitacao> findAllTramitacoesByProcessoAdministrativo(ProcessoAdministrativo model){
		try {
			return dao.<Tramitacao> runNamedQuery("ProcessoAdministrativo.findAllTramitacoesByProcessoAdministrativo")
					.setParam("processoAdministrativo", model)
					.getResultList();
		} catch (SGIException e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<ProcessoAdministrativo> findAllProcessosAceite(PessoaFisica tecnico) throws SGIException {
		try {
			return findAllProcessosAceite(tecnico, 0, Integer.MAX_VALUE);
		} catch (SGIException e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<ProcessoAdministrativo> findAllProcessosNaoAceite(PessoaFisica tecnico) throws SGIException {
		try {
			return findAllProcessosNaoAceite(tecnico, 0, Integer.MAX_VALUE);
		} catch (SGIException e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<ProcessoAdministrativo> findAllProcessosEncaminhados(PessoaFisica tecnico) throws SGIException {
		try {
			return findAllProcessosEncaminhados(tecnico, 0, Integer.MAX_VALUE);
		} catch (SGIException e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<ProcessoAdministrativo> findAllProcessosPendentesCI(CentroInformacao centroInformacao)
			throws SGIException {
		try {
			return findAllProcessosPendentesCI(centroInformacao, 0, Integer.MAX_VALUE);
		} catch (SGIException e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<ProcessoAdministrativo> findAllProcessosAceite(PessoaFisica tecnico, int startingAt, int maxPerPage) throws SGIException {
		try {
			
			List<ProcessoAdministrativo> list = dao.<ProcessoAdministrativo> runNamedQuery("ProcessoAdministrativo.findAllProcessosAceite")
												.setParam("tecnico", tecnico)
												.setFirstResult(startingAt)
												.setMaxResults(maxPerPage)
												.getResultList();
			
			Iterator<ProcessoAdministrativo> iterator = list.iterator();
			while(iterator.hasNext()){
				ProcessoAdministrativo processo = iterator.next();
				if(findAllProcessosPendenteNaTramitacao(processo) != null && findAllProcessosPendenteNaTramitacao(processo).size() > 0){
					Tramitacao t = findAllProcessosPendenteNaTramitacao(processo).get(0);
					if(t != null && t.getAntecessora().equals(processo.getTramitacaoAtual())){
						iterator.remove();
					}
				}
			}
			return list;
		} catch (SGIException e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<ProcessoAdministrativo> findAllProcessosNaoAceite(
			PessoaFisica tecnico, int startingAt, int maxPerPage) throws SGIException {
		try {
			return dao.<ProcessoAdministrativo> runNamedQuery("ProcessoAdministrativo.findAllProcessosNaoAceite")
					.setParam("tecnico", tecnico)
					.setFirstResult(startingAt)
					.setMaxResults(maxPerPage)
					.getResultList();
		} catch (SGIException e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<ProcessoAdministrativo> findAllProcessosEncaminhados(
			PessoaFisica tecnico, int startingAt, int maxPerPage) throws SGIException {
		try {
			return dao.<ProcessoAdministrativo> runNamedQuery("ProcessoAdministrativo.findAllProcessosEncaminhados")
					.setParam("tecnico", tecnico)
					.setFirstResult(startingAt)
					.setMaxResults(maxPerPage)
					.getResultList();
		} catch (SGIException e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<ProcessoAdministrativo> findAllProcessosPendentesCI(
			CentroInformacao centroInformacao, int startingAt, int maxPerPage)
			throws SGIException {
		try {
			return dao.<ProcessoAdministrativo> runNamedQuery("ProcessoAdministrativo.findAllProcessosPendentesCI")
					.setParam("centroInformacao", centroInformacao)
					.setFirstResult(startingAt)
					.setMaxResults(maxPerPage)
					.getResultList();
		} catch (SGIException e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<Tramitacao> findAllProcessosAceitoNaTramitacao(
			ProcessoAdministrativo model) throws SGIException {
		try {
			return dao.<Tramitacao> runNamedQuery("Tramitacao.findAllProcessosAceitoNaTramitacao")
					.setParam("processoAdministrativo", model)
					.getResultList();
		} catch (SGIException e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<Tramitacao> findAllProcessosPendenteNaTramitacao(
			ProcessoAdministrativo model) throws SGIException {
		try {
			return dao.<Tramitacao> runNamedQuery("Tramitacao.findAllProcessosPendenteNaTramitacao")
					.setParam("processoAdministrativo", model)
					.getResultList();
		} catch (SGIException e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<Tramitacao> findAllProcessosRecusadoNaTramitacao(
			ProcessoAdministrativo model) throws SGIException {
		try {
			return dao.<Tramitacao> runNamedQuery("Tramitacao.findAllProcessosRecusadoNaTramitacao")
					.setParam("processoAdministrativo", model)
					.getResultList();
		} catch (SGIException e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<Tramitacao> findAllProcessosRetidoNaTramitacao(
			ProcessoAdministrativo model) throws SGIException {
		try {
			return dao.<Tramitacao> runNamedQuery("Tramitacao.findAllProcessosRetidoNaTramitacao")
					.setParam("processoAdministrativo", model)
					.getResultList();
		} catch (SGIException e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public void enviarEmailPendencia(ProcessoAdministrativo model) throws SGIWarnException{
		try {
			String template = "main/processoadministrativo/processos/templates/emailavisopendencia.html";
			for(ProcessoAdministrativoParticipe pap: model.getProcessoAdministrativoParticipes()){
				Pessoa pessoa = pap.getPessoa();
				if(pessoa.getEmail() != null){
					MailSenderUtil mailSenderUtil = new MailSenderUtil("IMASUL - Processo Administrativo", template);
					mailSenderUtil.addParameter("PARTICIPE.NOME", pessoa.getNomePessoa());
					mailSenderUtil.addParameter("PROCESSO.NUMERO", model.getNumero());
					mailSenderUtil.buildMessageTemplate();
					mailSenderUtil.addEmail(pessoa.getEmail());
					mailSenderUtil.send();
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Não foi possível enviar o e-mail de aviso. Favor contactar o administrador do sistema.",e);
			throw new SGIWarnException("Não foi possível enviar o e-mail de aviso. Favor contactar o administrador do sistema.");
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<ProcessoAdministrativoBoleto> getProcessoAdministrativoBoletos(ProcessoAdministrativo model) throws SGIException {
		try {
			return dao.<ProcessoAdministrativoBoleto> runNamedQuery("ProcessoAdministrativoBoleto.findAllByProcessoAdministrativo")
						.setParam("processoAdministrativo", model).getResultList();
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	@Override
	public Boleto getUltimoBoleto(ProcessoAdministrativo model) throws SGIException{
		try {
			ProcessoAdministrativoBoleto processoBoleto = getUltimoProcessoAdministrativoBoleto(model);
			if(processoBoleto != null){
				return processoBoleto.getBoleto();
			} else {
				return null;
			}
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException("Não foi possível recuperar boleto.");
		}
	}

	@Override
	public Boleto getBoletoAtivacao(ProcessoAdministrativo model) throws SGIException {
		try {
			ProcessoAdministrativoBoleto processoBoleto = getProcessoAdministrativoBoletoAtivacao(model);
			if(processoBoleto != null){
				return processoBoleto.getBoleto();
			} else {
				return null;
			}
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException("Não foi possível recuperar boleto de ativação.");
		}
	}

	@Override
	public ProcessoAdministrativoBoleto getUltimoProcessoAdministrativoBoleto(ProcessoAdministrativo model) throws SGIException {
		try {
			return dao.<ProcessoAdministrativoBoleto> runNamedQuery("ProcessoAdministrativoBoleto.findAllByProcessoAdministrativo")
					.setParam("processoAdministrativo", model)
					.setFirstResult(0).setMaxResults(1).getSingleResult();
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}

	@Override
	public ProcessoAdministrativoBoleto getProcessoAdministrativoBoletoAtivacao(ProcessoAdministrativo model) throws SGIException {
		try {
			return dao.<ProcessoAdministrativoBoleto> runNamedQuery("ProcessoAdministrativoBoleto.findBoletoAtivacaoByProcessoAdministrativo")
					.setParam("processoAdministrativo", model)
                    .setParam("situacaoBoleto", SituacaoBoleto.EMITIDO)
                    .getSingleResult();
        } catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}

	@Override
	public ProcessoAdministrativoBoleto getUltimoProcessoAdministrativoBoletoEmitido(ProcessoAdministrativo model) throws SGIException {
		try {
			
			List<ProcessoAdministrativoBoleto> processoAdmBoletos = dao.<ProcessoAdministrativoBoleto> runNamedQuery("ProcessoAdministrativoBoleto.findMaxByProcessoAdministrativoAndSituacaoBoleto")
					.setParam("processoAdministrativo", model)
					.setParam("situacaoBoleto", SituacaoBoleto.EMITIDO)
					.getResultList();
			if(processoAdmBoletos.isEmpty()){
				return null;
			}
			return processoAdmBoletos.get(0);
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}

	public ProcessoAdministrativoBoleto getUltimoProcessoAdministrativoBoletoEmitidoByTcraeCar(TcraeCar tcraeCar) throws SGIException {
		try {

			List<ProcessoAdministrativoBoleto> processoAdmBoletos = dao.<ProcessoAdministrativoBoleto> runNamedQuery("ProcessoAdministrativoBoleto.findMaxByProcessoAdministrativoAndSituacaoBoletoByTcraeCar")
					.setParam("tcraeCar", tcraeCar)
					.setParam("situacaoBoleto", SituacaoBoleto.EMITIDO)
					.getResultList();
			if(processoAdmBoletos.isEmpty()){
				return null;
			}
			return processoAdmBoletos.get(0);
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	@Override
	public List<ProcessoAdministrativoBoleto> getProcessoAdministrativoBoletoBySituacaoBoleto(ProcessoAdministrativo model, SituacaoBoleto situacao) throws SGIException {
		try {
			return dao.<ProcessoAdministrativoBoleto> runNamedQuery("ProcessoAdministrativoBoleto.findAllByProcessoAdministrativoAndSituacaoBoleto")
					.setParam("processoAdministrativo", model)
					.setParam("situacaoBoleto", situacao)
					.getResultList();
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<Boleto> getBoletos(ProcessoAdministrativo model) throws SGIException {
		try {
			List<Boleto> pairs = new ArrayList<Boleto>();
			for (ProcessoAdministrativoBoleto item : getProcessoAdministrativoBoletos(model)) {
				pairs.add(item.getBoleto());
			}
			return pairs;
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}

	@Override
	public ProcessoAdministrativo getProcessoAdministrativoByNumero(String numero) throws SGIErrorException {
		try {
			if (numero == null || numero.trim().length() == 0) {
				throw new SGIErrorException("Número do Processo - Preenchimento Obrigatório.");
			}
			
			Map<String, Object> filters = new HashMap<String, Object>();
			filters.put("numero", numero);
			
			ProcessoAdministrativo processoAdministrativo = dao.findOneByFilter(ProcessoAdministrativo.class, filters);

			if (processoAdministrativo == null) {
				throw new SGIErrorException("Processo não encontrado.");
			}
			
			return processoAdministrativo;
		} catch (Exception e) {
			throw new SGIErrorException(e.getMessage());
		}
	}

	@Override
	public List<ProcessoAdministrativo> findAllByFilters(Map<String, Object> filters, int startingAt, int maxPerPage) throws SGIErrorException {
		StringBuffer sqlBase = new StringBuffer();
		StringBuffer criteria = new StringBuffer();
		boolean joinComTramitacao = false, joinComProcessoAdministrativoParticipe = false;
		sqlBase.append("Select p From ProcessoAdministrativo p");
		
		try {
			for(Map.Entry<String, Object> entry: filters.entrySet()){
				if(entry.getValue() != null && entry.getValue() != ""){
					String property = entry.getKey().replace(".", "");
					if(property.equals("pessoa")){
						joinComProcessoAdministrativoParticipe = true;
						criteria.append(" And pap.pessoa = :pessoa");
					}else if(property.equals("nomeParticipe")){
						joinComProcessoAdministrativoParticipe = true;
						criteria.append(" And (pap.pessoa.id In (Select pf.id From PessoaFisica pf WHERE pf.nome LIKE :nomeParticipe)")
								.append(" Or pap.pessoa.id In  (Select pj.id From PessoaJuridica pj WHERE pj.razaoSocial LIKE :nomeParticipe))");
					}else if(property.equals("papel")){
						joinComProcessoAdministrativoParticipe = true;
						criteria.append(" And pap.papel = :papel");
					}else if(property.equals("etapa")){
						criteria.append(" And p.tramitacaoAtual.etapa = :etapa");
					}else if(property.equals("centroInformacao")){
						criteria.append(" And p.tramitacaoAtual.centroInformacao = :centroInformacao And p.tramitacaoAtual.dataAceite is Not NULL");
					}else if(property.equals("tramitacaoTecnico")){
						criteria.append(" And p.tramitacaoAtual.tecnico = :tramitacaoTecnico And p.tramitacaoAtual.dataAceite is Not NULL");
					}else if(property.equals("encaminhadoTramitacaoTecnico")){
						joinComTramitacao = true;
						criteria.append(" And t.tecnico = :encaminhadoTramitacaoTecnico And t.dataAceite is NULL")
								.append(" And t.situacao in :statusTramitacao");
					}else if(property.equals("encaminhadoCentroInformacao")){
						joinComTramitacao = true;
						criteria.append(" And p.tramitacaoAtual.centroInformacao = :encaminhadoCentroInformacao")
								.append(" And t.dataAceite is NULL");
					}else if(property.equals("numero")){
						criteria.append(" And p.numero LIKE :numero");
					}else if(property.equals("numeroSPI")){
						criteria.append(" And p.numeroSPI LIKE :numeroSPI");
					}else if(property.equals("situacaoProcesso")){
						criteria.append(" And p.situacaoProcesso in :situacaoProcesso");
					}
				}
			}
			
			if(joinComProcessoAdministrativoParticipe || joinComTramitacao){
				if(joinComTramitacao){
					sqlBase.append(", Tramitacao t");
				} 
				if(joinComProcessoAdministrativoParticipe){
					sqlBase.append(", ProcessoAdministrativoParticipe pap");
				}
				if(joinComProcessoAdministrativoParticipe && joinComTramitacao){
					sqlBase.append(" Where 1 = 1 And (t.processoAdministrativo = p And pap.processoAdministrativo = p)");
				}else{
					if(joinComTramitacao){
						sqlBase.append(" Where 1 = 1 And (t.processoAdministrativo = p)");
					} 
					if(joinComProcessoAdministrativoParticipe){
						sqlBase.append(" Where 1 = 1 And (pap.processoAdministrativo = p)");
					}
				}
			}else{
				sqlBase.append(" Where 1 = 1 ");
			}
			
			sqlBase.append(criteria.toString());
			BaseQuery<ProcessoAdministrativo> query = dao.runQuery(sqlBase.toString());
			for(Map.Entry<String, Object> entry: filters.entrySet()){
				if(entry.getValue() != null && entry.getValue() != ""){
					String property = entry.getKey().replace(".", "");
					if(property.equals("nomeParticipe")){
						query.setParam(property, "%"+entry.getValue().toString()+"%");
					}else if(property.equals("numero")){
						query.setParam(property, "%"+entry.getValue().toString()+"%");
					}else if(property.equals("numeroSPI")){
						query.setParam(property, "%"+entry.getValue().toString()+"%");
					}else if(property.equals("encaminhadoTramitacaoTecnico")){
						query.setParam(property, entry.getValue());
						query.setParam("statusTramitacao", EnumSet.of(SituacaoTramitacao.PENDENTE));
					}else if(property.equals("situacaoProcesso")){
						query.setParam(property, EnumSet.of((SituacaoProcesso)entry.getValue()));
					}else{
						query.setParam(property, entry.getValue());
					}
				}
			}
			
			query.setFirstResult(startingAt).setMaxResults(maxPerPage);
			return query.getResultList();
		} catch (SGIException e) {
			throw e;
		}
	}
	
	@Override
	public void deleteParecer(
			List<ParecerProcessoAdministrativo> listPareceres,
			ParecerProcessoAdministrativo parecerSelected)
			throws SGIErrorException {
		try {
			
			listPareceres.remove(parecerSelected);
			parecerProcessoAdministrativoBO.delete(parecerSelected);
			
		} catch (SGIException e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	@Override
	public OficioPendencia findOficioPendenciaAberto(ProcessoAdministrativo model) throws SGIErrorException {
		try {
			Map<String, Object> filters = new HashMap<String, Object>();
			filters.put("processoAdministrativo", model);
			filters.put("situacao", SituacaoOficioPendencia.ABERTO);
	
			return dao.findOneByFilter(OficioPendencia.class, filters);
		} catch (NoResultException e) {
			logger.error(e);
			return null;
		} catch (Exception e) {
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	@Override
	public List<OficioPendencia> findOficioPendenciaBySituacao(ProcessoAdministrativo model, EnumSet<SituacaoOficioPendencia> situacoes) throws SGIErrorException {
		try {
			Map<String, Object> filters = new HashMap<String, Object>();
			filters.put("processoAdministrativo", model);
			filters.put("situacao", situacoes);
			
			return dao.<OficioPendencia> findAllByFilter(OficioPendencia.class,	filters, new DefaultSorting(), new DefaultPaging());
		} catch (Exception e) {
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	@Override
	public List<OficioPendencia> findOficioPendenciaByProcessoAdministrativoAndManySituacao(ProcessoAdministrativo model, 
				EnumSet<SituacaoOficioPendencia> enumSituacao) throws SGIException {
		try {
			return dao.<OficioPendencia> runNamedQuery("OficioPendencia.findAllByProcessoAdministrativoAndManySituacao")
						.setParam("processoAdministrativo", model)
						.setParam("situacao", enumSituacao).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public TipoProcessoAdministrativo getTipoProcessoAdministrativoByCategoria(Map<String, Object> filters) throws SGIException {
		try {
			return dao.<TipoProcessoAdministrativo> findOneByFilter(TipoProcessoAdministrativo.class, filters);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public Etapa getEtapaByFluxoAndTipo(Map<String, Object> filters) throws SGIException {
		try {
			return dao.<Etapa> findOneByFilter(Etapa.class, filters);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<ProcessoAdministrativoPendencia> getPendenciasByProcesso(ProcessoAdministrativo model) throws SGIException {
		try {
			Map<String, Object> filters = new HashMap<String, Object>();
			filters.put("processoAdministrativo", model);
			filters.put("situacao", SituacaoPendencia.ABERTA);
			return dao.<ProcessoAdministrativoPendencia> findAllByFilter(ProcessoAdministrativoPendencia.class, filters, new DefaultSorting().asc("situacao"), new DefaultPaging());
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<ProcessoAdministrativoPendencia> getPendenciasByProcessos(ProcessoAdministrativo model) throws SGIException {
		try {
			Map<String, Object> filters = new HashMap<String, Object>();
			filters.put("processoAdministrativo", model);
			return dao.<ProcessoAdministrativoPendencia> findAllByFilter(ProcessoAdministrativoPendencia.class, filters, new DefaultSorting().asc("situacao"), new DefaultPaging());
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<ProcessoAdministrativoPendencia> getPendenciasByProcessoResolvidas(ProcessoAdministrativo model) throws SGIException {
		try {
			Map<String, Object> filters = new HashMap<String, Object>();
			filters.put("processoAdministrativo", model);
			filters.put("situacao", SituacaoPendencia.RESOLVIDA);
			return dao.<ProcessoAdministrativoPendencia> findAllByFilter(ProcessoAdministrativoPendencia.class, filters, new DefaultSorting().asc("situacao"), new DefaultPaging());
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<ProcessoAdministrativoPendencia> getPendenciasAbertas(ProcessoAdministrativo model) throws SGIException {
		try {
			Map<String, Object> filters = new HashMap<String, Object>();
			filters.put("situacao", SituacaoPendencia.ABERTA);
			filters.put("processoAdministrativo", model);
			return dao.<ProcessoAdministrativoPendencia> findAllByFilter(ProcessoAdministrativoPendencia.class, filters, new DefaultSorting(), new DefaultPaging());
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<ProcessoAdministrativoPendencia> getPendenciasAbertasByTipo(ProcessoAdministrativo model, EnumSet<TipoPendenciaProcessoAdministrativo> tipos) throws SGIException {
		try {
			Map<String, Object> filters = new HashMap<String, Object>();
			filters.put("situacao", SituacaoPendencia.ABERTA);
			filters.put("processoAdministrativo", model);
			filters.put("tipo", tipos);
			return dao.<ProcessoAdministrativoPendencia> findAllByFilter(ProcessoAdministrativoPendencia.class, filters, new DefaultSorting(), new DefaultPaging());
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public void validaAssumir(ProcessoAdministrativo model,
			PessoaFisica tecnicoLogado) throws Exception {
		
		if(!SituacaoProcesso.ATIVO.equals(model.getSituacaoProcesso())){
			throw new Exception("Somente processos Ativos podem ser assumidos.");
		}
		
		Tramitacao tramitacaoAtual = model.getTramitacaoAtual();
		if(tramitacaoAtual.getTecnico() != null){
			if(tramitacaoAtual.getTecnico().equals(tecnicoLogado)){
				throw new Exception("Você já é o responsável pelo processo.");
			} else {
				throw new Exception("Esse processo já possui um responsável.");
			}
		}
		
		
		List<Grupo> grupos = grupoBO.findAllByUser(tecnicoLogado.getUser());//Pega todos os grupos do usuário
		List<CentroInformacao> centroInformacaosPermitidos = new ArrayList<CentroInformacao>();
		
		/*Pega os centros de informação, dos quais os usuários podem ver os processos da pauta geral*/
		for(Grupo grupo: grupos){
			centroInformacaosPermitidos.addAll(centroInformacaoBO.getCentrosInformacaoFromCentroVisibilidadeByGrupo(grupo));
		}
		
		CentroInformacao centroInformacaoTecnico = tecnicoLogado.getPropriedadesTecnico().getCentroInformacao();
		
		/*Caso a tramitação atual não esteja em nenhum Centro informação que tenha permissão para ve-lo e 
		 * o processo não esteja para o setor do tecnico na tramitação atual
		 * */
		if(!centroInformacaosPermitidos.contains(tramitacaoAtual.getCentroInformacao()) && !tramitacaoAtual.getCentroInformacao().equals(centroInformacaoTecnico)){
			throw new Exception( "Não é possível assumir o processo do setor "
					+ tramitacaoAtual.getCentroInformacao().getNome());
		}
	}

	@Override
	public void assumir(ProcessoAdministrativo model,
			PessoaFisica tecnico) throws Exception {
		try {
			Date hoje = new Date();
			
			Tramitacao tramitacaoAtual = model.getTramitacaoAtual();
			tramitacaoAtual.setDataSaida(hoje);
			
			Tramitacao tramitacaoNova = new Tramitacao();
			tramitacaoNova.setAntecessora(tramitacaoBO.save(tramitacaoAtual));
			tramitacaoNova.setCentroInformacao(tecnico.getPropriedadesTecnico().getCentroInformacao());
			tramitacaoNova.setDataCriacao(hoje);
			tramitacaoNova.setDataAceite(hoje);
			tramitacaoNova.setEtapa(model.getTramitacaoAtual().getEtapa());
			tramitacaoNova.setProcessoAdministrativo(model);
			tramitacaoNova.setSituacao(SituacaoTramitacao.ACEITO);
			tramitacaoNova.setTecnico(tecnico);
			tramitacaoNova.setTipo(TipoTramitacao.ASSUMIDO);
			
			model.setTramitacaoAtual(tramitacaoBO.save(tramitacaoNova));
			super.save(model);
		} catch (Exception e) {
			throw new Exception("Não foi possível assumir o processo.  Favor contactar o administrador do sistema.");
		}
	}

	@Override
	public void validaReter(ProcessoAdministrativo model, PessoaFisica tecnicoLogado) throws Exception {
		if(!SituacaoProcesso.ATIVO.equals(model.getSituacaoProcesso())){
			throw new Exception("Somente processos Ativos podem ser retidos.");
		}
		
		Tramitacao tramitacaoAtual = model.getTramitacaoAtual();
		if(tramitacaoAtual.getTecnico() != null && tramitacaoAtual.getTecnico().equals(tecnicoLogado)){
			throw new Exception("Você já é o responsável pelo processo.");
		}
		
		Set<CentroInformacao> pais = new HashSet<>();
		pais.addAll(centroInformacaoBO.getCIsPais(pais, tramitacaoAtual.getCentroInformacao()));
		
		boolean eFilho = false;
		for (CentroInformacao pai : pais) {
			if (!centroInformacaoBO.getChildren(pai).contains(tecnicoLogado.getPropriedadesTecnico()
							.getCentroInformacao())) {
				eFilho = true;
			}
		}
		if (!eFilho) {
			throw new Exception("Não é possível reter esse processo");
		}
	}
	
	@Override
	public void reter(Tramitacao tramitacaoNova,
			ProcessoAdministrativo model,
			PessoaFisica tecnicoLogado) throws Exception {
		try {
			Date hoje = new Date();
			Tramitacao tramitacaoAtual = model.getTramitacaoAtual();
			tramitacaoAtual.setDataSaida(hoje);
		
			tramitacaoNova.setAntecessora(tramitacaoBO.save(tramitacaoAtual));
			tramitacaoNova.setTecnico(tecnicoLogado);
			tramitacaoNova.setCentroInformacao(tecnicoLogado.getPropriedadesTecnico().getCentroInformacao());
			tramitacaoNova.setDataAceite(hoje);
			tramitacaoNova.setDataRetencao(hoje);
			tramitacaoNova.setTipo(TipoTramitacao.RETENCAO);
			tramitacaoNova.setSituacao(SituacaoTramitacao.ACEITO);
			tramitacaoNova.setProcessoAdministrativo(model);
			tramitacaoNova.setEtapa(tramitacaoNova.getEtapa() != null ? tramitacaoNova.getEtapa() : tramitacaoAtual.getEtapa());
			model.setTramitacaoAtual(tramitacaoBO.save(tramitacaoNova));
			super.save(model);
		} catch (Exception e) {
			throw new Exception("Não foi possível reter o processo.  Favor contactar o administrador do sistema.");
		}
		
	}

	@Override
	public void validaTramitar(ProcessoAdministrativo model,
			PessoaFisica tecnicoLogado) throws Exception {
		
		if(!SituacaoProcesso.ATIVO.equals(model.getSituacaoProcesso())){
			throw new Exception("Somente processos Ativos podem ser tramitados.");
		}
		
		Tramitacao tramitacaoAtual = model.getTramitacaoAtual();
		if(!tramitacaoAtual.getTecnico().equals(tecnicoLogado)){
			throw new Exception("Você não é o responsável pelo processo.");
		}
		
		if(SituacaoTramitacao.PENDENTE.equals(tramitacaoAtual.getSituacao())){
			throw new Exception("Esse processo está pendente e não pode ser tramitado.");
		}
	}

	@Override
	public void tramitar(Tramitacao tramitacaoNova, ProcessoAdministrativo model)
			throws Exception {

			if(tramitacaoNova.getTecnico()!=null && model.getTramitacaoAtual().getTecnico()!=null &&
					tramitacaoNova.getTecnico().equals(model.getTramitacaoAtual().getTecnico()) &&
					tramitacaoNova.getCentroInformacao().equals(model.getTramitacaoAtual().getCentroInformacao()) &&
					tramitacaoNova.getEtapa().getNome().equals(model.getTramitacaoAtual().getEtapa().getNome())){
				throw new Exception("Você já é o responsável pelo processo.");
			}

			try {
				Date hoje = new Date();
				Tramitacao tramitacaoAtual = model.getTramitacaoAtual();
                if (tramitacaoAtual == null) {
                    throw new Exception("Não foi possível tramitar o processo, Tramitação Atual não encontrada. Favor contactar o administrador do sistema.");
                }
                tramitacaoAtual.setDataSaida(hoje);
                if (tramitacaoNova.getId() != null && tramitacaoAtual.getId().equals(tramitacaoNova.getId())) {
                    throw new Exception("Não foi possível tramitar o processo, não é possível tramitar para mesma etapa/setor . Favor contactar o administrador do sistema.");
                }

				tramitacaoNova.setAntecessora(tramitacaoBO.save(tramitacaoAtual));
				tramitacaoNova.setDataCriacao(new Date());
				tramitacaoNova.setDataAceite(hoje);
				tramitacaoNova.setTipo(TipoTramitacao.NORMAL);
				tramitacaoNova.setSituacao(SituacaoTramitacao.ACEITO);
				tramitacaoNova.setProcessoAdministrativo(model);
				model.setTramitacaoAtual(tramitacaoBO.save(tramitacaoNova));
				super.save(model);
			} catch (Exception e) {
				throw new Exception("Não foi possível tramitar o processo. Favor contactar o administrador do sistema.");
			}
	}

	@Override
	public void tramitarSomenteProcessosOutorga(Tramitacao tramitacaoNova, ProcessoAdministrativo model)
			throws Exception {

			if(tramitacaoNova.getTecnico()!=null && model.getTramitacaoAtual().getTecnico()!=null &&
					tramitacaoNova.getTecnico().equals(model.getTramitacaoAtual().getTecnico()) &&
					tramitacaoNova.getCentroInformacao().equals(model.getTramitacaoAtual().getCentroInformacao()) &&
					tramitacaoNova.getEtapa().getNome().equals(model.getTramitacaoAtual().getEtapa().getNome())){
				throw new Exception("Você já é o responsável pelo processo.");
			}

			try {
				Date hoje = new Date();
				Tramitacao tramitacaoAtual = model.getTramitacaoAtual();
                if (tramitacaoAtual == null) {
                    throw new Exception("Não foi possível tramitar o processo, Tramitação Atual não encontrada. Favor contactar o administrador do sistema.");
                }
                tramitacaoAtual.setDataSaida(hoje);
                if (tramitacaoNova.getId() != null && tramitacaoAtual.getId().equals(tramitacaoNova.getId())) {
                    throw new Exception("Não foi possível tramitar o processo, não é possível tramitar para mesma etapa/setor . Favor contactar o administrador do sistema.");
                }

				tramitacaoNova.setAntecessora(tramitacaoBO.saveWithoutFlush(tramitacaoAtual));
				tramitacaoNova.setDataCriacao(hoje);
				tramitacaoNova.setDataAceite(hoje);
				tramitacaoNova.setTipo(TipoTramitacao.NORMAL);
				tramitacaoNova.setSituacao(SituacaoTramitacao.ACEITO);
				tramitacaoNova.setProcessoAdministrativo(model);
				model.setTramitacaoAtual(tramitacaoBO.saveWithoutFlush(tramitacaoNova));
				super.saveWithoutFlush(model);
			} catch (Exception e) {
				throw new Exception("Não foi possível tramitar o processo. Favor contactar o administrador do sistema.");
			}
	}

	@Override
	public void validaFormar(ProcessoAdministrativo model) throws Exception {
		if(!SituacaoProcesso.PRE_PROCESSO.equals(model.getSituacaoProcesso())){
			throw new Exception("Somente pré processos podem ser formados.");
		}
	}

	@Override
	public void formar(ProcessoAdministrativo model, CentroInformacao setor,
			PessoaFisica tecnicoLogado, Etapa etapa) throws Exception {
		try {
			Date hoje = new Date();
			
			model.setNumero(model.getNumero().replace("PRE", ""));
			model.setSituacaoProcesso(SituacaoProcesso.ATIVO);
			model.setResponsavelFormacao(tecnicoLogado);
			model.setDataFormacao(hoje);
			
			Tramitacao tramitacao = new Tramitacao();
			tramitacao.setCentroInformacao(setor);
			tramitacao.setEtapa(etapa);
			tramitacao.setDataCriacao(model.getDataFormacao());
			tramitacao.setDataAceite(model.getDataFormacao());
			tramitacao.setTipo(TipoTramitacao.NORMAL);
			tramitacao.setSituacao(SituacaoTramitacao.ACEITO);
			tramitacao.setProcessoAdministrativo(model);
			model.setTramitacaoAtual(tramitacaoBO.save(tramitacao));
			super.save(model);
		} catch (Exception e) {
			throw new Exception("Não foi possível formar o processo. Favor contactar o administrador do sistema.");
		}
	}
	
	@Override
	public void recusarFormar(ProcessoAdministrativo model,
			String motivoRecusa, PessoaFisica tecnicoLogado) throws Exception {
		try {
			ProcessoAdministrativoPendencia pendencia = new ProcessoAdministrativoPendencia();
			pendencia.setDataCriacao(new Date());
			pendencia.setResponsavelCriacao(tecnicoLogado);
			pendencia.setTitulo("Pendência documental na formalização do Processo.");
			pendencia.setTipo(TipoPendenciaProcessoAdministrativo.DOCUMENTAL);
			pendencia.setDescricao(motivoRecusa);
			pendencia.setSituacao(SituacaoPendencia.ABERTA);
			pendencia.setProcessoAdministrativo(model);
			model.getProcessoAdministrativoPendencias().add(pendencia);
			save(model);
		} catch (Exception e) {
			throw new Exception("Não foi possível recusar formação do processo. Favor contactar o administrador do sistema.");
		}
	}
	
	@Override
	public OficioPendencia receberAR(OficioPendencia oficio, PessoaFisica tecnico) throws Exception{
		try {
			oficioPendenciaBO.atualizaDataVencimento(oficio, oficio.getProcessoAdministrativo().getTipoProcesso().getPrazo());
			oficio.setResponsavelRecebimentoAR(tecnico);
			oficio = oficioPendenciaBO.save(oficio);
			return oficio;
		} catch (Exception e) {
			logger.error("Ocorreu um erro na camada de banco de dados e um rollback foi executado.",e);
			throw new SGIException("Ocorreu um erro inesperado e sua solicitação não pode ser concluída. Favor contactar o administrador do sistema.", SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<ProcessoAdministrativoDocumento> findAllDocumentosAnaliseTecnicaByProcesso(ProcessoAdministrativo processoAdministrativo){
		try {
			return dao .<ProcessoAdministrativoDocumento> runNamedQuery("ProcessoAdministrativoDocumento.findAllDocumentosAnaliseTecnicaByProcesso")
					.setParam("anexoAnalise", true)
					.setParam("processoAdministrativo", processoAdministrativo)
					.getResultList();
		} catch (SGIException e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		
	}
	
	@Override
	public ProcessoAdministrativo cancelar(ProcessoAdministrativo model) throws SGIException {
		try {
			model.setDataCancelamento(new Date());
			model.setSituacaoProcesso(SituacaoProcesso.CANCELADO);
			model = super.save(model);
			return model;
		} catch (SGIException e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public void verificaSePodeCriarPendenciasSegundoLimiteDeOficio(ProcessoAdministrativo model) throws SGIException {
		List<OficioPendencia> listOficioPendencias = oficioPendenciaBO
				.findAllByProcessoAdministrativoDiferenteSituacao(model,
						EnumSet.of(SituacaoOficioPendencia.CANCELADO,SituacaoOficioPendencia.ABERTO));
		
		tipoProcessoAdministrativoBO.isValidLimiteOficio(model.getTipoProcesso());
		if(listOficioPendencias.size() >= model.getTipoProcesso().getLimiteOficio()){
			throw new SGIException("Não podem ser criadas novas pendências para esse processo, "
					+ "pois o mesmo já alcançou o limite de "+model.getTipoProcesso().getLimiteOficio()+" ofícios enviados.", SGIException.Level.WARNING);
		}
	}
	
	@Override
	public ProcessoAdministrativoCondicionanteEspecifica saveCondicionanteEspecifica(ProcessoAdministrativo model, ProcessoAdministrativoCondicionanteEspecifica condicionanteEspecifica){
		if(!condicionanteEspecifica.isPersistent()){
			condicionanteEspecifica.setDataCriacao(new Date());
		}
		condicionanteEspecifica.setProcessoAdministrativo(model);
		condicionanteEspecifica.setNumero(getNumeroCondicionanteEspecifica(model));
		if (condicionanteEspecifica.getOrdem() == null) {
			condicionanteEspecifica.setOrdem(condicionanteEspecifica.getNumero());
		}
		return condicionanteEspecificaBO.save(condicionanteEspecifica);
	}
	
	@Override
	public int getNumeroCondicionanteEspecifica(ProcessoAdministrativo model){
		int numero = 1;
		for(ProcessoAdministrativoCondicionanteEspecifica c: getCondicionanteEspecificasByProcessoAdministrativo(model)){
			c.setNumero(numero++);
			c = dao.update(c);
		}
		return numero;
	}
	
	@Override
	public List<ProcessoAdministrativoCondicionanteEspecifica> getCondicionanteEspecificasByProcessoAdministrativo(ProcessoAdministrativo model){
		try {
			return dao .<ProcessoAdministrativoCondicionanteEspecifica> runNamedQuery("ProcessoAdministrativoCondicionanteEspecifica.findAllByProcesso")
					.setParam("processo", model)
					.getResultList();
		} catch (SGIException e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		
	}

	@Override
	public void deleteProcessoAdministrativoParticipe(ProcessoAdministrativo model) {
		deleteProcessoAdministrativoParticipes(model);
	}

	@Override
	public List<ProcessoAdministrativoDocumento> getDocumentosCancelamentoCAR(ProcessoAdministrativo model) throws SGIException {
		try {
			return dao.<ProcessoAdministrativoDocumento> runNamedQuery("ProcessoAdministrativoDocumento.findAllByProcessoAdministrativoAndCodigoDocumentoCANCCAR")
					.setParam("processoAdministrativo", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

}
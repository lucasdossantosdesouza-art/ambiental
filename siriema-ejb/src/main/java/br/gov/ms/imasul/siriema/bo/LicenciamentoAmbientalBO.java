package br.gov.ms.imasul.siriema.bo;

import br.com.nexen.xfweb.mail.XMail;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.exception.FalhaEnvioEmailException;
import br.gov.ms.imasul.siriema.mail.MailSenderUtil;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.BaseQuery;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;

import javax.ejb.EJB;
import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import javax.persistence.PersistenceException;
import javax.persistence.RollbackException;
import javax.validation.ConstraintViolationException;
import java.util.*;

/**
 *
 */
@Default
@Stateless
@LocalBean
public class LicenciamentoAmbientalBO extends BaseBO<LicenciamentoAmbiental> {

	@EJB IOficioPendenciaBO oficioPendenciaBO;

	@EJB
	IProcessoAdministrativoBO processoAdministrativoBO;

	@EJB
	IProcessoAdministrativoPendenciaBO processoAdministrativoPendenciaBO;

	@EJB ITipoProcessoAdministrativoBO tipoProcessoAdministrativoBO;

	@EJB ICentroInformacaoBO centroInformacaoBO;

	@Inject
	private CaminhoBO caminhoBO;

	@EJB IEtapaBO etapaBO;

	@Inject
	private ProcessoBO processoBO;

	@Inject
	private PessoaProcessoBO pessoaProcessoBO;

	@Inject
	private PendenciaProcessoBO pendenciaProcessoBO;

	@Override
	public LicenciamentoAmbiental save(LicenciamentoAmbiental model) throws SGIException, ConstraintViolationException {
		model.setNumero( model.getProcesso().getNumero().replace( "PRE", "" ) );
		model.setTipoProcesso(findTipoProcessoAdministrativoByCategoria());
		model = super.save(model);
		return model;
	}

	public OficioPendencia saveOficioPendenciaLicenciamentoAmbiental(LicenciamentoAmbiental model, OficioPendencia oficio,
																	 List<ProcessoAdministrativoPendencia> listPendencia, PessoaFisica responsavelCriacao)
			throws SGIException {
		try {

			deletePendenciaAnaliseTecnica(model, oficio, listPendencia);

			oficioPendenciaBO.save((oficio));

			oficio.getProcessoAdministrativoPendencias().clear();

			for(ProcessoAdministrativoPendencia pendencia: listPendencia){
				pendencia.setOficio(oficio);
				if(pendencia.getSituacao() == null ) {
					pendencia.setSituacao(SituacaoPendencia.ABERTA);
				}
				pendencia = processoAdministrativoPendenciaBO.registrarPendenciaAnaliseTecnica(pendencia, model, responsavelCriacao);
				oficio.getProcessoAdministrativoPendencias().add(pendencia);
			}

			oficio = oficioPendenciaBO.save(oficio);

			return oficio;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIException(e.getMessage(), Level.ERROR);
		}
	}

	private void deletePendenciaAnaliseTecnica(LicenciamentoAmbiental model, OficioPendencia oficio, List<ProcessoAdministrativoPendencia> listPendencia) {
		if(oficio.isPersistent()){
			List<ProcessoAdministrativoPendencia> pendencias = oficioPendenciaBO.getListProcessoAdministrativoPendencia(oficio);

			pendencias.removeAll(listPendencia);

			for(ProcessoAdministrativoPendencia p : pendencias){
				dao.delete(p);
				if(oficio.getProcessoAdministrativoPendencias() != null){
					oficio.getProcessoAdministrativoPendencias().remove(p);
				}
			}
		}
	}

	public LicenciamentoAmbiental findByNumero(String numero) throws SGIException {
		try {
			return dao.<LicenciamentoAmbiental> runNamedQuery("LicenciamentoAmbiental.findByNumeroProcesso")
					.setParam("numero", numero).getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	public LicenciamentoAmbiental findByIdProcesso(Integer idProcesso) throws SGIException {
		try {
			return dao.<LicenciamentoAmbiental> runNamedQuery("LicenciamentoAmbiental.findByIdProcesso")
					.setParam("idProcesso", idProcesso).getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	private TipoProcessoAdministrativo findTipoProcessoAdministrativoByCategoria() {
		List<TipoProcessoAdministrativo> listTPA = new ArrayList<TipoProcessoAdministrativo>();
		listTPA.addAll(tipoProcessoAdministrativoBO.findByCategoria(EnumSet
				.of(CategoriaProcessoAdministrativo.LICENCIAMENTO_AMBIENTAL)));


		if (!listTPA.isEmpty()) {
			return listTPA.get(0);
		} else {
			throw new SGIException(
					"Não foi encontrado um Tipo de Processo Administrativo configurado "
							+ "para essa categoria de Processo Administrativo.",
					SGIException.Level.ERROR);
		}
	}

	public void responderOficioPendencia(OficioPendencia model) {
		LicenciamentoAmbiental licenciamentoAmbiental = (LicenciamentoAmbiental) model.getProcessoAdministrativo();
		licenciamentoAmbiental.setBloqueadoEdicao(Boolean.TRUE);
//		save(licenciamentoAmbiental);

		List<OficioPendencia> oficios = oficioPendenciaBO.findAllByProcessoAdministrativo(model.getProcessoAdministrativo());
		for (OficioPendencia oficioPendencia : oficios) {
			if (SituacaoOficioPendencia.ENVIADO.equals(oficioPendencia.getSituacao())) {
				oficioPendencia.setSituacao(SituacaoOficioPendencia.RESPONDIDO);
				oficioPendencia.getProcessoAdministrativoPendencias();
				((LicenciamentoAmbiental)oficioPendencia.getProcessoAdministrativo()).setBloqueadoEdicao(Boolean.TRUE);
				oficioPendenciaBO.save(oficioPendencia);

				for(ProcessoAdministrativoPendencia pendencia : model.getProcessoAdministrativoPendencias()){
					if (TipoPendenciaProcessoAdministrativo.ANALISE_TECNICA.equals(pendencia.getTipo())
							&& SituacaoPendencia.ABERTA.equals(pendencia.getSituacao())) {
						pendencia.setSituacao(SituacaoPendencia.RESOLVIDA);
						pendencia.setDataFinalizacao(new Date());
						processoAdministrativoPendenciaBO.save(pendencia);
					}
				}
			}
		}

		pendenciaProcessoBO.updateInformacoesProcessoDocumento(licenciamentoAmbiental.getProcesso().getPkProcesso());
	}

	public OficioPendencia encerrarOficioPendenciaLicenciamentoAmbiental(LicenciamentoAmbiental model, OficioPendencia oficio) throws SGIException{
		try {
			tipoProcessoAdministrativoBO.isValidLimiteOficio(model.getTipoProcesso());
			if(oficioPendenciaBO.findAllByProcessoAdministrativoDiferenteSituacao(model, EnumSet.of(SituacaoOficioPendencia.CANCELADO)).size() >= model.getTipoProcesso().getLimiteOficio()
					&& oficio.getSituacao().equals(SituacaoOficioPendencia.NAO_ATENDIDO)){
				model.setJustificativaCancelamento("Arquivamento realizado automaticamente pelo sistema devido ao Não cumprimento do último Ofício de pendência, limite definido em resolução específica.");

				model = (LicenciamentoAmbiental) processoAdministrativoBO.cancelar(model);

				oficio.setProcessoAdministrativo(model);

			}
			oficio = oficioPendenciaBO.save(oficio);

			return oficio;
		} catch (RollbackException e) {
			logger.error("Ocorreu um erro na camada de banco de dados e um rollback foi executado.",e);
			throw new SGIException("Ocorreu um erro inesperado e sua solicitação Não pode ser concluída.", SGIException.Level.ERROR);
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro na camada de banco de dados e um rollback foi executado.",e);
			throw new SGIException("Ocorreu um erro inesperado e sua solicitação Não pode ser concluída.", SGIException.Level.ERROR);
		}
	}

	public void enviaEmailParticipesLicenciamentoAmbiental(List<ProcessoAdministrativoParticipe> participes, LicenciamentoAmbiental model, String path) throws FalhaEnvioEmailException {
		try {
			for (ProcessoAdministrativoParticipe participe : participes) {
				enviaEmailLicenciamentoAmbiental(participe.getPessoa(), model, path);
			}
		} catch (Exception e) {
			throw new FalhaEnvioEmailException(
					"Não foi possível enviar o e-mail de confirmação. Favor contatar o administrador do sistema.");
		}
	}

	private void enviaEmailLicenciamentoAmbiental(Pessoa pessoa, LicenciamentoAmbiental model, String path) throws FalhaEnvioEmailException{
		try{
			if (pessoa.getEmail() == null || pessoa.getEmail().isEmpty()) {
				logger.error("E-mail Não encontrado!");
				return;
			}
			MailSenderUtil mail = new MailSenderUtil("","");

			String messageTemplate = mail.templateFromFile(path);

			Map<String, Object> map = new HashMap<String, Object>();
			map.put("PESSOA.NOME", pessoa.getNomePessoa());
			map.put("LICENCIAMENTOAMBIENTAL.NUMERO", model.getNumero().toString());
			map.put("PESSOA.EMAIL", pessoa.getEmail());
			map.put("SERVER.HOST", mail.getHostName());

			// Prepara o texto e template do e-mail
			String messageBody = XMail.transformMailTemplate(messageTemplate,map);

			mail.addEmail(pessoa.getEmail());
			mail.setSubject("ÓRGÃO AMBIENTAL - CAR");
			mail.setMessage(messageBody);
			mail.send();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FalhaEnvioEmailException(
					"Ocorreu um erro durante o envio do e-mail de confirmação para o endereão "
							+ "<" + (pessoa != null ? pessoa.getEmail() : "INCORRETO") + "> .");
		}
	}

	public void arquivaLicenciamento(String remoteAddress, OficioPendencia oficioPendencia) throws Exception {
		Date novaData = new Date();
		Processo processo = processoBO.findById(Processo.class, ((LicenciamentoAmbiental)oficioPendencia.getProcessoAdministrativo()).getProcesso().getPkProcesso());

		Caminho caminho = new Caminho();
		caminho.setHost( remoteAddress );
		caminho.setComentario( "Arquivado automaticamente por Não cumprir o último Ofício de pendência." );
		caminho.setPublico( 1 );
		caminho.setProcesso( processo );
		caminho.setCentroInformacao(centroInformacaoBO.findBySigla("CAT"));
		caminho.setEtapa(etapaBO.findEtapaByNomeAndFluxo("Arquivamento/Indeferimento", 1)); //Arquivamento
		caminho.setDataEntrada( novaData );
		caminho.setStatusEncaminhamento( Caminho.StatusEncaminhamento.ACEITO );
		caminho.setCaminhoAnterior( processo.getCaminho() );
		caminhoBO.save(caminho);

		/**
		 * Atualiza o caminho anterior
		 */
		Caminho caminhoAnterior = processo.getCaminho();
		caminhoAnterior.setDataSaida( new Date() );
		caminhoBO.save(caminhoAnterior);

		processo.setCaminho(caminho);
		processo = processoBO.save(processo);

		processoBO.evictPersistenceCache(processo.getId());
	}

	public List<OficioPendencia> findOficioPendenciaBySituacao(SituacaoOficioPendencia situacao){
		try {
			List<Etapa> etapas = etapaBO.findEtapasByNome("Arquivamento");
			etapas.addAll(etapaBO.findEtapasByNome("Arquivamento/Indeferimento"));
			String sql = "SELECT oficioPendencias FROM LicenciamentoAmbiental licenciamentoAmbiental" +
					" JOIN  licenciamentoAmbiental.oficioPendencias oficioPendencias" +
					" JOIN  licenciamentoAmbiental.processo processo" +
					" JOIN  processo.caminho caminho" +
					" JOIN  caminho.etapa etapa" +
					" WHERE " +
					" oficioPendencias.situacao = :situacao" +
					" AND caminho.etapa not in :etapaArquivamento";
			BaseQuery<OficioPendencia> query = dao.<OficioPendencia> runQuery(sql);
			query.setParam("situacao", situacao);
			query.setParam("etapaArquivamento", etapas);

			return query.getResultList();
		} catch (SGIException e) {
			throw new SGIException("Falha na consulta de declarações.",Level.INFO);
		}
	}

	public void enviarEmailLicenciamentoAmbiental(LicenciamentoAmbiental licenciamentoAmbiental, OficioPendencia model) throws FalhaEnvioEmailException {
		List<PessoaProcesso> pessoas = pessoaProcessoBO.findPessoaProcessoByProcesso(licenciamentoAmbiental.getProcesso());
		List<ProcessoAdministrativoParticipe> processoAdministrativoParticipes = new ArrayList<>();
		ProcessoAdministrativoParticipe processoAdministrativoParticipe = null;
		for (PessoaProcesso pessoaProcesso : pessoas){
			processoAdministrativoParticipe = new ProcessoAdministrativoParticipe();
			processoAdministrativoParticipe.setPessoa(pessoaProcesso.getPessoa());
			processoAdministrativoParticipes.add(processoAdministrativoParticipe);
		}

		enviaEmailParticipesLicenciamentoAmbiental(processoAdministrativoParticipes,
				(LicenciamentoAmbiental) model.getProcessoAdministrativo(), "gpla/templates/arquivarLicenciamentoAmbiental.html");
	}
}
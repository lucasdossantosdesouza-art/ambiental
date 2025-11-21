package br.gov.ms.imasul.siriema.bo;

import java.util.Calendar;
import java.util.Date;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.persistence.PersistenceException;
import javax.persistence.RollbackException;

import br.com.nexen.xfweb.mail.XMail;
import br.gov.ms.imasul.siriema.domain.CategoriaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.domain.SituacaoOficioPendencia;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.exception.FalhaEnvioEmailException;
import br.gov.ms.imasul.siriema.mail.MailSenderUtil;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.dao.query.DefaultSorting;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Default
@Stateless(name = "OficioPendenciaBO")
@Local(IOficioPendenciaBO.class)
public class OficioPendenciaBO extends BaseBO<OficioPendencia> implements IOficioPendenciaBO {
	
	@EJB ITipoProcessoAdministrativoBO tipoProcessoAdministrativoBO;
	@EJB ISequenciaBO sequenciaBO;
	
	@EJB
	private IProcessoAdministrativoBO processoAdministrativoBO;

	
	private String geraNumeroOficioPendencia(CategoriaProcessoAdministrativo categoria) throws SGIException {
		return sequenciaBO.getNextValue("OficioPendencia." + categoria + ".numero", '0', 7);
	}
	
	@Override
	public OficioPendencia newInstance(ProcessoAdministrativo processo, PessoaFisica responsavelCriacao) throws SGIException {
		if (processo == null 
			|| processo.getTipoProcesso() == null
			|| processo.getTipoProcesso().getCategoria() == null) {
			throw new SGIErrorException("Pelo menos um dos parâmetros passados é vazio.");
		}
		
		OficioPendencia model = new OficioPendencia(processo);
		model.setNumero(geraNumeroOficioPendencia(processo.getTipoProcesso().getCategoria()));
		model.setPrazo(processo.getTipoProcesso().getPrazo());
		model.setResponsavelCriacao(responsavelCriacao);
		return model;
	}
	
	/**
	 * 
	 */
	@Override
	public List<OficioPendencia> findAllByProcessoAdministrativo(ProcessoAdministrativo processo) throws SGIException {
		try {
			return dao.<OficioPendencia> runNamedQuery("OficioPendencia.findAllByProcessoAdministrativo")
						.setParam("processoAdministrativo", processo).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<OficioPendencia> findAllByProcessoAdministrativoAndSituacao(ProcessoAdministrativo processoAdministrativo, 
			SituacaoOficioPendencia situacaoOficioPendencia) throws SGIErrorException {
		Map<String, Object> filters = new HashMap<String, Object>();
		filters.put("processoAdministrativo", processoAdministrativo);
		filters.put("situacao", situacaoOficioPendencia);
		
		return dao.findAllByFilter(OficioPendencia.class, filters, new DefaultSorting(), new DefaultPaging());
	}
	
	@Override
	public OficioPendencia findOneByProcessoAdministrativoAndSituacao(ProcessoAdministrativo processoAdministrativo, 
			SituacaoOficioPendencia situacaoOficioPendencia) throws SGIErrorException {
		Map<String, Object> filters = new HashMap<String, Object>();
		filters.put("processoAdministrativo", processoAdministrativo);
		filters.put("situacao", situacaoOficioPendencia);
		
		return dao.findOneByFilter(OficioPendencia.class, filters);
	}
	
	@Override
	public List<OficioPendencia> findAllByProcessoAdministrativoDiferenteSituacao(ProcessoAdministrativo processo, EnumSet<SituacaoOficioPendencia> situacao) throws SGIException {
		try {
			return dao.<OficioPendencia> runNamedQuery("OficioPendencia.findAllByProcessoAdministrativoDiferenteSituacao")
						.setParam("processoAdministrativo", processo)
						.setParam("situacao", situacao).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public OficioPendencia findLastByProcessoAdministrativo(ProcessoAdministrativo processo) throws SGIException {
		try {
			return dao.<OficioPendencia> runNamedQuery("OficioPendencia.findLastByProcessoAdministrativo")
						.setParam("processoAdministrativo", processo)
						.setFirstResult(0)
						.setMaxResults(1)
						.getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	
	@Override
	public OficioPendencia findLastByProcessoAdministrativoSituacao(ProcessoAdministrativo processo,SituacaoOficioPendencia situacao) throws SGIException {
		try {
			return dao.<OficioPendencia> runNamedQuery("OficioPendencia.findLastByProcessoAdministrativoSituacao")
						.setParam("processoAdministrativo", processo)
						.setParam("situacao", situacao)
						.setFirstResult(0)
						.setMaxResults(1)
						.getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public OficioPendencia save(OficioPendencia model, PessoaFisica responsavelCriacao) throws SGIException{
		
		setupOficioPendencia(model, model.getProcessoAdministrativo(), responsavelCriacao);
		
		model = super.save(model);
		
		if(model.getDataVencimento() == null){
			geraDataVencimento(model, model.getProcessoAdministrativo().getTipoProcesso().getPrazo());
		}
	
		return model; 
	}
	
	@Override
	public OficioPendencia save(OficioPendencia model, 
			List<ProcessoAdministrativoPendencia> listPendencia) throws SGIException{
		try {
			
			model = save(model);
			insertPendencias(model, listPendencia);
			
			return model;
		} catch (RollbackException e) {
			logger.error("Ocorreu um erro na camada de banco de dados e um rollback foi executado.",e);
			throw new SGIException("Ocorreu um erro inesperado e sua solicitação não pode ser concluída.", SGIException.Level.ERROR);
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro na camada de banco de dados e um rollback foi executado.",e);
			throw new SGIException("Ocorreu um erro inesperado e sua solicitação não pode ser concluída.", SGIException.Level.ERROR);
		}
	}
	
	@Override
	public void geraDataVencimento(OficioPendencia model, Integer prazoOficio) {
		if(model.getDataEnvio() != null && prazoOficio != null){
			model.setDataVencimento(DateUtil.add(model.getDataEnvio(), prazoOficio, Calendar.DAY_OF_MONTH));
		}
	}

	@Override
	public void atualizaDataVencimento(OficioPendencia model, Integer prazoOficio) {
		if(model.getDataRecebimento() != null && prazoOficio != null){
			model.setDataVencimento(DateUtil.add(model.getDataRecebimento(), prazoOficio, Calendar.DAY_OF_MONTH));
		}
	}

	private void insertPendencias(OficioPendencia model, List<ProcessoAdministrativoPendencia> list) throws SGIException {
		deletePendencias(model);
		
		for (ProcessoAdministrativoPendencia item : list) {
			item.setOficio(model);
	        if (!model.getProcessoAdministrativoPendencias().contains(item)) {
	        	model.getProcessoAdministrativoPendencias().add(item);
	        }
		}
	}
	
	private void deletePendencias(OficioPendencia model) throws SGIException {
		try {
			dao.deleteCollection(model, ProcessoAdministrativoPendencia.class);
		} catch (Exception e) {
			logger.debug("Erro ao excluir Processo Administrativo Pendência.",e);
			throw new SGIException("Erro ao excluir Pendências.", SGIException.Level.ERROR);
		}
		model.getProcessoAdministrativoPendencias().clear();
	}
	
	@Override
	public void enviaEmailParticipes(List<ProcessoAdministrativoParticipe> participes, Map<String, Object> campos, String subject, String path)throws FalhaEnvioEmailException{
		try{
			for(ProcessoAdministrativoParticipe participe : participes){
				MailSenderUtil mail = new MailSenderUtil("","");
				
				String messageTemplate = mail.templateFromFile(path);
				
				campos.put("PESSOA.NOME", participe.getPessoa().getNomePessoa());
				campos.put("PESSOA.EMAIL", participe.getPessoa().getEmail());
				campos.put("SERVER.HOST", mail.getHostName());
	
				// Prepara o texto e template do e-mail
				String messageBody = XMail.transformMailTemplate(messageTemplate,campos);
				
				mail.addEmail(participe.getPessoa().getEmail());
				mail.setSubject(subject);
				mail.setMessage(messageBody);
				mail.send();
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FalhaEnvioEmailException(
					"Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.");
		}
	}
	
	@Override
	public List<ProcessoAdministrativoPendencia> getListProcessoAdministrativoPendencia(OficioPendencia model) throws SGIException {
		try {
			Map<String, Object> filters = new HashMap<String, Object>();
			filters.put("oficio", model);
			return dao.findAllByFilter(ProcessoAdministrativoPendencia.class, filters, new DefaultSorting().asc("ordem"), new DefaultPaging());
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public OficioPendencia setupOficioPendencia(OficioPendencia model ,ProcessoAdministrativo processoAdministrativo, PessoaFisica responsavelCriacao){
		model.setProcessoAdministrativo(processoAdministrativo);
		if(!model.isPersistent()){
			model.setDataCriacao(new Date());
			model.setNumero(geraNumeroOficioPendencia(processoAdministrativo.getCategoria()));
			model.setResponsavelCriacao(responsavelCriacao);
			model.setSituacao(SituacaoOficioPendencia.ABERTO);
		}
		
		model.setPrazo(processoAdministrativo.getTipoProcesso().getPrazo());
		return model;
	}
	
	@Override
	public OficioPendencia enviaOficio(OficioPendencia model, ProcessoAdministrativo processoAdministrativo, PessoaFisica responsavelCriacao, CAR carBloqueio){
		try {
			if(carBloqueio != null){
				processoAdministrativoBO.save(carBloqueio);
			}
			Date dataAtual = new Date();
			model.setDataEnvio(dataAtual);
			model.setDataRecebimento(dataAtual);

			model.setResponsavelEnvio(responsavelCriacao);
			model.setSituacao(SituacaoOficioPendencia.ENVIADO);
			model.setProcessoAdministrativo(processoAdministrativoBO.save(processoAdministrativo));

			if(model.getDataVencimento() == null){
				geraDataVencimento(model, model.getProcessoAdministrativo().getTipoProcesso().getPrazo());
			}
			model = save(model);
			
			dao.flush();
			return model;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIException("Ocorreu um erro ao enviar os ofício de pendência.", SGIException.Level.ERROR);
		}
	}
	
	@Override
	public Integer getOrdem(OficioPendencia model){
		int ordemFinal = 1;
		if(model.isPersistent()){
			List<ProcessoAdministrativoPendencia> listPendencias = getListProcessoAdministrativoPendencia(model);
			ordemFinal = setaERetornaOrdemMaxima(listPendencias);
			for(ProcessoAdministrativoPendencia p: listPendencias){
				dao.update(p);
			}
		}
		return ordemFinal;	
	}

	@Override
	public int setaERetornaOrdemMaxima(List<ProcessoAdministrativoPendencia> listPendencia){
		int ordem = 0;
		for(; ordem < listPendencia.size(); ordem++){
			listPendencia.get(ordem).setOrdem(ordem+1);
		}
		return (ordem +1);
	}
	
	@Override
	public OficioPendencia novoOficioPendenciaAnaliseSegundoLimiteOficio(ProcessoAdministrativo processoAdministrativo, PessoaFisica responsavelCriacao) {
		EnumSet<SituacaoOficioPendencia> situacoesIncluidas = EnumSet.allOf(SituacaoOficioPendencia.class);
		situacoesIncluidas.remove(SituacaoOficioPendencia.CANCELADO);
		
		List<OficioPendencia> oficiosEncerrados = processoAdministrativoBO.findOficioPendenciaBySituacao(processoAdministrativo, situacoesIncluidas);
		tipoProcessoAdministrativoBO.isValidLimiteOficio(processoAdministrativo.getTipoProcesso());
		if (oficiosEncerrados.size() >= processoAdministrativo.getTipoProcesso().getLimiteOficio()) {
			throw new SGIErrorException("O limite máximo de " + processoAdministrativo.getTipoProcesso().getLimiteOficio() + " ofícios de pendências "
										+ "impede a criação de um novo ofício de pendência para este processo CAR.");
		}
		
		OficioPendencia oficioPendencia = newInstance(processoAdministrativo, responsavelCriacao);
		oficioPendencia = save(oficioPendencia);
		return oficioPendencia;
	}
	
	@Override
	public Boolean possuiuOficiosEnviados(ProcessoAdministrativo model){
		return possuiOficioComSituacoes(findAllByProcessoAdministrativo(model), EnumSet.of(SituacaoOficioPendencia.RESOLVIDO, SituacaoOficioPendencia.RESPONDIDO));
	}
	
	public Boolean possuiOficioComSituacoes(List<OficioPendencia> oficios, EnumSet<SituacaoOficioPendencia> situacoes){
		for(OficioPendencia oficio: oficios){
			if(situacoes.contains(oficio.getSituacao())){
				return true;
			}
		}
		return false;
	}

	public List<OficioPendencia> findOficioPendenciaEnviadoByProcesso(Integer processo) {

		try {
			return dao.<OficioPendencia> runNamedQuery("LicenciamentoAmbiental.findOficioPendenciaEnviadoByProcesso")
					.setParam("idProcesso", processo)
					.getResultList();

		}catch (Exception e){
			throw  new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
}
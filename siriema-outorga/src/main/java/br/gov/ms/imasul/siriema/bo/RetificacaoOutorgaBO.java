package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.CodigoPapel;
import br.gov.ms.imasul.siriema.domain.SituacaoOutorga;
import br.gov.ms.imasul.siriema.domain.SituacaoTramitacao;
import br.gov.ms.imasul.siriema.domain.TipoTramitacao;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.imasul.siriema.util.SerializationUtil;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.entity.IBaseEntity;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.apache.commons.beanutils.PropertyUtils;
import org.apache.commons.lang.ArrayUtils;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.*;

@Default
@Stateless(name = "RetificacaoOutorgaBO")
@Local(IRetificacaoOutorgaBO.class)
public class RetificacaoOutorgaBO extends BaseBO<Outorga> implements IRetificacaoOutorgaBO {
	
	private final Class<?>[] toBeCopied = {};
	private final Class<?>[] toBeCleared = {Tramitacao.class};
	private final Class<?>[] classesBidirectional = {Tramitacao.class};
	
	@EJB IProcessoOutorgaBO processoOutorgaBO;
	@EJB IDocumentoBO documentoBO;
	@EJB ITramitacaoBO tramitacaoBO;
	@EJB IProcessoAdministrativoBO processoAdministrativoBO;
	@EJB IAnaliseOutorgaBO analiseOutorgaBO;
	@EJB IPessoaBO pessoaBO;
	@EJB IProcessoAdministrativoParticipeBO  processoAdministrativoParticipeBO;
	@EJB IDeclaracaoUsoBO declaracaoUsoBO;
	@EJB IProcessoAdministrativoDocumentoBO processoAdministrativoDocumentoBO;
	@Inject PapelBO papelBO;



	@Override
	public void snapshot(Outorga outorga, Pessoa pessoaLogada) throws SGIException {

		copiarDados(outorga, null, pessoaLogada);

		dao.flush();
	}

	@Override
	public void snapshotTransferenciaProcessoTransferido(Outorga outorgaTransferida, Outorga outorgaTransferencia,Pessoa pessoaLoggedIn) throws SGIException {
		resetParticipesEDocumentos(outorgaTransferida, outorgaTransferencia, pessoaLoggedIn);

	}

	@Override
	public void snapshotTransferenciaProcessoRenovado(Outorga model,Pessoa pessoaLoggedIn) throws SGIException {
		resetParticipesEDocumentosRenovacao(model.getProcessoOutorgaRenovacao(), model, pessoaLoggedIn);

	}

	private void copiarDados(Outorga outorgaOriginal, Outorga outorgaTransferencia, Pessoa pessoaLogada) throws SGIException {
		Outorga outorgaClone = SerializationUtil.clone(outorgaOriginal);

		if (outorgaTransferencia != null) {
			resetFieldsTransferencia(outorgaOriginal, outorgaClone);
		} else {
			resetFields(outorgaOriginal, outorgaClone, pessoaLogada);
		}

		for (IBaseEntity e : copyReferences(outorgaOriginal, outorgaClone, toBeCopied)) {
			dao.insert(e);
		}

		clearCollections(outorgaOriginal, outorgaClone, toBeCleared);

		Map<String, Object> bidirectional = new HashMap<String, Object>();

		/**
		 * Extrai os objetos de relacionamentos bidirecionais, para persisti-los posteriormente
		 * */
		extractObjectsBidirectional(outorgaClone, bidirectional, classesBidirectional);

		dao.getEntityManager().merge(outorgaClone);

	}

	private void resetParticipesEDocumentos(Outorga outorgaPreRequisito, Outorga outorgaTransferencia, Pessoa novoRequerente) {
		copiaListaDeDocumentos(outorgaPreRequisito, outorgaTransferencia);

		//Copiar os participes da transferencia salvo o requerente anterior
		copiaListaDeParticipes(outorgaPreRequisito, outorgaTransferencia);

		novoRequerenteDeclaracaoUso(outorgaPreRequisito, outorgaTransferencia);

		criaTramitacaoProcessoOutorgaTransferido(outorgaPreRequisito, novoRequerente);

		processoOutorgaBO.save(outorgaPreRequisito);
	}

	private void resetParticipesEDocumentosRenovacao(Outorga outorgaPreRequisito, Outorga outorgaRenovacao, Pessoa novoRequerente) {
		copiaListaDeDocumentosProcessoRenovacao(outorgaPreRequisito, outorgaRenovacao);

		//Copiar os participes da Renovacao salvo o requerente anterior
		copiaListaDeParticipesRenovacao(outorgaPreRequisito, outorgaRenovacao);

		criaTramitacaoProcessoOutorgaRenovacao(outorgaPreRequisito, novoRequerente);

		processoOutorgaBO.save(outorgaPreRequisito);
	}

	private void copiaListaDeDocumentos(Outorga outorgaPreRequisito, Outorga outorgaModel) {
		Pessoa requerenteOutorgaAnterior = outorgaPreRequisito.getRequerente();
		List<Documento> documentosPessoa =  documentoBO.getDocumentosRequeridosPessoa();

		//Limpar lista de participes

		outorgaPreRequisito.getProcessoAdministrativoParticipes().clear();

		//Limpar lista de Documentos de Participes
		Iterator<ProcessoAdministrativoDocumento> iterator = outorgaPreRequisito.getProcessoAdministrativoDocumentos().iterator();
		while (iterator.hasNext()) {
			ProcessoAdministrativoDocumento processoAdministrativoDocumento = iterator.next();
			if (documentosPessoa.contains(processoAdministrativoDocumento.getDocumento())) { //documentsPessoa
				iterator.remove();
			}
		}

		//Copiar os documentos dos requerentes do processo anterior para os documentos dos requerentes da transferência
		List<ProcessoAdministrativoDocumento> processoAdministrativoDocumentos = new ArrayList<>();
		for (ProcessoAdministrativoDocumento processoAdministrativoDocumento : outorgaModel.getProcessoAdministrativoDocumentos()) {
			if (!requerenteOutorgaAnterior.equals(processoAdministrativoDocumento.getPessoa()) && documentosPessoa.contains(processoAdministrativoDocumento.getDocumento())) {
				processoAdministrativoDocumentos.add(resetFieldsDocumentosParticipe(SerializationUtil.clone(processoAdministrativoDocumento), outorgaPreRequisito, processoAdministrativoDocumento.getPessoa()));
			}
		}
		outorgaPreRequisito.getProcessoAdministrativoDocumentos().addAll(processoAdministrativoDocumentos);
	}

	private void copiaListaDeDocumentosProcessoRenovacao(Outorga processoOriginal, Outorga outorgaRenovacao) {
		processoOriginal.getProcessoAdministrativoParticipes().clear();

		Pessoa requerenteOutorgaAnterior = processoOriginal.getRequerente();
		List<Documento> documentosPessoa =  documentoBO.getDocumentosRequeridosPessoa();
		List<ProcessoAdministrativoParticipe> participesProcessoOriginal = processoAdministrativoBO.getProcessoAdministrativoParticipes(processoOriginal);


		//REMOVE DOCUMENTOS DE PARTICIPES DO PROCESSO ANTERIOR
		if (!participesProcessoOriginal.isEmpty()) {
			for (ProcessoAdministrativoParticipe participe : participesProcessoOriginal) {

				List<ProcessoAdministrativoDocumento> documentos =
						processoAdministrativoDocumentoBO.findAllByProcessoAndPessoa(processoOriginal, participe.getPessoa());

				List<ProcessoAdministrativoDocumento> processoAdministrativoDocumentosParticipesAnterior = new ArrayList<>();

				for (ProcessoAdministrativoDocumento documentoPParticipesPprocessoAnterior : processoOriginal.getProcessoAdministrativoDocumentos()) {
					if (documentos.contains(documentoPParticipesPprocessoAnterior)) {
						processoAdministrativoDocumentosParticipesAnterior.add(documentoPParticipesPprocessoAnterior);
					}
				}
				processoOriginal.getProcessoAdministrativoDocumentos().removeAll(processoAdministrativoDocumentosParticipesAnterior);
				dao.deleteFromList(documentos);
			}
		}
		dao.deleteFromList(participesProcessoOriginal);


		//ADICIONA DOCUMENTOS DE PARTICIPES DO PROCESSO RENOVACAO PARA O PROCESSO ANTERIOR
		List<ProcessoAdministrativoDocumento> processoAdministrativoDocumentos = new ArrayList<>();
		for (ProcessoAdministrativoDocumento processoAdministrativoDocumento : outorgaRenovacao.getProcessoAdministrativoDocumentos()) {
			if (!requerenteOutorgaAnterior.equals(processoAdministrativoDocumento.getPessoa()) && documentosPessoa.contains(processoAdministrativoDocumento.getDocumento())) {
				processoAdministrativoDocumentos.add(resetFieldsDocumentosParticipe(SerializationUtil.clone(processoAdministrativoDocumento), processoOriginal, processoAdministrativoDocumento.getPessoa()));
			}
		}
		processoAdministrativoDocumentoBO.saveAll(processoAdministrativoDocumentos);

	}

	private void copiaListaDeParticipes(Outorga outorgaAnterior, Outorga outorgaTransferencia) {
		processoAdministrativoParticipeBO.deleteProcessoAdministrativoParticipes(outorgaAnterior.getProcessoAdministrativoParticipes());
		dao.flush();
		List<ProcessoAdministrativoParticipe> processoAdministrativoParticipes = new ArrayList<>();
		for (ProcessoAdministrativoParticipe processoAdministrativoParticipe : outorgaTransferencia.getProcessoAdministrativoParticipes()) {
			if (!CodigoPapel.REQUERENTE.getValue().equals(processoAdministrativoParticipe.getPapel().getCodigo())) {
				Outorga outorga = analiseOutorgaBO.findById(Outorga.class,
						processoAdministrativoParticipe.getProcessoAdministrativo().getId());
				ProcessoAdministrativoParticipe participe = new ProcessoAdministrativoParticipe();
				participe.setProcessoAdministrativo(outorga.getProcessoOutorgaTransferido());

				if(processoAdministrativoParticipe.getPapel().getCodigo().equals(CodigoPapel.REQUERENTE_TRANSFERENCIA.getValue())){
					participe.setPapel(papelBO.getRequerente());
				}else if(processoAdministrativoParticipe.getPapel().getCodigo().equals(CodigoPapel.PROCURADOR.getValue())) {
					participe.setPapel(papelBO.getProcurador());
				}else if(processoAdministrativoParticipe.getPapel().getCodigo().equals(CodigoPapel.RESPONSAVEL_TECNICO.getValue())){
					participe.setPapel(papelBO.getResponsavelTecnico());
				}
				participe.setPessoa(pessoaBO.findById(Pessoa.class, processoAdministrativoParticipe.getPessoa().getId()));
				outorgaAnterior.getProcessoAdministrativoParticipes().add(participe);
			}
		}
	}

	private void copiaListaDeParticipesRenovacao(Outorga processoOriginal, Outorga processoRenovacao) {

		for (ProcessoAdministrativoParticipe processoAdministrativoParticipe : processoRenovacao.getProcessoAdministrativoParticipes()) {
				Outorga outorga = analiseOutorgaBO.findById(Outorga.class,processoAdministrativoParticipe.getProcessoAdministrativo().getId());
				ProcessoAdministrativoParticipe participe = new ProcessoAdministrativoParticipe();
				participe.setProcessoAdministrativo(outorga.getProcessoOutorgaRenovacao());

				if(processoAdministrativoParticipe.getPapel().getCodigo().equals(CodigoPapel.REQUERENTE.getValue())){
					participe.setPapel(papelBO.getRequerente());
				}else if(processoAdministrativoParticipe.getPapel().getCodigo().equals(CodigoPapel.RESPONSAVEL_TECNICO.getValue())){
					participe.setPapel(papelBO.getResponsavelTecnico());
				}else{
					participe.setPapel(papelBO.getProcurador());
				}
				participe.setPessoa(pessoaBO.findById(Pessoa.class, processoAdministrativoParticipe.getPessoa().getId()));

				processoOriginal.getProcessoAdministrativoParticipes().add(participe);
				processoAdministrativoParticipeBO.save(participe);
			}
	}

	private void novoRequerenteDeclaracaoUso(Outorga outorgaAnterior, Outorga outorgaTransferencia){
		for (ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso : outorgaAnterior.getOutorgaDeclaracoesUso()) {
			for(ProcessoAdministrativoParticipe participe: outorgaTransferencia.getProcessoAdministrativoParticipes()){
				if (participe.getPapel().equals(papelBO.getRequerenteTransferencia())){
					processoOutorgaDeclaracaoUso.getDeclaracaoUso().setRequerente(participe.getPessoa());
				}
			}
		}
	}

	private void criaTramitacaoProcessoOutorgaTransferido(Outorga outorgaTransferenciaInicial, Pessoa pessoaLoggedIn) {
		Tramitacao tramitacao = new Tramitacao();

		tramitacao.setComentario("TRAMITAÇÃO AUTOMÁTICA GERADA PELO SISTEMA ORIGINADA PELO DEFERIMENTO DE UM PROCESSO DE TRANSFERÊNCIA DE OUTORGA");
		tramitacao.setDataCriacao(new Date());
		tramitacao.setPublico(false);
		tramitacao.setDataAceite(new Date());
		tramitacao.setAntecessora(outorgaTransferenciaInicial.getTramitacaoAtual());

		for (Etapa etapa: outorgaTransferenciaInicial.getTipoProcesso().getFluxo().getEtapas()) {
			if (etapa.getNome().equalsIgnoreCase("Validação Gerencial")){
				tramitacao.setEtapa(etapa);
				break;
			}
		}

		tramitacao.setTecnico((PessoaFisica) pessoaLoggedIn);
		tramitacao.setCentroInformacao(((PessoaFisica) pessoaLoggedIn).getPropriedadesTecnico().getCentroInformacao());
		tramitacao.setTipo(TipoTramitacao.NORMAL);
		tramitacao.setSituacao(SituacaoTramitacao.ACEITO);
		tramitacao.setProcessoAdministrativo(outorgaTransferenciaInicial);
		outorgaTransferenciaInicial.setTramitacaoAtual(tramitacao);
		tramitacaoBO.save(tramitacao);
	}

	private void criaTramitacaoProcessoOutorgaRenovacao(Outorga outorgaTransferenciaInicial, Pessoa pessoaLoggedIn) {
		Tramitacao tramitacao = new Tramitacao();

		tramitacao.setComentario("TRAMITAÇÃO AUTOMÁTICA GERADA PELO SISTEMA ORIGINADA PELO DEFERIMENTO DE UM PROCESSO DE RENOVAÇÃO DE OUTORGA");
		tramitacao.setDataCriacao(new Date());
		tramitacao.setPublico(false);
		tramitacao.setDataAceite(new Date());
		tramitacao.setAntecessora(outorgaTransferenciaInicial.getTramitacaoAtual());

		for (Etapa etapa: outorgaTransferenciaInicial.getTipoProcesso().getFluxo().getEtapas()) {
			if (etapa.getNome().equalsIgnoreCase("Validação Gerencial")){
				tramitacao.setEtapa(etapa);
				break;
			}
		}

		tramitacao.setTecnico((PessoaFisica) pessoaLoggedIn);
		tramitacao.setCentroInformacao(((PessoaFisica) pessoaLoggedIn).getPropriedadesTecnico().getCentroInformacao());
		tramitacao.setTipo(TipoTramitacao.NORMAL);
		tramitacao.setSituacao(SituacaoTramitacao.ACEITO);
		tramitacao.setProcessoAdministrativo(outorgaTransferenciaInicial);
		outorgaTransferenciaInicial.setTramitacaoAtual(tramitacao);
		tramitacaoBO.save(tramitacao);
	}

	private void resetFields(Outorga base, Outorga copy, Pessoa pessoaLogada) {
		try {
			ObjectUtil.deepResetID(copy);
			PropertyUtils.setProperty(copy, "referencia", base);
			PropertyUtils.setProperty(copy, "dataCriacao", new Date());
			PropertyUtils.setProperty(copy, "situacaoOutorga", SituacaoOutorga.RETIFICADO);
			PropertyUtils.setProperty(copy, "dataRetificacao", new Date());
			PropertyUtils.setProperty(copy, "responsavelRetificacao", pessoaLogada);
			PropertyUtils.setProperty(copy, "abertoRetificacao", false);
		} catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException  e) {
			logger.error(e);
			throw new SGIErrorException("Ocorreu um erro ao redefinir o valor de um atributo da entidade.");
		} catch (Exception e) {
			logger.error(e);
		}
	}

	private void resetFieldsTransferencia(Outorga base, Outorga copy) {
		try {
			ObjectUtil.deepResetID(copy);
			PropertyUtils.setProperty(copy, "referencia", base);
			PropertyUtils.setProperty(copy, "dataCriacao", new Date());
			PropertyUtils.setProperty(copy, "situacaoOutorga", SituacaoOutorga.TRANSFERIDO);
			PropertyUtils.setProperty(copy, "dataRetificacao", new Date());
			PropertyUtils.setProperty(copy, "abertoRetificacao", false);

		} catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException  e) {
			logger.error(e);
			throw new SGIErrorException("Ocorreu um erro ao redefinir o valor de um atributo da entidade.");
		} catch (Exception e) {
			logger.error(e);
		}
	}

	private ProcessoAdministrativoParticipe resetFieldsParticipeTransferencia(ProcessoAdministrativoParticipe copy, ProcessoAdministrativo processoAdministrativo,  Papel papel) {
		try {
			ObjectUtil.deepResetID(copy);
			PropertyUtils.setProperty(copy, "processoAdministrativo", processoAdministrativo);
			if (CodigoPapel.REQUERENTE_TRANSFERENCIA.getValue().equals(papel.getCodigo())) {
				PropertyUtils.setProperty(copy, "papel", papelBO.getRequerente());
			}
			return copy;
		} catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException  e) {
			logger.error(e);
			throw new SGIErrorException("Ocorreu um erro ao redefinir o valor de um atributo da entidade.");
		} catch (Exception e) {
			logger.error(e);
		}
		return copy;
	}

	private ProcessoAdministrativoDocumento resetFieldsDocumentosParticipe(ProcessoAdministrativoDocumento copy, ProcessoAdministrativo processoAdministrativo, Pessoa pessoa) {
		try {
			ObjectUtil.deepResetID(copy);
			PropertyUtils.setProperty(copy, "processoAdministrativo", processoAdministrativo);
			PropertyUtils.setProperty(copy, "pessoa", pessoa);
			return copy;
		} catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException  e) {
			logger.error(e);
			throw new SGIErrorException("Ocorreu um erro ao redefinir o valor de um atributo da entidade.");
		} catch (Exception e) {
			logger.error(e);
		}
		return copy;
	}

	private List<IBaseEntity> copyReferences(IBaseEntity base, IBaseEntity copy, Class<?>[] referencesTypes) {
		List<IBaseEntity> toBePersisted = new ArrayList<IBaseEntity>();
		
		try {
			for (Field f : ObjectUtil.getDeclaredFields(base.getClass())) {
				if (ArrayUtils.contains(referencesTypes, f.getType())
						&& f.get(base) != null) {
					IBaseEntity e = SerializationUtil.clone((IBaseEntity) f.get(base));
					ObjectUtil.deepResetID(e);
					f.set(copy, e);
					toBePersisted.add(e);
				}
			}
		} catch (Exception e) {
			logger.error(e);
		}
		
		return toBePersisted;
	}
	
	private void clearCollections(IBaseEntity base, IBaseEntity copy, Class<?>[] collectionsParameterizedTypes) {
		try {
			for (Field f : ObjectUtil.getDeclaredFields(base.getClass())) {
				if (f.get(base) instanceof Collection<?>) {
					if(!ObjectUtil.extractTypeArguments(f.getType()).isEmpty()){
						Type t = ObjectUtil.extractTypeArguments(f.getType()).get(0);
						
						if (ArrayUtils.contains(collectionsParameterizedTypes, t)) {
							f.set(copy, null);
						}
					}
				}
			}
		} catch (Exception e) {
			logger.error(e);
		}
	}
	
	private void extractObjectsBidirectional(Outorga outorga, Map<String, Object> bidirectionals, Class<?>[] classesBidirectionals2) {
		try {
			for (Field f : ObjectUtil.getDeclaredFields(outorga.getClass())) {
				if(ArrayUtils.contains(classesBidirectionals2, f.getType())){
					bidirectionals.put(f.getName(), f.get(outorga));
					f.set(outorga, null);
				}
			}
		} catch (Exception e) {
			logger.error(e);
		}
	}

	@Override
	public void setEtapaAtualInSnapshot(Outorga model) throws SGIException {
		Map<String, Object> filters = new HashMap<String, Object>();
		filters.put("referencia", model);
		try {
			List<Outorga> processosRetificados = processoOutorgaBO.findFiltered(Outorga.class, filters, new String[]{"id"});//busca ordenando pelo id
			Outorga copia = processosRetificados.get(processosRetificados.size()-1);//pega o ultimo processo retificado
			Tramitacao tramitacaoAtual = null;
			for(Tramitacao t: copia.getTramitacoes()){
				if(t.getEtapa().equals(model.getTramitacaoAtual().getEtapa())){
					tramitacaoAtual = t;
				}
			}
			
			copia.setTramitacaoAtual(tramitacaoAtual);
			processoOutorgaBO.save(copia);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro ao atualizar o processo retificado.");
		}
	}

}
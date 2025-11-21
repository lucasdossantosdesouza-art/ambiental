package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.SituacaoDeclaracaoUso;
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
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;

@Default
@Stateless(name = "RetificacaoCARBO")
@Local(IRetificacaoCEURHBO.class)
public class RetificacaoCEURHBO extends BaseBO<DeclaracaoUso> implements IRetificacaoCEURHBO {
	
	private final Class<?>[] toBeCopied = { FinalidadeUso.class, PontoInterferencia.class, PessoaFisica.class};
	private final Class<?>[] toBeCleared = { DeclaracaoUsoEmpreendimento.class, ConfiguracaoVazaoCaptacao.class};
	private final Class<?>[] classesBidirectional = {};
	
	@EJB IDeclaracaoUsoBO declaracaoUsoBO;
	
	@Override
	public void snapshot(DeclaracaoUso model, Pessoa pessoaLogada) throws SGIException {
		DeclaracaoUso declaracaoUso = SerializationUtil.clone(model);
		
		resetFields(model, declaracaoUso, pessoaLogada);
		
		for (IBaseEntity e : copyReferences(model, declaracaoUso, toBeCopied)) {
			dao.insertOrUpdate(e);
		}
		
		clearCollections(model, declaracaoUso, toBeCleared);
		Integer versaoBase = 1;

		if (SituacaoDeclaracaoUso.EM_SOLICITACAO.equals(model.getSituacao())) {
			if (model.getReferencia().getVersao() != null)
				versaoBase =  model.getReferencia().getVersao() + 1;
			model.getReferencia().setVersao(versaoBase);
			dao.update(model.getReferencia());
		} else {
			if (model.getVersao() != null)
				versaoBase =  model.getVersao() + 1;
			model.setVersao(versaoBase);
			dao.update(model);
		}

		dao.getEntityManager().persist(declaracaoUso);
	}

	@Override
	public DeclaracaoUso snapshotTransferencia(DeclaracaoUso model, Pessoa novoRequerente) throws SGIException {
		DeclaracaoUso declaracaoUso = SerializationUtil.clone(model);

		resetFieldsTransferencia(model, declaracaoUso);

		for (IBaseEntity e : copyReferences(model, declaracaoUso, toBeCopied)) {
			dao.insert(e);
		}

		clearCollections(model, declaracaoUso, toBeCleared);

		dao.getEntityManager().persist(declaracaoUso);

		Integer versaoBase = model.getVersao() == null ? 1 : model.getVersao() + 1;
		model.setVersao(versaoBase);
		model.setRequerente(novoRequerente);

		dao.update(model);

		return declaracaoUso;

	}

	@Override
	public DeclaracaoUso snapshotDireitoUso(DeclaracaoUso model) throws SGIException {
		DeclaracaoUso declaracaoUso = SerializationUtil.clone(model);

		resetFieldsDireitoUso(model, declaracaoUso);

		for (IBaseEntity e : copyReferences(model, declaracaoUso, toBeCopied)) {
			dao.insert(e);
		}

		clearCollections(model, declaracaoUso, toBeCleared);

		Integer versaoBase = model.getVersao() == null ? 1 : model.getVersao() + 1;
		model.setVersao(versaoBase);

		dao.update(model);

		dao.getEntityManager().persist(declaracaoUso);
		return declaracaoUso;
	}
	
	private void resetFields(DeclaracaoUso base, DeclaracaoUso copy, Pessoa pessoaLogada) {
		resetFieldsBase(base, copy, pessoaLogada);
		if (SituacaoDeclaracaoUso.EM_SOLICITACAO.equals(base.getSituacao())) {
			try {
				Integer versao = base.getReferencia().getVersao() == null ? 0 : base.getReferencia().getVersao();
				PropertyUtils.setProperty(copy, "versao", versao);
			} catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException  e) {
				logger.error(e);
				throw new SGIErrorException("Ocorreu um erro ao redefinir o valor de um atributo da entidade.");
			} catch (Exception e) {
				logger.error(e);
			}
		}
	}

	private void resetFieldsTransferencia(DeclaracaoUso base, DeclaracaoUso copy) {
		resetFieldsBase(base, copy, null);
		try {
			PropertyUtils.setProperty(copy, "situacao", SituacaoDeclaracaoUso.TRANSFERIDA);
			PropertyUtils.setProperty(copy, "dataRetificacao", null);
		} catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException  e) {
			logger.error(e);
			throw new SGIErrorException("Ocorreu um erro ao redefinir o valor de um atributo da entidade.");
		} catch (Exception e) {
			logger.error(e);
		}
	}

	private void resetFieldsDireitoUso(DeclaracaoUso base, DeclaracaoUso copy) {
		resetFieldsBase(base, copy, null);
		try {
			PropertyUtils.setProperty(copy, "situacao", SituacaoDeclaracaoUso.EM_SOLICITACAO);
			PropertyUtils.setProperty(copy, "dataRetificacao", null);
		} catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException  e) {
			logger.error(e);
			throw new SGIErrorException("Ocorreu um erro ao redefinir o valor de um atributo da entidade.");
		} catch (Exception e) {
			logger.error(e);
		}
	}

	private void resetFieldsBase(DeclaracaoUso base, DeclaracaoUso copy, Pessoa pessoaLogada) {
		try {
			ObjectUtil.deepResetID(copy);
			PropertyUtils.setProperty(copy, "referencia", base);
			PropertyUtils.setProperty(copy, "dataCriacao", new Date());
			PropertyUtils.setProperty(copy, "situacao", SituacaoDeclaracaoUso.RETIFICADA);
			PropertyUtils.setProperty(copy, "dataRetificacao", new Date());
			PropertyUtils.setProperty(copy, "responsavelRetificacao", pessoaLogada);

			Integer versao = base.getVersao() == null ? 0 : base.getVersao();

			PropertyUtils.setProperty(copy, "versao", versao);
			PropertyUtils.setProperty(copy, "pontoInterferencia", null);
			PropertyUtils.setProperty(copy, "finalidadeUso", null);

		} catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException  e) {
			logger.error(e);
			throw new SGIErrorException("Ocorreu um erro ao redefinir o valor de um atributo da entidade.");
		} catch (Exception e) {
			logger.error(e);
		}
	}

	private List<IBaseEntity> copyReferences(IBaseEntity base, IBaseEntity copy, Class<?>[] referencesTypes) {
		List<IBaseEntity> toBePersisted = new ArrayList<IBaseEntity>();
		
		try {
			for (Field f : ObjectUtil.getDeclaredFields(base.getClass())) {
				if (ArrayUtils.contains(referencesTypes, f.getType())
						&& f.get(base) != null) {
					IBaseEntity e = SerializationUtil.clone((IBaseEntity) f.get(base));
					if(!(e instanceof Pessoa)){
						ObjectUtil.deepResetID(e);
						f.set(copy, e);
						toBePersisted.add(e);
					}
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
}

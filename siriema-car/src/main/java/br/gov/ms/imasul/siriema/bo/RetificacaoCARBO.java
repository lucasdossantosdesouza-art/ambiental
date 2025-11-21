package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.client.MicroServiceGeoCarAreaImovelClient;
import br.gov.ms.imasul.siriema.domain.SituacaoCar;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.imasul.siriema.util.SerializationUtil;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.entity.IBaseEntity;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.apache.commons.beanutils.PropertyUtils;
import org.apache.commons.lang.ArrayUtils;
import org.codehaus.jettison.json.JSONArray;
import org.json.simple.JSONObject;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.*;

@Default
@Stateless(name = "RetificacaoCARBO")
@Local(IRetificacaoCARBO.class)
public class RetificacaoCARBO extends BaseBO<CAR> implements IRetificacaoCARBO {
	
	private final Class<?>[] toBeCopied = { Imovel.class, TermoAjusteConduta.class, SobreposicaoAreaImovel.class, RegularizacaoPassivoApp.class, RegularizacaoPassivoRL.class };
	private final Class<?>[] toBeCleared = { ConflitoPerimetroCar.class, Tramitacao.class};
	private final Class<?>[] classesBidirectional = {Tramitacao.class};
	
	@EJB
	ICarBO carBO;

	@EJB
	ITramitacaoBO tramitacaoBO;

	@Override
	public CAR snapshot(CAR model, PessoaFisica pessoaLogada) throws SGIException {
		CAR car= SerializationUtil.clone(model);
		
		resetFields(model, car, pessoaLogada);

		copyReferences(model, car, toBeCopied);

		clearCollections(model, car, toBeCleared);
		
		Map<String, Object> bidirectional = new HashMap<>();
		
		/**
		 * Extrai os objetos de relacionamentos bidirecionais, para persisti-los posteriormente
		 * */
		extractObjectsBidirectional(car, bidirectional);

		car= carBO.save(car);
		dao.flush();
		/**
		 * Seta novamente os objetos de relacionamentos bidirecionais, para persisti-los posteriormente
		 * */
		setProcessoAdministrativoInTramitacaoList(car, bidirectional);
		setObjectsBidirectional(car, bidirectional);

		car= carBO.save(car);

		retificar(model, car, carBO.getAreaImoveis(model), carBO.getAreaImoveis(car));

		snapshotGeorreferenciamento(model, car);

		return model;
	}

	public void retificar(CAR oldCar, CAR newCar, List<AreaImovel> listAreaImovelOfOldCar, List<AreaImovel> listAreaImovelOfNewCar){
		try {
			JSONObject json = new JSONObject();
			JSONArray jsonArray = new JSONArray();

			for(int count = 0 ; count < listAreaImovelOfOldCar.size();count++){
				int oldClasse = listAreaImovelOfOldCar.get(count).getClasse().getCodigo();
				int newId = listAreaImovelOfNewCar.get(count).getId();

				JSONObject temp = new JSONObject();
				temp.put("classe", oldClasse);
				temp.put("idCar", newId);
				temp.put("oldCar", oldCar.getId());
				temp.put("newCar", newCar.getId());
				jsonArray.put( temp );
			}
			new MicroServiceGeoCarAreaImovelClient().retificar(jsonArray);

		}catch (Exception e) {
			throw new SGIErrorException(
					"Ocorreu um erro ao realizar a Retificação dos dados desse CAR na base de dados georreferenciada.");
		}
	}

	@Override
	public void snapshotGeorreferenciamento(CAR carEmRetificacao, CAR carRetificado) {
		EtapaGeorreferenciamentoCAR etapaGeorreferenciamentoModel = carBO.getEtapaGeorreferenciamento(carEmRetificacao);
		EtapaGeorreferenciamentoCAR etapaGeorreferenciamentoCar = SerializationUtil.clone(etapaGeorreferenciamentoModel);
		String[] resetFields = {"id", "car"};
		resetAttrBean(etapaGeorreferenciamentoCar, resetFields);
		etapaGeorreferenciamentoCar.setCar(carRetificado);

		dao.insertOrUpdate(etapaGeorreferenciamentoCar);
	}

	private void setProcessoAdministrativoInTramitacaoList(CAR car, Map<String, Object> bidirectional) {
		if (bidirectional.get("tramitacoes") != null){
			try {
				List<Tramitacao> tramitacaos = (List<Tramitacao>) bidirectional.get("tramitacoes");
				Collections.sort(tramitacaos, new Comparator<Tramitacao>() {
					@Override public int compare(Tramitacao p1, Tramitacao p2) {
						return p1.getDataCriacao().compareTo(p2.getDataCriacao()); // Ascending
					}

				});

				for (Tramitacao tramitacao : tramitacaos) {
					tramitacao.setProcessoAdministrativo(car);
					tramitacaoBO.saveAndCommit(tramitacao);
				}
				car.setTramitacoes(tramitacaos);
			}catch (Exception e){
				e.printStackTrace();
			}
		}
	}

	private void resetFields(CAR base, CAR copy, PessoaFisica pessoaLogada) {
		try {
			ObjectUtil.deepResetID(copy);
			PropertyUtils.setProperty(copy, "referencia", base);
			PropertyUtils.setProperty(copy, "dataCriacao", new Date());
			PropertyUtils.setProperty(copy, "situacaoCar", SituacaoCar.RETIFICADO);
			PropertyUtils.setProperty(copy, "dataRetificacao", new Date());
			PropertyUtils.setProperty(copy, "responsavelRetificacao", pessoaLogada);
			PropertyUtils.setProperty(copy, "abertoRetificacao", false);
			PropertyUtils.setProperty(copy, "codigoSeguranca", null);
			PropertyUtils.setProperty(copy, "ativo", false); 
			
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
	
	private void extractObjectsBidirectional(CAR car, Map<String, Object> bidirectionals) {
		try {
			for (Field f : ObjectUtil.getDeclaredFields(car.getClass())) {
				if(ArrayUtils.contains(classesBidirectional, f.getType())){
					bidirectionals.put(f.getName(), f.get(car));
					f.set(car, null);
				}
				if (f.getType() == ClassUtil.<List<Object>>castClass(List.class)){
					extractListObjectBidirecional(f, car, bidirectionals);
				}
			}
		} catch (Exception e) {
			logger.error(e);
		}
	}

	private void extractListObjectBidirecional(Field f, CAR car, Map<String, Object> bidirectionals) {
		for (Class c : classesBidirectional) {
			try {
				if (c == ((List) f.get(car)).get(0).getClass()) {
					bidirectionals.put(f.getName(), f.get(car));
					f.set(car, null);
				}
			}catch (Exception e){
				logger.debug(f.getType() + " no casting " + e);
			}
		}
	}

	private void setObjectsBidirectional(CAR car, Map<String, Object> bidirectionals) {
		try {
			for (Field f : ObjectUtil.getDeclaredFields(car.getClass())) {
				if(bidirectionals.containsKey(f.getName()) && !f.getName().equals("tramitacoes")){
					f.set(car, bidirectionals.get(f.getName()));
				}
			}
		} catch (Exception e) {
			logger.error(e);
		}
	}

	public static final class ClassUtil {
		@SuppressWarnings("unchecked")
		static <T> Class<T> castClass(Class<?> aClass) {
			return (Class<T>)aClass;
		}
	}

	@Override
	public CAR snapshotTrocaDocumentoMatricula(CAR model, PessoaFisica pessoaLogada, List<DocumentoPropriedadeImovel> documentoPropriedadeImovelList) throws SGIException {
		CAR car= SerializationUtil.clone(model);

		resetFields(model, car, pessoaLogada);

		for (IBaseEntity e : copyReferences(model, car, toBeCopied)) {
			dao.insertOrUpdate(e);
			dao.flush();
		}

		clearCollections(model, car, toBeCleared);

		Map<String, Object> bidirectional = new HashMap<>();

		/**
		 * Extrai os objetos de relacionamentos bidirecionais, para persisti-los posteriormente
		 * */
		extractObjectsBidirectional(car, bidirectional);

		car= carBO.save(car);
		dao.flush();
		/**
		 * Seta novamente os objetos de relacionamentos bidirecionais, para persisti-los posteriormente
		 * */
		setProcessoAdministrativoInTramitacaoList(car, bidirectional);
		setObjectsBidirectional(car, bidirectional);
		model.getDocumentoPropriedadeImoveis().clear();
		model.getDocumentoPropriedadeImoveis().addAll(documentoPropriedadeImovelList);

		car = carBO.saveAndCommit(car);
		dao.flush();

		retificar(model, car, carBO.getAreaImoveis(model), carBO.getAreaImoveis(car));

		snapshotGeorreferenciamento(model, car);

		return model;
	}
}


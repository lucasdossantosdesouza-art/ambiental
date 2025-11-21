package br.gov.ms.imasul.siriema.bo;

import br.com.common.util.CollectionUtil;
import br.gov.ms.imasul.siriema.domain.SituacaoCar;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.ConflitoPerimetroCar;
import br.gov.ms.imasul.siriema.repository.CarRepository;
import br.gov.ms.imasul.siriema.repository.ConflitoPerimetroCarRepository;
import br.gov.ms.imasul.siriema.util.GeoUtil;
import br.gov.ms.imasul.siriema.util.HttpUtil;
import br.gov.ms.imasul.siriema.wrapper.CarConflitoWrapper;
import br.gov.ms.sgi.crud.bo.BaseBO;
import com.google.gson.Gson;
import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.inject.Inject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static br.gov.ms.imasul.siriema.client.HostClient.HOSTGEO;

@Stateless
@LocalBean
public class ConflitoPerimetroCarBO extends BaseBO<ConflitoPerimetroCar> {

	@Inject
	private CarRepository carRepository;
	
	@Inject
	private ConflitoPerimetroCarRepository conflitoPerimetroCarRepository;

	org.json.simple.JSONObject json = null;

	Gson gson = new Gson();

	private List<ConflitoPerimetroCar> getConflitosPerimetroByCarConflitante(CAR carConflitante) throws Exception{
		return conflitoPerimetroCarRepository.getConflitosPerimetroByCARConflitante(carConflitante);
	}

	public List<CarConflitoWrapper> findJsonCARsConflitantes(Integer idCar) throws Exception {
		json = new org.json.simple.JSONObject();
		json.put("car", idCar);

		HttpResponse httpResponse = new HttpUtil().executePost(String.valueOf(HOSTGEO + "/carareaimovel/findCARsConflitantes"), json);

		String jsonResponse = new String(EntityUtils.toString(httpResponse.getEntity(), "UTF-8"));

		List<CarConflitoWrapper> carsConflitosWrapper = Arrays.asList(new Gson().fromJson(jsonResponse, CarConflitoWrapper[].class));

		for (CarConflitoWrapper carConflitoWrapper : carsConflitosWrapper) {
			if(carConflitoWrapper.getConflito() != null){
				if(carConflitoWrapper.getConflito()!=null &&
						carConflitoWrapper.getConflito().getGeometry() == null){
					carConflitoWrapper.getConflito().setGeometry(new GeoUtil().getGeometry(carConflitoWrapper.getConflito().getGeometryStr()));
				}
			}
		}
		return carsConflitosWrapper;
	}

	public List<ConflitoPerimetroCar> verificaConflitosAnteriores(CAR car) throws Throwable{
		List<ConflitoPerimetroCar> conflitos = getConflitosPerimetroByCarConflitante(car);
		
		for (ConflitoPerimetroCar conflitoPerimetroCar : conflitos) {
			removeConflito(conflitoPerimetroCar.getCAR(), car);
		}
		
		return conflitos;
	}


	public List<ConflitoPerimetroCar> convertJsonToConflitoPerimetroCar(CAR car, List<CarConflitoWrapper> conflitosWrapper)
			throws Throwable {

		List<ConflitoPerimetroCar> list = new ArrayList<ConflitoPerimetroCar>();

		if (!CollectionUtil.ehNuloOuVazio(conflitosWrapper)) {
			for (CarConflitoWrapper carConflitoWrapper : conflitosWrapper) {
				CAR carConflitante = carRepository.findById(carConflitoWrapper.getConflito().getCar());

				ConflitoPerimetroCar conflito = new ConflitoPerimetroCar(car, carConflitante);
				list.add(conflito);
//				No postpone tem mais validacoes e são adicionados 2 objetos conflito. Um para conflitado e outro conflitante.
			}

		}
		return list;
	}

	public boolean verificaSeExisteConflitos(CAR car) throws Exception {
		
		List<ConflitoPerimetroCar> conflitos = conflitoPerimetroCarRepository.getConflitosPerimetroByCAR(car);
		
		if(conflitos.isEmpty()) return false;
		
		return true;
	}
	
	public List<ConflitoPerimetroCar> createListConflitoPerimetroCarByConflitos(List<ConflitoPerimetroCar> list) {
		List<ConflitoPerimetroCar> listConflitoPerimetro = new ArrayList<ConflitoPerimetroCar>();

		for (ConflitoPerimetroCar conflitoPerimetroCar : list) {
			if (SituacaoCar.PENDENTE.equals(conflitoPerimetroCar.getCAR().getSituacaoCar())) {
				listConflitoPerimetro.add(new ConflitoPerimetroCar(conflitoPerimetroCar.getCAR(), conflitoPerimetroCar.getCarConflitante()));
			}

			if (SituacaoCar.PENDENTE.equals(conflitoPerimetroCar.getCarConflitante().getSituacaoCar())) {
				listConflitoPerimetro.add(new ConflitoPerimetroCar(conflitoPerimetroCar.getCarConflitante(), conflitoPerimetroCar.getCAR()));
			}
		}
		
		return listConflitoPerimetro;
	}
	
	public void processaSituacoesCarsConflitantes(List<ConflitoPerimetroCar> conflitos, CAR carCadastrante) {
		Boolean conflitoEntreCertificadosINCRA = false;
		Boolean cadastranteCertificadoEmTodosOsConflitos = true;

		for(ConflitoPerimetroCar conflito : conflitos) {
			
			/*
			 * Verifica se a parte conflitante do Imovel cadastrante é certificada pelo INCRA.
			 */
			if(conflito.getCarConflitante().getCarCadastranteCertificadoINCRA()) {
				
				/*
				 * Se pelo menos um CAR conflitante for certificado pelo INCRA O CAR Cadastrante fica Pendente.
				 */
				if(conflito.getCarConflitante().getCarConflitanteCertificadoINCRA()) {
					conflitoEntreCertificadosINCRA = true;
				}
				
				conflito.getCarConflitante().setSituacaoCar(SituacaoCar.PENDENTE);
				conflito.getCarConflitante().setSobrePosicaoAreaTotal(true);
			} else {
				cadastranteCertificadoEmTodosOsConflitos = false;
				if(!conflito.getCarConflitante().getCarConflitanteCertificadoINCRA()) {
					conflito.getCarConflitante().setSituacaoCar(SituacaoCar.PENDENTE);
					conflito.getCarConflitante().setSobrePosicaoAreaTotal(true);
				}
			}
		}
		
		/*
		 * Se houve algum conflito em que tanto o Cadastrante quanto o Conflitante foram Certificados ou algum conflito 
		 * em que o cadastrante não é certificado o cadastrante é PENDENTE. Caso contrario o CAR cadastrante fica INSCRITO.
		 */
		if(conflitoEntreCertificadosINCRA || !cadastranteCertificadoEmTodosOsConflitos) {
			carCadastrante.setSituacaoCar(SituacaoCar.PENDENTE);
			carCadastrante.setSobrePosicaoAreaTotal(true);
		} else {
			carCadastrante.setSituacaoCar(SituacaoCar.INSCRITO);
			carCadastrante.setSobrePosicaoAreaTotal(false);
		}
	}

	private void removeConflito(CAR carConflitado, CAR carConflitante)
			throws Exception {
		ConflitoPerimetroCar conflito = conflitoPerimetroCarRepository.getConflitoPerimetroByCARAndCARConflitante(
				carConflitado, carConflitante);
		delete(conflito);
	}
}
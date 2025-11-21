package br.gov.ms.imasul.siriema.bo.rule;

import java.util.List;

import br.gov.ms.imasul.siriema.domain.TipoConflito;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.ConflitoPerimetroCar;
import br.gov.ms.imasul.siriema.repository.ConflitoPerimetroCarRepository;

public class RegraConflitoNaoCertificadoComNaoCertificado extends BaseRegraConflito {

	public RegraConflitoNaoCertificadoComNaoCertificado(ConflitoPerimetroCarRepository repository) {
		super(repository);
	}

	@Override
	public CAR execute(CAR model) {
		try {
			this.model = model;

			preencheListaDeConflitosByTipoConflitoAndCar(model, TipoConflito.NAO_CERTIFICADO_COM_NAO_CERTIFICADO);

			if (listaConflito != null && !listaConflito.isEmpty()) {
				processaConflitosCAR(listaConflito);
			}

		} catch (Exception e) {
			e.printStackTrace();
			return this.model;
		}
		return this.model;
	}

	public void processaConflitosCAR(List<ConflitoPerimetroCar> listaConflito) {
		for (ConflitoPerimetroCar conflito : listaConflito) {
			//Tratando Regra dos 25 Metros. Se maior que 0 o conflito existe fora da tolerância.
			if (conflito.getAreaConflito() > 0) {
				criaPendencia(conflito);
			} else {
				//Caso a sobreposição seja menor que 25 Metros, validar a regra de tolerância de percentual de área.
				double areaConflito = conflito.getAreaConflitoSemBuffer();
				if (considerarConflito(conflito.getCAR(), conflito.getCarConflitante(), areaConflito)) {
					criaPendencia(conflito);
				} else {
					apagaConflitos(conflito);
				}
			}
		}
	}

	public boolean considerarConflito(CAR car, CAR conflitante, Double areaConflito) {
		if (deveConsiderarConflito(car, areaConflito) || deveConsiderarConflito(conflitante, areaConflito)) {
			return true;
		}
		return false;
	}

	public void criaPendencia(ConflitoPerimetroCar conflito) {
		setCARsParaPendente(conflito);
		criaPendenciaDeConflito(conflito.getCAR());
		criaPendenciaDeConflito(conflito.getCarConflitante());
	}
	
	public boolean deveConsiderarConflito(CAR car, double areaConflito) {
		double quantidadeModulosFiscais = car.getImovel().getQuantidadeModuloFiscal();
		double areaTotalImovel = conflitoRepository.getAreaTotalImovel(car);
		return deveConsiderarConflito(areaTotalImovel, quantidadeModulosFiscais, areaConflito);
	}

	public boolean deveConsiderarConflito(double areaImovel, double quantidadeModulosImovel, double areaConflito) {
		return !(areaConflito <= getPorcentagemAreaByModulosFiscais(areaImovel, quantidadeModulosImovel));
	}

	public Double getPorcentagemAreaByModulosFiscais(double areaImovel, double modulosFiscais) {
		if (modulosFiscais <= 4) {
			return areaImovel * 0.1;
		} else if (modulosFiscais > 4 && modulosFiscais <= 15) {
			return areaImovel * 0.04;
		} else {
			return areaImovel * 0.03;
		}
	}
	
	public void setRepository(ConflitoPerimetroCarRepository repository) {
		this.conflitoRepository = repository;
	}
}

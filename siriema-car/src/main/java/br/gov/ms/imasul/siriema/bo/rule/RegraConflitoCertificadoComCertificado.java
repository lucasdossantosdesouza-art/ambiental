package br.gov.ms.imasul.siriema.bo.rule;

import java.util.List;

import br.gov.ms.imasul.siriema.domain.TipoConflito;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.ConflitoPerimetroCar;
import br.gov.ms.imasul.siriema.repository.ConflitoPerimetroCarRepository;

public class RegraConflitoCertificadoComCertificado extends BaseRegraConflito{

	public RegraConflitoCertificadoComCertificado(ConflitoPerimetroCarRepository repository) {
		super(repository);
	}

	@Override
	public CAR execute(CAR car) {
		try {
			this.model = car;
	    	preencheListaDeConflitosByTipoConflitoAndCar(car, TipoConflito.CERTIFICADO_COM_CERTIFICADO);
	    
	    	if(listaConflito != null && !listaConflito.isEmpty()){
	    		processaConflitosCAR(listaConflito);
	    	}	    
		} catch (Exception e) {
			e.printStackTrace();
			return this.model;
		}
		return this.model;
	}

	private void processaConflitosCAR(List<ConflitoPerimetroCar> listaConflito) {
		for(ConflitoPerimetroCar conflitoPerimetroCar: listaConflito){
			
			double areaCAR = conflitoRepository.getAreaTotalImovel(conflitoPerimetroCar.getCAR());
			
			double areaCARConflitante = conflitoRepository.getAreaTotalImovel(conflitoPerimetroCar.getCarConflitante());
			
			if(areaConflitoEhMenorIgualXPorCentoDoMenor(areaCAR, areaCARConflitante, conflitoPerimetroCar.getAreaConflito(), 20)){
				apagaConflitos(conflitoPerimetroCar);
			}else{
				criaPendenciaDeConflito(conflitoPerimetroCar.getCAR());
				criaPendenciaDeConflito(conflitoPerimetroCar.getCarConflitante());
				setCARsParaPendente(conflitoPerimetroCar);
			}
		}
	}
}

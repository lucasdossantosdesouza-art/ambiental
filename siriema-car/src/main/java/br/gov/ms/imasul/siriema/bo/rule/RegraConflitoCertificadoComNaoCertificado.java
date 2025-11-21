package br.gov.ms.imasul.siriema.bo.rule;

import java.util.List;

import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.domain.TipoConflito;
import br.gov.ms.imasul.siriema.entity.AreaImovel;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.ConflitoPerimetroCar;
import br.gov.ms.imasul.siriema.repository.ConflitoPerimetroCarRepository;

public class RegraConflitoCertificadoComNaoCertificado extends BaseRegraConflito{
	
	public RegraConflitoCertificadoComNaoCertificado(ConflitoPerimetroCarRepository repository) {
		super(repository);
	}

	@Override
	public CAR execute(CAR model) {
		this.model = model;
		try {
			if (carCertificadoPeloIncra(model)) {
				preencheListaDeConflitosByTipoConflitoAndCarConflito(model, TipoConflito.NAO_CERTIFICADO_COM_CERTIFICADO);
			}else {
				preencheListaDeConflitosByTipoConflitoAndCar(model, TipoConflito.NAO_CERTIFICADO_COM_CERTIFICADO);
			}
			
			if(listaConflito != null && !listaConflito.isEmpty()){
				processaConflitosCARNaoCertificadoComCertificado(listaConflito);
			}
		} catch (Exception e) {
			e.printStackTrace();
			return this.model;
		}
		return this.model;
	}
	
	private boolean carCertificadoPeloIncra(CAR model) {
//		AreaImovel areaImovel = conflitoRepository.getAreaImovel(model, ClasseAreaImovel.AREA_DO_IMOVEL_CERTIFICADA_PELO_INCRA);
//		if (areaImovel != null) {
//			return true;
//		}
		return false;
	}
	
	public void processaConflitosCARNaoCertificadoComCertificado(List<ConflitoPerimetroCar> listaConflito) {
		for(ConflitoPerimetroCar conflitoPerimetroCar: listaConflito){
			if(conflitoPerimetroCar.getAreaConflito() > 0){
				criaPendenciaDeConflito(conflitoPerimetroCar.getCAR());
				setCARParaPendente(conflitoPerimetroCar.getCAR());
			}else{
				apagaConflitos(conflitoPerimetroCar);
			}
		}
	}

	public void processaConflitosCARCertificadoComNaoCertificado(List<ConflitoPerimetroCar> listaConflito) {
		for(ConflitoPerimetroCar conflitoPerimetroCar: listaConflito){
			if(conflitoPerimetroCar.getAreaConflito() > 0){
				criaPendenciaDeConflito(conflitoPerimetroCar.getCarConflitante());
				setCARParaPendente(conflitoPerimetroCar.getCarConflitante());
			}else{
				apagaConflitos(conflitoPerimetroCar);
			}
		}
	}
	
	public void setRepository(ConflitoPerimetroCarRepository repository) {
		this.conflitoRepository = repository;
	}

}

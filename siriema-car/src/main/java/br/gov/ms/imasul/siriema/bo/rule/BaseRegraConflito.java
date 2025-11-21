package br.gov.ms.imasul.siriema.bo.rule;

import br.gov.ms.imasul.siriema.domain.SituacaoCar;
import br.gov.ms.imasul.siriema.domain.SituacaoPendencia;
import br.gov.ms.imasul.siriema.domain.TipoConflito;
import br.gov.ms.imasul.siriema.domain.TipoPendenciaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.ConflitoPerimetroCar;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoPendencia;
import br.gov.ms.imasul.siriema.repository.ConflitoPerimetroCarRepository;
import br.gov.ms.imasul.siriema.repository.ProcessoAdministrativoPendenciaRepository;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**************************************************************************************************************
 * CLASSE ABSTRATA COM OS MÉTODOS PADRÕES UTILIZADOS EM TODAS AS CLASSES QUE TRATAM DAS REGRAS DE CONFLITO ****
 **************************************************************************************************************/

public abstract class BaseRegraConflito implements IRegra<CAR> {

	/***************************
	 * OBJETOS E ATRIBUTOS
	 *************************/
	public ConflitoPerimetroCarRepository conflitoRepository;

	public ProcessoAdministrativoPendenciaRepository processoAdministrativoPendenciaRepository;

	public List<ConflitoPerimetroCar> listaConflito = new ArrayList<>();

	public CAR model;

	/***************************
	 * CONSTRUTORES
	 *************************/
	public BaseRegraConflito(ConflitoPerimetroCarRepository repository) {
		super();
		this.setConflitoRepository(repository);
		this.processoAdministrativoPendenciaRepository = new ProcessoAdministrativoPendenciaRepository();
	}

	/***************************
	 * METODOS QUE UTILIZAM REPOSITORY
	 *************************/
	public void setCARsParaPendente(ConflitoPerimetroCar conflitoPerimetroCar) {
		setCARParaPendente(conflitoPerimetroCar.getCAR());
		setCARParaPendente(conflitoPerimetroCar.getCarConflitante());
		conflitoRepository.save(conflitoPerimetroCar.getCAR());
		conflitoRepository.save(conflitoPerimetroCar.getCarConflitante());
	}

	public void setCARParaPendente(CAR car) {
		car.setSituacaoCar(SituacaoCar.PENDENTE);
		conflitoRepository.save(car);
		if (car.getId() == model.getId()){
			model = car;
		}
	}

	public void criaPendenciaDeConflito(CAR car) {
		List<ProcessoAdministrativoPendencia> pendenciasConflito = processoAdministrativoPendenciaRepository.getPendenciaByProcessoAdministrativoAndTipo(car,
				TipoPendenciaProcessoAdministrativo.CONFLITO);

		if (pendenciasConflito != null && pendenciasConflito.isEmpty()){
			ProcessoAdministrativoPendencia pendencia = new ProcessoAdministrativoPendencia();
			pendencia.setDataCriacao(new Date());
			pendencia.setProcessoAdministrativo(car);
			pendencia.setTipo(TipoPendenciaProcessoAdministrativo.CONFLITO);
			pendencia.setTitulo("Conflito de sobreposição de Perímetro");
			pendencia.setSituacao(SituacaoPendencia.ABERTA);
			pendencia
					.setDescricao("Pendência gerada automaticamente pelo sistema: foi identificado um conflito de sobreposição de Perímetro "
							+ "com outro Imóvel. Por esse motivo, seu CAR encontra-se Pendente e é necessário "
							+ "que resolva essa pendência para podermos dar prosseguimento na sua análise. "
							+ "Para visualizar o conflito, acesse o Mapa do Imóvel.");

			conflitoRepository.save(pendencia);
			conflitoRepository.flush();
		}
	}

	public void apagaConflitos(ConflitoPerimetroCar conflitoPerimetroCar) {
		try {
			switch (conflitoPerimetroCar.getTipoConflito()) {
			case CERTIFICADO_COM_CERTIFICADO: case NAO_CERTIFICADO_COM_NAO_CERTIFICADO:
				conflitoRepository.removeConflito(conflitoPerimetroCar.getCAR(), conflitoPerimetroCar.getCarConflitante());
				conflitoRepository.removeConflito(conflitoPerimetroCar.getCarConflitante(), conflitoPerimetroCar.getCAR());
				break;
			case CERTIFICADO_COM_NAO_CERTIFICADO: case NAO_CERTIFICADO_COM_CERTIFICADO:
				conflitoRepository.removeConflito(conflitoPerimetroCar.getCAR(), conflitoPerimetroCar.getCarConflitante());
				break;
			default:
				break;
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIException("Ocorreu um erro ao apagar os conflitos anteriores.", Level.ERROR);
		}
	}

	public String preencheListaDeConflitosByTipoConflitoAndCar(CAR model, TipoConflito tipoConflito) {
		try {
			listaConflito.addAll(conflitoRepository.getListConflitoPerimetroByCarAndTipoConflito(model, tipoConflito));
		} catch (Exception e) {
			e.printStackTrace();
			return "Erro ao buscar lista de conflito do CAR";
		}
		return "";
	}

	public String preencheListaDeConflitosByTipoConflitoAndCarConflito(CAR model, TipoConflito tipoConflito) {
		try {
			listaConflito.addAll(conflitoRepository.getListConflitoPerimetroByTipoConflitoAndCarOrCarConflito(model, tipoConflito));
		} catch (Exception e) {
			e.printStackTrace();
			return "Erro ao buscar lista de conflito do CAR";
		}
		return "";
	}

	/***************************
	 * METODOS UTEIS
	 *************************/
	public double getMenorArea(double area1, double area2) {
		return area1 < area2 ? area1 : area2;
	}


	public boolean areaConflitoEhMenorIgualXPorCentoDoMenor(double areaImovel1, double areaImove2, double areaConflito,
			double porcentagem) {

		double menorImovel = getMenorArea(areaImovel1, areaImove2);

		return areaConflito <= (menorImovel * (porcentagem/100));
	}

	/***************************
	 * GETTERS AND SETTERS
	 *************************/
	public ConflitoPerimetroCarRepository getConflitoRepository() {
		return conflitoRepository;
	}

	public void setConflitoRepository(ConflitoPerimetroCarRepository conflitoRepository) {
		this.conflitoRepository = conflitoRepository;
	}

	public CAR getModel() {
		return model;
	}

	public void setModel(CAR model) {
		this.model = model;
	}

}

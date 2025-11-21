package br.gov.ms.imasul.siriema.repository;

import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.domain.SituacaoCar;
import br.gov.ms.imasul.siriema.domain.SituacaoTcraeCar;
import br.gov.ms.imasul.siriema.domain.SituacaoTransacaoMovimentacaoCompensacao;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.dao.query.BaseNativeQuery;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.persistence.NoResultException;
import javax.persistence.PersistenceException;
import java.util.*;

public class CarRepository extends BaseNonEjbBO<CAR> {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public Integer getNextSequenciaCAR(){
		Long numeroSequencia = (Long) dao.getEntityManager()
				.createNamedQuery("CAR.sequenciaCAR")
				.getSingleResult();
		return numeroSequencia.intValue();
	}

	public CAR findById(Integer id){
		try {
			return dao.findById (CAR.class, id);
		} catch (PersistenceException e) {
			logger.error("Ocorreu um erro ao pequisar por id a classe.", e);
			throw new SGIErrorException("Ocorreu um erro ao pequisar por id a classe.");
		}
	}
	
	public List<AlternativaCompensacaoCar> findAlternativasByCarCompensacao(
			CAR car) throws SGIException {
		try {
			return dao.createNamedQuery(
							"AlternativaCompensacaoCar.findAllByCARCompensacao")
					.setParameter("carCompensacao", car)
					.getResultList();
		} catch (Exception e) {
			logger.error(e);
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	/**
	 * 
	 */
	public List<AreaImovel> getAreaImovelByClasseAndCar(CAR model,
			EnumSet<ClasseAreaImovel> setOfClasse) throws SGIException {
		try {
			return dao.createNamedQuery(
							"AreaImovel.findAllByCarEClasse")
					.setParameter("car", model)
					.setParameter("classes", setOfClasse)
					.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	public EtapaGeorreferenciamentoCAR getEtapaGeorreferenciamento(CAR car) throws SGIException {
		try {
			return dao
					.<EtapaGeorreferenciamentoCAR> runNamedQuery(
							"EtapaGeorreferenciamentoCAR.findEtapaGeorreferenciamentoByCAR")
					.setParam("car", car).getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	public CAR findByNumero(String numero) throws SGIException {
		try {
			return dao.<CAR> runNamedQuery("CAR.findByNumero")
					.setParam("numero", numero).getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	public CAR findByNumeroESituacao(String numero,EnumSet<SituacaoCar> situacoesCar) throws SGIException {
		try {
			return dao.<CAR> runNamedQuery("CAR.findByNumeroESituacao")
					.setParam("numero", numero)
					.setParam("situacaoCar", situacoesCar).getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	public CAR findCARByImovel(Imovel imovel) throws SGIException {
		try {
			return dao.<CAR> runNamedQuery("CAR.findByImovel")
					.setParam("imovel", imovel).getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	public List<CAR> findAllDiferenteDeSituacao(EnumSet<SituacaoCar> situacoes)
			throws SGIException {
		try {
			return dao.<CAR> runNamedQuery("CAR.findAllDiferenteDeSituacao")
					.setParam("situacaoCar", situacoes).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	public List<CAR> getCarsRetificado(CAR model) {
		List<CAR> carsRetificados = new ArrayList<CAR>();
		List<ProcessoAdministrativo> processosRetificados = dao
				.<ProcessoAdministrativo> runNamedQuery(
						"ProcessoAdministrativo.findByReferencia")
				.setParam("processoAdministrativo", model).getResultList();
		if (processosRetificados != null && !processosRetificados.isEmpty()) {
			for (ProcessoAdministrativo p : processosRetificados) {
				carsRetificados.add((CAR) p);
			}

			Collections.sort(carsRetificados, new Comparator<CAR>() {
				@Override
				public int compare(CAR o1, CAR o2) {
					return o1.getDataRetificacao().compareTo(
							o2.getDataRetificacao());
				}
			});
		}
		return carsRetificados;
	}

	public List<CAR> getDocumentacaoTCRAECAR() {
		try {
			List<CAR> listDocumentacaoTCRAE = new ArrayList<>();
			BaseNativeQuery query =  dao.runNativeQuery(	"select c.id from f_CAR c "+
					"   join f_MovimentacaoCompensacao mc on c.id = mc.carOrigem_id "+
					"   join f_ContaCorrenteCompensacao cc on c.id = cc.car_id " +
					"   join f_TcraeCar t on cc.TcraeCar_id = t.id " +
					"  where t.situacaoTcraeCar_id = " + SituacaoTcraeCar.DOCUMENTACAORESPONDIDA.getId() + " and c.situacaoCar_id = " + SituacaoCar.APROVADO.getId() +
					" union "+
					"  select c.id from f_CAR c " +
					"   join f_MovimentacaoCompensacao mc on c.id = mc.carDestino_id "+
					"   join f_TransacaoMovimentacaoCompensacao tm on mc.transacaoMovimentacaoCompensacao_id = tm.id "+
					"  where c.situacaoCar_id = " + SituacaoCar.APROVADO.getId() +
					"  and tm.situacaoTransacaoMovimentacaoCompensacao = " + SituacaoTransacaoMovimentacaoCompensacao.DOCUMENTACAORESPONDIDA.getId() +
					"  and mc.razaoCompensacao_id = 1 ");

			for (Object object: query.getResultList()) {
				CAR car = findById(Integer.parseInt(object.toString()));
				listDocumentacaoTCRAE.add(car);
			}

			return listDocumentacaoTCRAE;

		} catch (NoResultException e) {
			logger.error(e.getMessage(), e);
		} catch (Exception e) {
			throw e;
		}
		return null;
	}

    public String getCaminhoTermoCompensacaoReserva(CAR carOrigem, CAR carDestino) {
		try {
			TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao =
				dao.<TransacaoMovimentacaoCompensacao>runNamedQuery("TransacaoMovimentacaoCompensacao.findTransacaoByRazaoAndCarOrigemAndCarDestino")
					.setParam("carOrigem", carOrigem)
					.setParam("carDestino", carDestino)
					.setFirstResult(0)
					.setMaxResults(1)
					.getSingleResult();

			if(transacaoMovimentacaoCompensacao != null) {
			    return transacaoMovimentacaoCompensacao.getCaminhoRelatorioTermoCompensacao();
            }
            return " ";
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}

    }

	public List<ProcessoAdministrativoPendencia> findAllPendeciaDocumentalTcraeByCarNaoFinalizada() {
		try {
			return dao.<ProcessoAdministrativoPendencia> runNamedQuery("CAR.findAllPendeciaDocumentalTcraeByCarNaoFinalizada").getResultList();
		} catch (NoResultException e) {
			logger.error(e.getMessage(), e);
		} catch (Exception e) {
			throw e;
		}
		return null;
	}

    public List<ProcessoAdministrativoPendencia> findAllPendenciaDocumentalTransacaoByCarNaoFinalizada() {
		try {
			return dao.<ProcessoAdministrativoPendencia> runNamedQuery("CAR.findAllPendenciaDocumentalTransacaoByCarNaoFinalizada").getResultList();
		} catch (NoResultException e) {
			logger.error(e.getMessage(), e);
		} catch (Exception e) {
			throw e;
		}
		return null;
    }

	public List<ProcessoAdministrativoPendencia> findAllPendenciaDocumentalCancelamentoTcraeAberta() {
		try {
			return dao.<ProcessoAdministrativoPendencia> runNamedQuery("CAR.findAllPendenciaDocumentalCancelamentoTcraeAberta")
					.getResultList();
		} catch (NoResultException e) {
			logger.error(e.getMessage(), e);
		} catch (Exception e) {
			throw e;
		}
		return null;
	}

    public List<AlternativaCompensacaoCar> findAlternativasCompensacaoCarComSolicitacaoCancelamentoCompensacoes(CAR car) {
		try {
			return dao.<AlternativaCompensacaoCar> runNamedQuery("AlternativaCompensacaoCar.findAlternativasCompensacaoCarComSolicitacaoCancelamentoCompensacoes")
					.setParam("car", car)
					.getResultList();
		} catch (NoResultException e) {
			logger.error(e.getMessage(), e);
		} catch (Exception e) {
			throw e;
		}
		return null;
    }

	public boolean possuiAlternativaCompensacaoCarRLDoacaoDeUC(CAR car) {
		try {
			List<AlternativaCompensacaoCar> alternativaCompensacaoCarList = dao.<AlternativaCompensacaoCar> runNamedQuery("AlternativaCompensacaoCar.findAllByCARAndUnidadeConservacao")
					.setParam("car", car)
					.getResultList();
			return !alternativaCompensacaoCarList.isEmpty();
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public List<CAR> findAllByNumeroAndRequerenteOrProcurador(String numeroCAR, Pessoa usuarioLogado) {
		try {
			return dao.<CAR> runNamedQuery("CAR.findByNumeroAndRequerenteOrProcurador")
					.setParam("numero", numeroCAR)
					.setParam("pessoa", usuarioLogado)
					.getResultList();
		} catch (Exception e) {
			throw e;
		}
	}

    public boolean PossuiCompensacaoUC(CAR model) {
		try {
			CAR car = dao.<CAR> runNamedQuery("CAR.findByCARAndUnidadeConservacao")
					.setParam("model", model)
					.getSingleResult();
			return car != null;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
    }

    public AnaliseAutomaticaCAR findAnaliseAutomaticaCARByCAR(CAR car) {
		try {
			return dao.<AnaliseAutomaticaCAR> runNamedQuery("AnaliseAutomaticaCAR.findByCAR")
					.setParam("car", car)
					.getSingleResult();
		} catch (Exception e) {
			throw e;
		}
	}

	public AnaliseAutomaticaCAR findAnaliseAutomaticaCARById(Integer id) {
		try {
			return dao.<AnaliseAutomaticaCAR> runNamedQuery("AnaliseAutomaticaCAR.findById")
					.setParam("id", id)
					.getSingleResult();
		} catch (Exception e) {
			throw e;
		}
	}
}

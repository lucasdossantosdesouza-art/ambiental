package br.gov.ms.imasul.siriema.repository;

import br.gov.ms.imasul.siriema.domain.TipoAlternativaCompensacaoCar;
import br.gov.ms.imasul.siriema.entity.Bioma;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.ContaCorrenteCompensacao;
import br.gov.ms.imasul.siriema.entity.TcraeCar;
import br.gov.ms.imasul.siriema.util.NumberUtil;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.dao.query.BaseNativeQuery;

import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.persistence.NoResultException;
import javax.persistence.Query;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;


public class ContaCorrenteCompensacaoRepository extends BaseNonEjbBO<ContaCorrenteCompensacao> {
    /**
     */
    private static final long serialVersionUID = 1L;

    public int getCountContaCorrenteCompensacao(CAR car, EnumSet<TipoAlternativaCompensacaoCar> tipos){
        try {
            return ((Long)(Object)dao.runNamedQuery("ContaCorrenteCompensacao.getCountContaCorrenteCompensacaoByCarAndTipoAlternativaCompensacao")
                    .setParam("car", car)
                    .setParam("tipos", tipos).getSingleResult()).intValue();
        } catch (NoResultException e) {
            throw e;
        } catch (Exception e) {
            throw e;
        }
    }

	@SuppressWarnings("unchecked")
	public List findByCARAndTipoCompensacao(CAR car, EnumSet<TipoAlternativaCompensacaoCar> tipos) {
		try {
			return dao.runNamedQuery("ContaCorrenteCompensacao.findByCARAndTipoCompensacao")
					.setParam("car", car)
					.setParam("tipos", tipos)
					.getResultList();
		} catch (NoResultException e) {
			return new ArrayList<ContaCorrenteCompensacao>();
		} catch (Exception e) {
			throw e;
		}
	}

	public List findByTcraeCARAndTipoCompensacao(TcraeCar tcraeCar, EnumSet<TipoAlternativaCompensacaoCar> tipos) {
		try {
			return dao.runNamedQuery("ContaCorrenteCompensacao.findByTcraeCARAndTipoCompensacao")
                    .setParam("tcraeCar", tcraeCar)
                    .setParam("tipos", tipos)
					.getResultList();
		} catch (NoResultException e) {
			return new ArrayList<ContaCorrenteCompensacao>();
		} catch (Exception e) {
			throw e;
		}
	}

	@SuppressWarnings("unchecked")
	public List findByCARAndTipoCompensacaoAtivo(CAR car, EnumSet<TipoAlternativaCompensacaoCar> tipos) {
		try {
			return dao.runNamedQuery("ContaCorrenteCompensacao.findByCARAndTipoCompensacaoAtivo")
				.setParam("car", car)
				.setParam("tipos", tipos).getResultList();
		} catch (Exception e) {
			throw e;
		}
	}

	public List findByTcraeCARAndTipoCompensacaoAtivo(TcraeCar tcraeCar, EnumSet<TipoAlternativaCompensacaoCar> tipos) {
		try {
			return dao.runNamedQuery("ContaCorrenteCompensacao.findByTcraeCARAndTipoCompensacaoAtivo")
				.setParam("tcraeCar", tcraeCar)
				.setParam("tipos", tipos).getResultList();
		} catch (Exception e) {
			throw e;
		}
	}

	@SuppressWarnings("unchecked")
	public List findByCAR(CAR car) {
		try {
			return dao.runNamedQuery(
					"ContaCorrenteCompensacao.findByCAR")
					.setParam("car", car).getResultList();
		} catch (Exception e) {
			throw e;
		}
	}

	public ContaCorrenteCompensacao getContaByTipoAndBioma(CAR car, TipoAlternativaCompensacaoCar tipo, Bioma bioma){
		try {
		return (ContaCorrenteCompensacao) dao.runNamedQuery(
				"ContaCorrenteCompensacao.findByCARAndTipoAndBiomaCompensacao")
				.setParam("car", car)
				.setParam("tipos", EnumSet.of(tipo))
				.setParam("bioma", bioma).getSingleResult();
		} catch (NoResultException e) {
			return null;
		}catch (Exception e) {
			throw e;
		}
	}
	
	public ContaCorrenteCompensacao getContaByTipoAndBioma(TcraeCar tcraeCar, TipoAlternativaCompensacaoCar tipo, Bioma bioma){
		ContaCorrenteCompensacao contaCorrenteCompensacao = null;
		try {
			contaCorrenteCompensacao = (ContaCorrenteCompensacao) dao.runNamedQuery(
					"ContaCorrenteCompensacao.findByTcraeCARAndTipoAndBiomaCompensacao")
					.setParam("tcraeCar", tcraeCar)
					.setParam("tipos", EnumSet.of(tipo))
					.setParam("bioma", bioma).getSingleResult();
		} catch (NoResultException e) {
			contaCorrenteCompensacao = null;
		}catch (Exception e) {
			throw e;
		}
		
		return contaCorrenteCompensacao;
	}

	public ContaCorrenteCompensacao getContaByTipo(CAR car, TipoAlternativaCompensacaoCar tipo){
		try {
			return (ContaCorrenteCompensacao) dao.runNamedQuery(
				"ContaCorrenteCompensacao.findByCARAndTipoCompensacao")
				.setParam("car", car)
				.setParam("tipos", EnumSet.of(tipo)).getSingleResult();
		} catch (NoResultException e) {
			return null;
		}catch (Exception e) {
			throw e;
		}
	}

    public ContaCorrenteCompensacao getBiomaPorTCRAE(CAR car, TipoAlternativaCompensacaoCar tipo) {
		try {
        	return (ContaCorrenteCompensacao) dao.runNamedQuery(
                "ContaCorrenteCompensacao.findByCarAndTiposAlternativaAndContemBioma")
                .setParam("car", car)
                .setParam("tipos", EnumSet.of(tipo)).getSingleResult();
        } catch (NoResultException e) {
            return null;
        } catch (Exception e) {
            throw e;
        }
    }

	public List<ContaCorrenteCompensacao> findContaCorrenteTCRAE(CAR model, TipoAlternativaCompensacaoCar tipoAlternativaCompensacaoCar) {
		List<ContaCorrenteCompensacao> compensacaoList = null;
		try {
			Query query = dao.createQuery("Select c From ContaCorrenteCompensacao c Where c.car = :car " +
					"	and c.tipoAlternativaCompensacaoCar = :tipoAlternativaCompensacaoCar ");

				query.setParameter("car", model);
				query.setParameter("tipoAlternativaCompensacaoCar", tipoAlternativaCompensacaoCar);
				compensacaoList = query.getResultList();
		} catch (NoResultException e) {
			compensacaoList = new ArrayList<ContaCorrenteCompensacao>();
		} catch (Exception e) {
			throw e;
		}

        return compensacaoList;
    }

    //TODO método getSomaDasAreasContaCorrentePorBiomas() será utilizados para implementação da Regra TCRAECAR, após ser Aprovado
    public Double getSomaDasAreasContaCorrentePorBiomas(CAR car) {

        Double valor = new Double(0);
        try {
            BaseNativeQuery query = dao.runNativeQuery("select sum(saldo) " +
                    "from " +
                    "  (SELECT ccCerrado.saldo as saldo" +
                    "    FROM f_ContaCorrenteCompensacao AS ccCerrado LEFT JOIN f_Bioma AS bCerrado ON bCerrado.id = ccCerrado.bioma_id" +
                    "    WHERE  bCerrado.nome = 'BIOMA CERRADO' AND ccCerrado.car_id = " + car.getId() +
                    "union" +
                    "  SELECT ccMataAtlantica.saldo as saldo" +
                    "    FROM f_ContaCorrenteCompensacao AS ccMataAtlantica LEFT JOIN f_Bioma AS bMataAtlantica ON bMataAtlantica.id = ccMataAtlantica.bioma_id" +
                    "    where bMataAtlantica.nome = 'BIOMA MATA ATLÂNTICA' AND ccMataAtlantica.car_id = " + car.getId() +
                    "union" +
                    "  SELECT ccPantanal.saldo as saldo" +
                    "    FROM f_ContaCorrenteCompensacao AS ccPantanal LEFT JOIN f_Bioma AS bPantanal ON bPantanal.id = ccPantanal.bioma_id" +
                    "    WHERE bPantanal.nome = 'BIOMA PANTANAL' AND ccPantanal.car_id = " + car.getId() + ") as c");

            valor = (Double) query.getSingleResult();
            return NumberUtil.getDoubleOrZero(valor);
        } catch (NoResultException e) {
            logger.error(e.getMessage(), e);
            return 0d;
        } catch (Exception e) {
            throw e;
        }

    }

	@TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
	public List<ContaCorrenteCompensacao> findAllContaCorrenteComTCRAEInstituidoENaoAprovadoESemTransacao() {

		List<ContaCorrenteCompensacao> compensacaoList = null;
		Query query = dao.createQuery("SELECT DISTINCT cc "+
				" FROM ContaCorrenteCompensacao cc "+
				" JOIN cc.car  car "+
				" where cc.tcraeCar IS NULL "+
				" AND cc.tipoAlternativaCompensacaoCar = br.gov.ms.imasul.siriema.domain.TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE "+
				" AND car.ativo = true "+
				" AND car.dataAprovacao is NULL "+
				" AND    car.numeroTituloCotas IS NULL " +
				" AND    car.situacaoCar NOT IN (br.gov.ms.imasul.siriema.domain.SituacaoCar.APROVADO,   "+
						"                                br.gov.ms.imasul.siriema.domain.SituacaoCar.RETIFICADO, "+
						"                                br.gov.ms.imasul.siriema.domain.SituacaoCar.CANCELADO ) "
				 );
		try {
			compensacaoList = query.getResultList();
		} catch (NoResultException e) {
			compensacaoList = new ArrayList<ContaCorrenteCompensacao>();
		} catch (Exception e) {
			throw e;
		}

		return compensacaoList;
	}

	@TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
	public List<ContaCorrenteCompensacao> findAllContaCorrenteComTCRAEInstituidoEAprovadoESemTransacao() {

		List<ContaCorrenteCompensacao> compensacaoList = null;
		Query query = dao.createQuery("SELECT DISTINCT cc "+
				" FROM ContaCorrenteCompensacao cc "+
				" JOIN cc.car  car "+
				" where cc.tcraeCar IS NULL "+
				" AND car.ativo = true "+
				" AND cc.tipoAlternativaCompensacaoCar = br.gov.ms.imasul.siriema.domain.TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE "+
				" AND car.dataAprovacao is NOT NULL "+
				" AND    car.situacaoCar = br.gov.ms.imasul.siriema.domain.SituacaoCar.APROVADO "
		);
		try {
			compensacaoList = query.getResultList();
		} catch (NoResultException e) {
			compensacaoList = new ArrayList<ContaCorrenteCompensacao>();
		} catch (Exception e) {
			throw e;
		}

		return compensacaoList;
	}
}

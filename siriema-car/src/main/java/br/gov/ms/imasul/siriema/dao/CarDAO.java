
package br.gov.ms.imasul.siriema.dao;

import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.entity.Bioma;
import br.gov.ms.imasul.siriema.wrapper.CarGraphicWrapper;
import br.gov.ms.imasul.siriema.wrapper.ModulosFiscaisGraphicWrapper;
import br.gov.ms.sgi.crud.dao.BaseDAO;
import br.gov.ms.sgi.crud.dao.query.BaseNativeQuery;
import org.apache.commons.beanutils.BeanComparator;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.enterprise.inject.Alternative;
import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;
import javax.persistence.Query;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * @author Rayner Correa
 * @since 15/10/2013
 * @version 1.0
 */

@Stateless
@LocalBean
@Alternative
public class CarDAO extends BaseDAO {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 *
	 */
	public CarDAO() {
		super();
	}
	
	public void deleteCar(CAR model){

		model.setSituacaoCar(SituacaoCar.INCOMPLETO);
		model.setAtivo(false);
		Imovel carImovel = model.getImovel();
		carImovel.setPossuiCAR(false);
		
		update(carImovel);
			
		update(model);
	}

	public void cancelaCARSemNumero(CAR model){

		model.setSituacaoCar(SituacaoCar.CANCELADO);
		model.setAtivo(false);
		model.setSituacaoProcesso(SituacaoProcesso.CANCELADO);
		Imovel carImovel = model.getImovel();
		carImovel.setPossuiCAR(false);

		update(carImovel);

		update(model);
	}

	public void deleteDocumentoPropriedadeImovel(CAR model) {
		
		@SuppressWarnings("unchecked")
		List<Integer> lista = em.createQuery("Select d.id from DocumentoPropriedadeImovel d Where d.cAR = :cAR")
			.setParameter("cAR", model).getResultList();
		
		if(!lista.isEmpty()){
			em.createQuery("Delete from DocumentoPropriedadePessoa d "
							+ "Where d.documentoPropriedadeImovel.id in :lista")
				.setParameter("lista", lista)
				.executeUpdate();
		}
		
		deleteCollection(model, DocumentoPropriedadeImovel.class);
	}
	
	@SuppressWarnings("unchecked")
	public List<ConflitoPerimetroCar> getConflitosPerimetroCar(CAR model){
		return em.createNamedQuery("ConflitoPerimetroCar.findAllByCAR")
				.setParameter("cAR", model).getResultList();
	}

	@SuppressWarnings("unchecked")
	public List<OficioPendencia> findOficiosCARVencidosBySituacao(
			SituacaoOficioPendencia situacaoOficioPendencia){


		return em.createQuery("Select op From OficioPendencia op, CAR car Where op.processoAdministrativo.id = car.id"
								+ " AND car.situacaoCar in :situacoesCar"
								+ " AND op.situacao = :situacao AND car.ativo = true")
				.setParameter("situacoesCar", Arrays.asList(SituacaoCar.PENDENTE, SituacaoCar.EM_RETIFICACAO))
				.setParameter("situacao", situacaoOficioPendencia).getResultList();

	}
	
	public void deleteParticpeByPapel(CAR car, Papel papel) {

		em.createQuery("Delete from ProcessoAdministrativoParticipe pap "
						+ "Where pap.processoAdministrativo = :car"
						+ "  and pap.papel = :papel")
			.setParameter("car", car)
			.setParameter("papel", papel)
			.executeUpdate();
	}
	
	@SuppressWarnings("unchecked")
	public List<CarGraphicWrapper> countAllBySituacaoAndPeriodo(Date dataInicial, Date dataFinal, EnumSet<SituacaoCar> situacoes) {
		
		List<CarGraphicWrapper> list = null;
		
		try {
		
			StringBuilder jpql = new StringBuilder("SELECT new br.gov.ms.imasul.siriema.wrapper.CarGraphicWrapper(");
			jpql.append("FUNC('MONTH', c.dataInicio), FUNC('YEAR', c.dataInicio), COUNT(c)) ");
			jpql.append("FROM CAR c ");
			jpql.append("WHERE c.dataInicio BETWEEN :dataInicial AND :dataFinal ");
			jpql.append("AND c.situacaoCar NOT IN :situacoes AND c.ativo = true AND c.numero IS NOT NULL");
			jpql.append(" GROUP BY FUNC('MONTH', c.dataInicio), FUNC('YEAR', c.dataInicio)");
			jpql.append(" ORDER BY FUNC('YEAR', c.dataInicio), FUNC('MONTH', c.dataInicio)");
			
			Query q = em.createQuery(jpql.toString());
			Date ini = preparaDataInicial(dataInicial);
			q.setParameter("dataInicial", ini);
			Date fim = preparaDataFinal(dataFinal);
			q.setParameter("dataFinal",fim);
			q.setParameter("situacoes", situacoes);
			
			list = (List<CarGraphicWrapper>)q.getResultList();
			
		} catch (NoResultException e) {
			list = null;
		} catch (Exception e) {
			e.printStackTrace();
			list = null;
		}
		
		return list;
	}
	private Date preparaDataInicial(Date dataInicial){
		Calendar c = new GregorianCalendar();
		c.setTime(dataInicial);
		c.set(Calendar.DAY_OF_MONTH, c.getActualMinimum(Calendar.DAY_OF_MONTH));
		c.set(Calendar.HOUR, c.getActualMinimum(Calendar.HOUR));
		c.set(Calendar.MINUTE, c.getActualMinimum(Calendar.MINUTE));
		return c.getTime();
	}
	
	private Date preparaDataFinal(Date dataFinal){
		Calendar c = new GregorianCalendar();
		c.setTime(dataFinal);
		c.set(Calendar.DAY_OF_MONTH, c.getActualMaximum(Calendar.DAY_OF_MONTH));
		c.set(Calendar.HOUR, 23);
		c.set(Calendar.MINUTE, 59);
		return c.getTime();
	}

	public ModulosFiscaisGraphicWrapper getCountModulosFiscaisToChartBySituacoes(
			EnumSet<SituacaoCar> situacoes) {

		StringBuilder idSituacoes = getIdsFromEnum(situacoes);
		
		StringBuilder sql = new StringBuilder(" SELECT a.quantidade as ateQuatro, b.quantidade as maiorQueQuatroEMenorQueQuinze, c.quantidade as maiorQueQuinze FROM ");
		sql.append("(SELECT COUNT(*) as quantidade FROM f_Car c inner join f_imovel i ON i.pkimovel = c.imovel_id inner join f_processoAdministrativo p on p.id = c.id WHERE p.ativo = 1 " +
				"AND i.quantidadeModuloFiscal <= 4 AND p.ativo = 1 AND p.numero IS NOT NULL AND p.dataInicio IS NOT NULL AND situacaoCar_id NOT IN ("+idSituacoes.toString()+")) AS a,");
		sql.append("(SELECT COUNT(*) as quantidade FROM f_Car c inner join f_imovel i ON i.pkimovel = c.imovel_id inner join f_processoAdministrativo p on p.id = c.id WHERE p.ativo = 1 " +
				"AND i.quantidadeModuloFiscal > 4 AND i.quantidadeModuloFiscal <= 15 AND p.ativo = 1 AND p.numero IS NOT NULL AND p.dataInicio IS NOT NULL AND situacaoCar_id NOT IN ("+idSituacoes.toString()+")) as b, ");
		sql.append("(SELECT COUNT(*) as quantidade FROM f_Car c inner join f_imovel i ON i.pkimovel = c.imovel_id inner join f_processoAdministrativo p on p.id = c.id WHERE p.ativo = 1 " +
				"AND i.quantidadeModuloFiscal > 15 AND p.ativo = 1 AND p.numero IS NOT NULL AND p.dataInicio IS NOT NULL AND situacaoCar_id NOT IN ("+idSituacoes.toString()+")) AS c");
		Object[] resultado = (Object[]) em.createNativeQuery(sql.toString()).getSingleResult();
		return new ModulosFiscaisGraphicWrapper(Integer.valueOf(resultado[0].toString()), Integer.valueOf(resultado[1].toString()), Integer.valueOf(resultado[2].toString()));
	}

	private <E extends Enum<E>>StringBuilder getIdsFromEnum(EnumSet<E> set) {
		StringBuilder ids = new StringBuilder();
		for (E e : set) {
			if (ids.length() > 0 ) {
				ids.append(",");
			}
			ids.append(e.ordinal());
		}
		return ids;
	}

	@SuppressWarnings("unchecked")
	public List<CarGraphicWrapper> countAllPRABySituacao(Date dataInicial,
			Date dataFinal, EnumSet<SituacaoCar> situacoes) {
		
		List<CarGraphicWrapper> list = null;
		
		try {
		
			StringBuilder jpql = new StringBuilder("SELECT new br.gov.ms.imasul.siriema.wrapper.CarGraphicWrapper(");
			jpql.append("FUNC('MONTH', c.dataInicio), FUNC('YEAR', c.dataInicio), COUNT(c)) ");
			jpql.append("FROM CAR c ");
			jpql.append("WHERE c.dataInicio BETWEEN :dataInicial AND :dataFinal");
			jpql.append(" AND c.aderirPrograma = TRUE AND c.situacaoCar NOT IN :situacoes AND c.ativo = true AND c.numero IS NOT NULL");
			jpql.append(" GROUP BY FUNC('MONTH', c.dataInicio), FUNC('YEAR', c.dataInicio)");
			jpql.append(" ORDER BY FUNC('YEAR', c.dataInicio), FUNC('MONTH', c.dataInicio)");
			
			Query q = em.createQuery(jpql.toString());
			q.setParameter("dataInicial", preparaDataInicial(dataInicial));
			q.setParameter("dataFinal",preparaDataFinal(dataFinal));
			q.setParameter("situacoes", situacoes);
			
			list = (List<CarGraphicWrapper>)q.getResultList();
			
		} catch (NoResultException e) {
			list = null;
		} catch (Exception e) {
			e.printStackTrace();
			list = null;
		}
		
		return list;
	}

	public List<CarGraphicWrapper> countAreasByPeriodoAndSituacaoCar(
			Date dataInicial, Date dataFinal, EnumSet<SituacaoCar> situacoes,
			EnumSet<ClasseAreaImovel> classes) {
		
		List<CarGraphicWrapper> list = null;
		
		StringBuilder classesId = new StringBuilder("");
		for (ClasseAreaImovel classeAreaImovel : classes) {
			if(classesId.length() > 0){
				classesId.append(",");
			}
			classesId.append(classeAreaImovel.ordinal());
		}
		
		try {
			String dataInicialTexto = new SimpleDateFormat("yyyy-MM-dd").format(preparaDataInicial(dataInicial));
			String dataFinalTexto = new SimpleDateFormat("yyyy-MM-dd").format(preparaDataFinal(dataFinal));
			String classesIds = getIdsFromEnum(classes).toString();
			String situacoesId = getIdsFromEnum(situacoes).toString();
			
			StringBuilder jpql = new StringBuilder("SELECT YEAR(v.dataInicio), MONTH(v.dataInicio), SUM(ai.area), ai.classe");
			jpql.append(" FROM dbo.v_CAR v ,");
			jpql.append("  (SELECT SUM(a.area) AS area, a.classe_id AS classe, a.car_id AS idCar");
			jpql.append("    FROM  dbo.f_AreaImovel a");
			jpql.append("    WHERE a.classe_id in ("+classesIds+")");
			jpql.append("      AND EXISTS ( SELECT * ");
			jpql.append("					FROM   dbo.v_CAR c");
			jpql.append(" 					WHERE a.car_id = c.id And c.dataInicio BETWEEN '"+dataInicialTexto+"' AND '"+dataFinalTexto+"'");
			jpql.append(" 	) GROUP BY a.classe_id, a.car_id) AS ai");
			jpql.append(" WHERE v.id = ai.idCar And v.situacaoCar_Id NOT IN("+situacoesId+") AND v.numero IS NOT NULL");
			jpql.append(" GROUP BY YEAR(v.dataInicio), MONTH(v.dataInicio), ai.classe");
			jpql.append(" ORDER BY YEAR(v.dataInicio),  MONTH(v.dataInicio)");
			
			Query q = em.createNativeQuery(jpql.toString());
			
			@SuppressWarnings("unchecked")
			List<Object[]> objects = q.getResultList();
			list = new ArrayList<CarGraphicWrapper>();
			
			Iterator<Object[]> it = objects.iterator();
			
			Map<Integer, Map<Integer, Map<Integer, Double>>> areas = new TreeMap<Integer, Map<Integer, Map<Integer, Double>>>();
			Map<Integer, Map<Integer, Double>> anoAreas = new TreeMap<Integer, Map<Integer,Double>>();
			Map<Integer, Double> mesAreas = new TreeMap<Integer, Double>();
			
			
			while(it.hasNext()){
				Object[] objects2 = it.next();
				
				if(objects2[0] == null || objects2[1] == null){
					continue;
				}
				
				Integer classe = Integer.valueOf(objects2[3].toString());
				Integer ano = Integer.valueOf(objects2[0].toString());
				Integer mes = Integer.valueOf(objects2[1].toString());
				Double area = Double.valueOf(objects2[2].toString());
				
				if(areas.containsKey(classe)){
					if(areas.get(classe).containsKey(ano)){
						if(!areas.get(classe).get(ano).containsKey(mes)){
							areas.get(classe).get(ano).put(mes, area);
						}
					}
					else{
						mesAreas.put(mes, area);
						areas.get(classe).put(ano, mesAreas);
						mesAreas = new TreeMap<Integer, Double>();
					}
				}
				else{
					mesAreas.put(mes, area);
					anoAreas.put(ano, mesAreas);
					areas.put(classe, anoAreas);
					
					anoAreas = new TreeMap<Integer, Map<Integer,Double>>();
					mesAreas = new TreeMap<Integer, Double>();
				}
			}
			
			
			for(Map.Entry<Integer, Map<Integer, Map<Integer, Double>>> todasAreas: areas.entrySet()){
				for(Map.Entry<Integer, Map<Integer, Double>> anoArea: todasAreas.getValue().entrySet()){
					for(Map.Entry<Integer, Double> mesArea: anoArea.getValue().entrySet()){
						list.add(new CarGraphicWrapper(mesArea.getValue(), 
								anoArea.getKey(), 
								mesArea.getKey(), 
								todasAreas.getKey())
								);
					}
				}
			}
			
			ordenaLista(list, "year", false);
			
		} catch (NoResultException e) {
			list = null;
		} catch (Exception e) {
			e.printStackTrace();
			list = null;
		}
		
		return list;
	}
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	private static void ordenaLista(List lista, String atributo, boolean crescente) {
		BeanComparator bc = atributo != null ? new BeanComparator(atributo) : new BeanComparator();
		Collections.sort(lista, bc);
		if (!crescente) {
			Collections.reverse(lista);
		}
		Collections.reverse(lista);
	}

	public ContaCorrenteCompensacao getContaCorrenteByCARAndTipoCompensacao(
			CAR carOrigem, EnumSet<TipoAlternativaCompensacaoCar> tipos) {
		ContaCorrenteCompensacao contaCorrenteCompensacao;
		
		Query query = em.createNamedQuery(
				"ContaCorrenteCompensacao.findByCARAndTipoCompensacao")
				.setParameter("car", carOrigem)
				.setParameter("tipos", tipos);
		
		try {
			contaCorrenteCompensacao = (ContaCorrenteCompensacao) query.getSingleResult();
		} catch (NoResultException e) {
			contaCorrenteCompensacao = null;
		} catch (NonUniqueResultException  e) {
			contaCorrenteCompensacao = (ContaCorrenteCompensacao) query.getResultList().get(0);
		}
		
		return contaCorrenteCompensacao;
	}

	public ContaCorrenteCompensacao getContaCorrenteByTcraeCARAndTipoCompensacao(
			TcraeCar tcraeCar, EnumSet<TipoAlternativaCompensacaoCar> tipos) {
		ContaCorrenteCompensacao contaCorrenteCompensacao;

		Query query = em.createNamedQuery(
				"ContaCorrenteCompensacao.findByTcraeCARAndTipoCompensacao")
				.setParameter("tcraeCar", tcraeCar)
				.setParameter("tipos", tipos);

		try {
			contaCorrenteCompensacao = (ContaCorrenteCompensacao) query.getSingleResult();
		} catch (NoResultException e) {
			contaCorrenteCompensacao = null;
		} catch (NonUniqueResultException  e) {
			contaCorrenteCompensacao = (ContaCorrenteCompensacao) query.getResultList().get(0);
		}

		return contaCorrenteCompensacao;
	}

	public ContaCorrenteCompensacao getContaCorrenteByCARAndTipoAndBiomaCompensacao(
			CAR carOrigem, EnumSet<TipoAlternativaCompensacaoCar> tipos,
			Bioma bioma) {
		ContaCorrenteCompensacao contaCorrenteCompensacao;

		Query query = em.createNamedQuery("ContaCorrenteCompensacao.findByCARAndTipoAndBiomaCompensacao")
				.setParameter("car", carOrigem).setParameter("tipos", tipos).setParameter("bioma", bioma);

		try {
			contaCorrenteCompensacao = (ContaCorrenteCompensacao) query
					.getSingleResult();
		} catch (NoResultException e) {
			contaCorrenteCompensacao = null;
		} catch (NonUniqueResultException e) {
			contaCorrenteCompensacao = (ContaCorrenteCompensacao) query
					.getResultList().get(0);
		}

		return contaCorrenteCompensacao;
	}

	public ContaCorrenteCompensacao getContaCorrenteByTcraeCARAndTipoAndBiomaCompensacao(
			TcraeCar tcraeCar, EnumSet<TipoAlternativaCompensacaoCar> tipos,
			Bioma bioma) {
		ContaCorrenteCompensacao contaCorrenteCompensacao;

		Query query = em.createNamedQuery("ContaCorrenteCompensacao.findByTcraeCARAndTipoAndBiomaCompensacao")
				.setParameter("tcraeCar", tcraeCar).setParameter("tipos", tipos).setParameter("bioma", bioma);

		try {
			contaCorrenteCompensacao = (ContaCorrenteCompensacao) query
					.getSingleResult();
		} catch (NoResultException e) {
			contaCorrenteCompensacao = null;
		} catch (NonUniqueResultException e) {
			contaCorrenteCompensacao = (ContaCorrenteCompensacao) query
					.getResultList().get(0);
		}

		return contaCorrenteCompensacao;
	}

	public CAR findByIdAndEvictCache(Integer id){
		em.getEntityManagerFactory().getCache().evict(CAR.class);
		return findById(CAR.class, id);
	}

	public AnaliseAutomaticaCAR findByIdAndEvictCacheAnaliseAutomaticaCAR(Integer id){
		em.getEntityManagerFactory().getCache().evict(AnaliseAutomaticaCAR.class);
		return findById(AnaliseAutomaticaCAR.class, id);
	}

	public AnaliseTecnicaCAR findByIdAndEvictCacheAnaliseTecnicaCAR(Integer id){
		em.getEntityManagerFactory().getCache().evict(AnaliseTecnicaCAR.class);
		return findById(AnaliseTecnicaCAR.class, id);
	}


	public boolean temSolicitacaoServicoByCARAndSituacoesProcessoValidas(CAR model, TipoProcessoAdministrativo tipoProcessoAdministrativo, List<Integer> situacaoSolicitacaos) {

		String sql =
				"SELECT count(*) FROM f_SolicitacaoServico o " +
						" JOIN f_ProcessoAdministrativo pa ON o.id = pa.id" +
						" JOIN f_DetalhesSolicitacao ds ON o.detalhesSolicitacao_id = ds.id" +
						" JOIN f_DetalhesSolicitacaoCAR dsCAR ON ds.id = dsCAR.id" +
						" WHERE dsCAR.carOrigem_id = "+model.getId()+
						" AND pa.tipoProcesso_id = " + tipoProcessoAdministrativo.getId() +
						" AND o.situacaoSolicitacao_id IN ("+situacaoSolicitacaos.toString().replaceAll("\\[|]","")+")"; //CRIADA, ACEITA, DEFERIDA
		BaseNativeQuery query =  runNativeQuery(sql);

		return (Integer)query.getSingleResult() > 0;
	}
}
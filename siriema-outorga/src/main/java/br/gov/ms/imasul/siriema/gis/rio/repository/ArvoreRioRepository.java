package br.gov.ms.imasul.siriema.gis.rio.repository;

import java.io.Serializable;
import java.util.*;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;
import javax.persistence.Query;

import org.apache.log4j.Logger;
import org.opengis.feature.Feature;

import br.gov.ms.imasul.siriema.domain.SituacaoOutorga;
import br.gov.ms.imasul.siriema.domain.TipoAproveitamento;
import br.gov.ms.imasul.siriema.domain.TipoPontoInterferencia;
import br.gov.ms.imasul.siriema.entity.Barramento;
import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;
import br.gov.ms.imasul.siriema.entity.FinalidadeUso;
import br.gov.ms.imasul.siriema.entity.Hidreletrica;
import br.gov.ms.imasul.siriema.entity.PontoInterferencia;
import br.gov.ms.imasul.siriema.entity.Projecao;
import br.gov.ms.imasul.siriema.gis.rio.entity.Aresta;
import br.gov.ms.imasul.siriema.gis.rio.entity.Nodo;
import br.gov.ms.imasul.siriema.gis.rio.entity.NodoAresta;
import br.gov.ms.imasul.siriema.gis.rio.entity.TrechoRio;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Classe responsável pelas consultas para o caminhamento na árvore de rios
 * 
 * @author dbsilva
 *
 */
public class ArvoreRioRepository implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Retorna a aresta, que é uma representação do corpo dagua, para o caminhamento em árvore.
	 * 
	 * @param em Entity Manager do Sisla
	 * @param corpoDagua trecho de rio do sisla
	 * @return <code>aresta</code>
	 */
	public Aresta getArestaByCorpoDagua(EntityManager em, TrechoRio corpoDagua){
		Aresta aresta = null;
		try {
			Query query = em.createQuery("Select new br.gov.ms.imasul.siriema.gis.rio.entity.Aresta(a.id, a.origem, a.destino, a.rio) From Aresta a Where a.rio.id = :idRio");
			query.setParameter("idRio", corpoDagua.getId());
			
			aresta = (Aresta) query.getSingleResult();
			
		} catch (NonUniqueResultException e) {
			Logger.getLogger(this.getClass()).debug(e);
		}
		return aresta;
	}
	
	/**
	 * Retorna todos os filhos de um Nó, considerando que estamos caminhando em uma arvore logos os filhos de um nó são os pontos que desaguam nele.
	 * 
	 * @param em Entity Manager do Sisla
	 * @param nodo nó de intersseção dos rios
	 * @return <code>List</code> de 
	 */
	@SuppressWarnings("unchecked")
	public List<NodoAresta> getFilhosByNodo(EntityManager em, Nodo nodo){
		List<NodoAresta> filhos = null;
		try {
			Query query = em.createQuery("Select na From NodoAresta na Where na.nodo = :nodo");
			query.setParameter("nodo", nodo);
			    
			
			filhos = query.getResultList();
		} catch (NonUniqueResultException e) {
			Logger.getLogger(this.getClass()).debug(e);
		}
		return filhos;
	}
	
	/**
	 * Retorna o próximo nó de intersseção descendo o rio(onde esse nodo desagua).
	 * 
	 * @param em Entity Manager do Sisla
	 * @param nodo  nó de intersseção dos rios
	 * @return <code>nodo</code>
	 */
	public Nodo getPai(EntityManager em, Nodo nodo){
		Nodo n = null;
		try {
			Query query = em.createQuery("Select n.nodo From NodoAresta n Where n.aresta.origem = :nodo");
			query.setParameter("nodo", nodo);
			
			n = (Nodo) query.getSingleResult();
		} catch (NonUniqueResultException e) {
			Logger.getLogger(this.getClass()).debug(e);
		}
		return n;
	}
	
	/**
	 * Retorna a Localização entre dois pontos em um corpo dagua.
	 * 
	 * @param em Entity Manager do Sisla
	 * @param line LineString do corpo Dagua
	 * @param start ponto Inicial no formato geometry
	 * @param end Ponto Final no formato Geometry
	 * @return <code>double</code>
	 */
	public double getDistanceByPoints(EntityManager em, String line, float start, float end){
		double d = 0d;
		try {
			Query query = em.createNativeQuery("Select st_length(st_astext(st_transform(ST_Line_Substring(st_linemerge(st_setsrid(st_Astext('"+line+"'), 4674)), "+start+","+ end+"), 97823))) as comprimento");
			d = (double) query.getSingleResult();
		} catch (Exception e) {
			Logger.getLogger(this.getClass()).debug(e);
			d = 0;
		}
		return d;
	}

	/**
	 * Retorna todas as declações de Uso ordenada segundo sua localização subindo o Rio.
	 * 
	 * @param em Entity Manager do SISAMA
	 * @param emGis Entity Manager do GIS
	 * @param gidCorpoDagua id do corpo dagua no sisla
	 * @return <code>List</code>
	 */
	@SuppressWarnings("unchecked")
	public List<DeclaracaoUso> getDeclaracoesByCorpoDagua(EntityManager em,
			EntityManager emGis, Integer gidCorpoDagua,
			DeclaracaoUso durhEmAnalise, DeclaracaoUso declaracaoUsoAjusante,
			boolean calculoAjusante, List<String> numerosDeclaracoesDoProcesso) {
		try {
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("Select d From DeclaracaoUso d, ProcessoOutorgaDeclaracaoUso podu "
					+ "Where d.id = podu.declaracaoUso.id "
					+ " And ((podu.processoOutorga.situacaoOutorga = :deferido) "
					+ "And (d.pontoInterferencia.corpoDagua.geometry = :gidCorpoDagua)) ");
			
			if(isValidEntity(declaracaoUsoAjusante)){
				queryBuilder.append(" Or (podu.declaracaoUso = :declaracaoAjusante And (d.pontoInterferencia.corpoDagua.geometry = :gidCorpoDagua))");
			}
			
			Query query = em.createQuery(queryBuilder.toString());
			
			query.setParameter("deferido", SituacaoOutorga.DEFERIDO);
			query.setParameter("gidCorpoDagua", gidCorpoDagua);
			
			if(isValidEntity(declaracaoUsoAjusante)){
				query.setParameter("declaracaoAjusante", declaracaoUsoAjusante);
			}

			List<DeclaracaoUso> declaracoes = query.getResultList();
			
			processaDeclaracoesDoProcesso(em, gidCorpoDagua, numerosDeclaracoesDoProcesso, declaracoes);
			
			if(declaracoes.isEmpty()){
				return null;
			}
			
			
			StringBuilder sqlBuilder = new StringBuilder();
			
			for (DeclaracaoUso d : declaracoes) {
				
				if(sqlBuilder.length() > 0){
					sqlBuilder.append(",");
				}
				
				sqlBuilder.append("'"+d.getNumero()+"'");
			}
			
			
			
			query = null;
			
			if(!gidCorpoDagua.equals(durhEmAnalise.getPontoInterferencia().getCorpoDagua().getGeometry())){
				query = emGis.createNativeQuery("Select numero, (Select ST_Line_Locate_Point(st_setsrid(st_Astext(st_linemerge((Select the_geom From hidrico.ambiental_rio Where gid = "+gidCorpoDagua+"))), 4674), st_setsrid(st_Astext(the_geom_pto), 4674))) as locale From hidrico.pontos_interferencia Where numero in ("+sqlBuilder.toString()+") order by locale");
			}else{
				
				String comparar = "<";
				if(calculoAjusante){
					comparar = ">";
				}
				
				query = emGis.createNativeQuery("Select numero, "
						+ "	(Select ST_Line_Locate_Point(st_setsrid(st_Astext(st_linemerge((Select the_geom From hidrico.ambiental_rio Where gid = "+gidCorpoDagua+"))), 4674), st_setsrid(st_Astext(the_geom_pto), 4674))) as locale "
						+ "	From hidrico.pontos_interferencia Where numero in ("+sqlBuilder.toString()+") "
						+ " And (Select ST_Line_Locate_Point(st_setsrid(st_Astext(st_linemerge((Select the_geom From hidrico.ambiental_rio Where gid = "+gidCorpoDagua+"))), 4674), st_setsrid(st_Astext(the_geom_pto), 4674))) "+comparar+" (Select ST_Line_Locate_Point(st_setsrid(st_Astext(st_linemerge((Select the_geom From hidrico.ambiental_rio Where gid = "+gidCorpoDagua+"))), 4674), st_setsrid(st_Astext((Select the_geom_pto From hidrico.pontos_interferencia Where numero = '"+durhEmAnalise.getNumero()+"' and id = "+durhEmAnalise.getPontoInterferencia().getGeometry()+")), 4674)))"
				+ " order by locale");
			}
			
			List<DeclaracaoUso> retorno = new ArrayList<DeclaracaoUso>();
			List<Object[]> results = query.getResultList();
			
			for (Object[] objects : results) {
				for (DeclaracaoUso d : declaracoes) {
					if(objects[0].toString().equalsIgnoreCase(d.getNumero())){
						retorno.add(d);
					}
				}
			}
			
			return retorno;
			
		} catch (NonUniqueResultException e) {
			Logger.getLogger(this.getClass()).debug(e);
		}
		return null;
	}

	private void processaDeclaracoesDoProcesso(EntityManager em,
			Integer gidRio, List<String> numerosDeclaracoesDoProcesso,
			List<DeclaracaoUso> declaracoes) {
		if (numerosDeclaracoesDoProcesso != null && !numerosDeclaracoesDoProcesso.isEmpty()) {
			for(String numero : numerosDeclaracoesDoProcesso){
				StringBuilder sql = new StringBuilder();
				sql.append(
						"Select d From DeclaracaoUso d, ProcessoOutorgaDeclaracaoUso podu Where podu.declaracaoUso = d ")
						.append(" And d.numero = :numero ")
						.append(" And d.pontoInterferencia.corpoDagua.geometry = :gidCorpoDagua")
						.append(" And podu.processoOutorga.referencia is Null")
						.append(" And podu.memoriaCalculoDisponibilidadeHidrica != NULL ");
				Query query = em.createQuery(sql.toString());
				query.setParameter("numero", numero);
				query.setParameter("gidCorpoDagua", gidRio);
				try {
					DeclaracaoUso declaracaoDoProcesso = (DeclaracaoUso) query
							.getSingleResult();
					if (declaracaoDoProcesso != null) {
						declaracoes.add(declaracaoDoProcesso);
					}
				} catch (NoResultException e) {
					
				}
			}
		}
	}

	private boolean isValidEntity(BaseEntity entity) {
		return entity != null && entity.isPersistent();
	}
	
	/**
	 * Retorna a porcentagem da localização em que se encontra a DURH ao longo do corpo dagua.
	 * 
	 * @param em Entity Manager do GIS
	 * @param line LineString do corpo dagua
	 * @param point ponto de interferencia
	 * @return float
	 */
	public float getStLineLocatePoint(EntityManager em, String line, String point){
		try {
			String sql = "Select ST_Line_Locate_Point(st_setsrid(st_Astext(st_linemerge('"+line+"')), 4674), st_setsrid(st_Astext('"+point+"'), 4674)) as value";
			Query query = em.createNativeQuery(sql);
			return ((Double)query.getSingleResult()).floatValue();
		} catch (NonUniqueResultException e) {
			Logger.getLogger(this.getClass()).debug(e);
		}
		return 0f;
	}
	
	public TrechoRio getProximo(EntityManager em, TrechoRio trechoRio){
		TrechoRio proximo = null;
		try {
			if (trechoRio.getNextdownid() < 1) {
				return null;
			} else {
				proximo = (TrechoRio) em.createQuery("Select t From TrechoRio t Where t.id = :proximoId").setParameter("proximoId", trechoRio.getNextdownid()).getSingleResult();
				if (!trechoRio.getSubbacia().equals(proximo.getSubbacia())) {
					return null;
				}
			}
			return proximo;
		} catch (NonUniqueResultException e) {
			Logger.getLogger(this.getClass()).debug(e);
		}catch (Exception e) {
			Logger.getLogger(this.getClass()).debug(e);
		}
		return null;
	}
	
	public String getGeometry(EntityManager em, String point){
		try {
			String sql = "Select st_geomFromtext('"+point+"') as value";
			Query query = em.createNativeQuery(sql);
			return query.getSingleResult().toString();
		} catch (NonUniqueResultException e) {
			Logger.getLogger(this.getClass()).debug(e);
		}
		return null;
	}

	/**
	 * Retorna o corpo dagua a partir da declaração de uso passada.
	 * 
	 * @param emGis Entity Manager do Sisla
	 * @param declaracaoUso para recuperar o Corpo Dagua
	 * @return TrechoRio
	 */
	public TrechoRio getTrechoDeRioByDeclaracao(EntityManager emGis,
			DeclaracaoUso declaracaoUso) {
		try {
			
			Integer gid = declaracaoUso.getPontoInterferencia().getCorpoDagua().getGeometry();
			String sql = "Select new br.gov.ms.imasul.siriema.gis.rio.entity.TrechoRio(t.id,t.nome,t.the_geom,t.comprimento, t.subbacia, t.nextdownid) From TrechoRio t Where t.id = :gid";
			Query query = emGis.createQuery(sql,TrechoRio.class);
			query.setParameter("gid", gid);
			
			return (TrechoRio) query.getSingleResult();
		} catch (NonUniqueResultException e) {
			Logger.getLogger(this.getClass()).debug(e);
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	public List<String> findDeclaracoesByAreaDeDrenagem(EntityManager emGis, Feature featuresAreaDrenagem, Projecao projecaoAreaDrenagem) throws Exception {
		try {
			StringBuilder sql = new StringBuilder();
			sql.append("Select DISTINCT numero From hidrico.pontos_interferencia Where st_contains(st_transform(st_geomFromText('")
			.append(featuresAreaDrenagem.getDefaultGeometryProperty().getValue().toString())
			.append("', "+projecaoAreaDrenagem.getCodigo()+"), 4291), the_geom_pto)");

			Query query = emGis.createNativeQuery(sql.toString());

			return query.getResultList();
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Ocorreu um erro ao consultar a base GIS para recuperar as Declarações de Uso que estão dentro dessa área de drenagem.");
		}
	}
	
	@SuppressWarnings("unchecked")
	public boolean areaDeDrenagemContainsPonto(EntityManager emGis, Feature featuresAreaDrenagem, Projecao projecaoAreaDrenagem, PontoInterferencia pontoInterferencia) throws Exception {
		try {
			StringBuilder sql = new StringBuilder();
			sql.append("Select numero From hidrico.pontos_interferencia Where st_contains(st_transform(st_geomFromText('")
			.append(featuresAreaDrenagem.getDefaultGeometryProperty().getValue().toString())
			.append("', "+projecaoAreaDrenagem.getCodigo()+"), 4291), the_geom_pto) And id = "+pontoInterferencia.getGeometry());
			Query query = emGis.createNativeQuery(sql.toString());

			List<String> numeros =  query.getResultList();
			return numeros != null && !numeros.isEmpty();
		} catch (NoResultException e) {
			Logger.getLogger(this.getClass()).debug(e);
			return false;
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Ocorreu um erro ao consultar a base GIS para recuperar as Declarações de Uso que estão dentro dessa área de drenagem.");
		}
	}

	@SuppressWarnings("unchecked")
	public List<DeclaracaoUso> getDeclaracoesDoSiriemaByNumeros(
			EntityManager emSiriema, 
			DeclaracaoUso declaracaoSendoAnalisada, 
			List<String> numeroDasDeclaracoesNoGis, 
			List<String> numerosDeclaracoesDoProcesso) throws Exception {
		try {
			List<DeclaracaoUso> declaracoes = new ArrayList<>();
			Query query;
			
			if (!numeroDasDeclaracoesNoGis.isEmpty()) {
				if(numeroDasDeclaracoesNoGis.size() > 2000) {
					int index = 0;
					int fim = 0;
					do {
						if(fim + 2000 > numeroDasDeclaracoesNoGis.size()){
							fim = numeroDasDeclaracoesNoGis.size();
						} else {
							fim += 2000;
						}
						declaracoes.addAll(obterDeclaracoesNoSiriemaByNumeroDeclaracoesNoGis(emSiriema, numeroDasDeclaracoesNoGis.subList(index, fim)));
						index = fim;
					} while (fim < numeroDasDeclaracoesNoGis.size());

				} else {
					declaracoes.addAll(obterDeclaracoesNoSiriemaByNumeroDeclaracoesNoGis(emSiriema, numeroDasDeclaracoesNoGis));
				}

			}
			
			if (numerosDeclaracoesDoProcesso != null && !numerosDeclaracoesDoProcesso.isEmpty()) {
				for(String numero : numerosDeclaracoesDoProcesso){
					
					//Se a declaração do processo não estiver dentro da área de drenagem, não será considerada.
					if(!numeroDasDeclaracoesNoGis.contains(numero)){
						continue;
					}
					
					StringBuilder sql2 = new StringBuilder();
					sql2.append(
							"Select d From DeclaracaoUso d, ProcessoOutorgaDeclaracaoUso podu Where podu.declaracaoUso = d ")
							.append(" And d.numero = :numero ")
							.append(" And podu.memoriaCalculoDisponibilidadeHidrica IS NOT NULL ")
							.append(" And podu.processoOutorga.referencia is Null");
					query = emSiriema.createQuery(sql2.toString());
					query.setParameter("numero", numero);
					try {
						DeclaracaoUso declaracaoDoProcesso = (DeclaracaoUso) query.setMaxResults(1).getSingleResult();
                        declaracoes.add(declaracaoDoProcesso);
					} catch (NoResultException e) {
						
					}
				}
			}
			
			return declaracoes;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Ocorreu um erro ao recuperar as Declarações de Uso que estão dentro dessa área de drenagem.");
		}
	}

	private List<DeclaracaoUso> obterDeclaracoesNoSiriemaByNumeroDeclaracoesNoGis(
			EntityManager emSiriema,
			List<String> numeroDasDeclaracoesNoGis) throws Exception {
		Query query;
		StringBuilder sql = new StringBuilder();
		sql.append(
				"Select d From DeclaracaoUso d, ProcessoOutorgaDeclaracaoUso podu Where podu.declaracaoUso = d ")
				.append(" And (d.numero in :numeros")
				.append(" And (podu.processoOutorga.situacaoOutorga iN :situacoes))");
		query = emSiriema.createQuery(sql.toString());
		query.setParameter("numeros", numeroDasDeclaracoesNoGis);
		query.setParameter("situacoes",
				EnumSet.of(SituacaoOutorga.DEFERIDO));
		return query.getResultList();
	}

	public List<DeclaracaoUso> removeDeclaracoesForaDaAreaDeDrenagem(EntityManager emGis,
			List<DeclaracaoUso> declaracoes, Feature areaDrenagem, Projecao projecaoAreaDrenagem) throws Exception {
		List<DeclaracaoUso> declaracoesDentroDaAreaDeDrenagem = new ArrayList<DeclaracaoUso>(declaracoes);
		for(DeclaracaoUso declaracaoUso: declaracoes){
			PontoInterferencia pontoInterferencia = declaracaoUso.getPontoInterferencia();
			if(TipoPontoInterferencia.CAPTACAOSUBTERRANEA.equals(declaracaoUso.getTipoPontoInterferencia()) || !areaDeDrenagemContainsPonto(emGis, areaDrenagem, projecaoAreaDrenagem, pontoInterferencia)){
				declaracoesDentroDaAreaDeDrenagem.remove(declaracaoUso);
			}
		}
		
		return declaracoesDentroDaAreaDeDrenagem;
	}

	@SuppressWarnings("unchecked")
	public boolean temBarramentoNaoFioDaguaNoRio(EntityManager emSiriema, TrechoRio trecho) throws Exception {
		try {
			StringBuilder sql = new StringBuilder();
			sql.append("Select du From DeclaracaoUso du Where du.pontoInterferencia.corpoDagua.geometry = :gid And "
					+ " du.tipoPontoInterferencia = :tipoPonto "
					+ " And Exists(Select podu From ProcessoOutorgaDeclaracaoUso podu Where podu.declaracaoUso = du And podu.processoOutorga.situacaoOutorga in :situacoes)");
			Query query = emSiriema.createQuery(sql.toString());
			query.setParameter("gid", trecho.getId());
			query.setParameter("tipoPonto", TipoPontoInterferencia.BARRAMENTO);
			query.setParameter("situacoes", EnumSet.of(SituacaoOutorga.DEFERIDO));
			
			for(DeclaracaoUso declaracaoUso : (List<DeclaracaoUso>)query.getResultList()){
				
				if(declaracaoUso.getPontoInterferencia() instanceof Barramento){
					Barramento barramento = (Barramento) declaracaoUso.getPontoInterferencia();
					if(barramento.getArmazenamentoAgua() != null && barramento.getArmazenamentoAgua()){
						return true;
					}
				}
				
				FinalidadeUso finalidadeUso = declaracaoUso.getFinalidadeUso();
				
				if (finalidadeUso != null && finalidadeUso instanceof Hidreletrica
						&& !finalidadeUso.<Hidreletrica> self()
								.getTipoAproveitamento()
								.equals(TipoAproveitamento.FIODAGUA)) {
					return true;
				}
			}
			return false;
		} catch (NoResultException e) {
			return false;
		}catch (Exception e) {
			throw new Exception(e);
		}
	}
	
}

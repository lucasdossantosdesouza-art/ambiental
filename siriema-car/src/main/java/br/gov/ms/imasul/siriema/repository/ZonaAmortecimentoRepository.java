package br.gov.ms.imasul.siriema.repository;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.Query;

import org.apache.log4j.Logger;

import br.gov.ms.imasul.siriema.entity.ListaVerficacoesZonaAmortecimento;
import br.gov.ms.imasul.siriema.entity.ListaVerificacoes;

public class ZonaAmortecimentoRepository {

	private static final Logger logger = Logger.getRootLogger();

	protected EntityManager em;

	public ZonaAmortecimentoRepository() {
	}

	public ZonaAmortecimentoRepository(EntityManager em) {
		super();
		this.em = em;
	}

	public EntityManager getEm() {
		return em;
	}

	public void setEm(EntityManager em) {
		this.em = em;
	}

	@SuppressWarnings("unchecked")
	public List<ListaVerficacoesZonaAmortecimento> getZonaAmortecimentoByListaVerificacoes(ListaVerificacoes listaVerificacoes) {
		List<ListaVerficacoesZonaAmortecimento> list = null;
		
		Query query = em.createNamedQuery("ListaVerficacoesZonaAmortecimento.findAllByListaVerificacoes")
				.setParameter("listaVerificacoes", listaVerificacoes);
		
		try {
			list = query.getResultList();
		} catch (NoResultException e) {
			list = new ArrayList<ListaVerficacoesZonaAmortecimento>();
		} catch (Exception e) {
			throw e;
		}
		
		return list;
	}
}

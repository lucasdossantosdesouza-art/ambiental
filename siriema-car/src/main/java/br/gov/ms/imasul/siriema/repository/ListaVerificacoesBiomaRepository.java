package br.gov.ms.imasul.siriema.repository;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.Query;

import br.gov.ms.imasul.siriema.entity.ListaVerificacoes;
import br.gov.ms.imasul.siriema.entity.ListaVerificacoesBioma;

public class ListaVerificacoesBiomaRepository {

	protected EntityManager em;

	public ListaVerificacoesBiomaRepository() {
	}

	public ListaVerificacoesBiomaRepository(EntityManager em) {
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
	public List<ListaVerificacoesBioma> getListaVerificacoesBiomaByListaVerificacoes(ListaVerificacoes listaVerificacoes) {
		List<ListaVerificacoesBioma> list = null;
		
		Query query = em.createNamedQuery("ListaVerificacoesBioma.findAllByListaVerificacoes")
				.setParameter("listaVerificacoes", listaVerificacoes);
		
		try {
			list = query.getResultList();
		} catch (NoResultException e) {
			list = new ArrayList<ListaVerificacoesBioma>();
		} catch (Exception e) {
			throw e;
		}
		
		return list;
	}
}

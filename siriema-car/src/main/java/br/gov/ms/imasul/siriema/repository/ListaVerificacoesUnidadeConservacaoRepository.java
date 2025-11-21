package br.gov.ms.imasul.siriema.repository;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.Query;

import org.apache.log4j.Logger;

import br.gov.ms.imasul.siriema.entity.ListaVerificacoes;
import br.gov.ms.imasul.siriema.entity.ListaVerificacoesUnidadeConservacao;

public class ListaVerificacoesUnidadeConservacaoRepository implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected EntityManager em;

	public ListaVerificacoesUnidadeConservacaoRepository() {
	}

	public ListaVerificacoesUnidadeConservacaoRepository(EntityManager em) {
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
	public List<ListaVerificacoesUnidadeConservacao> getListaVerificacoesUnidadeConservacaoByListaVerificacoes(ListaVerificacoes listaVerificacoes) {
		List<ListaVerificacoesUnidadeConservacao> list = null;
		
		Query query = em.createNamedQuery("ListaVerificacoesUnidadeConservacao.findAllByListaVerificacoes")
				.setParameter("listaVerificacoes", listaVerificacoes);
		
		try {
			list = query.getResultList();
		} catch (NoResultException e) {
			list = new ArrayList<ListaVerificacoesUnidadeConservacao>();
		} catch (Exception e) {
			throw e;
		}
		
		return list;
	}
}

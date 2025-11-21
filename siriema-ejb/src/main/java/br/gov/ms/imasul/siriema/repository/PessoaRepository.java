package br.gov.ms.imasul.siriema.repository;

import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.RelacaoPessoa;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.repository.BaseRepository;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;
import java.util.ArrayList;
import java.util.List;

public class PessoaRepository extends BaseRepository{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public PessoaRepository(EntityManager em) {
		super(em);
	}

	public Pessoa findByDocumento(String documento) throws SGIException {
		try {
			return (Pessoa) em.createNamedQuery("Pessoa.findByDocumento")
					.setParameter("documento", documento).getSingleResult();
		} catch (NoResultException e) {
			return null;
		} catch (NonUniqueResultException e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	public List<RelacaoPessoa> getRelacaoPessoas(Pessoa model) throws SGIException {
		try {
			return this.<RelacaoPessoa> runNamedQuery("RelacaoPessoa.findAllByPessoa")
						.setParam("pessoa", model).getResultList();
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	public PessoaFisica findOne(Integer id) {
		return em.find(PessoaFisica.class, id);
	}
}

package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import br.gov.ms.imasul.siriema.entity.Estado;
import br.gov.ms.imasul.siriema.entity.Pais;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;

public class EstadoBO extends BaseNonEjbBO<Estado> {


	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public EstadoBO() {

	}

	public List<Estado> findAllByPais(Pais pais) throws SGIException {
		try {
			if (pais != null && pais.getId() > 0) {
				return dao.<Estado>runNamedQuery("Estado.findAllByPais").setParam("pais", pais).getResultList();
			} else {
				return null;
			}
		} catch (SGIException e) {
			throw new SGIException("Não foi possível efetuar a consulta de estado por pais.", Level.ERROR);
		}
	}

	public Estado findByEstadoId(Integer id) throws SGIException {
		try {
			if (id != null && id > 0) {
				return dao.<Estado>runNamedQuery("Estado.findByEstadoId").setParam("id", id).getSingleResult();
			} else {
				return null;
			}
		} catch (SGIException e) {
			throw new SGIException("Não foi possível efetuar a consulta de estado por identificador.", Level.ERROR);
		} 
	}

	public Estado findByEstadoUf(String uf) throws SGIException {
		try {
			if (uf != null && !uf.equals("")) {
				return dao.<Estado> runNamedQuery("Estado.findByUf").setParam("uf", uf).getSingleResult();
			} else {
				return null;
			}
		} catch (SGIException e) {
			throw new SGIException("Não foi possível efetuar a consulta de estado por descrição da unidade federativa.", Level.ERROR);
		}
	}

	public List<Estado> findAllByNomePais(String nome) throws SGIException {
		try {
			if (nome != null && !nome.equals("")) {
				return dao.<Estado>runNamedQuery("Estado.findAllByNomePais").setParam("nome", nome).getResultList();
			} else {
				return null;
			}
		} catch (SGIException e) {
			throw new SGIException("Não foi possível efetuar a consulta de estado por nome do pais.", Level.ERROR);
		}
	}
	
}

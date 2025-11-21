/**
 * 
 */
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import br.gov.ms.imasul.siriema.domain.SistemaCoordenada;
import br.gov.ms.imasul.siriema.entity.Projecao;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

public class ProjecaoBO extends BaseNonEjbBO<Projecao> {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ProjecaoBO() {
	}
	
	public List<Projecao> findAllBySistemaCoordenada(SistemaCoordenada sistemaCoordenada) throws SGIException {
		try {
			return super.dao.<Projecao> runNamedQuery("Projecao.findAllBySistemaCoordenada").setParam("sistemaCoordenada",  sistemaCoordenada).getResultList();
		} catch (SGIException e) {
			throw new SGIErrorException("Erro ao carregar as Projeções.");
		}
	}
	
	public List<Projecao> getAllNonDeprecate() throws SGIException {
		try {
			return dao.<Projecao>runNamedQuery("Projecao.getAllNonDeprecate").getResultList();
		} catch (SGIException e) {
			throw new SGIErrorException("Erro ao carregar as Projeções.");
		}
	}
	
}

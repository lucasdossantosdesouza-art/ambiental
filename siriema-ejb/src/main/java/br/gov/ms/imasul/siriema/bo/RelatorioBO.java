package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import br.gov.ms.imasul.siriema.entity.Processo;
import br.gov.ms.imasul.siriema.entity.Relatorio;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
public class RelatorioBO extends BaseNonEjbBO<Relatorio> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public RelatorioBO() {
	}
	
	public List<Relatorio> findAllByProcesso(Processo processo) {
		try {
			List<Relatorio> lista = dao.<Relatorio> runNamedQuery("Relatorio.findAllByProcesso")
					.setParam("processo", processo).getResultList(); 
			return lista; 
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	public Relatorio findByName(String name) {
		try {
			return dao.<Relatorio> runNamedQuery("Relatorio.findByName")
					.setParam("name", name).getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

}
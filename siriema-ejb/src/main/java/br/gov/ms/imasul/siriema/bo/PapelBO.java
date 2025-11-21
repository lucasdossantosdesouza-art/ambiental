/**
 * 
 */
package br.gov.ms.imasul.siriema.bo;

import javax.enterprise.inject.Produces;

import br.gov.ms.imasul.siriema.annotation.Procurador;
import br.gov.ms.imasul.siriema.annotation.Requerente;
import br.gov.ms.imasul.siriema.entity.Papel;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 * @author Rayner Correa
 * @since 16/10/2013
 * @version 1.0
 */

public class PapelBO extends BaseNonEjbBO<Papel>{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public PapelBO() {
	}

	public Papel findByCodigo(String codigo) throws SGIException {
		try {
			return dao.<Papel> runNamedQuery("Papel.findByCodigo")
									.setParam("codigo", codigo).getSingleResult();
		} catch (SGIException e) {
			throw new SGIErrorException("Erro ao recuperar papel a partir do código.");
		}
	}
	
	@Produces @Requerente
	public Papel getRequerente() throws SGIException {
		return findByCodigo("requerente");
	}
	
	@Produces @Procurador
	public Papel getProcurador() throws SGIException {
		return findByCodigo("procurador");
	}

	public Papel getRequerenteTransferencia() throws SGIException {
		return findByCodigo("requerente_transferencia");
	}
	
	public Papel getResponsavelTecnico() throws SGIException {
		return findByCodigo("responsavel_tecnico");
	}
	
}

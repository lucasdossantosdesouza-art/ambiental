/**
 * 
 */
package br.gov.ms.imasul.siriema.bo;

import javax.inject.Named;

import br.gov.ms.imasul.siriema.entity.TipoArrecadacaoBoleto;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 * @author helton
 *
 */
@Named
public class TipoArrecadacaoBoletoBO extends BaseNonEjbBO<TipoArrecadacaoBoleto>{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public TipoArrecadacaoBoletoBO() {
	}
	
	public TipoArrecadacaoBoleto getByCodigo(String codigo) throws SGIException {
		try {
			return dao.<TipoArrecadacaoBoleto> runNamedQuery("TipoArrecadacaoBoleto.findByCodigo")
						.setParam("codigo", codigo).getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

}

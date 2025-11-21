/**
 * 
 */
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.entity.Modalidade;
import br.gov.ms.imasul.siriema.entity.ModalidadePeriodo;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;

/**
 * @author helton
 *
 */
@Local(IModalidadePeriodoBO.class)
@Stateless(name = "ModalidadePeriodoBO")
public class ModalidadePeriodoBO extends BaseBO<ModalidadePeriodo> implements IModalidadePeriodoBO {

	@Override
	public List<ModalidadePeriodo> getListPeriodoModalidadePesca(Modalidade modalidade) throws SGIException {
		try {
			if (modalidade != null && modalidade.getId() > 0) {
				return dao.<ModalidadePeriodo> runNamedQuery("ModalidadePeriodo.findAllByModalidade")
						.setParam("modalidade", modalidade).getResultList();
			} else {
				throw new SGIException("Modalidade obrigatória para consulta.", Level.WARNING);
			}
		} catch (Exception e) {
//			e.printStackTrace();
			throw new SGIException("Erro ao recuperar dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}

}

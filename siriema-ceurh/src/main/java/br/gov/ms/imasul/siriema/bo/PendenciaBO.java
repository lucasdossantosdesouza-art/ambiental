/**
 *
 */
package br.gov.ms.imasul.siriema.bo;


import java.util.Date;
import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.domain.SituacaoPendencia;
import br.gov.ms.imasul.siriema.entity.Pendencia;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 * @author helton
 *
 */
@Local(IPendenciaBO.class)
@Stateless(name="PendenciaBO")
public class PendenciaBO extends BaseBO<Pendencia> implements IPendenciaBO {

	@Override
	public List<Pendencia> findAllByDeclaracaoUsoId(Integer id) throws SGIException {
		return dao.<Pendencia>runNamedQuery("Pendencia.findAllByDeclaracaoUsoId").setParam("id", id).getResultList();
	}

	@Override
	@Audited
	public Pendencia save(Pendencia model) throws SGIException {
		if (model.getTecnicoAtualizacao() == null) {
			throw new SGIErrorException("Pendência não cadastrada pois o  usuário logado não é um técnico. ");
		}

		if (model.getId() == null) {
			model.setSituacao(SituacaoPendencia.ABERTA);
		}

		if (model.getDataCriacao() == null) {
			model.setDataCriacao(new Date());
		}

		return super.save(model);
	}

	@Override
	public List<Pendencia> findAllAbertasByDeclaracaoUsoId(Integer id) throws SGIException {
		return dao.<Pendencia>runNamedQuery("Pendencia.findAllAbertaByDeclaracaoUsoId").setParam("id", id).setParam("situacao", SituacaoPendencia.ABERTA).getResultList();
	}


}

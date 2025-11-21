package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.InfraEstrutura;
import br.gov.ms.imasul.siriema.entity.InfraEstruturaTipoIntervencao;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IInfraEstruturaBO extends IBaseBO<InfraEstrutura> {

	List<InfraEstruturaTipoIntervencao> getTipoIntervencoes(InfraEstrutura model) throws SGIException;

	InfraEstrutura save(InfraEstrutura model, List<InfraEstruturaTipoIntervencao> list) throws SGIException;
}
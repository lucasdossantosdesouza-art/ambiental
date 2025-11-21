package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.InteressadoDeclaracaoUso;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;
import javax.ejb.Stateless;
import java.util.List;

@Local(IInteressadoDeclaracaoUsoBO.class)
@Stateless(name = "InteressadoDeclaracaoUsoBO")
public class InteressadoDeclaracaoUsoBO extends BaseBO<InteressadoDeclaracaoUso> implements IInteressadoDeclaracaoUsoBO {

    @Override
    public InteressadoDeclaracaoUso findByDeclaracaoUsoAndInteressado(Integer declaracaoUsoId, Integer interessadoId) throws SGIException {
        try {
            return dao.<InteressadoDeclaracaoUso> runNamedQuery("InteressadoDeclaracaoUso.findByDeclaracaoUsoAndInteressado")
                    .setParam("declaracaoUsoId", declaracaoUsoId)
                    .setParam("interessadoId", interessadoId)
                    .getSingleResult();

        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public List<InteressadoDeclaracaoUso> findByDeclaracaoUso(Integer declaracaoUsoId) throws SGIException {
        try {
            return dao.<InteressadoDeclaracaoUso> runNamedQuery("InteressadoDeclaracaoUso.findByDeclaracaoUso")
                    .setParam("declaracaoUsoId", declaracaoUsoId)
                    .getResultList();
        } catch (Exception e) {
            return null;
        }
    }
}
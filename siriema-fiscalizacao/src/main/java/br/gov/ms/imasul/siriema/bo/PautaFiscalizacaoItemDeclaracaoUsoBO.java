package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.PautaFiscalizacaoItemDeclaracaoUso;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;


@Default
@Stateless(name = "PautaFiscalizacaoItemDeclaracaoUsoBO ")
@Local(IPautaFiscalizacaoItemDeclaracaoDeUsoBO.class)
public class PautaFiscalizacaoItemDeclaracaoUsoBO extends BaseBO<PautaFiscalizacaoItemDeclaracaoUso>
        implements IPautaFiscalizacaoItemDeclaracaoDeUsoBO {

    @Audited @Override
    public PautaFiscalizacaoItemDeclaracaoUso save(PautaFiscalizacaoItemDeclaracaoUso model) throws SGIException {
        try {
            this.setupSave(model);
            model = super.save(model);
            return model;
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), Level.ERROR);
        }
    }

    private void setupSave(PautaFiscalizacaoItemDeclaracaoUso model) {
        if(model == null)
            throw new SGIErrorException("Declaração de Uso não pode ser vazia.");
    }
}
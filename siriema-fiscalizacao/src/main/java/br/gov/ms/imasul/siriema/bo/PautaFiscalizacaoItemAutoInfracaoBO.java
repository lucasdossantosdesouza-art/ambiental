package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.PautaFiscalizacaoItemAutoInfracao;
import br.gov.ms.imasul.siriema.entity.PautaFiscalizacaoItemProcessoLicenca;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;


@Default
@Stateless(name = "IPautaFiscalizacaoItemAutoInfracaoBO")
@Local(IPautaFiscalizacaoItemAutoInfracaoBO.class)
public class PautaFiscalizacaoItemAutoInfracaoBO extends BaseBO<PautaFiscalizacaoItemAutoInfracao>
        implements IPautaFiscalizacaoItemAutoInfracaoBO {

    @Audited
    public PautaFiscalizacaoItemAutoInfracao save(PautaFiscalizacaoItemAutoInfracao itemAutoInfracao) throws SGIException {
        try {
            this.setupSave(itemAutoInfracao);
            itemAutoInfracao = super.save(itemAutoInfracao);
            return itemAutoInfracao;
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), Level.ERROR);
        }
    }

    private void setupSave(PautaFiscalizacaoItemAutoInfracao itemAutoInfracao) {
        if(itemAutoInfracao == null)
            throw new SGIErrorException("Auto Infração não pode ser vazio.");
    }
}
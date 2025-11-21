package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.SituacaoItemPauta;
import br.gov.ms.imasul.siriema.entity.PautaFiscalizacaoItem;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;

@Default
@Stateless(name = "PautaFiscalizacaoItemBO")
@Local(IPautaFiscalizacaoItemBO.class)
public class PautaFiscalizacaoItemBO extends BaseBO<PautaFiscalizacaoItem> implements IPautaFiscalizacaoItemBO {

    @Audited
    public PautaFiscalizacaoItem save(PautaFiscalizacaoItem item) throws SGIException {
        try {
            this.validateSave(item);
            PautaFiscalizacaoItem pautaFiscalizacaoItem = super.save(item);
            return pautaFiscalizacaoItem;
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    private void validateSave(PautaFiscalizacaoItem item) {
        if (item == null)
            throw new SGIErrorException(
                    "Centro de Informação - Preenchimento obrigatório.");
    }

    @Override
    public void delete(PautaFiscalizacaoItem item) throws SGIException {
        if(SituacaoItemPauta.REALIZADA.equals(item.getSituacao())){
            throw new SGIErrorException(
                    "A pauta de fiscalização não pode ser excluída pois não está mais em elaboração");
        }
        super.delete(item);
    }

}
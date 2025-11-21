package br.gov.ms.imasul.siriema.consumer;


import br.gov.ms.imasul.siriema.bo.BaseConsumer;
import br.gov.ms.imasul.siriema.domain.wrapper.OficioMinisterioPublicoPrazoDilacaoWrapper;
import br.gov.ms.imasul.siriema.entity.OficioMinisterioPublicoPrazoDilacao;
import br.gov.ms.imasul.siriema.util.ConsumerUtil;
import br.gov.ms.sgi.crud.exception.SGIInfoException;

import javax.annotation.PostConstruct;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
public class ConsumerOficioMinisterioPublicoPrazoDilacao extends BaseConsumer<OficioMinisterioPublicoPrazoDilacaoWrapper> implements Serializable {


    @Inject
    private ConsumerUtil<OficioMinisterioPublicoPrazoDilacao> consumerUtil;


    public ConsumerOficioMinisterioPublicoPrazoDilacao() {
        super("oficio-mp/oficio-prazo-dilacao");

    }

    @PostConstruct
    public void init(){
        consumerUtil.setClasse(OficioMinisterioPublicoPrazoDilacao.class);
    }

    public OficioMinisterioPublicoPrazoDilacaoWrapper dilatarPrazoOficioMinisterioPublico(OficioMinisterioPublicoPrazoDilacaoWrapper model) {
        try {
            return getConsumerUtil().getSingleResultByExecutePostJson(getJsonModel(model), getUrlDilatarPrazoOficioMinisterioPublico(), getPorta());
        } catch (Exception e) {
            throw new SGIInfoException(e.getMessage());
        }
    }

    public List<OficioMinisterioPublicoPrazoDilacaoWrapper> findPrazosDilacoesByOficio(Integer idOficio) {
        try {
            return getConsumerUtil().getListResultByExecuteGetPathVariable(idOficio, getUrlFindPrazosDilacoesByOficio(), getPorta());
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIInfoException(e.getMessage());
        }
    }

    private String getUrlDilatarPrazoOficioMinisterioPublico() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.dilatarPrazoOficioMinisterioPublico");
    }

    private String getUrlFindPrazosDilacoesByOficio() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findPrazoDilacaoByOficio");
    }
}

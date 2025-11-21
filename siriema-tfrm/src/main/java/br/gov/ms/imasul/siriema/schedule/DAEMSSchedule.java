package br.gov.ms.imasul.siriema.schedule;

import br.com.nexen.florestal.domain.wrapper.InfoDAEMSPagasWrapper;
import br.com.nexen.florestal.webservice.daemswebserviceclient.imp.DaemsWebServiceClientImp;
import br.gov.ms.imasul.siriema.domain.SituacaoDAEMS;
import br.gov.ms.imasul.siriema.entity.DAEMS;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.swing.text.MaskFormatter;
import javax.xml.ws.WebServiceException;
import java.text.ParseException;
import java.text.SimpleDateFormat;

@Stateless
@LocalBean
public class DAEMSSchedule extends BaseBO<DAEMS> {

    @Inject
    private DaemsWebServiceClientImp daemsWebServiceClientImp;

    public void atualizaDAEMSTFRM() throws SGIException, ParseException {

        try{

            InfoDAEMSPagasWrapper infoDaemsPagas = daemsWebServiceClientImp.consultarDAEMSPagos("518","IMASUL","IMASUL","");

            if (infoDaemsPagas == null || (infoDaemsPagas.getMensagemErro() != null && !infoDaemsPagas.getMensagemErro().isEmpty())) {
                throw new WebServiceException(infoDaemsPagas.getMensagemErro());
            }

            MaskFormatter maskFormatter = new MaskFormatter("###.###.###-##");
            maskFormatter.setValueContainsLiteralCharacters(false);

            SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy");

            for(InfoDAEMSPagasWrapper.DAEMSWrapper daemsPaga : infoDaemsPagas.getDaemsPagas()) {
                String numeroDaems = daemsPaga.getNumeroDaems();
                String dataPagamento = daemsPaga.getDataPagamento();
                String valorPago = daemsPaga.getValorPago();

                DAEMS daems = findByNumeroDocumento(maskFormatter.valueToString(numeroDaems));

                if (daems != null && !SituacaoDAEMS.PAGO.equals(daems.getSituacao())) {
                    daems.setDataPagamentoRealizado(dateFormat.parse(dataPagamento));
                    daems.setValorPagamento(Double.valueOf(valorPago));
                    if (daems.getValorPagamento() >= daems.getValorTotal()) {
                        daems.setSituacao(SituacaoDAEMS.PAGO);
                    } else {
                        daems.setSituacao(SituacaoDAEMS.PAGO_PARCIALMENTE);
                    }
                    save(daems);
                }
            }
        }  catch (SGIException e) {
            e.printStackTrace() ;
        }
    }

    public DAEMS findByNumeroDocumento(String numeroDocumento) throws SGIException {
        try {
            return dao.<DAEMS> runNamedQuery("DAEMS.findByNumeroDocumento")
                    .setParam("numeroDocumento", numeroDocumento).getSingleResult();
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

}

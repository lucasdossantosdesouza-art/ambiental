package br.gov.ms.imasul.siriema.schedule;

import br.gov.ms.imasul.siriema.bo.IOficioPendenciaBO;
import br.gov.ms.imasul.siriema.bo.IProcessoAdministrativoBO;
import br.gov.ms.imasul.siriema.bo.LicenciamentoAmbientalBO;
import br.gov.ms.imasul.siriema.domain.CategoriaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.domain.SituacaoOficioPendencia;
import br.gov.ms.imasul.siriema.entity.LicenciamentoAmbiental;
import br.gov.ms.imasul.siriema.entity.OficioPendencia;
import br.gov.ms.imasul.siriema.exception.FalhaEnvioEmailException;
import br.gov.ms.imasul.siriema.mail.MailSenderUtil;
import br.gov.ms.imasul.siriema.util.Util;
import br.gov.ms.sgi.crud.exception.SGIException;
import com.sun.xml.rpc.encoding.DeserializationException;

import javax.ejb.EJB;
import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Stateless
@LocalBean
public class OficioPendenciaLicenciamentoAmbientalSchedule {

    @EJB
    IOficioPendenciaBO oficioPendenciaBO;

    @EJB
    IProcessoAdministrativoBO processoAdministrativoBO;

    @EJB
    LicenciamentoAmbientalBO licenciamentoAmbientalBO;

    /**
     *  Verificador diário para identificar e arquivar os Processos de Licenciamento Ambiental que possuem Ofícios de
     *  Pendência não respondidos dentro do prazo configurado no Tipo de Processo.
     */
    public void verificarOficioPendenciaVencido() throws SGIException {
        try {

            Date dataAtual = new Date();
            Date dataAtualFormatada = Util.format(dataAtual, "dd/MM/yyyy");

            //buscar todos os oficio que estão na situacao de enviado e não foram arquivados ainda
            List<OficioPendencia> listOficioPendencia = licenciamentoAmbientalBO.findOficioPendenciaBySituacao(SituacaoOficioPendencia.ENVIADO);

            MailSenderUtil mail = new MailSenderUtil("","");
            String messageTemplate = mail.templateFromFile("gpla/templates/arquivarLicenciamentoAmbiental.html");

            for (OficioPendencia oficioPendencia : listOficioPendencia) {
                if(oficioPendencia.getDataVencimento() != null) {
                    LicenciamentoAmbiental licenciamentoAmbiental = (LicenciamentoAmbiental) oficioPendencia.getProcessoAdministrativo();
                    if(oficioPendencia.getDataVencimento() == null){
                        oficioPendenciaBO.atualizaDataVencimento(oficioPendencia, oficioPendencia.getProcessoAdministrativo().getTipoProcesso().getPrazo());
                    }
                    Date dataVencimento = Util.format(oficioPendencia.getDataVencimento(), "dd/MM/yyyy");

                    //verificar se venceu e não está na etapa arquivamento
                    if(dataVencimento.before(dataAtualFormatada)) {
                        oficioPendencia.setSituacao(SituacaoOficioPendencia.NAO_ATENDIDO);
                        oficioPendenciaBO.save(oficioPendencia);
                        licenciamentoAmbientalBO.arquivaLicenciamento(mail.getHostName(), oficioPendencia);                        
                    }
                }
            }

            try {
                for (OficioPendencia oficioPendencia : listOficioPendencia) {
                    Date dataVencimento = Util.format(oficioPendencia.getDataVencimento(), "dd/MM/yyyy");
                    //verificar se venceu e não está na etapa arquivamento
                    if(dataVencimento.before(dataAtualFormatada)) {
                        licenciamentoAmbientalBO.enviarEmailLicenciamentoAmbiental((LicenciamentoAmbiental)oficioPendencia.getProcessoAdministrativo(), oficioPendencia);
                    }

                }
            } catch (FalhaEnvioEmailException e) {
                e.printStackTrace();
            }

        } catch (Exception e) {
            System.out.println("@Schedule->LicenciamentoAmbiental->verificarOficioPendenciaVencido ... ERRO");
            e.printStackTrace();
            return;
        }
        System.out.println("@Schedule->LicenciamentoAmbiental->verificarOficioPendenciaVencido ... OK");
    }
}

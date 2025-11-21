package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.RazaoCompensacao;
import br.gov.ms.imasul.siriema.domain.SituacaoCar;
import br.gov.ms.imasul.siriema.domain.SituacaoPendencia;
import br.gov.ms.imasul.siriema.domain.TipoPendenciaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoPendencia;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Date;

@Default
@Stateless(name = "PendenciaCarBO")
@Local(IPendenciaCarBO.class)
public class PendenciaCarBO extends BaseBO<CAR> implements IPendenciaCarBO {

    @EJB
    IProcessoAdministrativoPendenciaBO processoAdministrativoPendenciaBO;

    @EJB
    PendenciaTransacaoBO pendenciaTransacaoBO;

    @EJB
    PendenciaPassivoAppBO pendenciaPassivoAppBO;

    @EJB
    PendenciaPassivoRLBO pendenciaPassivoRLBO;

    @EJB
    PendenciaAlternativaCompensacaoBO pendenciaAlternativaCompensacaoBO;

    @EJB
    PendenciaCompensacaoCARBO pendenciaCompensacaoCARBO;

    @EJB
    PendenciaFinanceiraCARBO pendenciaFinanceiraCARBO;

    @EJB
    PendenciaCompensacaoCARTCraeBeneficiarioBO pendenciaCompensacaoCARTCraeBeneficiarioBO;

    @EJB
    PendenciaCompensacaoCARTCraeDoadorBO pendenciaCompensacaoCARTCraeDoadorBO;

    /*
    * RF001.79 - Após finalização da análise automática do CAR, o sistema deve
    * criar Pendência para o CAR nas seguintes situações:
    */
    @Override
    public CAR criaPendenciaCasoNecessario(CAR model) {
        try {
            if(model != null) {
                pendenciaPassivoAppBO.processar(model);

                pendenciaPassivoRLBO.processar(model);

                pendenciaAlternativaCompensacaoBO.processar(model);

                pendenciaCompensacaoCARBO.processar(model);

                pendenciaCompensacaoCARTCraeBeneficiarioBO.processar(model);

                if (model != null && model.getSituacaoCar().equals(SituacaoCar.INSCRITO)) {
                    pendenciaFinanceiraCARBO.processar(model);
                }
            }
        } catch (Exception e) {
            String message = "Ocorreu um erro durante a criação de pendências.";
            StringWriter stack = new StringWriter();
            e.printStackTrace(new PrintWriter(stack));
            logger.error(stack.toString());
            throw new SGIException(message, SGIException.Level.ERROR);
        }
        return model;
    }

    @Override
    public void criaPendenciaDocumentacaoTCRAEEDeixaCarPendente(CAR model, RazaoCompensacao razaoCompensacao) {
        ProcessoAdministrativoPendencia pendencia = new ProcessoAdministrativoPendencia();
        pendencia.setTitulo(razaoCompensacao.getTituloPendenciaDocumentalTCRAEByRazaoCompensacao(razaoCompensacao));
        pendencia.setTipo(TipoPendenciaProcessoAdministrativo.DOCUMENTAL_TCRAE);
        pendencia.setDescricao(razaoCompensacao.getDescricaoPendenciaDocumentalTCRAEByRazaoCompensacao(razaoCompensacao));
        pendencia.setSituacao(SituacaoPendencia.ABERTA);
        pendencia.setDataCriacao(new Date());
        pendencia.setProcessoAdministrativo(model);

        model.getProcessoAdministrativoPendencias().add(pendencia);

        processoAdministrativoPendenciaBO.save(pendencia);

    }

    @Override
    public CAR resolvePendenciasDeTransacao(CAR car) throws SGIException {
        return pendenciaTransacaoBO.getPendenciasDeTransacaoParaResolucao(car);
    }

}

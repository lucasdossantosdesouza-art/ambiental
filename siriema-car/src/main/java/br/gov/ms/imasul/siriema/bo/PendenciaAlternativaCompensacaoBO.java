package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.TipoPendenciaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoPendencia;

import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.enterprise.inject.Default;
import java.util.Date;
import java.util.EnumSet;
import java.util.List;

@Default
@Stateless
public class PendenciaAlternativaCompensacaoBO extends BasePendenciaCARBO {

    private static final long serialVersionUID = 1L;

    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public void processar(CAR model){

        if (verificaAlternativaCompensacaoCarAndReservaLegalEmOutroImovelCondominio(model)
                && temMenosQueQuatroModulosFiscaisAndPossuiPassivoApp(model)
                || temMenosQueQuatroModulosFiscaisAndNotPossuiApp(model) || temMaisQueQuatroModuloFiscais(model)) {
            createPendenciaAlternativaCompensacao(model);
        } else {
            resolvePendenciaAlternativaCompensacao(model);
        }
    }

    public boolean verificaAlternativaCompensacaoCarAndReservaLegalEmOutroImovelCondominio(CAR model) {

        return (model.getAlternativasCompensacaoCar() == null || model.getAlternativasCompensacaoCar().isEmpty())
                && (model.getPossuiRLEmOutroImovelCondominio() == null ? false : model.getPossuiRLEmOutroImovelCondominio());
    }

    public boolean temMenosQueQuatroModulosFiscaisAndPossuiPassivoApp(CAR model) {
        return (model.getAlternativasCompensacaoCar() == null || model.getAlternativasCompensacaoCar().isEmpty())
                && (model.getPossuiRLEmOutroImovelCondominio() != null && model.getPossuiRLEmOutroImovelCondominio())
                && model.getRegularizacaoPassivoApp().getPossuiPassivoApp()
                && model.getImovel().getQuantidadeModuloFiscal() < 4.0d;
    }

    public boolean temMenosQueQuatroModulosFiscaisAndNotPossuiApp(CAR model) {
        return (model.getAlternativasCompensacaoCar() == null || model.getAlternativasCompensacaoCar().isEmpty())
                && (model.getPossuiRLEmOutroImovelCondominio() != null && model.getPossuiRLEmOutroImovelCondominio())
                && !model.getRegularizacaoPassivoApp().getPossuiPassivoApp()
                && !model.getAderirPrograma()
                && model.getImovel().getQuantidadeModuloFiscal() <=4.0d;
    }

    public boolean temMaisQueQuatroModuloFiscais(CAR model){
        if (model.getRegularizacaoPassivoApp()!= null &&
                model.getRegularizacaoPassivoApp().getPossuiPassivoApp()!= null &&
                    model.getRegularizacaoPassivoApp().getPossuiPassivoApp()) {
            return (model.getAlternativasCompensacaoCar() == null || model.getAlternativasCompensacaoCar().isEmpty())
                    && (model.getPossuiRLEmOutroImovelCondominio() != null && model.getPossuiRLEmOutroImovelCondominio())
                    && model.getImovel().getQuantidadeModuloFiscal() > 4.0d;
        } else {
            return (model.getAlternativasCompensacaoCar() == null || model.getAlternativasCompensacaoCar().isEmpty())
                    && (model.getPossuiRLEmOutroImovelCondominio() != null && model.getPossuiRLEmOutroImovelCondominio())
                    && !model.getRegularizacaoPassivoApp().getPossuiPassivoApp()
                    && !model.getAderirPrograma()
                    && model.getImovel().getQuantidadeModuloFiscal() > 4.0d;
        }

    }

    public void createPendenciaAlternativaCompensacao(CAR model) {
        List<ProcessoAdministrativoPendencia> pendenciasRL = pendenciaCarRepository.getPendenciasAbertasByTipo(
                model,
                EnumSet.of(TipoPendenciaProcessoAdministrativo.ALTERNATIVA_COMPENSACAO));
        if (pendenciasRL.isEmpty()) {
            ProcessoAdministrativoPendencia pendencia = buildPendenciaAlternativaCompensacao(model);
            super.save(pendencia);
        }
    }

    public ProcessoAdministrativoPendencia buildPendenciaAlternativaCompensacao(CAR model) {
        ProcessoAdministrativoPendencia pendencia = createPendencia(model, TipoPendenciaProcessoAdministrativo.ALTERNATIVA_COMPENSACAO);

        pendencia.setTitulo(TipoPendenciaProcessoAdministrativo.ALTERNATIVA_COMPENSACAO.getValor());
        pendencia.setDataCriacao(new Date());
        pendencia.setPrazo(null);
        pendencia.setProcessoAdministrativo(model);
        pendencia.setDataFinalizacao(null);
        pendencia.setArquivo(null);
        pendencia.setDescricao("Pendência gerada automaticamente pelo sistema: "
                + "	A análise técnica deste CAR está condicionada a apresentação de proposta transação de Reserva Legal em Condomínio ou Coletiva."
                + "  Este CAR está pendente até que doador e beneficiário do condomínio indiquem um ao outro com seus respectivos papéis e/ou as quantidades de áreas informadas sejam as mesmas.");

        return pendencia;
    }

    private void resolvePendenciaAlternativaCompensacao(CAR model) {
        resolvePendenciaCar(model,TipoPendenciaProcessoAdministrativo.ALTERNATIVA_COMPENSACAO);
    }
}



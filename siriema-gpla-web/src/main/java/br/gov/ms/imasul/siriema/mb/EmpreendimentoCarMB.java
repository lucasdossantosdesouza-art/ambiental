package br.gov.ms.imasul.siriema.mb;

import br.gov.ms.imasul.siriema.bo.IEmpreendimentoCarBO;
import br.gov.ms.imasul.siriema.bo.ProcessoBO;
import br.gov.ms.imasul.siriema.domain.SituacaoCar;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.Caminho;
import br.gov.ms.imasul.siriema.entity.Processo;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.util.FacesUtil;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;
import java.util.Date;

@Named
@ConversationScoped
public class EmpreendimentoCarMB extends BaseMB<CAR> {

    @EJB
    private IEmpreendimentoCarBO empreendimentoCarBO;

    @Inject
    private SecurityMB security;

    @EJB
    private ProcessoBO processoBO;

    private Integer carId;

    private String numeroProcesso;

    public void preRenderViewEmpreendimentoCar() {

        try {
            CAR car = empreendimentoCarBO.findById(CAR.class, carId);
            Processo processo = processoBO.findByNumero(numeroProcesso);
            if(SituacaoCar.APROVADO.equals(car.getSituacaoCar())) {
                notificacaoLegado("Não é necessário impedir a edição ou retificação de um CAR Regular.", SGIException.Level.INFO);
                return;
            }

            if(SituacaoCar.INCOMPLETO.equals(car.getSituacaoCar()) || SituacaoCar.EM_RETIFICACAO.equals(car.getSituacaoCar())) {
                notificacaoLegado("Não é possível impedir a edição ou a retificação de um CAR Incompleto ou Em Retificação, solicite a conclusão do CAR ao cadastrante.", SGIException.Level.INFO);
                return;
            }

            Caminho caminho = processoBO.findCaminhoByProcesso(processo);
            if(!security.getLoggedIn().getPkPessoa().equals(caminho.getTecnico().getPkPessoa())) {
                notificacaoLegado("A edição do CAR só pode ser impedida pelo técnico responsável pela análise do processo de licenciamento.", SGIException.Level.INFO);
                return;
            }

            if(SituacaoCar.INSCRITO.equals(car.getSituacaoCar()) || SituacaoCar.PENDENTE.equals(car.getSituacaoCar()) || SituacaoCar.IRREGULAR.equals(car.getSituacaoCar())) {
                car.setBloqueadoEdicao(Boolean.TRUE);
                car.setOrigemBloqueio(numeroProcesso);
                car.setTecnicoBloqueioEdicao(security.getLoggedIn());
                car.setDataBloqueioEdicao(new Date());
                empreendimentoCarBO.save(car);
                notificacaoLegado("CAR bloqueado com sucesso.", SGIException.Level.INFO);
            }

        } catch (Exception e) {
            facesUtil.addErrorMessage(null, e.getMessage());
            return;
        }

    }

    private void notificacaoLegado(String message, SGIException.Level level ) {
        facesUtil.addLegacyMessage(message, level);
        FacesUtil.getNavigationHandler().performNavigation("/jsp/core/CloseWindow.jsp");
    }


    public Integer getCarId() {
        return carId;
    }

    public void setCarId(Integer carId) {
        this.carId = carId;
    }

    public String getNumeroProcesso() {
        return numeroProcesso;
    }

    public void setNumeroProcesso(String numeroProcesso) {
        this.numeroProcesso = numeroProcesso;
    }
}

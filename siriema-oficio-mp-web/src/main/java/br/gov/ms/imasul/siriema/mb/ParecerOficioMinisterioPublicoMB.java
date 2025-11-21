package br.gov.ms.imasul.siriema.mb;

import br.gov.ms.imasul.siriema.consumer.ConsumerOficioMinisterioPublico;
import br.gov.ms.imasul.siriema.consumer.ConsumerParecerOficio;
import br.gov.ms.imasul.siriema.domain.TipoParecer;
import br.gov.ms.imasul.siriema.domain.wrapper.ParecerWrapper;
import br.gov.ms.imasul.siriema.entity.OficioMinisterioPublico;
import br.gov.ms.imasul.siriema.entity.ParecerProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseCDIMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import org.primefaces.event.FileUploadEvent;

import javax.annotation.PostConstruct;
import javax.enterprise.context.ConversationScoped;
import javax.faces.event.PhaseId;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Named
@ConversationScoped
public class ParecerOficioMinisterioPublicoMB extends BaseCDIMB<ParecerProcessoAdministrativo> implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    UploadMB uploadMB;

    @Inject
    SecurityMB securityMB;

    @Inject
    private OficioMinisterioPublicoInternoMB oficioMPInternoMB;

    @Inject
    private ConsumerOficioMinisterioPublico consumer;

    @Inject
    private ConsumerParecerOficio consumerParecer;

    private ParecerWrapper parecerWrapper;

    private String arquivoParecer;
    private OficioMinisterioPublico oficio;
    private boolean editar;

    @PostConstruct
    private void init() {
        setBo(consumerParecer);
        oficio = oficioMPInternoMB.getModel();
        this.parecerWrapper = new ParecerWrapper();
    }



    public PessoaFisica getTecnico(){
        return (PessoaFisica)securityMB.getLoggedIn();
    }

    public boolean podeEditarProcesso() {
//        Tramitacao tramitacao = this.model.getTramitacaoAtual();
//        if(tramitacao != null){
//            Pessoa tecnicoResponsavel = tramitacao.getTecnico();
//            return this.getTecnico().equals(tecnicoResponsavel);
//        }
//        return false;
        //TODO Implementar a chamada a um servico que verifica se pode editar o processo
        return true;
    }

    public void excluirParecer() {
        if (!getTecnico().getId().equals(parecerWrapper.getIdTecnico())) {
            facesUtil.addErrorMessage(null, "Somente o tecnico que criou esse parecer pode exclui-lo. ");
            parecerWrapper = new ParecerWrapper();
            return;
        }
        consumerParecer.deleteParecer(parecerWrapper.getIdParecer());
        recarregaPareceres();
    }

    public void salvar(){
        try {
            if(!isEditar()) {
                this.parecerWrapper.setIdOficio(oficio.getId());
                this.parecerWrapper.setIdTecnico(getTecnico().getId());
                this.parecerWrapper.setObservacao(parecerWrapper.getObservacao());
            }
            this.parecerWrapper = consumerParecer.save(parecerWrapper);
            recarregaPareceres();
        } catch (Exception e) {
            e.printStackTrace();
            String defaultMessage = "Ocorreu um erro ao tentar salvar o parecer.";
            String message = e.getMessage() != null ? e.getMessage() : defaultMessage;
            facesUtil.addErrorMessage(null, message);
        }
    }

    public void resetCamposParecer() {
        setEditar(false);
        this.parecerWrapper = new ParecerWrapper();
    }

    public void editarParecer() {
        if(parecerWrapper == null){
            facesUtil.addWarningMessage(null, "Selecione um item para esta operaçao. ");
        } else if(!getTecnico().getId().equals(parecerWrapper.getIdTecnico())) {
            facesUtil.addWarningMessage(null, "Somente o tecnico que criou esse parecer pode editá-lo. ");
        } else {
            setEditar(true);
        }
    }

    public void isValidParecer() {
        if (this.parecerWrapper == null ){
            facesUtil.addWarningMessage(null, "Selecione um item para esta operaçao. ");
        }
    }

    public List<TipoParecer> getListTipoPareceres() {
        return new ArrayList<TipoParecer>(Arrays.asList(TipoParecer.values()));
    }

    public String viewAnaliseDetail() {
        return "/oficio/analise/analise?faces-redirect=true";
    }


    public String fechar(){
        return facesUtil.redirectToPage("analisar.xhtml");
    }

    public void uploadArquivoParecer(FileUploadEvent event) throws SGIException {
        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            if (this.parecerWrapper != null) {
                String path = uploadMB.doUpload(event);
                this.parecerWrapper.setArquivo(path);
            }
        }
    }

    private void recarregaPareceres(){
        oficioMPInternoMB.carregarPareceres();
    }

    public boolean isEditar() {
        return editar;
    }

    public void setEditar(boolean editar) {
        this.editar = editar;
    }

    public ParecerWrapper getParecerWrapper() {
        return this.parecerWrapper;
    }

    public void setParecerWrapper(ParecerWrapper parecerWrapper) {
        this.parecerWrapper = parecerWrapper;
    }

    public String getArquivoParecer() {
        return arquivoParecer;
    }

    public void setArquivoParecer(String arquivoParecer) {
        this.arquivoParecer = arquivoParecer;
    }
}

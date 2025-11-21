package br.gov.ms.imasul.siriema.mb;


import br.gov.ms.imasul.siriema.consumer.ConsumerDiligenciaOficioMinisterioPublico;
import br.gov.ms.imasul.siriema.consumer.ConsumerOficioMinisterioPublicoInterno;
import br.gov.ms.imasul.siriema.consumer.ConsumerOficioMinisterioPublicoPrazoDilacao;
import br.gov.ms.imasul.siriema.domain.wrapper.*;
import br.gov.ms.imasul.siriema.entity.Diligencia;
import br.gov.ms.imasul.siriema.entity.OficioMinisterioPublico;
import br.gov.ms.sgi.crud.view.mb.BaseCDIMB;

import javax.annotation.PostConstruct;
import javax.enterprise.context.ConversationScoped;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Named
@ConversationScoped
public class DetalhesAnaliseMB extends BaseCDIMB<OficioMinisterioPublico> implements Serializable{

    private static final long serialVersionUID = 1L;

    @Inject
    private OficioMinisterioPublicoInternoMB oficioMpInternoMB;

    @Inject
    private ConsumerOficioMinisterioPublicoInterno consumerInterno;

    @Inject
    private ConsumerOficioMinisterioPublicoPrazoDilacao consumerPrazoDilacao;
    @Inject
    private ConsumerDiligenciaOficioMinisterioPublico consumerDiligencia;

    private DetalhesWrapper detalhesWrapper;
    private OficioMinisterioPublico oficio;
    private String caminhoArquivoVisualizador;
    private List<String> arquivosParaGaleria;
    private String lastPage;

    private List<OficioMinisterioPublicoPrazoDilacaoWrapper> oficioMinisterioPublicoPrazosDilacoes;
    private List<DiligenciaWrapper> diligencias;

    @PostConstruct
    public void init()    {
        detalhesWrapper = new DetalhesWrapper();
        arquivosParaGaleria = new ArrayList<>();
        oficioMinisterioPublicoPrazosDilacoes = new ArrayList<>();
        oficio = oficioMpInternoMB.getModel();
        model = oficio;
        if(oficio != null)
            diligencias = consumerDiligencia.findDiligenciaByOficioForDetalhes(oficio.getId());
    }


    public String viewDetalhesInterno(){
        try{
            oficio = oficioMpInternoMB.getModel();
            if(oficio == null)
                oficio = oficioMpInternoMB.getOficioMinisterioPublico();
            setModel(oficio);
            if(oficio != null) {
                lastPage = getCurrentPage();
                carregaDetalhesOficio();
                return facesUtil.redirectToPage("detalhes.xhtml");
            }
            facesUtil.addWarningMessage(null, "Selecione um item para realizar a operação.");
        }catch (Exception e){
            facesUtil.addErrorMessage(null, e.getMessage());
        }
        return null;
    }


    public String viewDetalhesExterno(OficioMinisterioPublico oficio){
        try {
            this.oficio = oficio;
            if (this.oficio != null) {
                beginConversation();
                lastPage = getCurrentPage();
                carregaDetalhesOficio();
                return facesUtil.redirectToPage("/oficio/externo/detail.xhtml");
            }
            facesUtil.addWarningMessage(null, "Selecione um item para realizar a operação.");
        }catch (Exception e){
            facesUtil.addErrorMessage(null, e.getMessage());
            return null;
        }
        return null;
    }

    public void carregaDetalhesOficio() throws Exception {
        detalhesWrapper = consumerInterno.getDetalhesAnaliseOficio(oficio);
        oficioMinisterioPublicoPrazosDilacoes = consumerPrazoDilacao.findPrazosDilacoesByOficio(oficio.getId());
        diligencias = consumerDiligencia.findDiligenciaByOficioForDetalhes(oficio.getId());
    }

    public List<String> getArquivosParaGaleria() {
      return arquivosParaGaleria;
    }

    public void buildArquivosGaleria(String view){
        if("pareceres".equals(view)){
            arquivosParaGaleria = getArquivosPareceres();
        } else if("anexos".equals(view)){
            arquivosParaGaleria = getArquivosDocumentos();
        }
    }


    public List<String> getArquivosDocumentos() {
        List<String> arquivos = new ArrayList<>();
        for (DocumentoAnexadoWrapper documento : detalhesWrapper.getAnexosWrapper()) {
            arquivos.add(documento.getArquivo());
        }
        return arquivos;
    }

    public List<String> getArquivosPareceres() {
        List<String> arquivos = new ArrayList<>();
        for (ParecerWrapper parecer: detalhesWrapper.getPareceresWrapper()) {
            arquivos.add(parecer.getArquivo());
        }
        return arquivos;
    }

    public String cancel(){
        return facesUtil.redirectToPage(lastPage);
    }

    private String getCurrentPage(){
        HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
        return  request.getRequestURI();
    }

    public DetalhesWrapper getDetalhesWrapper() {
        return detalhesWrapper;
    }

    public void setDetalhesWrapper(DetalhesWrapper detalhesWrapper) {
        this.detalhesWrapper = detalhesWrapper;
    }

    public String getCaminhoArquivoVisualizador() {
        return caminhoArquivoVisualizador;
    }

    public void setCaminhoArquivoVisualizador(String caminhoArquivoVisualizador) {
        this.caminhoArquivoVisualizador = caminhoArquivoVisualizador;
    }

    public List<OficioMinisterioPublicoPrazoDilacaoWrapper> getOficioMinisterioPublicoPrazosDilacoes() {
        return oficioMinisterioPublicoPrazosDilacoes;
    }

    public void setOficioMinisterioPublicoPrazosDilacoes(List<OficioMinisterioPublicoPrazoDilacaoWrapper> oficioMinisterioPublicoPrazosDilacoes) {
        this.oficioMinisterioPublicoPrazosDilacoes = oficioMinisterioPublicoPrazosDilacoes;
    }

    public List<DiligenciaWrapper> getDiligencias() {
        return diligencias;
    }

    public void setDiligencias(List<DiligenciaWrapper> diligencias) {
        this.diligencias = diligencias;
    }
}

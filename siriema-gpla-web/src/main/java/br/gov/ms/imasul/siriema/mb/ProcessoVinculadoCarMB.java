package br.gov.ms.imasul.siriema.mb;

import br.gov.ms.imasul.siriema.bo.ILicencaBO;
import br.gov.ms.imasul.siriema.bo.ProcessoBO;
import br.gov.ms.imasul.siriema.bo.ProcessoEmpreendimentoBO;
import br.gov.ms.imasul.siriema.domain.SituacaoLicenca;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.util.JasperUtil;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.imasul.siriema.util.ShapeRenderUtil;
import br.gov.ms.imasul.siriema.wrapper.DadosProcessoWrapper;
import br.gov.ms.sgi.crud.view.mb.BaseCDIMB;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import br.gov.ms.sgi.crud.view.util.ReportUtil;
import org.apache.commons.lang.StringUtils;

import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.enterprise.context.spi.CreationalContext;
import javax.enterprise.inject.spi.Bean;
import javax.enterprise.inject.spi.BeanManager;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.inject.Named;
import javax.naming.NamingException;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static br.gov.ms.imasul.siriema.util.cdi.CDIServiceLocator.getBeanManager;

@Named
@ConversationScoped
public class ProcessoVinculadoCarMB extends BaseCDIMB<DadosProcessoWrapper> implements Serializable {

    @EJB
    private ProcessoEmpreendimentoBO processoEmpreendimentoBO;

    @EJB
    private ProcessoBO processoBO;

    @EJB
    private ILicencaBO licencaBO;

    private Integer processoId;

    private Integer carId;

    private DadosProcessoWrapper dadosProcessoWrapper;

    private Licenca licencaDetail;

    private List<ProcessoEmpreendimento> processosExternos = new ArrayList<>();
    private List<DadosProcessoWrapper> processosConcluidos = new ArrayList<>();
    private List<DadosProcessoWrapper> processosEmAndamento = new ArrayList<>();

    @PostConstruct
    private void init() {
        model = new DadosProcessoWrapper();
    }

    public ProcessoVinculadoCarMB () {

    }

    public void preRenderViewEProcessosVinculadosCar() {
        beginConversation();
        Processo processo = processoBO.findById(Processo.class, processoId);
        this.processosExternos = processoEmpreendimentoBO.findProcessosVinculadosByCar(processo.getEmpreendimento());
        getDadosProcessosConcluidos();
        getDadosProcessosEmAndamento();
    }

    public List<DadosProcessoWrapper> getDadosProcessosConcluidos() {
        List<Processo> processos = processoBO.findProcessosConcluidosByCar(carId);
        for (Processo processo: processos) {
            this.processosConcluidos.add(new DadosProcessoWrapper(processo));
        }
        return this.processosConcluidos;
    }

    public List<DadosProcessoWrapper> getDadosProcessosEmAndamento() {
        List<Processo> processos = processoBO.findProcessosEmAndamentoByCar(carId);
        for (Processo processo: processos) {
            DadosProcessoWrapper dadosProcessoWrapper = new DadosProcessoWrapper(processo);
            Caminho caminhoProcesso = processoBO.findCaminhoEEtapaByProcesso(processo);
            dadosProcessoWrapper.setEtapa(caminhoProcesso.getEtapa().getNome());
            this.processosEmAndamento.add(dadosProcessoWrapper);
        }
        return this.processosEmAndamento;
    }

    public void viewDesenho(DadosProcessoWrapper dadosProcessoWrapper) {
        redirectJsf("/mapa/draw/map.xhtml?"
                + "&empreendimentoId=" + dadosProcessoWrapper.getEmpreendimentoId()
                + "&munId=" + 0
                + "&token=" + 0
                + "&carId=" + dadosProcessoWrapper.getCarId());
    }

    private void redirectJsf(String page) {
        ExternalContext ec = FacesContext.getCurrentInstance().getExternalContext();
        try {
            ec.redirect(ec.getRequestContextPath() + "/" + page);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void preRenderViewDesenho() {
        if (!FacesUtil.isPostback()) {
            Map<String, String> params = FacesUtil.getRequestParameterMap();
            if (!(params.containsKey("empreendimentoId") && params.containsKey("munId") && params.containsKey("carId"))) {
                throw new IllegalArgumentException(
                        "Não é possível carregar a visualização com os parâmetros informados.");
            }
        }
    }

    public Object getBean() {
        String bean =  "processoVinculadoCarMB";
        BeanManager bm = null;
        try {
            bm = getBeanManager();
            Bean mb = bm.getBeans(bean).iterator().next();
            CreationalContext ctx = bm.createCreationalContext(mb);
            ProcessoVinculadoCarMB baseMB = (ProcessoVinculadoCarMB) bm.getReference(mb, mb.getBeanClass(), ctx);
            baseMB.setModel(model);
            return baseMB;
        } catch (NamingException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Licenca findLicencaProcesso(Processo processo){
        List<Licenca> licencas = licencaBO.findAllByProcessoESituacao(processo, SituacaoLicenca.EMITIDA);
        licencaDetail = null;
        if (!licencas.isEmpty()){
            licencaDetail = licencas.get(0);
        }
        return licencaDetail;
    }

    public void imprimirLicenca(DadosProcessoWrapper dadosProcessoWrapper){
        try {
            Processo processo = processoBO.findByNumero(dadosProcessoWrapper.getNumeroProcesso());
            findLicencaProcesso(processo);
            imprimirEmitida(licencaDetail);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void imprimirEmitida(Licenca licenca) throws Exception {
        byte[] pdf = geraImpressao(licenca);
        String fileprefix = "LICENCA_"+licenca.getNumeracaoAnual().replace("/", "");
        ReportUtil.view(fileprefix, pdf);
    }

    private byte[] geraImpressao(Licenca licenca) throws Exception {
        Map<String, Object> params = new HashMap<String, Object>();
        if (licenca != null) {
            if (licenca.getId() == null) {
                throw new NullPointerException("O valor do id da licença é obrigatório.");
            } else {
                params.put("pkLicenca", licenca.getId().toString());
            }
        }

        byte[] documentoLicenca = JasperUtil.export(getCaminhoRelatorio(licenca), params);

        Empreendimento empreendimento = licenca.getProcesso().getEmpreendimento();
        if (empreendimento.possuiShapefile()) {
            byte[] documentoMapa = new ShapeRenderUtil().renderShapeToPDF(licenca);
            return JasperUtil.merge(documentoLicenca, documentoMapa);
        } else {
            return documentoLicenca;
        }
    }

    private String getCaminhoRelatorio(Licenca licenca) {
        String path = null;
        if ( ObjectUtil.allNotNull(licenca,licenca.getRelatorio()) ) {

            String uri = licenca.getRelatorio().getFileName();

            if( ObjectUtil.allNotNull(licenca.getProcesso(),licenca.getProcesso().getEmpreendimento(),licenca.getProcesso().getEmpreendimento().getCar()) ) {
                int indexStr = StringUtils.lastIndexOf(licenca.getRelatorio().getFileName(), ".");
                StringBuilder stringBuilder = new StringBuilder(licenca.getRelatorio().getFileName());
                uri = stringBuilder.insert(indexStr, "CAR").toString();
            }

            path = FacesUtil.getFacesContext().getExternalContext().getRealPath(uri);
        }
        return path;
    }

    public Integer getProcessoId() {
        return processoId;
    }

    public void setProcessoId(Integer processoId) {
        this.processoId = processoId;
    }

    public Integer getCarId() {
        return carId;
    }

    public void setCarId(Integer carId) {
        this.carId = carId;
    }

    public List<ProcessoEmpreendimento> getProcessosExternos() {
        return processosExternos;
    }

    public void setProcessosExternos(List<ProcessoEmpreendimento> processosExternos) {
        this.processosExternos = processosExternos;
    }

    public List<DadosProcessoWrapper> getProcessosConcluidos() {
        return processosConcluidos;
    }

    public void setProcessosConcluidos(List<DadosProcessoWrapper> processosConcluidos) {
        this.processosConcluidos = processosConcluidos;
    }

    public List<DadosProcessoWrapper> getProcessosEmAndamento() {
        return processosEmAndamento;
    }

    public void setProcessosEmAndamento(List<DadosProcessoWrapper> processosEmAndamento) {
        this.processosEmAndamento = processosEmAndamento;
    }

    public DadosProcessoWrapper getDadosProcessoWrapper() {
        return dadosProcessoWrapper;
    }

    public void setDadosProcessoWrapper(DadosProcessoWrapper dadosProcessoWrapper) {
        this.dadosProcessoWrapper = dadosProcessoWrapper;
    }

    public Licenca getLicencaDetail() {
        return licencaDetail;
    }

    public void setLicencaDetail(Licenca licencaDetail) {
        this.licencaDetail = licencaDetail;
    }
}

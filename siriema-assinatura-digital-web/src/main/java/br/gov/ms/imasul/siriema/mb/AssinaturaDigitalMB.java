package br.gov.ms.imasul.siriema.mb;


import br.gov.ms.imasul.siriema.bo.AssinaturaDigitalBO;
import br.gov.ms.imasul.siriema.bo.IAnaliseOutorgaBO;
import br.gov.ms.imasul.siriema.bo.ILicencaBO;
import br.gov.ms.imasul.siriema.bo.IPortariaOutorgaBO;
import br.gov.ms.imasul.siriema.consumer.ConsumerTransparenciaGPLA;
import br.gov.ms.imasul.siriema.domain.EtapaAnaliseTecnicaOutorga;
import br.gov.ms.imasul.siriema.domain.SituacaoAnaliseTecnicaOutorga;
import br.gov.ms.imasul.siriema.domain.VisaoAssinaturaDigital;
import br.gov.ms.imasul.siriema.domain.wrapper.AssinaturaDigitalWrapper;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.service.AssinadorDigitalService;
import br.gov.ms.imasul.siriema.util.JasperUtil;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.imasul.siriema.util.ShapeRenderUtil;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.model.BaseLazyDataModel;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import br.gov.ms.sgi.crud.view.util.ReportUtil;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang.StringUtils;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.SortOrder;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;
import javax.servlet.http.HttpServletRequest;
import java.io.*;
import java.lang.reflect.Type;
import java.util.*;

@Named
@ConversationScoped
public class AssinaturaDigitalMB extends BaseMB<AssinaturaDigital> implements Serializable{

    private VisaoAssinaturaDigital visao;

    private List<AssinaturaDigitalWrapper> assinaturasWrapperSelecionadas = new ArrayList<>();

    private List<AssinaturaDigital> assinaturasSelecionadas = new ArrayList<>();

    @EJB
    private AssinaturaDigitalBO assinaturaDigitalBO;

    @EJB
    private IPortariaOutorgaBO portariaOutorgaBO;

    @EJB
    private IAnaliseOutorgaBO analiseOutorgaBO;

    @EJB
    private ILicencaBO licencaBO;

    @Inject
    SecurityMB securityMB;

    @Inject
    ConsumerTransparenciaGPLA consumerTransparenciaGPLA;

    private boolean somentePortarias;

    private int index = 0;

    @EJB
    private AssinadorDigitalService assinadorDigitalService;

    private String caminhoArquivoVisualizador;

    private byte[] pdf;

    @Resource(lookup = "java:app/data/temp")
    private String path = null;

    List<Object> assinaturasSelecionadasObjects;

    String assinaturasSelecionadasObjectsStr;


    @PostConstruct
    private void init() {
        model = new AssinaturaDigital();
    }

    @Override
    public void loadLazyList() throws Exception {
        lazyList = new BaseLazyDataModel<AssinaturaDigital>() {
            /**
             *
             */
            private static final long serialVersionUID = 1L;

            @Override
            public List<AssinaturaDigital> load(int startingAt, int maxPerPage, String sortField, SortOrder sortOrder, Map<String, String> filters) {
                int tecnicoLogado = securityMB.getLoggedIn().getPkPessoa();
                datasource = assinadorDigitalService.getAssinaturasDigitals( startingAt, maxPerPage, somentePortarias, tecnicoLogado);
                if (getRowCount() == 0) {
                    setRowCount(assinadorDigitalService.getAssinaturasDigitalsCount(somentePortarias, tecnicoLogado));
                }
                setPageSize( maxPerPage );

                return datasource;
            }
        };
    }

    public void lazySearchList() throws Exception {
        if (!filters.isEmpty()) {
            lazyList = new FilteredLazyDataModel(AssinaturaDigital.class, assinaturaDigitalBO, filters);
        }
    }

    @Override
    public void loadList() {
        resetModel();
        this.somentePortarias = index == 0;
        list = assinadorDigitalService.getAssinaturasDigitals( 0, Integer.MAX_VALUE, somentePortarias, securityMB.getLoggedIn().getPkPessoa());//assinaturaDigitalBO.findAll(AssinaturaDigital.class, orderListBy);
    }

    public String geraLicencasEPortariasParaAssinar() throws Exception {

        if(StringUtils.isEmpty( ((PessoaFisica)securityMB.getLoggedIn()).getCargo() )){
            facesUtil.addWarningMessage( null, "Atenção! " +
                    "Não é possível assinar digitalmente um documento com um técnico que não possui seu cargo devidamente cadastrado no sistema. " +
                    "Preencha o campo cargo no cadastro de técnico antes de continuar." );
            return null;
        }

        //validar botaoLicenca
        if(CollectionUtils.isEmpty(assinaturasSelecionadas)){
            facesUtil.addWarningMessage( null, "Favor Selecionar um processo para esta operação." );
            return null;
        }

        if(assinaturasSelecionadas.size() > 3){
            facesUtil.addWarningMessage( null, "Favor Selecionar no máximo 3 processos para esta operação." );
            return null;
        }

        Base64 base64 = new Base64();
        for (AssinaturaDigital assinaturaDigitalSelecionada : assinaturasSelecionadas) {

            assinaturaDigitalSelecionada.setHost(FacesUtil.getRemoteAddr());

            switch (assinaturaDigitalSelecionada.getTipoDocumentoAssinaturaDigital()){
                case LICENCA:
                    try{
                        model = assinaturaDigitalSelecionada;
                        Licenca licenca = licencaBO.findById(Licenca.class,this.model.getAssinaturaDigitalLicenca().getLicenca().getId());
                        this.pdf = geraImpressao(licenca, true);
                        assinaturaDigitalSelecionada.getAssinaturaDigitalLicenca().setArquivoLicenca(this.pdf);
                        model = getModelInstance();
                    } catch (SGIException e) {
                        e.printStackTrace();
                        facesUtil.addErrorMessage(null, "Ocorreu um erro ao processar o recurso de marca d'água de " + assinaturaDigitalSelecionada.getAssinaturaDigitalLicenca().getLicenca().getProcesso().getTipoProcesso().getNome());
                    }
                    break;
                case PORTARIA:
                    try {
                        PortariaOutorga portariaOutorga = portariaOutorgaBO.findById(PortariaOutorga.class, assinaturaDigitalSelecionada.getAssinaturaDigitalPortariaOutorga().getPortariaOutorga().getId());
                        geraPdfBaseParaImpressao(portariaOutorga, isPortariaIndeferida(portariaOutorga), true);
                        assinaturaDigitalSelecionada.getAssinaturaDigitalPortariaOutorga().setArquivoLicenca(this.pdf);
                    } catch (SGIException e) {
                        e.printStackTrace();
                        facesUtil.addErrorMessage(null, "Ocorreu um erro ao processar o recurso de marca d'água de " + assinaturaDigitalSelecionada.getAssinaturaDigitalPortariaOutorga().getPortariaOutorga().getOutorga().getTipoProcesso().<TipoProcessoOutorga>self().getTipoRelatorio().getValor());
                    } catch (Exception e) {
                        e.printStackTrace();
                        facesUtil.addErrorMessage(null, "Ocorreu um erro ao processar o recurso de marca d'água de" + assinaturaDigitalSelecionada.getAssinaturaDigitalPortariaOutorga().getPortariaOutorga().getOutorga().getTipoProcesso().<TipoProcessoOutorga>self().getTipoRelatorio().getValor());
                    }
                    break;
            }
        }
        criarObjetoJSONParaAssinar();

        facesUtil.addInfoMessage(null, "Licença/Portaria pronta para o assinador");



        return null;

    }

    public VisaoAssinaturaDigital getVisao() {

        if (visao == null) {
            atualizarVisao("MINHA_PAUTA");
        }
        return visao;
    }

    public void setVisao(VisaoAssinaturaDigital visao) {
        this.visao = visao;
    }

    public String atualizarVisao(String visao) {
        if (!getConversation().isTransient()) {
            getConversation().end();
        }
        beginConversation();
        VisaoAssinaturaDigital visaoAtual = VisaoAssinaturaDigital.valueOf(visao);
        resetModel();

        switch (visaoAtual) {
            case MINHA_PAUTA:
                loadList();
                setVisao(VisaoAssinaturaDigital.MINHA_PAUTA);
                break;
        }

        this.visao = visaoAtual;
        return facesUtil.redirectToPage(visaoAtual.getPath());
    }

    private void resetModel() {
        model = new AssinaturaDigital();
        assinaturasSelecionadas = new ArrayList<>();
        assinaturasSelecionadasObjects = null;
        assinaturasSelecionadasObjectsStr = null;
    }

    public List<AssinaturaDigitalWrapper> getAssinaturasWrapperSelecionadas() {
        return assinaturasWrapperSelecionadas;
    }

    public void setAssinaturasWrapperSelecionadas(List<AssinaturaDigitalWrapper> assinaturasWrapperSelecionadas) {
        this.assinaturasWrapperSelecionadas = assinaturasWrapperSelecionadas;
    }

    public List<AssinaturaDigital> getAssinaturasSelecionadas() {
        return assinaturasSelecionadas;
    }

    public List<Object> getAssinaturasSelecionadasObjects() {
        return assinaturasSelecionadasObjects;
    }

    public void setAssinaturasSelecionadasObjects(List<Object> assinaturasSelecionadasObjects) {
        this.assinaturasSelecionadasObjects = assinaturasSelecionadasObjects;
    }

    public void criarObjetoJSONParaAssinar(){
        Type listType = new TypeToken<List<Object>>() {}.getType();

        Gson gson = new Gson();
        String json = gson.toJson(assinaturasSelecionadas, listType);

        assinaturasSelecionadasObjectsStr = json;
        assinaturasSelecionadasObjects = gson.fromJson(json, listType);
    }

    public void setAssinaturasSelecionadas(List<AssinaturaDigital> assinaturasSelecionadas) {
        this.assinaturasSelecionadas = assinaturasSelecionadas;
    }

    public String getCaminhoArquivoVisualizador() {
        return caminhoArquivoVisualizador;
    }

    public void setCaminhoArquivoVisualizador(String caminhoArquivoVisualizador) {
        this.caminhoArquivoVisualizador = caminhoArquivoVisualizador;
    }

    // Inicio Download Portaria de Outorga - tela
    public DefaultStreamedContent verPortariaOutorga() {
        PortariaOutorga po = portariaOutorgaBO.findById(PortariaOutorga.class, model.getAssinaturaDigitalPortariaOutorga().getPortariaOutorga().getId());
        imprimirPortaria(po, false);

        try {
            return new DefaultStreamedContent(new FileInputStream(this.caminhoArquivoVisualizador), "application/pdf", caminhoArquivoVisualizador.substring(caminhoArquivoVisualizador.lastIndexOf("/"), caminhoArquivoVisualizador.length()));
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            return null;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Ocorreu um erro na geração do arqivo .pdf. Tente novamente ou entre em contato com nosso suporte.");
            return null;
        }
    }

    private void imprimirPortaria(PortariaOutorga portariaOutorga, boolean isRascunho) {
        try {
            geraPdfBaseParaImpressao(portariaOutorga, isPortariaIndeferida(portariaOutorga), false);
            if (portariaOutorgaBO.isRelatorioPortaria(portariaOutorga.getOutorga())) {
                pdfGenerate(pdf, "PORTARIA_" + portariaOutorga.getOutorga().getNumero().replaceAll("/",""));
            } else {
                pdfGenerate(pdf, "RELATORIO_DESATIVACAO_DE_POCO_" + portariaOutorga.getOutorga().getNumero().replaceAll("/",""));
            }
        } catch (SGIException e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Ocorreu um erro ao processar o recurso de marca d'água de " + portariaOutorga.getOutorga().getTipoProcesso().<TipoProcessoOutorga>self().getTipoRelatorio().getValor());
        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Ocorreu um erro ao processar o recurso de marca d'água de" + portariaOutorga.getOutorga().getTipoProcesso().<TipoProcessoOutorga>self().getTipoRelatorio().getValor());
        }
    }

    public void geraPdfBaseParaImpressao(PortariaOutorga portariaOutorga, boolean portariaIndeferida, boolean configuraRelatorioAssinadoDigitalmente) throws Exception {
        ReportUtil reportUtil = new ReportUtil();

        Map<String, Object> params = portariaOutorgaBO.geraParametrosPortaria(securityMB.getUserName(), portariaOutorga, getServeletRequest(), portariaIndeferida, portariaOutorga.getOutorga());
        params.put("SERVER_NAME_TRANSPARENCIA", consumerTransparenciaGPLA.createServerName());
        String report = null;
        if (portariaOutorgaBO.isRelatorioPortaria(portariaOutorga.getOutorga())) {
            report = reportUtil.getCaminhoArquivo() + "/" + (portariaIndeferida ? "portariaOutorgaIndeferida.jasper" : "portariaOutorga.jasper");
        } else {
            report = reportUtil.getCaminhoArquivo() + "/" + "desativacaoDePoco.jasper";
        }

        if(configuraRelatorioAssinadoDigitalmente){
            params.put("assinaturaDigital", true);
            params.put("nome", securityMB.getLoggedIn().getNomePessoa());
            params.put("cargo", ((PessoaFisica)securityMB.getLoggedIn()).getCargo());
        }

        this.pdf = JasperUtil.export(report, params);
    }

    private HttpServletRequest getServeletRequest() {
        return (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
    }


    private void pdfGenerate(byte[] pdf, String fileprefix)
            throws FileNotFoundException, IOException {

        String pdfName = fileprefix.concat(".pdf");
        buildCaminhoRelatorio(pdfName);

        File pdfPath = new File(path);

        if (!pdfPath.exists()) {
            pdfPath.mkdirs();
        }

        File pdfFile = new File(path, pdfName);

        if (!pdfFile.exists()) {
            pdfFile.createNewFile();
        }

        FileOutputStream fileOutputStream = new FileOutputStream(pdfFile);
        OutputStream stream = new BufferedOutputStream(fileOutputStream);
        stream.write(pdf);
        stream.close();
    }

    private void buildCaminhoRelatorio(String pdfName) {
        setCaminhoArquivoVisualizador(path + "/".concat(pdfName));
    }

    private boolean isPortariaIndeferida(PortariaOutorga portariaOutorga) {
        EnumSet<EtapaAnaliseTecnicaOutorga> etapas = null;
        if(isProcessoTransferido(portariaOutorga.getOutorga())) {
            etapas = EnumSet.copyOf(Arrays.asList(EtapaAnaliseTecnicaOutorga.getValuesFluxoTransferencia()));
        } else {
            etapas = EnumSet.copyOf(Arrays.asList(EtapaAnaliseTecnicaOutorga.values()));
        }

        List<AnaliseTecnicaOutorga> listAnaliseTecnicaOutorgas = analiseOutorgaBO.findAnalisesTecnicaByOutorgaAndEtapas(portariaOutorga.getOutorga(), etapas);
        boolean portariaIndeferida = false;
        for (AnaliseTecnicaOutorga analiseTecnicaOutorga : listAnaliseTecnicaOutorgas) {
            if (analiseTecnicaOutorga.getSituacao().equals(SituacaoAnaliseTecnicaOutorga.INDEFERIDA)) {
                portariaIndeferida = true;
            }
        }
        return portariaIndeferida;
    }

    public boolean isProcessoTransferido(Outorga outorga) {
        if (outorga != null && outorga.isPersistent()) {
            return analiseOutorgaBO.findProcessoTransferenciaDeferidoByNumeroProcessoTransferido(outorga) != null;
        }
        return false;
    }

    // FIM Download Portaria de Outorga - tela
    // Inicio Download Licenca - tela
    public DefaultStreamedContent verLicencaEmitida() throws Exception {

        byte[] pdf = geraImpressao(licencaBO.findById(Licenca.class, this.model.getAssinaturaDigitalLicenca().getLicenca().getId()), false);
        String fileprefix = "LICENCA_"+model.getNumeroProcesso().replace("/", "");

        try {
            return new DefaultStreamedContent(new ByteArrayInputStream(pdf), "application/pdf", fileprefix + ".pdf");
        } catch (SGIException e) {
            facesUtil.addMessage(e);
            return null;
        }
    }

    private byte[] geraImpressao(Licenca licenca, boolean configuraRelatorioAssinadoDigitalmente) throws Exception {
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("pkLicenca", model.getAssinaturaDigitalLicenca().getLicenca().getId().toString());
        params.put("usuarioImpressao", securityMB.getLoggedIn() != null ? securityMB.getLoggedIn().getNomePessoa() : null);
        if(configuraRelatorioAssinadoDigitalmente){
            params.put("assinaturaDigital", true );
            params.put("nome", securityMB.getLoggedIn().getNomePessoa());
            params.put("cargo", ((PessoaFisica)securityMB.getLoggedIn()).getCargo());
        }
        params.put("SERVER_NAME", consumerTransparenciaGPLA.createServerName());

        byte[] documentoLicenca = JasperUtil.export(getCaminhoRelatorio(licenca), params);

        //buscar licenca e/ou processo.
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

        String uri = licenca.getRelatorio().getFileName();

        if ( ObjectUtil.allNotNull(this.model,licenca.getRelatorio()) ) {

            if( ObjectUtil.allNotNull(licenca.getProcesso(),
                    licenca.getProcesso().getEmpreendimento(),
                    licenca.getProcesso().getEmpreendimento().getCar()) ) {
                int indexStr = StringUtils.lastIndexOf(licenca.getRelatorio().getFileName(), ".");
                StringBuilder stringBuilder = new StringBuilder(licenca.getRelatorio().getFileName());
                uri = stringBuilder.insert(indexStr, "CAR").toString();
            }

            path = FacesUtil.getFacesContext().getExternalContext().getRealPath(uri);
        }
        return path;
    }

    public String getAssinaturasSelecionadasObjectsStr() {
        return assinaturasSelecionadasObjectsStr;
    }

    public void setAssinaturasSelecionadasObjectsStr(String assinaturasSelecionadasObjectsStr) {
        this.assinaturasSelecionadasObjectsStr = assinaturasSelecionadasObjectsStr;
    }

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }
}
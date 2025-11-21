package br.gov.ms.imasul.siriema.mb;


import br.gov.ms.imasul.siriema.client.implementation.CarServiceClientMinisterioPublicoImp;
import br.gov.ms.imasul.siriema.consumer.ConsumerConsultaCarMinisterioPublico;
import br.gov.ms.imasul.siriema.consumer.ConsumerParametroRelatorioCar;
import br.gov.ms.imasul.siriema.domain.SituacaoCar;
import br.gov.ms.imasul.siriema.domain.TipoDocumento;
import br.gov.ms.imasul.siriema.domain.wrapper.ConsultaCarMinisterioPublicoWrapper;
import br.gov.ms.imasul.siriema.domain.wrapper.FilterCarWrapper;
import br.gov.ms.imasul.siriema.domain.wrapper.ParametroCertificadoInscricaoWrapper;
import br.gov.ms.imasul.siriema.domain.wrapper.ParametroCertificadoRegularidadeWrapper;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.entity.OficioMinisterioPublico;
import br.gov.ms.imasul.siriema.mb.util.MunicipiosMSUtil;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseCDIMB;
import br.gov.ms.sgi.crud.view.util.ReportUtil;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import org.primefaces.event.SelectEvent;

import javax.annotation.PostConstruct;
import javax.enterprise.context.ConversationScoped;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;
import javax.servlet.http.HttpServletRequest;
import java.io.Serializable;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.*;

@Named
@ConversationScoped
public class ConsultaCarMinisterioPublicoMB extends BaseCDIMB<OficioMinisterioPublico> implements Serializable{


    @Inject
    private ConsumerConsultaCarMinisterioPublico consumerConsultaCarMP;

    @Inject
    private CarServiceClientMinisterioPublicoImp carServiceClient;

    @Inject
    private MunicipiosMSUtil municipiosMSUtil;

    @Inject
    private ConsumerParametroRelatorioCar consumerParametroRelatorioCar;

    private List<ConsultaCarMinisterioPublicoWrapper> carsConsultados = new ArrayList<>();

    private FilterCarWrapper filterCarWrapper;

    private TipoDocumento tipoDocumentoIdentificacao;
    private List<Municipio> municipiosMS;
    private ConsultaCarMinisterioPublicoWrapper car;

    @PostConstruct
    public void initialize(){
        beginConversation();
        tipoDocumentoIdentificacao = TipoDocumento.CPF;
        filterCarWrapper = new FilterCarWrapper();
        municipiosMS = municipiosMSUtil.getMunicipios();
    }

    public void consultaCars(){
        if(filterCarWrapper.getNomeRequerente() == null && filterCarWrapper.getNumeroCar() == null && filterCarWrapper.getNumeroDocumento() == null){
            this.facesUtil.addErrorMessage(null, "Atenção! Para realizar a busca é necessário preencher ao menos um dos campos.");
            return;
        }

        try {
            carsConsultados = carServiceClient.consultarInformacoesMinisterioPublico(filterCarWrapper);
        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Ocorreu um erro na consulta. Por favor entre em contato com o nosso suporte com mais informações");
        }
    }

    public ParametroCertificadoInscricaoWrapper getParametroCertificadoInscricao(){
        try {
            return consumerParametroRelatorioCar.getParametroCertificadoInscricaoWrapper(car);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public ParametroCertificadoRegularidadeWrapper getParametroCertificadoRegularidade(){
        try {
            return consumerParametroRelatorioCar.getParametroCertificadoRegularidadeWrapper(car);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void validaCertificadoCar() {
            if (car == null) {
                this.facesUtil.addErrorMessage(null, "Favor selecionar um item para essa operação.");
                return;
            }

            if (!SituacaoCar.INSCRITO.equals(car.getSituacaoCar())) {
                this.facesUtil.addErrorMessage(null, "Somente cadastros com situação Inscrito podem imprimir o certificado de inscrição.");
                return;
            }
        }


    public void validaCertificadoRegularidadeCar() {
            if (car == null) {
                this.facesUtil.addErrorMessage(null, "Favor selecionar um item para essa operação.");
                return;
            }

            if (!SituacaoCar.APROVADO.equals(car.getSituacaoCar())) {
                this.facesUtil.addErrorMessage(null, "Somente cadastros com situação Aprovado podem imprimir o certificado de Regularidade.");
                return;
            }

    }

    public void imprimirCertificadoRegularidadeCar() {
        ReportUtil reportUtil = new ReportUtil();
        Connection conn = reportUtil.getConnection();

        try {
            Map<String, Object> params = new HashMap<String, Object>();
            params.put("id", car.getIdcar());
            HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
            String imageDir = request.getRequestURL().toString().replace(request.getRequestURI(), "/resources/img");
            params.put("IMAGE_DIR", imageDir);
            String port = String.valueOf(request.getServerPort());
            String serverName = request.getScheme() + "://" + request.getServerName();
            params.put("SERVER_NAME", serverName + (port.equals("80") ? "/" : ":" + port + "/"));

            ParametroCertificadoRegularidadeWrapper parametroCertificadoRegularidadeWrapper = getParametroCertificadoRegularidade();
            if (parametroCertificadoRegularidadeWrapper != null) {
                params.put("POSSUI_PRADA", parametroCertificadoRegularidadeWrapper.getPossuiPrada());
                params.put("POSSUI_AREA_CRAE", parametroCertificadoRegularidadeWrapper.getPossuiTCRAE());
                params.put("POSSUI_ALTERNATIVA_COTAS", parametroCertificadoRegularidadeWrapper.getPossuiAlternativaCompensacaoCotas());
                params.put("POSSUI_ALTERNATIVA_DOACAO", parametroCertificadoRegularidadeWrapper.getPossuiAlternativaCompensacaoDoacao());
                params.put("secretaria", parametroCertificadoRegularidadeWrapper.getSecretaria());
            }
            String report = reportUtil.getCaminhoArquivo() + "/" + "certificadoRegularidadeCARMS.jasper";
            JasperPrint print = JasperFillManager.fillReport(report, params, conn);
            reportUtil.viewRelatorio("application/pdf", print);
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        } catch (JRException e) {
            e.printStackTrace();
        } finally {
            try {
                conn.close();
            } catch (SQLException e) {
                facesUtil.addErrorMessage(null, e.getMessage());
            }
        }
    }

    public void imprimirCertificadoInscricaoCar() {
        ReportUtil reportUtil = new ReportUtil();
        Connection conn = reportUtil.getConnection();
        try {
            Map<String, Object> params = new HashMap<String, Object>();
            params.put("id", car.getIdcar());

            HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
            String imageDir = request.getRequestURL().toString().replace(request.getRequestURI(), "/resources/img");
            params.put("IMAGE_DIR", imageDir);
            String port = String.valueOf(request.getServerPort());
            String serverName = request.getScheme() + "://" + request.getServerName();
            params.put("SERVER_NAME", serverName + (port.equals("80") ? "/" : ":" + port + "/"));

            ParametroCertificadoInscricaoWrapper parametroCertificadoInscricaoWrapper = getParametroCertificadoInscricao();

            if (parametroCertificadoInscricaoWrapper != null) {
                params.put("MSG_PENDENCIA_PRADA_APP", parametroCertificadoInscricaoWrapper.getMsgPendenciaPradaApp());
                params.put("MSG_PENDENCIA_PRADA_RL", parametroCertificadoInscricaoWrapper.getMsgPendenciaPradaRL());
                params.put("MSG_PENDENCIA_COMPENSACAO", parametroCertificadoInscricaoWrapper.getMsgPendenciaCompensacao());
                params.put("MSG_EXCEDENTE_VEGETACAO_NATIVA", parametroCertificadoInscricaoWrapper.getMsgExcedenteVegetacaoRemanescente());
                params.put("secretaria", parametroCertificadoInscricaoWrapper.getSecretaria());
            }
            String report = reportUtil.getCaminhoArquivo() + "/" + "certificadoInscricaoCARMS.jasper";
            JasperPrint print = JasperFillManager.fillReport(report, params, conn);
            reportUtil.viewRelatorio("application/pdf", print);
        } catch (SGIException e) {
            facesUtil.addMessage(e);
        } catch (JRException e) {
            e.printStackTrace();
        } finally {
            try {
                conn.close();
            } catch (SQLException e) {
                facesUtil.addErrorMessage(null, e.getMessage());
            }
        }
    }

    public void limparFiltros(){
        filterCarWrapper = new FilterCarWrapper();
        carsConsultados =  new ArrayList<>();
    }


    public List<Municipio> getMunicipiosMS(){
        return municipiosMS;
    }

    public List<ConsultaCarMinisterioPublicoWrapper> getCarsConsultados() {
        return carsConsultados;
    }

    public void setCarsConsultados(List<ConsultaCarMinisterioPublicoWrapper> carsConsultados) {
        this.carsConsultados = carsConsultados;
    }

    public FilterCarWrapper getFilterCarWrapper() {
        return filterCarWrapper;
    }

    public void setFilterCarWrapper(FilterCarWrapper filterCarWrapper) {
        this.filterCarWrapper = filterCarWrapper;
    }

    public TipoDocumento getTipoDocumentoIdentificacao() {
        return tipoDocumentoIdentificacao;
    }

    public void setTipoDocumentoIdentificacao(TipoDocumento tipoDocumentoIdentificacao) {
        this.tipoDocumentoIdentificacao = tipoDocumentoIdentificacao;
    }

    public List<TipoDocumento> getTiposDocumento(){
        return new ArrayList<>(Arrays.asList(TipoDocumento.values()));
    }

    public ConsultaCarMinisterioPublicoWrapper getCar() {
        return car;
    }

    public void setCar(ConsultaCarMinisterioPublicoWrapper car) {
        this.car = car;
    }
}

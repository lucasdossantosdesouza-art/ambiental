package br.gov.ms.imasul.siriema.client.imp;

import br.com.nexen.xfweb.model.User;
import br.com.nexen.xfweb.security.Login;
import br.gov.ms.imasul.siriema.client.CarServiceClient;
import br.gov.ms.imasul.siriema.client.HostClient;
import br.gov.ms.imasul.siriema.domain.wrapper.ResponseConflitoWrapper;
import br.gov.ms.imasul.siriema.dto.request.blockchain.AnaliseTecnicaCARRequestDTO;
import br.gov.ms.imasul.siriema.dto.request.blockchain.CARRequestDTO;
import br.gov.ms.imasul.siriema.dto.response.blockchain.BlockchainMiltecResponseDTO;
import br.gov.ms.imasul.siriema.dto.response.blockchain.BlockchainResponseDTO;
import br.gov.ms.imasul.siriema.dto.response.blockchain.historico.HistoricoBlockchainCar;
import br.gov.ms.imasul.siriema.exception.RelatorioCertificadoWrapperException;
import br.gov.ms.imasul.siriema.exception.RelatorioTcraeWrapperException;
import br.gov.ms.imasul.siriema.exception.TermoDeCompensacaoDeReservaLegalException;
import br.gov.ms.imasul.siriema.exception.TermoDeSolicitacaoCompensacaoDeReservaLegalException;
import br.gov.ms.imasul.siriema.util.CpfCnpjUtil;
import feign.Feign;
import feign.Response;
import feign.jackson.JacksonDecoder;
import feign.jackson.JacksonEncoder;
import org.apache.commons.io.IOUtils;

import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Named
public class CarServiceClientImp {

    private CarServiceClient carServiceClient;

    @Inject
    private AutenticacaoClientImp autenticacaoClientImp;

    public CarServiceClientImp() {
        String urlSGIToken = HostClient.HOST_SGI_CAR_SERVICE;
        this.carServiceClient = Feign.builder().encoder(new JacksonEncoder())
                .decoder(new JacksonDecoder()).target(CarServiceClient.class, urlSGIToken);
    }

    public List<HistoricoBlockchainCar> findHistoricoBlockchainPorInscricaoCar(Integer carId) {
        List<HistoricoBlockchainCar> response = this.carServiceClient.findHistoricoBlockchainPorInscricaoCar("Bearer "+ "" , carId);
        return response;
    }

    public List<HistoricoBlockchainCar> findHistoricoBlockchainPorAnaliseTecnicaCAR(Integer carId) {
        List<HistoricoBlockchainCar> response = this.carServiceClient.findHistoricoBlockchainPorAnaliseTecnicaCAR("Bearer "+ "" , carId);
        return response;
    }

    public Response getConflitoByIdCAR(Integer idCAR) {
        //String autenticacao = autenticacaoClientImp.getTokenAutenticacaoSGI(getParamsSGIToken());
        //if (autenticacao != null && !autenticacao.trim().equals("")) {
            return this.carServiceClient.getConflitoByIdCAR("Bearer " + "", idCAR);
        //}
        //return null;
    }

    public ResponseConflitoWrapper getDataUltimoConflitoByIdCAR(Integer idCAR) {
        //String autenticacao = autenticacaoClientImp.getTokenAutenticacaoSGI(getParamsSGIToken());
        //if (autenticacao != null && !autenticacao.trim().equals("")) {
            return this.carServiceClient.getDataUltimoConflitoByIdCAR("Bearer " + "", idCAR);
        //}
        //return null;
    }

    public ResponseConflitoWrapper findConflitos(Integer idCAR) {
        //String autenticacao = autenticacaoClientImp.getTokenAutenticacaoSGI(getParamsSGIToken());
        //if (autenticacao != null && !autenticacao.trim().equals("")) {
            return this.carServiceClient.findConflitos("Bearer " + "", idCAR);
        //}
        //return null;
    }

    public byte[] downloadRelatorioCertificado(String codigoSeguranca) throws RelatorioCertificadoWrapperException, IOException {
        /*String autenticacao = autenticacaoClientImp.getTokenAutenticacaoSGI(getParamsSGIToken());

        if (autenticacao == null || autenticacao.trim().equals("")) {
            throw new RelatorioCertificadoWrapperException("Não foi possível obter o token de autenticação no SGI");
        }
*/
        Response relatorioCertificadoWrapper = carServiceClient.downloadCertificadoCar("Bearer " + "", codigoSeguranca);

        if (relatorioCertificadoWrapper == null || relatorioCertificadoWrapper.status() != 200) {
            throw new RelatorioCertificadoWrapperException("O relatório de certificado do CAR não foi gerado");
        }

        return IOUtils.toByteArray(relatorioCertificadoWrapper.body().asInputStream());
    }

    public byte[] downloadRelatorioTcrae(String codigoSeguranca) throws RelatorioTcraeWrapperException, IOException {
        /*String autenticacao = autenticacaoClientImp.getTokenAutenticacaoSGI(getParamsSGIToken());

        if (autenticacao == null || autenticacao.trim().equals("")) {
            throw new RelatorioTcraeWrapperException("Não foi possível obter o token de autenticação no SGI");
        }
*/
        Response relatorioCertificadoWrapper = carServiceClient.downloadRelatorioTcrae("Bearer " + "", codigoSeguranca);

        if (relatorioCertificadoWrapper == null || relatorioCertificadoWrapper.status() != 200) {
            throw new RelatorioTcraeWrapperException("O relatório de Termo de Compromisso de Instituição de Cota não foi gerado");
        }

        return IOUtils.toByteArray(relatorioCertificadoWrapper.body().asInputStream());
    }


    private Map<String, String> getParamsSGIToken() {
        Map<String, String> params = new HashMap<>();
        params.put("client_id", HostClient.CLIENT_ID_CAR_SERVICE);
        params.put("client_secret", HostClient.SECRET_CAR_SERVICE);
        params.put("grant_type", "client_credentials");
        return params;
    }

    public byte[] downloadTermoDeCompensacaoDeReservaLegal(String codigoSeguranca) throws  TermoDeCompensacaoDeReservaLegalException, IOException {
        /*String autenticacao = autenticacaoClientImp.getTokenAutenticacaoSGI(getParamsSGIToken());

        if (autenticacao == null || autenticacao.trim().equals("")) {
            throw new TermoDeCompensacaoDeReservaLegalException("Não foi possível obter o token de autenticação no SGI");
        }*/

        Response termoDeCompensacaoDeReservaLegal = carServiceClient.downloadTermoDeCompensacaoDeReservaLegal("Bearer " + "", codigoSeguranca);

        if (termoDeCompensacaoDeReservaLegal == null || termoDeCompensacaoDeReservaLegal.status() != 200) {
            throw new TermoDeCompensacaoDeReservaLegalException("O termo de compensação de reserva legal não foi gerado");
        }

        return IOUtils.toByteArray(termoDeCompensacaoDeReservaLegal.body().asInputStream());
    }

    public byte[] downloadTermoDeSolicitacaoCompensacaoDeReservaLegal(String codigoSeguranca) throws TermoDeSolicitacaoCompensacaoDeReservaLegalException, IOException {
        /*String autenticacao = autenticacaoClientImp.getTokenAutenticacaoSGI(getParamsSGIToken());

        if (autenticacao == null || autenticacao.trim().equals("")) {
            throw new TermoDeSolicitacaoCompensacaoDeReservaLegalException("Não foi possível obter o token de autenticação no SGI");
        }*/

        Response termoDeSolicitacaoCompensacaoDeReservaLegal = carServiceClient.downloadTermoDeCompensacaoDeReservaLegal("Bearer " + "", codigoSeguranca);

        if (termoDeSolicitacaoCompensacaoDeReservaLegal == null || termoDeSolicitacaoCompensacaoDeReservaLegal.status() != 200) {
            throw new TermoDeSolicitacaoCompensacaoDeReservaLegalException("O termo de solicitação de compensação de reserva legal não foi gerado");
        }

        return IOUtils.toByteArray(termoDeSolicitacaoCompensacaoDeReservaLegal.body().asInputStream());
    }



    public BlockchainResponseDTO registrarBlockchain(CARRequestDTO car, boolean desconectar) {
        FacesContext context = FacesContext.getCurrentInstance();
        HttpSession session = (HttpSession) context.getExternalContext().getSession(true);
        Login login = (Login)session.getAttribute("XFWEB_LOGIN");
        User user = login.getUser();
        String usuario = user.getLogin();
        usuario = CpfCnpjUtil.MascaraCPFCNPJ(usuario);

        return this.carServiceClient.registrarBlockchain("Bearer "+ "" , car, desconectar, usuario);
    }


    public BlockchainMiltecResponseDTO registrarBlockchainMiltec(CARRequestDTO car) {
        FacesContext context = FacesContext.getCurrentInstance();
        HttpSession session = (HttpSession) context.getExternalContext().getSession(true);
        Login login = (Login)session.getAttribute("XFWEB_LOGIN");
        User user = login.getUser();
        String usuario = user.getLogin();
        usuario = CpfCnpjUtil.MascaraCPFCNPJ(usuario);

        return this.carServiceClient.registrarBlockchainMiltec("Bearer "+ "" , car, usuario);
    }


    public BlockchainResponseDTO registrarBlockchainAnaliseTecnicaCAR(AnaliseTecnicaCARRequestDTO analiseTecnicaCAR, boolean desconectar) {
        FacesContext context = FacesContext.getCurrentInstance();
        HttpSession session = (HttpSession) context.getExternalContext().getSession(true);
        Login login = (Login)session.getAttribute("XFWEB_LOGIN");
        User user = login.getUser();
        String usuario = user.getLogin();
        usuario = CpfCnpjUtil.MascaraCPFCNPJ(usuario);

        return this.carServiceClient.registrarBlockchainAnaliseTecnicaCAR("Bearer "+ "" , analiseTecnicaCAR, desconectar, usuario);
    }


}

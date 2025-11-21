package br.gov.ms.imasul.siriema.client.imp;

import br.com.nexen.xfweb.model.User;
import br.com.nexen.xfweb.security.Login;
import br.gov.ms.imasul.siriema.client.HostClient;
import br.gov.ms.imasul.siriema.client.CeurhServiceClient;
import br.gov.ms.imasul.siriema.dto.request.blockchain.BlockchainBase64RequestDTO;
import br.gov.ms.imasul.siriema.dto.request.blockchain.DeclaracaoUsoRequestDTO;
import br.gov.ms.imasul.siriema.dto.request.blockchain.PendenciaRequestDTO;
import br.gov.ms.imasul.siriema.dto.response.blockchain.BlockchainBase64ResponseDTO;
import br.gov.ms.imasul.siriema.dto.response.blockchain.BlockchainMiltecResponseDTO;
import br.gov.ms.imasul.siriema.dto.response.blockchain.BlockchainResponseDTO;
import br.gov.ms.imasul.siriema.dto.response.blockchain.historico.HistoricoBlockchain;
import br.gov.ms.imasul.siriema.util.CpfCnpjUtil;
import feign.Feign;
import feign.jackson.JacksonDecoder;
import feign.jackson.JacksonEncoder;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpSession;
import java.util.List;

public class CeurhServiceClientImp {

    private Login login;
    private CeurhServiceClient ceurhServiceClient;

    public CeurhServiceClientImp() {
        String urlSGIToken = HostClient.HOST_SGI_OUTORGA_SERVICE;
        this.ceurhServiceClient = Feign.builder().encoder(new JacksonEncoder())
                .decoder(new JacksonDecoder()).target(CeurhServiceClient.class, urlSGIToken);
    }

    public BlockchainResponseDTO registrarBlockchain(DeclaracaoUsoRequestDTO declaracaoUso, boolean desconectar) {
        FacesContext context = FacesContext.getCurrentInstance();
        HttpSession session = (HttpSession) context.getExternalContext().getSession(true);
        Login login = (Login)session.getAttribute("XFWEB_LOGIN");
        User user = login.getUser();
        String usuario = user.getLogin();
        usuario = CpfCnpjUtil.MascaraCPFCNPJ(usuario);

        return this.ceurhServiceClient.registrarBlockchain("Bearer "+ "" , declaracaoUso, desconectar, usuario);
    }

    public BlockchainMiltecResponseDTO registrarBlockchainMiltec(DeclaracaoUsoRequestDTO declaracaoUso) {
        FacesContext context = FacesContext.getCurrentInstance();
        HttpSession session = (HttpSession) context.getExternalContext().getSession(true);
        Login login = (Login)session.getAttribute("XFWEB_LOGIN");
        User user = login.getUser();
        String usuario = user.getLogin();
        usuario = CpfCnpjUtil.MascaraCPFCNPJ(usuario);

        return this.ceurhServiceClient.registrarBlockchainMiltec("Bearer "+ "" , declaracaoUso, usuario);
    }

    public BlockchainResponseDTO registrarBlockchainPendencia(PendenciaRequestDTO pendencia, boolean desconectar) {
        FacesContext context = FacesContext.getCurrentInstance();
        HttpSession session = (HttpSession) context.getExternalContext().getSession(true);
        Login login = (Login)session.getAttribute("XFWEB_LOGIN");
        User user = login.getUser();
        String usuario = user.getLogin();
        usuario = CpfCnpjUtil.MascaraCPFCNPJ(usuario);

        return this.ceurhServiceClient.registrarBlockchainPendencia("Bearer "+ "" , pendencia, desconectar, usuario);
    }

    public BlockchainBase64ResponseDTO registrarBlockchainBase64(BlockchainBase64RequestDTO base64, boolean desconectar) {
        BlockchainBase64ResponseDTO blockchainResponseDTO = this.ceurhServiceClient.registrarBlockchainBase64("Bearer "+ "" , base64, desconectar);
        return blockchainResponseDTO;
    }


    public List<HistoricoBlockchain> findHistoricoBlockchainPorDeclaracaoUso(Integer declaracaoUsoId) {
        List<HistoricoBlockchain> response = this.ceurhServiceClient.findHistoricoBlockchainPorDeclaracaoUso("Bearer "+ "" , declaracaoUsoId);
        return response;
    }

    public List<HistoricoBlockchain> findHistoricoBlockchainPorPendencia(Integer declaracaoUsoId) {
        List<HistoricoBlockchain> response = this.ceurhServiceClient.findHistoricoBlockchainPorPendencia("Bearer "+ "" , declaracaoUsoId);
        return response;
    }

}

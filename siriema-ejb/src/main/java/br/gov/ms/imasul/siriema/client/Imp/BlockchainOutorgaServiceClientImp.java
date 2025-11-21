package br.gov.ms.imasul.siriema.client.Imp;

import br.com.nexen.xfweb.model.User;
import br.com.nexen.xfweb.security.Login;
import br.gov.ms.imasul.siriema.client.HostClient;
import br.gov.ms.imasul.siriema.client.feign.BlockchainOutorgaServiceClient;
import br.gov.ms.imasul.siriema.dto.request.blockchain.AnaliseTecnicaOutorgaRequestDTO;
import br.gov.ms.imasul.siriema.dto.request.blockchain.ProcessoOutorgaRequestDTO;
import br.gov.ms.imasul.siriema.dto.request.blockchain.ProcessoAdministrativoDocumentoRequestDTO;
import br.gov.ms.imasul.siriema.dto.response.blockchain.BlockchainResponseDTO;
import br.gov.ms.imasul.siriema.util.CpfCnpjUtil;
import feign.Feign;
import feign.jackson.JacksonDecoder;
import feign.jackson.JacksonEncoder;

import javax.faces.context.FacesContext;
import javax.servlet.http.HttpSession;


public class BlockchainOutorgaServiceClientImp {

    private BlockchainOutorgaServiceClient blockchainOutorgaServiceClient;


    public BlockchainOutorgaServiceClientImp() {
        String urlSGIToken = HostClient.HOST_SGI_OUTORGA_SERVICE;
        this.blockchainOutorgaServiceClient = Feign.builder().encoder(new JacksonEncoder())
                .decoder(new JacksonDecoder()).target(BlockchainOutorgaServiceClient.class, urlSGIToken);
    }



    public BlockchainResponseDTO registrarBlockchainProcessoOutorga(ProcessoOutorgaRequestDTO processoOutorgaRequestDTO, boolean desconectar) {
        FacesContext context = FacesContext.getCurrentInstance();
        HttpSession session = (HttpSession) context.getExternalContext().getSession(true);
        Login login = (Login) session.getAttribute("XFWEB_LOGIN");
        User user = login.getUser();
        String usuario = user.getLogin();
        usuario = CpfCnpjUtil.MascaraCPFCNPJ(usuario);

        return this.blockchainOutorgaServiceClient.registrarBlockchainProcessoOutorga("Bearer " + "", processoOutorgaRequestDTO, desconectar, usuario);
    }

    public BlockchainResponseDTO registrarBlockchainAnaliseTecnica(AnaliseTecnicaOutorgaRequestDTO analiseTecnicaOutorgaRequestDTO, boolean desconectar) {
        FacesContext context = FacesContext.getCurrentInstance();
        HttpSession session = (HttpSession) context.getExternalContext().getSession(true);
        Login login = (Login) session.getAttribute("XFWEB_LOGIN");
        User user = login.getUser();
        String usuario = user.getLogin();
        usuario = CpfCnpjUtil.MascaraCPFCNPJ(usuario);

        BlockchainResponseDTO resp = this.blockchainOutorgaServiceClient.registrarBlockchainAnaliseTecnica("Bearer " + "", analiseTecnicaOutorgaRequestDTO, desconectar, usuario);

        return resp;
    }

    public BlockchainResponseDTO registrarBlockchainDocumento(ProcessoAdministrativoDocumentoRequestDTO processoAdministrativoDocumentoRequestDTO, boolean desconectar) {
        FacesContext context = FacesContext.getCurrentInstance();
        HttpSession session = (HttpSession) context.getExternalContext().getSession(true);
        Login login = (Login) session.getAttribute("XFWEB_LOGIN");
        User user = login.getUser();
        String usuario = user.getLogin();
        usuario = CpfCnpjUtil.MascaraCPFCNPJ(usuario);

        return this.blockchainOutorgaServiceClient.registrarBlockchainDocumento("Bearer " + "", processoAdministrativoDocumentoRequestDTO, desconectar, usuario);
    }

}

package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.*;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.XContext;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class FacadeConsultaSinaflor extends EmptyFacade {

    private static final String REQUERENTE = "REQUERENTE";
    private static final String RESPONSAVEL_TECNICO = "RESPONSÁVEL TÉCNICO";

    @Override
    public void execute(XFacadeContext facadeContext) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

        Integer oIdLicenca = facadeContext.getRequest().getXOId();

        Licenca licenca = Licenca.findByPrimaryKey(oIdLicenca);

        validaParticipes(facadeContext, licenca.getProcesso().getPkProcesso());

    }

    private void validaParticipes(XFacadeContext facadeContext, Integer processoId) throws FacadeException {
        SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);
        List<PessoaProcesso> participes = null;
        List<PessoaProcesso> pessoasEmPendencia = new ArrayList<>();
        participes = PessoaProcesso.findPessoaProcessoByPkProcesso(processoId);

        if(validaBlocoDetalhamento(processoId)){
            if(participes.size() > 0) {
                for(PessoaProcesso participe: participes) {
                    if ((REQUERENTE.equals(participe.getPapel().getNome()) || RESPONSAVEL_TECNICO.equals(participe.getPapel().getNome()))){
//                        if(!callSinaflorService(participe.getPessoa()))
//                            pessoasEmPendencia.add(participe);
                    }
                }
            }

            if(pessoasEmPendencia.size() > 0) {
                throw new FacadeWarnException("Não foi possível Emitir a Licença. O Cadastro de "
                        + printParticipesEmPendencia(pessoasEmPendencia) +
                        " não consta no CTF - Cadastro Técnico Federal. Favor solicitar o cadastramento.");
            }
        }
    }

    private String printParticipesEmPendencia(List<PessoaProcesso> pessoas) {
        StringBuffer listaNomes = new StringBuffer();
        for (PessoaProcesso pessoaProcesso : pessoas) {
            listaNomes.append(pessoaProcesso.getPessoa().getNomeCompleto() + ", ");

        }
        listaNomes.substring(0, listaNomes.length() - 2);
        return listaNomes.toString();
    }

    private Boolean callSinaflorService(Pessoa pessoa) throws FacadeException{
        try {

            URL url = new URL(createLink() + pessoa.getPkPessoa());
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", "application/json");

            if (conn.getResponseCode() != 200) {
                throw new RuntimeException("Falha : HTTP error code : "
                        + conn.getResponseCode());
            }

            BufferedReader br = new BufferedReader(new InputStreamReader(
                    (conn.getInputStream())));

            String output;
            while ((output = br.readLine()) != null) {
                if(output.equals("false")) {
                    return false;
                }
            }
            conn.disconnect();

        } catch (IOException e) {
            e.printStackTrace();
        }
        return true;
    }


    private String createLink() {
        String endPointSinaflor = "/sinaflor/checkRegisterSinaflor/";
        String config = XContext.getServletContext().getInitParameter("siriemaClientUrlDev");
        if(!config.equals("")) {
            return config + endPointSinaflor;
        }
        return XContext.getServletContext().getInitParameter("siriemaClientUrl") + "/api/sinaflor"+ endPointSinaflor;
    }

    private boolean validaBlocoDetalhamento(Integer processoID) {
        boolean valido = false;

        BlocoDetalhamento blocoDetalhamento = Processo.findNomeBlocoDetalhamentoByIdProcesso(processoID);

        if(blocoDetalhamento != null){
            switch (blocoDetalhamento.getModel()){
                case "ExploracaoVegetal":
                    return true;
                case "SupressaoVegetal":
                    return true;
                case "AproveitamentoLenhoso":
                    return true;
                case "AproveitamentoLenhosoAAVencida":
                    return true;
                case "SupressaoVegetalFaixaServidao":
                    return true;
                default:
                    return false;
            }
        }
        return false;
    }

}


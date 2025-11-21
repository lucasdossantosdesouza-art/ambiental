package br.com.nexen.florestal.facade.insert;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.Cookie;

import br.com.nexen.florestal.model.*;
import br.com.nexen.xfweb.util.XContext;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;

import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.AsciiUtils;
import br.com.nexen.xfweb.util.XMessage;

public class FacadeProcessoEtapa1 extends EmptyFacade {
    /**
     *
     */
    private static final long serialVersionUID = 1L;
    private static final Logger logger = Logger
            .getLogger(FacadeProcessoEtapa1.class);

    @Override
    public void beforeExecute(XFacadeContext facadeContext)
            throws FacadeException, FacadeErrorException, FacadeWarnException,
            FacadeInfoException {
        try {
            validarDadosObrigatorios(facadeContext);
        } catch (FacadeWarnException e) {
            montaCombosAjax(facadeContext);
            e.setRedirectType(FacadeException.DISPATCH);
            throw e;
        }
    }

    @SuppressWarnings("unchecked")
    @Override
    public void execute(XFacadeContext facadeContext) throws FacadeException,
            FacadeErrorException, FacadeWarnException, FacadeInfoException {

        Processo processo = (Processo) facadeContext.getRequest().getSession().getAttribute( "processo" );
        Boolean cruzou =
                CruzamentoEmpreendimento.findByEmpreendimentoByAPPAndRL( Integer.valueOf( (String) facadeContext.getFields()
                        .get( "empreendimento.pkEmpreendimento" )) );
        Empreendimento emp = Empreendimento.findByPrimaryKey(  Integer.valueOf( (String) facadeContext.getFields()
                .get( "empreendimento.pkEmpreendimento" )) );
        TipoEmpreendimento tipoEmp = emp.getTipoEmpreendimento();

        if(tipoEmp.getImpedeProcesso()!= null && tipoEmp.getImpedeProcesso()
                && cruzou != null && cruzou){
            String msg = "Não é possível criar este tipo de processo caso o empreendimento esteja "
                    + " sobreposto a áreas de Reserva Legal ou APP. " +
                    " Acesse a tela de Detalhes do  " +
                    " empreendimento e verifique a sobreposição na aba de Georreferenciamento. ";
            new XMessage(XMessage.INFO, msg, facadeContext);
            montaCombosAjax(facadeContext);

            if (!facadeContext.getRequest().getXFacade().contains( "Update" )) {
                facadeContext.getRequest().setXDestiny( "externo/Processo/Etapa1.jsp" );
            } else {
                throw new FacadeWarnException( msg );
            }

        }else {

            if (processo == null) {
                processo = new Processo();
            }

            // TipoRequerente
            String tipoRequerente = (String) facadeContext.getFields().get( "tipoRequerente" );

            PessoaProcesso reqProcesso = new PessoaProcesso();
            Pessoa usuProcesso = (Pessoa) facadeContext.getRequest().getSession().getAttribute( "FLORESTAL.PESSOA" ); // Usuario
            // Responsável pelo Cadastro do Processo
            String pkPessoa = (String) facadeContext.getFields().get( "pessoa.pkPessoa" );
            Pessoa requerente = Pessoa.findPessoaByPrimaryKey( Integer.valueOf( pkPessoa ) );
            if (requerente instanceof PessoaJuridica) {
                PessoaJuridica pj = (PessoaJuridica) requerente;
                if (pj.getNaturezaJuridica().getSigla().equals( "DIPU" )) {
                    processo.setStatusPagamento( Processo.StatusPagamento.Isento );
                }
            }

            if (usuarioEstaBloqueado( requerente )) {
                String msg = "A pessoa " + requerente.getNomePessoa() + " não pode ser adicionada como partícipe do Processo pois ela encontra-se bloqueada frente ao ÓRGÃO AMBIENTAL.";
                new XMessage( XMessage.INFO, msg, facadeContext );
                new FacadeProcessoEtapa1().montaCombosAjax( facadeContext );

                if (!facadeContext.getRequest().getXFacade().contains( "Update" )) {
                    facadeContext.getRequest().setXDestiny( "externo/Processo/Etapa1.jsp" );
                } else {
                    throw new FacadeWarnException( msg );
                }
            }

            reqProcesso.setPessoa( requerente );
            reqProcesso.setPapel( Papel.findByCodigo( Papel.REQUERENTE ) );
            reqProcesso.setProcesso( processo );

            // Tipo Empreendimento
            Integer pkTipoEmpreendimento = Integer.valueOf( (String) facadeContext.getFields().get( "tipoEmpreendimento.pkTipoEmpreendimento" ) );
            TipoEmpreendimento tipoEmpreendimento = TipoEmpreendimento.findByPrimaryKey( pkTipoEmpreendimento );

            facadeContext.getRequest().getSession().setAttribute( "pkTipoEmpreendimento", pkTipoEmpreendimento );

            // Tipo Processo
            TipoProcesso tipoProcesso = TipoProcesso.findByPrimaryKey( Integer.valueOf( (String) facadeContext.getFields().get( "tipoProcesso.pkTipoProcesso" ) ) );
            processo.setTipoProcesso( tipoProcesso );

            // Empreendimento
            String pkEmpreendimento = (String) facadeContext.getFields().get( "empreendimento.pkEmpreendimento" );
            Empreendimento empreendimento = Empreendimento.findByPrimaryKey( Integer.valueOf( pkEmpreendimento ) );
            empreendimento.setTipoEmpreendimento( tipoEmpreendimento );

            // Participantes do processo
            List<String> participantesProcesso = new ArrayList<String>();
            List<PessoaProcesso> pessoas = montaListaParticipante( facadeContext, processo, participantesProcesso );
            for (PessoaProcesso item : pessoas) {

                if (usuarioEstaBloqueado( item.getPessoa() )) {
                    String msg = "A pessoa " + item.getPessoa().getNomePessoa() + " não pode ser adicionada como partícipe do Processo pois ela encontra-se bloqueada frente ao ÓRGÃO AMBIENTAL.";
                    new XMessage( XMessage.INFO, msg, facadeContext );
                    new FacadeProcessoEtapa1().montaCombosAjax( facadeContext );

                    if (!facadeContext.getRequest().getXFacade().contains( "Update" )) {
                        facadeContext.getRequest().setXDestiny( "externo/Processo/Etapa1.jsp" );
                    } else {
                        throw new FacadeWarnException( msg );
                    }

                }

                String papel = item.getPapel().getNome();
                Pessoa pessoaParticipante = item.getPessoa();
                if (papel.equals( "RESPONSÁVEL TÉCNICO" )) {
                    if (item.getPessoa().getTipo().equals( Pessoa.FISICA ) || item.getPessoa().getTipo().equals( Pessoa.TECNICO )) {
                        PessoaFisica responsavel = (PessoaFisica) item.getPessoa();
                        if (responsavel.getNumeroConselhoProfissional() == null & !item.getPessoa().getPkPessoa().equals( requerente.getPkPessoa() )) {
                            String msg = "O Cadastro de PESSOA FÍSICA do Responsável Técnico Está Incompleto! Favor Preencher dados do Conselho Profissional no Cadastro de PESSOA FÍSICA do Responsável Técnico";
                            new XMessage( XMessage.INFO, msg, facadeContext );
                            new FacadeProcessoEtapa1().montaCombosAjax( facadeContext );
                            if (!facadeContext.getRequest().getXFacade().contains( "Update" )) {
                                facadeContext.getRequest().setXDestiny( "externo/Processo/Etapa1.jsp" );
                            } else {
                                throw new FacadeWarnException( msg );
                            }
                        }
                    } else {
                        String msg = "Somente Pessoa Física pode ser Responsável Técnica no Processo";
                        new XMessage( XMessage.INFO, msg, facadeContext );
                        new FacadeProcessoEtapa1().montaCombosAjax( facadeContext );
                        if (!facadeContext.getRequest().getXFacade().contains( "Update" )) {
                            facadeContext.getRequest().setXDestiny( "externo/Processo/Etapa1.jsp" );
                        } else {
                            throw new FacadeWarnException( msg );
                        }

                    }
                }
                if (papel.equals( "REQUERENTE" )) {
                    String msg = "O Processo Pode ter Apenas um Requerente!";
                    new XMessage( XMessage.INFO, msg, facadeContext );
                    new FacadeProcessoEtapa1().montaCombosAjax( facadeContext );
                    if (!facadeContext.getRequest().getXFacade().contains( "Update" )) {
                        facadeContext.getRequest().setXDestiny( "externo/Processo/Etapa1.jsp" );
                    } else {
                        throw new FacadeWarnException( msg );
                    }
                }

//			if (papel.equals("REQUERENTE") || papel.equals("RESPONSÁVEL TÉCNICO")) {
//				//callSinaflorService(item.getPessoa().getPkPessoa());
//
//			}

                else {
                    if (requerente.getPkPessoa().equals( pessoaParticipante.getPkPessoa() ) & !papel.equals( "RESPONSÁVEL TÉCNICO" )) {
                        String msg = "O Requerente Não Pode Assumir o Papel de " + papel + " no Processo! " + "No Máximo, pode ser REQUERENTE e RESPONSÁVEL TÉCNICO!";
                        new XMessage( XMessage.INFO, msg, facadeContext );
                        new FacadeProcessoEtapa1().montaCombosAjax( facadeContext );
                        if (!facadeContext.getRequest().getXFacade().contains( "Update" )) {
                            facadeContext.getRequest().setXDestiny( "externo/Processo/Etapa1.jsp" );
                        } else {
                            throw new FacadeWarnException( msg );
                        }
                    }
                }

            }
            String[] participantes = facadeContext.getRequest().getParameterValues( "participantes" );

            processo.setEmpreendimento( empreendimento );
            processo.setPessoa( usuProcesso );
            // Salva o Usuario da Sessão como o Responsável pelo Cadastro na
            // Entidade Processo
            SessionCollectionUtil session = new SessionCollectionUtil( facadeContext );
            session.put( "tipoRequerente", tipoRequerente );
            session.put( "processo", processo );
            if (reqProcesso != null) {
                session.put( "reqProcesso", reqProcesso );
            }
            session.put( "usuProcesso", usuProcesso );
            session.put( "participantes", participantes );
            session.put( "participantesProcesso", participantesProcesso );
            session.put( "pessoas", pessoas );

            // Busca os blocos de detalhe do processo
            List<BlocoDetalhamento> blocos = BlocoDetalhamento.findPorTipoEmpreendimentoTipoProcesso( processo.getTipoProcesso(), tipoEmpreendimento );
            facadeContext.getRequest().getSession().setAttribute( "blocos", blocos );

            for (BlocoDetalhamento blocoDetalhamento : blocos) {
                String url = blocoDetalhamento.getUrl();
                logger.debug( "Carregando Bloco de Detalhamento [" + url + "New.jsp]." );

                InputStream is = null;
                is = facadeContext.getRequest().getHttpRequest().getServletContext().getResourceAsStream( url + "New.jsp" );
                if (is == null) {
                    String msg = "Bloco de Detalhamento não implementado! Contate o Administrador do Sistema!";
                    new XMessage( XMessage.INFO, msg, facadeContext );
                    this.montaCombosAjax( facadeContext );
                    if (!facadeContext.getRequest().getXFacade().contains( "Update" )) {
                        facadeContext.getRequest().setXDestiny( "externo/Processo/Etapa1.jsp" );
                    } else {
                        throw new FacadeWarnException( msg );
                    }
                }

                try {
                    is.close();
                } catch (IOException e) {
                    throw new FacadeErrorException( "InputStream não foi fechado!" );
                }
            }

            if (facadeContext.getRequest().getSession().getAttribute( "blocosDetalhamento" ) != null) {
                facadeContext.getFields().putAll( (Map<? extends String, ? extends Object>) facadeContext.getRequest().getSession().getAttribute( "blocosDetalhamento" ) );
            }
            facadeContext.getRequest().getHttpRequest().setAttribute( "ModId", facadeContext.getRequest().getXModId() );
        }
    }

    private boolean usuarioEstaBloqueado(Pessoa item) {
        return item.getUser() != null
                && item.getUser().getBloqueado() != null
                && item.getUser().getBloqueado() == 1;
    }

    /**
     * Valida se todos os dados obrigatórios estão preenchidos
     *
     * @param facadeContext
     * @throws FacadeWarnException
     */
    private void validarDadosObrigatorios(XFacadeContext facadeContext)
            throws FacadeWarnException {
        if (facadeContext.getFields().get(
                "tipoEmpreendimento.pkTipoEmpreendimento") != null) {
            if (StringUtils.isEmpty((String) facadeContext.getFields().get(
                    "tipoEmpreendimento.pkTipoEmpreendimento"))) {
                throw new FacadeWarnException(
                        "Informe o Tipo do Empreendimento");
            }
        }
        if (facadeContext.getFields().get("tipoProcesso.pkTipoProcesso") != null) {
            if (StringUtils.isEmpty((String) facadeContext.getFields().get(
                    "tipoProcesso.pkTipoProcesso"))) {
                throw new FacadeWarnException("Informe o Tipo do Processo");
            }
        }
        if (facadeContext.getFields().get("empreendimento.pkEmpreendimento") != null) {
            if (StringUtils.isEmpty((String) facadeContext.getFields().get(
                    "empreendimento.pkEmpreendimento"))) {
                throw new FacadeWarnException("Informe o Empreendimento");
            }
        }
        // Valida se foi informado CPF/CNPJ/IDENTRAGNEIRA/PASSAPORTE
        if (facadeContext.getFields().get("tipoRequerente").toString()
                .equals("0"))
            if (facadeContext.getFields().get("pessoa.pkPessoa") != null) {
                if (StringUtils.isEmpty((String) facadeContext.getFields().get(
                        "pessoa.pkPessoa"))) {
                    throw new FacadeWarnException(
                            "Informe o Requerente do Processo");
                }
            }
    }

    /**
     * Monta os combos ajax conforme estão selecionados
     *
     * @param facadeContext
     */
    public void montaCombosAjax(XFacadeContext facadeContext) {
        if (facadeContext.getFields().get(
                "tipoEmpreendimento.pkTipoEmpreendimento") != null) {
            if (StringUtils.isNotEmpty((String) facadeContext.getFields().get(
                    "tipoEmpreendimento.pkTipoEmpreendimento"))) {
                facadeContext.getFields().put(
                        "tipoEmpreendimento.pkTipoEmpreendimento_on", "");
                Integer pkTipoProcesso = Integer.valueOf((String) facadeContext
                        .getFields().get(
                                "tipoEmpreendimento.pkTipoEmpreendimento"));

                List<TipoProcessoTipoEmpreendimento> lista = TipoProcessoTipoEmpreendimento
                        .findTipoProcessoTipoEmpreendimentoPorTipoEmpreendimento(pkTipoProcesso);
                List<TipoProcesso> tiposProcesso = new ArrayList<TipoProcesso>();
                for (TipoProcessoTipoEmpreendimento item : lista) {
                    tiposProcesso.add(item.getTipoProcesso());
                }
                facadeContext.getRequest().getHttpRequest()
                        .setAttribute("tiposProcesso", tiposProcesso);

                String pkPessoa = (String) facadeContext.getFields().get(
                        "pessoa.pkPessoa");
                Pessoa pessoa = Pessoa.findPessoaByPrimaryKey(Integer
                        .valueOf(pkPessoa));

                List<Empreendimento> empreendimentos = Empreendimento
                        .findByPessoaTipoEmpreendimento(
                                pessoa.getPkPessoa(),
                                Integer.valueOf((String) facadeContext
                                        .getFields()
                                        .get("tipoEmpreendimento.pkTipoEmpreendimento")));
                facadeContext.getRequest().getHttpRequest()
                        .setAttribute("empreendimentos", empreendimentos);
            }

        }
        // Seta o cookie dos participantes
        facadeContext.getResponse().addCookie(
                montaCookieParticipante(facadeContext));
    }

    @SuppressWarnings("unchecked")
    private List<PessoaProcesso> montaListaParticipante(
            XFacadeContext facadeContext, Processo processo,
            List<String> participantesProcesso) throws FacadeException,
            FacadeErrorException, FacadeWarnException, FacadeInfoException {
        SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);

        // Participantes do processo
        String[] participantes = facadeContext.getRequest().getParameterValues(
                "participantes");
        List<PessoaProcesso> pessoas = new ArrayList<PessoaProcesso>();
        if (facadeContext.getRequest().getSession().getAttribute("pessoas") != null) {
            facadeContext.getRequest().getSession().removeAttribute("pessoas");
        }
        if (session.get("participes") != null) {
            for (PessoaProcesso pessoaProcesso : (List<PessoaProcesso>)session.get("participes")) {
                if(!pessoaProcesso.getPapel().getNome().equalsIgnoreCase("requerente")){
                    pessoas.add(pessoaProcesso);
                }
            }

        }

        if (participantes != null) {
            for (int i = 0; i < participantes.length; i++) {
                String[] values = participantes[i].split("#");
                Integer pkParticipante = Integer.valueOf(values[0]);
                Integer pkPapel = Integer.valueOf(values[1]);
                Pessoa participante = Pessoa.findPessoaByPrimaryKey(Integer
                        .valueOf(pkParticipante));
                Papel papel = Papel.findByPrimaryKey(pkPapel);
                PessoaProcesso participanteProcesso = new PessoaProcesso();
                participanteProcesso.setProcesso(processo);
                participanteProcesso.setPessoa(participante);
                participanteProcesso.setPapel(papel);
                if (participante instanceof PessoaFisica) {
                    participantesProcesso.add(((PessoaFisica) participante)
                            .getNome()
                            + " - "
                            + participanteProcesso.getPapel().getNome());
                } else {
                    if (participante instanceof PessoaJuridica) {
                        participantesProcesso
                                .add(((PessoaJuridica) participante)
                                        .getRazaoSocial()
                                        + " - "
                                        + participanteProcesso.getPapel()
                                        .getNome());
                    }
                }
                pessoas.add(participanteProcesso);
            }
        }
        return pessoas;
    }

    private Cookie montaCookieParticipante(XFacadeContext facadeContext) {
        // Participantes do processo
        String[] participantes = facadeContext.getRequest().getParameterValues(
                "participantes");
        if (participantes == null) {
            participantes = (String[]) facadeContext.getFields().get(
                    "participantes");
        }
        String valor = "";
        if (participantes != null) {
            for (int i = 0; i < participantes.length; i++) {
                String[] values = participantes[i].split("#");
                Integer pkParticipante = Integer.valueOf(values[0]);
                Integer pkPapel = Integer.valueOf(values[1]);
                Pessoa participante = Pessoa.findPessoaByPrimaryKey(Integer
                        .valueOf(pkParticipante));
                Papel papel = Papel.findByPrimaryKey(pkPapel);
                String nome = "";
                if (participante instanceof PessoaFisica) {
                    nome = ((PessoaFisica) participante).getCpfPassaporteNome();
                } else {
                    nome = ((PessoaJuridica) participante)
                            .getCnpjIdEstrangeira()
                            + " - "
                            + ((PessoaJuridica) participante).getRazaoSocial();
                }
                String nomePapel = papel.getNome();
                if (!valor.equals("")) {
                    valor = valor + "," + nome + "#" + pkParticipante + "&"
                            + nomePapel + "#" + pkPapel;
                } else {
                    valor = nome + "#" + pkParticipante + "&" + nomePapel + "#"
                            + pkPapel;
                }
            }
        }

        Cookie cookie = null;
        valor = AsciiUtils.removeAccents(valor);
        try {
            cookie = new Cookie("ckparticipantes", URLEncoder.encode(valor, "ISO-8859-1"));
            cookie.setVersion(1);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        return cookie;
    }

    private void callSinaflorService(Integer pkParticipe) throws FacadeException{
        try {

            URL url = new URL(createLink() + pkParticipe);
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
                    throw new FacadeWarnException(
                            "Não será possível realizar a Solicitação do Processo Ambiental. O Cadastro do 'CPF(ou CNPJ) - " +
                                    "NomedaPessoa' não consta no CTF - Cadastro Técnico Federal. " +
                                    "Realize primeiramente o seu Cadastro no CTF que é gerenciado pelo site do Ibama.");
                }
            }
            conn.disconnect();

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    private String createLink() {
        String endPointSinaflor = "/sinaflor/checkRegisterSinaflor/";
        String config = XContext.getServletContext().getInitParameter("siriemaClientUrlDev");

        if(!config.equals("")) {
            return config + endPointSinaflor;
        }
        return XContext.getServletContext().getInitParameter("siriemaClientUrl") + "/api/sinaflor"+ endPointSinaflor;
    }

}

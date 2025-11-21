package br.gov.ms.imasul.siriema.mb;

import br.gov.ms.imasul.siriema.bo.BoletoBO;
import br.gov.ms.imasul.siriema.bo.PessoaProcessoBO;
import br.gov.ms.imasul.siriema.bo.ProcessoDocumentoBO;
import br.gov.ms.imasul.siriema.domain.EmissaoLicenca;
import br.gov.ms.imasul.siriema.domain.SituacaoBoleto;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.util.EnviaEmailPreProcesso;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import org.apache.commons.collections.CollectionUtils;

import javax.annotation.PostConstruct;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;
import java.util.EnumSet;
import java.util.List;

@Named
@ConversationScoped
public class GuiaRecolhimentoMB extends BaseMB<Processo> {

    private Integer pessoaProcessoID;
    private TipoProcesso tipoProcesso;
    private Empreendimento empreendimento;
    private PessoaProcesso pessoaProcesso;
    private Boleto boleto;

    @Inject
    private BoletoBO boletoBO;

    @Inject
    private FacesUtil facesUtil;

    @Inject
    private PessoaProcessoBO pessoaProcessoBO;

    @Inject
    private ProcessoDocumentoBO processoDocumentoBO;

    @Inject
    private EnviaEmailPreProcesso enviaEmailPreProcesso;

    @Inject
    private SecurityMB securityMB;

    private String email;

    private static final String PRE_PROCESSO = "PRÉ-PROCESSO";
    private static final String CA_COMUNICADO_DE_ATIVIDADE = "CA - COMUNICADO DE ATIVIDADE";
    private static final String ETAPA_UNICA = "Etapa Única";
    private static final String SIGLA = "INF";

    @PostConstruct
    private void init(){
       pessoaProcesso = new PessoaProcesso();
    }

    public Integer getPessoaProcessoID() {
        return pessoaProcessoID;
    }

    public PessoaProcesso findById(Integer id) {
        return pessoaProcessoBO.findById(PessoaProcesso.class,  id);
    }

    public void preRenderViewGuiaRecolhimento() {

        if (!FacesUtil.isPostback() && pessoaProcessoID == null) {
            notificacaoLegado("Favor selecionar um item para esta operação. ", SGIException.Level.WARNING);
            return;
        }

        pessoaProcesso = findById(pessoaProcessoID);

        if (pessoaProcesso.getProcesso() != null){

            if (isInformativo()){
                notificacaoLegado("Os Informativos são Isentos de Custas! Utilize o Botão [Imprimir Licença] para a Emissão do seu Informativo.", SGIException.Level.INFO);
                return;
            }

            if ((!isPreProcesso()) && (!isComunicadoDeAtividade()) && (!isAutomaticoEetapaUnica())){
                notificacaoLegado("Só é possível solicitar Guia de Recolhimento para Pré-Processos.", SGIException.Level.ERROR);
                return;
            }

            if (processoPossuiBoletoEmitido()){
                notificacaoLegado("Sua Guia de Recolhimento já foi Gerada para o Pré-Processo. Favor verificar a caixa de e-mail que foi informado na Solicitação!", SGIException.Level.INFO);
                return;
            }

            if (validaDocumentos()){
                notificacaoLegado("Caro Requerente, agora você deve anexar os arquivos digitalmente na solicitação do pré-processo. Para isso, edite o seu pré-processo e anexe os documentos solicitados!", SGIException.Level.INFO);
                return;
            }
            beginConversation();
        }
    }

    private boolean isAutomaticoEetapaUnica() {
        return EmissaoLicenca.AUTOMATICO.equals(pessoaProcesso.getProcesso().getTipoProcesso().getEmissaoLicenca())
                && ETAPA_UNICA.equals(pessoaProcesso.getProcesso().getCaminho().getEtapa().getNome());
    }
    private boolean isPreProcesso() {
        return PRE_PROCESSO.equals(pessoaProcesso.getProcesso().getCaminho().getEtapa().getNome());
    }

    private boolean isComunicadoDeAtividade() {
        return CA_COMUNICADO_DE_ATIVIDADE.equals(pessoaProcesso.getProcesso().getTipoProcesso().getNome());
    }

    private void notificacaoLegado(String message, SGIException.Level level ) {
        facesUtil.addLegacyMessage(message, level);
        FacesUtil.getNavigationHandler().performNavigation("/jsp/core/CloseWindow.jsp");
    }

    private boolean processoPossuiBoletoEmitido () {
        List<Boleto> boletos = boletoBO.findBoletoByNumeroProcesso(pessoaProcesso.getProcesso().getNumero());
        if (boletos != null && !boletos.isEmpty()) {
            for (Boleto boletoEmitido : boletos) {
                if (!SituacaoBoleto.CANCELADO.equals(boletoEmitido.getSituacaoBoleto())){
                    return true;
                }
            }
        }

        return false;
    }

    private boolean validaDocumentos() {
        boolean todosNulos = true;
        List<ProcessoDocumento> processoDocumentos = processoDocumentoBO.findAllByProcesso(pessoaProcesso.getProcesso().getPkProcesso());
        if (CollectionUtils.isNotEmpty(processoDocumentos)) {
            for (ProcessoDocumento processo : processoDocumentos) {
                if (processo.getArquivo() != null) {
                    todosNulos = false;
                }
            }
        }

        return todosNulos;
    }

    private PessoaProcesso findTecnicoDoProcesso() {
        List<PessoaProcesso> pessoas = pessoaProcessoBO.findPessoaProcessoByProcesso(pessoaProcesso.getProcesso());
        for (PessoaProcesso tecnicoProcesso : pessoas){
            if (Papel.RESPONSAVEL_TECNICO.equals(tecnicoProcesso.getPapel().getNome())){
                return tecnicoProcesso;
            }
        }
        return null;
    }

    private boolean isInformativo() {
     return SIGLA.equals(pessoaProcesso.getProcesso().getTipoProcesso().getSigla());
    }

    public String solicitarGuiaRecolhimentoViaEmail() {
        try {
            PessoaProcesso tecnicoProcesso = findTecnicoDoProcesso();
            if (pessoaProcesso.getProcesso() != null) {
                enviaEmailPreProcesso.enviaEmailCAT(pessoaProcesso, email, tecnicoProcesso);
                this.facesUtil.addInfoMessage(null, "A Guia de Recolhimento foi solicitada por e-mail para um atendente da CAT/ÓRGÃO AMBIENTAL! " +
                        "Ele validará os dados do seu PRÉ-PROCESSO para fins de cálculo de custas de análise. Após a validação, a guia será gerada e enviada no e-mail informado." +
                        " Uma CÓPIA da solicitação foi enviada para o e-mail indicado. Agora, fique atento a sua caixa postal para o recebimento de sua Guia de Recolhimento. " +
                        "Se o TIPO DE PROCESSO for o CA - COMUNICADO DE ATIVIDADES, após o pagamento da Guia de Recolhimento, você poderá imprimir a Autorização através do botão \"Imprimir Licença\".");
            }

        } catch (SGIException e) {
            facesUtil.addMessage(e);
        }
        return null;
    }

    public TipoProcesso getTipoProcesso() {
        return tipoProcesso;
    }

    public void setTipoProcesso(TipoProcesso tipoProcesso) {
        this.tipoProcesso = tipoProcesso;
    }

    public Empreendimento getEmpreendimento() {
        return empreendimento;
    }

    public void setEmpreendimento(Empreendimento empreendimento) {
        this.empreendimento = empreendimento;
    }

    public PessoaProcesso getPessoaProcesso() {
        return pessoaProcesso;
    }

    public void setPessoaProcesso(PessoaProcesso pessoaProcesso) {
        this.pessoaProcesso = pessoaProcesso;
    }

    public void setPessoaProcessoID(Integer pessoaProcessoID) {
        this.pessoaProcessoID = pessoaProcessoID;
    }

    public Boleto getBoleto() {
        return boleto;
    }

    public void setBoleto(Boleto boleto) {
        this.boleto = boleto;
    }

    public String getEmail() {
        if (email == null) {
            this.email = pessoaProcesso.getPessoa().getEmail();
        }
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

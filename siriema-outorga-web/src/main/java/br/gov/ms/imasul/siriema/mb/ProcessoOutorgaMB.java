
package br.gov.ms.imasul.siriema.mb;

import br.com.nexen.xfweb.util.XContext;
import br.gov.ms.imasul.siriema.bo.ITipoProcessoOutorgaBO;
import br.gov.ms.imasul.siriema.bo.TipoProcessoOutorgaBO;
import br.gov.ms.imasul.siriema.client.HostClient;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.StreamedContent;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.event.PhaseId;
import javax.inject.Named;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;


/**
 * 
 */
/**
 * @author fcorrea
 *
 */
@Named
@ConversationScoped
public class ProcessoOutorgaMB extends BaseProcessoOutorgaMB {

    @EJB
    ITipoProcessoOutorgaBO tipoProcessoOutorgaBO;

    @Resource(lookup = "java:app/data/root")
    private String dataDir = null;

    @PostConstruct
    public void postConstruct() {
        setDefaultPackage("/outorga/processooutorga/");
    }

    @Override
    public String getDefaultPage() {
        return "/outorga/processooutorga/default";
    }

    @Override
    public void setupNewModel() {
        model = getModelInstance();
        model.setPassoAtual(TAB_DECLARACAODEUSO);
    }

    @Override
    public String viewDetail() {

        if (model == null) {
            facesUtil.addErrorMessage(null, "Favor selecionar um item para essa operação.");
            return null;
        }

        setListProcessoOutorgaDeclaracaoUso(processoOutorgaBO.getProcessoOutorgaDeclaracaoUso(model));
        setListProcessoOutorgaDocumentos(processoOutorgaBO.getProcessoOutorgaDocumentos(model));
        getListOficioPendencia().clear();
        setListOficioPendencia(oficioPendenciaBO.
                findAllByProcessoAdministrativoDiferenteSituacao(model, EnumSet.of(SituacaoOficioPendencia.ABERTO, SituacaoOficioPendencia.CANCELADO)));
        setListDeclaracaoUsos(processoOutorgaBO.getDeclaracoesUsoByProcessoOutorga(model));
        setListParticipantes(processoAdministrativoBO.getProcessoAdministrativoParticipes(model));
        setPessoaRequerente(processoAdministrativoBO.getRequerente(model));

        populaMapPessoaProcessoDocumento();
        setListDocumentosComplementares(processoAdministrativoDocumentoBO.findAllDocumentosComplementares(model));
        carregaDocumentosProcesso(getListDocumentosComplementares());
        carregaTransferenciasProcessoOutorga();

        setListHistoricoBlockchainAnaliseTecnicaOutorga(analiseOutorgaBO.recuperaHistoricoBlockchainAnaliseTecnicaOutorga(model.getId()));
        setListHistoricoBlockchainProcessoOutorga(analiseOutorgaBO.recuperaHistoricoBlockchainProcessoOutorga(model.getId()));
        setListHistoricoBlockchainProcessoOutorgaDocumento(analiseOutorgaBO.recuperaHistoricoBlockchainProcessoOutorgaDocumento(model.getId()));
        setUrlBlockchainQRCode(HostClient.HOST_URL_BLOCKCHAIN+"qrcode?offchain_hash=");

        getNotificacoesPendencia().clear();
        for (ProcessoAdministrativoPendencia pendencia : processoAdministrativoBO.getPendenciasByProcesso(model)) {
            if (pendencia.getOficio() == null) {
                getNotificacoesPendencia().add(pendencia);
            }
        }

        return getViewDetail();
    }

    @Override
    public void checkLoadDocumentsOutorgaRequired() {
        if (this.model.getProcessoOutorgaPreventiva() != null) {
            loadDocumentsOutorgaRequired();
        }
    }

    @Override
    public boolean necessitaConfirmacaoParaAvancar() {
        return (tipoProcessoPossuiPreRequisito() && !model.isPersistent());
    }

    @Override
    public void removeParticipe(ProcessoAdministrativoParticipe processoAdministrativoParticipe) {
        if(validaRemoverParticipeTipoProcessoRenovacao(processoAdministrativoParticipe)) {
            facesUtil.addWarningMessage(null, "Não é possível alterar o requerente do processo de Outorga ao solicitar uma Renovação." +
                    " Caso deseje alterar a titularidade da Outorga é necessário que o novo requerente solicite um processo" +
                    " de Transferência de Outorga.");
            return;
        }
        if (processoAdministrativoParticipe.getPessoa().equals(security.getLoggedIn()) && !processoAdministrativoParticipe.getPapel().equals(papelBO.getResponsavelTecnico())) {
            facesUtil.addErrorMessage(null, "A pessoa solicitante do Processo de Outorga, seja um Requerente ou Procurador, não pode ser removido da lista de Partícipes.");
            return;
        } else {

            if (SituacaoOutorga.RECUSADO.equals(model.getSituacaoOutorga()) && processoAdministrativoParticipe.getPapel().equals(papelBO.getResponsavelTecnico())) {
                facesUtil.addWarningMessage(null, "Ao remover um Técnico da lista Partícipes, verificar os documentos para que haja compatibilização de Responsável Técnico.");
            }

            if (getListMbProcessoAdministrativoParticipes().contains(processoAdministrativoParticipe)) {
                getListMbProcessoAdministrativoParticipes().remove(processoAdministrativoParticipe);
            }
            if (model.getProcessoAdministrativoParticipes().contains(processoAdministrativoParticipe)) {
                model.getProcessoAdministrativoParticipes().remove(processoAdministrativoParticipe);
            }
            getMapParticipesDocumento().clear();
        }
    }

    private boolean validaRemoverParticipeTipoProcessoRenovacao(ProcessoAdministrativoParticipe participe) {
        if (model.getTipoProcesso().getSigla().equals("RENOV")) {
            if (participe.getPapel().equals(papelBO.getRequerente())) {
              return true;
            }
        }
        return false;
    }

    @Override
    public Boolean validaAddProcessoAdministrativoParticipe() {
        validacaoUtil.assertRequired(this.getNumeroDocumentoPessoa(), "Buscar por CPF - Preenchimento obrigatório.");

        if (!validacaoUtil.isValid()) {
            return false;
        }

        if (getListPapeisSelecionados().isEmpty()) {
            facesUtil.addErrorMessage(null,
                    "Papéis do Partícipe - Preenchimento obrigatório.");
            return false;
        }

        if (this.getNumeroDocumentoPessoa() != null && getParticipe() == null) {
            this.autoCompleteParticipe();
        }

        //Valida se foi selecionado o papel Requerente e Procurador
        if (getListPapeisSelecionados().contains(papelBO.getRequerente())
                && getListPapeisSelecionados().contains(papelBO.getProcurador())) {
            facesUtil.addErrorMessage(null, "Um Partícipe não pode assumir os papeis de Requerente e Procurador no mesmo processo. Por favor desmarque um dos dois papeis.");
            return false;
        }

        //Valida se a pessoa que esta sendo adicionada ja é procurador.
        if (getListPapeisSelecionados().contains(papelBO.getRequerente())) {
            for (ProcessoAdministrativoParticipe pap : getListMbProcessoAdministrativoParticipes()) {
                if (pap.getPessoa().equals(getParticipe())
                        && pap.getPapel().equals(papelBO.getProcurador())) {
                    facesUtil.addErrorMessage(null, "Um Partícipe não pode assumir os papeis de Requerente e Procurador no mesmo processo.");
                    return false;
                }
            }
        }

        //Valida se a pessoa que esta sendo adicionada como Procurador ja é procurador ou Requerente.
        if (getListPapeisSelecionados().contains(papelBO.getProcurador())) {
            for (ProcessoAdministrativoParticipe pap : getListMbProcessoAdministrativoParticipes()) {
                if (pap.getPessoa().equals(getParticipe())
                        && pap.getPapel().equals(papelBO.getProcurador())) {
                    facesUtil.addErrorMessage(null, "Um Partícipe não pode assumir os papeis de Requerente e Procurador no mesmo processo.");
                    return false;
                }

                if (pap.getPessoa().equals(getParticipe())
                        && pap.getPapel().equals(papelBO.getRequerente())) {
                    facesUtil.addErrorMessage(null, "Um Partícipe não pode assumir os papeis de Requerente e Procurador no mesmo processo.");
                    return false;
                }
            }
        }

        //Valida se a pessoa que esta sendo adicionada ja é Responsavel tecnico.
        if (getListPapeisSelecionados().contains(papelBO.getResponsavelTecnico())) {
            for (ProcessoAdministrativoParticipe pap : getListMbProcessoAdministrativoParticipes()) {
                if (pap.getPessoa().equals(getParticipe())
                        && pap.getPapel().equals(
                        papelBO.getResponsavelTecnico())) {
                    facesUtil.addErrorMessage(null, "Um Partícipe não pode assumir o papel de Responsável Técnico duas vezes no mesmo processo.");
                    return false;
                }
            }
        }

        //Valida de o requerente que esta sendo adicionado ja é requerente ou se não é o mesmo requerente da DURH
        if (getListPapeisSelecionados().contains(papelBO.getRequerente())) {
            for (ProcessoAdministrativoParticipe pap : getListMbProcessoAdministrativoParticipes()) {
                if (pap.getPapel().equals(papelBO.getRequerente())) {
                    facesUtil.addErrorMessage(null, "O Requerente deste Processo de Outorga já se encontra na lista de Partícipes.");
                    return false;
                }
            }

            if (!getParticipe().equals(this.getRequerenteDURH())) {
                facesUtil.addErrorMessage(null, "O Requerente do Processo de Outorga deve ser o mesmo Requerente das Declarações de Uso de Recursos Hídricos.");
                return false;
            }
        }

        return true;
    }

    private Pessoa getRequerenteDURH() {
        if (!getListProcessoOutorgaDeclaracaoUso().isEmpty()) {
            return getListProcessoOutorgaDeclaracaoUso().get(0).getDeclaracaoUso().getRequerente();
        }
        return null;
    }

    public String saveRelatorioFotografico() {
        validarERecuperarDeclaracoesDeUso();
        processoOutorgaBO.saveRelatorioFotografico(this.model, relatorioFotografico, security.getLoggedIn());
        return viewDefaultRedirect();
    }

    @Override
    public String getPapeisFromListParticipes(Pessoa participe) {
        StringBuilder builder = new StringBuilder();
        for (ProcessoAdministrativoParticipe pap : processoAdministrativoBO.getProcessoAdministrativoParticipes(model)) {
            if (pap.getPessoa().equals(participe)) {
                if (builder.length() > 0) {
                    builder.append(", ");
                }
                builder.append(pap.getPapel().getNome());
            }
        }
        return builder.toString();
    }

    public String setupRequerente() {
        Pessoa requerente = security.getLoggedIn();
        addParticipe(requerente, papelBO.getRequerente());
        setPerfilCadastrante(PERFIL_REQUERENTE);
        searchDeclaracoesByRequerente();

        return getDefaultPackage() + "new?faces-redirect=true";
    }

    public int getTabDeclaracaoDeUso() {
        return TAB_DECLARACAODEUSO;
    }

    private boolean isProcessoOutorgaPreRequisitoNaoInformado() {
        return null == model.getProcessoOutorgaPreventiva();
    }

    private boolean isProcessoOutorgaRenovacaoNaoInformado() {
        return null == model.getProcessoOutorgaRenovacao();
    }

    private boolean validarProcessoPreRequisito() {
        if (isExisteProcessoOutorgaPreRequisito()) {
            if (model.getTipoProcesso().getSigla().equals("RENOV")){
                if (isProcessoOutorgaRenovacaoNaoInformado()) {
                    facesUtil.addErrorMessage(null, "Favor selecionar o Processo de Outorga a ser renovado.");
                    return false;
                }
            }else{
                if (isProcessoOutorgaPreRequisitoNaoInformado()) {
                    facesUtil.addErrorMessage(null, "Favor selecionar o Processo de Outorga Preventiva.");
                    return false;
                }
            }

        }
        return true;
    }

    private boolean isDesativacaoDePoco() {
        return model.getTipoProcesso() != null
                && model.getTipoProcesso()
                .<TipoProcessoOutorga>self()
                .getTipoRelatorio()
                .equals(TipoRelatorioOutorga.AUTORIZACAOPARADESATIVACAODEPOCOTUBULAR);
    }

    private boolean possuiNumeroProcessoSPIisNotValid() {
        return model.getPossuiProtocoloSPI() != null && model.getPossuiProtocoloSPI() && numeroProtocoloSPIisNotValid();
    }

    private boolean numeroProtocoloSPIisNotValid() {
        return null == model.getNumeroProtocoloSPI() || "".equals(model.getNumeroProtocoloSPI());
    }

    public int getValidaAvancarParaTabParticipes() {
        return possuiNumeroProcessoSPIisNotValid() ? getTabDeclaracaoDeUso() : getTabParticipes();
    }

    public void saveTabDeclaracaoDeUso(Integer passoAtual) {
        try {
            validacaoUtil.assertRequired(model.getTipoProcesso(), "Selecione um Tipo de Processo - Preenchimento obrigatório");

            validacaoUtil.assertRequired(getListProcessoOutorgaDeclaracaoUso(), "É necessario adicionar pelo menos uma Declaração de Uso ao Processo");

            if (isDesativacaoDePoco()) {
                validacaoUtil.assertRequired(model.getTipoDesativacaoPoco(), "Tipo da Desativação do Poço - Preenchimento obrigatório.");
            }

            if (!validarProcessoPreRequisito()) {
                return;
            }

            if (possuiNumeroProcessoSPIisNotValid()) {
                facesUtil.addErrorMessage(null, "Informe o numero do protocolo - Preenchimento obrigatório.");
                return;
            }

            if (!validacaoUtil.isValid()) {
                return;
            }

            validaCombinacoesTipoPontoInterferencia(getListProcessoOutorgaDeclaracaoUso());

            model.setPassoAtual(passoAtual);

            validarERecuperarDeclaracoesDeUso();
            validarClonarDURHsPreventiva();

            copyDadosParticipesDeProcessoAnteriorSePossuiProcessoRenovacao();

            model = processoOutorgaBO.saveEtapaDeclaracaoUso(model, getListProcessoOutorgaDeclaracaoUso(), getListMbProcessoAdministrativoParticipes());

            setListDocumentosExigidos(new ArrayList<Documento>());

            setupMapDocumentosProcesso();

        } catch (SGIException e) {
            e.printStackTrace();
            facesUtil.addMessage(e);
        }
    }

    private void copyDadosParticipesDeProcessoAnteriorSePossuiProcessoRenovacao() {
        if (model.getProcessoOutorgaRenovacao() != null && !model.isPersistent()) {
            this.setListProcessoAdministrativoParticipes(model.getProcessoOutorgaRenovacao().getProcessoAdministrativoParticipes());
        }
    }

    private void setupMapDocumentosProcesso() {
        if(model.getProcessoOutorgaRenovacao() != null) {
            getDocumentosProcessoAnterior().clear();
            carregaDocumentosProcessoAnterior();
            carregaDocumentosExigidosProcessoRenovacao();
        } else if (model.getProcessoOutorgaPreventiva() != null) {
            getDocumentosProcessoPreventivo().clear();
            carregaDocumentosProcessoPreventiva();
            carregaDocumentosExigidosProcessoPreventiva();
        } else {
            carregaDocumentosExigidos();
        }
    }

    private void carregaDocumentosExigidosProcessoRenovacao() {
        boolean temDocumento;
        List<TipoProcessoOutorgaDocumento>documentosTipoProcessoOutorga = new ArrayList<>();

        List<TipoProcessoOutorgaDocumento> documentosTipoPreRequisitoOutorga = ((TipoProcessoOutorga) model.getTipoProcesso()).getTipoProcessoOutorgaDocumentos();
        if (documentosTipoPreRequisitoOutorga != null) {
            documentosTipoProcessoOutorga.addAll(documentosTipoPreRequisitoOutorga);
        }

        //Adiciona os Documentos de Tipo Processo
        for (TipoProcessoOutorgaDocumento tipoProcessoOutorgaDocumento : documentosTipoProcessoOutorga) {
            //Verifica se o documento ja esta adicionado
            temDocumento = documentIsAdd(tipoProcessoOutorgaDocumento.getDocumento(), tipoProcessoOutorgaDocumento.getObrigatorio());

            //Se o documento não estiver adicionado, adicione-o
            if (!temDocumento) {
                addDocumentOnListDocuments(tipoProcessoOutorgaDocumento.getDocumento(), tipoProcessoOutorgaDocumento.getObrigatorio());
            }
        }

        generatedErAndMessageAllowTypesDocuments();
    }

    private void carregaDocumentosProcessoAnterior() {
        List<ProcessoAdministrativoDocumento> processoAdministrativoDocumentos = new ArrayList<>();

        for (ProcessoAdministrativoDocumento documento : model.getProcessoOutorgaRenovacao().getProcessoAdministrativoDocumentos()) {
           for (ReferenciaDocumento referenciaDocumento : documento.getDocumento().getReferenciaDocumentos()) {
               if (DocumentoReferente.PROCESSO.equals(referenciaDocumento.getDocumentoReferente())
                       && !processoAdministrativoDocumentos.contains(documento)) {
                   processoAdministrativoDocumentos.add(documento);
               }
           }
        }
        setDocumentosProcessoAnterior(processoAdministrativoDocumentos);
    }

    private void validarClonarDURHsPreventiva() {
        if (!model.isPersistent() && model.possuiProcessoOutorgaPreventiva()) {
            List<ProcessoOutorgaDeclaracaoUso> processoOutorgaDeclaracaoUsoList = new ArrayList<>();

            for (DeclaracaoUso declaracaoUso : getListDeclaracoesEncontradas()) {
                if (SituacaoDeclaracaoUso.OUTORGADO.equals(declaracaoUso.getSituacao())) {
                    DeclaracaoUso declaracaoUsoClone = retificacaoCEURHBO.snapshotDireitoUso(declaracaoUso);
                    if (declaracaoUsoClone != null) {
                        processoOutorgaDeclaracaoUsoList.add(new ProcessoOutorgaDeclaracaoUso(model, declaracaoUsoClone));
                    }
                }
            }
            setListProcessoOutorgaDeclaracaoUso(processoOutorgaDeclaracaoUsoList);
        }
    }

    private void validaCombinacoesTipoPontoInterferencia(List<ProcessoOutorgaDeclaracaoUso> processosOutorgaDeclaracaoUso) {
        Integer qtdMaxDurhPorProcesso = new Integer(XContext.VariableModule.getVariableByName("QUANTIDADE.DURH.POR.PROCESSO"));

        if (processosOutorgaDeclaracaoUso.isEmpty()) {
            facesUtil.addErrorMessage(null, "Adicione ao menos uma Declaração de Uso para continuar com o cadastro.");
            return;
        }

        List<GrupoPontoOutorga> listGrupoPontoOutorga =
                processoOutorgaBO.getGruposPontoOutorgaByTipoProcesso((TipoProcessoOutorga) processosOutorgaDeclaracaoUso.get(0).getProcessoOutorga().getTipoProcesso());

        List<TipoPontoInterferencia> tiposPontoInterferenciaAdicionados = new ArrayList<TipoPontoInterferencia>();
        Boolean contemTipoPontoInterferencia = false;
        List<TipoPontoInterferencia> tiposPontoItens;
        List<ItemPontoOutorga> itens;

        for (ProcessoOutorgaDeclaracaoUso processoDeclaracao : processosOutorgaDeclaracaoUso) {
            tiposPontoInterferenciaAdicionados.add(processoDeclaracao.getDeclaracaoUso().getTipoPontoInterferencia());
        }

        if (listGrupoPontoOutorga.size() > 0) {
            if (tiposPontoInterferenciaAdicionados.size() == 1) {
                for (GrupoPontoOutorga grupo : listGrupoPontoOutorga) {
                    itens = new ArrayList<ItemPontoOutorga>();
                    tiposPontoItens = new ArrayList<TipoPontoInterferencia>();
                    itens = grupo.getItemPontoOutorgas();
                    tiposPontoItens = getTiposPontoInterferenciaByItens(itens);

                    if (tiposPontoItens.contains(tiposPontoInterferenciaAdicionados.get(0))) {
                        contemTipoPontoInterferencia = true;
                        break;
                    }
                }

                if (contemTipoPontoInterferencia == false) {
                    throw new SGIException("Os Tipos Ponto de Interferência das Declarações de Uso não podem ser solicitadas em conjunto para este Tipo de Processo.", SGIException.Level.ERROR);
                }
            } else {
                for (GrupoPontoOutorga grupo : listGrupoPontoOutorga) {
                    itens = new ArrayList<ItemPontoOutorga>();
                    tiposPontoItens = new ArrayList<TipoPontoInterferencia>();
                    itens = grupo.getItemPontoOutorgas();
                    tiposPontoItens = getTiposPontoInterferenciaByItens(itens);

                    if (tiposPontoItens.containsAll(tiposPontoInterferenciaAdicionados) && tiposPontoInterferenciaAdicionados.size() <= qtdMaxDurhPorProcesso) {
                        contemTipoPontoInterferencia = true;
                        break;
                    }
                }

                if (contemTipoPontoInterferencia == false) {
                    throw new SGIException("Os Tipos Ponto de Interferência das Declarações de Uso não podem ser solicitadas em conjunto para este Tipo de Processo.", SGIException.Level.ERROR);
                }
            }
        }
    }

    private List<TipoPontoInterferencia> getTiposPontoInterferenciaByItens(List<ItemPontoOutorga> itens) {
        List<TipoPontoInterferencia> tiposPonto = new ArrayList<TipoPontoInterferencia>();

        for (ItemPontoOutorga item : itens) {
            tiposPonto.add(item.getTipoPontoInterferencia());
        }

        return tiposPonto;
    }

    private boolean validaDeclaracaoUsoLancamentoCamposObrigatorios(DeclaracaoUso declaracaoUso, Lancamento lancamento) {

        if (lancamento.getCaptarDeBarramento() != null && lancamento.getCaptarDeBarramento()) {
            return declaracaoUsoBO.isValid(declaracaoUso.getFinalidadeUso(), true);
        }

        return declaracaoUsoBO.isValid(declaracaoUso.getFinalidadeUso(), false);
    }

    public void addProcessoOutorgaDeclaracaoUso() {
        if (getListProcessoOutorgaDeclaracaoUso().size() >= 5) {
            this.facesUtil.addErrorMessage(null, "Não é permitido inserir mais que cinco Declarações de Uso por Processo de Solicitação de Outorga.");
            return;
        }

        validacaoUtil
                .assertRequired(getProcessoOutorgaDeclaracaoUso(),
                        "Declaração de Uso - Preenchimento obrigatório");

        if (!validacaoUtil.isValid()) return;

        try {

            for (ProcessoOutorgaDeclaracaoUso processoDeclaracao : getListProcessoOutorgaDeclaracaoUso()) {
                if (processoDeclaracao.getDeclaracaoUso().equals(getProcessoOutorgaDeclaracaoUso().getDeclaracaoUso())) {
                    this.facesUtil.addErrorMessage(null, "Declaração de Uso já adicionada ao Processo Outorga.");
                    return;
                }
            }

            for (ProcessoAdministrativoParticipe pap : getListMbProcessoAdministrativoParticipes()) {
                if (getProcessoOutorgaDeclaracaoUso().getDeclaracaoUso().getRequerente().equals(pap.getPessoa())
                        && pap.getPapel().equals(papelBO.getProcurador())) {
                    this.facesUtil.addErrorMessage(null, "Não é possível adicionar Declaração de Uso sendo Procurador.");
                    return;
                }
            }

            if (!getListProcessoOutorgaDeclaracaoUso().isEmpty()) {
                if (!getProcessoOutorgaDeclaracaoUso().getDeclaracaoUso().getRequerente()
                        .equals(getListProcessoOutorgaDeclaracaoUso().get(0).getDeclaracaoUso().getRequerente())) {
                    this.facesUtil.addErrorMessage(null, "Só é possível adicionar declarações do mesmo requerente.");
                    return;
                }
            }

            if (getProcessoOutorgaDeclaracaoUso().getDeclaracaoUso().getPontoInterferencia() instanceof Lancamento) {
                if (!validaDeclaracaoUsoLancamentoCamposObrigatorios(getProcessoOutorgaDeclaracaoUso().getDeclaracaoUso(), (Lancamento) getProcessoOutorgaDeclaracaoUso().getDeclaracaoUso().getPontoInterferencia())) {
                    this.facesUtil.addErrorMessage(null, "Foram identificados campos obrigatórios para a solicitação "
                            + "de Outorga de Águas que não foram preenchidos na sua DURH. "
                            + "Por favor, edite/retifique sua DURH e complete o preenchimentos dos campos obrigatórios");
                    return;
                }
            }

            getProcessoOutorgaDeclaracaoUso().setProcessoOutorga(model);
            validaTipoDeUsuarioDeclaracaoUso(getProcessoOutorgaDeclaracaoUso(), (TipoProcessoOutorga) this.model.getTipoProcesso());
            validaConfiguracaoPontoInterferencia(getProcessoOutorgaDeclaracaoUso());

            processoOutorgaBO.validaPrerequisitosProcesso(model, getProcessoOutorgaDeclaracaoUso().getDeclaracaoUso());

            getListProcessoOutorgaDeclaracaoUso().add(getProcessoOutorgaDeclaracaoUso());
            setProcessoOutorgaDeclaracaoUso(new ProcessoOutorgaDeclaracaoUso());
        } catch (SGIException e) {
            this.facesUtil.addWarningMessage(null, e.getMessage());
        }
    }

    private void validaTipoDeUsuarioDeclaracaoUso(ProcessoOutorgaDeclaracaoUso processoDeclaracao, TipoProcessoOutorga tipoProcesso) {
        try {
            List<ConfiguracaoUsoOutorga> listConfiguracoesUsoOutorga = tipoProcessoOutorgaBO.getConfiguracaoUsoOutorgas(tipoProcesso);
            if (!listConfiguracoesUsoOutorga.isEmpty()) {
                ConfiguracaoUsoOutorga configuracaoUsoOutorga = processoOutorgaBO.getConfiguracaoUsoOutorgaByAtributos(processoDeclaracao, tipoProcesso);

                if (configuracaoUsoOutorga == null) {
                    throw new SGIException("Declaração de Uso não é válida para a solicitação deste Tipo de Processo. "
                            + "Consulte ÓRGÃO AMBIENTAL para verificar qual o Tipo de Processo indicado para essa Declaração de uso.", SGIException.Level.ERROR);
                }
            }
        } catch (SGIException e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    private void validaConfiguracaoPontoInterferencia(ProcessoOutorgaDeclaracaoUso processoDeclaracao) {
        ConfiguracaoOutorgaPonto configuracaoOutorgaPonto = processoOutorgaBO.getConfiguracaoOutorgaPontoByAtributos(processoDeclaracao);

        if (configuracaoOutorgaPonto == null) {
            throw new SGIException("Tipo Ponto de Interferência da Declaração de Uso não é válido para a solicitação deste Tipo de Processo.", SGIException.Level.ERROR);
        }
    }

    public void validaConfiguracaoPontoFinalidade(ProcessoOutorgaDeclaracaoUso processoDeclaracao) {
        ConfiguracaoPontoFinalidade configuracaoPontoFinalidade = processoOutorgaBO.getConfiguracaoPontoFinalidadeByAtributos(processoDeclaracao);

        if (configuracaoPontoFinalidade == null) {
            throw new SGIException("Finalidade de Uso da Declaração de Uso não é válida para a solicitação deste Tipo de Processo.", SGIException.Level.ERROR);
        }
    }

    public void deleteProcessoOutorgaDeclaracaoUso(ProcessoOutorgaDeclaracaoUso processoDeclaracao) {
        getListProcessoOutorgaDeclaracaoUso().remove(processoDeclaracao);
        getListDeclaracoesEncontradas().remove(processoDeclaracao.declaracaoUso);
    }

    public void atualizaProcessoOutorgaDeclaracaoUso(SelectEvent event) throws IOException {
        DeclaracaoUso declaracaoUso = (DeclaracaoUso) event.getObject();

        if (!declaracaoUso.getRequerente().equals(security.getLoggedIn())
                && !pessoaBO.getRepresentantes(declaracaoUso.getRequerente()).contains(security.getLoggedIn())) {
            this.facesUtil.addWarningMessage("componentMessages", "Você não pode selecionar uma declaração que não seja Requerente ou Procurador.");
            return;
        }

        setProcessoOutorgaDeclaracaoUso(new ProcessoOutorgaDeclaracaoUso());
        getProcessoOutorgaDeclaracaoUso().setDeclaracaoUso(declaracaoUso);
    }

    private List<DeclaracaoUso> durhsByRequerenteAndSituacaoNaoSolicitadaOuComProcessoIncompleto(Pessoa requerente) {
        try {
            return processoOutorgaBO.findAllDURHsASeremAdicionadasAUmProcessoOutorga(requerente, SituacaoDeclaracaoUso.SUJEITA_A_OUTORGA);
        } catch (Exception e) {
            this.facesUtil.addErrorMessage(null, e.getMessage());
        }
        return null;
    }

    public void searchDeclaracoesByRequerente() {
        Pessoa pessoa = security.getLoggedIn();

        setListDeclaracoesEncontradas(new ArrayList<DeclaracaoUso>());
        getListDeclaracoesEncontradas().addAll(durhsByRequerenteAndSituacaoNaoSolicitadaOuComProcessoIncompleto(pessoa));
    }

    private void setupDeclaracoesUsoEcontradas(List<DeclaracaoUso> declaracoesEncontradas) {
        setListDeclaracoesEncontradas(new ArrayList<DeclaracaoUso>());
        getListDeclaracoesEncontradas().addAll(declaracoesEncontradas);
    }

    public void searchListDeclaracoes() {

        if (!filters.isEmpty()) {
            if (filters.get("documento") != null && getDeclaracaoUsoFind() == null) {
                Pessoa representado = pessoaBO.findByDocumento(filters.get("documento").toString());
                if (representado == null) {
                    this.facesUtil.addWarningMessage("componentMessages", "A pessoa informada para a consulta não foi encontrada.");
                    setListDeclaracoesEncontradas(new ArrayList<DeclaracaoUso>());
                    return;
                }

                List<Pessoa> representantes = pessoaBO.getRepresentantes(representado);
                if (!representantes.contains(security.getLoggedIn())) {
                    if (!representado.equals(security.getLoggedIn())) {
                        this.facesUtil.addWarningMessage("componentMessages", "Não é possível visualizar as Declarações de Uso da"
                                + " Pessoa informada, pois você não está identificado como Procurador/Representante Legal desta Pessoa.");
                        setListDeclaracoesEncontradas(new ArrayList<DeclaracaoUso>());
                        return;
                    }
                }

                try {
                    setupDeclaracoesUsoEcontradas(listByRequerenteAndSituacao(representado));
                    if (getListDeclaracoesEncontradas() == null || getListDeclaracoesEncontradas().size() == 0) {
                        this.facesUtil.addWarningMessage("componentMessages", "	Não existem Declarações de Uso Sujeitas a Outorga.");
                    } else {
                        filters.clear();
                    }
                    return;
                } catch (Exception e) {
                    this.facesUtil.addErrorMessage(null, e.getMessage());
                }
            }

            if (filters.get("documento") == null && getDeclaracaoUsoFind() != null) {
                try {
                    setupDeclaracoesUsoEcontradas(declaracaoUsoBO.findDeclaracaoUsoByNumero(getDeclaracaoUsoFind()));
                    setDeclaracaoUsoFind(null);
                    return;
                } catch (Exception e) {
                    this.facesUtil.addErrorMessage(null, e.getMessage());
                }
            }

            if (filters.get("documento") != null && getDeclaracaoUsoFind() != null) {
                Pessoa representado = pessoaBO.findByDocumento(filters.get("documento").toString());
                if (representado == null) {
                    this.facesUtil.addWarningMessage("componentMessages", "A pessoa informada para a consulta não foi encontrada.");
                    setListDeclaracoesEncontradas(new ArrayList<DeclaracaoUso>());
                    return;
                }

                List<Pessoa> representantes = pessoaBO.getRepresentantes(representado);
                if (!representantes.contains(security.getLoggedIn())) {
                    if (!representado.equals(security.getLoggedIn())) {
                        this.facesUtil.addWarningMessage("componentMessages", "Não é possível visualizar as Declarações de Uso da"
                                + " Pessoa informada, pois você não está identificado como Procurador/Representante Legal desta Pessoa.");
                        setListDeclaracoesEncontradas(new ArrayList<DeclaracaoUso>());
                        return;
                    }
                }

                try {
                    setupDeclaracoesUsoEcontradas(declaracaoUsoBO.findDeclaracaoUsoByNumeroAndRequerente(representado, getDeclaracaoUsoFind()));
                    if (getListDeclaracoesEncontradas() == null || getListDeclaracoesEncontradas().size() == 0) {
                        this.facesUtil.addWarningMessage("componentMessages", "Não foram encontradas Declarações de Uso da pessoa informada.");
                        return;
                    }
                    setDeclaracaoUsoFind(null);
                    this.filters.clear();
                    return;
                } catch (Exception e) {
                    this.facesUtil.addErrorMessage(null, e.getMessage());
                }
            }

            if (filters.get("documento") == null && getDeclaracaoUsoFind() == null) {
                this.facesUtil.addWarningMessage("componentMessages", "É necessario preencher um dos campos abaixo.");
                return;
            }
        }
    }

    private List<DeclaracaoUso> listByRequerenteAndSituacao(Pessoa requerente) {
        try {
            return declaracaoUsoBO.findAllByRequerenteAndSituacao(requerente, SituacaoDeclaracaoUso.SUJEITA_A_OUTORGA, EnumSet.of(TipoEtapa.ARQUIVO_DEFERIDO, TipoEtapa.ARQUIVO_INDEFERIDO));
        } catch (Exception e) {
            this.facesUtil.addErrorMessage(null, e.getMessage());
        }
        return null;
    }

    @Override
    public void setupModelToEdit() {
        loadListProcessoAdministrativoParticipe();
        setListProcessoOutorgaDeclaracaoUso(processoOutorgaBO.getProcessoOutorgaDeclaracaoUso(model));
        setListProcessoOutorgaDocumentosComplementares(processoOutorgaBO.getProcessoOutorgaDocumentosComplementares(model));
        if (getListProcessoOutorgaDocumentosComplementares() == null || getListProcessoOutorgaDocumentosComplementares().size() == 0) {
            setListProcessoOutorgaDocumentosComplementares(new ArrayList<ProcessoAdministrativoDocumento>());
        }
        setDocumentoComplementar(new Documento());
        setupPerfil();

        setupDocumentosProcessoToEdit();

        setupMapParticipesDocumento();

        if (getPerfilCadastrante().equals(PERFIL_REQUERENTE)) {
            searchDeclaracoesByRequerente();
        }
    }

    private void setupDocumentosProcessoToEdit() {
        if(model.getProcessoOutorgaRenovacao() != null) {
            getDocumentosProcessoAnterior().clear();
            carregaDocumentosProcessoAnterior();
            carregaDocumentosExigidosProcessoRenovacao();
        } else if (model.getProcessoOutorgaPreventiva() != null){
            getDocumentosProcessoPreventivo().clear();
            carregaDocumentosProcessoPreventiva();
            carregaDocumentosExigidosProcessoPreventiva();
        } else {
            setListProcessoOutorgaDocumentos(processoOutorgaBO.getProcessoOutorgaDocumentos(model));
            carregaDocumentosExigidos();
            checkLoadDocumentsOutorgaRequired();
        }
    }

    public String viewInserirRelatorioFotografico() {
        if (model == null) {
            this.facesUtil.addWarningMessage(null,
                    "Favor selecionar um Processo de Outorga para esta operação.");
            return null;
        } else if (model.getSituacaoRelatorioOutorga() == null || !(model.getSituacaoRelatorioOutorga().equals(SituacaoRelatorioOutorga.PENDENTE) || model.getSituacaoRelatorioOutorga().equals(SituacaoRelatorioOutorga.PRAZO_VENCIDO))) {
            this.facesUtil.addWarningMessage(null,
                    "Somente Processos de Outorga Pendentes de Relatório Fotográfico podem ser selecionados.");
            return null;
        }
        List<ProcessoAdministrativoDocumento> lst = model.getProcessoAdministrativoDocumentos();
        Documento documento = documentoBO.findByProperty("RELATORIO_FOTOGRAFICO");
        for (ProcessoAdministrativoDocumento pad : lst) {
            if (pad.getDocumento().equals(documento)) {
                relatorioFotografico = pad;
            }
        }
        if (relatorioFotografico == null) {
            relatorioFotografico = new ProcessoAdministrativoDocumento();
        }
        return "relatoriofotografico?faces-redirect=true";
    }

    public void validaEmitirBoleto() {
        try {
            if (model == null) {
                this.facesUtil.addWarningMessage(null,
                        "Favor selecionar um Processo de Outorga.");
                return;
            }
            if (SituacaoOutorga.EXCLUIDO.equals(model.getSituacaoOutorga())) {
                facesUtil.addWarningMessage(null, "Não é possível emitir um Boleto para um Processo que está com a situação Excluído.");
                return;
            }
            if (!SituacaoPagamentoProcesso.PENDENTE.equals(model.getSituacaoPagamentoProcesso())) {
                facesUtil.addWarningMessage(null, "Não é possível emitir um Boleto para um Processo que não está Pendente de Pagamento.");
                return;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteDocumentoComplementar(ProcessoAdministrativoDocumento documento) {
        getListProcessoOutorgaDocumentosComplementares().remove(documento);
    }

    public void addDocumentoComplementar() {
        ProcessoAdministrativoDocumento pad = new ProcessoAdministrativoDocumento();
        pad.setDocumento(getDocumentoComplementar());
        pad.setProcessoAdministrativo(getModel());
        pad.setTipoDocumentoComplementar(TipoDocumentoComplementar.RETIFICACAO);

        for (ProcessoAdministrativoDocumento processoAdministrativoDocumento : getListProcessoOutorgaDocumentosComplementares()) {
            if (processoAdministrativoDocumento.getDocumento() != null &&
                    processoAdministrativoDocumento.getDocumento().equals(getDocumentoComplementar())) {
                facesUtil.addWarningMessage("componentMessages", "Este documento já foi adicionado como documento complementar.");
                return;
            }
        }
        getListProcessoOutorgaDocumentosComplementares().add(pad);
    }

    public List<ProcessoAdministrativoDocumento> getDocumentsOutorgaRequired() {
        if (getListProcessoOutorgaDocumentos() != null) {
            List<ProcessoAdministrativoDocumento> documents = processoOutorgaBO.filterDocumentsCloned(getListProcessoOutorgaDocumentos(),
                    getIsOrdered(), getTypeDocumentsOutorgaRequired());
            setIsOrdered(true);
            return documents;
        }
        return new ArrayList<>();
    }

    @Override
    public void carregaDocumentosExigidos() {
        List<TipoProcessoOutorgaDocumento> documentosTipoProcessoOutorga = null;
        List<OutorgaPontoDocumento> documentosTipoPontoInterferencia = new ArrayList<>();
        List<PontoFinalidadeDocumento> documentosTipoFinalidadeUso = new ArrayList<>();

        List<TipoProcessoOutorgaDocumento> documentosTipoProcessoOutorgaRequired = null;
        List<OutorgaPontoDocumento> documentosTipoPontoInterferenciaRequired = new ArrayList<>();
        List<PontoFinalidadeDocumento> documentosTipoFinalidadeUsoRequired = new ArrayList<>();

        documentosTipoProcessoOutorga = addTipoDocumentosOutorga(documentosTipoProcessoOutorga);

        Boolean temDocumento;

        documentosTipoPontoInterferencia = addTipoDocumentosTipoInterferencia(documentosTipoPontoInterferencia);
        documentosTipoFinalidadeUso = addTipoDocumentosTipoFinalidadeUso(documentosTipoFinalidadeUso);

        if (processoOutorgaBO.contemProcessoOutorgaPreRequisito(model) || isProcessoOutorgaRenovacaoNaoInformado()) {
            documentosTipoProcessoOutorgaRequired = addTipoDocumentosOutorgaRequired(documentosTipoProcessoOutorgaRequired);
            documentosTipoPontoInterferenciaRequired = addTipoDocumentosTipoInterferenciaOutorgaRequired(documentosTipoPontoInterferenciaRequired);
            documentosTipoFinalidadeUsoRequired = addTipoDocumentosTipoFinalidadeUsoOutorgaRequired(documentosTipoFinalidadeUsoRequired);
            removeDocumentsDuplicate(documentosTipoProcessoOutorga, documentosTipoProcessoOutorgaRequired);
            documentosTipoProcessoOutorga.addAll(documentosTipoProcessoOutorgaRequired);
            removeDocumentsDuplicate(documentosTipoPontoInterferencia, documentosTipoPontoInterferenciaRequired);
            documentosTipoPontoInterferencia.addAll(documentosTipoPontoInterferenciaRequired);
            removeDocumentsDuplicate(documentosTipoFinalidadeUso, documentosTipoFinalidadeUsoRequired);
            documentosTipoFinalidadeUso.addAll(documentosTipoFinalidadeUsoRequired);
            addDocumentsTypeRequired(documentosTipoProcessoOutorgaRequired, documentosTipoFinalidadeUsoRequired, documentosTipoPontoInterferenciaRequired);
        }
        if (model.isEmRetificacao() || "TRANSF".equals(model.getTipoProcesso().getSigla())) {
            removeDocumentsNotNecessaryList(geraListaDocumentos(documentosTipoProcessoOutorga, documentosTipoPontoInterferencia, documentosTipoFinalidadeUso), getListProcessoOutorgaDocumentos());
        } else {
            removeDocumentsNotNecessary(geraListaDocumentos(documentosTipoProcessoOutorga, documentosTipoPontoInterferencia, documentosTipoFinalidadeUso), getListProcessoOutorgaDocumentos());
        }
        //Adiciona os Documentos de Tipo Processo
        for (TipoProcessoOutorgaDocumento tipoProcessoOutorgaDocumento : documentosTipoProcessoOutorga) {
            //Verifica se o documento ja esta adicionado
            temDocumento = documentIsAdd(tipoProcessoOutorgaDocumento.getDocumento(), tipoProcessoOutorgaDocumento.getObrigatorio());

            //Se o documento não estiver adicionado, adicione-o
            if (!temDocumento) {
                addDocumentOnListDocuments(tipoProcessoOutorgaDocumento.getDocumento(), tipoProcessoOutorgaDocumento.getObrigatorio());
            }
        }

        //Adiciona os Documentos de TipoPontoInterferencia
        for (OutorgaPontoDocumento outorgaPontoDocumento : documentosTipoPontoInterferencia) {
            //Verifica se o documento ja esta adicionado
            temDocumento = documentIsAdd(outorgaPontoDocumento.getDocumento(), outorgaPontoDocumento.getObrigatorio());

            //Se o documento não estiver adicionado, adicione-o
            if (!temDocumento) {
                addDocumentOnListDocuments(outorgaPontoDocumento.getDocumento(), outorgaPontoDocumento.getObrigatorio());
            }
        }

        //Adiciona os Documentos de TipoFinalidadeUso
        for (PontoFinalidadeDocumento pontoFinalidadeDocumento : documentosTipoFinalidadeUso) {
            //Verifica se o documento ja esta adicionado
            temDocumento = documentIsAdd(pontoFinalidadeDocumento.getDocumento(), pontoFinalidadeDocumento.getObrigatorio());

            //Se o documento não estiver adicionado, adicione-o
            if (!temDocumento) {
                addDocumentOnListDocuments(pontoFinalidadeDocumento.getDocumento(), pontoFinalidadeDocumento.getObrigatorio());
            }
        }

        generatedErAndMessageAllowTypesDocuments();
    }

    public void uploadRelatorioFotografico(FileUploadEvent event) throws SGIException {

        if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
            event.setPhaseId(PhaseId.INVOKE_APPLICATION);
            event.queue();
        } else {
            String path = relatorioFotografico.getArquivo();
            if (path != null) {
                path = uploadMB.doUploadWithReplace(event, path);
            } else {
                path = uploadMB.doUpload(event);
            }
            relatorioFotografico.setArquivo(path);

        }
    }

    @Override
    public void setupProcessoComPreRequisitoToEdit() {
        listarProcessosOutorgasPreRequisito();
        listarDeclaracoesDeUsoProcessosOutorgaPreRequisito(model);
        loadListProcessoAdministrativoParticipe();
        setViewEdit(Boolean.TRUE);
        setupDocumentos();
    }

    public void filtrarPesquisaProcessoOutorgaPreRequisitoProcurador() {
        if (filtrosPesquisaProcessoOutorgaPreRequitoProcuradorInformados()) {
            if (validarFiltrosPesquisaProcessoOutorgaPreRequisitoProcurador()) {
                try {
                    List<Outorga> outorgasFiltradas = new ArrayList<>();
                    for (Outorga outorga : getListProcessosOutorgasPreRequisito()) {
                        if (isFiltroPesquisaProcessoOutorgaPreRequisitoProcuradorRequerenteInformado()) {
                            for (ProcessoAdministrativoParticipe participe : outorga.getProcessoAdministrativoParticipes()) {
                                if (participe.getPessoa().equals(getPessoaRequerente())) {
                                    outorgasFiltradas.add(outorga);
                                }
                            }
                        } else if (isFiltroPesquisaProcessoOutorgaPreRequisitoProcuradorNumeroProcessoInformado()) {
                            if (outorga.getNumero().equals(filters.get("numeroProcesso"))) {
                                outorgasFiltradas.add(outorga);
                            }
                        }
                    }
                    if (outorgasFiltradas.size() == 0) {
                        this.facesUtil.addWarningMessage("componentMessages", "Não foi encontrado Processo de Outorga Preventiva.");
                    } else {
                        setListProcessosOutorgasPreRequisito(outorgasFiltradas);
                        filters.clear();
                    }
                    return;
                } catch (Exception e) {
                    this.facesUtil.addErrorMessage(null, e.getMessage());
                }
            }
        }
    }

    private boolean filtrosPesquisaProcessoOutorgaPreRequitoProcuradorInformados() {
        return ((filters != null && !filters.isEmpty())
                && (isFiltroPesquisaProcessoOutorgaPreRequisitoProcuradorRequerenteInformado()
                || isFiltroPesquisaProcessoOutorgaPreRequisitoProcuradorNumeroProcessoInformado()));
    }

    private boolean validarFiltrosPesquisaProcessoOutorgaPreRequisitoProcurador() {
        if (filters.get("documento") != null) {
            setPessoaRequerente(pessoaBO.findByDocumento(filters.get("documento").toString()));
            if (getPessoaRequerente() == null) {
                this.facesUtil.addWarningMessage("componentMessages", "A pessoa informada para a consulta não foi encontrada.");
                return false;
            }
        }
        return true;
    }

    private boolean isFiltroPesquisaProcessoOutorgaPreRequisitoProcuradorRequerenteInformado() {
        return filters.get("documento") != null;
    }

    private boolean isFiltroPesquisaProcessoOutorgaPreRequisitoProcuradorNumeroProcessoInformado() {
        return filters.get("numeroProcesso") != null;
    }



    public void atualizarNumeroProtocoloSPI() {
        if (naoPossuiProtocoloSPI()) {
            model.setNumeroProtocoloSPI(null);
            processaValidacoesDocumentosObrigatorios(getListProcessoOutorgaDocumentos());
        }
    }

    public boolean possuiProtocoloSPIPreenchido() {
        return model.getPossuiProtocoloSPI() != null;
    }

    public boolean possuiProtocoloSPI() {
        return possuiProtocoloSPIPreenchido() && model.getPossuiProtocoloSPI();
    }

    public boolean naoPossuiProtocoloSPI() {
        return possuiProtocoloSPIPreenchido() && !model.getPossuiProtocoloSPI();
    }

    public boolean numeroProtocoloSPIPreenchido() {
        return model.getNumeroProtocoloSPI() != null && !model.getNumeroProtocoloSPI().isEmpty();
    }

    public boolean isDesabilitarTipoProcessoENumeroPreRequisito() {
        return model.getProcessoOutorgaPreventiva() != null && model.getId() != null;
    }

    public boolean isTecnico(){
        return security.getProfile().equals(TipoPessoa.TECNICO);
    }
    public boolean renderedExcluirDURH() {
        return !EnumSet.of(SituacaoOutorga.EM_RETIFICACAO, SituacaoOutorga.RECUSADO).contains(model.getSituacaoOutorga())
                && verificaSePossuiPreRequisitoEPersistente()
                && verificaSePossuiPreRequisitoRenovacao();
    }

    public boolean verificaSePossuiPreRequisitoRenovacao() {
       if(model.getTipoProcesso()!= null && model.getTipoProcesso().getSigla().equals("RENOV") && model.getProcessoOutorgaRenovacao() != null){
           return false;
        }
        return true;
    }

    private boolean verificaSePossuiPreRequisitoEPersistente() {
        return (!model.possuiProcessoOutorgaPreventiva() || (model.possuiProcessoOutorgaPreventiva() && !model.isPersistent()));
    }

    public boolean hasEtapaAtualCAT() {
        if (model != null && model.getTramitacaoAtual() != null &&
                (TipoEtapa.ARQUIVO_DEFERIDO.equals(model.getTramitacaoAtual().getEtapa().getTipo())
                        || (TipoEtapa.ARQUIVO_INDEFERIDO.equals(model.getTramitacaoAtual().getEtapa().getTipo()))
                        && (SituacaoOutorga.DEFERIDO.equals(model.getSituacaoOutorga()))
                        || (SituacaoOutorga.INDEFERIDO.equals(model.getSituacaoOutorga())))) {
            return true;
        } else {
            return false;
        }
    }

    public StreamedContent downloadArquivoPortariaDigitalizada(PortariaOutorga portariaOutorga) {
        try {
            byte[] pdfAssinado = findPdfAssinado(portariaOutorga);
            InputStream stream = null;
            if(pdfAssinado != null) {
                stream = new ByteArrayInputStream(pdfAssinado);
            }else {
                portariaOutorgaBO.geraCodigoSeguranca(portariaOutorga);
                stream = new FileInputStream(dataDir + portariaOutorga.getArquivo());
            }

            return new DefaultStreamedContent(stream, "application/pdf", model.getNumero() + ".pdf");
        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, "Erro ao fazer o download da portaria digitalizada, arquivo não encontrado!");
            return null;
        }
    }

    public boolean isRenderedDownloadPortariaDigitalizada(PortariaOutorga portariaOutorga){
        return (isTecnico() && portariaOutorga.getArquivo() != null) ||
                (!isTecnico() && hasEtapaAtualCAT() &&
                        (portariaOutorga.getArquivo() != null || deveImprimirPortariaAssinadaExterna(portariaOutorga.getOutorga()))) ;
    }

    public boolean isRenderedEmitirPortariaOutorga(PortariaOutorga portaria){
        return ((isTecnico() && SituacaoPortariaOutorga.EMITIDA.equals(portaria.getSituacao())) || (isTecnico() && SituacaoPortariaOutorga.VENCIDA.equals(portaria.getSituacao())));
    }
}

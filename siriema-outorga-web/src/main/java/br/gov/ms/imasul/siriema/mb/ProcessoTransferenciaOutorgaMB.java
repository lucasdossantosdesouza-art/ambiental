package br.gov.ms.imasul.siriema.mb;

import br.gov.ms.imasul.siriema.domain.CodigoPapel;
import br.gov.ms.imasul.siriema.domain.DocumentoReferente;
import br.gov.ms.imasul.siriema.domain.SituacaoOficioPendencia;
import br.gov.ms.imasul.siriema.domain.SituacaoOutorga;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.apache.commons.collections.CollectionUtils;
import org.primefaces.event.SelectEvent;

import javax.annotation.PostConstruct;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;

@Named
@ConversationScoped
public class ProcessoTransferenciaOutorgaMB extends BaseProcessoOutorgaMB {

    private static final int TAB_PROCESSO = 0;

    private Outorga processoASerTransferido;
    private String numeroProcessoASerTransferido;
    private Pessoa requerenteAnterior;

    @PostConstruct
    public void postConstruct() {
        setDefaultPackage("/outorga/transferenciaoutorga/");
    }

    @Override
    public String getDefaultPage() {
        return "/outorga/processooutorga/default";
    }

    @Override
    public void setupNewModel() {
        model = getModelInstance();
        model.setPassoAtual(TAB_PROCESSO);
        model.setTipoProcesso(tipoProcessoOutorgaBO.findTipoProcessoTransferenciaOutorga());
    }

    private boolean isPodeEditarTransferencia() {
        setRequerenteAnterior(processoAdministrativoBO.getRequerente(model.getProcessoOutorgaTransferido()));
        if (model != null && getRequerenteAnterior().equals(security.getLoggedIn())) {
            facesUtil.addErrorMessage(null, "O Processo de Transferência só poderá ser alterado pelos novos Partícipes (Requerente da Transferência ou Procurador do mesmo).");
            return false;
        }
        return true;
    }

    @Override
    public String viewEdit() {
        if (!isPodeEditarTransferencia()) return null;
        return super.viewEdit();
    }

    @Override
    public String viewDetail() {

        if (model == null) {
            facesUtil.addErrorMessage(null, "Favor selecionar um item para essa operação.");
            return null;
        }

        setListProcessoOutorgaDeclaracaoUso(processoOutorgaBO.getProcessoOutorgaDeclaracaoUso(model.getProcessoOutorgaTransferido()));
        setListProcessoOutorgaDocumentos(processoOutorgaBO.getProcessoOutorgaDocumentos(model));
        getListOficioPendencia().clear();
        setListOficioPendencia(oficioPendenciaBO.
                findAllByProcessoAdministrativoDiferenteSituacao(model, EnumSet.of(SituacaoOficioPendencia.ABERTO, SituacaoOficioPendencia.CANCELADO)));
        setListDeclaracaoUsos(processoOutorgaBO.getDeclaracoesUsoByProcessoOutorga(model.getProcessoOutorgaTransferido()));
        setListParticipantes(processoAdministrativoBO.getProcessoAdministrativoParticipes(model));
        setPessoaRequerente(processoAdministrativoBO.getRequerenteTransferencia(model));

        populaMapPessoaProcessoDocumento();
        setListDocumentosComplementares(processoAdministrativoDocumentoBO.findAllDocumentosComplementares(model));
        carregaDocumentosProcesso(getListDocumentosComplementares());

        getNotificacoesPendencia().clear();
        for (ProcessoAdministrativoPendencia pendencia : processoAdministrativoBO.getPendenciasByProcesso(model)) {
            if (pendencia.getOficio() == null) {
                getNotificacoesPendencia().add(pendencia);
            }
        }

        return getViewDetail();
    }

    @Override
    public String retificar() {
        if (!isPodeEditarTransferencia()) return null;
        return super.retificar();
    }

    @Override
    public void checkLoadDocumentsOutorgaRequired() {
        if (this.model.getProcessoOutorgaTransferido() != null) {
            loadDocumentsOutorgaRequired();
        }
    }

    @Override
    public boolean necessitaConfirmacaoParaAvancar() {
        return tipoProcessoPossuiPreRequisito() && (isProcessoTransferidoNaoInformado());
    }

    @Override
    public void removeParticipe(ProcessoAdministrativoParticipe processoAdministrativoParticipe) {
        if (processoAdministrativoParticipe.getPapel().equals(papelBO.getRequerente())) {
            facesUtil.addErrorMessage(null, "O Requerente Anterior não pode ser removido da lista de Partícipes.");
            return;
        } else if (processoAdministrativoParticipe.getPessoa().equals(security.getLoggedIn()) && !processoAdministrativoParticipe.getPapel().equals(papelBO.getResponsavelTecnico())) {
            facesUtil.addErrorMessage(null, "A pessoa solicitante do Processo de Outorga, seja um Requerente ou Procurador, não pode ser removido da lista de Partícipes.");
            return;
        } else {
            if (model.getSituacaoOutorga().equals(SituacaoOutorga.RECUSADO) && processoAdministrativoParticipe.getPapel().equals(papelBO.getResponsavelTecnico())) {
                facesUtil.addWarningMessage(null, "Ao remover um Técnico da lista de Partícipes, verificar os documentos para que haja compatibilização de Responsável Técnico.");
            }
            if (getListMbProcessoAdministrativoParticipes().contains(processoAdministrativoParticipe)) {
                getListMbProcessoAdministrativoParticipes().remove(processoAdministrativoParticipe);
            }
            if (model.getProcessoAdministrativoParticipes().contains(processoAdministrativoParticipe)) {
                model.getProcessoAdministrativoParticipes().remove(processoAdministrativoParticipe);
            }
            pessoaDocumentoBO.deletePessoaDocumentos(processoAdministrativoParticipe.getPessoa());
            getMapParticipesDocumento().clear();
        }

    }

    @Override
    public void setupProcessoComPreRequisitoToEdit() {
        loadListProcessoAdministrativoParticipe();
        setViewEdit(Boolean.TRUE);
        setupDocumentos();
    }

    @Override
    public void setupModelToEdit() {
        loadListProcessoAdministrativoParticipe();
        setupPerfil();

        setupMapDocumentosProcesso();
        setupMapParticipesDocumento();
    }

    private void setupMapDocumentosProcesso() {
        if(model.getProcessoOutorgaRenovacao() != null) {
            getDocumentosProcessoAnterior().clear();
            carregaDocumentosProcessoAnterior();
            carregaDocumentosExigidosProcessoRenovacao();
        } else {
            setListProcessoOutorgaDocumentos(processoOutorgaBO.getProcessoOutorgaDocumentos(model));
            carregaDocumentosExigidos();
            checkLoadDocumentsOutorgaRequired();
        }
    }

    private void carregaDocumentosExigidosProcessoRenovacao() {
        List<TipoProcessoOutorgaDocumento> documentosTipoProcessoOutorga =
                ((TipoProcessoOutorga) model.getTipoProcesso()).getTipoProcessoOutorgaDocumentos();
        if (CollectionUtils.isNotEmpty(documentosTipoProcessoOutorga)) {
            //Adiciona os Documentos de Tipo Processo
            for (TipoProcessoOutorgaDocumento tipoProcessoOutorgaDocumento : documentosTipoProcessoOutorga) {
                //Verifica se o documento ja esta adicionado
                if(!documentIsAdd(tipoProcessoOutorgaDocumento.getDocumento(), tipoProcessoOutorgaDocumento.getObrigatorio())){
                    //Se o documento não estiver adicionado, adicione-o
                    addDocumentOnListDocuments(tipoProcessoOutorgaDocumento.getDocumento(), tipoProcessoOutorgaDocumento.getObrigatorio());
                }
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

        //Valida se foi selecionado o papel Requerente Transferencia e Procurador
        if (getListPapeisSelecionados().contains(papelBO.getRequerenteTransferencia())
                && getListPapeisSelecionados().contains(papelBO.getProcurador())) {
            facesUtil.addErrorMessage(null, "Um Partícipe não pode assumir os papéis de Requerente da Transferência e Procurador no mesmo processo. Por favor desmarque um dos dois papeis.");
            return false;
        }

        //Valida se a pessoa que esta sendo adicionada como Requerente Transferencia ja é Procurador ou Requerente transferencia.
        if (getListPapeisSelecionados().contains(papelBO.getRequerenteTransferencia())) {
            for (ProcessoAdministrativoParticipe pap : getListMbProcessoAdministrativoParticipes()) {
                if (pap.getPessoa().equals(getParticipe())
                        && pap.getPapel().equals(papelBO.getRequerenteTransferencia())) {
                    facesUtil.addErrorMessage(null, "Um Partícipe não pode assumir o papel de Requerente da Transferência duas vezes no mesmo processo.");
                    return false;
                }
                if (pap.getPapel().equals(papelBO.getRequerenteTransferencia())) {
                    facesUtil.addErrorMessage(null, "Não pode haver mais de um Partícipe como Requerente da Transferência no mesmo processo.");
                    return false;
                }
                if (pap.getPessoa().equals(getParticipe())
                        && pap.getPapel().equals(papelBO.getRequerente())) {
                    facesUtil.addErrorMessage(null, "Um Partícipe não pode assumir o papel de Requerente da Transferência e ser o Requerente Anterior.");
                    return false;
                }
                if (pap.getPessoa().equals(getParticipe())
                        && pap.getPapel().equals(papelBO.getProcurador())) {
                    facesUtil.addErrorMessage(null, "Um Partícipe não pode assumir os papéis de Requerente da Transferência e Procurador no mesmo processo.");
                    return false;
                }
            }
        }

        //Valida se a pessoa que esta sendo adicionada como Procurador ja é procurador ou Requerente.
        if (getListPapeisSelecionados().contains(papelBO.getProcurador())) {
            for (ProcessoAdministrativoParticipe pap : getListMbProcessoAdministrativoParticipes()) {
                if (pap.getPessoa().equals(getParticipe())
                        && pap.getPapel().equals(papelBO.getProcurador())) {
                    facesUtil.addErrorMessage(null, "Um Partícipe não pode assumir o papel de Procurador duas vezes no mesmo processo.");
                    return false;
                }
                if (pap.getPessoa().equals(getParticipe())
                        && pap.getPapel().equals(papelBO.getRequerenteTransferencia())) {
                    facesUtil.addErrorMessage(null, "Um Partícipe não pode assumir os papéis de Requerente da Transferência e Procurador no mesmo processo.");
                    return false;
                }
                if (pap.getPessoa().equals(getParticipe())
                        && pap.getPapel().equals(papelBO.getRequerente())) {
                    facesUtil.addErrorMessage(null, "Um Partícipe não pode assumir o papel de Procurador e ser o Requerente Anterior.");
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

        return true;
    }

    @Override
    public String getPapeisFromListParticipes(Pessoa participe) {
        StringBuilder builder = new StringBuilder();
        for (ProcessoAdministrativoParticipe pap : processoAdministrativoBO.getProcessoAdministrativoParticipes(model)) {
            if (pap.getPessoa().equals(participe)) {
                if (builder.length() > 0) {
                    builder.append(", ");
                }
                builder.append(pap.getPapel().getNome() + (pap.getPapel().getCodigo().equals(CodigoPapel.REQUERENTE.getValue()) ? " ANTERIOR" : "" ));
            }
        }
        return builder.toString();
    }

    public String setupRequerenteTransferencia() {
        Pessoa requerente = security.getLoggedIn();
        addParticipe(requerente, papelBO.getRequerenteTransferencia());
        setPerfilCadastrante(PERFIL_REQUERENTE);

        return getDefaultPackage() + "new?faces-redirect=true";
    }

    public int getTabProcesso() {
        return TAB_PROCESSO;
    }

    public void saveTabProcesso(Integer passoAtual) {
        try {

            if (!validarProcessoTransferencia() || !validacaoUtil.isValid()) {
                return;
            }

            model.setPassoAtual(passoAtual);

            model = processoOutorgaBO.saveEtapaProcessoTransferencia(model, getListMbProcessoAdministrativoParticipes());

            setListDocumentosExigidos(new ArrayList<Documento>());

            carregaDocumentosExigidos();

            checkLoadDocumentsOutorgaRequired();

        } catch (SGIException e) {
            e.printStackTrace();
            facesUtil.addMessage(e);
        }
    }

    public boolean isRequerente(String nome) {
        if(CodigoPapel.REQUERENTE.name().equals(nome) || CodigoPapel.REQUERENTE.name().concat(" ANTERIOR").equals(nome)) {
            return true;
        }
        return false;
    }

    private boolean validarProcessoTransferencia() {
        if (model.getTipoProcesso() == null) {
            facesUtil.addErrorMessage(null, "Não foi possível encontrar o Tipo de Processo de Transferência de Outorga, favor contactar o suporte.");
            return false;
        }
        if (isProcessoTransferidoNaoInformado()) {
            facesUtil.addErrorMessage(null, "Favor informar o número do Processo de Outorga a ser Transferido.");
            return false;
        }
        return true;
    }

    public boolean isDesabilitarNumeroProcessoTransferido() {
        return model.getProcessoOutorgaTransferido() != null && model.getId() != null;
    }

    private boolean validaSeUsuarioLogadoEhRequerenteDoProcessoASerTransferido() {
        for (ProcessoAdministrativoParticipe processoAdministrativoParticipe : processoASerTransferido.getProcessoAdministrativoParticipes()) {
            if (processoAdministrativoParticipe.getPapel().getCodigo().equals(PERFIL_REQUERENTE) && processoAdministrativoParticipe.getPessoa().equals(security.getLoggedIn())) {
                return true;
            }
        }
        return false;
    }

    public List<String> searchProcessoASerTransferido(String numeroProcessoOutorgaASerTransferido) {
        try {
            List<String> processos = new ArrayList<String>();

            processoASerTransferido = processoOutorgaBO.findProcessoOutorgaDeferidoByNumero(numeroProcessoOutorgaASerTransferido);

            if (processoASerTransferido == null) {
                setNumeroProcessoASerTransferido(null);
                facesUtil.addErrorMessage(null, "Não é possível solicitar a transferência. " +
                        "Favor verificar se a situação do processo informado está como \"Deferido\" e se a(s) DURH(s) " +
                        "deste não está(ão) vinculada(s) em um novo processo em análise.");
                return processos;
            } else {
                if (validaSeUsuarioLogadoEhRequerenteDoProcessoASerTransferido()) {
                    facesUtil.addErrorMessage(null, "Você já é o Requerente do processo selecionado!");
                    return processos;
                }
            }

            processos.add(processoASerTransferido.getNumero());

            return processos;
        } catch (Exception e) {
            e.printStackTrace();
            facesUtil.addErrorMessage(null, e.getMessage());
            return new ArrayList<>();
        }

    }

    public void handleSelectProcessoASerTransferido(SelectEvent event) {
        if (event.getObject() != null && ((String) event.getObject()).equals(numeroProcessoASerTransferido)) {
            setupDadosProcessoASerTransferido();
        } else {
            facesUtil.addWarningMessage(null, "Não foi possível associar o Processo de Outorga.");
        }
    }

    private void setupDadosProcessoASerTransferido() {
        model.setProcessoOutorgaTransferido(processoASerTransferido);
        setRequerenteAnterior(processoAdministrativoBO.getRequerente(processoASerTransferido));
    }

    public void limparProcessoASerTransferido() {
        setNumeroProcessoASerTransferido(null);
        setProcessoASerTransferido(null);
        setRequerenteAnterior(null);
        model.setProcessoOutorgaTransferido(null);
    }

    public Outorga getProcessoASerTransferido() {
        return processoASerTransferido;
    }

    public void setProcessoASerTransferido(Outorga processoASerTransferido) {
        this.processoASerTransferido = processoASerTransferido;
    }

    public String getNumeroProcessoASerTransferido() {
        return numeroProcessoASerTransferido;
    }

    public void setNumeroProcessoASerTransferido(String numeroProcessoASerTransferido) {
        this.numeroProcessoASerTransferido = numeroProcessoASerTransferido;
    }

    public Pessoa getRequerenteAnterior() {
        return requerenteAnterior;
    }

    public void setRequerenteAnterior(Pessoa requerenteAnterior) {
        this.requerenteAnterior = requerenteAnterior;
    }

    public Boolean isPodeAnexarAndVisualizarDocumentoParticipe(ProcessoAdministrativoParticipe processoAdministrativoParticipe) {
        return !processoAdministrativoParticipe.getPapel().getCodigo().equals(CodigoPapel.REQUERENTE.getValue());
    }

    public void carregaDocumentosExigidos() {
        List<TipoProcessoOutorgaDocumento> documentosTipoProcessoOutorga = null;

        List<TipoProcessoOutorgaDocumento> documentosTipoProcessoOutorgaRequired = null;

        documentosTipoProcessoOutorga = addTipoDocumentosOutorga(documentosTipoProcessoOutorga);

        Boolean temDocumento;

        removeDocumentsNotNecessary(geraListaDocumentos(documentosTipoProcessoOutorga, null, null), getListProcessoOutorgaDocumentos());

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

    public boolean podeAnexarDocParticipeByPessoa(Pessoa pessoa) {
        if (pessoa == null) return false;
        for (ProcessoAdministrativoParticipe processoAdministrativoParticipe : model.getProcessoOutorgaTransferido().getProcessoAdministrativoParticipes()) {
            if (pessoa.equals(processoAdministrativoParticipe.getPessoa())) return false;
        }
        return true;
    }

    public boolean podeAnexarDocParticipeByProcessoAdministrivoDocumento(ProcessoAdministrativoDocumento processoAdministrativoDocumento) {
        if (processoAdministrativoDocumento == null) return false;
        for (ProcessoAdministrativoParticipe processoAdministrativoParticipe : model.getProcessoOutorgaTransferido().getProcessoAdministrativoParticipes()) {
            if (processoAdministrativoDocumento.getPessoa().equals(processoAdministrativoParticipe.getPessoa())) return false;
        }
        return true;
    }


}

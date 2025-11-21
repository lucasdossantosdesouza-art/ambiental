package br.gov.ms.imasul.siriema.mb;

import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.AnaliseTecnicaOutorga;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoParticipe;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoPendencia;
import br.gov.ms.imasul.siriema.exception.FalhaEnvioEmailException;
import br.gov.ms.imasul.siriema.exception.ProcessoTransferidoEJBException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.util.FacesUtil;

import javax.annotation.PostConstruct;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;

@Named
@ConversationScoped
public class AnaliseRenovacaoOutorgaMB extends BaseAnaliseOutorgaMB {

    @PostConstruct
    public void postConstruct() {
        setDefaultPackage("/outorga/analiseRenovacao/");
    }

    public AnaliseRenovacaoOutorgaMB() {
        super();
    }

    @Override
    public String getDefaultPage() {
        return "/outorga/analise/default";
    }

    @Override
    public String viewAnalise() {
        setupPortariaOutorga();
        setIsEditPrazoVigencia(false);
        setEtapaAtualAnalise(null);
        setListParticipantes(processoAdministrativoBO.getProcessoAdministrativoParticipes(this.model));
        setListPareceres(processoAdministrativoBO.getParecerProcessoAdministrativos(model));
        //verificar método para Pegar Requerente renovacao
        setPessoaRequerente(processoAdministrativoBO.getRequerente(model));
        setListDeclaracaoUsos(analiseOutorgaBO.findDeclaracaoUsosByProcessoOutorga(model.getProcessoOutorgaRenovacao()));
        setDeclaracaoUsoAtual(getListDeclaracaoUsos().get(0));
        if (model.getProcessoOutorgaRenovacao() != null) {
            carregaDocumentosExigidosProcessoRenovacao();
            populaMapPessoaProcessoDocumentoProcessoRenovacao();
            carregaDocumentosComplementares();
        } else {
            setListProcessoOutorgaDocumentos(processoOutorgaBO.getProcessoOutorgaDocumentos(model));
            setListProcessoOutorgaDocumentos(model.getProcessoAdministrativoDocumentos());
            populaMapPessoaProcessoDocumento();
            carregaDocumentosProcesso(getListDocumentosComplementares());
        }
        return getDefaultPackage() + "analise?faces-redirect=true";
    }

    @Override
    public void populaListaDePaginas() {
        setPaginas(getEtapas());
    }

    @Override
    protected void criarEtapaAnaliseTecnica(int indice) {
        int index = (indice == 1 ? indice + 2 : indice);
        setEtapaAtualAnalise(EtapaAnaliseTecnicaOutorga.values()[index]);
    }

    @Override
    public void populaBreadCrumb() {
        if (getBreadCrumb() == null || getBreadCrumb().isEmpty()) {
            setBreadCrumb(getEtapasValues());
        }
    }

    @Override
    public String getPapeisOfPessoaFromProcesso(Pessoa participe) {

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

    @Override
    protected List<String> getEtapas() {
        return Arrays.asList(EtapaAnaliseTecnicaOutorga.getNomesDasConstantesFluxoTransferenciaFormatados());
    }

    @Override
    protected List<String> getEtapasValues() {
        return Arrays.asList(EtapaAnaliseTecnicaOutorga.getValoresFluxoTransferencia());
    }

    @Override
    protected EnumSet<EtapaAnaliseTecnicaOutorga> getEtapasValuesSet() {
        return EnumSet.copyOf(Arrays.asList(getEtapasValuesArray()));
    }

    @Override
    protected EtapaAnaliseTecnicaOutorga[] getEtapasValuesArray() {
        return EtapaAnaliseTecnicaOutorga.getValuesFluxoTransferencia();
    }

    @Override
    protected EnumSet<EtapaAnaliseTecnicaOutorga> getEtapasAnaliseTecnicaValuesSet() {
        return EnumSet.of(EtapaAnaliseTecnicaOutorga.DOCUMENTACAO);
    }

    @Override
    public String viewDetail() {

        if (model == null) {
            facesUtil.addErrorMessage(null, "Favor selecionar um item para essa operação.");
            return null;
        }

        setListDeclaracaoUsos(analiseOutorgaBO.findDeclaracaoUsosByProcessoOutorga(model.getProcessoOutorgaRenovacao()));
        setListParticipantes(processoAdministrativoBO.getProcessoAdministrativoParticipes(this.model));
        getListOficioPendencia().clear();
        setListOficioPendencia(oficioPendenciaBO.findAllByProcessoAdministrativoDiferenteSituacao(this.model, EnumSet.of(SituacaoOficioPendencia.ABERTO, SituacaoOficioPendencia.CANCELADO)));
        populaMapPessoaProcessoDocumento();
        carregaDocumentosProcesso(getListDocumentosComplementares());
        List<Pessoa> pessoas = processoAdministrativoBO.getRequerentes(model);
        setPessoaRequerente(processoAdministrativoBO.getRequerente(model));
        getNotificacoesPendencia().clear();
        for (ProcessoAdministrativoPendencia pendencia : processoAdministrativoBO.getPendenciasByProcesso(model)) {
            if (pendencia.getOficio() == null) {
                getNotificacoesPendencia().add(pendencia);
            }
        }

        return getViewDetail();
    }

    public String concluirAnaliseDeOutorga() {
        try {
            validacaoUtil.assertRequired(getTramitacao().getEtapa(), "Próxima Etapa - Preenchimento Obrigatório.");
            validacaoUtil.assertRequired(getTramitacao().getCentroInformacao(), "Próximo Setor - Preenchimento Obrigatório.");

            if (getTramitacao().getEtapa() != null && getTramitacao().getEtapa().getTipoEncaminhamento().equals(TipoEncaminhamentoEtapa.ENCAMINHAMENTO_OBRIGATORIO))
                validacaoUtil.assertRequired(getTramitacao().getTecnico(), "Próximo Responsável - Preenchimento Obrigatório.");

            if (!validacaoUtil.isValid()) {
                return null;
            }
            if (!analiseOutorgaBO.validaPendenciasNaConclusao(model)) {
                facesUtil.addErrorMessage(null, "Não é possível concluir a análise técnica desse Processo de Outorga, pois ainda existem pendências em aberto.");
                return null;
            }

            boolean isDeferido = validaDeferimento();

            analiseOutorgaBO.concluirAnaliseTecnicaOutorga(model, getTramitacao(), getTecnico(), getAnaliseTecnica(), true, isDeferido);

            setAnaliseTecnica(new AnaliseTecnicaOutorga());


            setEtapaAtualAnalise(null);

            FacesUtil.getFlash().setKeepMessages(true);
            facesUtil.addInfoMessage(null, "Operação realizada com sucesso.");

            return viewDefaultRedirect();
        } catch (ProcessoTransferidoEJBException e) {
            this.facesUtil.addErrorMessage(null, e.getMessage());
            return null;
        } catch (SGIException e) {
            this.facesUtil.addMessage(e);
            return null;
        } catch (Exception e) {
            this.facesUtil.addErrorMessage(null, "Ocorreu um erro ao concluir a Analise de Outorga. Favor entrar em contato com o suporte.");
            return null;
        }
    }

    public boolean isRequerente(String nome) {
        if(CodigoPapel.REQUERENTE.name().equals(nome) || CodigoPapel.REQUERENTE.name().concat(" ANTERIOR").equals(nome)) {
            return true;
        }
        return false;
    }

    public Pessoa getPessoaRequerenteAnterior() {
        return processoAdministrativoBO.getRequerente(model);
    }

    @Override
    public String tramitarProcesso() {
        try {
            validacaoUtil.assertRequired(getTramitacao().getEtapa(), "Próxima Etapa - Preenchimento Obrigatório.");
            validacaoUtil.assertRequired(getTramitacao().getCentroInformacao(), "Próximo Setor - Preenchimento Obrigatório.");
            validacaoUtil.assertRequired(getTramitacao().getComentario(), "Texto - Preenchimento Obrigatório.");
            validacaoUtil.assertRequired(getTramitacao().getPublico(), "Deseja exibir o seu Parecer para os Partícipes do Processo? - Preenchimento Obrigatório.");

            if (getTramitacao().getEtapa() != null && getTramitacao().getEtapa().getTipoEncaminhamento().equals(TipoEncaminhamentoEtapa.ENCAMINHAMENTO_OBRIGATORIO))
                validacaoUtil.assertRequired(getTramitacao().getTecnico(), "Próximo Responsável - Preenchimento Obrigatório.");

            if (!validacaoUtil.isValid()) {
                return null;
            }

            analiseOutorgaBO.validarSePortariaFoiEmitida(getTramitacao(), this.model);
            analiseOutorgaBO.validarSePortariaAssinadaEDigitalizadaFoiAnexada(getTramitacao(), this.model);

            analiseOutorgaBO.tramitar(getTramitacao(), this.model);
            setTramitacao(model.getTramitacaoAtual());

            boolean processoRenovadoVoltouParaValidacaoGerencial = validaVoltarProcessoRenovadoParaValidacaoGerencial();

            try {
                if(model.getProcessoOutorgaRenovacao() != null && SituacaoOutorga.INDEFERIDO.equals(model.getSituacaoOutorga())
                        && "Indeferido".equals(getTramitacao().getEtapa().getNome())){
                    if(vencerProcessoPreRequisito(model)) {
                        analiseOutorgaBO.enviaEmailParticipesRenovacaoProcessoIndeferido
                                (model.getProcessoOutorgaRenovacao());
                    }
                } else if(model.getProcessoOutorgaRenovacao() != null && SituacaoOutorga.DEFERIDO.equals(model.getSituacaoOutorga())
                        && "Deferido".equals(getTramitacao().getEtapa().getNome())) {
                    analiseOutorgaBO.enviaEmailParticipesRenovacaoProcessoDeferido
                            (model.getProcessoOutorgaRenovacao());
                }
            } catch (FalhaEnvioEmailException e) {
                e.printStackTrace();
                facesUtil.addWarningMessage(null, e.getMessage());
            }

            model.setPortariasOutorga(getListPortariasOutorgaByProcessoOutorga());
            model.setOutorgaDeclaracoesUso(analiseOutorgaBO.findProcessoOutorgaDeclaracaoUsosByProcessoOutorga(model));

            if(processoRenovadoVoltouParaValidacaoGerencial){
                return facesUtil.redirectToPageWithMessage(viewDefaultRedirect(), "O Processo de Outorga "
                        + model.getProcessoOutorgaRenovacao().getNumero() + " foi tramitado para a etapa Validação Gerencial " +
                        "para a revogação da antiga portaria e reemissão da nova portaria de Outorga!", SGIException.Level.INFO);
            } else {
                return viewDefaultRedirect();
            }

        } catch (Exception ex) {
            facesUtil.addErrorMessage(null, ex.getMessage());
            return null;
        }
    }

    public String viewAnexarPortaria() {
        this.facesUtil.addWarningMessage(null, "Não é possível anexar portaria em um processo de outorga do tipo Renovação.");
        return null;
    }
}

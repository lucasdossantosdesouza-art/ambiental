package br.gov.ms.imasul.siriema.mb;

import br.gov.ms.imasul.siriema.domain.CodigoPapel;
import br.gov.ms.imasul.siriema.domain.EtapaAnaliseTecnicaOutorga;
import br.gov.ms.imasul.siriema.domain.SituacaoOficioPendencia;
import br.gov.ms.imasul.siriema.domain.TipoEncaminhamentoEtapa;
import br.gov.ms.imasul.siriema.entity.AnaliseTecnicaOutorga;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoParticipe;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoPendencia;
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
public class AnaliseTransferenciaOutorgaMB extends BaseAnaliseOutorgaMB {

    @PostConstruct
    public void postConstruct() {
        setDefaultPackage("/outorga/analiseTransferencia/");
    }

    public AnaliseTransferenciaOutorgaMB() {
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
        setPessoaRequerente(processoAdministrativoBO.getRequerenteTransferencia(model));
        setListProcessoOutorgaDocumentos(processoOutorgaBO.getProcessoOutorgaDocumentos(model));
        setListDeclaracaoUsos(analiseOutorgaBO.findDeclaracaoUsosByProcessoOutorga(model.getProcessoOutorgaTransferido()));
        setDeclaracaoUsoAtual(getListDeclaracaoUsos().get(0));
        populaMapPessoaProcessoDocumento();
        carregaDocumentosProcesso(getListDocumentosComplementares());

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

        setListDeclaracaoUsos(analiseOutorgaBO.findDeclaracaoUsosByProcessoOutorga(model.getProcessoOutorgaTransferido()));
        setListParticipantes(processoAdministrativoBO.getProcessoAdministrativoParticipes(this.model));
        getListOficioPendencia().clear();
        setListOficioPendencia(oficioPendenciaBO.findAllByProcessoAdministrativoDiferenteSituacao(this.model, EnumSet.of(SituacaoOficioPendencia.ABERTO, SituacaoOficioPendencia.CANCELADO)));
        populaMapPessoaProcessoDocumento();
        carregaDocumentosProcesso(getListDocumentosComplementares());
        setPessoaRequerente(processoAdministrativoBO.getRequerenteTransferencia(model));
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

    public String viewAnexarPortaria() {
        this.facesUtil.addWarningMessage(null, "Não é possível anexar portaria para um processo de transferência de outorga.");
        return null;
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

            validarSaldoAquiferoEntrega();

            boolean processoTransferidoVoltouParaValidacaoGerencial = validaVoltarProcessoTransferidoParaValidacaoGerencial();

            model.setPortariasOutorga(getListPortariasOutorgaByProcessoOutorga());
            model.setOutorgaDeclaracoesUso(analiseOutorgaBO.findProcessoOutorgaDeclaracaoUsosByProcessoOutorga(model));

            analiseOutorgaBO.alterarSituacaoDURHsParaOutorgado(this.model);

            if (processoTransferidoVoltouParaValidacaoGerencial) {
                return facesUtil.redirectToPageWithMessage(viewDefaultRedirect(), "O Processo de Outorga "
                        + model.getProcessoOutorgaTransferido().getNumero() + " que acaba de ser transferido, foi " +
                        "tramitado de volta para a etapa Validação Gerencial para o Cancelamento e Reemissão da Nova " +
                        "Portaria de Outorga!", SGIException.Level.INFO);
            } else {
                return viewDefaultRedirect();
            }

        } catch (SGIException e) {
            facesUtil.addErrorMessage(null, e.getMessage());
            return null;
        } catch (Exception ex) {
            facesUtil.addErrorMessage(null, ex.getMessage());
            return null;
        }
    }

}

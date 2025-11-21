package br.gov.ms.imasul.siriema.mb;

import br.gov.ms.imasul.siriema.bo.*;
import br.gov.ms.imasul.siriema.domain.SituacaoProcessoDocumento;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.util.FacesUtil;

import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;
import java.util.*;


@Named
@ConversationScoped
public class PendenciaProcessoMB extends BaseMB<PendenciaProcesso> {

    @Inject
    private FacesUtil facesUtil;

    @Inject
    private PendenciaProcessoBO pendenciaProcessoBO;

    @Inject
    private ProcessoBO processoBO;

    @Inject
    private CacheBO cacheBO;

    @Inject
    private SecurityMB security;

    @Inject
    private ProcessoAmbientalMB processoAmbientalMB;

    @EJB
    private IEtapaBO etapaBO;


    private List<PendenciaProcesso> pendenciasProcesso;
    private List<ProcessoDocumento> processosDocumento;
    private Map<PessoaProcesso, List<ProcessoDocumento>> mapParticipesDocumento = new HashMap<PessoaProcesso, List<ProcessoDocumento>>();
    private Processo processo;
    private Integer processoID;
    private CentroInformacao setorSelected;
    private Etapa etapa;

    private static final String PRE_PROCESSO = "PRÉ-PROCESSO";
    private static final String RESOLVIDA = "RESOLVIDA";
    private static final String RESPONDIDA = "RESPONDIDA";
    private final static String ABERTA ="ABERTA";
    private final static String CANCELADA ="CANCELADA";

    private static final String CA_COMUNICADO_DE_ATIVIDADE = "CA - COMUNICADO DE ATIVIDADE";
    private static final String ETAPA_UNICA = "Etapa Única";
    private static final String INF_INFORMATIVO = "INF - INFORMATIVO";

    @PostConstruct
    public void initialize() {
        model = new PendenciaProcesso();
        pendenciasProcesso = new ArrayList<>();
    }

    public void preRenderValidaPendenciaProcesso() {

        pendenciasProcesso = pendenciaProcessoBO.findPendenciaByProcesso(processoID);
        processo = processoBO.findById(Processo.class, processoID);

        if (pendenciasProcesso != null && !pendenciasProcesso.isEmpty()) {

            if (!isPendenciaAberta()){
                notificacaoLegado("Não existe Pendência Aberta para ser Resolvida", SGIException.Level.INFO);
                return;
            }

            if (isPendenciaResolvida()){
                notificacaoLegado("Essa Pendência já se encontra resolvida", SGIException.Level.INFO);
                return;
            }

            if (isProcessoFormado() && hasPendenciaAbertaOrRespondida()){
                getLastValueAndSetPendendiaForRespondida();
                formarProcessoAposResolverPendencia();
                cacheBO.clearCache();
                notificacaoLegado("Parabéns! Você nos informou que a pendência foi resolvida! Agora o PROCESSO retornará para a pauta do técnico validar os dados corrigidos e continuar a Análise Técnica.",SGIException.Level.INFO);
                return;

            }

            if (validaPreProcesso()){
                alteraSituacaoPendencia();
                cacheBO.clearCache();
                notificacaoLegado("Parabéns! Você nos informou que a Pendência foi resolvida! Agora o PRÉ-PROCESSO retornará para a pauta do técnico validar os dados corrigidos e proceder a Formalização.", SGIException.Level.INFO);
                return;
           }

        }else {
            notificacaoLegado("Não há pendência Aberta para esse Processo. ", SGIException.Level.ERROR);
            return;
        }
    }

    private void alteraSituacaoPendencia() {
        if (pendenciasProcesso != null && !pendenciasProcesso.isEmpty()){
            Iterator<PendenciaProcesso> pendenciaProcessoIterator = pendenciasProcesso.iterator();
            while (pendenciaProcessoIterator.hasNext()){
                PendenciaProcesso pendenciaProcesso = pendenciaProcessoIterator.next();
                pendenciaProcesso.setStatus(PendenciaProcesso.RESOLVIDA);
                pendenciaProcesso.setData(new Date());
                pendenciaProcesso = pendenciaProcessoBO.save(pendenciaProcesso);
            }
        }
    }

    private void getLastValueAndSetPendendiaForRespondida() {
        if (pendenciasProcesso != null && !pendenciasProcesso.isEmpty()){
            List<PendenciaProcesso> pendencias = findLastPendenciaByProcesso();
            for (PendenciaProcesso pendenciaProcesso : pendencias) {
                if (!CANCELADA.equals(pendenciaProcesso.getNomeStatus())){
                    pendenciaProcesso.setStatus(PendenciaProcesso.RESOLVIDA);
                    pendenciaProcessoBO.save(pendenciaProcesso);
                }
            }
            getUltimaPendenciaESetaSituacaoParaRespondida();
        }
    }

    private void getUltimaPendenciaESetaSituacaoParaRespondida() {
        PendenciaProcesso pendenciaRespondida = findPendenciaByProcessoAndOrderByPkPendenciaProcesso();
        if (pendenciaRespondida != null){
            pendenciaRespondida.setStatus(PendenciaProcesso.RESPONDIDA);
            pendenciaProcessoBO.save(pendenciaRespondida);
        }
    }

    private PendenciaProcesso findPendenciaByProcessoAndOrderByPkPendenciaProcesso() {
        return pendenciaProcessoBO.findPendenciaByProcessoAndOrderByPkPendenciaProcesso(processo.getPkProcesso());
    }

    private List<PendenciaProcesso> findLastPendenciaByProcesso() {
        return pendenciaProcessoBO.findLastPendenciaByProcesso(processo.getPkProcesso(), Arrays.asList(PendenciaProcesso.ABERTA, PendenciaProcesso.RESPONDIDA));
    }


    private void formarProcessoAposResolverPendencia() {
        pendenciaProcessoBO.updateInformacoesProcessoDocumento(processo.getPkProcesso());

        PendenciaProcesso tecnico = pendenciaProcessoBO.findLastPendenciaByProcessoAndStatusPendencias(processo.getPkProcesso(), Arrays.asList(PendenciaProcesso.RESPONDIDA));

        if (!isEtapaUnica() && !isInformativo() && !isComunicadoDeAtividade()){
            etapa = etapaBO.findEtapaAnaliseTecnica();
        }else {
            etapa = processo.getCaminho().getEtapa();
        }

        pendenciaProcessoBO.buildTramitar(processo, tecnico, etapa, FacesUtil.getRemoteAddr());
    }

    private boolean isEtapaUnica() {
        return ETAPA_UNICA.equals(processo.getCaminho().getEtapa().getNome());
    }

    private boolean isInformativo() {
        return INF_INFORMATIVO.equals(processo.getTipoProcesso().getNome());
    }

    private boolean isComunicadoDeAtividade() {
        return CA_COMUNICADO_DE_ATIVIDADE.equals(processo.getTipoProcesso().getNome());
    }


    private boolean isPendenciaResolvida() {
        if (pendenciasProcesso != null) {
            for (PendenciaProcesso pendenciaProcesso : pendenciasProcesso) {
                if (!RESOLVIDA.contains(pendenciaProcesso.getNomeStatus())){
                    return false;
                }
            }
        }
        return true;
    }
    private boolean isPendenciaAberta() {
        if (pendenciasProcesso != null) {
            for (PendenciaProcesso pendenciaProcesso : pendenciasProcesso) {
                if (ABERTA.contains(pendenciaProcesso.getNomeStatus())){
                    return true;
                }
            }
        }
        return false;
    }


    private void notificacaoLegado(String message, SGIException.Level level ) {
        facesUtil.addLegacyMessage(message, level);
        FacesUtil.getNavigationHandler().performNavigation("/jsp/core/CloseWindow.jsp");
    }

    private boolean validaPreProcesso() {
        return PRE_PROCESSO.equals(processo.getCaminho().getEtapa().getNome());
    }

    private boolean isProcessoFormado() {
        return !PRE_PROCESSO.equals(processo.getCaminho().getEtapa().getNome());
    }

    private boolean hasPendenciaAbertaOrRespondida() {
        if (pendenciasProcesso != null && !pendenciasProcesso.isEmpty()){
            for (PendenciaProcesso pendenciaProcesso : pendenciasProcesso ) {
                if (RESPONDIDA.contains(pendenciaProcesso.getNomeStatus())
                        || ABERTA.contains(pendenciaProcesso.getNomeStatus()));
                return true;
            }
        }
        return false;
    }

    public PendenciaProcesso getModel() {
        return model;
    }

    public void setModel(PendenciaProcesso model) {
        this.model = model;
    }

    public Integer getProcessoID() {
        return processoID;
    }

    public void setProcessoID(Integer processoID) {
        this.processoID = processoID;
    }

    public List<PendenciaProcesso> getPendenciaProcesso() {
        return pendenciasProcesso;
    }

    public void setPendenciaProcesso(List<PendenciaProcesso> pendenciaProcesso) {
        this.pendenciasProcesso = pendenciaProcesso;
    }

    public Processo getProcesso() {
        return processo;
    }

    public void setProcesso(Processo processo) {
        this.processo = processo;
    }

    public Etapa getEtapa(){
        return etapa;
    }

    public SecurityMB getSecurity() {
        return security;
    }

    public void setSecurity(SecurityMB security) {
        this.security = security;
    }

    public ProcessoAmbientalMB getProcessoAmbientalMB() {
        return processoAmbientalMB;
    }

    public void setProcessoAmbientalMB(ProcessoAmbientalMB processoAmbientalMB) {
        this.processoAmbientalMB = processoAmbientalMB;
    }

    public CentroInformacao getSetorSelected() {
        return setorSelected;
    }

    public void setSetorSelected(CentroInformacao setorSelected) {
        this.setorSelected = setorSelected;
    }

    public List<PendenciaProcesso> getPendenciasProcesso() {
        return pendenciasProcesso;
    }

    public void setPendenciasProcesso(List<PendenciaProcesso> pendenciasProcesso) {
        this.pendenciasProcesso = pendenciasProcesso;
    }

    public List<ProcessoDocumento> getProcessosDocumento() {
        return processosDocumento;
    }

    public void setProcessosDocumento(List<ProcessoDocumento> processosDocumento) {
        this.processosDocumento = processosDocumento;
    }

    public Map<PessoaProcesso, List<ProcessoDocumento>> getMapParticipesDocumento() {
        return mapParticipesDocumento;
    }

    public void setMapParticipesDocumento(Map<PessoaProcesso, List<ProcessoDocumento>> mapParticipesDocumento) {
        this.mapParticipesDocumento = mapParticipesDocumento;
    }

    public void setEtapa(Etapa etapa) {
        this.etapa = etapa;
    }
}

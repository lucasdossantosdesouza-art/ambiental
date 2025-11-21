package br.gov.ms.imasul.siriema.bo;

import br.com.common.util.logger.Logger;
import br.com.nexen.xfweb.mail.XMail;
import br.gov.ms.imasul.siriema.annotation.PessoaLoggedIn;
import br.gov.ms.imasul.siriema.client.Imp.BlockchainOutorgaServiceClientImp;
import br.gov.ms.imasul.siriema.client.imp.OutorgaServiceClientImp;
import br.gov.ms.imasul.siriema.dao.OutorgaDAO;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.dto.CalculoDisHidricaDTO;
import br.gov.ms.imasul.siriema.dto.request.blockchain.AnaliseTecnicaOutorgaRequestDTO;
import br.gov.ms.imasul.siriema.dto.request.blockchain.*;
import br.gov.ms.imasul.siriema.dto.response.blockchain.BlockchainResponseDTO;
import br.gov.ms.imasul.siriema.dto.response.blockchain.historico.HistoricoBlockchain;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.exception.FalhaEnvioEmailException;
import br.gov.ms.imasul.siriema.gis.rio.bo.ArvoreRioBO;
import br.gov.ms.imasul.siriema.gis.rio.repository.CalculoDispHidricaRepository;
import br.gov.ms.imasul.siriema.mail.MailSenderUtil;
import br.gov.ms.imasul.siriema.model.CoordenadaDMS;
import br.gov.ms.imasul.siriema.repository.FormularioOutorgaCNAR40Repository;
import br.gov.ms.imasul.siriema.repository.PendenciaAnaliseTecnicaOutorgaRepository;
import br.gov.ms.imasul.siriema.util.*;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.dao.query.DefaultSorting;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.dao.query.QuerySorting;
import br.gov.ms.sgi.crud.entity.IBaseEntity;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;
import br.gov.ms.sgi.crud.exception.SGIInfoException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;
import com.lowagie.text.pdf.codec.Base64;
import com.vividsolutions.jts.geom.Geometry;
import org.apache.commons.collections.CollectionUtils;
import org.codehaus.jackson.map.ObjectMapper;
import org.opengis.feature.Feature;
import org.springframework.beans.factory.annotation.Autowired;

import javax.ejb.*;
import javax.enterprise.inject.Default;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.persistence.*;
import javax.validation.ConstraintViolationException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.*;

import static br.gov.ms.imasul.siriema.domain.UnidadeVazao.METROS_CUBICOS_POR_HORA;
import static br.gov.ms.imasul.siriema.util.SetupDateUtil.*;

/**
 *
 */
@Default
@Stateless(name = "AnaliseOutorgaBO")
@Local(IAnaliseOutorgaBO.class)
public class AnaliseOutorgaBO extends BaseBO<Outorga> implements IAnaliseOutorgaBO {

    @EJB
    IProcessoAdministrativoDocumentoBO processoAdministrativoDocumentoBO;
    @EJB
    IProcessoAdministrativoBO processoAdministrativoBO;
    @EJB
    IOficioPendenciaBO oficioPendenciaBO;
    @EJB
    //IBaseBO<AnaliseTecnicaOutorga> analiseTecnicaOutorgaBO;
    IAnaliseTecnicaOutorgaBO analiseTecnicaOutorgaBO;
    @EJB
    ITecnicoBO tecnicoBO;
    @EJB
    ICentroInformacaoBO centroInformacaoBO;
    @EJB
    IBaseBO<CorpoDaguaMunicipio> corpoDaguaMunicipioBO;
    @EJB
    IProcessoAdministrativoPendenciaBO processoAdministrativoPendenciaBO;
    @EJB
    IBaseBO<CondicionanteEspecificaAnaliseTecnicaOutorga> condicionanteEspecificaAnaliseBO;
    @EJB
    IBaseBO<ProcessoOutorgaDeclaracaoUso> processoOutorgaDeclaracaoUsoBO;
    @EJB
    IBaseBO<MemoriaCalculoCaptacaoSubterranea> memoriaCalculoCaptacaoSubterraneaBO;
    @EJB
    IBaseBO<DebitoAquifero> debitoAquiferoBO;
    @EJB
    IBaseBO<MemoriaCalculoCaptacaoSuperficial> memoriaCalculoCaptacaoSuperficialBO;
    @EJB
    IBaseBO<MemoriaCalculoBarramento> memoriaCalculoBarramentoBO;
    @EJB
    IBaseBO<MemoriaCalculoLancamento> memoriaCalculoLancamentoBO;
    @EJB
    ICorpoDaguaBO corpoDaguaBO;
    @EJB
    ITipoCorpoDaguaBO tipoCorpoDaguaBO;
    @EJB
    IProcessoOutorgaBO processoOutorgaBO;
    @EJB
    OutorgaDAO dao;
    @EJB
    IDeclaracaoUsoBO declaracaoUsoBO;
    @EJB
    IBaseBO<DeclaracaoUsoImpeditivaCalculoAjusante> declaracaoUsoImpeditivaCalculoAjusanteBO;

    @EJB
    IRetificacaoOutorgaBO retificacaoOutorgaBO;
    @EJB
    IRetificacaoCEURHBO retificacaoCEURHBO;
    @EJB
    IRetificacaoProcessoAdministrativoDocumentoBO retificacaoProcessoAdministrativoDocumentoBO;
    @EJB
    IPortariaOutorgaBO portariaOutorgaBO;
    @EJB
    ITramitacaoBO tramitacaoBO;

    @Inject
    GeoUtil geoUtil;
    @Inject
    @PessoaLoggedIn
    IPessoa pessoaLoggedIn;
    @Inject
    PapelBO papelBO;

    @Autowired
    private EntityManager entityManager;

    List<Integer> pontosCoordenada = new ArrayList<Integer>();
    List<Integer> pontosCorpoDagua = new ArrayList<Integer>();

    public static final Logger logger = Logger.getLogger(AnaliseOutorgaBO.class);
    public static final Logger loggerAquifero = Logger.getLogger("SaldoAquiferoLog");

    @Override
    public List<AnaliseTecnicaOutorga> getAnaliseTecnicaOutorgas(Outorga model) throws SGIException {
        try {
            return dao.<AnaliseTecnicaOutorga>runNamedQuery("AnaliseTecnicaOutorga.findAllByOutorga")
                    .setParam("outorga", model).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public List<MemoriaCalculoEmpreendimento> getMemoriaCalculoEmpreendimentoOutorgas(Outorga model) throws SGIException {
        try {
            return dao.<MemoriaCalculoEmpreendimento>runNamedQuery("MemoriaCalculoEmpreendimento.findAllByOutorga")
                    .setParam("outorga", model).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public List<AnaliseTecnicaOutorga> findAnalisesTecnicaByOutorgaAndEtapas(Outorga model, EnumSet<EtapaAnaliseTecnicaOutorga> etapas)
            throws SGIException {
        try {
            return dao.<AnaliseTecnicaOutorga>runNamedQuery("AnaliseTecnicaOutorga.findAllByOutorgaAndEtapas")
                    .setParam("outorga", model)
                    .setParam("etapas", etapas).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public AnaliseTecnicaOutorga findJustificativaDeferimentoByNumero(Outorga model)
            throws SGIException {
        try {
            return dao.<AnaliseTecnicaOutorga>runNamedQuery("AnaliseTecnicaOutorga.findJustificativaDeferimentoByNumero")
                    .setParam("outorga", model)
                    .getSingleResult();
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public void validaAssumir(Outorga model, PessoaFisica tecnicoLogado) throws SGIException {
        try {
            List<Outorga> listMinhaPauta =
                    findMinhaPauta(tecnicoLogado, false, new DefaultSorting(), new DefaultPaging());

            if (listMinhaPauta.size() >= 10) {
                throw new Exception("A sua Pauta já possui Processos para análise, "
                        + "eles devem ser analisados para que possa assumir um novo.");
            }

            processoAdministrativoBO.validaAssumir(model, tecnicoLogado);
        } catch (Exception e) {
            throw new SGIInfoException(e.getMessage());
        }
    }

    @Override
    public void assumir(Outorga model, PessoaFisica tecnico) throws SGIException {
        try {
            processoAdministrativoBO.assumir(model, tecnico);
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public void validaReter(Outorga model, PessoaFisica tecnicoLogado) throws SGIException {
        try {
            processoAdministrativoBO.validaReter(model, tecnicoLogado);
        } catch (Exception e) {
            throw new SGIInfoException(e.getMessage());
        }
    }

    @Override
    public void reter(Tramitacao tramitacaoNova, Outorga model, PessoaFisica tecnicoLogado) throws SGIException {
        try {
            processoAdministrativoBO.reter(tramitacaoNova, model, tecnicoLogado);
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public void validaTramitar(Outorga model, PessoaFisica tecnicoLogado) throws SGIException {
        try {
            processoAdministrativoBO.validaTramitar(model, tecnicoLogado);
        } catch (Exception e) {
            throw new SGIInfoException(e.getMessage());
        }
    }

    @Override
    public void tramitar(Tramitacao tramitacaoNova, Outorga model) throws SGIException {
        try {
            processoAdministrativoBO.tramitar(tramitacaoNova, model);
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public void tramitarSomenteProcessosOutorga(Tramitacao tramitacaoNova, Outorga model) throws SGIException {
        try {
            processoAdministrativoBO.tramitarSomenteProcessosOutorga(tramitacaoNova, model);
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public void validaFormar(Outorga model) throws SGIException {
        try {
            processoAdministrativoBO.validaFormar(model);
        } catch (Exception e) {
            throw new SGIInfoException(e.getMessage());
        }
    }

    @Override
    public void formar(Outorga model, CentroInformacao setor, PessoaFisica tecnicoLogado, Etapa etapa, List<ProcessoAdministrativoDocumento> documentosAnexo,
                       Map<ProcessoAdministrativoParticipe, List<ProcessoAdministrativoDocumento>> mapDocumentosParticipe) throws SGIException {
        try {
            for (ProcessoAdministrativoDocumento pad : documentosAnexo) {
                processoAdministrativoDocumentoBO.save(pad);
            }

            for (ProcessoAdministrativoParticipe key : mapDocumentosParticipe.keySet()) {
                for (ProcessoAdministrativoDocumento pad : mapDocumentosParticipe.get(key)) {
                    processoAdministrativoDocumentoBO.save(pad);
                }
            }

            processoAdministrativoBO.formar(model, setor, tecnicoLogado, etapa);
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public void recusarFormar(Outorga model, String motivoRecusa, PessoaFisica tecnicoLogado) throws SGIException, FalhaEnvioEmailException {
        try {
            model.setSituacaoOutorga(SituacaoOutorga.RECUSADO);
            processoAdministrativoBO.recusarFormar(model, motivoRecusa, tecnicoLogado);

            enviaEmailParticipes(model.getProcessoAdministrativoParticipes(), model, "outorga/templates/pendenciaformar.html");

        } catch (FalhaEnvioEmailException e) {
            throw new FalhaEnvioEmailException("Não foi possível enviar e-mail. Favor contactar o administrador do sistema.");
        } catch (Exception e) {
            throw new SGIErrorException("Não foi possível formar o processo. Favor contactar o administrador do sistema.");
        }
    }

    @Override
    public OficioPendencia receberAR(OficioPendencia oficio, PessoaFisica tecnico) throws SGIException {
        try {

            Outorga outorga = (Outorga) oficio.getProcessoAdministrativo();
            oficio.setDataRecebimento(oficio.getDataRecebimentoAR());
            oficio.setProcessoAdministrativo(super.save(outorga));
            oficio = processoAdministrativoBO.receberAR(oficio, tecnico);
            return oficio;
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public List<Outorga> findMinhaPauta(Pessoa tecnico, boolean permissaoPortaria, QuerySorting sorting, QueryPaging paging) throws SGIException {

        try {
            List<Outorga> outorgas = dao.<Outorga>createNamedQuery("Outorga.findMinhaPauta", Outorga.class, paging)
                    .setParameter("situacaoOutorga", permissaoPortaria ? EnumSet.of(SituacaoOutorga.DEFERIDO, SituacaoOutorga.INDEFERIDO, SituacaoOutorga.CRIADO) : EnumSet.of(SituacaoOutorga.CRIADO))
                    .setParameter("situacaoProcesso", SituacaoProcesso.ATIVO)
                    .setParameter("tecnico", tecnico)
                    .getResultList();
            for (Outorga outorga : outorgas) {
                outorga.setTemLicencaAssinada(portariaOutorgaBO.temPortariaAssinadaEmitidaPorOutorga(outorga));
            }
            return outorgas;

        } catch (SGIException e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public List<Outorga> findPautaGeral(Pessoa tecnico, CentroInformacao centroInformacao, QuerySorting sorting, QueryPaging paging) throws SGIException {

        List<CentroInformacao> centrosInformacao = centroInformacaoBO.getCentrosInformacaoByGruposDoTecnico(tecnico);
        if (!centrosInformacao.isEmpty()) {
            centrosInformacao.remove(centroInformacao);
        }
        centrosInformacao.add(centroInformacao);

        String sql = " Select o From Outorga o join o.tipoProcesso tpa " +
                " join TipoProcessoOutorga tpo on tpa.id = tpo.id " +
                " Where o.tramitacaoAtual.tecnico is null " +
                " And o.tramitacaoAtual.centroInformacao IN :centrosInformacao " +
                " Order by tpo.prioridadeOrdenacao, o.dataFormacao";

        TypedQuery<Outorga> query = dao.createQuery(sql, Outorga.class, paging);
        return query.setParameter("centrosInformacao", centrosInformacao).getResultList();
    }

    /**
     * Gera uma lista composta de 2 sub-listas:
     * 1 - Outorgas com alguma DURH que tem data de envio no período de publicação do edital (19/08/2014) mais 90 dias,
     * ordenadas por data de envio da declaração de uso mais antiga.
     * 2 - Outorgas com a data de envio aplicada esse período ordenadas por data de envio da declaração de uso mais antiga.
     *
     * @param listOutorgas
     * @return
     */
    @SuppressWarnings("unused")
    private List<Outorga> splitEdital(List<Outorga> listOutorgas) {

        List<Outorga> outorgasEdital = new ArrayList<Outorga>();
        List<Outorga> outorgasNaoEdital = new ArrayList<Outorga>();
        for (Outorga outorga : listOutorgas) {
            if (validaDURHsOutorga(outorga)) {
                outorgasEdital.add(outorga);
            } else {
                outorgasNaoEdital.add(outorga);
            }
        }
        Collections.sort(outorgasEdital, new OutorgaDURHComparator(dao));
        Collections.sort(outorgasNaoEdital, new OutorgaDURHComparator(dao));
        outorgasEdital.addAll(outorgasNaoEdital);
        return outorgasEdital;
    }

    /**
     * Verifica se a outorga satisfaz as condições de publicação durante o período do edital
     *
     * @param outorga
     * @return
     */
    private boolean validaDURHsOutorga(Outorga outorga) {
        // Pega as declaracoes de uso daquele Processo Outorga
        List<ProcessoOutorgaDeclaracaoUso> processosOutorgaDeclaracaoUso = dao
                .<ProcessoOutorgaDeclaracaoUso>runNamedQuery("ProcessoOutorgaDeclaracaoUso.findAllByProcessoOutorga")
                .setParam("processoOutorga", outorga).getResultList();
        for (ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso : processosOutorgaDeclaracaoUso) {
            DeclaracaoUso declaracaoUso = processoOutorgaDeclaracaoUso.getDeclaracaoUso();
            boolean licenca = false;
            boolean dataEnvio = false;
            boolean usaAgua = declaracaoUso.getPontoInterferencia().getUsaAgua();
            // Verifica se a licença existe
            if (EnumSet.of(PossuiLicensaAutorizacao.SIM,
                    PossuiLicensaAutorizacao.ISENTO).contains(
                    declaracaoUso.getPontoInterferencia().getPossuiLicensaAutorizacao())) {
                licenca = true;
            }
            // Verifica se a data de envio foi efetuado durante o período
            // de publicação do edital (19/08/2014 mais 90 dias)

            Calendar c = new GregorianCalendar();
            c.set(Calendar.HOUR, 0);
            c.set(Calendar.MINUTE, 0);
            c.set(Calendar.SECOND, 0);
            c.set(Calendar.MILLISECOND, 0);
            c.set(2014, Calendar.AUGUST, 19);
            c.add(Calendar.DAY_OF_MONTH, 90);
            if (declaracaoUso.getDataEnvio().before(c.getTime())) {
                dataEnvio = true;
            }
            if (!licenca || !dataEnvio || !usaAgua) {
                return false;
            }
        }
        return true;
    }

    private Map<String, Object> filterPautaGeral(CentroInformacao centroInformacao) {
        Map<String, Object> filters = new HashMap<String, Object>();
        filters.put("tramitacaoAtual.centroInformacao", centroInformacao);
        filters.put("tramitacaoAtual.tecnico", null);
        return filters;
    }

    @Override
    public Long getRowCountMinhaPauta(Pessoa tecnico, boolean permissaoPortaria) throws SGIException {
        Map<String, Object> filters = filterMinhaPauta(tecnico, permissaoPortaria);

        return dao.countAllByFilter(Outorga.class, filters);
    }

    private Map<String, Object> filterMinhaPauta(Pessoa tecnico, boolean permissaoPortaria) {
        Map<String, Object> filters = new HashMap<String, Object>();
        filters.put("tramitacaoAtual.tecnico", tecnico);
        filters.put("situacaoOutorga", permissaoPortaria ?
                EnumSet.of(SituacaoOutorga.DEFERIDO, SituacaoOutorga.INDEFERIDO, SituacaoOutorga.CRIADO) :
                EnumSet.of(SituacaoOutorga.CRIADO));
        filters.put("situacaoProcesso", SituacaoProcesso.ATIVO);
        return filters;
    }

    @Override
    public Long getRowCountPautaGeral(CentroInformacao centroInformacao) throws SGIException {
        Map<String, Object> filters = filterPautaGeral(centroInformacao);

        return dao.countAllByFilter(Outorga.class, filters);
    }

    @Override
    public List<Outorga> findPreProcesso(QuerySorting sorting,
                                         QueryPaging paging) throws SGIException {
        try {

            String sqlDataEnvioAntiga = "(Select min(podu.declaracaoUso.dataEnvio) "
                    + " from ProcessoOutorgaDeclaracaoUso podu"
                    + "	where podu.processoOutorga = o)";

            // Busca outorgas com DURhs ordenadas pela data de envio mais antiga
            String sql = "Select o, " + sqlDataEnvioAntiga + " as dataEnvioAntiga From Outorga o join o.tipoProcesso tpa "
                    + " Where o.situacaoOutorga = :situacaoOutorga"
                    + " And (o.situacaoPagamentoProcesso = br.gov.ms.imasul.siriema.domain.SituacaoPagamentoProcesso.PAGO"
                    + " Or o.situacaoPagamentoProcesso = br.gov.ms.imasul.siriema.domain.SituacaoPagamentoProcesso.ISENTO)"
                    + " And o.situacaoProcesso = :situacaoProcesso"
                    + " And NOT EXISTS("
                    + "Select pap From ProcessoAdministrativoPendencia pap Where pap.processoAdministrativo = o"
                    + " And pap.situacao = :situacaoPendencia)"
                    + " Order by case tpa.sigla when 'TRANSF' then tpa.id else 1 end desc, dataEnvioAntiga";

            TypedQuery<Object> query = dao.createObjectQuery(sql, Object.class, paging);

            // Lista com as Outorgas a serem ordenadas
            List<Object> resultQueryOutorgas = query
                    .setParameter("situacaoOutorga", SituacaoOutorga.CRIADO)
                    .setParameter("situacaoProcesso", SituacaoProcesso.PRE_PROCESSO)
                    .setParameter("situacaoPendencia", SituacaoPendencia.ABERTA)
                    .getResultList();

            // Converte o resultado da query de lista de Object[] para lista de Outorga
            List<Outorga> outorgaList = new ArrayList<Outorga>();
            for (Object obj : resultQueryOutorgas) {
                Object objOutorga = ((Object[]) obj)[0];
                Outorga outorga = (Outorga) objOutorga;
                outorgaList.add(outorga);
            }

            return outorgaList;

        } catch (SGIException e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public Long getRowCountPreProcesso() throws SGIException {
        return (long) findPreProcesso(new DefaultSorting(), new DefaultPaging())
                .size();
    }

    @Override
    public List<Outorga> findPendenteAR(int startingAt, int maxPerPage)
            throws SGIException {
        try {

            List<Outorga> listOutorga = dao
                    .<Outorga>runNamedQuery("Outorga.findAllPendenteAR")
                    .setParam("situacaoOficio", SituacaoOficioPendencia.ENVIADO)
                    .setParam("situacaoOutorga", SituacaoOutorga.PENDENTE)
                    .setParam("situacaoProcesso", SituacaoProcesso.PRE_PROCESSO)
                    .getResultList();

            List<Outorga> listPendenteAR = getlistPendenteAR(listOutorga);

            if (listPendenteAR != null && listPendenteAR.size() > maxPerPage) {
                return listPendenteAR.subList(startingAt, Math.min(listPendenteAR.size(), (maxPerPage + startingAt)));
            }

            return listPendenteAR;
        } catch (SGIException e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    private List<Outorga> getlistPendenteAR(List<Outorga> listOutorga) {
        List<Outorga> listPendenteAR = new ArrayList<Outorga>();
        List<OficioPendencia> oficios = new ArrayList<OficioPendencia>();

        for (Outorga outorga : listOutorga) {
            oficios = oficioPendenciaBO.findAllByProcessoAdministrativo(outorga);
            for (OficioPendencia oficio : oficios) {
                if (oficio.getDataEnvio() != null && outorga.getTipoProcesso() != null
                        && outorga.getTipoProcesso().getPrazoConfirmacaoEmail() != null
                        && !SituacaoProcesso.PRE_PROCESSO.equals(outorga.getSituacaoProcesso())) {
                    if (DateUtil.compare(DateUtil.add(oficio.getDataEnvio(), outorga.getTipoProcesso().getPrazoConfirmacaoEmail(), Calendar.DAY_OF_YEAR), new Date()) < 0) {
                        if (!listPendenteAR.contains(outorga)) {
                            listPendenteAR.add(outorga);
                        }
                    }
                }
            }
        }

        List<Outorga> outorgasCanceladas = processoOutorgaBO.findAllBySituacao(SituacaoOutorga.CANCELADO);
        for (Outorga outorga : outorgasCanceladas) {
            OficioPendencia oficioPendencia = oficioPendenciaBO.findLastByProcessoAdministrativo(outorga);
            if (outorga.getDataCancelamento() != null && oficioPendencia != null
                    && !SituacaoProcesso.PRE_PROCESSO.equals(outorga.getSituacaoProcesso())) {
                if (outorga.getDataConfirmacaoCancelamento() == null) {
                    Integer prazoConfirmacao = outorga.getTipoProcesso().getPrazoConfirmacaoEmail();
                    if (DateUtil.compare(DateUtil.add(outorga.getDataCancelamento(), prazoConfirmacao, Calendar.DAY_OF_MONTH), new Date()) < 0) {
                        listPendenteAR.add(outorga);
                    }
                }
            }
        }

        return listPendenteAR;
    }

    private void enviaEmailParticipes(List<ProcessoAdministrativoParticipe> participes, Outorga model, String path) throws FalhaEnvioEmailException {
        for (ProcessoAdministrativoParticipe participe : participes) {
            enviaEmail(participe.getPessoa(), model, path);
        }
    }

    private void enviaEmail(Pessoa pessoa, Outorga model, String path) throws FalhaEnvioEmailException {
        try {
            MailSenderUtil mail = new MailSenderUtil("", "");

            String messageTemplate = mail.templateFromFile(path);

            Map<String, Object> map = new HashMap<String, Object>();
            map.put("PESSOA.NOME", pessoa.getNomePessoa());
            map.put("OUTORGA.NUMERO", model.getNumero().toString());
            map.put("PESSOA.EMAIL", pessoa.getEmail());
            map.put("SERVER.HOST", mail.getHostName());

            // Prepara o texto e template do e-mail
            String messageBody = XMail.transformMailTemplate(messageTemplate, map);

            mail.addEmail(pessoa.getEmail());
            mail.setSubject("ÓRGÃO AMBIENTAL - OUTORGA");
            mail.setMessage(messageBody);
            mail.send();
        } catch (Exception e) {
            e.printStackTrace();
            throw new FalhaEnvioEmailException(
                    "Ocorreu um erro durante o envio do e-mail de confirmação para o endereço "
                            + "<" + (pessoa != null ? pessoa.getEmail() : "INCORRETO") + "> .");
        }
    }

    @Override
    public List<Fluxo> findFluxos() throws SGIException {
        Map<String, Object> filters = new HashMap<String, Object>();
        filters.put("categoria", CategoriaProcessoAdministrativo.OUTORGA);

        List<TipoProcessoAdministrativo> listTipoProcessoAdministrativo =
                dao.findAllByFilter(TipoProcessoAdministrativo.class, filters, new DefaultSorting(), new DefaultPaging());
        List<Fluxo> listFluxos = new ArrayList<Fluxo>();

        for (TipoProcessoAdministrativo tpa : listTipoProcessoAdministrativo) {
            if (tpa.getFluxo() != null && !listFluxos.contains(tpa.getFluxo())) {
                listFluxos.add(tpa.getFluxo());
            }
        }

        return listFluxos;
    }

    @Override
    public List<Outorga> findFiltered(Class<Outorga> clazz, Map<String, Object> filters, QuerySorting sorting, QueryPaging paging) throws ClassNotFoundException {
        try {

            String sql = "SELECT obj FROM Outorga obj WHERE 1 = 1 ";

            /**
             *  Itera o HashMap para a criação do sql com as cláusulas de filtro.
             */

            sql += getSqlFiltered(filters);

            if (!sorting.isEmpty()) {
                sql += " Order By ";
                sql += sorting.orderBy("obj");
            }

            TypedQuery<Outorga> query = dao.createQuery(sql, Outorga.class, paging);

            setParameterFiltered(filters, query);

            return query.getResultList();
        } catch (SGIException e) {
            logger.error(e);
        }
        return null;
    }


    @Override
    public Long getRowCountFiltered(Map<String, Object> filters,
                                    Class<Outorga> clazz) throws ClassNotFoundException {

        try {

            String sql = "SELECT count(obj) FROM Outorga obj WHERE 1 = 1 ";

            sql += getSqlFiltered(filters);

            Query query = dao.createQuery(sql);

            setParameterFiltered(filters, query);

            return (Long) query.getSingleResult();
        } catch (SGIException e) {
            logger.debug(e);
        }
        return null;
    }

    private String getSqlFiltered(Map<String, Object> filters) {
        String sql = "";
        for (Map.Entry<String, Object> filter : filters.entrySet()) {
            if (filter.getValue() != null && filter.getValue() != "") {
                boolean emissaoPortariaPreenchido = false;
                boolean vencimentoPortariaPreenchido = false;

                String attName = filter.getKey();
                String paramName = ":" + attName.replace(".", "");
                Object value = filter.getValue();

                if (attName.equals("pessoa.numeroIdentificacao")) {
                    sql += " AND EXISTS (SELECT pap FROM ProcessoAdministrativoParticipe pap WHERE pap.processoAdministrativo = obj AND pap." + attName + " = " + paramName + ")";
                } else if (attName.equals("pessoa.nomePessoa")) {
                    sql += " AND EXISTS (SELECT pap FROM ProcessoAdministrativoParticipe pap WHERE pap.processoAdministrativo = obj AND pap." + attName + " LIKE " + paramName + ")";
                } else if (attName.equals("papel")) {
                    sql += " AND EXISTS (SELECT pap FROM ProcessoAdministrativoParticipe pap WHERE pap.processoAdministrativo = obj AND pap." + attName + " = " + paramName + ")";
                } else if (attName.equals("numero") || attName.equals("numeroSPI")) {
                    sql += " AND obj." + attName + " LIKE " + paramName;
                } else if (attName.equals("tramitacaoAtual.etapa") || attName.equals("situacaoOutorga")) {
                    sql += " AND obj." + attName + " IN " + paramName;
                } else if (attName.equals("tramitacaoAtual.centroInformacao")) {
                    if (!filters.containsKey("tramitacaoAtual.tecnico") && (!filters.containsKey("incluirTecnicos") || filters.get("incluirTecnicos").equals(false))) {
                        sql += " AND obj." + attName + " = " + paramName;
                    }
                    if (filters.containsKey("tramitacaoAtual.tecnico") && (!filters.containsKey("incluirTecnicos") || filters.get("incluirTecnicos").equals(false))) {
                        sql += " AND (obj." + attName + " = " + paramName + " AND obj.tramitacaoAtual.tecnico = :tecnico)";
                    }
                    if (!filters.containsKey("tramitacaoAtual.tecnico") && (filters.containsKey("incluirTecnicos") && filters.get("incluirTecnicos").equals(true))) {
                        sql += " AND (obj." + attName + " = " + paramName + " AND obj.tramitacaoAtual.tecnico IN :tecnicos)";
                    }
                } else if (attName.equals("incluirTecnicos")) {
                } else if (attName.equals("tramitacaoAtual.tecnico")) {
                } else if (attName.equals("declaracaoUso.numero")) {
                    sql += " AND EXISTS (SELECT pod FROM ProcessoOutorgaDeclaracaoUso pod WHERE pod.processoOutorga = obj AND pod." + attName + " LIKE " + paramName + ")";
                } else if (attName.equals("portaria.numero")) {
                    sql += " AND EXISTS (SELECT pt FROM PortariaOutorga pt WHERE pt.outorga = obj AND pt.numero LIKE " + paramName + ")";
                } else if (attName.equals("declaracaoUso.tipoPontoInterferencia") || attName.equals("declaracaoUso.tipoFinalidadeUso")
                        || attName.equals("declaracaoUso.pontoInterferencia.subBacia") || attName.equals("declaracaoUso.pontoInterferencia.corpoDagua")
                        || attName.equals("declaracaoUso.pontoInterferencia.municipioPonto")) {
                    sql += " AND EXISTS (SELECT pod FROM ProcessoOutorgaDeclaracaoUso pod WHERE pod.processoOutorga = obj AND pod." + attName + " IN " + paramName + ")";
                } else if (attName.equals("dataInicioFormalizacao")) {
                    sql += " AND obj.dataFormacao >= " + paramName;
                } else if (attName.equals("dataFimFormalizacao")) {
                    sql += " AND obj.dataFormacao <= " + paramName;
                } else if (attName.equals("dataInicioCancelamento")) {
                    sql += " AND obj.dataCancelamento >= " + paramName;
                } else if (attName.equals("dataFimCancelamento")) {
                    sql += " AND obj.dataCancelamento <= " + paramName;
                } else if (attName.equals("dataInicioSolicitacao")) {
                    sql += " AND obj.dataInicio >= " + paramName;
                } else if (attName.equals("dataFimSolicitacao")) {
                    sql += " AND obj.dataInicio <= " + paramName;
                } else if (attName.equals("dataInicioVencimento") || attName.equals("dataFimVencimento") && !vencimentoPortariaPreenchido) {
                    sql = geraTrechoSqlPortariaOutorga(filters, sql, "dataInicioVencimento", "dataFimVencimento",
                            "dataVencimento", vencimentoPortariaPreenchido);
                } else if (attName.equals("dataInicioEmissao") || attName.equals("dataFimEmissao") && !emissaoPortariaPreenchido) {
                    sql = geraTrechoSqlPortariaOutorga(filters, sql, "dataInicioEmissao", "dataFimEmissao",
                            "dataEmissao", emissaoPortariaPreenchido);
                } else if (attName.equals("dataInicioEmissao")) {
                } else if (attName.equals("dataFimEmissao")) {
                } else if (attName.equals("coordenadaPonto")) {
                    this.pontosCoordenada.addAll(Arrays.asList(geoUtil.pesquisaPontosPorCoordenada((CoordenadaDMS) value)));
                    if (this.pontosCoordenada.size() > 0) {
                        sql += " AND EXISTS (SELECT pod FROM ProcessoOutorgaDeclaracaoUso pod WHERE pod.processoOutorga = obj AND pod.declaracaoUso.pontoInterferencia.geometry IN :coordenadaPonto)";
                    } else {
                        sql += " AND EXISTS (SELECT pod FROM ProcessoOutorgaDeclaracaoUso pod WHERE pod.processoOutorga = obj AND pod.declaracaoUso.pontoInterferencia.geometry = :coordenadaPonto)";
                    }
                } else if (filter.getKey().equals("corpoDaguaPonto")) {
                    this.pontosCorpoDagua.addAll(getPontosPorCorpoDagua((CorpoDagua) value));
                    if (this.pontosCorpoDagua.size() > 0) {
                        sql += " AND EXISTS (SELECT pod FROM ProcessoOutorgaDeclaracaoUso pod WHERE pod.processoOutorga = obj AND pod.declaracaoUso.pontoInterferencia.geometry IN :corpoDaguaPonto)";
                    } else {
                        sql += " AND EXISTS (SELECT pod FROM ProcessoOutorgaDeclaracaoUso pod WHERE pod.processoOutorga = obj AND pod.declaracaoUso.pontoInterferencia.geometry = :corpoDaguaPonto)";
                    }
                } else if (filter.getKey().equals("possuiPortariaAssinadaDigitalmente")) {
                    if (filter.getValue().equals(true)) {
                        sql += " AND EXISTS (SELECT assinaturaPortaria FROM AssinaturaDigitalPortariaOutorga assinaturaPortaria   " +
                                " JOIN assinaturaPortaria.portariaOutorga portaria " +
                                " WHERE portaria.outorga = obj)";
                    } else if (filter.getValue().equals(false)) {
                        sql += " AND NOT EXISTS (SELECT assinaturaPortaria FROM AssinaturaDigitalPortariaOutorga assinaturaPortaria   " +
                                " JOIN assinaturaPortaria.portariaOutorga portaria " +
                                " WHERE portaria.outorga = obj)";
                    }


                } else {
                    sql += " AND obj." + attName + " = " + paramName;
                }
            }
        }
        return sql;
    }

    private String geraTrechoSqlPortariaOutorga(Map<String, Object> filters, String sql, String campoDataInicio,
                                                String campoDataFim, String campoTabela, boolean campoPreenchido) {
        campoPreenchido = true;
        sql += " AND EXISTS (SELECT pt FROM PortariaOutorga pt WHERE pt.outorga = obj";
        if ((filters.get(campoDataInicio) != null) && (filters.get(campoDataFim) != null)) {
            sql += " AND pt." + campoTabela + " >= :" + campoDataInicio + " AND pt." + campoTabela + " <= :" + campoDataFim + ")";
        } else if ((filters.get(campoDataInicio) != null) && (filters.get(campoDataFim) == null)) {
            sql += " AND pt." + campoTabela + " >= :" + campoDataInicio + ")";
        } else if ((filters.get(campoDataInicio) == null) && (filters.get(campoDataFim) != null)) {
            sql += " AND pt." + campoTabela + " <= :" + campoDataFim + ")";
        }
        return sql;
    }

    private void setParameterFiltered(Map<String, Object> filters, Query query) {

        for (Map.Entry<String, Object> filter : filters.entrySet()) {
            if (filter.getValue() != null && filter.getValue() != "") {

                String attName = filter.getKey();
                String paramName = attName.replace(".", "");
                Object value = filter.getValue();

                if (attName.equals("numero") || attName.equals("numeroSPI") || attName.equals("declaracaoUso.numero") || attName.equals("portaria.numero")) {
                    query.setParameter(paramName, "%" + value + "%");
                } else if (attName.equals("pessoa.nomePessoa")) {
                    query.setParameter(paramName, "%" + value + "%");
                } else if (attName.equals("incluirTecnicos")) {
                } else if (attName.equals("tramitacaoAtual.tecnico")) {
                } else if (attName.equals("tramitacaoAtual.centroInformacao")) {
                    if (!filters.containsKey("tramitacaoAtual.tecnico") && (!filters.containsKey("incluirTecnicos") || filters.get("incluirTecnicos").equals(false))) {
                        query.setParameter(paramName, value);
                    }
                    if (filters.containsKey("tramitacaoAtual.tecnico") && (!filters.containsKey("incluirTecnicos") || filters.get("incluirTecnicos").equals(false))) {
                        query.setParameter(paramName, value);
                        query.setParameter("tecnico", filters.get("tramitacaoAtual.tecnico"));
                    }
                    if (!filters.containsKey("tramitacaoAtual.tecnico") && (filters.containsKey("incluirTecnicos") && filters.get("incluirTecnicos").equals(true))) {
                        query.setParameter(paramName, value);
                        query.setParameter("tecnicos", tecnicoBO.getAllByCentroInformacao((CentroInformacao) filters.get("tramitacaoAtual.centroInformacao")));
                    }
                } else if (attName.equals("coordenadaPonto")) {
                    if (this.pontosCoordenada.size() > 0) {
                        query.setParameter("coordenadaPonto", this.pontosCoordenada);
                    } else {
                        query.setParameter("coordenadaPonto", 0);
                    }
                } else if (attName.equals("corpoDaguaPonto")) {
                    if (this.pontosCorpoDagua.size() > 0) {
                        query.setParameter("corpoDaguaPonto", this.pontosCorpoDagua);
                    } else {
                        query.setParameter("corpoDaguaPonto", 0);
                    }
                } else if (Arrays.asList("dataInicioFormalizacao", "dataFimFormalizacao", "dataInicioCancelamento",
                        "dataFimCancelamento", "dataInicioEmissao", "dataFimEmissao", "dataInicioSolicitacao",
                        "dataFimSolicitacao", "dataInicioVencimento", "dataFimVencimento").contains(attName)) {
                    query.setParameter(paramName, modifyDateToQuery(paramName, value));
                } else if (attName.equals("possuiPortariaAssinadaDigitalmente")) {
                } else {
                    query.setParameter(paramName, value);
                }
            }
        }
    }

    private Date modifyDateToQuery(String paramName, Object value) {
        if ((paramName != null) && (value != null) && (value instanceof Date)) {
            if (paramName.trim().startsWith("dataInicio")) {
                return transformDateSetupHoursMinutesSeconds((Date) value, 00, 00, 00);
            } else if (paramName.trim().startsWith("dataFim")) {
                return transformDateSetupHoursMinutesSeconds((Date) value, 23, 59, 59);
            }
        }
        return null;
    }

    private List<Integer> getPontosPorCorpoDagua(CorpoDagua corpoDagua) {
        List<CorpoDagua> listCorposDagua = new ArrayList<CorpoDagua>();
        listCorposDagua.add(corpoDagua);

        TipoCorpoDagua tipo = corpoDagua.getTipoCorpoDagua();
        Integer margemErro;
        if (tipoCorpoDaguaBO.findTiposCorposDaguaBySlugs(Arrays.asList("bacia", "subbacia", "aquifero")).contains(tipo)) {
            margemErro = 0;
        } else {
            margemErro = 1000;
            if (tipo.equals(tipoCorpoDaguaBO.findBySlug("rio"))) {
                listCorposDagua.addAll(corpoDaguaBO.getNodes(corpoDagua.getId()));
            }
        }

        Integer[] arrayCorposDagua = new Integer[listCorposDagua.size()];
        for (int i = 0; i < arrayCorposDagua.length; i++) {
            arrayCorposDagua[i] = listCorposDagua.get(i).getId();
        }

        return geoUtil.pesquisaPontosPorCorposDagua(arrayCorposDagua, margemErro);
    }

    @Override
    public AnaliseTecnicaOutorga criarAnaliseTecnicaSeNaoExistir(Outorga model,
                                                                 EtapaAnaliseTecnicaOutorga etapaAtualAnalise, int indice) {
        List<AnaliseTecnicaOutorga> analises = findAnalisesTecnicaByOutorgaAndEtapas(model, EnumSet.<EtapaAnaliseTecnicaOutorga>of(etapaAtualAnalise));

        if (analises != null && !analises.isEmpty()) {
            return analises.get(0);
        } else {
            return new AnaliseTecnicaOutorga(false, etapaAtualAnalise, model, (Pessoa) pessoaLoggedIn);
        }

    }

    @Override
    public boolean existePendenciaNaEtapa(AnaliseTecnicaOutorga analiseTecnicaOutorga)
            throws SGIException {
        try {

            List<PendenciaAnaliseTecnicaOutorga> listPendenciasAnaliseTecnica = findPendenciasAnaliseTecnica(analiseTecnicaOutorga);

            if (!listPendenciasAnaliseTecnica.isEmpty()) {
                for (PendenciaAnaliseTecnicaOutorga pat : listPendenciasAnaliseTecnica) {
                    SituacaoOficioPendencia situacao = pat.getPendencia().getOficio().getSituacao();
                    if (EnumSet.of(SituacaoOficioPendencia.ABERTO, SituacaoOficioPendencia.ENVIADO, SituacaoOficioPendencia.RESPONDIDO).contains(situacao)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public List<PendenciaAnaliseTecnicaOutorga> findPendenciasAnaliseTecnica(
            AnaliseTecnicaOutorga analiseTecnicaOutorga) {

        Map<String, Object> filters = new HashMap<String, Object>();

        EnumSet<SituacaoOficioPendencia> situacoes = EnumSet.allOf(SituacaoOficioPendencia.class);

        situacoes.remove(SituacaoOficioPendencia.CANCELADO);
        situacoes.remove(SituacaoOficioPendencia.NAO_ATENDIDO);
        situacoes.remove(SituacaoOficioPendencia.RESOLVIDO);

        filters.put("pendencia.oficio.situacao", situacoes);

        filters.put("analiseTecnica", analiseTecnicaOutorga);

        return dao.findAllByFilter(PendenciaAnaliseTecnicaOutorga.class, filters, new DefaultSorting().asc("pendencia.ordem"), new DefaultPaging());
    }

    @Override
    public AnaliseTecnicaOutorga saveAnaliseTecnica(AnaliseTecnicaOutorga analiseTecnica,
                                                    boolean concluirEtapa, Boolean etapaDeferida) {

        if (concluirEtapa) {
            analiseTecnica.setDataConclusao(new Date());
        } else {
            analiseTecnica.setDataConclusao(null);
        }
        analiseTecnica.setTecnicoResponsavel((Pessoa) pessoaLoggedIn);
        analiseTecnica.setConcluida(concluirEtapa);
        if (etapaDeferida == null) {
            analiseTecnica.setSituacao(SituacaoAnaliseTecnicaOutorga.NAO_CONCLUIDA);
        } else if (etapaDeferida != null && etapaDeferida) {
            analiseTecnica.setSituacao(SituacaoAnaliseTecnicaOutorga.DEFERIDA);
        } else if (etapaDeferida != null && !etapaDeferida) {
            analiseTecnica.setSituacao(SituacaoAnaliseTecnicaOutorga.INDEFERIDA);
        }

        AnaliseTecnicaOutorga analiseTecnicaReturn = analiseTecnicaOutorgaBO.saveAndCommit(analiseTecnica);

        //envia dados para registrar blockchain
        /*BlockchainResponseDTO response = registrarBlockchainAnaliseTecnica(analiseTecnicaReturn, true);

        if ((!response.getHttpPStatus().equals("200")) && (!response.getHttpPStatus().equals("201"))) {
            throw new SGIException("Erro ao registrar blockchain: " + response.getMessage(), SGIException.Level.ERROR);
        }*/

        return analiseTecnicaReturn;
    }




    public void registrarBlockchainAnaliseTecnica(AnaliseTecnicaOutorga model, boolean desconectar) {
        try {
            AnaliseTecnicaOutorgaRequestDTO analiseTecnicaOutorgaRequestDTO = new AnaliseTecnicaOutorgaRequestDTO();

            if (model.getTecnicoResponsavel() != null) {
                PessoaRequestDTO tecnicoResponsavel = new PessoaRequestDTO();
                tecnicoResponsavel.setCaixaPostal(model.getTecnicoResponsavel().getCaixaPostal());
                tecnicoResponsavel.setCep(model.getTecnicoResponsavel().getCep());
                tecnicoResponsavel.setCidade(model.getTecnicoResponsavel().getCidade());
                tecnicoResponsavel.setComplemento(model.getTecnicoResponsavel().getComplemento());
                tecnicoResponsavel.setDataCadastro(model.getTecnicoResponsavel().getDataCadastro());
                tecnicoResponsavel.setDataRegimeEspecial(model.getTecnicoResponsavel().getDataRegimeEspecial());
                tecnicoResponsavel.setEmail(model.getTecnicoResponsavel().getEmail());
                tecnicoResponsavel.setEmailAlternativo(model.getTecnicoResponsavel().getEmailAlternativo());
                tecnicoResponsavel.setEndereco(model.getTecnicoResponsavel().getEndereco());
                tecnicoResponsavel.setEstado(model.getTecnicoResponsavel().getEstado());
                tecnicoResponsavel.setFax(model.getTecnicoResponsavel().getFax());
                tecnicoResponsavel.setFaxAlternativo(model.getTecnicoResponsavel().getFaxAlternativo());
                tecnicoResponsavel.setMunicipio(model.getTecnicoResponsavel().getMunicipio());
                tecnicoResponsavel.setNacionalidade(model.getTecnicoResponsavel().getNacionalidade());
                tecnicoResponsavel.setNomePessoa(model.getTecnicoResponsavel().getNomePessoa());
                tecnicoResponsavel.setNomeRazao(model.getTecnicoResponsavel().getNomeRazao());
                tecnicoResponsavel.setNumeroIdentificacao(model.getTecnicoResponsavel().getNumeroIdentificacao());
                tecnicoResponsavel.setPais(model.getTecnicoResponsavel().getPais());
                tecnicoResponsavel.setPeriodoPagamentoRegimeEspecial(model.getTecnicoResponsavel().getPeriodoPagamentoRegimeEspecial());
                tecnicoResponsavel.setPeriodoRegimeEspecial(model.getTecnicoResponsavel().getPeriodoRegimeEspecial());
                tecnicoResponsavel.setPermitirVerCarRT(model.getTecnicoResponsavel().isPermitirVerCarRT());
                tecnicoResponsavel.setPorte(model.getTecnicoResponsavel().getPorte());
                tecnicoResponsavel.setProvincia(model.getTecnicoResponsavel().getProvincia());
                tecnicoResponsavel.setStatus(model.getTecnicoResponsavel().getStatus());
                tecnicoResponsavel.setStatusRegimeEspecial(model.getTecnicoResponsavel().getStatusRegimeEspecial());
                tecnicoResponsavel.setTelefone(model.getTecnicoResponsavel().getTelefone());
                tecnicoResponsavel.setTelefoneAlternativo1(model.getTecnicoResponsavel().getTelefoneAlternativo1());
                tecnicoResponsavel.setTelefoneAlternativo2(model.getTecnicoResponsavel().getTelefoneAlternativo2());
                tecnicoResponsavel.setTipo(model.getTecnicoResponsavel().getTipo());

                UsuarioRequestDTO usuarioRequestDTO = new UsuarioRequestDTO();
                usuarioRequestDTO.setActive(model.getTecnicoResponsavel().getUser().getActive());
                usuarioRequestDTO.setAdministradorAplicativoFiscalizacao(model.getTecnicoResponsavel().getUser().getAdministradorAplicativoFiscalizacao());
                usuarioRequestDTO.setAdministrator(model.getTecnicoResponsavel().getUser().getAdministrator());
                usuarioRequestDTO.setBloqueado(model.getTecnicoResponsavel().getUser().getBloqueado());
                usuarioRequestDTO.setChangePassword(model.getTecnicoResponsavel().getUser().getChangePassword());
                usuarioRequestDTO.setDescription(model.getTecnicoResponsavel().getUser().getDescription());
                usuarioRequestDTO.setEmail(model.getTecnicoResponsavel().getUser().getEmail());
                usuarioRequestDTO.setGroup(model.getTecnicoResponsavel().getUser().getGroup());
                usuarioRequestDTO.setLogin(model.getTecnicoResponsavel().getUser().getLogin());

                ModuloRequestDTO moduloRequestDTO = new ModuloRequestDTO();
                moduloRequestDTO.setActive(model.getTecnicoResponsavel().getUser().getModule().getActive());
                moduloRequestDTO.setCode(model.getTecnicoResponsavel().getUser().getModule().getCode());
                moduloRequestDTO.setDescription(model.getTecnicoResponsavel().getUser().getModule().getDescription());
                moduloRequestDTO.setName(model.getTecnicoResponsavel().getUser().getModule().getName());
                moduloRequestDTO.setSystem(model.getTecnicoResponsavel().getUser().getModule().getSystem());
                usuarioRequestDTO.setModule(moduloRequestDTO);

                usuarioRequestDTO.setName(model.getTecnicoResponsavel().getUser().getName());
                usuarioRequestDTO.setPassword(model.getTecnicoResponsavel().getUser().getPassword());
                tecnicoResponsavel.setUser(usuarioRequestDTO);

                analiseTecnicaOutorgaRequestDTO.setTecnicoResponsavel(tecnicoResponsavel);
            }

            analiseTecnicaOutorgaRequestDTO.setSituacao(model.getSituacao());

            ProcessoOutorgaRequestDTO processoOutorgaRequestDTO = new ProcessoOutorgaRequestDTO();
            processoOutorgaRequestDTO.setArquivosCopiado(model.getOutorga().getArquivosCopiado());
            processoOutorgaRequestDTO.setDataAprovacao(model.getOutorga().getDataAprovacao());
            processoOutorgaRequestDTO.setDataCumprimento(model.getOutorga().getDataCumprimento());
            processoOutorgaRequestDTO.setDataLiberacao(model.getOutorga().getDataLiberacao());
            processoOutorgaRequestDTO.setId(model.getOutorga().getId());
            processoOutorgaRequestDTO.setNumeroProtocoloSPI(model.getOutorga().getNumeroProtocoloSPI());


            List<ProcessoOutorgaDeclaracaoUsoRequestDTO> listProcessoOutorgaDeclaracaoUsoRequestDTO = new ArrayList<ProcessoOutorgaDeclaracaoUsoRequestDTO>();
            for (int t = 0; t < model.getOutorga().getOutorgaDeclaracoesUso().size(); t++) {

                ProcessoOutorgaDeclaracaoUsoRequestDTO item = new ProcessoOutorgaDeclaracaoUsoRequestDTO();

                DeclaracaoUsoRequestDTO declaracaoUsoRequestDTO = new DeclaracaoUsoRequestDTO();
                declaracaoUsoRequestDTO.setCodigoSeguranca(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getCodigoSeguranca());

                List<ConfiguracaoVazaoCaptacaoRequestDTO> listConfiguracaoVazaoCaptacaoRequestDTO = new ArrayList<ConfiguracaoVazaoCaptacaoRequestDTO>();
                for (int g = 0; g < model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().size(); g++) {

                    ConfiguracaoVazaoCaptacaoRequestDTO configuracaoVazaoCaptacaoRequestDTO = new ConfiguracaoVazaoCaptacaoRequestDTO();
                    configuracaoVazaoCaptacaoRequestDTO.setAnoFim(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getAnoFim());
                    configuracaoVazaoCaptacaoRequestDTO.setAnoInicio(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getAnoInicio());
                    configuracaoVazaoCaptacaoRequestDTO.setCapacidade(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getCapacidade());

                    List<ConfiguracaoVazaoCaptacaoMesesAnoRequestDTO> listConfiguracaoVazaoCaptacaoMesesAnoRequestDTO = new ArrayList<ConfiguracaoVazaoCaptacaoMesesAnoRequestDTO>();
                    for (int k = 0; k < model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getConfiguracaoVazaoCaptacaoMesesAnos().size(); k++) {

                        ConfiguracaoVazaoCaptacaoMesesAnoRequestDTO configuracaoVazaoCaptacaoMesesAnoRequestDTO = new ConfiguracaoVazaoCaptacaoMesesAnoRequestDTO();
                        configuracaoVazaoCaptacaoMesesAnoRequestDTO.setId(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getConfiguracaoVazaoCaptacaoMesesAnos().get(k).getId());
                        configuracaoVazaoCaptacaoMesesAnoRequestDTO.setMesesAno(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getConfiguracaoVazaoCaptacaoMesesAnos().get(k).getMesesAno());

                        listConfiguracaoVazaoCaptacaoMesesAnoRequestDTO.add(k, configuracaoVazaoCaptacaoMesesAnoRequestDTO);
                    }

                    configuracaoVazaoCaptacaoRequestDTO.setConfiguracaoVazaoCaptacaoMesesAnos(listConfiguracaoVazaoCaptacaoMesesAnoRequestDTO);

                    configuracaoVazaoCaptacaoRequestDTO.setDiaMes(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getDiaMes());
                    configuracaoVazaoCaptacaoRequestDTO.setHorasDia(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getHorasDia());
                    configuracaoVazaoCaptacaoRequestDTO.setId(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getId());
                    configuracaoVazaoCaptacaoRequestDTO.setMinutosDia(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getMinutosDia());
                    configuracaoVazaoCaptacaoRequestDTO.setUnidadeVazaoCaptacao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getUnidadeVazaoCaptacao());
                    configuracaoVazaoCaptacaoRequestDTO.setVazaoMedia(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getVazaoMedia());

                    listConfiguracaoVazaoCaptacaoRequestDTO.add(g, configuracaoVazaoCaptacaoRequestDTO);
                }

                declaracaoUsoRequestDTO.setConfiguracaoVazaoCaptacoes(listConfiguracaoVazaoCaptacaoRequestDTO);

                declaracaoUsoRequestDTO.setDataCriacao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDataCriacao());
                declaracaoUsoRequestDTO.setDataEnvio(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDataEnvio());
                declaracaoUsoRequestDTO.setDataRetificacao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDataRetificacao());
                declaracaoUsoRequestDTO.setDataValidacao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDataValidacao());

                FinalidadeUsoRequestDTO finalidadeUsoRequestDTO = new FinalidadeUsoRequestDTO();
                finalidadeUsoRequestDTO.setAnteriorADataDaResolucaoCERHMSQuarentaEQuatro(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getFinalidadeUso().getAnteriorADataDaResolucaoCERHMSQuarentaEQuatro());
                finalidadeUsoRequestDTO.setDbo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getFinalidadeUso().getDbo());
                finalidadeUsoRequestDTO.setDescricaoTipoTratamento(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getFinalidadeUso().getDescricaoTipoTratamento());
                finalidadeUsoRequestDTO.setFosforoTotal(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getFinalidadeUso().getFosforoTotal());
                finalidadeUsoRequestDTO.setMediaDbo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getFinalidadeUso().getMediaDbo());
                finalidadeUsoRequestDTO.setMediaFosforoTotal(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getFinalidadeUso().getMediaFosforoTotal());
                finalidadeUsoRequestDTO.setMediaNitrogenioAmoniacalTotal(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getFinalidadeUso().getMediaNitrogenioAmoniacalTotal());
                finalidadeUsoRequestDTO.setMediaTemperatura(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getFinalidadeUso().getMediaTemperatura());
                finalidadeUsoRequestDTO.setNitrogenioAmoniacalTotal(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getFinalidadeUso().getNitrogenioAmoniacalTotal());
                finalidadeUsoRequestDTO.setReusoAgua(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getFinalidadeUso().getReusoAgua());
                finalidadeUsoRequestDTO.setTemperatura(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getFinalidadeUso().getTemperatura());

                declaracaoUsoRequestDTO.setFinalidadeUso(finalidadeUsoRequestDTO);

                declaracaoUsoRequestDTO.setJustificativa(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getJustificativa());
                declaracaoUsoRequestDTO.setNumero(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getNumero());
                declaracaoUsoRequestDTO.setObservacoes(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getObservacoes());

                PontoInterferenciaRequestDTO pontoInterferenciaRequestDTO = new PontoInterferenciaRequestDTO();
                pontoInterferenciaRequestDTO.setAltimetria(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getAltimetria());

                if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua() != null) {
                    CorpoDaguaRequestDTO corpoDaguaRequestDTO = new CorpoDaguaRequestDTO();
                    corpoDaguaRequestDTO.setAltimetria(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getAltimetria());
                    corpoDaguaRequestDTO.setCodigoOtto(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getCodigoOtto());
                    corpoDaguaRequestDTO.setDominioCorpoDagua(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getDominioCorpoDagua());
                    corpoDaguaRequestDTO.setExtensao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getExtensao());
                    corpoDaguaRequestDTO.setGeometry(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getGeometry());
                    corpoDaguaRequestDTO.setNome(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getNome());

                    if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getPadraoQualidade() != null) {
                        PadraoQualidadeRequestDTO padraoQualidadeRequestDTO = new PadraoQualidadeRequestDTO();
                        padraoQualidadeRequestDTO.setDboLim(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getPadraoQualidade().getDboLim());
                        padraoQualidadeRequestDTO.setId(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getPadraoQualidade().getId());
                        padraoQualidadeRequestDTO.setNome(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getPadraoQualidade().getNome());

                        corpoDaguaRequestDTO.setPadraoQualidade(padraoQualidadeRequestDTO);
                    }

                    corpoDaguaRequestDTO.setReservaTotalExplotavel(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getReservaTotalExplotavel());
                    corpoDaguaRequestDTO.setShapeFileDBF(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getShapeFileDBF());
                    corpoDaguaRequestDTO.setShapeFileSHP(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getShapeFileSHP());
                    corpoDaguaRequestDTO.setShapeFileSHX(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getShapeFileSHX());
                    corpoDaguaRequestDTO.setTipoCorpoDagua(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getTipoCorpoDagua());
                    corpoDaguaRequestDTO.setUnidadeVazao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getUnidadeVazao());
                    corpoDaguaRequestDTO.setVazao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getVazao());
                    corpoDaguaRequestDTO.setVolumeExplotavelAtual(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getVolumeExplotavelAtual());

                    pontoInterferenciaRequestDTO.setCorpoDagua(corpoDaguaRequestDTO);
                }


                if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia() != null) {
                    pontoInterferenciaRequestDTO.setDescricaoCorpoDagua(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getDescricaoCorpoDagua());
                    pontoInterferenciaRequestDTO.setGeometry(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getGeometry());
                    pontoInterferenciaRequestDTO.setLatitude(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getLatitude());
                    pontoInterferenciaRequestDTO.setLongitude(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getLongitude());
                    pontoInterferenciaRequestDTO.setMunicipioPonto(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getMunicipioPonto());
                    pontoInterferenciaRequestDTO.setPossuiLicensaAutorizacao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getPossuiLicensaAutorizacao());
                    pontoInterferenciaRequestDTO.setProjecaoLocalizacaoPonto(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getProjecaoLocalizacaoPonto());
                    pontoInterferenciaRequestDTO.setReferencia(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getReferencia());
                    pontoInterferenciaRequestDTO.setShapeFileDBF(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getShapeFileDBF());
                    pontoInterferenciaRequestDTO.setShapeFileSHP(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getShapeFileSHP());
                    pontoInterferenciaRequestDTO.setShapeFileSHX(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getShapeFileSHX());

                    CorpoDaguaRequestDTO corpoDaguaRequest = new CorpoDaguaRequestDTO();
                    corpoDaguaRequest.setAltimetria(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getAltimetria());
                    corpoDaguaRequest.setCodigoOtto(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getCodigoOtto());
                    corpoDaguaRequest.setDominioCorpoDagua(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getDominioCorpoDagua());
                    corpoDaguaRequest.setExtensao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getExtensao());
                    corpoDaguaRequest.setGeometry(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getGeometry());
                    corpoDaguaRequest.setNome(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getNome());

                    if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getPadraoQualidade() != null) {
                        PadraoQualidadeRequestDTO padraoQualidadeRequest = new PadraoQualidadeRequestDTO();
                        padraoQualidadeRequest.setDboLim(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getPadraoQualidade().getDboLim());
                        padraoQualidadeRequest.setId(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getPadraoQualidade().getId());
                        padraoQualidadeRequest.setNome(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getPadraoQualidade().getNome());

                        corpoDaguaRequest.setPadraoQualidade(padraoQualidadeRequest);
                    }

                    corpoDaguaRequest.setReservaTotalExplotavel(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getReservaTotalExplotavel());
                    corpoDaguaRequest.setShapeFileDBF(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getShapeFileDBF());
                    corpoDaguaRequest.setShapeFileSHP(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getShapeFileSHP());
                    corpoDaguaRequest.setShapeFileSHX(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getShapeFileSHX());
                    corpoDaguaRequest.setTipoCorpoDagua(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getTipoCorpoDagua());
                    corpoDaguaRequest.setUnidadeVazao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getUnidadeVazao());
                    corpoDaguaRequest.setVazao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getVazao());
                    corpoDaguaRequest.setVolumeExplotavelAtual(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getVolumeExplotavelAtual());

                    pontoInterferenciaRequestDTO.setSubBacia(corpoDaguaRequest);
                }

                pontoInterferenciaRequestDTO.setUsaAgua(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getPontoInterferencia().getUsaAgua());

                declaracaoUsoRequestDTO.setPontoInterferencia(pontoInterferenciaRequestDTO);

                if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente() != null) {
                    PessoaRequestDTO requerenteDTO = new PessoaRequestDTO();
                    requerenteDTO.setCaixaPostal(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getCaixaPostal());
                    requerenteDTO.setCep(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getCep());
                    requerenteDTO.setCidade(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getCidade());
                    requerenteDTO.setComplemento(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getComplemento());
                    requerenteDTO.setDataCadastro(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getDataCadastro());
                    requerenteDTO.setDataRegimeEspecial(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getDataRegimeEspecial());
                    requerenteDTO.setEmailAlternativo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getEmailAlternativo());
                    requerenteDTO.setEndereco(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getEndereco());
                    requerenteDTO.setEstado(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getEstado());
                    requerenteDTO.setFaxAlternativo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getFaxAlternativo());
                    requerenteDTO.setFax(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getFax());
                    requerenteDTO.setMunicipio(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getMunicipio());
                    requerenteDTO.setNacionalidade(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getNacionalidade());
                    requerenteDTO.setNomePessoa(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getNomePessoa());
                    requerenteDTO.setNomeRazao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getNomeRazao());
                    requerenteDTO.setNumeroIdentificacao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getNumeroIdentificacao());
                    requerenteDTO.setPais(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getPais());
                    requerenteDTO.setPeriodoPagamentoRegimeEspecial(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getPeriodoPagamentoRegimeEspecial());
                    requerenteDTO.setPeriodoRegimeEspecial(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getPeriodoRegimeEspecial());
                    requerenteDTO.setPermitirVerCarRT(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().isPermitirVerCarRT());
                    requerenteDTO.setPorte(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getPorte());
                    requerenteDTO.setProvincia(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getProvincia());
                    requerenteDTO.setStatus(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getStatus());
                    requerenteDTO.setStatusRegimeEspecial(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getStatusRegimeEspecial());
                    requerenteDTO.setTelefoneAlternativo1(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getTelefoneAlternativo1());
                    requerenteDTO.setTelefone(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getTelefone());
                    requerenteDTO.setTelefoneAlternativo2(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getTelefoneAlternativo2());
                    requerenteDTO.setTipo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getTipo());

                    if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getUser() != null) {
                        UsuarioRequestDTO usuarioRequest = new UsuarioRequestDTO();
                        usuarioRequest.setPassword(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getUser().getPassword());
                        usuarioRequest.setName(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getUser().getName());

                        if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getUser().getModule() != null) {
                            ModuloRequestDTO moduloRequest = new ModuloRequestDTO();
                            moduloRequest.setSystem(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getUser().getModule().getSystem());
                            moduloRequest.setName(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getUser().getModule().getName());
                            moduloRequest.setDescription(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getUser().getModule().getDescription());
                            moduloRequest.setCode(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getUser().getModule().getCode());
                            moduloRequest.setActive(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getUser().getModule().getActive());

                            usuarioRequest.setModule(moduloRequest);
                        }

                        usuarioRequest.setLogin(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getUser().getLogin());
                        usuarioRequest.setGroup(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getUser().getGroup());
                        usuarioRequest.setEmail(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getUser().getEmail());
                        usuarioRequest.setDescription(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getUser().getDescription());
                        usuarioRequest.setChangePassword(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getUser().getChangePassword());
                        usuarioRequest.setBloqueado(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getUser().getBloqueado());
                        usuarioRequest.setAdministrator(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getUser().getAdministrator());
                        usuarioRequest.setAdministradorAplicativoFiscalizacao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getUser().getAdministradorAplicativoFiscalizacao());
                        usuarioRequest.setActive(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getRequerente().getUser().getActive());

                        requerenteDTO.setUser(usuarioRequest);
                    }

                    declaracaoUsoRequestDTO.setRequerente(requerenteDTO);
                }

                declaracaoUsoRequestDTO.setSituacao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getSituacao());
                declaracaoUsoRequestDTO.setTipoFinalidadeUso(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTipoFinalidadeUso());
                declaracaoUsoRequestDTO.setTipoPontoInterferencia(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTipoPontoInterferencia());
                declaracaoUsoRequestDTO.setJustificativaUsoInsignificante(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getJustificativaUsoInsignificante());
                declaracaoUsoRequestDTO.setSituacaoAnterior(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getSituacaoAnterior());
                declaracaoUsoRequestDTO.setVersao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getVersao());


                if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos() != null) {
                    List<InteressadoDeclaracaoUsoRequestDTO> listInteressadoDeclaracaoUsoRequestDTO = new ArrayList<InteressadoDeclaracaoUsoRequestDTO>();
                    for (int k = 0; k < model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().size(); k++) {

                        InteressadoDeclaracaoUsoRequestDTO interessadoDeclaracaoUsos = new InteressadoDeclaracaoUsoRequestDTO();
                        interessadoDeclaracaoUsos.setDataInclusao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(t).getDataInclusao());

                        if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel() != null) {
                            PessoaRequestDTO pessoaResponsavel = new PessoaRequestDTO();
                            pessoaResponsavel.setCaixaPostal(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getCaixaPostal());
                            pessoaResponsavel.setCep(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getCep());
                            pessoaResponsavel.setCidade(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getCidade());
                            pessoaResponsavel.setComplemento(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getComplemento());
                            pessoaResponsavel.setDataCadastro(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getDataCadastro());
                            pessoaResponsavel.setDataRegimeEspecial(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getDataRegimeEspecial());
                            pessoaResponsavel.setEmail(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getEmail());
                            pessoaResponsavel.setEmailAlternativo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getEmailAlternativo());
                            pessoaResponsavel.setEndereco(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getEndereco());
                            pessoaResponsavel.setEstado(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getEstado());
                            pessoaResponsavel.setFax(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getFax());
                            pessoaResponsavel.setFaxAlternativo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getFaxAlternativo());
                            pessoaResponsavel.setMunicipio(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getMunicipio());
                            pessoaResponsavel.setNacionalidade(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getNacionalidade());
                            pessoaResponsavel.setNomePessoa(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getNomePessoa());
                            pessoaResponsavel.setNomeRazao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getNomeRazao());
                            pessoaResponsavel.setNumeroIdentificacao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getNumeroIdentificacao());
                            pessoaResponsavel.setPais(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getPais());
                            pessoaResponsavel.setPeriodoPagamentoRegimeEspecial(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getPeriodoPagamentoRegimeEspecial());
                            pessoaResponsavel.setPeriodoRegimeEspecial(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getPeriodoRegimeEspecial());
                            pessoaResponsavel.setPermitirVerCarRT(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().isPermitirVerCarRT());
                            pessoaResponsavel.setPorte(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getPorte());
                            pessoaResponsavel.setProvincia(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getProvincia());
                            pessoaResponsavel.setStatus(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getStatus());
                            pessoaResponsavel.setStatusRegimeEspecial(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getStatusRegimeEspecial());
                            pessoaResponsavel.setTelefone(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getTelefone());
                            pessoaResponsavel.setTelefoneAlternativo1(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getTelefoneAlternativo1());
                            pessoaResponsavel.setTelefoneAlternativo2(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getTelefoneAlternativo2());
                            pessoaResponsavel.setTipo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getTipo());

                            if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser() != null) {
                                UsuarioRequestDTO usuario = new UsuarioRequestDTO();
                                usuario.setActive(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getActive());
                                usuario.setAdministradorAplicativoFiscalizacao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getAdministradorAplicativoFiscalizacao());
                                usuario.setAdministrator(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getAdministrator());
                                usuario.setBloqueado(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getBloqueado());
                                usuario.setChangePassword(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getChangePassword());
                                usuario.setDescription(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getDescription());
                                usuario.setEmail(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getEmail());
                                usuario.setGroup(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getGroup());
                                usuario.setLogin(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getLogin());

                                if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getModule() != null) {
                                    ModuloRequestDTO modulo = new ModuloRequestDTO();
                                    modulo.setActive(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getModule().getActive());
                                    modulo.setCode(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getModule().getCode());
                                    modulo.setDescription(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getModule().getDescription());
                                    modulo.setName(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getModule().getName());
                                    modulo.setSystem(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getModule().getSystem());
                                    usuario.setModule(modulo);
                                }

                                usuario.setName(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getName());
                                usuario.setPassword(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getPassword());
                                pessoaResponsavel.setUser(usuario);
                            }

                            interessadoDeclaracaoUsos.setPessoaResponsavel(pessoaResponsavel);
                        }


                        if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado() != null) {
                            PessoaRequestDTO interessado = new PessoaRequestDTO();
                            interessado.setCaixaPostal(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getCaixaPostal());
                            interessado.setCep(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getCep());
                            interessado.setCidade(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getCidade());
                            interessado.setComplemento(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getComplemento());
                            interessado.setDataCadastro(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getDataCadastro());
                            interessado.setDataRegimeEspecial(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getDataRegimeEspecial());
                            interessado.setEmail(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getEmail());
                            interessado.setEmailAlternativo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getEmailAlternativo());
                            interessado.setEndereco(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getEndereco());
                            interessado.setEstado(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getEstado());
                            interessado.setFax(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getFax());
                            interessado.setFaxAlternativo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getFaxAlternativo());
                            interessado.setMunicipio(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getMunicipio());
                            interessado.setNacionalidade(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getNacionalidade());
                            interessado.setNomePessoa(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getNomePessoa());
                            interessado.setNomeRazao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getNomeRazao());
                            interessado.setNumeroIdentificacao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getNumeroIdentificacao());
                            interessado.setPais(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getPais());
                            interessado.setPeriodoPagamentoRegimeEspecial(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getPeriodoPagamentoRegimeEspecial());
                            interessado.setPeriodoRegimeEspecial(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getPeriodoRegimeEspecial());
                            interessado.setPermitirVerCarRT(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().isPermitirVerCarRT());
                            interessado.setPorte(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getPorte());
                            interessado.setProvincia(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getProvincia());
                            interessado.setStatus(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getStatus());
                            interessado.setStatusRegimeEspecial(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getStatusRegimeEspecial());
                            interessado.setTelefone(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getTelefone());
                            interessado.setTelefoneAlternativo1(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getTelefoneAlternativo1());
                            interessado.setTelefoneAlternativo2(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getTelefoneAlternativo2());
                            interessado.setTipo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getTipo());

                            UsuarioRequestDTO usuario = new UsuarioRequestDTO();
                            usuario.setActive(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getUser().getActive());
                            usuario.setAdministradorAplicativoFiscalizacao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getUser().getAdministradorAplicativoFiscalizacao());
                            usuario.setAdministrator(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getUser().getAdministrator());
                            usuario.setBloqueado(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getUser().getBloqueado());
                            usuario.setChangePassword(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getUser().getChangePassword());
                            usuario.setDescription(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getUser().getDescription());
                            usuario.setEmail(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getUser().getEmail());
                            usuario.setGroup(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getUser().getGroup());
                            usuario.setLogin(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getUser().getLogin());

                            ModuloRequestDTO modulo = new ModuloRequestDTO();
                            modulo.setActive(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getUser().getModule().getActive());
                            modulo.setCode(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getUser().getModule().getCode());
                            modulo.setDescription(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getUser().getModule().getDescription());
                            modulo.setName(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getUser().getModule().getName());
                            modulo.setSystem(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getUser().getModule().getSystem());
                            usuario.setModule(modulo);

                            usuario.setName(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getUser().getName());
                            usuario.setPassword(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getInteressado().getUser().getPassword());
                            interessado.setUser(usuario);

                            interessadoDeclaracaoUsos.setInteressado(interessado);
                        }


                        if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel() != null) {
                            PessoaRequestDTO pessoaResponsavel = new PessoaRequestDTO();
                            pessoaResponsavel.setCaixaPostal(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getCaixaPostal());
                            pessoaResponsavel.setCep(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getCep());
                            pessoaResponsavel.setCidade(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getCidade());
                            pessoaResponsavel.setComplemento(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getComplemento());
                            pessoaResponsavel.setDataCadastro(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getDataCadastro());
                            pessoaResponsavel.setDataRegimeEspecial(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getDataRegimeEspecial());
                            pessoaResponsavel.setEmail(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getEmail());
                            pessoaResponsavel.setEmailAlternativo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getEmailAlternativo());
                            pessoaResponsavel.setEndereco(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getEndereco());
                            pessoaResponsavel.setEstado(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getEstado());
                            pessoaResponsavel.setFax(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getFax());
                            pessoaResponsavel.setFaxAlternativo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getFaxAlternativo());
                            pessoaResponsavel.setMunicipio(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getMunicipio());
                            pessoaResponsavel.setNacionalidade(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getNacionalidade());
                            pessoaResponsavel.setNomePessoa(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getNomePessoa());
                            pessoaResponsavel.setNomeRazao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getNomeRazao());
                            pessoaResponsavel.setNumeroIdentificacao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getNumeroIdentificacao());
                            pessoaResponsavel.setPais(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getPais());
                            pessoaResponsavel.setPeriodoPagamentoRegimeEspecial(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getPeriodoPagamentoRegimeEspecial());
                            pessoaResponsavel.setPeriodoRegimeEspecial(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getPeriodoRegimeEspecial());
                            pessoaResponsavel.setPermitirVerCarRT(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().isPermitirVerCarRT());
                            pessoaResponsavel.setPorte(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getPorte());
                            pessoaResponsavel.setProvincia(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getProvincia());
                            pessoaResponsavel.setStatus(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getStatus());
                            pessoaResponsavel.setStatusRegimeEspecial(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getStatusRegimeEspecial());
                            pessoaResponsavel.setTelefone(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getTelefone());
                            pessoaResponsavel.setTelefoneAlternativo1(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getTelefoneAlternativo1());
                            pessoaResponsavel.setTelefoneAlternativo2(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getTelefoneAlternativo2());
                            pessoaResponsavel.setTipo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getTipo());

                            UsuarioRequestDTO usuario = new UsuarioRequestDTO();
                            usuario.setActive(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getActive());
                            usuario.setAdministradorAplicativoFiscalizacao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getAdministradorAplicativoFiscalizacao());
                            usuario.setAdministrator(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getAdministrator());
                            usuario.setBloqueado(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getBloqueado());
                            usuario.setChangePassword(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getChangePassword());
                            usuario.setDescription(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getDescription());
                            usuario.setEmail(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getEmail());
                            usuario.setGroup(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getGroup());
                            usuario.setLogin(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getLogin());

                            ModuloRequestDTO modulo = new ModuloRequestDTO();
                            modulo.setActive(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getModule().getActive());
                            modulo.setCode(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getModule().getCode());
                            modulo.setDescription(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getModule().getDescription());
                            modulo.setName(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getModule().getName());
                            modulo.setSystem(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getModule().getSystem());
                            usuario.setModule(modulo);

                            usuario.setName(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getName());
                            usuario.setPassword(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(k).getPessoaResponsavel().getUser().getPassword());
                            pessoaResponsavel.setUser(usuario);

                            interessadoDeclaracaoUsos.setPessoaResponsavel(pessoaResponsavel);
                        }

                        listInteressadoDeclaracaoUsoRequestDTO.add(k, interessadoDeclaracaoUsos);
                    }

                    declaracaoUsoRequestDTO.setInteressadoDeclaracaoUsos(listInteressadoDeclaracaoUsoRequestDTO);
                }


                List<DocumentoDeclaracaoUsoRequestDTO> listDocumentoDeclaracaoUsoRequestDTO = new ArrayList<DocumentoDeclaracaoUsoRequestDTO>();
                for (int k = 0; k < model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().size(); k++) {

                    DocumentoDeclaracaoUsoRequestDTO documentoDeclaracaoUsoRequestDTO = new DocumentoDeclaracaoUsoRequestDTO();
                    documentoDeclaracaoUsoRequestDTO.setArquivo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getArquivo());
                    documentoDeclaracaoUsoRequestDTO.setDataDeAnexo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getDataDeAnexo());
                    documentoDeclaracaoUsoRequestDTO.setDescricao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getDescricao());
                    documentoDeclaracaoUsoRequestDTO.setId(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getId());

                    if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel() != null) {
                        PessoaRequestDTO pessoaResponsavel = new PessoaRequestDTO();
                        pessoaResponsavel.setCaixaPostal(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getCaixaPostal());
                        pessoaResponsavel.setCep(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getCep());
                        pessoaResponsavel.setCidade(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getCidade());
                        pessoaResponsavel.setComplemento(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getComplemento());
                        pessoaResponsavel.setDataCadastro(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getDataCadastro());
                        pessoaResponsavel.setDataRegimeEspecial(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getDataRegimeEspecial());
                        pessoaResponsavel.setEmail(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getEmail());
                        pessoaResponsavel.setEmailAlternativo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getEmailAlternativo());
                        pessoaResponsavel.setEndereco(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getEndereco());
                        pessoaResponsavel.setEstado(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getEstado());
                        pessoaResponsavel.setFax(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getFax());
                        pessoaResponsavel.setFaxAlternativo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getFaxAlternativo());
                        pessoaResponsavel.setMunicipio(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getMunicipio());
                        pessoaResponsavel.setNacionalidade(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getNacionalidade());
                        pessoaResponsavel.setNomePessoa(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getNomePessoa());
                        pessoaResponsavel.setNomeRazao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getNomeRazao());
                        pessoaResponsavel.setNumeroIdentificacao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getNumeroIdentificacao());
                        pessoaResponsavel.setPais(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getPais());
                        pessoaResponsavel.setPeriodoPagamentoRegimeEspecial(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getPeriodoPagamentoRegimeEspecial());
                        pessoaResponsavel.setPeriodoRegimeEspecial(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getPeriodoRegimeEspecial());
                        pessoaResponsavel.setPermitirVerCarRT(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().isPermitirVerCarRT());
                        pessoaResponsavel.setPorte(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getPorte());
                        pessoaResponsavel.setProvincia(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getProvincia());
                        pessoaResponsavel.setStatus(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getStatus());
                        pessoaResponsavel.setStatusRegimeEspecial(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getStatusRegimeEspecial());
                        pessoaResponsavel.setTelefone(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getTelefone());
                        pessoaResponsavel.setTelefoneAlternativo1(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getTelefoneAlternativo1());
                        pessoaResponsavel.setTelefoneAlternativo2(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getTelefoneAlternativo2());
                        pessoaResponsavel.setTipo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getTipo());

                        if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getUser() != null) {
                            UsuarioRequestDTO usuario = new UsuarioRequestDTO();
                            usuario.setActive(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getUser().getActive());
                            usuario.setAdministradorAplicativoFiscalizacao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getUser().getAdministradorAplicativoFiscalizacao());
                            usuario.setAdministrator(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getUser().getAdministrator());
                            usuario.setBloqueado(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getUser().getBloqueado());
                            usuario.setChangePassword(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getUser().getChangePassword());
                            usuario.setDescription(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getUser().getDescription());
                            usuario.setEmail(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getUser().getEmail());
                            usuario.setGroup(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getUser().getGroup());
                            usuario.setLogin(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getUser().getLogin());

                            if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getUser().getModule() != null) {
                                ModuloRequestDTO modulo = new ModuloRequestDTO();
                                modulo.setActive(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getUser().getModule().getActive());
                                modulo.setCode(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getUser().getModule().getCode());
                                modulo.setDescription(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getUser().getModule().getDescription());
                                modulo.setName(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getUser().getModule().getName());
                                modulo.setSystem(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getUser().getModule().getSystem());
                                usuario.setModule(modulo);
                            }

                            usuario.setName(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getUser().getName());
                            usuario.setPassword(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(k).getPessoaResponsavel().getUser().getPassword());
                            pessoaResponsavel.setUser(usuario);
                        }

                        documentoDeclaracaoUsoRequestDTO.setPessoaResponsavel(pessoaResponsavel);
                    }

                    listDocumentoDeclaracaoUsoRequestDTO.add(k, documentoDeclaracaoUsoRequestDTO);
                }

                declaracaoUsoRequestDTO.setDocumentosDeclaracaoUso(listDocumentoDeclaracaoUsoRequestDTO);


                if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao() != null) {
                    PessoaRequestDTO responsalvelRetificacao = new PessoaRequestDTO();
                    responsalvelRetificacao.setCaixaPostal(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getCaixaPostal());
                    responsalvelRetificacao.setCep(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getCep());
                    responsalvelRetificacao.setCidade(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getCidade());
                    responsalvelRetificacao.setComplemento(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getComplemento());
                    responsalvelRetificacao.setDataCadastro(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getDataCadastro());
                    responsalvelRetificacao.setDataRegimeEspecial(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getDataRegimeEspecial());
                    responsalvelRetificacao.setEmail(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getEmail());
                    responsalvelRetificacao.setEmailAlternativo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getEmailAlternativo());
                    responsalvelRetificacao.setEndereco(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getEndereco());
                    responsalvelRetificacao.setEstado(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getEstado());
                    responsalvelRetificacao.setFax(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getFax());
                    responsalvelRetificacao.setFaxAlternativo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getFaxAlternativo());
                    responsalvelRetificacao.setMunicipio(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getMunicipio());
                    responsalvelRetificacao.setNacionalidade(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getNacionalidade());
                    responsalvelRetificacao.setNomePessoa(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getNomePessoa());
                    responsalvelRetificacao.setNomeRazao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getNomeRazao());
                    responsalvelRetificacao.setNumeroIdentificacao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getNumeroIdentificacao());
                    responsalvelRetificacao.setPais(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getPais());
                    responsalvelRetificacao.setPeriodoPagamentoRegimeEspecial(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getPeriodoPagamentoRegimeEspecial());
                    responsalvelRetificacao.setPeriodoRegimeEspecial(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getPeriodoRegimeEspecial());
                    responsalvelRetificacao.setPermitirVerCarRT(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().isPermitirVerCarRT());
                    responsalvelRetificacao.setPorte(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getPorte());
                    responsalvelRetificacao.setProvincia(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getProvincia());
                    responsalvelRetificacao.setStatus(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getStatus());
                    responsalvelRetificacao.setStatusRegimeEspecial(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getStatusRegimeEspecial());
                    responsalvelRetificacao.setTelefone(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getTelefone());
                    responsalvelRetificacao.setTelefoneAlternativo1(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getTelefoneAlternativo1());
                    responsalvelRetificacao.setTelefoneAlternativo2(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getTelefoneAlternativo2());
                    responsalvelRetificacao.setTipo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getTipo());

                    if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getUser() != null) {
                        UsuarioRequestDTO usuario = new UsuarioRequestDTO();
                        usuario.setActive(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getUser().getActive());
                        usuario.setAdministradorAplicativoFiscalizacao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getUser().getAdministradorAplicativoFiscalizacao());
                        usuario.setAdministrator(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getUser().getAdministrator());
                        usuario.setBloqueado(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getUser().getBloqueado());
                        usuario.setChangePassword(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getUser().getChangePassword());
                        usuario.setDescription(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getUser().getDescription());
                        usuario.setEmail(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getUser().getEmail());
                        usuario.setGroup(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getUser().getGroup());
                        usuario.setLogin(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getUser().getLogin());

                        if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getUser().getModule() != null) {
                            ModuloRequestDTO modulo = new ModuloRequestDTO();
                            modulo.setActive(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getUser().getModule().getActive());
                            modulo.setCode(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getUser().getModule().getCode());
                            modulo.setDescription(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getUser().getModule().getDescription());
                            modulo.setName(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getUser().getModule().getName());
                            modulo.setSystem(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getUser().getModule().getSystem());
                            usuario.setModule(modulo);
                        }

                        usuario.setName(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getUser().getName());
                        usuario.setPassword(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelRetificacao().getUser().getPassword());
                        responsalvelRetificacao.setUser(usuario);
                    }

                    declaracaoUsoRequestDTO.setResponsavelRetificacao(responsalvelRetificacao);
                }


                if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico() != null) {
                    PessoaFisicaRequestDTO responsavelTecnico = new PessoaFisicaRequestDTO();
                    responsavelTecnico.setCargo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getCargo());
                    responsavelTecnico.setSexo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getSexo());
                    responsavelTecnico.setRg(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getRg());

                    if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getPropriedadesTecnico() != null) {
                        PropriedadesTecnicoRequestDTO propriedadesTecnicoRequestDTO = new PropriedadesTecnicoRequestDTO();
                        propriedadesTecnicoRequestDTO.setMatricula(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getPropriedadesTecnico().getMatricula());

                        if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getPropriedadesTecnico().getCentroInformacao() != null) {
                            CentroInformacaoRequestDTO centroInformacaoPropTec = new CentroInformacaoRequestDTO();
                            centroInformacaoPropTec.setGerente(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getPropriedadesTecnico().getCentroInformacao().getGerente());
                            centroInformacaoPropTec.setId(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getPropriedadesTecnico().getCentroInformacao().getId());
                            centroInformacaoPropTec.setNome(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getPropriedadesTecnico().getCentroInformacao().getNome());
                            centroInformacaoPropTec.setSigla(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getPropriedadesTecnico().getCentroInformacao().getSigla());
                            propriedadesTecnicoRequestDTO.setCentroInformacao(centroInformacaoPropTec);
                        }

                        responsavelTecnico.setPropriedadesTecnico(propriedadesTecnicoRequestDTO);
                    }

                    responsavelTecnico.setProfissao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getProfissao());
                    responsavelTecnico.setPassaporte(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getPassaporte());
                    responsavelTecnico.setOrgaoEmissor(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getOrgaoEmissor());
                    responsavelTecnico.setNumeroConselhoProfissional(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getNumeroConselhoProfissional());
                    responsavelTecnico.setNome(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getNome());
                    responsavelTecnico.setNaturalidade(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getNaturalidade());
                    responsavelTecnico.setFiliacaoPai(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getFiliacaoPai());
                    responsavelTecnico.setFiliacaoMae(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getFiliacaoMae());
                    responsavelTecnico.setEstadoEmissorConselhoProfissional(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getEstadoEmissorConselhoProfissional());
                    responsavelTecnico.setEstadoCivil(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getEstadoCivil());
                    responsavelTecnico.setDataPassaporte(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getDataPassaporte());
                    responsavelTecnico.setDataNascimento(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getDataNascimento());
                    responsavelTecnico.setCpf(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getCpf());
                    responsavelTecnico.setConselhoProfissional(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getConselhoProfissional());


                    if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getConjuge() != null) {
                        PessoaFisicaConjugeRequestDTO conjuge = new PessoaFisicaConjugeRequestDTO();
                        conjuge.setCargo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getCargo());
                        conjuge.setSexo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getSexo());
                        conjuge.setRg(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getRg());
                        conjuge.setProfissao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getProfissao());
                        conjuge.setPassaporte(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getPassaporte());
                        conjuge.setOrgaoEmissor(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getOrgaoEmissor());
                        conjuge.setNumeroConselhoProfissional(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getNumeroConselhoProfissional());
                        conjuge.setNome(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getNome());
                        conjuge.setNaturalidade(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getNaturalidade());
                        conjuge.setFiliacaoPai(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getFiliacaoPai());
                        conjuge.setFiliacaoMae(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getFiliacaoMae());
                        conjuge.setEstadoEmissorConselhoProfissional(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getEstadoEmissorConselhoProfissional());
                        conjuge.setEstadoCivil(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getEstadoCivil());
                        conjuge.setDataPassaporte(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getDataPassaporte());
                        conjuge.setDataNascimento(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getDataNascimento());
                        conjuge.setCpf(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getCpf());
                        conjuge.setConselhoProfissional(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getConselhoProfissional());
                        responsavelTecnico.setConjuge(conjuge);
                    }

                    declaracaoUsoRequestDTO.setResponsavelTecnico(responsavelTecnico);
                }


                if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao() != null) {
                    PessoaFisicaRequestDTO tecnicoAtualizacao = new PessoaFisicaRequestDTO();
                    tecnicoAtualizacao.setCargo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getCargo());
                    tecnicoAtualizacao.setSexo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getSexo());
                    tecnicoAtualizacao.setRg(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getRg());


                    if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getPropriedadesTecnico() != null) {

                        PropriedadesTecnicoRequestDTO propriedadesTecnicoRequestDTO = new PropriedadesTecnicoRequestDTO();
                        propriedadesTecnicoRequestDTO.setMatricula(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getPropriedadesTecnico().getMatricula());

                        if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getPropriedadesTecnico().getCentroInformacao() != null) {
                            CentroInformacaoRequestDTO centroInformacaoPropTec = new CentroInformacaoRequestDTO();
                            centroInformacaoPropTec.setGerente(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getPropriedadesTecnico().getCentroInformacao().getGerente());
                            centroInformacaoPropTec.setId(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getPropriedadesTecnico().getCentroInformacao().getId());
                            centroInformacaoPropTec.setNome(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getPropriedadesTecnico().getCentroInformacao().getNome());
                            centroInformacaoPropTec.setSigla(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getPropriedadesTecnico().getCentroInformacao().getSigla());
                            propriedadesTecnicoRequestDTO.setCentroInformacao(centroInformacaoPropTec);
                        }

                        tecnicoAtualizacao.setPropriedadesTecnico(propriedadesTecnicoRequestDTO);
                    }

                    tecnicoAtualizacao.setProfissao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getProfissao());
                    tecnicoAtualizacao.setPassaporte(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getPassaporte());
                    tecnicoAtualizacao.setOrgaoEmissor(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getOrgaoEmissor());
                    tecnicoAtualizacao.setNumeroConselhoProfissional(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getNumeroConselhoProfissional());
                    tecnicoAtualizacao.setNome(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getNome());
                    tecnicoAtualizacao.setNaturalidade(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getNaturalidade());
                    tecnicoAtualizacao.setFiliacaoPai(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getFiliacaoPai());
                    tecnicoAtualizacao.setFiliacaoMae(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getFiliacaoMae());
                    tecnicoAtualizacao.setEstadoEmissorConselhoProfissional(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getEstadoEmissorConselhoProfissional());
                    tecnicoAtualizacao.setEstadoCivil(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getEstadoCivil());
                    tecnicoAtualizacao.setDataPassaporte(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getDataPassaporte());
                    tecnicoAtualizacao.setDataNascimento(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getDataNascimento());
                    tecnicoAtualizacao.setCpf(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getCpf());
                    tecnicoAtualizacao.setConselhoProfissional(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getConselhoProfissional());


                    if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge() != null) {
                        PessoaFisicaConjugeRequestDTO conjuge = new PessoaFisicaConjugeRequestDTO();
                        conjuge.setCargo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getCargo());
                        conjuge.setSexo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getSexo());
                        conjuge.setRg(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getRg());
                        conjuge.setProfissao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getProfissao());
                        conjuge.setPassaporte(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getPassaporte());
                        conjuge.setOrgaoEmissor(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getOrgaoEmissor());
                        conjuge.setNumeroConselhoProfissional(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getNumeroConselhoProfissional());
                        conjuge.setNome(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getNome());
                        conjuge.setNaturalidade(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getNaturalidade());
                        conjuge.setFiliacaoPai(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getFiliacaoPai());
                        conjuge.setFiliacaoMae(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getFiliacaoMae());
                        conjuge.setEstadoEmissorConselhoProfissional(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getEstadoEmissorConselhoProfissional());
                        conjuge.setEstadoCivil(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getEstadoCivil());
                        conjuge.setDataPassaporte(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getDataPassaporte());
                        conjuge.setDataNascimento(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getDataNascimento());
                        conjuge.setCpf(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getCpf());
                        conjuge.setConselhoProfissional(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getConselhoProfissional());
                        tecnicoAtualizacao.setConjuge(conjuge);
                    }

                    declaracaoUsoRequestDTO.setTecnicoAtualizacao(tecnicoAtualizacao);
                }


                if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante() != null) {
                    PessoaFisicaRequestDTO tecnicoUsoInsignificante = new PessoaFisicaRequestDTO();
                    tecnicoUsoInsignificante.setCargo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getCargo());
                    tecnicoUsoInsignificante.setSexo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getSexo());
                    tecnicoUsoInsignificante.setRg(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getRg());

                    if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getPropriedadesTecnico() != null) {

                        PropriedadesTecnicoRequestDTO propriedadesTecnicoRequestDTO = new PropriedadesTecnicoRequestDTO();
                        propriedadesTecnicoRequestDTO.setMatricula(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getPropriedadesTecnico().getMatricula());

                        if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getPropriedadesTecnico().getCentroInformacao() != null) {
                            CentroInformacaoRequestDTO centroInformacaoPropTec = new CentroInformacaoRequestDTO();
                            centroInformacaoPropTec.setGerente(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getPropriedadesTecnico().getCentroInformacao().getGerente());
                            centroInformacaoPropTec.setId(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getPropriedadesTecnico().getCentroInformacao().getId());
                            centroInformacaoPropTec.setNome(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getPropriedadesTecnico().getCentroInformacao().getNome());
                            centroInformacaoPropTec.setSigla(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getPropriedadesTecnico().getCentroInformacao().getSigla());
                            propriedadesTecnicoRequestDTO.setCentroInformacao(centroInformacaoPropTec);
                        }

                        tecnicoUsoInsignificante.setPropriedadesTecnico(propriedadesTecnicoRequestDTO);
                    }

                    tecnicoUsoInsignificante.setProfissao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getProfissao());
                    tecnicoUsoInsignificante.setPassaporte(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getPassaporte());
                    tecnicoUsoInsignificante.setOrgaoEmissor(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getOrgaoEmissor());
                    tecnicoUsoInsignificante.setNumeroConselhoProfissional(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getNumeroConselhoProfissional());
                    tecnicoUsoInsignificante.setNome(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getNome());
                    tecnicoUsoInsignificante.setNaturalidade(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getNaturalidade());
                    tecnicoUsoInsignificante.setFiliacaoPai(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getFiliacaoPai());
                    tecnicoUsoInsignificante.setFiliacaoMae(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getFiliacaoMae());
                    tecnicoUsoInsignificante.setEstadoEmissorConselhoProfissional(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getEstadoEmissorConselhoProfissional());
                    tecnicoUsoInsignificante.setEstadoCivil(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getEstadoCivil());
                    tecnicoUsoInsignificante.setDataPassaporte(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getDataPassaporte());
                    tecnicoUsoInsignificante.setDataNascimento(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getDataNascimento());
                    tecnicoUsoInsignificante.setCpf(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getCpf());
                    tecnicoUsoInsignificante.setConselhoProfissional(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getConselhoProfissional());


                    if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge() != null) {
                        PessoaFisicaConjugeRequestDTO conjuge = new PessoaFisicaConjugeRequestDTO();
                        conjuge.setCargo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getCargo());
                        conjuge.setSexo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getSexo());
                        conjuge.setRg(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getRg());
                        conjuge.setProfissao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getProfissao());
                        conjuge.setPassaporte(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getPassaporte());
                        conjuge.setOrgaoEmissor(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getOrgaoEmissor());
                        conjuge.setNumeroConselhoProfissional(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getNumeroConselhoProfissional());
                        conjuge.setNome(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getNome());
                        conjuge.setNaturalidade(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getNaturalidade());
                        conjuge.setFiliacaoPai(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getFiliacaoPai());
                        conjuge.setFiliacaoMae(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getFiliacaoMae());
                        conjuge.setEstadoEmissorConselhoProfissional(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getEstadoEmissorConselhoProfissional());
                        conjuge.setEstadoCivil(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getEstadoCivil());
                        conjuge.setDataPassaporte(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getDataPassaporte());
                        conjuge.setDataNascimento(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getDataNascimento());
                        conjuge.setCpf(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getCpf());
                        conjuge.setConselhoProfissional(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getConselhoProfissional());
                        tecnicoUsoInsignificante.setConjuge(conjuge);
                    }

                    declaracaoUsoRequestDTO.setTecnicoUsoInsignificante(tecnicoUsoInsignificante);
                }

                item.setDeclaracaoUso(declaracaoUsoRequestDTO);


                if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica() != null) {
                    MemoriaCalculoDisponibilidadeHidricaRequestDTO memoriaCalculoDisponibilidadeHidricaRequestDTO = new MemoriaCalculoDisponibilidadeHidricaRequestDTO();
                    memoriaCalculoDisponibilidadeHidricaRequestDTO.setDataCriacao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getDataCriacao());
                    memoriaCalculoDisponibilidadeHidricaRequestDTO.setDataEnvioFila(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getDataEnvioFila());
                    memoriaCalculoDisponibilidadeHidricaRequestDTO.setDataRetornoFila(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getDataRetornoFila());
                    memoriaCalculoDisponibilidadeHidricaRequestDTO.setStatusFila(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getStatusFila());

                    if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico() != null) {
                        PessoaRequestDTO tecnico = new PessoaRequestDTO();
                        tecnico.setCaixaPostal(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getCaixaPostal());
                        tecnico.setCep(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getCep());
                        tecnico.setCidade(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getCidade());
                        tecnico.setComplemento(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getComplemento());
                        tecnico.setDataCadastro(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getDataCadastro());
                        tecnico.setDataRegimeEspecial(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getDataRegimeEspecial());
                        tecnico.setEmail(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getEmail());
                        tecnico.setEmailAlternativo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getEmailAlternativo());
                        tecnico.setEndereco(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getEndereco());
                        tecnico.setEstado(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getEstado());
                        tecnico.setFax(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getFax());
                        tecnico.setFaxAlternativo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getFaxAlternativo());
                        tecnico.setMunicipio(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getMunicipio());
                        tecnico.setNacionalidade(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getNacionalidade());
                        tecnico.setNomePessoa(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getNomePessoa());
                        tecnico.setNomeRazao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getNomeRazao());
                        tecnico.setNumeroIdentificacao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getNumeroIdentificacao());
                        tecnico.setPais(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getPais());
                        tecnico.setPeriodoPagamentoRegimeEspecial(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getPeriodoPagamentoRegimeEspecial());
                        tecnico.setPeriodoRegimeEspecial(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getPeriodoRegimeEspecial());
                        tecnico.setPermitirVerCarRT(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().isPermitirVerCarRT());
                        tecnico.setPorte(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getPorte());
                        tecnico.setProvincia(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getProvincia());
                        tecnico.setStatus(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getStatus());
                        tecnico.setStatusRegimeEspecial(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getStatusRegimeEspecial());
                        tecnico.setTelefone(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getTelefone());
                        tecnico.setTelefoneAlternativo1(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getTelefoneAlternativo1());
                        tecnico.setTelefoneAlternativo2(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getTelefoneAlternativo2());
                        tecnico.setTipo(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getTipo());

                        if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser() != null) {
                            UsuarioRequestDTO usuario = new UsuarioRequestDTO();
                            usuario.setActive(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getActive());
                            usuario.setAdministradorAplicativoFiscalizacao(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getAdministradorAplicativoFiscalizacao());
                            usuario.setAdministrator(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getAdministrator());
                            usuario.setBloqueado(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getBloqueado());
                            usuario.setChangePassword(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getChangePassword());
                            usuario.setDescription(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getDescription());
                            usuario.setEmail(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getEmail());
                            usuario.setGroup(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getGroup());
                            usuario.setLogin(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getLogin());

                            if (model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getModule() != null) {
                                ModuloRequestDTO modulo = new ModuloRequestDTO();
                                modulo.setActive(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getModule().getActive());
                                modulo.setCode(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getModule().getCode());
                                modulo.setDescription(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getModule().getDescription());
                                modulo.setName(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getModule().getName());
                                modulo.setSystem(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getModule().getSystem());
                                usuario.setModule(modulo);
                            }

                            usuario.setName(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getName());
                            usuario.setPassword(model.getOutorga().getOutorgaDeclaracoesUso().get(t).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getPassword());
                            tecnico.setUser(usuario);
                        }

                        memoriaCalculoDisponibilidadeHidricaRequestDTO.setTecnico(tecnico);
                    }

                    item.setMemoriaCalculoDisponibilidadeHidrica(memoriaCalculoDisponibilidadeHidricaRequestDTO);
                }

                listProcessoOutorgaDeclaracaoUsoRequestDTO.add(t, item);
            }

            processoOutorgaRequestDTO.setOutorgaDeclaracoesUso(listProcessoOutorgaDeclaracaoUsoRequestDTO);

            processoOutorgaRequestDTO.setPassoAtual(model.getOutorga().getPassoAtual());
            processoOutorgaRequestDTO.setPossuiProtocoloSPI(model.getOutorga().getPossuiProtocoloSPI());


            if (model.getOutorga().getResponsavelAprovacao() != null) {
                PessoaRequestDTO responsavelAprov = new PessoaRequestDTO();
                responsavelAprov.setCaixaPostal(model.getOutorga().getResponsavelAprovacao().getCaixaPostal());
                responsavelAprov.setCep(model.getOutorga().getResponsavelAprovacao().getCep());
                responsavelAprov.setCidade(model.getOutorga().getResponsavelAprovacao().getCidade());
                responsavelAprov.setComplemento(model.getOutorga().getResponsavelAprovacao().getComplemento());
                responsavelAprov.setDataCadastro(model.getOutorga().getResponsavelAprovacao().getDataCadastro());
                responsavelAprov.setDataRegimeEspecial(model.getOutorga().getResponsavelAprovacao().getDataRegimeEspecial());
                responsavelAprov.setEmail(model.getOutorga().getResponsavelAprovacao().getEmail());
                responsavelAprov.setEmailAlternativo(model.getOutorga().getResponsavelAprovacao().getEmailAlternativo());
                responsavelAprov.setEndereco(model.getOutorga().getResponsavelAprovacao().getEndereco());
                responsavelAprov.setEstado(model.getOutorga().getResponsavelAprovacao().getEstado());
                responsavelAprov.setFax(model.getOutorga().getResponsavelAprovacao().getFax());
                responsavelAprov.setFaxAlternativo(model.getOutorga().getResponsavelAprovacao().getFaxAlternativo());
                responsavelAprov.setMunicipio(model.getOutorga().getResponsavelAprovacao().getMunicipio());
                responsavelAprov.setNacionalidade(model.getOutorga().getResponsavelAprovacao().getNacionalidade());
                responsavelAprov.setNomePessoa(model.getOutorga().getResponsavelAprovacao().getNomePessoa());
                responsavelAprov.setNomeRazao(model.getOutorga().getResponsavelAprovacao().getNomeRazao());
                responsavelAprov.setNumeroIdentificacao(model.getOutorga().getResponsavelAprovacao().getNumeroIdentificacao());
                responsavelAprov.setPais(model.getOutorga().getResponsavelAprovacao().getPais());
                responsavelAprov.setPeriodoPagamentoRegimeEspecial(model.getOutorga().getResponsavelAprovacao().getPeriodoPagamentoRegimeEspecial());
                responsavelAprov.setPeriodoRegimeEspecial(model.getOutorga().getResponsavelAprovacao().getPeriodoRegimeEspecial());
                responsavelAprov.setPermitirVerCarRT(model.getOutorga().getResponsavelAprovacao().isPermitirVerCarRT());
                responsavelAprov.setPorte(model.getOutorga().getResponsavelAprovacao().getPorte());
                responsavelAprov.setProvincia(model.getOutorga().getResponsavelAprovacao().getProvincia());
                responsavelAprov.setStatus(model.getOutorga().getResponsavelAprovacao().getStatus());
                responsavelAprov.setStatusRegimeEspecial(model.getOutorga().getResponsavelAprovacao().getStatusRegimeEspecial());
                responsavelAprov.setTelefone(model.getOutorga().getResponsavelAprovacao().getTelefone());
                responsavelAprov.setTelefoneAlternativo1(model.getOutorga().getResponsavelAprovacao().getTelefoneAlternativo1());
                responsavelAprov.setTelefoneAlternativo2(model.getOutorga().getResponsavelAprovacao().getTelefoneAlternativo2());
                responsavelAprov.setTipo(model.getOutorga().getResponsavelAprovacao().getTipo());

                UsuarioRequestDTO usuario = new UsuarioRequestDTO();
                usuario.setActive(model.getOutorga().getResponsavelAprovacao().getUser().getActive());
                usuario.setAdministradorAplicativoFiscalizacao(model.getOutorga().getResponsavelAprovacao().getUser().getAdministradorAplicativoFiscalizacao());
                usuario.setAdministrator(model.getOutorga().getResponsavelAprovacao().getUser().getAdministrator());
                usuario.setBloqueado(model.getOutorga().getResponsavelAprovacao().getUser().getBloqueado());
                usuario.setChangePassword(model.getOutorga().getResponsavelAprovacao().getUser().getChangePassword());
                usuario.setDescription(model.getOutorga().getResponsavelAprovacao().getUser().getDescription());
                usuario.setEmail(model.getOutorga().getResponsavelAprovacao().getUser().getEmail());
                usuario.setGroup(model.getOutorga().getResponsavelAprovacao().getUser().getGroup());
                usuario.setLogin(model.getOutorga().getResponsavelAprovacao().getUser().getLogin());

                ModuloRequestDTO modulo = new ModuloRequestDTO();
                modulo.setActive(model.getOutorga().getResponsavelAprovacao().getUser().getModule().getActive());
                modulo.setCode(model.getOutorga().getResponsavelAprovacao().getUser().getModule().getCode());
                modulo.setDescription(model.getOutorga().getResponsavelAprovacao().getUser().getModule().getDescription());
                modulo.setName(model.getOutorga().getResponsavelAprovacao().getUser().getModule().getName());
                modulo.setSystem(model.getOutorga().getResponsavelAprovacao().getUser().getModule().getSystem());
                usuario.setModule(modulo);

                usuario.setName(model.getOutorga().getResponsavelAprovacao().getUser().getName());
                usuario.setPassword(model.getOutorga().getResponsavelAprovacao().getUser().getPassword());
                responsavelAprov.setUser(usuario);
                processoOutorgaRequestDTO.setResponsavelAprovacao(responsavelAprov);
            }

            if (model.getOutorga().getResponsavelLiberacao() != null) {
                PessoaRequestDTO responsavelLib = new PessoaRequestDTO();
                responsavelLib.setCaixaPostal(model.getTecnicoResponsavel().getCaixaPostal());
                responsavelLib.setCep(model.getTecnicoResponsavel().getCep());
                responsavelLib.setCidade(model.getTecnicoResponsavel().getCidade());
                responsavelLib.setComplemento(model.getTecnicoResponsavel().getComplemento());
                responsavelLib.setDataCadastro(model.getTecnicoResponsavel().getDataCadastro());
                responsavelLib.setDataRegimeEspecial(model.getTecnicoResponsavel().getDataRegimeEspecial());
                responsavelLib.setEmail(model.getTecnicoResponsavel().getEmail());
                responsavelLib.setEmailAlternativo(model.getTecnicoResponsavel().getEmailAlternativo());
                responsavelLib.setEndereco(model.getTecnicoResponsavel().getEndereco());
                responsavelLib.setEstado(model.getTecnicoResponsavel().getEstado());
                responsavelLib.setFax(model.getTecnicoResponsavel().getFax());
                responsavelLib.setFaxAlternativo(model.getTecnicoResponsavel().getFaxAlternativo());
                responsavelLib.setMunicipio(model.getTecnicoResponsavel().getMunicipio());
                responsavelLib.setNacionalidade(model.getTecnicoResponsavel().getNacionalidade());
                responsavelLib.setNomePessoa(model.getTecnicoResponsavel().getNomePessoa());
                responsavelLib.setNomeRazao(model.getTecnicoResponsavel().getNomeRazao());
                responsavelLib.setNumeroIdentificacao(model.getTecnicoResponsavel().getNumeroIdentificacao());
                responsavelLib.setPais(model.getTecnicoResponsavel().getPais());
                responsavelLib.setPeriodoPagamentoRegimeEspecial(model.getTecnicoResponsavel().getPeriodoPagamentoRegimeEspecial());
                responsavelLib.setPeriodoRegimeEspecial(model.getTecnicoResponsavel().getPeriodoRegimeEspecial());
                responsavelLib.setPermitirVerCarRT(model.getTecnicoResponsavel().isPermitirVerCarRT());
                responsavelLib.setPorte(model.getTecnicoResponsavel().getPorte());
                responsavelLib.setProvincia(model.getTecnicoResponsavel().getProvincia());
                responsavelLib.setStatus(model.getTecnicoResponsavel().getStatus());
                responsavelLib.setStatusRegimeEspecial(model.getTecnicoResponsavel().getStatusRegimeEspecial());
                responsavelLib.setTelefone(model.getTecnicoResponsavel().getTelefone());
                responsavelLib.setTelefoneAlternativo1(model.getTecnicoResponsavel().getTelefoneAlternativo1());
                responsavelLib.setTelefoneAlternativo2(model.getTecnicoResponsavel().getTelefoneAlternativo2());
                responsavelLib.setTipo(model.getTecnicoResponsavel().getTipo());

                UsuarioRequestDTO usuarioReq = new UsuarioRequestDTO();
                usuarioReq.setActive(model.getTecnicoResponsavel().getUser().getActive());
                usuarioReq.setAdministradorAplicativoFiscalizacao(model.getTecnicoResponsavel().getUser().getAdministradorAplicativoFiscalizacao());
                usuarioReq.setAdministrator(model.getTecnicoResponsavel().getUser().getAdministrator());
                usuarioReq.setBloqueado(model.getTecnicoResponsavel().getUser().getBloqueado());
                usuarioReq.setChangePassword(model.getTecnicoResponsavel().getUser().getChangePassword());
                usuarioReq.setDescription(model.getTecnicoResponsavel().getUser().getDescription());
                usuarioReq.setEmail(model.getTecnicoResponsavel().getUser().getEmail());
                usuarioReq.setGroup(model.getTecnicoResponsavel().getUser().getGroup());
                usuarioReq.setLogin(model.getTecnicoResponsavel().getUser().getLogin());

                ModuloRequestDTO moduloReq = new ModuloRequestDTO();
                moduloReq.setActive(model.getTecnicoResponsavel().getUser().getModule().getActive());
                moduloReq.setCode(model.getTecnicoResponsavel().getUser().getModule().getCode());
                moduloReq.setDescription(model.getTecnicoResponsavel().getUser().getModule().getDescription());
                moduloReq.setName(model.getTecnicoResponsavel().getUser().getModule().getName());
                moduloReq.setSystem(model.getTecnicoResponsavel().getUser().getModule().getSystem());
                usuarioReq.setModule(moduloReq);

                usuarioReq.setName(model.getTecnicoResponsavel().getUser().getName());
                usuarioReq.setPassword(model.getTecnicoResponsavel().getUser().getPassword());
                responsavelLib.setUser(usuarioReq);

                processoOutorgaRequestDTO.setResponsavelLiberacao(responsavelLib);
            }

            processoOutorgaRequestDTO.setSituacaoOutorga(model.getOutorga().getSituacaoOutorga());
            analiseTecnicaOutorgaRequestDTO.setOutorga(processoOutorgaRequestDTO);

            analiseTecnicaOutorgaRequestDTO.setEtapa(model.getEtapa());
            analiseTecnicaOutorgaRequestDTO.setDataConclusao(model.getDataConclusao());
            analiseTecnicaOutorgaRequestDTO.setConcluida(model.getConcluida());
            analiseTecnicaOutorgaRequestDTO.setHashBlockchain(model.getHashBlockchain());
            analiseTecnicaOutorgaRequestDTO.setId(model.getId());

            //BlockchainOutorgaServiceClientImp blockchainOutorgaServiceClientImp = new BlockchainOutorgaServiceClientImp();
            //BlockchainResponseDTO response = blockchainOutorgaServiceClientImp.registrarBlockchainAnaliseTecnica(analiseTecnicaOutorgaRequestDTO, desconectar);

            //return response;
        } catch (Exception e) {
            throw new SGIException("Não foi possível registrar blockchain: " + e.getMessage(), SGIException.Level.ERROR);
        }
    }


    @Override
    public List<AnaliseTecnicaOutorga> getListAnaliseTecnicaByOutorga(
            Outorga model) {
        try {
            return dao.<AnaliseTecnicaOutorga>runNamedQuery("AnaliseTecnicaOutorga.findAllByOutorga")
                    .setParam("outorga", model).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public ProcessoAdministrativoPendencia registrarPendenciaAnalise(Outorga model, ProcessoAdministrativoPendencia pendencia, AnaliseTecnicaOutorga analiseTecnica, PessoaFisica responsavelCriacao) throws SGIException {
        try {
            pendencia.setTitulo("Pendencia Analise Tecnica Outorga");
            pendencia = processoAdministrativoPendenciaBO.registrarPendenciaAnaliseTecnica(pendencia, model, responsavelCriacao);
            PendenciaAnaliseTecnicaOutorga pendenciaAnaliseTecnica = new PendenciaAnaliseTecnicaOutorga(pendencia, analiseTecnica);
            dao.insert(pendenciaAnaliseTecnica);
        } catch (Exception e) {
            throw new SGIException(e.getCause().getCause().getMessage(), SGIException.Level.WARNING);
        }

        return pendencia;
    }

    @Override
    public void deletePendenciaAnaliseTecnica(
            PendenciaAnaliseTecnicaOutorga pendenciaAnaliseTecnica) {
        try {
            dao.delete(pendenciaAnaliseTecnica);
            processoAdministrativoPendenciaBO.delete(pendenciaAnaliseTecnica.getPendencia());
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public List<DeclaracaoUso> findDeclaracaoUsosByProcessoOutorga(Outorga outorga) {
        List<DeclaracaoUso> duList = new ArrayList<DeclaracaoUso>();
        List<ProcessoOutorgaDeclaracaoUso> poduList = dao
                .<ProcessoOutorgaDeclaracaoUso>runNamedQuery("ProcessoOutorgaDeclaracaoUso.findAllByProcessoOutorga")
                .setParam("processoOutorga", outorga).getResultList();
        for (ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso : poduList) {
            if (!duList.contains(processoOutorgaDeclaracaoUso.getDeclaracaoUso())) {
                duList.add(processoOutorgaDeclaracaoUso.getDeclaracaoUso());
            }
        }
        return duList;
    }

    @Override
    public void enviaEmailParticipesRenovacaoProcessoIndeferido(Outorga outorga) throws FalhaEnvioEmailException {
        for (ProcessoAdministrativoParticipe participe : outorga.getProcessoAdministrativoParticipes()) {
            enviaEmailRenovacaoProcessoIndeferido(participe.getPessoa(), outorga, "outorga/templates/indeferimentorenovacaooutorga.html");
        }
    }

    @Override
    public void enviaEmailParticipesRenovacaoProcessoDeferido(Outorga outorga) throws FalhaEnvioEmailException {
        for (ProcessoAdministrativoParticipe participe : outorga.getProcessoAdministrativoParticipes()) {
            enviaEmailRenovacaoProcessoDeferido(participe.getPessoa(), outorga, "outorga/templates/deferimentorenovacaooutorga.html");
        }
    }

    private void enviaEmailRenovacaoProcessoIndeferido(Pessoa pessoa, Outorga outorga, String path) throws FalhaEnvioEmailException {
        try {
            MailSenderUtil mail = new MailSenderUtil("", "");

            String messageTemplate = mail.templateFromFile(path);

            Map<String, Object> map = new HashMap<String, Object>();
            map.put("PESSOA.NOME", pessoa.getNomePessoa());
            map.put("OUTORGA.RENOVACAO.NUMERO", outorga.getNumero().toString());
            map.put("OUTORGA.NUMERO", outorga.getProcessoOutorgaRenovacao() != null ? outorga.getProcessoOutorgaRenovacao().getNumero().toString() : "");
            map.put("PESSOA.EMAIL", pessoa.getEmail());
            map.put("SERVER.HOST", mail.getHostName());

            // Prepara o texto e template do e-mail
            String messageBody = XMail.transformMailTemplate(messageTemplate, map);

            mail.addEmail(pessoa.getEmail());
            mail.setSubject("Indeferimento Renovação de Outorga");
            mail.setMessage(messageBody);
            mail.send();
        } catch (Exception e) {
            e.printStackTrace();
            throw new FalhaEnvioEmailException(
                    "Ocorreu um erro durante o envio do e-mail de confirmação para o endereço "
                            + "<" + (pessoa != null ? pessoa.getEmail() : "INCORRETO") + "> .");
        }
    }


    private void enviaEmailRenovacaoProcessoDeferido(Pessoa pessoa, Outorga outorga, String path) throws FalhaEnvioEmailException {
        try {
            MailSenderUtil mail = new MailSenderUtil("", "");

            String messageTemplate = mail.templateFromFile(path);

            Map<String, Object> map = new HashMap<String, Object>();
            map.put("PESSOA.NOME", pessoa.getNomePessoa());
            map.put("OUTORGA.RENOVACAO.NUMERO", outorga.getNumero().toString());
            map.put("OUTORGA.NUMERO", outorga.getProcessoOutorgaRenovacao() != null ? outorga.getProcessoOutorgaRenovacao().getNumero().toString() : "");
            map.put("PESSOA.EMAIL", pessoa.getEmail());
            map.put("SERVER.HOST", mail.getHostName());

            // Prepara o texto e template do e-mail
            String messageBody = XMail.transformMailTemplate(messageTemplate, map);

            mail.addEmail(pessoa.getEmail());
            mail.setSubject("Deferimento Renovação de Outorga");
            mail.setMessage(messageBody);
            mail.send();
        } catch (Exception e) {
            e.printStackTrace();
            throw new FalhaEnvioEmailException(
                    "Ocorreu um erro durante o envio do e-mail de confirmação para o endereço "
                            + "<" + (pessoa != null ? pessoa.getEmail() : "INCORRETO") + "> .");
        }
    }

    @Override
    public List<ProcessoOutorgaDeclaracaoUso> findProcessoOutorgaDeclaracaoUsosByProcessoOutorga(Outorga outorga) {
        return dao.<ProcessoOutorgaDeclaracaoUso>runNamedQuery("ProcessoOutorgaDeclaracaoUso.findAllByProcessoOutorga").setParam("processoOutorga", outorga).getResultList();
    }

    public PendenciaAnaliseTecnicaOutorga updatePendenciaAnalise(
            PendenciaAnaliseTecnicaOutorga pendenciaAnaliseTecnica) {
        dao.update(pendenciaAnaliseTecnica.getPendencia());
        PendenciaAnaliseTecnicaOutorga pendencia = dao.update(pendenciaAnaliseTecnica);
        saveAnaliseTecnica(pendencia.getAnaliseTecnica(), false, null);

        return pendencia;
    }

    /**
     *
     */
    @Override
    public List<CondicionanteEspecificaAnaliseTecnicaOutorga> getCondicionanteEspecificaAnaliseTecnicaOutorgas(AnaliseTecnicaOutorga model) throws SGIException {
        try {
            return dao.<CondicionanteEspecificaAnaliseTecnicaOutorga>runNamedQuery("CondicionanteEspecificaAnaliseTecnicaOutorga.findAllByAnaliseTecnicaOutorga")
                    .setParam("analiseTecnicaOutorga", model).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public CondicionanteEspecificaAnaliseTecnicaOutorga saveCondicionanteEspecifica(AnaliseTecnicaOutorga analiseTecnica,
                                                                                    ProcessoAdministrativoCondicionanteEspecifica condicionanteEspecifica)
            throws SGIException {

        if (!analiseTecnica.isPersistent()) {
            analiseTecnica = saveAnaliseTecnica(analiseTecnica, false, null);
        }

        if (condicionanteEspecifica.isPersistent()) {
            Map<String, Object> filters = new HashMap<String, Object>();
            filters.put("processoAdministrativoCondicionanteEspecifica", condicionanteEspecifica);
            dao.delete(dao.findOneByFilter(CondicionanteEspecificaAnaliseTecnicaOutorga.class, filters));
            dao.flush();
        }


        condicionanteEspecifica = processoAdministrativoBO.saveCondicionanteEspecifica(analiseTecnica.getOutorga(), condicionanteEspecifica);
        return dao.insert(new CondicionanteEspecificaAnaliseTecnicaOutorga(analiseTecnica, condicionanteEspecifica));
    }

    @Override
    public void deletarCondicionante(
            CondicionanteEspecificaAnaliseTecnicaOutorga especificaAnaliseTecnicaOutorga) {
        dao.delete(especificaAnaliseTecnicaOutorga);
        dao.delete(especificaAnaliseTecnicaOutorga.getProcessoAdministrativoCondicionanteEspecifica());
    }

    @Override
    public List<PendenciaAnaliseTecnicaOutorga> getListPendenciaByAnaliseTecnica(AnaliseTecnicaOutorga analiseTecnicaOutorga) {
        try {
            Map<String, Object> filters = new HashMap<String, Object>();

            EnumSet<SituacaoOficioPendencia> situacoes = EnumSet.allOf(SituacaoOficioPendencia.class);

            situacoes.remove(SituacaoOficioPendencia.CANCELADO);
            situacoes.remove(SituacaoOficioPendencia.NAO_ATENDIDO);
            situacoes.remove(SituacaoOficioPendencia.RESOLVIDO);

            filters.put("pendencia.oficio.situacao", situacoes);

            filters.put("analiseTecnica", analiseTecnicaOutorga);

            return dao.findAllByFilter(PendenciaAnaliseTecnicaOutorga.class, filters, new DefaultSorting().asc("pendencia.ordem"), new DefaultPaging());
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIException(e.getMessage(), Level.ERROR);
        }
    }

    @Override
    public OficioPendencia saveOficioPendenciaOutorga(Outorga model, OficioPendencia oficio,
                                                      List<ProcessoAdministrativoPendencia> listPendencia, PessoaFisica responsavelCriacao)
            throws SGIException {
        try {

            deletePendenciaAnaliseTecnica(oficio, listPendencia);

            for (ProcessoAdministrativoPendencia pendencia : listPendencia) {
                pendencia.setOficio(oficio);
                pendencia = processoAdministrativoPendenciaBO.registrarPendenciaAnaliseTecnica(pendencia, model, responsavelCriacao);
            }


            oficio = oficioPendenciaBO.save(oficio);

            return oficio;
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIException(e.getMessage(), Level.ERROR);
        }
    }

    private void deletePendenciaAnaliseTecnica(OficioPendencia oficio,
                                               List<ProcessoAdministrativoPendencia> listPendencia) {
        if (oficio.isPersistent()) {
            List<ProcessoAdministrativoPendencia> pendencias = oficioPendenciaBO.getListProcessoAdministrativoPendencia(oficio);

            pendencias.removeAll(listPendencia);

            for (ProcessoAdministrativoPendencia p : pendencias) {
                PendenciaAnaliseTecnicaOutorga pendenciaAnaliseTecnica = new PendenciaAnaliseTecnicaOutorgaRepository(dao.getEntityManager()).findByPendencia(p);
                if (pendenciaAnaliseTecnica != null) {
                    dao.delete(pendenciaAnaliseTecnica);
                }
                dao.delete(p);
            }
        }
    }

    @Override
    public OficioPendencia encerrarOficioPendenciaOutorga(Outorga model, OficioPendencia oficio) throws SGIException {
        try {
            List<OficioPendencia> oficioPendencias = oficioPendenciaBO
                    .findAllByProcessoAdministrativoDiferenteSituacao(model,
                            EnumSet.of(SituacaoOficioPendencia.CANCELADO));
            if (model.getTipoProcesso().getLimiteOficio() == null) {
                throw new SGIWarnException("O número de limite de Ofício de Pendência não foi definido para esse Tipo de Processo.");
            }
            if (oficioPendencias.size() >= model.getTipoProcesso().getLimiteOficio()
                    && SituacaoOficioPendencia.NAO_ATENDIDO.equals(oficio.getSituacao())) {
                model.setJustificativaCancelamento("Cancelamento do Processo de Outorga realizado automaticamente pelo sistema devido ao não cumprimento do último Ofício de Pendência, limite definido em resolução específica.");
                model = cancelar(model);
                oficio.setProcessoAdministrativo(model);
                try {
                    enviaEmailParticipes(model.getProcessoAdministrativoParticipes(),
                            model, "outorga/templates/cancelamentooutorga.html");
                } catch (FalhaEnvioEmailException e) {
                    FacesContext.getCurrentInstance().getExternalContext().getSessionMap().put("temMsgMailException", true);
                    return oficioPendenciaBO.save(oficio);
                }
            }
            return oficioPendenciaBO.save(oficio);

        } catch (RollbackException e) {
            logger.error("Ocorreu um erro na camada de banco de dados e um rollback foi executado.", e);
            throw new SGIException("Ocorreu um erro inesperado e sua solicitação não pode ser concluída.", SGIException.Level.ERROR);
        } catch (PersistenceException e) {
            logger.error("Ocorreu um erro na camada de banco de dados e um rollback foi executado.", e);
            throw new SGIException("Ocorreu um erro inesperado e sua solicitação não pode ser concluída.", SGIException.Level.ERROR);
        }
    }

    @Override
    public Outorga cancelar(Outorga model) throws SGIException {
        try {
            model.setSituacaoOutorga(SituacaoOutorga.CANCELADO);
            processoOutorgaBO.verificarAlterarDURHsParaCancelada(model, MotivoCancelamentoDeclaracaoUso.CANCELAMENTO_PROCESSO);
            model = (Outorga) processoAdministrativoBO.cancelar(model);

            return model;
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public boolean validaPendenciasNaConclusao(Outorga model) {
        try {

            OficioPendencia oficioPendencia = oficioPendenciaBO.findLastByProcessoAdministrativo(model);

            if (oficioPendencia != null
                    && !EnumSet.of(SituacaoOficioPendencia.RESOLVIDO, SituacaoOficioPendencia.CANCELADO).contains(oficioPendencia.getSituacao())) {
                return false;
            }

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public void concluirAnaliseTecnicaOutorga(Outorga model, Tramitacao tramitacao, PessoaFisica responsavelAprovacao, AnaliseTecnicaOutorga analiseTecnica,
                                              boolean concluiEtapa, boolean isDeferimento) throws SGIException {
        saveAnaliseTecnica(analiseTecnica, concluiEtapa, true);
        model.setSituacaoOutorga(isDeferimento ? SituacaoOutorga.DEFERIDO : SituacaoOutorga.INDEFERIDO);
        model.setResponsavelAprovacao(responsavelAprovacao);
        model.setDataAprovacao(new Date());

        TipoProcessoOutorga tpo = (TipoProcessoOutorga) model.getTipoProcesso();
        if (tpo.getPrazoCumprimento() != null) {
            Calendar dataCumprimentoPrazo = Calendar.getInstance();
            dataCumprimentoPrazo.setTime(new Date());
            dataCumprimentoPrazo.add(Calendar.DAY_OF_MONTH, tpo.getPrazoCumprimento());
            model.setDataCumprimento(dataCumprimentoPrazo.getTime());
            model.setSituacaoRelatorioOutorga(SituacaoRelatorioOutorga.PENDENTE);
        }
        if (possuiProcessoOutorgaPreRequisito(model)) {
            alterarSituacaoProcessoPreRequisitoParaVencida(model);
            if (isDeferimento) {
                alterarSituacaoPortariaOutorgaParaRevogada(model);
            }
            alterarSituacaoDURHsDeProcessoDeOutorgaComPreRequisito(model);
        }
        if (possuiProcessoOutorgaTransferido(model)) {
            tramitarSomenteProcessosOutorga(tramitacao, model);
        } else {
            model = super.save(model);
            tramitar(tramitacao, model);
        }

    }


    public List<HistoricoBlockchain> recuperaHistoricoBlockchainAnaliseTecnicaOutorga(Integer processoOutorgaId) throws SGIException {
        try {
            OutorgaServiceClientImp outorgaServiceClientImp = new OutorgaServiceClientImp();
            List<HistoricoBlockchain> response = outorgaServiceClientImp.findHistoricoBlockchainPorAnaliseTecnicaOutorga(processoOutorgaId);
            return response;
        } catch (Exception e) {
            throw new SGIException("Não foi possível consultar o histórico do blockchain da análise técnica outorga: " + e.getMessage(), SGIException.Level.ERROR);
        }
    }


    public List<HistoricoBlockchain> recuperaHistoricoBlockchainProcessoOutorga(Integer processoOutorgaId) throws SGIException {
        try {
            OutorgaServiceClientImp outorgaServiceClientImp = new OutorgaServiceClientImp();
            List<HistoricoBlockchain> response = outorgaServiceClientImp.findHistoricoBlockchainPorProcessoOutorga(processoOutorgaId);
            return response;
        } catch (Exception e) {
            throw new SGIException("Não foi possível consultar o histórico do blockchain do Processo Outorga: " + e.getMessage(), SGIException.Level.ERROR);
        }
    }


    public List<HistoricoBlockchain> recuperaHistoricoBlockchainProcessoOutorgaDocumento(Integer processoOutorgaId) throws SGIException {
        try {
            OutorgaServiceClientImp outorgaServiceClientImp = new OutorgaServiceClientImp();
            List<HistoricoBlockchain> response = outorgaServiceClientImp.findHistoricoBlockchainPorProcessoOutorgaDocumento(processoOutorgaId);
            return response;
        } catch (Exception e) {
            throw new SGIException("Não foi possível consultar o histórico do blockchain do Processo Outorga Documento: " + e.getMessage(), SGIException.Level.ERROR);
        }
    }


    @Override
    public void concluirAnaliseProcessoTransferido(Outorga model, Pessoa tecnicoLogado) {
        ProcessoAdministrativo processo = processoAdministrativoBO.findById(ProcessoAdministrativo.class, model.getProcessoOutorgaTransferido().getId());

        retificacaoOutorgaBO.snapshotTransferenciaProcessoTransferido((Outorga) processo, model, tecnicoLogado);
    }

    @Override
    public void concluirAnaliseProcessoRenovado(Outorga model, Pessoa tecnicoLogado) {
//		ProcessoAdministrativo processo = processoAdministrativoBO.findById(ProcessoAdministrativo.class, model.getProcessoOutorgaRenovacao().getId());

        retificacaoOutorgaBO.snapshotTransferenciaProcessoRenovado(model, tecnicoLogado);
    }

    @Override
    public void notificaCancelamentoOutorga(Outorga model) throws SGIException {
        List<Pessoa> pessoas = processoAdministrativoBO.getPessoas(model);
        boolean ocorreuErro = false;

        for (Pessoa pessoa : pessoas) {
            try {
                if (pessoa.getEmail() != null) {
                    MailSenderUtil mail = new MailSenderUtil("", "");

                    String messageTemplate = mail.templateFromFile("outorga/templates/confirmcancelamento.html");

                    Map<String, Object> map = new HashMap<String, Object>();
                    map.put("PESSOA.NOME", pessoa.getNomePessoa());
                    map.put("OUTORGA.NUMERO", model.getNumero().toString());
                    map.put("OUTORGA.CODE", getEncodeB64IdOutorga(model));
                    map.put("SERVER.HOST", mail.getHostName());

                    // Prepara o texto e template do e-mail
                    String messageBody = XMail.transformMailTemplate(messageTemplate, map);

                    mail.addEmail(pessoa.getEmail());
                    mail.setSubject("ÓRGÃO AMBIENTAL - Outorga-MS");
                    mail.setMessage(messageBody);
                    mail.send();
                }
            } catch (Exception e) {
                logger.error(e.getMessage(), e);

                ocorreuErro = true;
            }
        }

        if (ocorreuErro) {
            throw new SGIErrorException("Ocorreu um erro ao enviar o email para os participes do processo. Verifique se os participes do processos estão com seus emails atualizados.");
        }
    }

    private Object getEncodeB64IdOutorga(Outorga model) {
        Integer id = model.getId() + ((1024 * 11) * 3);
        return Base64.encodeBytes(id.toString().getBytes());
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<ProcessoOutorgaDeclaracaoUso> findDURHsByAquifero(DeclaracaoUso durh, CorpoDagua aquifero) {
        if (aquifero == null)
            return null;


        String sql = "Select podu From ProcessoOutorgaDeclaracaoUso podu, MemoriaCalculoCaptacaoSubterranea mccs "
                + "Where mccs.id = podu.memoriaCalculoDisponibilidadeHidrica.id And (podu.processoOutorga.situacaoOutorga in :situacaoOutorga AND "
                + "podu.processoOutorga.situacaoProcesso = :situacaoProcesso) "
                + "And podu.declaracaoUso.tipoPontoInterferencia = :tipoPontoInterferencia "
                + "And mccs.aquifero = :aquifero "
                + "And EXISTS(SELECT pd FROM ProcessoOutorgaDeclaracaoUso pd, Etapa e, Tramitacao t "
                + "WHERE pd.processoOutorga.tramitacaoAtual = t "
                + "And pd = podu "
                + "And e = t.etapa "
                + "And e.tipo = :tipoEtapa) "
                + "And EXISTS(SELECT d FROM DebitoAquifero d where d.processoOutorga = "
                + "podu.processoOutorga and d.declaracaoUso = podu.declaracaoUso) "
                + "order by podu.processoOutorga.dataAprovacao";

        Query query = dao.createQuery(sql);

        return query.setParameter("situacaoOutorga", EnumSet.of(SituacaoOutorga.CRIADO,
                SituacaoOutorga.DEFERIDO))
                .setParameter("situacaoProcesso", SituacaoProcesso.ATIVO)
                .setParameter("tipoPontoInterferencia", TipoPontoInterferencia.CAPTACAOSUBTERRANEA)
                .setParameter("aquifero", aquifero)
                .setParameter("tipoEtapa", TipoEtapa.ARQUIVO_DEFERIDO).getResultList();

    }

    /**
     * Volume Anual Requerido (m³): para cada ano do Regime de Captação o
     * sistema deve calcular o volume total ((vazão de captação * horas/dia * dias/mês)
     * * meses/ano). O valor do Volume Anual Requerido será o maior valor
     * encontrado dentre todos os Regimes de Captação da DURH
     *
     * @param DURH
     * @return
     */
    private Double calculaValorAnualRequerido(DeclaracaoUso DURH) throws SGIException {

        Double var = 0d;
        List<ConfiguracaoVazaoCaptacao> cvcList;
        cvcList = dao.<ConfiguracaoVazaoCaptacao>runNamedQuery("ConfiguracaoVazaoCaptacao.findAllByDeclaracaoUso")
                .setParam("declaracaoUso", DURH).getResultList();
        Double valorVazao, tmp;
        for (ConfiguracaoVazaoCaptacao cvc : cvcList) {
            valorVazao = cvc.getCapacidade();
            if (UnidadeVazao.LITROS_POR_SEGUNDO.equals(cvc.getUnidadeVazaoCaptacao())) {
                valorVazao *= METROS_CUBICOS_POR_HORA.getFator();
            }
            tmp = valorVazao * (cvc.getHorasDia() + (cvc.getMinutosDia() / 60.0)) * cvc.getDiaMes() * cvc.getConfiguracaoVazaoCaptacaoMesesAnos().size();
            if (tmp > var) {
                var = tmp;
            }
        }
        return var;
    }

    @Override
    public MemoriaCalculoCaptacaoSubterranea saveMemoriaCalculoDisponibilidadeHidrica(
            Outorga model, DeclaracaoUso declaracaoUso,
            MemoriaCalculoCaptacaoSubterranea mcdh) throws Exception {
        ProcessoOutorgaDeclaracaoUso podu = getProcessoOutorgaDeclaracaoUso(model, declaracaoUso);

        mcdh.setDataCriacao(new Date());
        memoriaCalculoCaptacaoSubterraneaBO.save(mcdh);
        podu.setMemoriaCalculoDisponibilidadeHidrica(mcdh);
        processoOutorgaDeclaracaoUsoBO.save(podu);

        dao.flush();
        model.getOutorgaDeclaracoesUso().clear();
        model.getOutorgaDeclaracoesUso().addAll(processoOutorgaBO.getProcessoOutorgaDeclaracaoUso(model));

        return mcdh;
    }

    private ProcessoOutorgaDeclaracaoUso getProcessoOutorgaDeclaracaoUso(
            Outorga model, DeclaracaoUso declaracaoUso) throws Exception {
        String sql = "SELECT podu FROM ProcessoOutorgaDeclaracaoUso  podu  "
                + "WHERE podu.processoOutorga = :processoOutorga And "
                + " podu.declaracaoUso = :declaracaoUso "
                + " And podu.processoOutorga.referencia is null ";
        if (!SituacaoDeclaracaoUso.EM_SOLICITACAO.equals(declaracaoUso.getSituacao())) {
            sql += " And podu.declaracaoUso.referencia is null ";
        }
        Query query = dao.createQuery(sql);
        ProcessoOutorgaDeclaracaoUso podu = (ProcessoOutorgaDeclaracaoUso) query
                .setParameter("processoOutorga", model)
                .setParameter("declaracaoUso", declaracaoUso)
                .getResultList().get(0);
        return podu;
    }

    private void atualizaVolumeAtualMunicipiosAquifero(MemoriaCalculoCaptacaoSubterranea memoriaCalculoCaptacaoSubterranea, boolean save) {
        List<CorpoDaguaMunicipio> corpoDaguaMunicipios = corpoDaguaBO.getMunicipios(memoriaCalculoCaptacaoSubterranea.getAquifero());
        Double totalDebitado = new Double(0);
        for (CorpoDaguaMunicipio corpoDaguaMunicipio : corpoDaguaMunicipios) {
            Double debito = (NumberUtil.getDoubleOrZero(memoriaCalculoCaptacaoSubterranea.getVolumeAnualRequerido()) * NumberUtil.getDoubleOrZero(corpoDaguaMunicipio.getPercentualMunicipioAquifero()));
            totalDebitado += debito;
            Double saldo = NumberUtil.getDoubleOrZero(corpoDaguaMunicipio.getVolumeExplotavelAtualMunicipio()) - debito;
            loggerAquifero.info("           Município: " + corpoDaguaMunicipio.getMunicipio().getNome());
            loggerAquifero.info("           Volume Explotável Município Anterior: " + Util.formatNumber(NumberUtil.getDoubleOrZero(corpoDaguaMunicipio.getVolumeExplotavelAtualMunicipio())));
            corpoDaguaMunicipio.setVolumeExplotavelAtualMunicipio(saldo);
            if (save) {
                corpoDaguaMunicipioBO.save(corpoDaguaMunicipio);
                loggerAquifero.info("           Volume Explotável Município Atual: " + Util.formatNumber(NumberUtil.getDoubleOrZero(corpoDaguaMunicipio.getVolumeExplotavelAtualMunicipio())));
            }
            loggerAquifero.info("           Volume Debitado Município: " + Util.formatNumber(debito));
        }
        loggerAquifero.info("           Volume Total Debitado Municípios: " + Util.formatNumber(totalDebitado));
    }

    @Override
    public boolean validaVolumeAtualMunicipiosAquifero(MemoriaCalculoCaptacaoSubterranea memoriaCalculoCaptacaoSubterranea) throws SGIException {
        List<CorpoDaguaMunicipio> corpoDaguaMunicipios = corpoDaguaBO.getMunicipios(memoriaCalculoCaptacaoSubterranea.getAquifero());
        for (CorpoDaguaMunicipio corpoDaguaMunicipio : corpoDaguaMunicipios) {
            Double saldo = NumberUtil.getDoubleOrZero(corpoDaguaMunicipio.getVolumeExplotavelAtualMunicipio()) - (NumberUtil.getDoubleOrZero(memoriaCalculoCaptacaoSubterranea.getVolumeAnualRequerido()) * NumberUtil.getDoubleOrZero(corpoDaguaMunicipio.getPercentualMunicipioAquifero()));
            if (saldo < 0) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean validaVolumeAtualSistemaAquiferoMunicipio(MemoriaCalculoCaptacaoSubterranea mcdh, Municipio municipio) {
        CorpoDaguaMunicipio corpoDaguaMunicipio = new CorpoDaguaMunicipio();
        try {
            corpoDaguaMunicipio = corpoDaguaBO.findCorpoDaguaMunicipio(mcdh.getAquifero(), municipio);
        } catch (Exception e) {
            throw new SGIErrorException("Erro: não foi possível encontrar o corpo d'agua do município");
        }

        Double saldo = NumberUtil.getDoubleOrZero(corpoDaguaMunicipio.getVolumeExplotavelAtualMunicipio()) - NumberUtil.getDoubleOrZero(mcdh.getVolumeAnualRequerido());
        if (saldo < 0) {
            return false;
        }
        return true;
    }

    @Override
    public boolean validaVolumeAtualSistemaAquifero(MemoriaCalculoCaptacaoSubterranea mcdh) {
        Double saldo = NumberUtil.getDoubleOrZero(mcdh.getReservaExplotavelAquiferoAntesOutorga()) - NumberUtil.getDoubleOrZero(mcdh.getVolumeAnualRequerido());
        if (saldo < 0) {
            return false;
        }
        return true;
    }

    @Override
    public Map<String, String> geraGraficoHistoricoAquiferoPortaria(CorpoDagua aquifero) throws java.text.ParseException {

        //List<PortariaOutorga> portarias = findAllPortariasMock();
        List<PortariaOutorga> portarias = getHistoricoPortaria(aquifero);
        Map<String, String> grafico = new LinkedHashMap<String, String>();

        if (portarias == null || portarias.size() < 1) {
            grafico.put("01/2014", "0");
            grafico.put("02/2014", "0");
            return grafico;
        }

        // Portaria mais antiga
        PortariaOutorga antiga = portarias.get(0);
        PortariaOutorga nova = portarias.get(portarias.size() - 1);
        Calendar cal = new GregorianCalendar();

        Date dataNova = padronizaData(nova.getDataEmissao());

        Map<Date, Double> volume = new LinkedHashMap<Date, Double>();


        HashSet<String> declaracoesJaUsadas = new HashSet<String>();

        for (PortariaOutorga portaria : portarias) {
            Date emissaoPortaria = padronizaData(portaria.getDataEmissao());
            List<ProcessoOutorgaDeclaracaoUso> poduList = portaria.getOutorga().getOutorgaDeclaracoesUso();
            for (ProcessoOutorgaDeclaracaoUso podu : poduList) {
                if (podu.getDeclaracaoUso().getTipoPontoInterferencia() == TipoPontoInterferencia.CAPTACAOSUBTERRANEA) {
                    if (!declaracoesJaUsadas.contains(podu.getDeclaracaoUso().getNumero())) {
                        if (podu.getMemoriaCalculoDisponibilidadeHidrica() != null) {
                            Double volExistente = volume.get(emissaoPortaria);
                            if (volExistente == null) {
                                volExistente = 0d;
                            }
                            volume.put(emissaoPortaria, volExistente + ((MemoriaCalculoCaptacaoSubterranea) podu.getMemoriaCalculoDisponibilidadeHidrica()).getVolumeAnualRequerido());
                            declaracoesJaUsadas.add(podu.getDeclaracaoUso().getNumero());
                        }
                    }
                }
            }
        }
        // valor inicial do volume do aquifero que vai diminuindo conforme os meses
        Double volumeAquifero = aquifero.getReservaTotalExplotavel();

        if (volumeAquifero == null) {
            volumeAquifero = Double.valueOf(0);
        }

        // Um mes antes da portaria mais antiga, insere dados no grafico como se houvesse uma portaria para
        // o volume original do aquifero - isso faz que aparecam dados no grafico mesmo com uma sï¿½ portaria disponivel
        // ou varias portarias no mesmo mes
        cal.setTime(antiga.getDataEmissao());
        cal.add(Calendar.MONTH, -1);
        grafico.put(format(cal.getTime()), formataDouble(volumeAquifero));


        // inc serve de data de iteracao
        Date inc = padronizaData(antiga.getDataEmissao());
        cal.setTime(inc);
        // Enquanto a data de iteracao for menor ou igual a data da portaria mais nova
        while (inc.before(dataNova) || inc.equals(dataNova)) {
            // Se tem ocorrencia naquele mes, subtrai do volume do aquifero
            if (volume.get(inc) != null) {
                volumeAquifero -= volume.get(inc);
            }
            // Coloca no map os dados cartesianos. Ex: (01/2015, 1616236.89)
            grafico.put(format(inc), formataDouble(volumeAquifero));
            // incrementa em 1 mes
            cal.add(Calendar.MONTH, 1);
            inc = cal.getTime();
        }
        return grafico;
    }

    private Date padronizaData(Date data) {
        Calendar cal = new GregorianCalendar();
        cal.setTime(data);
        cal.set(Calendar.DAY_OF_MONTH, 1);
        cal.set(Calendar.MINUTE, 1);
        cal.set(Calendar.SECOND, 1);
        cal.set(Calendar.MILLISECOND, 1);
        cal.set(Calendar.HOUR, 1);
        return cal.getTime();
    }

    private List<PortariaOutorga> getHistoricoPortaria(CorpoDagua aquifero) {
        List<Municipio> listMun = new ArrayList<Municipio>();
        List<CorpoDaguaMunicipio> cdmList = corpoDaguaBO.getMunicipios(aquifero);
        for (CorpoDaguaMunicipio cdm : cdmList) {
            listMun.add(cdm.getMunicipio());
        }
        return dao.<PortariaOutorga>runNamedQuery("PortariaOutorga.findPortariaHistorico").
                setParam("situacaoPortaria", SituacaoPortariaOutorga.EMITIDA).
                setParam("tipoPontoInterferencia", TipoPontoInterferencia.CAPTACAOSUBTERRANEA).
                setParam("aquifero", aquifero).getResultList();
    }

    private String formataDouble(Double val) {
        BigDecimal valor = new BigDecimal(val).setScale(2, RoundingMode.HALF_UP);
        return valor.toString();
    }

    public static String format(Date date) {
        DateFormat df = new SimpleDateFormat("MM/yyyy");
        return df.format(date);
    }

    @SuppressWarnings("unchecked")
    @Override
    public String buscaTiposPontoInterferenciaFormatados(Outorga outorga) {
        if (outorga == null) {
            return "";
        }
        Query query = dao.createQuery(
                "select podu.declaracaoUso.tipoPontoInterferencia From ProcessoOutorgaDeclaracaoUso podu  "
                        + "where podu.processoOutorga.id=:id").setParameter("id", outorga.getId());

        List<TipoPontoInterferencia> tiposPontoInterferencia = query.getResultList();
        if (tiposPontoInterferencia == null || tiposPontoInterferencia.size() == 0 || tiposPontoInterferencia.get(0) == null) {
            return "---";
        }
        List<String> tipos = new ArrayList<String>();
        for (TipoPontoInterferencia tipoPontoInterferencia : tiposPontoInterferencia) {
            if (!tipos.contains(tipoPontoInterferencia.getValor())) {
                tipos.add(tipoPontoInterferencia.getValor());
            }
        }
        return tipos.toString().substring(1, tipos.toString().length() - 1);
    }

    @SuppressWarnings("unchecked")
    @Override
    public String buscaTiposFinalidadeUsoFormatados(Outorga outorga) {
        if (outorga == null) {
            return "---";
        }

        Query query = dao.createQuery(
                "select processoOutorgaDeclaracaoUso From ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso  "
                        + "where processoOutorgaDeclaracaoUso.processoOutorga.id=:id").setParameter("id", outorga.getId());

        List<ProcessoOutorgaDeclaracaoUso> processoOutorgaDeclaracaoUsos = query.getResultList();

        if (processoOutorgaDeclaracaoUsos == null || processoOutorgaDeclaracaoUsos.isEmpty()) {
            return "---";
        }

        List<String> tipos = new ArrayList<String>();

        for (ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso : processoOutorgaDeclaracaoUsos) {
            if (processoOutorgaDeclaracaoUso.getDeclaracaoUso().getTipoFinalidadeUso() != null) {
                if (!tipos.contains(processoOutorgaDeclaracaoUso.getDeclaracaoUso().getTipoFinalidadeUso().getValorByPontoInterferencia(processoOutorgaDeclaracaoUso.getDeclaracaoUso().getTipoPontoInterferencia().getValor()))) {
                    tipos.add(processoOutorgaDeclaracaoUso.getDeclaracaoUso().getTipoFinalidadeUso().getValorByPontoInterferencia(processoOutorgaDeclaracaoUso.getDeclaracaoUso().getTipoPontoInterferencia().getValor()));
                }
            }
        }
        if (!tipos.isEmpty()) {
            return tipos.toString().substring(1, tipos.toString().length() - 1);
        } else {
            return "---";
        }
    }

    @Override
    public void calculaVariacaoReservaExplotavel(DeclaracaoUso DURH,
                                                 Map<DeclaracaoUso, MemoriaCalculoCaptacaoSubterranea> memoriaCalculoDisponibilidadeHidricaMap) throws Exception {

        MemoriaCalculoCaptacaoSubterranea mcdh = memoriaCalculoDisponibilidadeHidricaMap.get(DURH);
        if (mcdh.getAquifero() == null || mcdh.getTipoOcorrenciaAquifero() == null) {
            return;
        }
        // Calculo das reservas remanescentes do tipo confinado
        CorpoDagua aquifero = mcdh.getAquifero();
        Double valorAnualReq = calculaValorAnualRequerido(DURH);
        mcdh.setVolumeAnualRequerido(valorAnualReq);
        mcdh.setReservaExplotavelAquiferoAntesOutorga(aquifero.getVolumeExplotavelAtual());
        mcdh.setReservaExplotavelAquiferoDepoisOutorga(aquifero.getVolumeExplotavelAtual() - valorAnualReq);
        if (mcdh.getReservaExplotavelAquiferoDepoisOutorga() < 0) {
            DURH.setVazaoInsuficiente(true);
        }
        // Calculo exclusivo dos reservas remanescentes do tipo aflorante
        if (mcdh.getTipoOcorrenciaAquifero() == TipoOcorrenciaAquifero.AFLORANTE) {
            CorpoDaguaMunicipio cdm = corpoDaguaBO.findCorpoDaguaMunicipio(aquifero, DURH.getPontoInterferencia().getMunicipioPonto());
            mcdh.setReservaExplotavelAquiferoAfloranteMunicipioAntesOutorga(cdm.getVolumeExplotavelAtualMunicipio());
            mcdh.setReservaExplotavelAquiferoAfloranteMunicipioDepoisOutorga(cdm.getVolumeExplotavelAtualMunicipio() - valorAnualReq);
            if (mcdh.getReservaExplotavelAquiferoAfloranteMunicipioDepoisOutorga() < 0) {
                DURH.setVazaoInsuficiente(true);
                return;
            }
        }// No regime confinado temos que verificar se todos os municipios do aquifero nao negativaram seu volume atual explotavel
        else if (!validaVolumeAtualMunicipiosAquifero(mcdh)) {
            DURH.setVazaoInsuficiente(true);
        }

    }

    @SuppressWarnings("unchecked")
    @Override
    public void atualizaDebitoAquifero(Outorga model, Map<DeclaracaoUso, MemoriaCalculoCaptacaoSubterranea> memoriaCalculoCaptacaoSubterraneaMap) throws Exception {
        loggerAquifero.info("### Início Débito Aquíferos ###");
        for (DeclaracaoUso declaracaoUso : memoriaCalculoCaptacaoSubterraneaMap.keySet()) {
            String sql = "SELECT d FROM DebitoAquifero d WHERE d.declaracaoUso = :declaracaoUso";
            Query query = dao.createQuery(sql);
            List<DebitoAquifero> debitoAquiferos = (List<DebitoAquifero>) query.setParameter("declaracaoUso", declaracaoUso).getResultList();
            DebitoAquifero debitoAquifero = null;

            if (debitoAquiferos != null && debitoAquiferos.size() > 0) {
                debitoAquifero = debitoAquiferos.get(0);
            } else if (debitoAquifero == null) {
                debitoAquifero = new DebitoAquifero();
            }
            if (memoriaCalculoCaptacaoSubterraneaMap.get(declaracaoUso).getAquifero() != null) {
                Double retirado = memoriaCalculoCaptacaoSubterraneaMap.get(declaracaoUso).getVolumeAnualRequerido();
                CorpoDagua aquifero = memoriaCalculoCaptacaoSubterraneaMap.get(declaracaoUso).getAquifero();
                debitoAquifero.setProcessoOutorga(model);
                debitoAquifero.setDeclaracaoUso(declaracaoUso);
                debitoAquifero.setVolumeAnualRetirado(retirado);
                debitoAquifero.setAquifero(aquifero);
                debitoAquiferoBO.save(debitoAquifero);

                if (!declaracaoUso.getAquiferoSemMunicipio()) {
                    calculaVariacaoReservaExplotavel(declaracaoUso, memoriaCalculoCaptacaoSubterraneaMap);
                }

                MemoriaCalculoCaptacaoSubterranea memoriaCalculoCaptacaoSubterranea = memoriaCalculoCaptacaoSubterraneaMap.get(declaracaoUso);

                loggerAquifero.info(declaracaoUso.getNumero() + " Ponto de Interferência: " + declaracaoUso.getTipoPontoInterferencia().getValor() + " Finalidade de Uso: " + declaracaoUso.getTipoFinalidadeUso().getValor());
                loggerAquifero.info("   Memória de Calculo ");
                loggerAquifero.info("   Aquífero: " + memoriaCalculoCaptacaoSubterranea.getAquifero().getNome());
                loggerAquifero.info("       Volume Explotável Atual: " + Util.formatNumber(NumberUtil.getDoubleOrZero(memoriaCalculoCaptacaoSubterranea.getAquifero().getVolumeExplotavelAtual())));
                loggerAquifero.info("   Tipo Ocorrência Aquífero: " + memoriaCalculoCaptacaoSubterranea.getTipoOcorrenciaAquifero().getValor());
                loggerAquifero.info("   Volume Explotável Aquífero Antes do Estorno: " + Util.formatNumber(NumberUtil.getDoubleOrZero(memoriaCalculoCaptacaoSubterranea.getReservaExplotavelAquiferoAntesOutorga())));
                if (TipoOcorrenciaAquifero.AFLORANTE.equals(memoriaCalculoCaptacaoSubterranea.getTipoOcorrenciaAquifero())) {
                    loggerAquifero.info("   Volume Explotável Aquífero Município Antes do Estorno: " + Util.formatNumber(NumberUtil.getDoubleOrZero(memoriaCalculoCaptacaoSubterranea.getReservaExplotavelAquiferoAfloranteMunicipioAntesOutorga())));
                }

                CorpoDagua corpoDagua = memoriaCalculoCaptacaoSubterranea.getAquifero();
                loggerAquifero.info("### Debitando Aquífero ###");
                loggerAquifero.info("           Volume Explotável Anterior: " + Util.formatNumber(NumberUtil.getDoubleOrZero(corpoDagua.getVolumeExplotavelAtual())));
                //corpoDagua.setVolumeExplotavelAtual(mcdh.getReservaExplotavelAquiferoDepoisOutorga());
                corpoDagua.setVolumeExplotavelAtual(corpoDagua.getVolumeExplotavelAtual() - retirado);
                corpoDaguaBO.save(corpoDagua);
                loggerAquifero.info("           Volume Explotável Atual: " + Util.formatNumber(NumberUtil.getDoubleOrZero(corpoDagua.getVolumeExplotavelAtual())));
                loggerAquifero.info("           Volume Debitado: " + Util.formatNumber(NumberUtil.getDoubleOrZero(memoriaCalculoCaptacaoSubterranea.getVolumeAnualRequerido())));
                loggerAquifero.info("### Débito Aquífero Concluído ###");

                loggerAquifero.info("### Debitando Aquíferos Municípios ###");
                if (TipoOcorrenciaAquifero.AFLORANTE.equals(memoriaCalculoCaptacaoSubterranea.getTipoOcorrenciaAquifero())) {
                    CorpoDaguaMunicipio corpoDaguaMunicipio = corpoDaguaBO.findCorpoDaguaMunicipio(corpoDagua, declaracaoUso.getPontoInterferencia().getMunicipioPonto());
                    if (corpoDaguaMunicipio != null) {
                        loggerAquifero.info("           Município: " + corpoDaguaMunicipio.getMunicipio().getNome());
                        loggerAquifero.info("           Volume Explotável Município Anterior: " + Util.formatNumber(NumberUtil.getDoubleOrZero(corpoDaguaMunicipio.getVolumeExplotavelAtualMunicipio())));
                        corpoDaguaMunicipio.setVolumeExplotavelAtualMunicipio(corpoDaguaMunicipio.getVolumeExplotavelAtualMunicipio() - retirado);
                        corpoDaguaMunicipioBO.save(corpoDaguaMunicipio);
                        loggerAquifero.info("           Volume Explotável Município Atual: " + Util.formatNumber(NumberUtil.getDoubleOrZero(corpoDaguaMunicipio.getVolumeExplotavelAtualMunicipio())));
                        loggerAquifero.info("           Volume Estornado Município: " + Util.formatNumber(NumberUtil.getDoubleOrZero(retirado)));
                    }
                } else {
                    atualizaVolumeAtualMunicipiosAquifero(memoriaCalculoCaptacaoSubterranea, true);
                }
                loggerAquifero.info("### Débitos Aquíferos Municípios Concluídos ###");
            }
        }
        loggerAquifero.info("### Débitos Aquíferos Concluídos ###");
    }

    @Override
    public void validarSaldoAquifero(Outorga model, Map<DeclaracaoUso, MemoriaCalculoCaptacaoSubterranea> memoriaCalculoCaptacaoSubterraneaMap) throws Exception {
        List<DeclaracaoUso> durhsEstornarDebito = getDurhsQueDevemEstornarDebitoAquiferos(model, memoriaCalculoCaptacaoSubterraneaMap);
        if (!durhsEstornarDebito.isEmpty()) {
            loggerAquifero.info("### Início Validação do Estorno Débitos Aquíferos ###");
            loggerAquifero.info("Validando Estorno Saldo Aquíferos (ValidarSaldoAquifero)");
            for (DeclaracaoUso declaracaoUso : durhsEstornarDebito) {
                loggerAquifero.info(declaracaoUso.getNumero() + " Ponto de Interferência: " + declaracaoUso.getTipoPontoInterferencia().getValor() + " Finalidade de Uso: " + declaracaoUso.getTipoFinalidadeUso().getValor());
                MemoriaCalculoCaptacaoSubterranea memoriaCalculoCaptacaoSubterranea = getMemoriaCalculoCaptacaoSubterraneaProcessoOutorgaDireitoUsoByDeclaracaoUso(model.getProcessoOutorgaPreventiva(), declaracaoUso);
                if (memoriaCalculoCaptacaoSubterranea != null) {
                    loggerAquifero.info("   Memória de Calculo ");
                    loggerAquifero.info("   Aquífero: " + memoriaCalculoCaptacaoSubterranea.getAquifero().getNome());
                    loggerAquifero.info("       Volume Explotável Atual: " + Util.formatNumber(NumberUtil.getDoubleOrZero(memoriaCalculoCaptacaoSubterranea.getAquifero().getVolumeExplotavelAtual())));
                    loggerAquifero.info("   Tipo Ocorrência Aquífero: " + memoriaCalculoCaptacaoSubterranea.getTipoOcorrenciaAquifero().getValor());
                    loggerAquifero.info("   Volume Explotável Aquífero Antes do Estorno: " + Util.formatNumber(NumberUtil.getDoubleOrZero(memoriaCalculoCaptacaoSubterranea.getReservaExplotavelAquiferoAntesOutorga())));
                    if (TipoOcorrenciaAquifero.AFLORANTE.equals(memoriaCalculoCaptacaoSubterranea.getTipoOcorrenciaAquifero())) {
                        loggerAquifero.info("   Volume Explotável Aquífero Município Antes do Estorno: " + Util.formatNumber(NumberUtil.getDoubleOrZero(memoriaCalculoCaptacaoSubterranea.getReservaExplotavelAquiferoAfloranteMunicipioAntesOutorga())));
                    }
                    estornaDebitoAquiferos(declaracaoUso, memoriaCalculoCaptacaoSubterranea);
                }
            }
            atualizaDebitoAquifero(model, memoriaCalculoCaptacaoSubterraneaMap);
            loggerAquifero.info("### Fim Validação do Acerto dos Aquíferos ###");
        }
    }

    private MemoriaCalculoCaptacaoSubterranea getMemoriaCalculoCaptacaoSubterraneaProcessoOutorgaDireitoUsoByDeclaracaoUso(Outorga model, DeclaracaoUso declaracaoUso) {
        for (ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso : model.getOutorgaDeclaracoesUso()) {
            if (processoOutorgaDeclaracaoUso.declaracaoUso.equals(declaracaoUso) || processoOutorgaDeclaracaoUso.declaracaoUso.equals(declaracaoUso.getReferencia()))
                return (MemoriaCalculoCaptacaoSubterranea) processoOutorgaDeclaracaoUso.getMemoriaCalculoDisponibilidadeHidrica();
            continue;
        }
        return null;
    }

    private List<DeclaracaoUso> getDurhsQueDevemEstornarDebitoAquiferos(Outorga model, Map<DeclaracaoUso, MemoriaCalculoCaptacaoSubterranea> memoriaCalculoCaptacaoSubterraneaMap) {
        List<DeclaracaoUso> durhsEstornarDebito = new ArrayList<DeclaracaoUso>();
        List<DeclaracaoUso> durhsProcessoAtual = getListDurhsByProcessosOutorgaDeclaraoDeUso(model.getOutorgaDeclaracoesUso());

        for (DeclaracaoUso declaracaoUso : durhsProcessoAtual) {
            if (declaracaoUso.isCaptacaoSubterranea() && isVazaoTipoAquiferoOuAquiferoDispHidricaPreRequisitoDiferenteProcessoAtual(model, declaracaoUso, memoriaCalculoCaptacaoSubterraneaMap)) {
                if (declaracaoUso.getReferencia() != null) {
                    durhsEstornarDebito.add(declaracaoUso.getReferencia());
                } else {
                    durhsEstornarDebito.add(declaracaoUso);
                }
            }
        }

        return durhsEstornarDebito;
    }

    private boolean isVazaoTipoAquiferoOuAquiferoDispHidricaPreRequisitoDiferenteProcessoAtual(Outorga model, DeclaracaoUso declaracaoUso, Map<DeclaracaoUso, MemoriaCalculoCaptacaoSubterranea> memoriaCalculoCaptacaoSubterraneaMap) {
        MemoriaCalculoCaptacaoSubterranea memoriaCalculoCaptacaoSubterraneaPreRequisito = getMemoriaCalculoCaptacaoSubterraneaProcessoOutorgaDireitoUsoByDeclaracaoUso(model.getProcessoOutorgaPreventiva(), declaracaoUso);
        MemoriaCalculoCaptacaoSubterranea memoriaCalculoCaptacaoSubterraneaProcessoAtual = memoriaCalculoCaptacaoSubterraneaMap.get(declaracaoUso);
        if (memoriaCalculoCaptacaoSubterraneaPreRequisito != null && memoriaCalculoCaptacaoSubterraneaProcessoAtual != null &&
                (!memoriaCalculoCaptacaoSubterraneaPreRequisito.getAquifero().equals(memoriaCalculoCaptacaoSubterraneaProcessoAtual.getAquifero()) ||
                        !memoriaCalculoCaptacaoSubterraneaPreRequisito.getTipoOcorrenciaAquifero().equals(memoriaCalculoCaptacaoSubterraneaProcessoAtual.getTipoOcorrenciaAquifero()) ||
                        !memoriaCalculoCaptacaoSubterraneaPreRequisito.getVolumeAnualRequerido().equals(memoriaCalculoCaptacaoSubterraneaProcessoAtual.getVolumeAnualRequerido()))) {
            return true;
        }
        loggerAquifero.info("### Estorno não será realizado ###");
        loggerAquifero.info("		Encontrou Memória de Cálculo do Processo Anterior: " + (memoriaCalculoCaptacaoSubterraneaPreRequisito != null ? "SIM" : "NÃO"));
        loggerAquifero.info("		Encontrou Memória de Cálculo do Processo Atual: " + (memoriaCalculoCaptacaoSubterraneaProcessoAtual != null ? "SIM" : "NÃO"));
        loggerAquifero.info("		Mudou o Aquífero: " + (!memoriaCalculoCaptacaoSubterraneaPreRequisito.getAquifero().equals(memoriaCalculoCaptacaoSubterraneaProcessoAtual.getAquifero()) ? "SIM" : "NÃO"));
        loggerAquifero.info("		Mudou o Tipo do Aquífero: " + (!memoriaCalculoCaptacaoSubterraneaPreRequisito.getTipoOcorrenciaAquifero().equals(memoriaCalculoCaptacaoSubterraneaProcessoAtual.getTipoOcorrenciaAquifero()) ? "SIM" : "NÃO"));
        loggerAquifero.info("		Mudou a Vazão (volume Explotável Anual): " + (!memoriaCalculoCaptacaoSubterraneaPreRequisito.getVolumeAnualRequerido().equals(memoriaCalculoCaptacaoSubterraneaProcessoAtual.getVolumeAnualRequerido()) ? "SIM" : "NÃO"));
        return false;
    }

    private void estornaDebitoAquiferos(DeclaracaoUso declaracaoUso, MemoriaCalculoCaptacaoSubterranea memoriaCalculoCaptacaoSubterranea) throws Exception {
        loggerAquifero.info("### Estornando Débitos Aquíferos ###");
        estornaDebitoAquifero(memoriaCalculoCaptacaoSubterranea);
        estornaDebitoAquiferoMunicipio(declaracaoUso, memoriaCalculoCaptacaoSubterranea);
        loggerAquifero.info("### Estornos de Débitos Aquíferos Concluídos ###");
    }

    private void estornaDebitoAquifero(MemoriaCalculoCaptacaoSubterranea memoriaCalculoCaptacaoSubterranea) {
        loggerAquifero.info("### Estornando Débito Aquífero ###");
        CorpoDagua corpoDagua = memoriaCalculoCaptacaoSubterranea.getAquifero();
        loggerAquifero.info("           Volume Explotável Anterior: " + Util.formatNumber(NumberUtil.getDoubleOrZero(corpoDagua.getVolumeExplotavelAtual())));
        corpoDagua.setVolumeExplotavelAtual(corpoDagua.getVolumeExplotavelAtual() + memoriaCalculoCaptacaoSubterranea.getVolumeAnualRequerido());
        corpoDaguaBO.save(corpoDagua);
        loggerAquifero.info("           Volume Explotável Atual: " + Util.formatNumber(NumberUtil.getDoubleOrZero(corpoDagua.getVolumeExplotavelAtual())));
        loggerAquifero.info("           Volume Estornado: " + Util.formatNumber(NumberUtil.getDoubleOrZero(memoriaCalculoCaptacaoSubterranea.getVolumeAnualRequerido())));
        loggerAquifero.info("### Estorno Débito Aquífero Concluído ###");
    }

    private void estornaDebitoAquiferoMunicipio(DeclaracaoUso declaracaoUso, MemoriaCalculoCaptacaoSubterranea memoriaCalculoCaptacaoSubterranea) throws Exception {
        loggerAquifero.info("### Estornando Débitos Aquíferos Municípios ###");
        CorpoDagua corpoDagua = memoriaCalculoCaptacaoSubterranea.getAquifero();
        if (TipoOcorrenciaAquifero.AFLORANTE.equals(memoriaCalculoCaptacaoSubterranea.getTipoOcorrenciaAquifero())) {
            CorpoDaguaMunicipio corpoDaguaMunicipio = corpoDaguaBO.findCorpoDaguaMunicipio(corpoDagua, declaracaoUso.getPontoInterferencia().getMunicipioPonto());
            if (corpoDaguaMunicipio != null) {
                loggerAquifero.info("           Município: " + corpoDaguaMunicipio.getMunicipio().getNome());
                loggerAquifero.info("           Volume Explotável Município Anterior: " + Util.formatNumber(NumberUtil.getDoubleOrZero(corpoDaguaMunicipio.getVolumeExplotavelAtualMunicipio())));
                corpoDaguaMunicipio.setVolumeExplotavelAtualMunicipio(corpoDaguaMunicipio.getVolumeExplotavelAtualMunicipio() + memoriaCalculoCaptacaoSubterranea.getVolumeAnualRequerido());
                corpoDaguaMunicipioBO.save(corpoDaguaMunicipio);
                loggerAquifero.info("           Volume Explotável Município Atual: " + Util.formatNumber(NumberUtil.getDoubleOrZero(corpoDaguaMunicipio.getVolumeExplotavelAtualMunicipio())));
                loggerAquifero.info("           Volume Estornado Município: " + Util.formatNumber(NumberUtil.getDoubleOrZero(memoriaCalculoCaptacaoSubterranea.getVolumeAnualRequerido())));
            }
        } else {
            List<CorpoDaguaMunicipio> corpoDaguaBOMunicipios = corpoDaguaBO.getMunicipios(corpoDagua);
            Double totalDebitado = new Double(0);
            for (CorpoDaguaMunicipio corpoDaguaMunicipio : corpoDaguaBOMunicipios) {
                Double debito = (NumberUtil.getDoubleOrZero(memoriaCalculoCaptacaoSubterranea.getVolumeAnualRequerido()) * NumberUtil.getDoubleOrZero(corpoDaguaMunicipio.getPercentualMunicipioAquifero()));
                totalDebitado += debito;
                Double saldo = NumberUtil.getDoubleOrZero(corpoDaguaMunicipio.getVolumeExplotavelAtualMunicipio()) + debito;
                loggerAquifero.info("           Município: " + corpoDaguaMunicipio.getMunicipio().getNome());
                loggerAquifero.info("           Volume Explotável Município Anterior: " + Util.formatNumber(NumberUtil.getDoubleOrZero(corpoDaguaMunicipio.getVolumeExplotavelAtualMunicipio())));
                corpoDaguaMunicipio.setVolumeExplotavelAtualMunicipio(saldo);
                corpoDaguaMunicipioBO.save(corpoDaguaMunicipio);
                loggerAquifero.info("           Volume Explotável Município Atual: " + Util.formatNumber(NumberUtil.getDoubleOrZero(corpoDaguaMunicipio.getVolumeExplotavelAtualMunicipio())));
                loggerAquifero.info("           Volume Estornado Município: " + Util.formatNumber(debito));
            }
            loggerAquifero.info("           Volume Total Estornado Municípios: " + Util.formatNumber(totalDebitado));
        }
        loggerAquifero.info("### Estornos de Débitos Aquíferos Municípios Concluídos ###");
    }

    @Override
    public Outorga insertDocumentosComplementares(Outorga model, List<ProcessoAdministrativoDocumento> listDocumentosComplementares, List<ProcessoAdministrativoDocumento> listDocumentos) {

        deleteAllProcessoOutorgaDocumentos(model);
        model.getProcessoAdministrativoDocumentos().clear();
        model.getProcessoAdministrativoParticipes().clear();
        if (!listDocumentos.isEmpty()) {
            for (ProcessoAdministrativoDocumento processoOutorgaDocumento : listDocumentos) {
                if (processoOutorgaDocumento.isPersistent()) {
                    ObjectUtil.deepResetID(processoOutorgaDocumento);
                }
            }
        }

        List<ProcessoAdministrativoDocumento> complementaresArquivo = new ArrayList<ProcessoAdministrativoDocumento>();

        if (!listDocumentosComplementares.isEmpty()) {
            for (ProcessoAdministrativoDocumento processoOutorgaDocumentoComplementar : listDocumentosComplementares) {
                if (processoOutorgaDocumentoComplementar.getArquivo() != null) {
                    if (processoOutorgaDocumentoComplementar.isPersistent()) {
                        ObjectUtil.deepResetID(processoOutorgaDocumentoComplementar);
                    }
                    complementaresArquivo.add(processoOutorgaDocumentoComplementar);
                }
            }
        }
        model.getProcessoAdministrativoDocumentos().addAll(listDocumentos);
        model.getProcessoAdministrativoDocumentos().addAll(complementaresArquivo);
        model = super.save(model);
        return model;
    }

    private void deleteAllProcessoOutorgaDocumentos(Outorga model) {
        try {
            dao.deleteCollection(model, ProcessoAdministrativoDocumento.class);
        } catch (SGIException e) {
            throw new SGIException("Não foi possível deletar ProcessoOutorgaDocumentos.", Level.INFO);
        }
        model.getProcessoAdministrativoDocumentos().clear();
    }


    @Override
    public List<ProcessoAdministrativoDocumento> getProcessoOutorgaDocumentosComplementares(Outorga model) throws SGIException {
        try {
            return dao.<ProcessoAdministrativoDocumento>runNamedQuery("ProcessoAdministrativoDocumento.findAllComplementaresByProcessoAdministrativo")
                    .setParam("processoAdministrativo", model)
                    .setParam("tipoDocumentoComplementar", TipoDocumentoComplementar.ANALISE)
                    .getResultList();
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    private void validaProcessarArquivoAreaDrenagem(MemoriaCalculoSuperficial mccs) {
        if (mccs.getArquivoAreaDrenagem() == null) {
            throw new SGIErrorException("Anexe o Arquivo Shape da área de Drenagem antes de processá-lo.");
        }

        if (mccs.getProjecaoArquivoAreaDrenagem() == null) {
            throw new SGIErrorException("Selecione a Projeção do Arquivo Shape da área de Drenagem antes de processá-lo.");
        }
    }

    public MemoriaCalculoSuperficial processarArquivoAreaDrenagem(MemoriaCalculoSuperficial mccs) throws Exception {
        validaProcessarArquivoAreaDrenagem(mccs);
        List<Feature> features = getFeaturesAreaDrenagem(mccs);
        mccs.setGeometry(geoUtil.getGeometry(features.get(0)));
        return mccs;
    }

    private List<Feature> getFeaturesAreaDrenagem(MemoriaCalculoSuperficial mccs) {
        List<Feature> features = getFeicoesFromArquivo(mccs.getArquivoAreaDrenagem(), mccs.getProjecaoArquivoAreaDrenagem());

        if (features.size() > 1) {
            throw new SGIErrorException("O Arquivo Shape informado tem mais de uma camada.");
        }
        return features;
    }

    @Override
    public MemoriaCalculoCaptacaoSuperficial saveMemoriaCalculoCaptacaoSuperficial(
            MemoriaCalculoCaptacaoSuperficial mccs, Outorga model,
            Pessoa tecnico, DeclaracaoUso durh, Boolean fila) throws Exception {

        if (mccs.getId() == null) {
            mccs.setDataCriacao(new Date());
            mccs.setTecnico(tecnico);
        }

        if (mccs.getMemoriaCalculoReprovada() != null && mccs.getMemoriaCalculoReprovada()) {
            mccs.getMemoriaCalculoManual().setDataCriacao(new Date());
            mccs.getMemoriaCalculoManual().setTecnico(tecnico);
            mccs.setMemoriaCalculoManual(memoriaCalculoCaptacaoSuperficialBO.save((MemoriaCalculoCaptacaoSuperficial) mccs.getMemoriaCalculoManual()));
        }

        if (fila) {
            mccs.setDataEnvioFila(new Date());
            mccs.setDataRetornoFila(null);
            mccs.setStatusFila(false);
        }

        mccs = memoriaCalculoCaptacaoSuperficialBO.save(mccs);

        ProcessoOutorgaDeclaracaoUso podu = processoOutorgaBO.findProcessoOutorgaDeclaracaoUsoByProcessoAndDeclaracao(model, durh);
        podu.setMemoriaCalculoDisponibilidadeHidrica(mccs);
        processoOutorgaDeclaracaoUsoBO.save(podu);

        dao.flush();
        mccs.setId(podu.getMemoriaCalculoDisponibilidadeHidrica().getId());

        if (!fila) {
            model.getOutorgaDeclaracoesUso().clear();
            model.getOutorgaDeclaracoesUso().addAll(processoOutorgaBO.getProcessoOutorgaDeclaracaoUso(model));
        }

        return mccs;
    }

    @Override
    public MemoriaCalculoLancamento saveMemoriaCalculoLancamento(
            MemoriaCalculoLancamento mcl, Outorga model,
            Pessoa tecnico, DeclaracaoUso durh, Boolean fila) throws Exception {

        if (mcl.getId() == null) {
            mcl.setDataCriacao(new Date());
            mcl.setTecnico(tecnico);
        }

        if (mcl.getMemoriaCalculoReprovada() != null && mcl.getMemoriaCalculoReprovada()) {
            ((MemoriaCalculoLancamento) mcl.getMemoriaCalculoManual()).setVazaoDiluicaoConsiderada(((MemoriaCalculoLancamento) mcl.getMemoriaCalculoManual()).getVazaoDiluicaoDBO(),
                    ((MemoriaCalculoLancamento) mcl.getMemoriaCalculoManual()).getVazaoDiluicaoTemperatura());

            mcl.getMemoriaCalculoManual().setSomaVazaoIndisponivelMontante(mcl.getMemoriaCalculoManual().getVazaoIndisponivel());
            ((MemoriaCalculoLancamento) mcl.getMemoriaCalculoManual()).setConcentracaoEfluente(mcl.getConcentracaoEfluente());
            ((MemoriaCalculoLancamento) mcl.getMemoriaCalculoManual()).setVazaoMedia(mcl.getVazaoMedia());
            mcl.getMemoriaCalculoManual().setDataCriacao(new Date());
            mcl.getMemoriaCalculoManual().setTecnico(tecnico);
            mcl.setMemoriaCalculoManual(memoriaCalculoLancamentoBO.save((MemoriaCalculoLancamento) mcl.getMemoriaCalculoManual()));

        }

        mcl.setVazaoDiluicaoConsiderada(mcl.getVazaoDiluicaoDBO(), mcl.getVazaoDiluicaoTemperatura());
        mcl.setVazaoMedia(mcl.getVazaoMedia());

        if (fila) {
            mcl.setDataEnvioFila(new Date());
            mcl.setDataRetornoFila(null);
            mcl.setStatusFila(false);
        }

        mcl = memoriaCalculoLancamentoBO.save(mcl);

        ProcessoOutorgaDeclaracaoUso podu = processoOutorgaBO.findProcessoOutorgaDeclaracaoUsoByProcessoAndDeclaracao(model, durh);
        podu.setMemoriaCalculoDisponibilidadeHidrica(mcl);
        processoOutorgaDeclaracaoUsoBO.save(podu);
        dao.flush();
        mcl.setId(podu.getMemoriaCalculoDisponibilidadeHidrica().getId());

        if (!fila) {
            model.getOutorgaDeclaracoesUso().clear();
            model.getOutorgaDeclaracoesUso().addAll(processoOutorgaBO.getProcessoOutorgaDeclaracaoUso(model));
        }
        return mcl;
    }

    @Override
    public MemoriaCalculoBarramento saveMemoriaCalculoBarramento(
            MemoriaCalculoBarramento mcb, Outorga model, Pessoa tecnico,
            DeclaracaoUso durh, Boolean fila) throws Exception {

        if (mcb.getId() == null) {
            mcb.setDataCriacao(new Date());
            mcb.setTecnico(tecnico);
        }

        if (mcb.getMemoriaCalculoReprovada() != null && mcb.getMemoriaCalculoReprovada()) {
            mcb.getMemoriaCalculoManual().setDataCriacao(new Date());
            mcb.getMemoriaCalculoManual().setTecnico(tecnico);
            mcb.setMemoriaCalculoManual(memoriaCalculoBarramentoBO.save((MemoriaCalculoBarramento) mcb.getMemoriaCalculoManual()));
        }

        if (fila) {
            mcb.setDataEnvioFila(new Date());
            mcb.setDataRetornoFila(null);
            mcb.setStatusFila(false);
        }

        mcb = memoriaCalculoBarramentoBO.save(mcb);

        ProcessoOutorgaDeclaracaoUso podu = processoOutorgaBO.findProcessoOutorgaDeclaracaoUsoByProcessoAndDeclaracao(model, durh);
        podu.setMemoriaCalculoDisponibilidadeHidrica(mcb);
        processoOutorgaDeclaracaoUsoBO.save(podu);
        dao.flush();
        mcb.setId(podu.getMemoriaCalculoDisponibilidadeHidrica().getId());

        if (!fila) {
            model.getOutorgaDeclaracoesUso().clear();
            model.getOutorgaDeclaracoesUso().addAll(processoOutorgaBO.getProcessoOutorgaDeclaracaoUso(model));
        }

        return mcb;
    }

    @Override
    public void processarDisponibilidadeHidricaCaptacaoSuperficial(MemoriaCalculoCaptacaoSuperficial mccs,
                                                                   DeclaracaoUso declaracaoAnalisada,
                                                                   String urlMap,
                                                                   Double percentualQ95,
                                                                   Outorga model, Pessoa tecnico, List<DeclaracaoUso> declaracoesDoProcesso) throws Exception {

        processarArquivoAreaDrenagem(mccs);
        Double vazaoReferenciaNoPonto = getValuePixelMapByDeclaracaoUso(declaracaoAnalisada, urlMap);
        mccs.setVazaoReferenciaNoPonto(vazaoReferenciaNoPonto);
        mccs.setVazaoRequerida(getVazaoRequerida(declaracaoAnalisada));

        EntityManager emGis = createEntityManagerGIS();

        List<String> numeroDeclaracaoesDoProcesso = new CalculoDispHidricaAMontanteBO()
                .getNumerosDeclaracaoUsoAndNotDeclaracaoAnalisada(declaracoesDoProcesso, declaracaoAnalisada);

        List<DeclaracaoUso> declaracoesUsoQueEstaoNoProcessoDePreRequisito = getDeclaracaoUsosQueEstaoNoProcessoDePreRequisito(model);

        CalculoDisHidricaDTO disHidricaDTO = new CalculoDisHidricaDTO(
                dao.getEntityManager(), emGis, mccs, null, null, declaracaoAnalisada,
                null, numeroDeclaracaoesDoProcesso, geoUtil, model, new CalculoDispHidricaRepository(), declaracoesUsoQueEstaoNoProcessoDePreRequisito);

        new CalculoDispHidricaCaptacaoSuperficialAMontanteBO().calculoColetivoAMontanteCaptacaoSuperficial(disHidricaDTO);

        mccs = (MemoriaCalculoCaptacaoSuperficial) new CalculoDispHidricaAJusanteBO().calculoColetivoAJusante(disHidricaDTO);

        mccs.setVazaoDisponivelIndividual((mccs.getVazaoReferencia() * percentualQ95) / 100);
        resetarMemoriaCalculoManualCaptacaoSuperficial(mccs);

        //mccs = saveMemoriaCalculoCaptacaoSuperficial(mccs, model, tecnico, declaracaoAnalisada);
    }

    private List<DeclaracaoUso> getDeclaracaoUsosQueEstaoNoProcessoDePreRequisito(Outorga model) {
        Outorga outorga = model.getProcessoOutorgaPreventiva();

        List<DeclaracaoUso> declaracoesUsoQueEstaoNoProcessoDePreRequisito = new ArrayList<>();

        if (outorga == null) return declaracoesUsoQueEstaoNoProcessoDePreRequisito;

        List<ProcessoOutorgaDeclaracaoUso> processosOutorgaDeclaracaoUso = outorga.getOutorgaDeclaracoesUso();

        for (ProcessoOutorgaDeclaracaoUso outorgaDeclaracaoUso : processosOutorgaDeclaracaoUso) {
            declaracoesUsoQueEstaoNoProcessoDePreRequisito.add(outorgaDeclaracaoUso.getDeclaracaoUso());
        }
        return declaracoesUsoQueEstaoNoProcessoDePreRequisito;
    }

    @Override
    public boolean memoriaCalculoColetivoQuantitativoIsSuficiente(MemoriaCalculoSuperficial memoriaCalculo) {
        return new CalculoDispHidricaAJusanteBO().quantitativoColetivoIsSuficiente(memoriaCalculo);
    }

    @Override
    public boolean memoriaCalculoColetivoQualitativoIsSuficiente(MemoriaCalculoSuperficial memoriaCalculo) {
        return new CalculoDispHidricaAJusanteBO().qualitativoColetivoIsSuficiente(memoriaCalculo);
    }

    @Override
    public void processarDisponibilidadeHidricaBarramento(MemoriaCalculoBarramento mcb,
                                                          DeclaracaoUso declaracaoAnalisada,
                                                          String urlMapQ95,
                                                          String urlMapQmlp,
                                                          Double percentualQ95,
                                                          Double percentualTrechoReduzido,
                                                          Outorga model, Pessoa tecnico, List<DeclaracaoUso> declaracoesDoProcesso) throws Exception {

        processarArquivoAreaDrenagem(mcb);
        Double vazaoReferenciaNoPonto = getValuePixelMapByDeclaracaoUso(declaracaoAnalisada, urlMapQ95);
        Double vazaoMediaLongoPeriodoNoPonto = getValuePixelMapByDeclaracaoUso(declaracaoAnalisada, urlMapQmlp);
        Double vazaoDefluente = UnidadeVazao.LITROS_POR_SEGUNDO.equals(((Barramento) declaracaoAnalisada.getPontoInterferencia()).getUnidadeVazao())
                ? ((Barramento) declaracaoAnalisada.getPontoInterferencia()).getVazaoDefluente()
                : ((Barramento) declaracaoAnalisada.getPontoInterferencia()).getVazaoDefluente() * UnidadeVazao.LITROS_POR_SEGUNDO.getFator();

        mcb.setVazaoMediaLongoPeriodoPonto(vazaoMediaLongoPeriodoNoPonto);

        mcb.setVazaoMediaLongoPeriodo((vazaoMediaLongoPeriodoNoPonto == null ? 0 : vazaoMediaLongoPeriodoNoPonto) * (mcb.getAreaDrenagem() == null ? 0 : mcb.getAreaDrenagem()));
        mcb.setVazaoReferenciaNoPonto(vazaoReferenciaNoPonto);
        mcb.setVazaoDefluenteMedia(vazaoDefluente);

        DisponibilidadeHidricaColetivoBO disponibilidadeHidricaColetivoBO = new DisponibilidadeHidricaColetivoBO();
        CalculoDispHidricaAMontanteBO calculoDispHidricaAMontanteBO = new CalculoDispHidricaAMontanteBO();

        List<String> numeroDeclaracaoesDoProcesso = new CalculoDispHidricaAMontanteBO()
                .getNumerosDeclaracaoUsoAndNotDeclaracaoAnalisada(declaracoesDoProcesso, declaracaoAnalisada);

        List<DeclaracaoUso> declaracoesUsoQueEstaoNoProcessoDePreRequisito = getDeclaracaoUsosQueEstaoNoProcessoDePreRequisito(model);

        EntityManager emGis = createEntityManagerGIS();

        CalculoDisHidricaDTO disHidricaDTO = new CalculoDisHidricaDTO(
                dao.getEntityManager(), emGis, null, null, mcb, declaracaoAnalisada,
                null, numeroDeclaracaoesDoProcesso, geoUtil, model, new CalculoDispHidricaRepository(), declaracoesUsoQueEstaoNoProcessoDePreRequisito);
        disHidricaDTO.setArvoreRioBO(new ArvoreRioBO(disHidricaDTO));
        disHidricaDTO.setListMontanteBarramentoNaoFioDagua(calculoDispHidricaAMontanteBO.construirListMontanteBarramentoNaoFioDagua(disHidricaDTO));

        mcb.setVazaoReferencia(disponibilidadeHidricaColetivoBO.calculoMontanteSaldoInicial(mcb, disHidricaDTO));

        if (declaracaoAnalisada.getFinalidadeUso() != null && TipoFinalidadeUso.GERACAODEENERGIAHIDRELETRICA.
                equals(declaracaoAnalisada.getTipoFinalidadeUso())) {
            Hidreletrica h = ((Hidreletrica) declaracaoAnalisada.getFinalidadeUso());
            if (h.getVazaoTrechoReduzido() != null) {
                double vazaoTrechoReduzido = h.getVazaoTrechoReduzido();
                if (UnidadeVazao.METROS_CUBICOS_POR_HORA.equals(h.getUnidadeVazaoTrechoReduzido())) {
                    vazaoTrechoReduzido *= UnidadeVazao.LITROS_POR_SEGUNDO.getFator();
                }
                mcb.setVazaoTrechoReduzido(vazaoTrechoReduzido);
            }
        }
        resetarMemoriaCalculoManualBarramento(mcb);
        //mcb = saveMemoriaCalculoBarramento(mcb, model, tecnico, declaracaoAnalisada);
    }

    @Override
    public void processarDisponibilidadeHidricaLancamento(Outorga model,
                                                          MemoriaCalculoLancamento memoriaCalculoLancamento,
                                                          DeclaracaoUso declaracaoAnalisada, String urlMap, PessoaFisica tecnicoLogado, List<DeclaracaoUso> declaracoesDoProcesso) throws Exception {

        logger.debug("\n\n############# Realizando cálculo de Disponibilidade Hídrica de Lançamento do processo {0} e Declaração de Uso {1} #############", model.getNumero(), declaracaoAnalisada.getNumero());
        memoriaCalculoLancamento.getLogBuilder().append("\n############# Realizando cálculo de Disponibilidade Hídrica de Lançamento do Processo " + model.getNumero() + " e Declaração de Uso " + declaracaoAnalisada.getNumero() + " #############");

        MemoriaCalculoLancamentoBO memoriaCalculoLancamentoBO = new MemoriaCalculoLancamentoBO();
        processarArquivoAreaDrenagem(memoriaCalculoLancamento);

        Double vazaoReferenciaNoPonto = getValuePixelMapByDeclaracaoUso(declaracaoAnalisada, urlMap);
        memoriaCalculoLancamento.setVazaoReferenciaNoPonto(vazaoReferenciaNoPonto);

        memoriaCalculoLancamentoBO.realizaCalculoIndividualLancamento(
                memoriaCalculoLancamento, declaracaoAnalisada,
                declaracaoAnalisada.getConfiguracaoVazaoCaptacoes().get(0),
                tecnicoLogado);
        memoriaCalculoLancamento.setTecnico(tecnicoLogado);

        List<String> numeroDeclaracaoesDoProcesso = new CalculoDispHidricaAMontanteBO()
                .getNumerosDeclaracaoUsoAndNotDeclaracaoAnalisada(declaracoesDoProcesso, declaracaoAnalisada);

        EntityManager emGis = createEntityManagerGIS();

        List<DeclaracaoUso> declaracoesUsoQueEstaoNoProcessoDePreRequisito = getDeclaracaoUsosQueEstaoNoProcessoDePreRequisito(model);

        CalculoDisHidricaDTO calculoDisHidricaDTO = new CalculoDisHidricaDTO(
                dao.getEntityManager(), emGis, null, memoriaCalculoLancamento, null, declaracaoAnalisada,
                null, numeroDeclaracaoesDoProcesso, geoUtil, model, new CalculoDispHidricaRepository(), declaracoesUsoQueEstaoNoProcessoDePreRequisito);

        logger.debug("\n***Cálculo Coletivo A Montante Lançamento***");
        memoriaCalculoLancamento.getLogBuilder().append("\n***Cálculo Coletivo A Montante Lançamento***");
        new CalculoDispHidricaLancamentoAMontanteBO().calculoColetivoAMontanteLancamento(calculoDisHidricaDTO);

        logger.debug("\n***Cálculo Coletivo A Jusante Lançamento***");
        memoriaCalculoLancamento.getLogBuilder().append("\n***Cálculo Coletivo A Jusante Lançamento***");
        memoriaCalculoLancamento = (MemoriaCalculoLancamento) new CalculoDispHidricaAJusanteBO().calculoColetivoAJusante(calculoDisHidricaDTO);

        resetarMemoriaCalculoManualLancamento(memoriaCalculoLancamento);

        ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso = getProcessoOutorgaDeclaracaoUso(model, declaracaoAnalisada);
        processoOutorgaDeclaracaoUso.setMemoriaCalculoDisponibilidadeHidrica(this.memoriaCalculoLancamentoBO.save(memoriaCalculoLancamento));
        processoOutorgaDeclaracaoUsoBO.save(processoOutorgaDeclaracaoUso);

        dao.flush();
        model.getOutorgaDeclaracoesUso().clear();
        model.getOutorgaDeclaracoesUso().addAll(processoOutorgaBO.getProcessoOutorgaDeclaracaoUso(model));
        memoriaCalculoLancamento.getLogBuilder().append("\n############# Encerramento do Cálculo de Disponibilidade Hídrica de Lançamento do Processo " + model.getNumero() + " e Declaração de Uso " + declaracaoAnalisada.getNumero() + " #############");
        memoriaCalculoLancamento.setLogCalculo(memoriaCalculoLancamento.getLogBuilder().toString());
        logger.debug("\n\n\n\n\n\n" + memoriaCalculoLancamento.getLogCalculo());
    }

    @Override
    public void saveDocumentosComplementares(Outorga model, List<ProcessoAdministrativoDocumento> listProcessoOutorgaDocumentos,
                                             List<ProcessoAdministrativoDocumento> listDocumentosComplementares, PessoaFisica tecnico) throws SGIException {
        if (listDocumentosComplementares.isEmpty()) {
            throw new SGIErrorException("Favor adicionar documentos antes de clicar em Adicionar.");
        }

        for (ProcessoAdministrativoDocumento pad : listDocumentosComplementares) {
            if (pad.getArquivo() == null) {
                throw new SGIErrorException("Favor anexar os documentos antes de clicar em Adicionar.");
            }
        }

        for (ProcessoAdministrativoDocumento pad : listDocumentosComplementares) {
            pad.setTipoDocumentoComplementar(TipoDocumentoComplementar.ANALISE);
            pad.setProcessoAdministrativo(model);
            pad.setPessoa(tecnico);
            pad.setTecnicoResponsavelAnalise(tecnico);
            pad.setDataAnalise(new Date());
            pad.setObrigatorio(true);

            pad = processoAdministrativoDocumentoBO.saveAndCommit(pad);

            //envia dados para registrar blockchain
            /*BlockchainResponseDTO response = registrarBlockchainDocumento(pad, true);

            if ((!response.getHttpPStatus().equals("200")) && (!response.getHttpPStatus().equals("201"))) {
                throw new SGIException("Erro ao registrar blockchain: " + response.getMessage(), SGIException.Level.ERROR);
            }*/

        }

        listProcessoOutorgaDocumentos.addAll(listDocumentosComplementares);
    }


    public void registrarBlockchainDocumento(ProcessoAdministrativoDocumento model, boolean desconectar) {
        try {
            ProcessoAdministrativoDocumentoRequestDTO processoAdministrativoDocumentoRequestDTO = new ProcessoAdministrativoDocumentoRequestDTO();

            processoAdministrativoDocumentoRequestDTO.setId(model.getId().longValue());
            processoAdministrativoDocumentoRequestDTO.setHashBlockchain(model.getHashBlockchain());

            ProcessoAdministrativoRequestDTO processoAdministrativoRequestDTO = new ProcessoAdministrativoRequestDTO();
            processoAdministrativoRequestDTO.setAbertoRetificacao(model.getProcessoAdministrativo().getAbertoRetificacao());

            processoAdministrativoRequestDTO.setArquivoARDigitalizado(model.getProcessoAdministrativo().getArquivoARDigitalizado());
            processoAdministrativoRequestDTO.setAtivo(model.getProcessoAdministrativo().getAtivo());
            processoAdministrativoRequestDTO.setCategoria(model.getProcessoAdministrativo().getCategoria());
            processoAdministrativoRequestDTO.setDataCancelamento(model.getProcessoAdministrativo().getDataCancelamento());
            processoAdministrativoRequestDTO.setDataConfirmacaoCancelamento(model.getProcessoAdministrativo().getDataConfirmacaoCancelamento());
            processoAdministrativoRequestDTO.setDataCriacao(model.getProcessoAdministrativo().getDataCriacao());
            processoAdministrativoRequestDTO.setDataFormacao(model.getProcessoAdministrativo().getDataFormacao());
            processoAdministrativoRequestDTO.setDataInicio(model.getProcessoAdministrativo().getDataInicio());
            processoAdministrativoRequestDTO.setDataRecebimentoAR(model.getProcessoAdministrativo().getDataRecebimentoAR());
            processoAdministrativoRequestDTO.setDataRetificacao(model.getProcessoAdministrativo().getDataRetificacao());
            processoAdministrativoRequestDTO.setEmRetificacao(model.getProcessoAdministrativo().isEmRetificacao());
            processoAdministrativoRequestDTO.setJustificativaCancelamento(model.getProcessoAdministrativo().getJustificativaCancelamento());
            processoAdministrativoRequestDTO.setNumero(model.getProcessoAdministrativo().getNumero());
            processoAdministrativoRequestDTO.setNumeroCorreio(model.getProcessoAdministrativo().getNumeroCorreio());
            processoAdministrativoRequestDTO.setNumeroSPI(model.getProcessoAdministrativo().getNumeroSPI());

            List<ParecerProcessoAdministrativoRequestDTO> listParecerProcessoAdministrativoRequestDTO = new ArrayList<ParecerProcessoAdministrativoRequestDTO>();

            for (int i = 0; i < model.getProcessoAdministrativo().getParecerProcessoAdministrativos().size(); i++) {

                ParecerProcessoAdministrativoRequestDTO parecerProcessoAdministrativoRequestDTO = new ParecerProcessoAdministrativoRequestDTO();
                parecerProcessoAdministrativoRequestDTO.setArquivo(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getArquivo());
                parecerProcessoAdministrativoRequestDTO.setAtivo(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getAtivo());
                parecerProcessoAdministrativoRequestDTO.setData(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getData());
                parecerProcessoAdministrativoRequestDTO.setObservacao(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getObservacao());

                PessoaRequestDTO pessoa = new PessoaRequestDTO();
                pessoa.setCaixaPostal(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getCaixaPostal());
                pessoa.setCep(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getCep());
                pessoa.setCidade(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getCidade());
                pessoa.setComplemento(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getComplemento());
                pessoa.setDataCadastro(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getDataCadastro());
                pessoa.setDataRegimeEspecial(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getDataRegimeEspecial());
                pessoa.setEmail(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getEmail());
                pessoa.setEmailAlternativo(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getEmailAlternativo());
                pessoa.setEndereco(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getEndereco());
                pessoa.setEstado(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getEstado());
                pessoa.setFax(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getFax());
                pessoa.setFaxAlternativo(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getFaxAlternativo());
                pessoa.setMunicipio(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getMunicipio());
                pessoa.setNacionalidade(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getNacionalidade());
                pessoa.setNomePessoa(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getNomePessoa());
                pessoa.setNomeRazao(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getNomeRazao());
                pessoa.setNumeroIdentificacao(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getNumeroIdentificacao());
                pessoa.setPais(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getPais());
                pessoa.setPeriodoPagamentoRegimeEspecial(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getPeriodoPagamentoRegimeEspecial());
                pessoa.setPeriodoRegimeEspecial(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getPeriodoRegimeEspecial());
                pessoa.setPermitirVerCarRT(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().isPermitirVerCarRT());
                pessoa.setPorte(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getPorte());
                pessoa.setProvincia(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getProvincia());
                pessoa.setStatus(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getStatus());
                pessoa.setStatusRegimeEspecial(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getStatusRegimeEspecial());
                pessoa.setTelefone(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getTelefone());
                pessoa.setTelefoneAlternativo1(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getTelefoneAlternativo1());
                pessoa.setTelefoneAlternativo2(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getTelefoneAlternativo2());
                pessoa.setTipo(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getTipo());

                UsuarioRequestDTO usuarioRequestDTO = new UsuarioRequestDTO();
                usuarioRequestDTO.setActive(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getUser().getActive());
                usuarioRequestDTO.setAdministradorAplicativoFiscalizacao(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getUser().getAdministradorAplicativoFiscalizacao());
                usuarioRequestDTO.setAdministrator(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getUser().getAdministrator());
                usuarioRequestDTO.setBloqueado(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getUser().getBloqueado());
                usuarioRequestDTO.setChangePassword(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getUser().getChangePassword());
                usuarioRequestDTO.setDescription(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getUser().getDescription());
                usuarioRequestDTO.setEmail(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getUser().getEmail());
                usuarioRequestDTO.setGroup(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getUser().getGroup());
                usuarioRequestDTO.setLogin(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getUser().getLogin());

                ModuloRequestDTO moduloRequestDTO = new ModuloRequestDTO();
                moduloRequestDTO.setActive(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getUser().getModule().getActive());
                moduloRequestDTO.setCode(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getUser().getModule().getCode());
                moduloRequestDTO.setDescription(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getUser().getModule().getDescription());
                moduloRequestDTO.setName(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getUser().getModule().getName());
                moduloRequestDTO.setSystem(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getUser().getModule().getSystem());
                usuarioRequestDTO.setModule(moduloRequestDTO);

                usuarioRequestDTO.setName(model.getPessoa().getUser().getName());
                usuarioRequestDTO.setPassword(model.getPessoa().getUser().getPassword());
                pessoa.setUser(usuarioRequestDTO);

                parecerProcessoAdministrativoRequestDTO.setPessoa(pessoa);
                parecerProcessoAdministrativoRequestDTO.setPublico(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPublico());
                parecerProcessoAdministrativoRequestDTO.setTipo(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getTipo());

                TipoProcessoAdministrativoRequestDTO tipoProcessoAdministrativoRequestDTO = new TipoProcessoAdministrativoRequestDTO();
                tipoProcessoAdministrativoRequestDTO.setAtivo(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().isAtivo());
                tipoProcessoAdministrativoRequestDTO.setCategoria(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getCategoria());

                CentroInformacaoRequestDTO centroInformacaoInicial = new CentroInformacaoRequestDTO();
                centroInformacaoInicial.setSigla(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getCentroInformacaoInicial().getSigla());
                centroInformacaoInicial.setNome(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getCentroInformacaoInicial().getNome());
                centroInformacaoInicial.setId(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getCentroInformacaoInicial().getId());
                centroInformacaoInicial.setGerente(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getCentroInformacaoInicial().getGerente());

                tipoProcessoAdministrativoRequestDTO.setCentroInformacaoInicial(centroInformacaoInicial);

                tipoProcessoAdministrativoRequestDTO.setDescricao(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getDescricao());

                FluxoRequestDTO fluxoReqDTO = new FluxoRequestDTO();
                fluxoReqDTO.setAtivo(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getAtivo());
                fluxoReqDTO.setDescricao(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getDescricao());

                List<EtapaRequestDTO> listEtapaRequestDTO = new ArrayList<EtapaRequestDTO>();
                for (int y = 0; y < model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().size(); y++) {
                    EtapaRequestDTO item = new EtapaRequestDTO();
                    item.setAtivo(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getAtivo());
                    item.setDescricao(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getDescricao());
                    item.setNome(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getNome());
                    item.setPosx(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getPosx());
                    item.setPosy(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getPosy());
                    item.setPrazo(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getPrazo());
                    item.setPublico(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getPublico());
                    item.setTipo(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getTipo());
                    item.setTipoEncaminhamento(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getTipoEncaminhamento());
                    item.setValorParametro(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getValorParametro());
                    item.setVersao(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getVersao());

                    listEtapaRequestDTO.add(y, item);
                }

                fluxoReqDTO.setEtapas(listEtapaRequestDTO);

                fluxoReqDTO.setIcone(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getIcone());
                fluxoReqDTO.setNome(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getNome());

                TipoProcessoRequestDTO tipoProcessoRequestDTO = new TipoProcessoRequestDTO();
                tipoProcessoRequestDTO.setCategoria(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getCategoria());
                tipoProcessoRequestDTO.setCobranca(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getCobranca());
                tipoProcessoRequestDTO.setDependencia(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getDependencia());
                tipoProcessoRequestDTO.setDescricao(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getDescricao());
                tipoProcessoRequestDTO.setEmissaoLicenca(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getEmissaoLicenca());
                tipoProcessoRequestDTO.setNome(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getNome());
                tipoProcessoRequestDTO.setPrazoCertificado(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getPrazoCertificado());
                tipoProcessoRequestDTO.setPrazoFormacao(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getPrazoFormacao());
                tipoProcessoRequestDTO.setPrazoFormacaoFinalizacao(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getPrazoFormacaoFinalizacao());
                tipoProcessoRequestDTO.setSigla(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getSigla());
                fluxoReqDTO.setTipoProcesso(tipoProcessoRequestDTO);

                fluxoReqDTO.setValido(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getValido());
                tipoProcessoAdministrativoRequestDTO.setFluxo(fluxoReqDTO);


                tipoProcessoAdministrativoRequestDTO.setLimiteOficio(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getLimiteOficio());
                tipoProcessoAdministrativoRequestDTO.setNome(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getNome());
                tipoProcessoAdministrativoRequestDTO.setPrazo(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getPrazo());
                tipoProcessoAdministrativoRequestDTO.setPrazoConfirmacaoEmail(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getPrazoConfirmacaoEmail());
                tipoProcessoAdministrativoRequestDTO.setSigla(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getSigla());


                List<TipoProcessoAdministrativoDocumentoRequestDTO> listTipoProcessoAdminDoc = new ArrayList<TipoProcessoAdministrativoDocumentoRequestDTO>();

                for (int x = 0; x < model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().size(); x++) {

                    TipoProcessoAdministrativoDocumentoRequestDTO item = new TipoProcessoAdministrativoDocumentoRequestDTO();

                    DocumentoRequestDTO documentoRequestDTO = new DocumentoRequestDTO();
                    documentoRequestDTO.setNome(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getDocumento().getNome());
                    documentoRequestDTO.setDescricao(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getDocumento().getDescricao());

                    item.setDocumento(documentoRequestDTO);
                    item.setId(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getId());
                    item.setObrigatorio(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getObrigatorio());

                    TipoProcessoAdministrativoRequestDTO tipoProcessoAdminRequestDTO = new TipoProcessoAdministrativoRequestDTO();
                    tipoProcessoAdminRequestDTO.setSigla(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getSigla());
                    tipoProcessoAdminRequestDTO.setPrazoConfirmacaoEmail(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getPrazoConfirmacaoEmail());
                    tipoProcessoAdminRequestDTO.setPrazo(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getPrazo());
                    tipoProcessoAdminRequestDTO.setNome(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getNome());
                    tipoProcessoAdminRequestDTO.setLimiteOficio(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getLimiteOficio());


                    FluxoRequestDTO fluxoRequestDTO = new FluxoRequestDTO();
                    fluxoRequestDTO.setAtivo(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getAtivo());
                    fluxoRequestDTO.setDescricao(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getDescricao());

                    List<EtapaRequestDTO> listEtapaReqDTO = new ArrayList<EtapaRequestDTO>();
                    for (int y = 0; y < model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getEtapas().size(); y++) {
                        EtapaRequestDTO etapaReq = new EtapaRequestDTO();
                        etapaReq.setAtivo(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getAtivo());
                        etapaReq.setDescricao(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getDescricao());
                        etapaReq.setNome(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getNome());
                        etapaReq.setPosx(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getPosx());
                        etapaReq.setPosy(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getPosy());
                        etapaReq.setPrazo(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getPrazo());
                        etapaReq.setPublico(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getPublico());
                        etapaReq.setTipo(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getTipo());
                        etapaReq.setTipoEncaminhamento(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getTipoEncaminhamento());
                        etapaReq.setValorParametro(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getValorParametro());
                        etapaReq.setVersao(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getVersao());

                        listEtapaReqDTO.add(y, etapaReq);
                    }

                    fluxoRequestDTO.setEtapas(listEtapaReqDTO);

                    fluxoRequestDTO.setIcone(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getIcone());
                    fluxoRequestDTO.setNome(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getNome());

                    TipoProcessoRequestDTO tipoProcessoRequest = new TipoProcessoRequestDTO();
                    tipoProcessoRequest.setCategoria(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getCategoria());
                    tipoProcessoRequest.setCobranca(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getCobranca());
                    tipoProcessoRequest.setDependencia(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getDependencia());
                    tipoProcessoRequest.setDescricao(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getDescricao());
                    tipoProcessoRequest.setEmissaoLicenca(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getEmissaoLicenca());
                    tipoProcessoRequest.setNome(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getNome());
                    tipoProcessoRequest.setPrazoCertificado(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getPrazoCertificado());
                    tipoProcessoRequest.setPrazoFormacao(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getPrazoFormacao());
                    tipoProcessoRequest.setPrazoFormacaoFinalizacao(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getPrazoFormacaoFinalizacao());
                    tipoProcessoRequest.setSigla(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getSigla());

                    fluxoRequestDTO.setTipoProcesso(tipoProcessoRequest);

                    fluxoRequestDTO.setValido(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getValido());
                    tipoProcessoAdminRequestDTO.setFluxo(fluxoRequestDTO);

                    tipoProcessoAdminRequestDTO.setDescricao(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getDescricao());

                    CentroInformacaoRequestDTO centroInformacaoRequestDTO_tipoProcessoAdministrativo = new CentroInformacaoRequestDTO();
                    centroInformacaoRequestDTO_tipoProcessoAdministrativo.setGerente(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getCentroInformacaoInicial().getGerente());
                    centroInformacaoRequestDTO_tipoProcessoAdministrativo.setId(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getCentroInformacaoInicial().getId());
                    centroInformacaoRequestDTO_tipoProcessoAdministrativo.setNome(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getCentroInformacaoInicial().getNome());
                    centroInformacaoRequestDTO_tipoProcessoAdministrativo.setSigla(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getCentroInformacaoInicial().getSigla());

                    tipoProcessoAdminRequestDTO.setCentroInformacaoInicial(centroInformacaoRequestDTO_tipoProcessoAdministrativo);

                    tipoProcessoAdminRequestDTO.setCategoria(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getCategoria());
                    tipoProcessoAdminRequestDTO.setAtivo(model.getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().isAtivo());

                    item.setTipoProcessoAdministrativo(tipoProcessoAdminRequestDTO);

                    listTipoProcessoAdminDoc.add(x, item);
                }

                tipoProcessoAdministrativoRequestDTO.setTipoProcessoAdministrativoDocumentos(listTipoProcessoAdminDoc);

                listParecerProcessoAdministrativoRequestDTO.add(i, parecerProcessoAdministrativoRequestDTO);
            }

            processoAdministrativoRequestDTO.setParecerProcessoAdministrativos(listParecerProcessoAdministrativoRequestDTO);


            if (model.getProcessoAdministrativo().getResponsavelRetificacao() != null) {
                PessoaRequestDTO responsavelRetificacao = new PessoaRequestDTO();
                responsavelRetificacao.setCaixaPostal(model.getProcessoAdministrativo().getResponsavelRetificacao().getCaixaPostal());
                responsavelRetificacao.setCep(model.getProcessoAdministrativo().getResponsavelCancelamento().getCep());
                responsavelRetificacao.setCidade(model.getProcessoAdministrativo().getResponsavelRetificacao().getCidade());
                responsavelRetificacao.setComplemento(model.getProcessoAdministrativo().getResponsavelRetificacao().getComplemento());
                responsavelRetificacao.setDataCadastro(model.getProcessoAdministrativo().getResponsavelRetificacao().getDataCadastro());
                responsavelRetificacao.setDataRegimeEspecial(model.getProcessoAdministrativo().getResponsavelRetificacao().getDataRegimeEspecial());
                responsavelRetificacao.setEmail(model.getProcessoAdministrativo().getResponsavelRetificacao().getEmail());
                responsavelRetificacao.setEmailAlternativo(model.getProcessoAdministrativo().getResponsavelRetificacao().getEmailAlternativo());
                responsavelRetificacao.setEndereco(model.getProcessoAdministrativo().getResponsavelRetificacao().getEndereco());
                responsavelRetificacao.setEstado(model.getProcessoAdministrativo().getResponsavelRetificacao().getEstado());
                responsavelRetificacao.setFax(model.getProcessoAdministrativo().getResponsavelRetificacao().getFax());
                responsavelRetificacao.setFaxAlternativo(model.getProcessoAdministrativo().getResponsavelRetificacao().getFaxAlternativo());
                responsavelRetificacao.setMunicipio(model.getProcessoAdministrativo().getResponsavelRetificacao().getMunicipio());
                responsavelRetificacao.setNacionalidade(model.getProcessoAdministrativo().getResponsavelRetificacao().getNacionalidade());
                responsavelRetificacao.setNomePessoa(model.getProcessoAdministrativo().getResponsavelRetificacao().getNomePessoa());
                responsavelRetificacao.setNomeRazao(model.getProcessoAdministrativo().getResponsavelRetificacao().getNomeRazao());
                responsavelRetificacao.setNumeroIdentificacao(model.getProcessoAdministrativo().getResponsavelRetificacao().getNumeroIdentificacao());
                responsavelRetificacao.setPais(model.getProcessoAdministrativo().getResponsavelRetificacao().getPais());
                responsavelRetificacao.setPeriodoPagamentoRegimeEspecial(model.getProcessoAdministrativo().getResponsavelRetificacao().getPeriodoPagamentoRegimeEspecial());
                responsavelRetificacao.setPeriodoRegimeEspecial(model.getProcessoAdministrativo().getResponsavelRetificacao().getPeriodoRegimeEspecial());
                responsavelRetificacao.setPermitirVerCarRT(model.getProcessoAdministrativo().getResponsavelRetificacao().isPermitirVerCarRT());
                responsavelRetificacao.setPorte(model.getProcessoAdministrativo().getResponsavelRetificacao().getPorte());
                responsavelRetificacao.setProvincia(model.getProcessoAdministrativo().getResponsavelRetificacao().getProvincia());
                responsavelRetificacao.setStatus(model.getProcessoAdministrativo().getResponsavelRetificacao().getStatus());
                responsavelRetificacao.setStatusRegimeEspecial(model.getProcessoAdministrativo().getResponsavelRetificacao().getStatusRegimeEspecial());
                responsavelRetificacao.setTelefone(model.getProcessoAdministrativo().getResponsavelRetificacao().getTelefone());
                responsavelRetificacao.setTelefoneAlternativo1(model.getProcessoAdministrativo().getResponsavelRetificacao().getTelefoneAlternativo1());
                responsavelRetificacao.setTelefoneAlternativo2(model.getProcessoAdministrativo().getResponsavelRetificacao().getTelefoneAlternativo2());
                responsavelRetificacao.setTipo(model.getProcessoAdministrativo().getResponsavelRetificacao().getTipo());


                UsuarioRequestDTO usuarioRequestDTO = new UsuarioRequestDTO();
                usuarioRequestDTO.setActive(model.getProcessoAdministrativo().getResponsavelRetificacao().getUser().getActive());
                usuarioRequestDTO.setAdministradorAplicativoFiscalizacao(model.getProcessoAdministrativo().getResponsavelRetificacao().getUser().getAdministradorAplicativoFiscalizacao());
                usuarioRequestDTO.setAdministrator(model.getProcessoAdministrativo().getResponsavelRetificacao().getUser().getAdministrator());
                usuarioRequestDTO.setBloqueado(model.getProcessoAdministrativo().getResponsavelRetificacao().getUser().getBloqueado());
                usuarioRequestDTO.setChangePassword(model.getProcessoAdministrativo().getResponsavelRetificacao().getUser().getChangePassword());
                usuarioRequestDTO.setDescription(model.getProcessoAdministrativo().getResponsavelRetificacao().getUser().getDescription());
                usuarioRequestDTO.setEmail(model.getProcessoAdministrativo().getResponsavelRetificacao().getUser().getEmail());
                usuarioRequestDTO.setGroup(model.getProcessoAdministrativo().getResponsavelRetificacao().getUser().getGroup());
                usuarioRequestDTO.setLogin(model.getProcessoAdministrativo().getResponsavelRetificacao().getUser().getLogin());

                ModuloRequestDTO moduloRequestDTO = new ModuloRequestDTO();
                moduloRequestDTO.setActive(model.getProcessoAdministrativo().getResponsavelRetificacao().getUser().getModule().getActive());
                moduloRequestDTO.setCode(model.getProcessoAdministrativo().getResponsavelRetificacao().getUser().getModule().getCode());
                moduloRequestDTO.setDescription(model.getProcessoAdministrativo().getResponsavelRetificacao().getUser().getModule().getDescription());
                moduloRequestDTO.setName(model.getProcessoAdministrativo().getResponsavelRetificacao().getUser().getModule().getName());
                moduloRequestDTO.setSystem(model.getProcessoAdministrativo().getResponsavelRetificacao().getUser().getModule().getSystem());
                usuarioRequestDTO.setModule(moduloRequestDTO);

                usuarioRequestDTO.setName(model.getProcessoAdministrativo().getResponsavelRetificacao().getUser().getName());
                usuarioRequestDTO.setPassword(model.getProcessoAdministrativo().getResponsavelRetificacao().getUser().getPassword());
                responsavelRetificacao.setUser(usuarioRequestDTO);
                processoAdministrativoRequestDTO.setResponsavelRetificacao(responsavelRetificacao);
            }


            if (model.getProcessoAdministrativo().getResponsavelAR() != null) {
                PessoaFisicaRequestDTO responsavelAR = new PessoaFisicaRequestDTO();
                responsavelAR.setCargo(model.getProcessoAdministrativo().getResponsavelAR().getCargo());
                responsavelAR.setSexo(model.getProcessoAdministrativo().getResponsavelAR().getSexo());
                responsavelAR.setRg(model.getProcessoAdministrativo().getResponsavelAR().getRg());


                if (model.getProcessoAdministrativo().getResponsavelAR().getPropriedadesTecnico() != null) {

                    PropriedadesTecnicoRequestDTO propriedadesTecnicoRequestDTO = new PropriedadesTecnicoRequestDTO();
                    propriedadesTecnicoRequestDTO.setMatricula(model.getProcessoAdministrativo().getResponsavelAR().getPropriedadesTecnico().getMatricula());

                    CentroInformacaoRequestDTO centroInformacaoPropTec = new CentroInformacaoRequestDTO();
                    centroInformacaoPropTec.setGerente(model.getProcessoAdministrativo().getResponsavelAR().getPropriedadesTecnico().getCentroInformacao().getGerente());
                    centroInformacaoPropTec.setId(model.getProcessoAdministrativo().getResponsavelAR().getPropriedadesTecnico().getCentroInformacao().getId());
                    centroInformacaoPropTec.setNome(model.getProcessoAdministrativo().getResponsavelAR().getPropriedadesTecnico().getCentroInformacao().getNome());
                    centroInformacaoPropTec.setSigla(model.getProcessoAdministrativo().getResponsavelAR().getPropriedadesTecnico().getCentroInformacao().getSigla());
                    propriedadesTecnicoRequestDTO.setCentroInformacao(centroInformacaoPropTec);

                    responsavelAR.setPropriedadesTecnico(propriedadesTecnicoRequestDTO);
                }

                responsavelAR.setProfissao(model.getProcessoAdministrativo().getResponsavelAR().getProfissao());
                responsavelAR.setPassaporte(model.getProcessoAdministrativo().getResponsavelAR().getPassaporte());
                responsavelAR.setOrgaoEmissor(model.getProcessoAdministrativo().getResponsavelAR().getOrgaoEmissor());
                responsavelAR.setNumeroConselhoProfissional(model.getProcessoAdministrativo().getResponsavelAR().getNumeroConselhoProfissional());
                responsavelAR.setNome(model.getProcessoAdministrativo().getResponsavelAR().getNome());
                responsavelAR.setNaturalidade(model.getProcessoAdministrativo().getResponsavelAR().getNaturalidade());
                responsavelAR.setFiliacaoPai(model.getProcessoAdministrativo().getResponsavelAR().getFiliacaoPai());
                responsavelAR.setFiliacaoMae(model.getProcessoAdministrativo().getResponsavelAR().getFiliacaoMae());
                responsavelAR.setEstadoEmissorConselhoProfissional(model.getProcessoAdministrativo().getResponsavelAR().getEstadoEmissorConselhoProfissional());
                responsavelAR.setEstadoCivil(model.getProcessoAdministrativo().getResponsavelAR().getEstadoCivil());
                responsavelAR.setDataPassaporte(model.getProcessoAdministrativo().getResponsavelAR().getDataPassaporte());
                responsavelAR.setDataNascimento(model.getProcessoAdministrativo().getResponsavelAR().getDataNascimento());
                responsavelAR.setCpf(model.getProcessoAdministrativo().getResponsavelAR().getCpf());
                responsavelAR.setConselhoProfissional(model.getProcessoAdministrativo().getResponsavelAR().getConselhoProfissional());


                if (model.getProcessoAdministrativo().getResponsavelAR().getConjuge() != null) {
                    PessoaFisicaConjugeRequestDTO conjuge = new PessoaFisicaConjugeRequestDTO();
                    conjuge.setCargo(model.getProcessoAdministrativo().getResponsavelAR().getConjuge().getCargo());
                    conjuge.setSexo(model.getProcessoAdministrativo().getResponsavelAR().getConjuge().getSexo());
                    conjuge.setRg(model.getProcessoAdministrativo().getResponsavelAR().getConjuge().getRg());
                    conjuge.setProfissao(model.getProcessoAdministrativo().getResponsavelAR().getConjuge().getProfissao());
                    conjuge.setPassaporte(model.getProcessoAdministrativo().getResponsavelAR().getConjuge().getPassaporte());
                    conjuge.setOrgaoEmissor(model.getProcessoAdministrativo().getResponsavelAR().getConjuge().getOrgaoEmissor());
                    conjuge.setNumeroConselhoProfissional(model.getProcessoAdministrativo().getResponsavelAR().getConjuge().getNumeroConselhoProfissional());
                    conjuge.setNome(model.getProcessoAdministrativo().getResponsavelAR().getConjuge().getNome());
                    conjuge.setNaturalidade(model.getProcessoAdministrativo().getResponsavelAR().getConjuge().getNaturalidade());
                    conjuge.setFiliacaoPai(model.getProcessoAdministrativo().getResponsavelAR().getConjuge().getFiliacaoPai());
                    conjuge.setFiliacaoMae(model.getProcessoAdministrativo().getResponsavelAR().getConjuge().getFiliacaoMae());
                    conjuge.setEstadoEmissorConselhoProfissional(model.getProcessoAdministrativo().getResponsavelAR().getConjuge().getEstadoEmissorConselhoProfissional());
                    conjuge.setEstadoCivil(model.getProcessoAdministrativo().getResponsavelAR().getConjuge().getEstadoCivil());
                    conjuge.setDataPassaporte(model.getProcessoAdministrativo().getResponsavelAR().getConjuge().getDataPassaporte());
                    conjuge.setDataNascimento(model.getProcessoAdministrativo().getResponsavelAR().getConjuge().getDataNascimento());
                    conjuge.setCpf(model.getProcessoAdministrativo().getResponsavelAR().getConjuge().getCpf());
                    conjuge.setConselhoProfissional(model.getProcessoAdministrativo().getResponsavelAR().getConjuge().getConselhoProfissional());
                    responsavelAR.setConjuge(conjuge);
                }

                processoAdministrativoRequestDTO.setResponsavelAR(responsavelAR);
            }


            if (model.getProcessoAdministrativo().getResponsavelFormacao() != null) {
                PessoaFisicaRequestDTO responsavelFormacao = new PessoaFisicaRequestDTO();
                responsavelFormacao.setCargo(model.getProcessoAdministrativo().getResponsavelFormacao().getCargo());
                responsavelFormacao.setSexo(model.getProcessoAdministrativo().getResponsavelFormacao().getSexo());
                responsavelFormacao.setRg(model.getProcessoAdministrativo().getResponsavelFormacao().getRg());

                PropriedadesTecnicoRequestDTO propriedadesTecnicoFormacao = new PropriedadesTecnicoRequestDTO();
                propriedadesTecnicoFormacao.setMatricula(model.getProcessoAdministrativo().getResponsavelFormacao().getPropriedadesTecnico().getMatricula());

                CentroInformacaoRequestDTO centroInformacaoPropTecFormacao = new CentroInformacaoRequestDTO();
                centroInformacaoPropTecFormacao.setGerente(model.getProcessoAdministrativo().getResponsavelFormacao().getPropriedadesTecnico().getCentroInformacao().getGerente());
                centroInformacaoPropTecFormacao.setId(model.getProcessoAdministrativo().getResponsavelFormacao().getPropriedadesTecnico().getCentroInformacao().getId());
                centroInformacaoPropTecFormacao.setNome(model.getProcessoAdministrativo().getResponsavelFormacao().getPropriedadesTecnico().getCentroInformacao().getNome());
                centroInformacaoPropTecFormacao.setSigla(model.getProcessoAdministrativo().getResponsavelFormacao().getPropriedadesTecnico().getCentroInformacao().getSigla());
                propriedadesTecnicoFormacao.setCentroInformacao(centroInformacaoPropTecFormacao);

                responsavelFormacao.setPropriedadesTecnico(propriedadesTecnicoFormacao);

                responsavelFormacao.setProfissao(model.getProcessoAdministrativo().getResponsavelFormacao().getProfissao());
                responsavelFormacao.setPassaporte(model.getProcessoAdministrativo().getResponsavelFormacao().getPassaporte());
                responsavelFormacao.setOrgaoEmissor(model.getProcessoAdministrativo().getResponsavelFormacao().getOrgaoEmissor());
                responsavelFormacao.setNumeroConselhoProfissional(model.getProcessoAdministrativo().getResponsavelFormacao().getNumeroConselhoProfissional());
                responsavelFormacao.setNome(model.getProcessoAdministrativo().getResponsavelFormacao().getNome());
                responsavelFormacao.setNaturalidade(model.getProcessoAdministrativo().getResponsavelFormacao().getNaturalidade());
                responsavelFormacao.setFiliacaoPai(model.getProcessoAdministrativo().getResponsavelFormacao().getFiliacaoPai());
                responsavelFormacao.setFiliacaoMae(model.getProcessoAdministrativo().getResponsavelFormacao().getFiliacaoMae());
                responsavelFormacao.setEstadoEmissorConselhoProfissional(model.getProcessoAdministrativo().getResponsavelFormacao().getEstadoEmissorConselhoProfissional());
                responsavelFormacao.setEstadoCivil(model.getProcessoAdministrativo().getResponsavelFormacao().getEstadoCivil());
                responsavelFormacao.setDataPassaporte(model.getProcessoAdministrativo().getResponsavelFormacao().getDataPassaporte());
                responsavelFormacao.setDataNascimento(model.getProcessoAdministrativo().getResponsavelFormacao().getDataNascimento());
                responsavelFormacao.setCpf(model.getProcessoAdministrativo().getResponsavelFormacao().getCpf());
                responsavelFormacao.setConselhoProfissional(model.getProcessoAdministrativo().getResponsavelFormacao().getConselhoProfissional());

                if (model.getProcessoAdministrativo().getResponsavelFormacao().getConjuge() != null) {
                    PessoaFisicaConjugeRequestDTO conjugeFormacao = new PessoaFisicaConjugeRequestDTO();
                    conjugeFormacao.setCargo(model.getProcessoAdministrativo().getResponsavelFormacao().getConjuge().getCargo());
                    conjugeFormacao.setSexo(model.getProcessoAdministrativo().getResponsavelFormacao().getConjuge().getSexo());
                    conjugeFormacao.setRg(model.getProcessoAdministrativo().getResponsavelFormacao().getConjuge().getRg());
                    conjugeFormacao.setProfissao(model.getProcessoAdministrativo().getResponsavelFormacao().getConjuge().getProfissao());
                    conjugeFormacao.setPassaporte(model.getProcessoAdministrativo().getResponsavelFormacao().getConjuge().getPassaporte());
                    conjugeFormacao.setOrgaoEmissor(model.getProcessoAdministrativo().getResponsavelFormacao().getConjuge().getOrgaoEmissor());
                    conjugeFormacao.setNumeroConselhoProfissional(model.getProcessoAdministrativo().getResponsavelFormacao().getConjuge().getNumeroConselhoProfissional());
                    conjugeFormacao.setNome(model.getProcessoAdministrativo().getResponsavelFormacao().getConjuge().getNome());
                    conjugeFormacao.setNaturalidade(model.getProcessoAdministrativo().getResponsavelFormacao().getConjuge().getNaturalidade());
                    conjugeFormacao.setFiliacaoPai(model.getProcessoAdministrativo().getResponsavelFormacao().getConjuge().getFiliacaoPai());
                    conjugeFormacao.setFiliacaoMae(model.getProcessoAdministrativo().getResponsavelFormacao().getConjuge().getFiliacaoMae());
                    conjugeFormacao.setEstadoEmissorConselhoProfissional(model.getProcessoAdministrativo().getResponsavelFormacao().getConjuge().getEstadoEmissorConselhoProfissional());
                    conjugeFormacao.setEstadoCivil(model.getProcessoAdministrativo().getResponsavelFormacao().getConjuge().getEstadoCivil());
                    conjugeFormacao.setDataPassaporte(model.getProcessoAdministrativo().getResponsavelFormacao().getConjuge().getDataPassaporte());
                    conjugeFormacao.setDataNascimento(model.getProcessoAdministrativo().getResponsavelFormacao().getConjuge().getDataNascimento());
                    conjugeFormacao.setCpf(model.getProcessoAdministrativo().getResponsavelFormacao().getConjuge().getCpf());
                    conjugeFormacao.setConselhoProfissional(model.getProcessoAdministrativo().getResponsavelFormacao().getConjuge().getConselhoProfissional());
                    responsavelFormacao.setConjuge(conjugeFormacao);
                }

                processoAdministrativoRequestDTO.setResponsavelFormacao(responsavelFormacao);
            }


            if (model.getProcessoAdministrativo().getResponsavelCancelamento() != null) {
                PessoaFisicaRequestDTO responsavelCancelamento = new PessoaFisicaRequestDTO();
                responsavelCancelamento.setCargo(model.getProcessoAdministrativo().getResponsavelCancelamento().getCargo());
                responsavelCancelamento.setSexo(model.getProcessoAdministrativo().getResponsavelCancelamento().getSexo());
                responsavelCancelamento.setRg(model.getProcessoAdministrativo().getResponsavelCancelamento().getRg());

                PropriedadesTecnicoRequestDTO propriedadesTecnicoCancelamento = new PropriedadesTecnicoRequestDTO();
                propriedadesTecnicoCancelamento.setMatricula(model.getProcessoAdministrativo().getResponsavelCancelamento().getPropriedadesTecnico().getMatricula());

                CentroInformacaoRequestDTO centroInformacaoPropTecCancelamento = new CentroInformacaoRequestDTO();
                centroInformacaoPropTecCancelamento.setGerente(model.getProcessoAdministrativo().getResponsavelCancelamento().getPropriedadesTecnico().getCentroInformacao().getGerente());
                centroInformacaoPropTecCancelamento.setId(model.getProcessoAdministrativo().getResponsavelCancelamento().getPropriedadesTecnico().getCentroInformacao().getId());
                centroInformacaoPropTecCancelamento.setNome(model.getProcessoAdministrativo().getResponsavelCancelamento().getPropriedadesTecnico().getCentroInformacao().getNome());
                centroInformacaoPropTecCancelamento.setSigla(model.getProcessoAdministrativo().getResponsavelCancelamento().getPropriedadesTecnico().getCentroInformacao().getSigla());
                propriedadesTecnicoCancelamento.setCentroInformacao(centroInformacaoPropTecCancelamento);

                responsavelCancelamento.setPropriedadesTecnico(propriedadesTecnicoCancelamento);

                responsavelCancelamento.setProfissao(model.getProcessoAdministrativo().getResponsavelCancelamento().getProfissao());
                responsavelCancelamento.setPassaporte(model.getProcessoAdministrativo().getResponsavelCancelamento().getPassaporte());
                responsavelCancelamento.setOrgaoEmissor(model.getProcessoAdministrativo().getResponsavelCancelamento().getOrgaoEmissor());
                responsavelCancelamento.setNumeroConselhoProfissional(model.getProcessoAdministrativo().getResponsavelCancelamento().getNumeroConselhoProfissional());
                responsavelCancelamento.setNome(model.getProcessoAdministrativo().getResponsavelCancelamento().getNome());
                responsavelCancelamento.setNaturalidade(model.getProcessoAdministrativo().getResponsavelCancelamento().getNaturalidade());
                responsavelCancelamento.setFiliacaoPai(model.getProcessoAdministrativo().getResponsavelCancelamento().getFiliacaoPai());
                responsavelCancelamento.setFiliacaoMae(model.getProcessoAdministrativo().getResponsavelCancelamento().getFiliacaoMae());
                responsavelCancelamento.setEstadoEmissorConselhoProfissional(model.getProcessoAdministrativo().getResponsavelCancelamento().getEstadoEmissorConselhoProfissional());
                responsavelCancelamento.setEstadoCivil(model.getProcessoAdministrativo().getResponsavelCancelamento().getEstadoCivil());
                responsavelCancelamento.setDataPassaporte(model.getProcessoAdministrativo().getResponsavelCancelamento().getDataPassaporte());
                responsavelCancelamento.setDataNascimento(model.getProcessoAdministrativo().getResponsavelCancelamento().getDataNascimento());
                responsavelCancelamento.setCpf(model.getProcessoAdministrativo().getResponsavelCancelamento().getCpf());
                responsavelCancelamento.setConselhoProfissional(model.getProcessoAdministrativo().getResponsavelCancelamento().getConselhoProfissional());

                if (model.getProcessoAdministrativo().getResponsavelCancelamento().getConjuge() != null) {
                    PessoaFisicaConjugeRequestDTO conjugeCancelamento = new PessoaFisicaConjugeRequestDTO();
                    conjugeCancelamento.setCargo(model.getProcessoAdministrativo().getResponsavelCancelamento().getConjuge().getCargo());
                    conjugeCancelamento.setSexo(model.getProcessoAdministrativo().getResponsavelCancelamento().getConjuge().getSexo());
                    conjugeCancelamento.setRg(model.getProcessoAdministrativo().getResponsavelCancelamento().getConjuge().getRg());
                    conjugeCancelamento.setProfissao(model.getProcessoAdministrativo().getResponsavelCancelamento().getConjuge().getProfissao());
                    conjugeCancelamento.setPassaporte(model.getProcessoAdministrativo().getResponsavelCancelamento().getConjuge().getPassaporte());
                    conjugeCancelamento.setOrgaoEmissor(model.getProcessoAdministrativo().getResponsavelCancelamento().getConjuge().getOrgaoEmissor());
                    conjugeCancelamento.setNumeroConselhoProfissional(model.getProcessoAdministrativo().getResponsavelCancelamento().getConjuge().getNumeroConselhoProfissional());
                    conjugeCancelamento.setNome(model.getProcessoAdministrativo().getResponsavelCancelamento().getConjuge().getNome());
                    conjugeCancelamento.setNaturalidade(model.getProcessoAdministrativo().getResponsavelCancelamento().getConjuge().getNaturalidade());
                    conjugeCancelamento.setFiliacaoPai(model.getProcessoAdministrativo().getResponsavelCancelamento().getConjuge().getFiliacaoPai());
                    conjugeCancelamento.setFiliacaoMae(model.getProcessoAdministrativo().getResponsavelCancelamento().getConjuge().getFiliacaoMae());
                    conjugeCancelamento.setEstadoEmissorConselhoProfissional(model.getProcessoAdministrativo().getResponsavelCancelamento().getConjuge().getEstadoEmissorConselhoProfissional());
                    conjugeCancelamento.setEstadoCivil(model.getProcessoAdministrativo().getResponsavelCancelamento().getConjuge().getEstadoCivil());
                    conjugeCancelamento.setDataPassaporte(model.getProcessoAdministrativo().getResponsavelCancelamento().getConjuge().getDataPassaporte());
                    conjugeCancelamento.setDataNascimento(model.getProcessoAdministrativo().getResponsavelCancelamento().getConjuge().getDataNascimento());
                    conjugeCancelamento.setCpf(model.getProcessoAdministrativo().getResponsavelCancelamento().getConjuge().getCpf());
                    conjugeCancelamento.setConselhoProfissional(model.getProcessoAdministrativo().getResponsavelCancelamento().getConjuge().getConselhoProfissional());
                    responsavelCancelamento.setConjuge(conjugeCancelamento);
                }

                processoAdministrativoRequestDTO.setResponsavelCancelamento(responsavelCancelamento);
            }


            if (model.getProcessoAdministrativo().getTramitacaoAtual() != null) {
                TramitacaoRequestDTO tramitacaoRequestDTO = new TramitacaoRequestDTO();
                tramitacaoRequestDTO.setComentario(model.getProcessoAdministrativo().getTramitacaoAtual().getComentario());
                tramitacaoRequestDTO.setDataAceite(model.getProcessoAdministrativo().getTramitacaoAtual().getDataAceite());
                tramitacaoRequestDTO.setDataCriacao(model.getProcessoAdministrativo().getTramitacaoAtual().getDataCriacao());
                tramitacaoRequestDTO.setDataRetencao(model.getProcessoAdministrativo().getTramitacaoAtual().getDataRetencao());
                tramitacaoRequestDTO.setDataSaida(model.getProcessoAdministrativo().getTramitacaoAtual().getDataSaida());
                tramitacaoRequestDTO.setId(model.getProcessoAdministrativo().getTramitacaoAtual().getId());
                tramitacaoRequestDTO.setParecerRecusa(model.getProcessoAdministrativo().getTramitacaoAtual().getParecerRecusa());
                tramitacaoRequestDTO.setPublico(model.getProcessoAdministrativo().getTramitacaoAtual().getPublico());
                tramitacaoRequestDTO.setSituacao(model.getProcessoAdministrativo().getTramitacaoAtual().getSituacao());
                tramitacaoRequestDTO.setTipo(model.getProcessoAdministrativo().getTramitacaoAtual().getTipo());

                EtapaRequestDTO etapa = new EtapaRequestDTO();
                etapa.setVersao(model.getProcessoAdministrativo().getTramitacaoAtual().getEtapa().getVersao());
                etapa.setValorParametro(model.getProcessoAdministrativo().getTramitacaoAtual().getEtapa().getValorParametro());
                etapa.setTipoEncaminhamento(model.getProcessoAdministrativo().getTramitacaoAtual().getEtapa().getTipoEncaminhamento());
                etapa.setTipo(model.getProcessoAdministrativo().getTramitacaoAtual().getEtapa().getTipo());
                etapa.setPublico(model.getProcessoAdministrativo().getTramitacaoAtual().getEtapa().getPublico());
                etapa.setPrazo(model.getProcessoAdministrativo().getTramitacaoAtual().getEtapa().getPrazo());
                etapa.setPosy(model.getProcessoAdministrativo().getTramitacaoAtual().getEtapa().getPosy());
                etapa.setPosx(model.getProcessoAdministrativo().getTramitacaoAtual().getEtapa().getPosx());
                etapa.setNome(model.getProcessoAdministrativo().getTramitacaoAtual().getEtapa().getNome());
                etapa.setDescricao(model.getProcessoAdministrativo().getTramitacaoAtual().getEtapa().getDescricao());
                etapa.setAtivo(model.getProcessoAdministrativo().getTramitacaoAtual().getEtapa().getAtivo());
                tramitacaoRequestDTO.setEtapa(etapa);


                PessoaFisicaRequestDTO tecnico = new PessoaFisicaRequestDTO();
                tecnico.setCargo(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getCargo());
                tecnico.setConselhoProfissional(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getConselhoProfissional());
                tecnico.setCpf(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getCpf());
                tecnico.setDataNascimento(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getDataNascimento());
                tecnico.setDataPassaporte(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getDataPassaporte());
                tecnico.setEstadoCivil(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getEstadoCivil());
                tecnico.setEstadoEmissor(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getEstadoEmissor());
                tecnico.setEstadoEmissorConselhoProfissional(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getEstadoEmissorConselhoProfissional());
                tecnico.setFiliacaoMae(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getFiliacaoMae());
                tecnico.setFiliacaoPai(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getFiliacaoPai());
                tecnico.setNaturalidade(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getNaturalidade());
                tecnico.setNome(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getNome());
                tecnico.setNumeroConselhoProfissional(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getNumeroConselhoProfissional());
                tecnico.setOrgaoEmissor(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getOrgaoEmissor());
                tecnico.setPassaporte(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getPassaporte());
                tecnico.setProfissao(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getProfissao());

                if (model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getConjuge() != null) {
                    PessoaFisicaConjugeRequestDTO conjugeResponsavelAnalise = new PessoaFisicaConjugeRequestDTO();
                    conjugeResponsavelAnalise.setCargo(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getConjuge().getCargo());
                    conjugeResponsavelAnalise.setConselhoProfissional(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getConjuge().getConselhoProfissional());
                    conjugeResponsavelAnalise.setCpf(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getConjuge().getCpf());
                    conjugeResponsavelAnalise.setDataNascimento(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getConjuge().getDataNascimento());
                    conjugeResponsavelAnalise.setDataPassaporte(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getConjuge().getDataPassaporte());
                    conjugeResponsavelAnalise.setEstadoCivil(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getConjuge().getEstadoCivil());
                    conjugeResponsavelAnalise.setEstadoEmissor(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getConjuge().getEstadoEmissor());
                    conjugeResponsavelAnalise.setEstadoEmissorConselhoProfissional(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getConjuge().getEstadoEmissorConselhoProfissional());
                    conjugeResponsavelAnalise.setFiliacaoMae(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getConjuge().getFiliacaoMae());
                    conjugeResponsavelAnalise.setFiliacaoPai(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getConjuge().getFiliacaoPai());
                    conjugeResponsavelAnalise.setNaturalidade(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getConjuge().getNaturalidade());
                    conjugeResponsavelAnalise.setNome(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getConjuge().getNome());
                    conjugeResponsavelAnalise.setNumeroConselhoProfissional(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getConjuge().getNumeroConselhoProfissional());
                    conjugeResponsavelAnalise.setOrgaoEmissor(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getConjuge().getOrgaoEmissor());
                    conjugeResponsavelAnalise.setPassaporte(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getConjuge().getPassaporte());
                    conjugeResponsavelAnalise.setProfissao(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getConjuge().getProfissao());
                    tecnico.setConjuge(conjugeResponsavelAnalise);
                }


                if (model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico() != null) {
                    CentroInformacaoRequestDTO centroInformacaoRequestDTO_PropriedadesTecnico = new CentroInformacaoRequestDTO();
                    centroInformacaoRequestDTO_PropriedadesTecnico.setGerente(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getPropriedadesTecnico().getCentroInformacao().getGerente());
                    centroInformacaoRequestDTO_PropriedadesTecnico.setId(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getPropriedadesTecnico().getCentroInformacao().getId());
                    centroInformacaoRequestDTO_PropriedadesTecnico.setNome(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getPropriedadesTecnico().getCentroInformacao().getNome());
                    centroInformacaoRequestDTO_PropriedadesTecnico.setSigla(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getPropriedadesTecnico().getCentroInformacao().getSigla());

                    PropriedadesTecnicoRequestDTO propriedadesTecnicoReqDTO = new PropriedadesTecnicoRequestDTO();
                    propriedadesTecnicoReqDTO.setCentroInformacao(centroInformacaoRequestDTO_PropriedadesTecnico);

                    propriedadesTecnicoReqDTO.setMatricula(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getPropriedadesTecnico().getMatricula());
                    tecnico.setPropriedadesTecnico(propriedadesTecnicoReqDTO);
                }

                tecnico.setRg(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getRg());
                tecnico.setSexo(model.getProcessoAdministrativo().getTramitacaoAtual().getTecnico().getSexo());
                tramitacaoRequestDTO.setTecnico(tecnico);

                CentroInformacaoRequestDTO centroInformacaoRequestDTO = new CentroInformacaoRequestDTO();
                centroInformacaoRequestDTO.setGerente(model.getProcessoAdministrativo().getTramitacaoAtual().getCentroInformacao().getGerente());
                centroInformacaoRequestDTO.setId(model.getProcessoAdministrativo().getTramitacaoAtual().getCentroInformacao().getId());
                centroInformacaoRequestDTO.setNome(model.getProcessoAdministrativo().getTramitacaoAtual().getCentroInformacao().getNome());
                centroInformacaoRequestDTO.setSigla(model.getProcessoAdministrativo().getTramitacaoAtual().getCentroInformacao().getSigla());
                tramitacaoRequestDTO.setCentroInformacao(centroInformacaoRequestDTO);
                processoAdministrativoRequestDTO.setTramitacaoAtual(tramitacaoRequestDTO);
            }


            if (model.getProcessoAdministrativo().getTipoProcesso() != null) {
                TipoProcessoAdministrativoRequestDTO tipoProcesso = new TipoProcessoAdministrativoRequestDTO();
                tipoProcesso.setAtivo(model.getProcessoAdministrativo().getTipoProcesso().isAtivo());
                tipoProcesso.setCategoria(model.getProcessoAdministrativo().getTipoProcesso().getCategoria());


                if (model.getProcessoAdministrativo().getTipoProcesso().getCentroInformacaoInicial() != null) {
                    CentroInformacaoRequestDTO centroInformacaoInicial = new CentroInformacaoRequestDTO();
                    centroInformacaoInicial.setSigla(model.getProcessoAdministrativo().getTipoProcesso().getCentroInformacaoInicial().getSigla());
                    centroInformacaoInicial.setNome(model.getProcessoAdministrativo().getTipoProcesso().getCentroInformacaoInicial().getNome());
                    centroInformacaoInicial.setId(model.getProcessoAdministrativo().getTipoProcesso().getCentroInformacaoInicial().getId());
                    centroInformacaoInicial.setGerente(model.getProcessoAdministrativo().getTipoProcesso().getCentroInformacaoInicial().getGerente());
                    tipoProcesso.setCentroInformacaoInicial(centroInformacaoInicial);
                }

                tipoProcesso.setDescricao(model.getProcessoAdministrativo().getTipoProcesso().getDescricao());

                FluxoRequestDTO fluxoRequestDTO = new FluxoRequestDTO();
                fluxoRequestDTO.setAtivo(model.getProcessoAdministrativo().getTipoProcesso().getFluxo().getAtivo());
                fluxoRequestDTO.setDescricao(model.getProcessoAdministrativo().getTipoProcesso().getFluxo().getDescricao());

                List<EtapaRequestDTO> listEtapaRequestDTO = new ArrayList<EtapaRequestDTO>();
                for (int y = 0; y < model.getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().size(); y++) {
                    EtapaRequestDTO item = new EtapaRequestDTO();
                    item.setAtivo(model.getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getAtivo());
                    item.setDescricao(model.getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getDescricao());
                    item.setNome(model.getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getNome());
                    item.setPosx(model.getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getPosx());
                    item.setPosy(model.getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getPosy());
                    item.setPrazo(model.getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getPrazo());
                    item.setPublico(model.getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getPublico());
                    item.setTipo(model.getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getTipo());
                    item.setTipoEncaminhamento(model.getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getTipoEncaminhamento());
                    item.setValorParametro(model.getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getValorParametro());
                    item.setVersao(model.getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getVersao());

                    listEtapaRequestDTO.add(y, item);
                }

                fluxoRequestDTO.setEtapas(listEtapaRequestDTO);

                fluxoRequestDTO.setIcone(model.getProcessoAdministrativo().getTipoProcesso().getFluxo().getIcone());
                fluxoRequestDTO.setNome(model.getProcessoAdministrativo().getTipoProcesso().getFluxo().getNome());

                if (model.getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso() != null) {
                    TipoProcessoRequestDTO tipoProcessoRequestDTO = new TipoProcessoRequestDTO();
                    tipoProcessoRequestDTO.setCategoria(model.getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getCategoria());
                    tipoProcessoRequestDTO.setCobranca(model.getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getCobranca());
                    tipoProcessoRequestDTO.setDependencia(model.getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getDependencia());
                    tipoProcessoRequestDTO.setDescricao(model.getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getDescricao());
                    tipoProcessoRequestDTO.setEmissaoLicenca(model.getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getEmissaoLicenca());
                    tipoProcessoRequestDTO.setNome(model.getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getNome());
                    tipoProcessoRequestDTO.setPrazoCertificado(model.getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getPrazoCertificado());
                    tipoProcessoRequestDTO.setPrazoFormacao(model.getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getPrazoFormacao());
                    tipoProcessoRequestDTO.setPrazoFormacaoFinalizacao(model.getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getPrazoFormacaoFinalizacao());
                    tipoProcessoRequestDTO.setSigla(model.getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getSigla());
                    fluxoRequestDTO.setTipoProcesso(tipoProcessoRequestDTO);
                }

                fluxoRequestDTO.setValido(model.getProcessoAdministrativo().getTipoProcesso().getFluxo().getValido());
                tipoProcesso.setFluxo(fluxoRequestDTO);

                tipoProcesso.setLimiteOficio(model.getProcessoAdministrativo().getTipoProcesso().getLimiteOficio());
                tipoProcesso.setNome(model.getProcessoAdministrativo().getTipoProcesso().getNome());
                tipoProcesso.setPrazo(model.getProcessoAdministrativo().getTipoProcesso().getPrazo());
                tipoProcesso.setPrazoConfirmacaoEmail(model.getProcessoAdministrativo().getTipoProcesso().getPrazoConfirmacaoEmail());
                tipoProcesso.setSigla(model.getProcessoAdministrativo().getTipoProcesso().getSigla());

                List<TipoProcessoAdministrativoDocumentoRequestDTO> listTipoProcessoAdministrativoDocumentos = new ArrayList<TipoProcessoAdministrativoDocumentoRequestDTO>();

                for (int i = 0; i < model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().size(); i++) {

                    TipoProcessoAdministrativoDocumentoRequestDTO item = new TipoProcessoAdministrativoDocumentoRequestDTO();

                    DocumentoRequestDTO documentoRequestDTO = new DocumentoRequestDTO();
                    documentoRequestDTO.setId(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getDocumento().getId().longValue());
                    documentoRequestDTO.setNome(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getDocumento().getNome());
                    documentoRequestDTO.setDescricao(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getDocumento().getDescricao());

                    item.setDocumento(documentoRequestDTO);
                    item.setId(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getId());
                    item.setObrigatorio(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getObrigatorio());

                    TipoProcessoAdministrativoRequestDTO tipoProcessoAdministrativoRequestDTO = new TipoProcessoAdministrativoRequestDTO();
                    tipoProcessoAdministrativoRequestDTO.setSigla(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getSigla());
                    tipoProcessoAdministrativoRequestDTO.setPrazoConfirmacaoEmail(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getPrazoConfirmacaoEmail());
                    tipoProcessoAdministrativoRequestDTO.setPrazo(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getPrazo());
                    tipoProcessoAdministrativoRequestDTO.setNome(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getNome());
                    tipoProcessoAdministrativoRequestDTO.setLimiteOficio(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getLimiteOficio());


                    FluxoRequestDTO fluxoRequest = new FluxoRequestDTO();
                    fluxoRequest.setAtivo(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getAtivo());
                    fluxoRequest.setDescricao(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getDescricao());

                    List<EtapaRequestDTO> listEtapaRequest = new ArrayList<EtapaRequestDTO>();
                    for (int y = 0; y < model.getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().size(); y++) {
                        EtapaRequestDTO elem = new EtapaRequestDTO();
                        elem.setAtivo(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getAtivo());
                        elem.setDescricao(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getDescricao());
                        elem.setNome(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getNome());
                        elem.setPosx(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getPosx());
                        elem.setPosy(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getPosy());
                        elem.setPrazo(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getPrazo());
                        elem.setPublico(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getPublico());
                        elem.setTipo(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getTipo());
                        elem.setTipoEncaminhamento(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getTipoEncaminhamento());
                        elem.setValorParametro(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getValorParametro());
                        elem.setVersao(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getVersao());

                        listEtapaRequest.add(y, elem);
                    }

                    fluxoRequest.setEtapas(listEtapaRequest);

                    fluxoRequest.setIcone(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getIcone());
                    fluxoRequest.setNome(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getNome());

                    TipoProcessoRequestDTO tipoProcessoRequest = new TipoProcessoRequestDTO();
                    tipoProcessoRequest.setCategoria(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getCategoria());
                    tipoProcessoRequest.setCobranca(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getCobranca());
                    tipoProcessoRequest.setDependencia(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getDependencia());
                    tipoProcessoRequest.setDescricao(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getDescricao());
                    tipoProcessoRequest.setEmissaoLicenca(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getEmissaoLicenca());
                    tipoProcessoRequest.setNome(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getNome());
                    tipoProcessoRequest.setPrazoCertificado(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getPrazoCertificado());
                    tipoProcessoRequest.setPrazoFormacao(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getPrazoFormacao());
                    tipoProcessoRequest.setPrazoFormacaoFinalizacao(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getPrazoFormacaoFinalizacao());
                    tipoProcessoRequest.setSigla(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getSigla());
                    fluxoRequest.setTipoProcesso(tipoProcessoRequest);

                    fluxoRequest.setValido(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getValido());
                    tipoProcessoAdministrativoRequestDTO.setFluxo(fluxoRequest);

                    tipoProcessoAdministrativoRequestDTO.setDescricao(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getDescricao());

                    CentroInformacaoRequestDTO centroInformacaoRequestDTO_tipoProcessoAdministrativo = new CentroInformacaoRequestDTO();
                    centroInformacaoRequestDTO_tipoProcessoAdministrativo.setGerente(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getCentroInformacaoInicial().getGerente());
                    centroInformacaoRequestDTO_tipoProcessoAdministrativo.setId(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getCentroInformacaoInicial().getId());
                    centroInformacaoRequestDTO_tipoProcessoAdministrativo.setNome(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getCentroInformacaoInicial().getNome());
                    centroInformacaoRequestDTO_tipoProcessoAdministrativo.setSigla(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getCentroInformacaoInicial().getSigla());

                    tipoProcessoAdministrativoRequestDTO.setCentroInformacaoInicial(centroInformacaoRequestDTO_tipoProcessoAdministrativo);

                    tipoProcessoAdministrativoRequestDTO.setCategoria(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getCategoria());
                    tipoProcessoAdministrativoRequestDTO.setAtivo(model.getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().isAtivo());

                    item.setTipoProcessoAdministrativo(tipoProcessoAdministrativoRequestDTO);

                    listTipoProcessoAdministrativoDocumentos.add(i, item);
                }

                tipoProcesso.setTipoProcessoAdministrativoDocumentos(listTipoProcessoAdministrativoDocumentos);

                processoAdministrativoRequestDTO.setTipoProcesso(tipoProcesso);
            }

            processoAdministrativoRequestDTO.setSituacaoProcesso(model.getProcessoAdministrativo().getSituacaoProcesso());
            processoAdministrativoRequestDTO.setCategoria(model.getProcessoAdministrativo().getCategoria());
            processoAdministrativoDocumentoRequestDTO.setProcessoAdministrativo(processoAdministrativoRequestDTO);


            PessoaRequestDTO pessoaRequestDTO = new PessoaRequestDTO();
            pessoaRequestDTO.setCaixaPostal(model.getPessoa().getCaixaPostal());
            pessoaRequestDTO.setCep(model.getPessoa().getCep());
            pessoaRequestDTO.setCidade(model.getPessoa().getCidade());
            pessoaRequestDTO.setComplemento(model.getPessoa().getComplemento());
            pessoaRequestDTO.setDataCadastro(model.getPessoa().getDataCadastro());
            pessoaRequestDTO.setDataRegimeEspecial(model.getPessoa().getDataRegimeEspecial());
            pessoaRequestDTO.setEmail(model.getPessoa().getEmail());
            pessoaRequestDTO.setEmailAlternativo(model.getPessoa().getEmailAlternativo());
            pessoaRequestDTO.setEndereco(model.getPessoa().getEndereco());
            pessoaRequestDTO.setEstado(model.getPessoa().getEstado());
            pessoaRequestDTO.setFax(model.getPessoa().getFax());
            pessoaRequestDTO.setFaxAlternativo(model.getPessoa().getFaxAlternativo());
            pessoaRequestDTO.setMunicipio(model.getPessoa().getMunicipio());
            pessoaRequestDTO.setNacionalidade(model.getPessoa().getNacionalidade());
            pessoaRequestDTO.setNomePessoa(model.getPessoa().getNomePessoa());
            pessoaRequestDTO.setNomeRazao(model.getPessoa().getNomeRazao());
            pessoaRequestDTO.setNumeroIdentificacao(model.getPessoa().getNumeroIdentificacao());
            pessoaRequestDTO.setPais(model.getPessoa().getPais());
            pessoaRequestDTO.setPeriodoPagamentoRegimeEspecial(model.getPessoa().getPeriodoPagamentoRegimeEspecial());
            pessoaRequestDTO.setPeriodoRegimeEspecial(model.getPessoa().getPeriodoRegimeEspecial());
            pessoaRequestDTO.setPermitirVerCarRT(model.getPessoa().isPermitirVerCarRT());
            pessoaRequestDTO.setPorte(model.getPessoa().getPorte());
            pessoaRequestDTO.setProvincia(model.getPessoa().getProvincia());
            pessoaRequestDTO.setStatus(model.getPessoa().getStatus());
            pessoaRequestDTO.setStatusRegimeEspecial(model.getPessoa().getStatusRegimeEspecial());
            pessoaRequestDTO.setTelefone(model.getPessoa().getTelefone());
            pessoaRequestDTO.setTelefoneAlternativo1(model.getPessoa().getTelefoneAlternativo1());
            pessoaRequestDTO.setTelefoneAlternativo2(model.getPessoa().getTelefoneAlternativo2());
            pessoaRequestDTO.setTipo(model.getPessoa().getTipo());

            UsuarioRequestDTO usuario = new UsuarioRequestDTO();
            usuario.setActive(model.getPessoa().getUser().getActive());
            usuario.setAdministradorAplicativoFiscalizacao(model.getPessoa().getUser().getAdministradorAplicativoFiscalizacao());
            usuario.setAdministrator(model.getPessoa().getUser().getAdministrator());
            usuario.setBloqueado(model.getPessoa().getUser().getBloqueado());
            usuario.setChangePassword(model.getPessoa().getUser().getChangePassword());
            usuario.setDescription(model.getPessoa().getUser().getDescription());
            usuario.setEmail(model.getPessoa().getUser().getEmail());
            usuario.setGroup(model.getPessoa().getUser().getGroup());
            usuario.setLogin(model.getPessoa().getUser().getLogin());

            ModuloRequestDTO modulo = new ModuloRequestDTO();
            modulo.setActive(model.getPessoa().getUser().getModule().getActive());
            modulo.setCode(model.getPessoa().getUser().getModule().getCode());
            modulo.setDescription(model.getPessoa().getUser().getModule().getDescription());
            modulo.setName(model.getPessoa().getUser().getModule().getName());
            modulo.setSystem(model.getPessoa().getUser().getModule().getSystem());
            usuario.setModule(modulo);

            usuario.setName(model.getPessoa().getUser().getName());
            usuario.setPassword(model.getPessoa().getUser().getPassword());
            pessoaRequestDTO.setUser(usuario);

            processoAdministrativoDocumentoRequestDTO.setPessoa(pessoaRequestDTO);
            processoAdministrativoDocumentoRequestDTO.setObrigatorio(model.getObrigatorio());

            DocumentoRequestDTO documentoRequestDTO = new DocumentoRequestDTO();
            documentoRequestDTO.setId(model.getDocumento().getId().longValue());
            documentoRequestDTO.setDescricao(model.getDocumento().getDescricao());
            documentoRequestDTO.setNome(model.getDocumento().getNome());
            processoAdministrativoDocumentoRequestDTO.setDocumento(documentoRequestDTO);

            processoAdministrativoDocumentoRequestDTO.setSituacao(model.getSituacao());
            processoAdministrativoDocumentoRequestDTO.setTipoDocumentoComplementar(model.getTipoDocumentoComplementar());
            processoAdministrativoDocumentoRequestDTO.setDescricao(model.getDescricao());
            processoAdministrativoDocumentoRequestDTO.setDataEnvio(model.getDataEnvio());
            processoAdministrativoDocumentoRequestDTO.setDataAnalise(model.getDataAnalise());
            processoAdministrativoDocumentoRequestDTO.setArquivo(model.getArquivo());
            processoAdministrativoDocumentoRequestDTO.setAnexoOriginalAlterado(model.getAnexoOriginalAlterado());
            processoAdministrativoDocumentoRequestDTO.setAnexoAnalise(model.getAnexoAnalise());
            processoAdministrativoDocumentoRequestDTO.setAnexoClonado(model.getAnexoClonado());


            if (model.getTecnicoResponsavelAnalise() != null) {
                PessoaFisicaRequestDTO tecnicoResponsavelAnalise = new PessoaFisicaRequestDTO();
                tecnicoResponsavelAnalise.setCargo(model.getTecnicoResponsavelAnalise().getCargo());
                tecnicoResponsavelAnalise.setConselhoProfissional(model.getTecnicoResponsavelAnalise().getConselhoProfissional());
                tecnicoResponsavelAnalise.setCpf(model.getTecnicoResponsavelAnalise().getCpf());
                tecnicoResponsavelAnalise.setDataNascimento(model.getTecnicoResponsavelAnalise().getDataNascimento());
                tecnicoResponsavelAnalise.setDataPassaporte(model.getTecnicoResponsavelAnalise().getDataPassaporte());
                tecnicoResponsavelAnalise.setEstadoCivil(model.getTecnicoResponsavelAnalise().getEstadoCivil());
                tecnicoResponsavelAnalise.setEstadoEmissor(model.getTecnicoResponsavelAnalise().getEstadoEmissor());
                tecnicoResponsavelAnalise.setEstadoEmissorConselhoProfissional(model.getTecnicoResponsavelAnalise().getEstadoEmissorConselhoProfissional());
                tecnicoResponsavelAnalise.setFiliacaoMae(model.getTecnicoResponsavelAnalise().getFiliacaoMae());
                tecnicoResponsavelAnalise.setFiliacaoPai(model.getTecnicoResponsavelAnalise().getFiliacaoPai());
                tecnicoResponsavelAnalise.setNaturalidade(model.getTecnicoResponsavelAnalise().getNaturalidade());
                tecnicoResponsavelAnalise.setNome(model.getTecnicoResponsavelAnalise().getNome());
                tecnicoResponsavelAnalise.setNumeroConselhoProfissional(model.getTecnicoResponsavelAnalise().getNumeroConselhoProfissional());
                tecnicoResponsavelAnalise.setOrgaoEmissor(model.getTecnicoResponsavelAnalise().getOrgaoEmissor());
                tecnicoResponsavelAnalise.setPassaporte(model.getTecnicoResponsavelAnalise().getPassaporte());
                tecnicoResponsavelAnalise.setProfissao(model.getTecnicoResponsavelAnalise().getProfissao());

                if (model.getTecnicoResponsavelAnalise().getConjuge() != null) {
                    PessoaFisicaConjugeRequestDTO conjugeResponsavelAnalise = new PessoaFisicaConjugeRequestDTO();
                    conjugeResponsavelAnalise.setCargo(model.getTecnicoResponsavelAnalise().getConjuge().getCargo());
                    conjugeResponsavelAnalise.setConselhoProfissional(model.getTecnicoResponsavelAnalise().getConjuge().getConselhoProfissional());
                    conjugeResponsavelAnalise.setCpf(model.getTecnicoResponsavelAnalise().getConjuge().getCpf());
                    conjugeResponsavelAnalise.setDataNascimento(model.getTecnicoResponsavelAnalise().getConjuge().getDataNascimento());
                    conjugeResponsavelAnalise.setDataPassaporte(model.getTecnicoResponsavelAnalise().getConjuge().getDataPassaporte());
                    conjugeResponsavelAnalise.setEstadoCivil(model.getTecnicoResponsavelAnalise().getConjuge().getEstadoCivil());
                    conjugeResponsavelAnalise.setEstadoEmissor(model.getTecnicoResponsavelAnalise().getConjuge().getEstadoEmissor());
                    conjugeResponsavelAnalise.setEstadoEmissorConselhoProfissional(model.getTecnicoResponsavelAnalise().getConjuge().getEstadoEmissorConselhoProfissional());
                    conjugeResponsavelAnalise.setFiliacaoMae(model.getTecnicoResponsavelAnalise().getConjuge().getFiliacaoMae());
                    conjugeResponsavelAnalise.setFiliacaoPai(model.getTecnicoResponsavelAnalise().getConjuge().getFiliacaoPai());
                    conjugeResponsavelAnalise.setNaturalidade(model.getTecnicoResponsavelAnalise().getConjuge().getNaturalidade());
                    conjugeResponsavelAnalise.setNome(model.getTecnicoResponsavelAnalise().getConjuge().getNome());
                    conjugeResponsavelAnalise.setNumeroConselhoProfissional(model.getTecnicoResponsavelAnalise().getConjuge().getNumeroConselhoProfissional());
                    conjugeResponsavelAnalise.setOrgaoEmissor(model.getTecnicoResponsavelAnalise().getConjuge().getOrgaoEmissor());
                    conjugeResponsavelAnalise.setPassaporte(model.getTecnicoResponsavelAnalise().getConjuge().getPassaporte());
                    conjugeResponsavelAnalise.setProfissao(model.getTecnicoResponsavelAnalise().getConjuge().getProfissao());
                    tecnicoResponsavelAnalise.setConjuge(conjugeResponsavelAnalise);
                }


                if (model.getTecnicoResponsavelAnalise() != null) {
                    CentroInformacaoRequestDTO centroInformacaoRequestDTO_PropriedadesTecnico = new CentroInformacaoRequestDTO();
                    centroInformacaoRequestDTO_PropriedadesTecnico.setGerente(model.getTecnicoResponsavelAnalise().getPropriedadesTecnico().getCentroInformacao().getGerente());
                    centroInformacaoRequestDTO_PropriedadesTecnico.setId(model.getTecnicoResponsavelAnalise().getPropriedadesTecnico().getCentroInformacao().getId());
                    centroInformacaoRequestDTO_PropriedadesTecnico.setNome(model.getTecnicoResponsavelAnalise().getPropriedadesTecnico().getCentroInformacao().getNome());
                    centroInformacaoRequestDTO_PropriedadesTecnico.setSigla(model.getTecnicoResponsavelAnalise().getPropriedadesTecnico().getCentroInformacao().getSigla());

                    PropriedadesTecnicoRequestDTO propriedadesTecnicoReqDTO = new PropriedadesTecnicoRequestDTO();
                    propriedadesTecnicoReqDTO.setCentroInformacao(centroInformacaoRequestDTO_PropriedadesTecnico);

                    propriedadesTecnicoReqDTO.setMatricula(model.getTecnicoResponsavelAnalise().getPropriedadesTecnico().getMatricula());
                    tecnicoResponsavelAnalise.setPropriedadesTecnico(propriedadesTecnicoReqDTO);
                }


                tecnicoResponsavelAnalise.setRg(model.getTecnicoResponsavelAnalise().getRg());
                tecnicoResponsavelAnalise.setSexo(model.getTecnicoResponsavelAnalise().getSexo());
                processoAdministrativoDocumentoRequestDTO.setTecnicoResponsavelAnalise(tecnicoResponsavelAnalise);
            }

            /*ObjectMapper mapper = new ObjectMapper();
            String json = mapper.writeValueAsString(processoAdministrativoDocumentoRequestDTO);

            BlockchainOutorgaServiceClientImp blockchainOutorgaServiceClientImp = new BlockchainOutorgaServiceClientImp();
            BlockchainResponseDTO response = blockchainOutorgaServiceClientImp.registrarBlockchainDocumento(processoAdministrativoDocumentoRequestDTO, desconectar);

            return response;*/
        } catch (Exception e) {
            throw new SGIException("Não foi possível registrar blockchain: " + e.getMessage(), SGIException.Level.ERROR);
        }
    }


    @Override
    public void removeDocumentoComplementar(ProcessoAdministrativoDocumento pad,
                                            List<ProcessoAdministrativoDocumento> listProcessoOutorgaDocumentos) throws SGIException {
        listProcessoOutorgaDocumentos.remove(pad);
        processoAdministrativoDocumentoBO.delete(pad);
    }

    private void resetarMemoriaCalculoManualLancamento(MemoriaCalculoLancamento mcl) throws Exception {
        mcl.setMemoriaCalculoReprovada(false);
        MemoriaCalculoLancamento mclManual = (MemoriaCalculoLancamento) mcl.getMemoriaCalculoManual();
        mcl.setMemoriaCalculoManual(null);

        if (mcl.isPersistent()) {
            memoriaCalculoLancamentoBO.save(mcl);
            memoriaCalculoLancamentoBO.delete(mclManual);
            dao.flush();
        }
    }

    private void resetarMemoriaCalculoManualCaptacaoSuperficial(MemoriaCalculoCaptacaoSuperficial mccs) throws Exception {
        mccs.setMemoriaCalculoReprovada(false);
        MemoriaCalculoCaptacaoSuperficial mccsManual = (MemoriaCalculoCaptacaoSuperficial) mccs.getMemoriaCalculoManual();
        mccs.setMemoriaCalculoManual(null);

        if (mccs.isPersistent()) {
            memoriaCalculoCaptacaoSuperficialBO.save(mccs);
            memoriaCalculoCaptacaoSuperficialBO.delete(mccsManual);
            dao.flush();
        }
    }

    private void resetarMemoriaCalculoManualBarramento(MemoriaCalculoBarramento mcb) throws Exception {
        mcb.setMemoriaCalculoReprovada(false);
        MemoriaCalculoBarramento mcbManual = (MemoriaCalculoBarramento) mcb.getMemoriaCalculoManual();
        mcb.setMemoriaCalculoManual(null);

        if (mcb.isPersistent()) {
            memoriaCalculoBarramentoBO.save(mcb);
            memoriaCalculoBarramentoBO.delete(mcbManual);
            dao.flush();
        }
    }

    private Double getValuePixelMapByDeclaracaoUso(DeclaracaoUso durh, String urlMap) throws Exception {
        String latitude, longitude;
        if (durh.getTipoPontoInterferencia() == TipoPontoInterferencia.BARRAMENTO) {
            latitude = ((Barramento) durh.getPontoInterferencia()).getLatitudeEixo();
            longitude = ((Barramento) durh.getPontoInterferencia()).getLongitudeEixo();
        } else {
            latitude = durh.getPontoInterferencia().getLatitude();
            longitude = durh.getPontoInterferencia().getLongitude();
        }
        Geometry ponto = geoUtil.getPoint(latitude, longitude);
        Geometry pontoTransformado = geoUtil.transformTo(ponto,
                durh.getPontoInterferencia().getProjecaoLocalizacaoPonto().getWkt(),
                CRSUtil.getSirgas2000().toWKT());

        float[] values = geoUtil.extractValuesOfCoordinate(pontoTransformado.getCoordinate().x, pontoTransformado.getCoordinate().y, urlMap);
        double value;

        if (values.length == 1) {
            value = values[0];

            return Double.valueOf(String.format(Locale.US, "%.2f", value));
        } else {
            throw new SGIErrorException("Não foi possível recuperar a Vazão de Referência no Ponto.");
        }
    }

    private Double getVazaoRequerida(DeclaracaoUso durh) throws SGIException {
        Double valorRequerido = 0.0, maiorVazaoRequeridaCalculada = 0.0, maiorVazaoRequerida = 0.0, valorVazao = 0.0;
        List<ConfiguracaoVazaoCaptacao> listConfiguracoes = declaracaoUsoBO.getConfiguracaoVazaoCaptacoes(durh);

        for (ConfiguracaoVazaoCaptacao cvc : listConfiguracoes) {
            valorVazao = cvc.getCapacidade();

            if (UnidadeVazao.METROS_CUBICOS_POR_HORA.equals(cvc.getUnidadeVazaoCaptacao())) {
                valorVazao *= UnidadeVazao.LITROS_POR_SEGUNDO.getFator();
            }

            valorRequerido = valorVazao;

            if (valorRequerido > maiorVazaoRequeridaCalculada) {
                maiorVazaoRequeridaCalculada = valorRequerido;
                maiorVazaoRequerida = valorVazao;
            }
        }

        return maiorVazaoRequerida;
    }

    private List<Feature> getFeicoesFromArquivo(String arquivo, Projecao projecaoShape) throws SGIException {
        try {
            File arquivoShape = FileSystemUtil.getFileFromURL(arquivo);

            if (projecaoShape == null || projecaoShape.getWkt() == null) {
                throw new SGIErrorException("A projeção não foi informada ou não possui uma definição associada.");
            }

            List<Feature> features = geoUtil.listFeatures(geoUtil.getZipDataStore(arquivoShape));
            return features;

        } catch (FileNotFoundException e) {
            throw new SGIErrorException("Não foi possível carregar seu arquivo shape, ele pode ter sido substituído e não ter sido processado. É necessário anexá-lo novamente antes de um novo processamento.");
        } catch (IOException e) {
            e.printStackTrace();
            throw new SGIErrorException("Ocorreu um erro durante a fase de processamento do arquivo ZIP. Não possível que o formato seja inválido ou o arquivo esteja corrompido.");
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException("Não foi possível carregar as feições a partir de seus arquivos shape. Certifique-se de que o formato é válido e que não esteja corrompido.");
        }
    }


    @Override
    public void refreshProcessoOutorgaDeclaracaoUso(ProcessoOutorgaDeclaracaoUso podu) {
        podu = dao.findById(ProcessoOutorgaDeclaracaoUso.class, podu.getId());
        dao.refresh(podu);
    }

    private static EntityManager createEntityManagerGIS() {
        return Persistence.createEntityManagerFactory("siriemaGis").createEntityManager();
    }

    @Override
    public List<DeclaracaoUsoImpeditivaCalculoAjusante> getDeclaracaoUsoImpeditivaAjusante(MemoriaCalculoSuperficial mcs) {
        try {
            Map<String, Object> param = new HashMap<String, Object>();
            param.put("memoriaCalculoSuperficial", mcs);
            return declaracaoUsoImpeditivaCalculoAjusanteBO.findFiltered(DeclaracaoUsoImpeditivaCalculoAjusante.class, param);
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public List<Outorga> findPendenteRelatorio(int startingAt, int maxPerPage) throws SGIException {
        try {

            List<Outorga> listOutorga = dao
                    .<Outorga>runNamedQuery("Outorga.findAllBySituacoesRelatorio")
                    .setParam("situacoes", EnumSet.of(SituacaoRelatorioOutorga.PENDENTE, SituacaoRelatorioOutorga.PRAZO_VENCIDO))
                    .getResultList();
            if (listOutorga != null && listOutorga.size() > maxPerPage) {
                return listOutorga.subList(startingAt, Math.min(listOutorga.size(), (maxPerPage + startingAt)));
            }
            return listOutorga;
        } catch (SGIException e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public FormularioOutorgaCNAR40 inicializaFormularioCNAR40(Outorga model, DeclaracaoUso declaracaoUso, MemoriaCalculoCaptacaoSubterranea memoriaCalculo) {
        FormularioOutorgaCNAR40Repository repository = new FormularioOutorgaCNAR40Repository(dao.getEntityManager());
        return new FormularioOutorgaCNAR40BO(repository).inicializa(model, declaracaoUso, memoriaCalculo);
    }

    @Override
    public void saveFormularioOutorgaCNAR40(FormularioOutorgaCNAR40 formularioOutorgaCNAR40) {
        FormularioOutorgaCNAR40Repository repository = new FormularioOutorgaCNAR40Repository(dao.getEntityManager());
        formularioOutorgaCNAR40 = new FormularioOutorgaCNAR40BO(repository).save(formularioOutorgaCNAR40);
    }

    @Override
    public void alterarSituacaoDURHsParaOutorgado(Outorga model) throws SGIException {
        try {
            processoOutorgaBO.alterarSituacaoDURHsParaOutorgado(model);
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public boolean possuiProcessoOutorgaPreRequisito(Outorga model) {
        return model.getProcessoOutorgaPreventiva() != null;
    }

    @Override
    public boolean possuiProcessoOutorgaTransferido(Outorga model) {
        return model.getProcessoOutorgaTransferido() != null;
    }

    @Override
    public void alterarSituacaoProcessoPreRequisitoParaVencida(Outorga model) {
        Outorga preRequisito = model.getProcessoOutorgaPreventiva();
        preRequisito.setSituacaoOutorga(SituacaoOutorga.VENCIDA);
        preRequisito = save(preRequisito);
        model.setProcessoOutorgaPreventiva(preRequisito);

    }

    @Override
    public void alterarSituacaoPortariaOutorgaParaRevogada(Outorga model) {
        List<PortariaOutorga> portarias = portariaOutorgaBO.findAllByProcessoOutorgaAndEmitida(model.getProcessoOutorgaPreventiva());
        if (!portarias.isEmpty()) {
            PortariaOutorga portariaOutorga = portarias.get(0);
            portariaOutorga.setSituacao(SituacaoPortariaOutorga.REVOGADA);
            portariaOutorga.setDataRevogacao(new Date());
            portariaOutorgaBO.save(portariaOutorga);
            model.setPortariasOutorga(portariaOutorgaBO.findAllByProcessoOutorga(model));
        }
    }

    private EnumSet<SituacaoDeclaracaoUso> getEnumSetSituacaoDeclaracoesUso(List<DeclaracaoUso> declaracoesUso) {
        EnumSet<SituacaoDeclaracaoUso> enumSetSitDeclaracoesUso = EnumSet.noneOf(SituacaoDeclaracaoUso.class);
        for (DeclaracaoUso declaracaoUso : declaracoesUso) {
            enumSetSitDeclaracoesUso.add(declaracaoUso.getSituacao());
        }
        return enumSetSitDeclaracoesUso;
    }

    @Override
    public void alterarSituacaoDURHsDeProcessoDeOutorgaComPreRequisito(Outorga model) {
        boolean indeferido = SituacaoOutorga.INDEFERIDO.equals(model.getSituacaoOutorga());

        List<ProcessoOutorgaDeclaracaoUso> processosOutorgaDeclaracaoDeUsoPreRequisito = model.getProcessoOutorgaPreventiva().getOutorgaDeclaracoesUso();
        List<DeclaracaoUso> durhsPreRequisito = getListDurhsByProcessosOutorgaDeclaraoDeUso(processosOutorgaDeclaracaoDeUsoPreRequisito);
        List<DeclaracaoUso> durhsProcesso = getListDurhsByProcessosOutorgaDeclaraoDeUso(model.getOutorgaDeclaracoesUso());

        //Aqui sera mantido por compatibilidade as duas formas de tratar as declaracoes de uso do direito de Uso sendo...
        //1- Apos clonar as durhs com Situacao Em Solicitacao
        if (!durhsProcesso.isEmpty() && getEnumSetSituacaoDeclaracoesUso(durhsProcesso).contains(SituacaoDeclaracaoUso.EM_SOLICITACAO)) {

            if (indeferido) {
                List<DeclaracaoUso> durhsPreRequisitoSolicitadas = new ArrayList<>();
                //Durh's do processo
                for (DeclaracaoUso declaracaoUso : durhsProcesso) {
                    durhsPreRequisitoSolicitadas.add(declaracaoUso.getReferencia());
                    if (SituacaoDeclaracaoUso.EM_SOLICITACAO.equals(declaracaoUso.getSituacao())) {
                        declaracaoUso.setSituacao(SituacaoDeclaracaoUso.CANCELADA);
                        declaracaoUsoBO.save(declaracaoUso);
                    }
                }

                //Durh's do pre-requisito
                for (DeclaracaoUso declaracaoUso : durhsPreRequisito) {
                    boolean solicitado = durhsPreRequisitoSolicitadas.contains(declaracaoUso);
                    boolean isSubterranea = TipoPontoInterferencia.CAPTACAOSUBTERRANEA.equals(declaracaoUso.getTipoPontoInterferencia());

                    if (!solicitado || !isSubterranea) {
                        declaracaoUso.setSituacao(SituacaoDeclaracaoUso.CANCELADA);
                    } else if (isSubterranea) {
                        declaracaoUso.setSituacao(SituacaoDeclaracaoUso.SUJEITA_A_OUTORGA);
                    }
                    declaracaoUsoBO.save(declaracaoUso);
                }

            }
        } else {//2- Antes de clonar as durhs com Situacao Em Solicitacao

            for (DeclaracaoUso declaracaoUso : durhsPreRequisito) {

                boolean solicitado = durhsProcesso.contains(declaracaoUso);
                boolean isSubterranea = TipoPontoInterferencia.CAPTACAOSUBTERRANEA.equals(declaracaoUso.getTipoPontoInterferencia());

                if (!solicitado || (indeferido && !isSubterranea)) {
                    declaracaoUso.setSituacao(SituacaoDeclaracaoUso.CANCELADA);
                } else if (indeferido && isSubterranea) {
                    declaracaoUso.setSituacao(SituacaoDeclaracaoUso.SUJEITA_A_OUTORGA);
                }
                declaracaoUsoBO.save(declaracaoUso);
            }
        }
    }

    private List<DeclaracaoUso> getListDurhsByProcessosOutorgaDeclaraoDeUso(List<ProcessoOutorgaDeclaracaoUso> processosOutorgaDeclaracaoDeUsoPreRequisito) {
        List<DeclaracaoUso> listDurhs = new ArrayList<>();
        for (ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso : processosOutorgaDeclaracaoDeUsoPreRequisito) {
            listDurhs.add(processoOutorgaDeclaracaoUso.getDeclaracaoUso());
        }
        return listDurhs;
    }

    @Override
    public void validarSePortariaFoiEmitida(Tramitacao tramitacaoNova, Outorga model) throws SGIErrorException {
        if (model.getTramitacaoAtual() != null
                && "Validação Gerencial".equals(model.getTramitacaoAtual().getEtapa().getNome()) && "Assinatura".equals(tramitacaoNova.getEtapa().getNome())) {
            List<PortariaOutorga> portarias = portariaOutorgaBO.findAllByProcessoOutorgaAndEmitida(model);
            if ((CollectionUtils.isEmpty(portarias) || (!CollectionUtils.isEmpty(portarias) && !temPortariaEmitida(portarias)))) {
                throw new SGIErrorException("Não é possível tramitar para etapa \"Assinatura\" sem ter sido emitida a Portaria Definitiva, favor verificar!");
            }
        }
    }

    @Override
    public void validarSePortariaAssinadaEDigitalizadaFoiAnexada(Tramitacao tramitacaoNova, Outorga model) throws SGIErrorException {
        if (tramitacaoNova != null && ("Deferido".equals(tramitacaoNova.getEtapa().getNome()) || "Indeferido".equals(tramitacaoNova.getEtapa().getNome()))) {
            PortariaOutorga portariaEmitida = portariaOutorgaBO.findBySituacaoAndProcessoOutorga(model, SituacaoPortariaOutorga.EMITIDA);
            if (portariaEmitida != null &&
                    portariaEmitida.getArquivo() == null && portariaOutorgaBO.getPortariaOutorgaAssinada(portariaEmitida.getId()) == null) {
                throw new SGIErrorException("Não é possível tramitar para Central de Atendimento etapa \"Deferido/Indeferido\" sem ter sido anexada a Portaria Assinada, favor verificar!");

            }
        }
    }

    @Override
    public Outorga findProcessoTransferenciaDeferidoByNumeroProcessoTransferido(Outorga outorga) throws SGIErrorException {
        try {
            Query query = dao.getEntityManager()
                    .createNamedQuery("Outorga.findProcessoTransferenciaDeferidoByNumeroProcessoTransferido");
            query.setParameter("numeroProcessoTransferido", outorga.getNumero());
            query.setFirstResult(0);
            query.setMaxResults(1);

            return (Outorga) query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    @Override
    public List<Outorga> findProcessosTransferenciaDeferidoByNumeroProcessoTransferido(Outorga outorga) throws SGIErrorException {
        try {
            Query query = dao.getEntityManager()
                    .createNamedQuery("Outorga.findProcessoTransferenciaDeferidoByNumeroProcessoTransferido");
            query.setParameter("numeroProcessoTransferido", outorga.getNumero());

            return query.getResultList();
        } catch (NoResultException e) {
            return null;
        }
    }

    private Boolean temPortariaEmitida(List<PortariaOutorga> portarias) {
        for (PortariaOutorga portariaOutorga : portarias) {
            if (SituacaoPortariaOutorga.EMITIDA.equals(portariaOutorga.getSituacao())) return true;
        }
        return false;
    }

    @Override
    public Outorga findProcessoOutorgaDeferidoParaAnexarPortariaByNumero(String numeroProcessoOutorga) throws SGIErrorException {
        try {
            Query query = dao.getEntityManager()
                    .createNamedQuery("Outorga.findProcessoOutorgaDeferidoParaAnexarPortariaByNumero");
            query.setParameter("numero", numeroProcessoOutorga);

            return (Outorga) query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    @Override
    public DeclaracaoUso getDeclaracaoUsoByProcessoVinculado(String numeroDURH, Outorga outorga) {
        try {
            Query query = dao.getEntityManager().createNamedQuery("ProcessoOutorgaDeclaracaoUso.findDeclaracaoUsoByNumeroAndProcessoOutorga");
            query.setParameter("numero", numeroDURH);
            query.setParameter("processoOutorga", outorga);

            return (DeclaracaoUso) query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    @Override
    public Outorga evictOutorgaCacheById(Integer id) {
        return dao.findByIdOutorga(id);
    }

}
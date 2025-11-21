package br.gov.ms.imasul.siriema.bo;

import br.com.nexen.xfweb.mail.XMail;
import br.gov.ms.imasul.siriema.bo.rule.ContaCorrenteTCRAEBO;
import br.gov.ms.imasul.siriema.bo.rule.TransacaoMovimentacaoCompensacaoBO;
import br.gov.ms.imasul.siriema.client.imp.CarServiceClientImp;
import br.gov.ms.imasul.siriema.dao.CarDAO;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.domain.wrapper.ResponseConflitoWrapper;
import br.gov.ms.imasul.siriema.dto.request.blockchain.*;
import br.gov.ms.imasul.siriema.dto.response.blockchain.BlockchainResponseDTO;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.entity.Bioma;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.exception.FalhaEnvioEmailException;
import br.gov.ms.imasul.siriema.mail.MailSenderUtil;
import br.gov.ms.imasul.siriema.repository.*;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.imasul.siriema.util.EmailCarUtil;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.dao.query.*;
import br.gov.ms.sgi.crud.entity.IBaseEntity;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;
import br.gov.ms.sgi.crud.exception.SGIInfoException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;
import com.lowagie.text.pdf.codec.Base64;
import feign.Response;
import org.apache.commons.beanutils.BeanToPropertyValueTransformer;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang.StringUtils;

import javax.ejb.*;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import javax.inject.Named;
import javax.persistence.PersistenceException;
import javax.persistence.Query;
import javax.persistence.RollbackException;
import javax.persistence.TypedQuery;
import javax.validation.ConstraintViolationException;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 */
@Default
@Stateless(name = "AnaliseCarBO")
@Local(IAnaliseCarBO.class)
public class AnaliseCarBO extends BaseBO<CAR> implements IAnaliseCarBO {

    @EJB
    IProcessoAdministrativoBO processoAdministrativoBO;
    @EJB
    ITramitacaoBO tramitacaoBO;
    @EJB
    IProcessoAdministrativoPendenciaBO processoAdministrativoPendenciaBO;
    @EJB
    IEtapaBO etapaBO;
    @EJB
    IOficioPendenciaBO oficioPendenciaBO;
    @EJB
    //IBaseBO<AnaliseTecnicaCAR> analiseTecnicaCARBO;
    IAnaliseTecnicaCarBO analiseTecnicaCARBO;
    @EJB
    IBaseBO<PendenciaAnaliseTecnica> pendenciaAnaliseTecnicaBO;
    @EJB
    ICarBO carBO;
    @EJB
    IBaseBO<ProcessoAdministrativoDocumento> processoAdministrativoDocumentoBO;
    @EJB
    ITipoProcessoAdministrativoBO tipoProcessoAdministrativoBO;

    @EJB
    CarDAO carDAO;

    @EJB
    ICentroInformacaoBO centroInformacaoBO;

    @EJB
    TransacaoMovimentacaoCompensacaoBO transacaoMovimentacaoCompensacaoBO;

    @EJB
    SolicitacaoCancelamentoTcraeBO solicitacaoCancelamentoTcraeBO;

    @EJB
    private IPendenciaCarBO pendenciaCarBO;

    @Inject
    private MovimentacaoCompensacaoBO movimentacaoCompensacaoBO;

    @Inject
    EmailCarUtil emailCarUtil;

    @EJB
    ITcraeCarBO tcraeCarBO;

    @EJB
    private ITransferenciaCotasBO transferenciaCotasBO;

    @Inject
    private CarRepository carRepository;

    @Inject
    @Named(value = "contaCorrenteTCRAEBO")
    ContaCorrenteTCRAEBO contaCorrenteTCRAEBO;

    @Inject
    ContaCorrenteCompensacaoRepository contaCorrenteCompensacaoRepository;

    @Inject
    private CarServiceClientImp carServiceClientImp;

    private static final String PMCG = "PREFEITURA DE CAMPO GRANDE";

    @Override
    public List<CAR> findMinhaPauta(Pessoa tecnico, QuerySorting sorting, QueryPaging paging) throws SGIException {
        Map<String, Object> filters = filterMinhaPauta(tecnico);

        return dao.findAllByFilter(CAR.class, filters, new DefaultSorting(), paging);
    }

    private Map<String, Object> filterMinhaPauta(Pessoa tecnico) {
        Map<String, Object> filters = new HashMap<String, Object>();

		filters.put("tramitacaoAtual.tecnico", tecnico);
		filters.put("tramitacaoAtual.processoAdministrativo.ativo", Boolean.TRUE);
		EnumSet<SituacaoCar> situacoes = EnumSet.allOf(SituacaoCar.class);
		situacoes.remove(SituacaoCar.PENDENTE);
		situacoes.remove(SituacaoCar.CANCELADO);
		situacoes.remove(SituacaoCar.IRREGULAR);
		situacoes.remove(SituacaoCar.INCOMPLETO);
		situacoes.remove(SituacaoCar.RETIFICADO);
		situacoes.remove(SituacaoCar.EM_RETIFICACAO);
		situacoes.remove(SituacaoCar.SUSPENSO);
		situacoes.remove(SituacaoCar.EM_PROCESSAMENTO);

        filters.put("situacaoCar", situacoes);

        return filters;
    }

    @Override
    public List<AnaliseTecnicaCAR> getListAnaliseTecnicaCARByCAR(CAR model) {
        Map<String, Object> filters = new HashMap<String, Object>();
        filters.put("cAR", model);
        return dao.findAllByFilter(AnaliseTecnicaCAR.class, filters, new DefaultSorting(), new DefaultPaging());
    }

    @Override
    public List<CAR> findPautaGeral(Pessoa tecnico, CentroInformacao centroInformacao, QuerySorting sorting, QueryPaging paging) throws SGIException {

        List<CAR> listCars = new ArrayList<CAR>();

        List<CentroInformacao> centroInformacaos = centroInformacaoBO.getCentrosInformacaoByGruposDoTecnico(tecnico);
        if (!centroInformacaos.isEmpty()) {
            centroInformacaos.remove(centroInformacao);
        }
        centroInformacaos.add(centroInformacao);
        for (CentroInformacao ct : centroInformacaos) {
            listCars.addAll(dao.findAllByFilter(CAR.class, filterPautaGeral(ct), sorting, paging));
        }
        return listCars;
    }

    private Map<String, Object> filterPautaGeral(CentroInformacao centroInformacao) {
        Map<String, Object> filters = new HashMap<String, Object>();
        filters.put("tramitacaoAtual.processoAdministrativo.ativo", Boolean.TRUE);
        filters.put("tramitacaoAtual.centroInformacao", centroInformacao);
        filters.put("tramitacaoAtual.tecnico", null);
        filters.put("situacaoCar", SituacaoCar.INSCRITO);
        return filters;
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<CAR> findPreProcesso(Pessoa tecnico, QuerySorting sorting, QueryPaging paging) throws SGIException {

        List<CAR> list = null;

        try {

            StringBuilder hql = new StringBuilder("SELECT c FROM CAR c ");

            createBaseQueryPreProcesso((PessoaFisica) tecnico, hql, Boolean.TRUE);

            Query q = executeQueryPreProcesso(paging, hql);

            list = (List<CAR>) q.getResultList();

        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
        return list;
    }

    private Query executeQueryPreProcesso(QueryPaging paging, StringBuilder hql) {

        Query q = dao.getEntityManager().createQuery(hql.toString());
        q.setParameter("situacaoCar", SituacaoCar.INSCRITO);
        q.setParameter("situacaoProcesso", SituacaoProcesso.PRE_PROCESSO);
        q.setParameter("situacaoPendencia", SituacaoPendencia.ABERTA);
        q.setParameter("tipoAlternativaCompensacaoCar", TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE);

        if (paging != null) {
            q.setFirstResult(paging.getFirstResult());
            q.setMaxResults(paging.getMaxResults());
        }
        return q;
    }

    private void createBaseQueryPreProcesso(Pessoa tecnico, StringBuilder hql, Boolean orderBy) {
        PessoaFisica tecnicoVisulizarUC = (PessoaFisica) tecnico;

        hql.append("WHERE c.situacaoCar = :situacaoCar AND c.ativo = true ");
        hql.append("AND c.situacaoProcesso = :situacaoProcesso ");
        hql.append("AND NOT EXISTS(SELECT pap FROM ProcessoAdministrativoPendencia pap WHERE pap.processoAdministrativo = c AND pap.situacao = :situacaoPendencia) ");
        hql.append("AND NOT EXISTS(SELECT ac FROM AlternativaCompensacaoCar ac WHERE ac.car = c ");
        hql.append("AND ac.tipoAlternativaCompensacaoCar = :tipoAlternativaCompensacaoCar) ");

        if (PMCG.equals(tecnicoVisulizarUC.getPropriedadesTecnico().getCentroInformacao().getNome())) {
            hql.append("And EXISTS (Select iuc from ImovelUnidadeConservacao iuc WHERE iuc.imovel = c.imovel " +
                    " AND EXISTS (SELECT uc FROM UnidadeConservacao uc WHERE iuc.unidadeConservacao = uc AND uc.nome in ('área de Proteção Ambiental Municipal da Bacia do Córrego Ceroula'," +
                    " 'área de Proteção Ambiental Municipal dos Mananciais do Córrego Guariroba'," +
                    " 'área de Proteção Ambiental Municipal dos Mananciais do Córrego Lajeado') )) ");
        }

        if (orderBy) {
            hql.append("ORDER BY c.id");
        }
    }

    @Override
    public Long getRowCountMinhaPauta(Pessoa tecnico) throws SGIException {
        Map<String, Object> filters = filterMinhaPauta(tecnico);

        return dao.countAllByFilter(CAR.class, filters);
    }

    @Override
    public Long getRowCountPautaGeral(Pessoa tecnico, CentroInformacao centroInformacao) throws SGIException {

        List<CentroInformacao> centroInformacaos = centroInformacaoBO.getCentrosInformacaoByGruposDoTecnico(tecnico);
        long count = 0;
        if (!centroInformacaos.isEmpty()) {
            centroInformacaos.remove(centroInformacao);
        }

        centroInformacaos.add(centroInformacao);
        for (CentroInformacao ct : centroInformacaos) {
            count += dao.countAllByFilter(CAR.class, filterPautaGeral(ct));
        }

        return count;
    }

    @Override
    public Integer getRowCountPreProcesso(Pessoa tecnico) throws SGIException {

        Long count = 0L;

        try {
            StringBuilder hql = new StringBuilder("SELECT count(c) FROM CAR c ");

            createBaseQueryPreProcesso(tecnico, hql, Boolean.FALSE);

            Query query = executeQueryPreProcesso(null, hql);

            count = (Long) query.getSingleResult();

        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }

        return count.intValue();
    }

    @Override
    public List<PendenciaAnaliseTecnica> getListPendenciaByAnaliseTecnica(AnaliseTecnicaCAR analiseTecnicaCAR) {
        Map<String, Object> filters = new HashMap<String, Object>();

        EnumSet<SituacaoOficioPendencia> situacoes = EnumSet.allOf(SituacaoOficioPendencia.class);

        situacoes.remove(SituacaoOficioPendencia.CANCELADO);
        situacoes.remove(SituacaoOficioPendencia.NAO_ATENDIDO);
        situacoes.remove(SituacaoOficioPendencia.RESOLVIDO);

        filters.put("processoAdministrativoPendencia.oficio.situacao", situacoes);

        filters.put("analiseTecnicaCAR", analiseTecnicaCAR);

        return dao.findAllByFilter(PendenciaAnaliseTecnica.class, filters, new DefaultSorting().asc("processoAdministrativoPendencia.ordem"), new DefaultPaging());
    }

    @Override
    public void validaAssumirCAR(CAR model, PessoaFisica tecnicoLogado) throws SGIException {
        try {
            List<CAR> listMinhaPauta =
                    findMinhaPauta(tecnicoLogado, new DefaultSorting(), new DefaultPaging());

            if (!listMinhaPauta.isEmpty()) {
                throw new Exception("A sua Pauta já possui Processos para análise, "
                        + "eles devem ser analisados para que possa assumir um novo.");
            }

            processoAdministrativoBO.validaAssumir(model, tecnicoLogado);
        } catch (Exception e) {
            throw new SGIInfoException(e.getMessage());
        }
    }

    @Override
    public void assumirCAR(CAR model, PessoaFisica tecnico) throws SGIException {
        try {
            processoAdministrativoBO.assumir(model, tecnico);
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public void validaReterCAR(CAR model, PessoaFisica tecnicoLogado) throws SGIErrorException {
        try {
            processoAdministrativoBO.validaReter(model, tecnicoLogado);
        } catch (Exception e) {
            throw new SGIInfoException(e.getMessage());
        }
    }

    @Override
    public void reterCAR(Tramitacao tramitacaoNova, CAR model, PessoaFisica tecnicoLogado) throws SGIException {
        try {
            processoAdministrativoBO.reter(tramitacaoNova, model, tecnicoLogado);
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public CAR cancelar(CAR model) throws SGIException {
        try {
            model.setSituacaoCar(SituacaoCar.CANCELADO);
            model = (CAR) processoAdministrativoBO.cancelar(model);
            carBO.atualizaAreaImovelByCAR(model);
            return model;
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public void notificaCancelamentoCAR(CAR model) throws FalhaEnvioEmailException {
        try {
            List<Pessoa> pessoas = processoAdministrativoBO.getPessoas(model);
            for (Pessoa pessoa : pessoas) {
                if (pessoa.getEmail() != null) {
                    MailSenderUtil mail = new MailSenderUtil("", "");

                    String messageTemplate = mail.templateFromFile("car/templates/confirmcancelamento.html");

                    Map<String, Object> map = new HashMap<String, Object>();
                    map.put("PESSOA.NOME", pessoa.getNomePessoa());
                    map.put("CAR.NUMERO", model.getNumero().toString());
                    map.put("CAR.CODE", getEncodeB64IdCAR(model));
                    map.put("SERVER.HOST", mail.getHostName());

                    // Prepara o texto e template do e-mail
                    String messageBody = XMail.transformMailTemplate(messageTemplate, map);

                    mail.addEmail(pessoa.getEmail());
                    mail.setSubject("ÓRGÃO AMBIENTAL - CAR");
                    mail.setMessage(messageBody);
                    mail.send();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new FalhaEnvioEmailException("Ocorreu uma Não foi possível enviar o email para os participes do processo."
                    + " Verifique se os participes do processos estão com seus emails atualizados.");
        }
    }

    private Object getEncodeB64IdCAR(CAR model) {
        Integer id = model.getId() + ((1024 * 11) * 3);
        return Base64.encodeBytes(id.toString().getBytes());
    }

    @Override
    public void validaTramitarCAR(CAR model, PessoaFisica tecnicoLogado) throws SGIErrorException {
        try {
            processoAdministrativoBO.validaTramitar(model, tecnicoLogado);
        } catch (Exception e) {
            throw new SGIInfoException(e.getMessage());
        }
    }

    @Override
    public void tramitarCAR(Tramitacao tramitacaoNova, CAR model) throws SGIException {
        try {
            processoAdministrativoBO.tramitar(tramitacaoNova, model);
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public void validaFormarCAR(CAR model) throws SGIException {
        try {
            List<ProcessoAdministrativoPendencia> pendencias =
                    processoAdministrativoPendenciaBO.findAllByProcessoAdministrativoAndSituacao(model, SituacaoPendencia.ABERTA);

            if (model.getSituacaoCar().equals(SituacaoCar.INSCRITO)
                    && model.getSituacaoProcesso().equals(SituacaoProcesso.PRE_PROCESSO)
                    && model.getAtivo() && pendencias.isEmpty()) {
                return;
            } else {
                throw new SGIWarnException("Só é permitido formar CARs com a situação Ativo, Inscrito para análise e sem nenhuma pendência aberta.");
            }
        } catch (Exception e) {
            throw new SGIWarnException(e.getMessage());
        }
    }

    @Override
    public void formarCAR(CAR model, CentroInformacao setor, PessoaFisica tecnicoLogado, Etapa etapa, List<ProcessoAdministrativoDocumento> documentosAnexo,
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
    public void recusarFormarCAR(CAR model, String motivoRecusa, PessoaFisica tecnicoLogado) throws SGIException {
        try {
            model.setSituacaoCar(SituacaoCar.PENDENTE);
            processoAdministrativoBO.recusarFormar(model, motivoRecusa, tecnicoLogado);
        } catch (Exception e) {
            throw new SGIErrorException("Não foi possível formar o processo. Favor contatar o administrador do sistema.");
        }
    }

    @Override
    public List<AnaliseTecnicaCAR> findAnalisesTecnicaByCARAndEtapas(CAR model, EnumSet<EtapaAnaliseTecnicaCAR> etapas)
            throws SGIException {
        try {
            return dao.<AnaliseTecnicaCAR>runNamedQuery("AnaliseTecnicaCAR.findAllByCARAndEtapas")
                    .setParam("cAR", model)
                    .setParam("etapas", etapas).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public boolean existePendenciaNaEtapa(AnaliseTecnicaCAR analiseTecnicaCAR)
            throws SGIException {
        try {
            List<PendenciaAnaliseTecnica> listPendenciasAnaliseTecnica = findPendenciasAnaliseTecnica(analiseTecnicaCAR);
            if (!listPendenciasAnaliseTecnica.isEmpty()) {
                for (PendenciaAnaliseTecnica pat : listPendenciasAnaliseTecnica) {
                    if (pat.getProcessoAdministrativoPendencia().getOficio() != null) {
                        SituacaoOficioPendencia situacao = pat.getProcessoAdministrativoPendencia().getOficio().getSituacao();
                        if (EnumSet.of(SituacaoOficioPendencia.ABERTO, SituacaoOficioPendencia.ENVIADO, SituacaoOficioPendencia.RESPONDIDO).contains(situacao)) {
                            return true;
                        }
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
    public boolean validaPendenciasNaConclusao(AnaliseTecnicaCAR analiseTecnicaCAR) {
        try {

            if (existePendenciaNaEtapa(analiseTecnicaCAR)) {
                return true;
            }

            List<ProcessoAdministrativoPendencia> pendencias = analiseTecnicaCAR.getCAR().getProcessoAdministrativoPendencias();
            if (pendencias != null && !pendencias.isEmpty()) {
                for (ProcessoAdministrativoPendencia pap : pendencias) {
                    if (pap.getOficio() != null) {
                        SituacaoOficioPendencia situacao = pap.getOficio().getSituacao();
                        if (!EnumSet.of(SituacaoOficioPendencia.RESOLVIDO,
                                SituacaoOficioPendencia.NAO_ATENDIDO,
                                SituacaoOficioPendencia.CANCELADO
                        ).contains(situacao)) {
                            return true;
                        }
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
    public AnaliseTecnicaCAR criarAnaliseTecnicaSeNaoExistir(CAR model, EtapaAnaliseTecnicaCAR etapaAtualAnalise, Integer indice) {
        try {
            AnaliseTecnicaCAR analiseTecnicaCAR = new AnaliseTecnicaCAR();

            List<AnaliseTecnicaCAR> listAnaliseTecnicaCARs = findAnalisesTecnicaByCARAndEtapas(model, EnumSet.of(EtapaAnaliseTecnicaCAR.findById(indice)));
            if (listAnaliseTecnicaCARs != null && !listAnaliseTecnicaCARs.isEmpty()) {
                analiseTecnicaCAR = listAnaliseTecnicaCARs.get(0);
            } else if (analiseTecnicaCAR == null || !analiseTecnicaCAR.isPersistent()) {
                analiseTecnicaCAR = new AnaliseTecnicaCAR();
                analiseTecnicaCAR.setCAR(model);
                analiseTecnicaCAR.setEtapa(etapaAtualAnalise);
                analiseTecnicaCAR.setConcluida(false);
            }
            return analiseTecnicaCAR;
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException("Ocorreu um erro durante ao criar uma etapa.");
        }
    }


    @Override
    public List<Fluxo> findFluxos() throws SGIException {
        Map<String, Object> filters = new HashMap<String, Object>();
        filters.put("categoria", CategoriaProcessoAdministrativo.CAR);

        List<TipoProcessoAdministrativo> listTipoProcessoAdministrativo =
                dao.findAllByFilter(TipoProcessoAdministrativo.class, filters, new DefaultSorting(), new DefaultPaging());
        List<Fluxo> listFluxos = new ArrayList<Fluxo>();

        for (TipoProcessoAdministrativo tpa : listTipoProcessoAdministrativo) {
            if (tpa.getFluxo() != null) {
                listFluxos.add(tpa.getFluxo());
            }
        }

        return listFluxos;
    }

    @Override
    public List<CAR> findFiltered(Class<CAR> clazz, Map<String, Object> filters, QuerySorting sorting, QueryPaging paging) throws ClassNotFoundException {
        try {
            String sql = "SELECT obj FROM CAR obj WHERE 1 = 1";

            /**
             *  Itera o HashMap para a criação do sql com as cláusulas de filtro.
             */

            sql += getSqlFiltered(filters);

            if (!sorting.isEmpty()) {
                sql += " Order By obj.tipoRetificacao DESC, ";
                sql += sorting.orderBy("obj");
            }

            TypedQuery<CAR> query = dao.createQuery(sql, CAR.class, paging);

            setParameterFiltered(filters, query);

            return query.getResultList();
        } catch (SGIException e) {
            logger.error(e);
        }
        return null;
    }


    @Override
    public Long getRowCountFiltered(Map<String, Object> filters,
                                    Class<CAR> clazz) throws ClassNotFoundException {

        try {
            String sql = "SELECT count(obj) FROM CAR obj WHERE 1 = 1";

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

                String attName = filter.getKey();
                String paramName = ":" + attName.replace(".", "");
                Object value = filter.getValue();


                if (attName.equals("numero") || attName.equals("imovel.nome")) {
                    sql += " AND obj." + attName + " LIKE " + paramName;
                } else if (attName.equals("situacaoCar") || attName.equals("tramitacaoAtual.etapa") || attName.equals("imovel.municipio")) {
                    sql += " AND obj." + attName + " IN " + paramName;
                } else if (attName.equals("allSituacaoCar")) {
                    sql += " AND obj.situacaoCar IN " + paramName;
                } else if (attName.equals("dataInicio")) {
                    sql += " AND obj." + attName + " >= " + paramName;
                } else if (attName.equals("dataFim")) {
                    sql += " AND obj.dataInicio <= " + paramName;
                } else if (attName.equals("relacaoPosse.tipo")) {
                    sql += " AND EXISTS (SELECT dpi FROM DocumentoPropriedadeImovel dpi WHERE dpi.cAR = obj AND dpi." + attName + " = " + paramName + ")";
                } else if (attName.equals("codigoImovelComMascara")) {
                    sql += " AND EXISTS (SELECT rc FROM RetornoSicar rc WHERE rc.cAR = obj AND rc." + attName + "  = " + paramName + " )";
                } else if (attName.equals("pessoa.numeroIdentificacao")) {
                    sql += " AND EXISTS (SELECT pap FROM ProcessoAdministrativoParticipe pap WHERE pap.processoAdministrativo = obj AND pap." + attName + " = " + paramName + ")";
                } else if (attName.equals("pessoa.nomePessoa")) {
                    sql += " AND EXISTS (SELECT pap FROM ProcessoAdministrativoParticipe pap WHERE pap.processoAdministrativo = obj AND pap." + attName + " LIKE " + paramName + ")";
                } else if (attName.equals("papel")) {
                    sql += " AND EXISTS (SELECT pap FROM ProcessoAdministrativoParticipe pap WHERE pap.processoAdministrativo = obj AND pap." + attName + " = " + paramName + ")";
                } else if (attName.equals("possuiReservaLegal")) {
                    sql += " AND " + (Boolean.parseBoolean(value.toString()) ? StringUtils.EMPTY : "NOT") + " EXISTS (SELECT a FROM AreaImovel a WHERE a.cAR = obj AND a.classe = " + paramName + ")";

                } else if (attName.equals("imovel.nomeAssentamento")) {
                    sql += " AND obj." + attName + " LIKE " + paramName;
                } else if (attName.equals("comAreaTCRAE")) {
                    sql += " AND " + (Boolean.parseBoolean(value.toString()) ? StringUtils.EMPTY : "NOT") + " EXISTS (SELECT ccc FROM ContaCorrenteCompensacao ccc WHERE ccc.car = obj and " +
                            "	ccc.tipoAlternativaCompensacaoCar = :comAreaTCRAE)";

                } else if (attName.equals("comTransacaoTCRAE")) {
                    sql += " AND ( " + (Boolean.parseBoolean(value.toString()) ? StringUtils.EMPTY : "NOT") + " EXISTS (SELECT mov.id FROM MovimentacaoCompensacao mov " +
                            "WHERE mov.carOrigem.id = obj.id and mov.tipoAlternativaCompensacaoCar = :comTransacaoTCRAE)";

                    sql += (Boolean.parseBoolean(value.toString()) ? " OR " : " AND ") +

                            (Boolean.parseBoolean(value.toString()) ? StringUtils.EMPTY : "NOT") + " EXISTS (SELECT mov.id FROM MovimentacaoCompensacao mov " +
                            "WHERE mov.carDestino.id = obj.id and mov.tipoAlternativaCompensacaoCar = :comTransacaoTCRAE)";
                    sql += ")";
                } else {
                    sql += " AND obj." + attName + " = " + paramName;
                }
            }
        }
        return sql;
    }

    @SuppressWarnings("unchecked")
    private void setParameterFiltered(Map<String, Object> filters, Query query) {

        for (Map.Entry<String, Object> filter : filters.entrySet()) {
            if (filter.getValue() != null && filter.getValue() != "") {

                String attName = filter.getKey();
                String paramName = attName.replace(".", "");
                Object value = filter.getValue();


                if (attName.equals("numero") || attName.equals("imovel.nome")) {
                    query.setParameter(paramName, "%" + value + "%");
                } else if (attName.equals("tramitacaoAtual.etapa")) {
                    List<Integer> ids = (List<Integer>) CollectionUtils.collect(
                            (List<Etapa>) value, new BeanToPropertyValueTransformer("id"));

                    query.setParameter(paramName, ids);
                } else if (attName.equals("imovel.municipio")) {
                    List<Integer> ids = (List<Integer>) CollectionUtils.collect(
                            (List<Municipio>) value, new BeanToPropertyValueTransformer("id"));

                    query.setParameter(paramName, ids);
                } else if (attName.equals("pessoa.nomePessoa")) {
                    query.setParameter(paramName, "%" + value + "%");
                } else if (attName.equals("possuiReservaLegal")) {
                    query.setParameter(paramName, ClasseAreaImovel.RESERVA_LEGAL_AVERBADA);
                } else if (attName.equals("imovel.loteReformaAgraria")
                        || attName.equals("possuiTituloCotaReservaLegal")
                        || attName.equals("possuiMultasEmAberto")
                        || attName.equals("existeTermoAjusteConduta")
                        || attName.equals("aderirPrograma")
                        || attName.equals("ativo")) {
                    query.setParameter(paramName, Boolean.parseBoolean(value.toString()));
                } else if (attName.equals("imovel.nomeAssentamento")) {
                    query.setParameter(paramName, "%" + value + "%");
                } else if (attName.equals("comAreaTCRAE")) {
                    query.setParameter("comAreaTCRAE", TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE);
                } else if (attName.equals("comTransacaoTCRAE")) {
                    query.setParameter("comTransacaoTCRAE", TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE);
                } else if (attName.equals("codigoImovelComMascara")) {
                    String codigoFormatado = formatCodigoReciboImovelSIcar(value.toString());
                    query.setParameter(paramName, codigoFormatado);

                } else {
                    query.setParameter(paramName, value);
                }
            }
        }
    }

    private String formatCodigoReciboImovelSIcar(String codigoSicar) {
        if (codigoSicar.length() == 50) {
            return codigoSicar;
        } else {
            String codigoSicarSemFormatacao = replaceMaskCodigoSicar(codigoSicar);
            String codigoSicarComMascara = null;
            Pattern pattern = Pattern.compile("(\\w{2})(\\w{7})(\\w{4})(\\w{4})(\\w{4})(\\w{4})(\\w{4})(\\w{4})(\\w{4})(\\w{4})");
            Matcher matcher = pattern.matcher(codigoSicarSemFormatacao);
            if (matcher.matches()) {
                codigoSicarComMascara = matcher.replaceAll("$1-$2-$3.$4.$5.$6.$7.$8.$9.$10");
            }
            return codigoSicarComMascara;
        }
    }

    private String replaceMaskCodigoSicar(String codigoSicar) {
        return codigoSicar.replace("-", "").replace(".", "");
    }

    public List<PendenciaAnaliseTecnica> findPendenciasAnaliseTecnica(AnaliseTecnicaCAR analiseTecnicaCAR) throws SGIException {
        Map<String, Object> filters = new HashMap<String, Object>();
        filters.put("analiseTecnicaCAR", analiseTecnicaCAR);

        return dao.findAllByFilter(PendenciaAnaliseTecnica.class, filters, new DefaultSorting(), new DefaultPaging());
    }

    @Override
    public void enviaEmailParticipesCAR(List<ProcessoAdministrativoParticipe> participes, CAR model, String path) throws FalhaEnvioEmailException {
        try {
            for (ProcessoAdministrativoParticipe participe : participes) {
                enviaEmailCAR(participe.getPessoa(), model, path);
            }
        } catch (Exception e) {
            throw new FalhaEnvioEmailException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contatar o administrador do sistema.");
        }
    }

    private void enviaEmailCAR(Pessoa pessoa, CAR model, String path) throws FalhaEnvioEmailException {
        try {
            MailSenderUtil mail = new MailSenderUtil("", "");

            String messageTemplate = mail.templateFromFile(path);

            Map<String, Object> map = new HashMap<String, Object>();
            map.put("PESSOA.NOME", pessoa.getNomePessoa());
            map.put("IMOVEL.NOME", model.getImovel().getNome());
            map.put("CAR.NUMERO", model.getNumero().toString());
            map.put("PESSOA.EMAIL", pessoa.getEmail());
            map.put("SERVER.HOST", mail.getHostName());

            // Prepara o texto e template do e-mail
            String messageBody = XMail.transformMailTemplate(messageTemplate, map);

            mail.addEmail(pessoa.getEmail());
            mail.setSubject("ÓRGÃO AMBIENTAL - CAR");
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
    public List<CAR> findAllPendenteAR(int startingAt, int maxPerPage) throws SGIException {
        try {

            List<CAR> listCAR = dao.<CAR>runNamedQuery("CAR.findAllPendenteAR")
                    .setParam("situacaoCar", SituacaoCar.PENDENTE)
                    .setParam("situacaoOficio", SituacaoOficioPendencia.ENVIADO)
                    .getResultList();

            List<CAR> listCARPendenteAR = getlistCARPendenteAR(listCAR);
            if (listCARPendenteAR != null && listCARPendenteAR.size() > maxPerPage) {
                return listCARPendenteAR.subList(startingAt, Math.min(listCARPendenteAR.size(), (maxPerPage + startingAt)));
            }
            return listCARPendenteAR;
        } catch (SGIException e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public List<CAR> findAllDocumentacaoTCRAE(final int startingAt, final int maxPerPage) throws SGIException {
        try {
            QueryPaging queryPaging = new QueryPaging() {
                @Override
                public Integer getFirstResult() {
                    return startingAt;
                }

                @Override
                public void setFirstResult(Integer firstResult) {

                }

                @Override
                public Integer getMaxResults() {
                    return maxPerPage;
                }

                @Override
                public void setMaxResults(Integer maxResults) {

                }
            };

            return findFilteredPautaDocumentacaoTCRAE(null, null, null, queryPaging);


        } catch (SGIException e) {
            throw new SGIException(e.getMessage(), Level.ERROR);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Integer countAllDocumentacaoTCRAE() throws SGIException {
        try {
            String sql = "SELECT COUNT(*) " + criaSqlBasePautaDocumentacaoTCRAE();

            return (Integer) dao.getEntityManager().createNativeQuery(sql).getSingleResult();
        } catch (SGIException e) {
            logger.debug(e);
        }
        return null;
    }

    private List<CAR> getlistCARPendenteAR(List<CAR> listCAR) {
        List<CAR> listCARPendenteAR = new ArrayList<CAR>();

        for (CAR car : listCAR) {
            List<OficioPendencia> oficios = oficioPendenciaBO.findAllByProcessoAdministrativo(car);
            for (OficioPendencia oficio : oficios) {
                if (oficio.getDataEnvio() != null && car.getTipoProcesso() != null
                        && car.getTipoProcesso().getPrazoConfirmacaoEmail() != null) {
                    if (DateUtil.compare(DateUtil.add(oficio.getDataEnvio(), car.getTipoProcesso().getPrazoConfirmacaoEmail(), Calendar.DAY_OF_YEAR), new Date()) < 0) {
                        if (!listCARPendenteAR.contains(car)) {
                            listCARPendenteAR.add(car);
                        }
                    }
                }
            }
        }

        List<CAR> carsCancelado = carBO.findAllBySituacao(EnumSet.of(SituacaoCar.CANCELADO));
        for (CAR car : carsCancelado) {
            if (car.getDataCancelamento() != null) {
                if (car.getDataConfirmacaoCancelamento() == null) {
                    Integer prazoConfirmacao = car.getTipoProcesso().getPrazoConfirmacaoEmail();
                    if (DateUtil.compare(DateUtil.add(car.getDataCancelamento(), prazoConfirmacao, Calendar.DAY_OF_MONTH), new Date()) < 0) {
                        listCARPendenteAR.add(car);
                    }
                }
            }
        }

        return listCARPendenteAR;
    }

    @Override
    public OficioPendencia encerrarOficioPendenciaCAR(CAR model, OficioPendencia oficio) throws SGIException {
        try {
            tipoProcessoAdministrativoBO.isValidLimiteOficio(model.getTipoProcesso());
            if (oficioPendenciaBO.findAllByProcessoAdministrativoDiferenteSituacao(model, EnumSet.of(SituacaoOficioPendencia.CANCELADO)).size() >= model.getTipoProcesso().getLimiteOficio()
                    && oficio.getSituacao().equals(SituacaoOficioPendencia.NAO_ATENDIDO)) {

                model.setJustificativaCancelamento("Cancelamento do CAR realizado automaticamente pelo sistema devido ao Não cumprimento do último Ofício de pendência, limite definido em resolução específica.");

                model = cancelar(model);

                oficio.setProcessoAdministrativo(model);

            }
            oficio = oficioPendenciaBO.save(oficio);

            return oficio;
        } catch (RollbackException e) {
            logger.error("Ocorreu um erro na camada de banco de dados e um rollback foi executado.", e);
            throw new SGIException("Ocorreu um erro inesperado e sua solicitação Não pode ser concluída.", SGIException.Level.ERROR);
        } catch (PersistenceException e) {
            logger.error("Ocorreu um erro na camada de banco de dados e um rollback foi executado.", e);
            throw new SGIException("Ocorreu um erro inesperado e sua solicitação Não pode ser concluída.", SGIException.Level.ERROR);
        }
    }

    @Override
    public OficioPendencia receberAR(OficioPendencia oficio, PessoaFisica tecnico) throws SGIException {
        try {

            CAR car = (CAR) oficio.getProcessoAdministrativo();
            oficio.setDataRecebimento(oficio.getDataRecebimentoAR());
            oficio.setProcessoAdministrativo(super.save(car));
            oficio = processoAdministrativoBO.receberAR(oficio, tecnico);
            return oficio;
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public void concluirAnaliseTecnicaCAR(CAR model, Tramitacao tramitacao, Pessoa responsavelAprovacao,
                                          AnaliseTecnicaCAR analiseTecnicaCAR, boolean concluiEtapa)
            throws SGIException, FalhaEnvioEmailException {

        saveAnaliseTecnicaCAR(analiseTecnicaCAR, concluiEtapa, responsavelAprovacao);

        model.setSituacaoCar(SituacaoCar.APROVADO);
        model.setResponsavelAprovacao(responsavelAprovacao);
        model.setDataAprovacao(new Date());
        model = super.save(model);
        tramitarCAR(tramitacao, model);

        mudaSituacaoTcraeCar(model, responsavelAprovacao);
        mudaSituacaoTransacaoMovimentacaoCompensasacaoCar(model);

    }

    private void mudaSituacaoTcraeCar(CAR model, Pessoa responsavelAprovacao) {
        List<TcraeCar> listTcraeCar = carBO.buscaListTcraeCarByCar(model);
        if (listTcraeCar != null && !listTcraeCar.isEmpty()) {
            for (TcraeCar tcraeCar : listTcraeCar) {
                if (SituacaoTcraeCar.PENDENTE.equals(tcraeCar.getSituacaoTcraeCar())) {
                    tcraeCar.setDataHoraAprovacao(new Date());
                    tcraeCar.setResponsavelAprovacao(responsavelAprovacao);
                    if (TipoTemporariedadeTCRAE.TEMPORARIA.equals(tcraeCar.getTemporariedadeTCRAE())) {
                        tcraeCar.setDataVencimento(carBO.calculaDataVencimentoPeloPrazoEmAnos(tcraeCar.getPrazoVigenciaTCRAE(), new Date()));
                    }
                    tcraeCar.setSituacaoTcraeCar(SituacaoTcraeCar.AGUARDANDODOCUMENTACAO);
                    tcraeCarBO.save(tcraeCar);
                }
            }
            verificaSePossuiPendenciaDocumentalTcraeComPrazoDoador(model);
        }
    }

    private void verificaSePossuiPendenciaDocumentalTcraeComPrazoDoador(CAR model) {
        if (model.getProcessoAdministrativoPendencias().isEmpty() ||
                !possuiPendenciaDocumentalTcraeComPrazoAberto(model)) {
            criarPendenciaDocumentalTCRAEDoador(model, RazaoCompensacao.DOACAO);
        }
    }

    private void mudaSituacaoTransacaoMovimentacaoCompensasacaoCar(CAR model) throws FalhaEnvioEmailException {
        List<TransacaoMovimentacaoCompensacao> transacoes = carBO.findTransacaoesMovimentacaoCompensacaoCar(model);
        if (transacoes.size() > 0) {
            aprovaMovimentacoesAguardandoAprovacaoParaAprovado(model);
            verificaSePossuiPendenciaDocumentalTcraeComPrazoBeneficiario(model);
            for (TransacaoMovimentacaoCompensacao transacao : transacoes) {
                if (SituacaoTransacaoMovimentacaoCompensacao.ACEITA.equals(transacao.getSituacaoTransacaoMovimentacaoCompensacao())) {
                    transacao.setSituacaoTransacaoMovimentacaoCompensacao(SituacaoTransacaoMovimentacaoCompensacao.AGUARDANDODOCUMENTACAO);
                    carBO.saveTransacaoMovimentacaoCompensacao(transacao);
                }
            }

        }
    }

    private void verificaSePossuiPendenciaDocumentalTcraeComPrazoBeneficiario(CAR model) {
        if (model.getProcessoAdministrativoPendencias().isEmpty()) {
            criarPendenciaDocumentalTCRAEBeneficiario(model, RazaoCompensacao.PEDIDO);
        } else if (!possuiPendenciaDocumentalTcraeComPrazoAberto(model)) {
            criarPendenciaDocumentalTCRAEBeneficiario(model, RazaoCompensacao.PEDIDO);
        }
    }

    private boolean possuiPendenciaDocumentalTcraeComPrazoAberto(CAR model) {
        for (ProcessoAdministrativoPendencia pendencia : model.getProcessoAdministrativoPendencias()) {
            if (TipoPendenciaProcessoAdministrativo.DOCUMENTAL_TCRAE.equals(pendencia.getTipo())
                    && pendencia.getPrazo() != null
                    && SituacaoPendencia.ABERTA.equals(pendencia.getSituacao())) {
                return true;
            }
        }
        return false;
    }

    private void aprovaMovimentacoesAguardandoAprovacaoParaAprovado(CAR model) {
        movimentacaoCompensacaoBO
                .aprovarMovimentacoesAguardandoAprovacaoByTipoCompensacao(
                        model,
                        EnumSet.of(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE, TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO));
    }

    @Override
    public void saveAnaliseTecnicaCAR(AnaliseTecnicaCAR analiseTecnicaCAR, boolean concluiEtapa, Pessoa pessoaLogada) throws SGIException {
        analiseTecnicaCAR.setConcluida(concluiEtapa);
        analiseTecnicaCAR.setTecnicoConclusao(pessoaLogada);
        analiseTecnicaCAR.setDataConclusao(new Date());
        analiseTecnicaCAR = analiseTecnicaCARBO.saveAndCommit(analiseTecnicaCAR);

        //envia model para registrar blockchain
        /*BlockchainResponseDTO responseDTO = registraBlockchain(analiseTecnicaCAR, true);

        if ((!responseDTO.getHttpPStatus().equals("200")) && (!responseDTO.getHttpPStatus().equals("201"))) {
            throw new SGIException("Erro ao registrar blockchain: " + responseDTO.getMessage(), SGIException.Level.ERROR);
        }*/

    }

    @Override
    public void saveAnaliseTecnicaCAR(AnaliseTecnicaCAR analiseTecnicaCAR, boolean concluiEtapa) throws SGIException {
        analiseTecnicaCAR.setConcluida(concluiEtapa);
        analiseTecnicaCAR.setTecnicoConclusao(null);
        analiseTecnicaCAR.setDataConclusao(null);
        analiseTecnicaCAR = analiseTecnicaCARBO.saveAndCommit(analiseTecnicaCAR);

        //envia model para registrar blockchain
        /*BlockchainResponseDTO responseDTO = registraBlockchain(analiseTecnicaCAR, true);

        if ((!responseDTO.getHttpPStatus().equals("200")) && (!responseDTO.getHttpPStatus().equals("201"))) {
            throw new SGIException("Erro ao registrar blockchain: " + responseDTO.getMessage(), SGIException.Level.ERROR);
        }*/
    }


    public void registraBlockchain(AnaliseTecnicaCAR model, boolean desconectar) {
        try {
            AnaliseTecnicaCARRequestDTO analiseTecnicaCARRequestDTO = new AnaliseTecnicaCARRequestDTO();

            CARRequestDTO carRequestDTO = new CARRequestDTO();
            carRequestDTO = carBO.CAR_Para_CARRequestDTO(model.getCAR());

            analiseTecnicaCARRequestDTO.setId(model.getId());
            analiseTecnicaCARRequestDTO.setCar(carRequestDTO);
            analiseTecnicaCARRequestDTO.setConcluida(model.getConcluida());
            analiseTecnicaCARRequestDTO.setDataConclusao(model.getDataConclusao());
            analiseTecnicaCARRequestDTO.setEtapa(model.getEtapa());


            List<PendenciaAnaliseTecnicaRequestDTO> listPendenciaAnaliseTecnicasRequestDTO = new ArrayList<PendenciaAnaliseTecnicaRequestDTO>();
            for (int k = 0; k < model.getPendenciaAnaliseTecnicas().size(); k++) {
                ProcessoAdministrativoPendenciaRequestDTO processoAdministrativoPendenciaRequestDTO = new ProcessoAdministrativoPendenciaRequestDTO();
                processoAdministrativoPendenciaRequestDTO.setArquivo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getArquivo());
                processoAdministrativoPendenciaRequestDTO.setDataCriacao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getDataCriacao());
                processoAdministrativoPendenciaRequestDTO.setDataFinalizacao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getDataFinalizacao());
                processoAdministrativoPendenciaRequestDTO.setDataRecebimentoAR(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getDataRecebimentoAR());
                processoAdministrativoPendenciaRequestDTO.setDescricao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getDescricao());
                processoAdministrativoPendenciaRequestDTO.setNumeroObjeto(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getNumeroObjeto());
                processoAdministrativoPendenciaRequestDTO.setOrdem(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getOrdem());
                processoAdministrativoPendenciaRequestDTO.setPrazo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getPrazo());
                processoAdministrativoPendenciaRequestDTO.setSituacao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getSituacao());
                processoAdministrativoPendenciaRequestDTO.setTipo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getTipo());
                processoAdministrativoPendenciaRequestDTO.setTitulo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getTitulo());

                OficioPendenciaRequestDTO oficioPendenciaRequestDTO = new OficioPendenciaRequestDTO();
                oficioPendenciaRequestDTO.setArquivoARDigitalizado(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getOficio().getArquivoARDigitalizado());
                oficioPendenciaRequestDTO.setDataCriacao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getOficio().getDataCriacao());
                oficioPendenciaRequestDTO.setDataEncerramento(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getOficio().getDataEncerramento());
                oficioPendenciaRequestDTO.setDataEnvio(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getOficio().getDataEnvio());
                oficioPendenciaRequestDTO.setDataRecebimento(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getOficio().getDataRecebimento());
                oficioPendenciaRequestDTO.setDataRecebimentoAR(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getOficio().getDataRecebimentoAR());
                oficioPendenciaRequestDTO.setDataResposta(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getOficio().getDataResposta());
                oficioPendenciaRequestDTO.setDataVencimento(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getOficio().getDataVencimento());
                oficioPendenciaRequestDTO.setJustificativaDilacao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getOficio().getJustificativaDilacao());
                oficioPendenciaRequestDTO.setNumero(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getOficio().getNumero());
                oficioPendenciaRequestDTO.setNumeroCorreio(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getOficio().getNumeroCorreio());
                oficioPendenciaRequestDTO.setObservacao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getOficio().getObservacao());
                oficioPendenciaRequestDTO.setObservacaoEncerramento(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getOficio().getObservacaoEncerramento());
                oficioPendenciaRequestDTO.setPrazo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getOficio().getPrazo());
                oficioPendenciaRequestDTO.setPrazoProrrogavel(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getOficio().getPrazoProrrogavel());
                oficioPendenciaRequestDTO.setSituacao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getOficio().getSituacao());
                if (model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getOficio().getResponsavelCriacao() != null) {
                    oficioPendenciaRequestDTO.setResponsavelCriacao(carBO.PessoaFisica_Para_PessoaFisicaRequestDTO(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getOficio().getResponsavelCriacao()));
                }
                if (model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getOficio().getResponsavelEnvio() != null) {
                    oficioPendenciaRequestDTO.setResponsavelEnvio(carBO.PessoaFisica_Para_PessoaFisicaRequestDTO(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getOficio().getResponsavelEnvio()));
                }
                if (model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getOficio().getResponsavelRecebimentoAR() != null) {
                    oficioPendenciaRequestDTO.setResponsavelRecebimentoAR(carBO.PessoaFisica_Para_PessoaFisicaRequestDTO(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getOficio().getResponsavelRecebimentoAR()));
                }
                processoAdministrativoPendenciaRequestDTO.setOficio(oficioPendenciaRequestDTO);


                ProcessoAdministrativoRequestDTO processoAdministrativoRequestDTO = new ProcessoAdministrativoRequestDTO();
                processoAdministrativoRequestDTO.setAbertoRetificacao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getAbertoRetificacao());
                processoAdministrativoRequestDTO.setArquivoARDigitalizado(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getArquivoARDigitalizado());
                processoAdministrativoRequestDTO.setAtivo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getAtivo());
                processoAdministrativoRequestDTO.setCategoria(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getCategoria());
                processoAdministrativoRequestDTO.setDataCancelamento(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getDataCancelamento());
                processoAdministrativoRequestDTO.setDataConfirmacaoCancelamento(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getDataConfirmacaoCancelamento());
                processoAdministrativoRequestDTO.setDataCriacao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getDataCriacao());
                processoAdministrativoRequestDTO.setDataFormacao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getDataFormacao());
                processoAdministrativoRequestDTO.setDataInicio(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getDataInicio());
                processoAdministrativoRequestDTO.setDataRecebimentoAR(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getDataRecebimentoAR());
                processoAdministrativoRequestDTO.setDataRetificacao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getDataRetificacao());
                processoAdministrativoRequestDTO.setEmRetificacao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().isEmRetificacao());
                processoAdministrativoRequestDTO.setJustificativaCancelamento(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getJustificativaCancelamento());
                processoAdministrativoRequestDTO.setNumero(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getNumero());
                processoAdministrativoRequestDTO.setNumeroCorreio(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getNumeroCorreio());
                processoAdministrativoRequestDTO.setNumeroSPI(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getNumeroSPI());

                List<ParecerProcessoAdministrativoRequestDTO> listParecerProcessoAdministrativoRequestDTO = new ArrayList<ParecerProcessoAdministrativoRequestDTO>();

                for (int i = 0; i < model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().size(); i++) {

                    ParecerProcessoAdministrativoRequestDTO parecerProcessoAdministrativoRequestDTO = new ParecerProcessoAdministrativoRequestDTO();
                    parecerProcessoAdministrativoRequestDTO.setArquivo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getArquivo());
                    parecerProcessoAdministrativoRequestDTO.setAtivo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getAtivo());
                    parecerProcessoAdministrativoRequestDTO.setData(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getData());
                    parecerProcessoAdministrativoRequestDTO.setObservacao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getObservacao());

                    PessoaRequestDTO pessoa = new PessoaRequestDTO();
                    pessoa.setCaixaPostal(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getCaixaPostal());
                    pessoa.setCep(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getCep());
                    pessoa.setCidade(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getCidade());
                    pessoa.setComplemento(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getComplemento());
                    pessoa.setDataCadastro(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getDataCadastro());
                    pessoa.setDataRegimeEspecial(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getDataRegimeEspecial());
                    pessoa.setEmail(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getEmail());
                    pessoa.setEmailAlternativo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getEmailAlternativo());
                    pessoa.setEndereco(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getEndereco());
                    pessoa.setEstado(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getEstado());
                    pessoa.setFax(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getFax());
                    pessoa.setFaxAlternativo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getFaxAlternativo());
                    pessoa.setMunicipio(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getMunicipio());
                    pessoa.setNacionalidade(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getNacionalidade());
                    pessoa.setNomePessoa(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getNomePessoa());
                    pessoa.setNomeRazao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getNomeRazao());
                    pessoa.setNumeroIdentificacao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getNumeroIdentificacao());
                    pessoa.setPais(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getPais());
                    pessoa.setPeriodoPagamentoRegimeEspecial(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getPeriodoPagamentoRegimeEspecial());
                    pessoa.setPeriodoRegimeEspecial(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getPeriodoRegimeEspecial());
                    pessoa.setPermitirVerCarRT(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().isPermitirVerCarRT());
                    pessoa.setPorte(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getPorte());
                    pessoa.setProvincia(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getProvincia());
                    pessoa.setStatus(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getStatus());
                    pessoa.setStatusRegimeEspecial(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getStatusRegimeEspecial());
                    pessoa.setTelefone(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getTelefone());
                    pessoa.setTelefoneAlternativo1(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getTelefoneAlternativo1());
                    pessoa.setTelefoneAlternativo2(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getTelefoneAlternativo2());
                    pessoa.setTipo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getTipo());

                    UsuarioRequestDTO usuarioRequestDTO = new UsuarioRequestDTO();
                    usuarioRequestDTO.setActive(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getUser().getActive());
                    usuarioRequestDTO.setAdministradorAplicativoFiscalizacao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getUser().getAdministradorAplicativoFiscalizacao());
                    usuarioRequestDTO.setAdministrator(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getUser().getAdministrator());
                    usuarioRequestDTO.setBloqueado(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getUser().getBloqueado());
                    usuarioRequestDTO.setChangePassword(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getUser().getChangePassword());
                    usuarioRequestDTO.setDescription(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getUser().getDescription());
                    usuarioRequestDTO.setEmail(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getUser().getEmail());
                    usuarioRequestDTO.setGroup(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getUser().getGroup());
                    usuarioRequestDTO.setLogin(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getUser().getLogin());

                    ModuloRequestDTO moduloRequestDTO = new ModuloRequestDTO();
                    moduloRequestDTO.setActive(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getUser().getModule().getActive());
                    moduloRequestDTO.setCode(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getUser().getModule().getCode());
                    moduloRequestDTO.setDescription(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getUser().getModule().getDescription());
                    moduloRequestDTO.setName(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getUser().getModule().getName());
                    moduloRequestDTO.setSystem(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getUser().getModule().getSystem());
                    usuarioRequestDTO.setModule(moduloRequestDTO);

                    usuarioRequestDTO.setName(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getUser().getName());
                    usuarioRequestDTO.setPassword(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPessoa().getUser().getPassword());
                    pessoa.setUser(usuarioRequestDTO);

                    parecerProcessoAdministrativoRequestDTO.setPessoa(pessoa);
                    parecerProcessoAdministrativoRequestDTO.setPublico(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getPublico());
                    parecerProcessoAdministrativoRequestDTO.setTipo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getTipo());

                    TipoProcessoAdministrativoRequestDTO tipoProcessoAdministrativoRequestDTO = new TipoProcessoAdministrativoRequestDTO();
                    tipoProcessoAdministrativoRequestDTO.setAtivo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().isAtivo());
                    tipoProcessoAdministrativoRequestDTO.setCategoria(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getCategoria());

                    CentroInformacaoRequestDTO centroInformacaoInicial = new CentroInformacaoRequestDTO();
                    centroInformacaoInicial.setSigla(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getCentroInformacaoInicial().getSigla());
                    centroInformacaoInicial.setNome(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getCentroInformacaoInicial().getNome());
                    centroInformacaoInicial.setId(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getCentroInformacaoInicial().getId());
                    centroInformacaoInicial.setGerente(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getCentroInformacaoInicial().getGerente());

                    tipoProcessoAdministrativoRequestDTO.setCentroInformacaoInicial(centroInformacaoInicial);

                    tipoProcessoAdministrativoRequestDTO.setDescricao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getDescricao());

                    FluxoRequestDTO fluxoReqDTO = new FluxoRequestDTO();
                    fluxoReqDTO.setAtivo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getAtivo());
                    fluxoReqDTO.setDescricao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getDescricao());

                    List<EtapaRequestDTO> listEtapaRequestDTO = new ArrayList<EtapaRequestDTO>();
                    for (int y = 0; y < model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().size(); y++) {
                        EtapaRequestDTO item = new EtapaRequestDTO();
                        item.setAtivo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getAtivo());
                        item.setDescricao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getDescricao());
                        item.setNome(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getNome());
                        item.setPosx(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getPosx());
                        item.setPosy(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getPosy());
                        item.setPrazo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getPrazo());
                        item.setPublico(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getPublico());
                        item.setTipo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getTipo());
                        item.setTipoEncaminhamento(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getTipoEncaminhamento());
                        item.setValorParametro(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getValorParametro());
                        item.setVersao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getVersao());

                        listEtapaRequestDTO.add(y, item);
                    }

                    fluxoReqDTO.setEtapas(listEtapaRequestDTO);

                    fluxoReqDTO.setIcone(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getIcone());
                    fluxoReqDTO.setNome(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getNome());

                    TipoProcessoRequestDTO tipoProcessoRequestDTO = new TipoProcessoRequestDTO();
                    tipoProcessoRequestDTO.setCategoria(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getCategoria());
                    tipoProcessoRequestDTO.setCobranca(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getCobranca());
                    tipoProcessoRequestDTO.setDependencia(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getDependencia());
                    tipoProcessoRequestDTO.setDescricao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getDescricao());
                    tipoProcessoRequestDTO.setEmissaoLicenca(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getEmissaoLicenca());
                    tipoProcessoRequestDTO.setNome(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getNome());
                    tipoProcessoRequestDTO.setPrazoCertificado(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getPrazoCertificado());
                    tipoProcessoRequestDTO.setPrazoFormacao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getPrazoFormacao());
                    tipoProcessoRequestDTO.setPrazoFormacaoFinalizacao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getPrazoFormacaoFinalizacao());
                    tipoProcessoRequestDTO.setSigla(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getSigla());
                    fluxoReqDTO.setTipoProcesso(tipoProcessoRequestDTO);

                    fluxoReqDTO.setValido(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getFluxo().getValido());
                    tipoProcessoAdministrativoRequestDTO.setFluxo(fluxoReqDTO);


                    tipoProcessoAdministrativoRequestDTO.setLimiteOficio(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getLimiteOficio());
                    tipoProcessoAdministrativoRequestDTO.setNome(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getNome());
                    tipoProcessoAdministrativoRequestDTO.setPrazo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getPrazo());
                    tipoProcessoAdministrativoRequestDTO.setPrazoConfirmacaoEmail(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getPrazoConfirmacaoEmail());
                    tipoProcessoAdministrativoRequestDTO.setSigla(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(i).getProcessoAdministrativo().getTipoProcesso().getSigla());


                    List<TipoProcessoAdministrativoDocumentoRequestDTO> listTipoProcessoAdminDoc = new ArrayList<TipoProcessoAdministrativoDocumentoRequestDTO>();

                    for (int x = 0; x < model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().size(); x++) {

                        TipoProcessoAdministrativoDocumentoRequestDTO item = new TipoProcessoAdministrativoDocumentoRequestDTO();

                        DocumentoRequestDTO documentoRequestDTO = new DocumentoRequestDTO();
                        documentoRequestDTO.setNome(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getDocumento().getNome());
                        documentoRequestDTO.setDescricao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getDocumento().getDescricao());

                        item.setDocumento(documentoRequestDTO);
                        item.setId(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getId());
                        item.setObrigatorio(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getObrigatorio());

                        TipoProcessoAdministrativoRequestDTO tipoProcessoAdminRequestDTO = new TipoProcessoAdministrativoRequestDTO();
                        tipoProcessoAdminRequestDTO.setSigla(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getSigla());
                        tipoProcessoAdminRequestDTO.setPrazoConfirmacaoEmail(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getPrazoConfirmacaoEmail());
                        tipoProcessoAdminRequestDTO.setPrazo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getPrazo());
                        tipoProcessoAdminRequestDTO.setNome(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getNome());
                        tipoProcessoAdminRequestDTO.setLimiteOficio(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getLimiteOficio());


                        FluxoRequestDTO fluxoRequestDTO = new FluxoRequestDTO();
                        fluxoRequestDTO.setAtivo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getAtivo());
                        fluxoRequestDTO.setDescricao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getDescricao());

                        List<EtapaRequestDTO> listEtapaReqDTO = new ArrayList<EtapaRequestDTO>();
                        for (int y = 0; y < model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getEtapas().size(); y++) {
                            EtapaRequestDTO etapaReq = new EtapaRequestDTO();
                            etapaReq.setAtivo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getAtivo());
                            etapaReq.setDescricao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getDescricao());
                            etapaReq.setNome(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getNome());
                            etapaReq.setPosx(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getPosx());
                            etapaReq.setPosy(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getPosy());
                            etapaReq.setPrazo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getPrazo());
                            etapaReq.setPublico(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getPublico());
                            etapaReq.setTipo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getTipo());
                            etapaReq.setTipoEncaminhamento(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getTipoEncaminhamento());
                            etapaReq.setValorParametro(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getValorParametro());
                            etapaReq.setVersao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getVersao());

                            listEtapaReqDTO.add(y, etapaReq);
                        }

                        fluxoRequestDTO.setEtapas(listEtapaReqDTO);

                        fluxoRequestDTO.setIcone(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getIcone());
                        fluxoRequestDTO.setNome(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getNome());

                        TipoProcessoRequestDTO tipoProcessoRequest = new TipoProcessoRequestDTO();
                        tipoProcessoRequest.setCategoria(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getCategoria());
                        tipoProcessoRequest.setCobranca(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getCobranca());
                        tipoProcessoRequest.setDependencia(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getDependencia());
                        tipoProcessoRequest.setDescricao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getDescricao());
                        tipoProcessoRequest.setEmissaoLicenca(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getEmissaoLicenca());
                        tipoProcessoRequest.setNome(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getNome());
                        tipoProcessoRequest.setPrazoCertificado(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getPrazoCertificado());
                        tipoProcessoRequest.setPrazoFormacao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getPrazoFormacao());
                        tipoProcessoRequest.setPrazoFormacaoFinalizacao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getPrazoFormacaoFinalizacao());
                        tipoProcessoRequest.setSigla(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getSigla());

                        fluxoRequestDTO.setTipoProcesso(tipoProcessoRequest);

                        fluxoRequestDTO.setValido(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getFluxo().getValido());
                        tipoProcessoAdminRequestDTO.setFluxo(fluxoRequestDTO);

                        tipoProcessoAdminRequestDTO.setDescricao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getDescricao());

                        CentroInformacaoRequestDTO centroInformacaoRequestDTO_tipoProcessoAdministrativo = new CentroInformacaoRequestDTO();
                        centroInformacaoRequestDTO_tipoProcessoAdministrativo.setGerente(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getCentroInformacaoInicial().getGerente());
                        centroInformacaoRequestDTO_tipoProcessoAdministrativo.setId(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getCentroInformacaoInicial().getId());
                        centroInformacaoRequestDTO_tipoProcessoAdministrativo.setNome(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getCentroInformacaoInicial().getNome());
                        centroInformacaoRequestDTO_tipoProcessoAdministrativo.setSigla(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getCentroInformacaoInicial().getSigla());

                        tipoProcessoAdminRequestDTO.setCentroInformacaoInicial(centroInformacaoRequestDTO_tipoProcessoAdministrativo);

                        tipoProcessoAdminRequestDTO.setCategoria(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().getCategoria());
                        tipoProcessoAdminRequestDTO.setAtivo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getParecerProcessoAdministrativos().get(x).getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(x).getTipoProcessoAdministrativo().isAtivo());

                        item.setTipoProcessoAdministrativo(tipoProcessoAdminRequestDTO);

                        listTipoProcessoAdminDoc.add(x, item);
                    }

                    tipoProcessoAdministrativoRequestDTO.setTipoProcessoAdministrativoDocumentos(listTipoProcessoAdminDoc);

                    listParecerProcessoAdministrativoRequestDTO.add(i, parecerProcessoAdministrativoRequestDTO);
                }

                processoAdministrativoRequestDTO.setParecerProcessoAdministrativos(listParecerProcessoAdministrativoRequestDTO);


                if (model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao() != null) {
                    PessoaRequestDTO responsavelRetificacao = new PessoaRequestDTO();
                    responsavelRetificacao.setCaixaPostal(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getCaixaPostal());
                    responsavelRetificacao.setCep(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelCancelamento().getCep());
                    responsavelRetificacao.setCidade(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getCidade());
                    responsavelRetificacao.setComplemento(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getComplemento());
                    responsavelRetificacao.setDataCadastro(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getDataCadastro());
                    responsavelRetificacao.setDataRegimeEspecial(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getDataRegimeEspecial());
                    responsavelRetificacao.setEmail(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getEmail());
                    responsavelRetificacao.setEmailAlternativo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getEmailAlternativo());
                    responsavelRetificacao.setEndereco(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getEndereco());
                    responsavelRetificacao.setEstado(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getEstado());
                    responsavelRetificacao.setFax(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getFax());
                    responsavelRetificacao.setFaxAlternativo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getFaxAlternativo());
                    responsavelRetificacao.setMunicipio(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getMunicipio());
                    responsavelRetificacao.setNacionalidade(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getNacionalidade());
                    responsavelRetificacao.setNomePessoa(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getNomePessoa());
                    responsavelRetificacao.setNomeRazao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getNomeRazao());
                    responsavelRetificacao.setNumeroIdentificacao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getNumeroIdentificacao());
                    responsavelRetificacao.setPais(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getPais());
                    responsavelRetificacao.setPeriodoPagamentoRegimeEspecial(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getPeriodoPagamentoRegimeEspecial());
                    responsavelRetificacao.setPeriodoRegimeEspecial(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getPeriodoRegimeEspecial());
                    responsavelRetificacao.setPermitirVerCarRT(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().isPermitirVerCarRT());
                    responsavelRetificacao.setPorte(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getPorte());
                    responsavelRetificacao.setProvincia(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getProvincia());
                    responsavelRetificacao.setStatus(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getStatus());
                    responsavelRetificacao.setStatusRegimeEspecial(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getStatusRegimeEspecial());
                    responsavelRetificacao.setTelefone(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getTelefone());
                    responsavelRetificacao.setTelefoneAlternativo1(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getTelefoneAlternativo1());
                    responsavelRetificacao.setTelefoneAlternativo2(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getTelefoneAlternativo2());
                    responsavelRetificacao.setTipo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getTipo());


                    UsuarioRequestDTO usuarioRequestDTO = new UsuarioRequestDTO();
                    usuarioRequestDTO.setActive(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getUser().getActive());
                    usuarioRequestDTO.setAdministradorAplicativoFiscalizacao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getUser().getAdministradorAplicativoFiscalizacao());
                    usuarioRequestDTO.setAdministrator(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getUser().getAdministrator());
                    usuarioRequestDTO.setBloqueado(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getUser().getBloqueado());
                    usuarioRequestDTO.setChangePassword(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getUser().getChangePassword());
                    usuarioRequestDTO.setDescription(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getUser().getDescription());
                    usuarioRequestDTO.setEmail(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getUser().getEmail());
                    usuarioRequestDTO.setGroup(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getUser().getGroup());
                    usuarioRequestDTO.setLogin(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getUser().getLogin());

                    ModuloRequestDTO moduloRequestDTO = new ModuloRequestDTO();
                    moduloRequestDTO.setActive(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getUser().getModule().getActive());
                    moduloRequestDTO.setCode(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getUser().getModule().getCode());
                    moduloRequestDTO.setDescription(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getUser().getModule().getDescription());
                    moduloRequestDTO.setName(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getUser().getModule().getName());
                    moduloRequestDTO.setSystem(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getUser().getModule().getSystem());
                    usuarioRequestDTO.setModule(moduloRequestDTO);

                    usuarioRequestDTO.setName(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getUser().getName());
                    usuarioRequestDTO.setPassword(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelRetificacao().getUser().getPassword());
                    responsavelRetificacao.setUser(usuarioRequestDTO);
                    processoAdministrativoRequestDTO.setResponsavelRetificacao(responsavelRetificacao);
                }


                if (model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelAR() != null) {
                    processoAdministrativoRequestDTO.setResponsavelAR(carBO.PessoaFisica_Para_PessoaFisicaRequestDTO(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelAR()));
                }


                if (model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelFormacao() != null) {
                    processoAdministrativoRequestDTO.setResponsavelFormacao(carBO.PessoaFisica_Para_PessoaFisicaRequestDTO(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelFormacao()));
                }

                if (model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelCancelamento() != null) {
                    processoAdministrativoRequestDTO.setResponsavelCancelamento(carBO.PessoaFisica_Para_PessoaFisicaRequestDTO(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getResponsavelCancelamento()));
                }

                if (model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTramitacaoAtual() != null) {
                    TramitacaoRequestDTO tramitacaoRequestDTO = new TramitacaoRequestDTO();
                    tramitacaoRequestDTO.setComentario(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTramitacaoAtual().getComentario());
                    tramitacaoRequestDTO.setDataAceite(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTramitacaoAtual().getDataAceite());
                    tramitacaoRequestDTO.setDataCriacao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTramitacaoAtual().getDataCriacao());
                    tramitacaoRequestDTO.setDataRetencao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTramitacaoAtual().getDataRetencao());
                    tramitacaoRequestDTO.setDataSaida(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTramitacaoAtual().getDataSaida());
                    tramitacaoRequestDTO.setId(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTramitacaoAtual().getId());
                    tramitacaoRequestDTO.setParecerRecusa(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTramitacaoAtual().getParecerRecusa());
                    tramitacaoRequestDTO.setPublico(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTramitacaoAtual().getPublico());
                    tramitacaoRequestDTO.setSituacao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTramitacaoAtual().getSituacao());
                    tramitacaoRequestDTO.setTipo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTramitacaoAtual().getTipo());

                    EtapaRequestDTO etapa = new EtapaRequestDTO();
                    etapa.setVersao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTramitacaoAtual().getEtapa().getVersao());
                    etapa.setValorParametro(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTramitacaoAtual().getEtapa().getValorParametro());
                    etapa.setTipoEncaminhamento(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTramitacaoAtual().getEtapa().getTipoEncaminhamento());
                    etapa.setTipo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTramitacaoAtual().getEtapa().getTipo());
                    etapa.setPublico(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTramitacaoAtual().getEtapa().getPublico());
                    etapa.setPrazo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTramitacaoAtual().getEtapa().getPrazo());
                    etapa.setPosy(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTramitacaoAtual().getEtapa().getPosy());
                    etapa.setPosx(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTramitacaoAtual().getEtapa().getPosx());
                    etapa.setNome(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTramitacaoAtual().getEtapa().getNome());
                    etapa.setDescricao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTramitacaoAtual().getEtapa().getDescricao());
                    etapa.setAtivo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTramitacaoAtual().getEtapa().getAtivo());
                    tramitacaoRequestDTO.setEtapa(etapa);

                    if (model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTramitacaoAtual().getTecnico() != null) {
                        tramitacaoRequestDTO.setTecnico(carBO.PessoaFisica_Para_PessoaFisicaRequestDTO(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTramitacaoAtual().getTecnico()));
                    }


                    CentroInformacaoRequestDTO centroInformacaoRequestDTO = new CentroInformacaoRequestDTO();
                    centroInformacaoRequestDTO.setGerente(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTramitacaoAtual().getCentroInformacao().getGerente());
                    centroInformacaoRequestDTO.setId(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTramitacaoAtual().getCentroInformacao().getId());
                    centroInformacaoRequestDTO.setNome(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTramitacaoAtual().getCentroInformacao().getNome());
                    centroInformacaoRequestDTO.setSigla(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTramitacaoAtual().getCentroInformacao().getSigla());
                    tramitacaoRequestDTO.setCentroInformacao(centroInformacaoRequestDTO);
                    processoAdministrativoRequestDTO.setTramitacaoAtual(tramitacaoRequestDTO);
                }


                if (model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso() != null) {
                    TipoProcessoAdministrativoRequestDTO tipoProcesso = new TipoProcessoAdministrativoRequestDTO();
                    tipoProcesso.setAtivo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().isAtivo());
                    tipoProcesso.setCategoria(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getCategoria());


                    if (model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getCentroInformacaoInicial() != null) {
                        CentroInformacaoRequestDTO centroInformacaoInicial = new CentroInformacaoRequestDTO();
                        centroInformacaoInicial.setSigla(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getCentroInformacaoInicial().getSigla());
                        centroInformacaoInicial.setNome(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getCentroInformacaoInicial().getNome());
                        centroInformacaoInicial.setId(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getCentroInformacaoInicial().getId());
                        centroInformacaoInicial.setGerente(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getCentroInformacaoInicial().getGerente());
                        tipoProcesso.setCentroInformacaoInicial(centroInformacaoInicial);
                    }

                    tipoProcesso.setDescricao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getDescricao());

                    FluxoRequestDTO fluxoRequestDTO = new FluxoRequestDTO();
                    fluxoRequestDTO.setAtivo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getFluxo().getAtivo());
                    fluxoRequestDTO.setDescricao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getFluxo().getDescricao());

                    List<EtapaRequestDTO> listEtapaRequestDTO = new ArrayList<EtapaRequestDTO>();
                    for (int y = 0; y < model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().size(); y++) {
                        EtapaRequestDTO item = new EtapaRequestDTO();
                        item.setAtivo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getAtivo());
                        item.setDescricao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getDescricao());
                        item.setNome(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getNome());
                        item.setPosx(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getPosx());
                        item.setPosy(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getPosy());
                        item.setPrazo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getPrazo());
                        item.setPublico(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getPublico());
                        item.setTipo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getTipo());
                        item.setTipoEncaminhamento(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getTipoEncaminhamento());
                        item.setValorParametro(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getValorParametro());
                        item.setVersao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().get(y).getVersao());

                        listEtapaRequestDTO.add(y, item);
                    }

                    fluxoRequestDTO.setEtapas(listEtapaRequestDTO);

                    fluxoRequestDTO.setIcone(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getFluxo().getIcone());
                    fluxoRequestDTO.setNome(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getFluxo().getNome());

                    if (model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso() != null) {
                        TipoProcessoRequestDTO tipoProcessoRequestDTO = new TipoProcessoRequestDTO();
                        tipoProcessoRequestDTO.setCategoria(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getCategoria());
                        tipoProcessoRequestDTO.setCobranca(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getCobranca());
                        tipoProcessoRequestDTO.setDependencia(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getDependencia());
                        tipoProcessoRequestDTO.setDescricao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getDescricao());
                        tipoProcessoRequestDTO.setEmissaoLicenca(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getEmissaoLicenca());
                        tipoProcessoRequestDTO.setNome(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getNome());
                        tipoProcessoRequestDTO.setPrazoCertificado(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getPrazoCertificado());
                        tipoProcessoRequestDTO.setPrazoFormacao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getPrazoFormacao());
                        tipoProcessoRequestDTO.setPrazoFormacaoFinalizacao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getPrazoFormacaoFinalizacao());
                        tipoProcessoRequestDTO.setSigla(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getFluxo().getTipoProcesso().getSigla());
                        fluxoRequestDTO.setTipoProcesso(tipoProcessoRequestDTO);
                    }

                    fluxoRequestDTO.setValido(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getFluxo().getValido());
                    tipoProcesso.setFluxo(fluxoRequestDTO);

                    tipoProcesso.setLimiteOficio(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getLimiteOficio());
                    tipoProcesso.setNome(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getNome());
                    tipoProcesso.setPrazo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getPrazo());
                    tipoProcesso.setPrazoConfirmacaoEmail(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getPrazoConfirmacaoEmail());
                    tipoProcesso.setSigla(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getSigla());

                    List<TipoProcessoAdministrativoDocumentoRequestDTO> listTipoProcessoAdministrativoDocumentos = new ArrayList<TipoProcessoAdministrativoDocumentoRequestDTO>();

                    for (int i = 0; i < model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().size(); i++) {

                        TipoProcessoAdministrativoDocumentoRequestDTO item = new TipoProcessoAdministrativoDocumentoRequestDTO();

                        DocumentoRequestDTO documentoRequestDTO = new DocumentoRequestDTO();
                        documentoRequestDTO.setId(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getDocumento().getId().longValue());
                        documentoRequestDTO.setNome(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getDocumento().getNome());
                        documentoRequestDTO.setDescricao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getDocumento().getDescricao());

                        item.setDocumento(documentoRequestDTO);
                        item.setId(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getId());
                        item.setObrigatorio(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getObrigatorio());

                        TipoProcessoAdministrativoRequestDTO tipoProcessoAdministrativoRequestDTO = new TipoProcessoAdministrativoRequestDTO();
                        tipoProcessoAdministrativoRequestDTO.setSigla(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getSigla());
                        tipoProcessoAdministrativoRequestDTO.setPrazoConfirmacaoEmail(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getPrazoConfirmacaoEmail());
                        tipoProcessoAdministrativoRequestDTO.setPrazo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getPrazo());
                        tipoProcessoAdministrativoRequestDTO.setNome(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getNome());
                        tipoProcessoAdministrativoRequestDTO.setLimiteOficio(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getLimiteOficio());


                        FluxoRequestDTO fluxoRequest = new FluxoRequestDTO();
                        fluxoRequest.setAtivo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getAtivo());
                        fluxoRequest.setDescricao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getDescricao());

                        List<EtapaRequestDTO> listEtapaRequest = new ArrayList<EtapaRequestDTO>();
                        for (int y = 0; y < model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getFluxo().getEtapas().size(); y++) {
                            EtapaRequestDTO elem = new EtapaRequestDTO();
                            elem.setAtivo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getAtivo());
                            elem.setDescricao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getDescricao());
                            elem.setNome(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getNome());
                            elem.setPosx(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getPosx());
                            elem.setPosy(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getPosy());
                            elem.setPrazo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getPrazo());
                            elem.setPublico(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getPublico());
                            elem.setTipo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getTipo());
                            elem.setTipoEncaminhamento(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getTipoEncaminhamento());
                            elem.setValorParametro(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getValorParametro());
                            elem.setVersao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getEtapas().get(y).getVersao());

                            listEtapaRequest.add(y, elem);
                        }

                        fluxoRequest.setEtapas(listEtapaRequest);

                        fluxoRequest.setIcone(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getIcone());
                        fluxoRequest.setNome(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getNome());

                        TipoProcessoRequestDTO tipoProcessoRequest = new TipoProcessoRequestDTO();
                        tipoProcessoRequest.setCategoria(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getCategoria());
                        tipoProcessoRequest.setCobranca(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getCobranca());
                        tipoProcessoRequest.setDependencia(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getDependencia());
                        tipoProcessoRequest.setDescricao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getDescricao());
                        tipoProcessoRequest.setEmissaoLicenca(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getEmissaoLicenca());
                        tipoProcessoRequest.setNome(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getNome());
                        tipoProcessoRequest.setPrazoCertificado(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getPrazoCertificado());
                        tipoProcessoRequest.setPrazoFormacao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getPrazoFormacao());
                        tipoProcessoRequest.setPrazoFormacaoFinalizacao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getPrazoFormacaoFinalizacao());
                        tipoProcessoRequest.setSigla(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getTipoProcesso().getSigla());
                        fluxoRequest.setTipoProcesso(tipoProcessoRequest);

                        fluxoRequest.setValido(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getFluxo().getValido());
                        tipoProcessoAdministrativoRequestDTO.setFluxo(fluxoRequest);

                        tipoProcessoAdministrativoRequestDTO.setDescricao(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getDescricao());

                        CentroInformacaoRequestDTO centroInformacaoRequestDTO_tipoProcessoAdministrativo = new CentroInformacaoRequestDTO();
                        centroInformacaoRequestDTO_tipoProcessoAdministrativo.setGerente(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getCentroInformacaoInicial().getGerente());
                        centroInformacaoRequestDTO_tipoProcessoAdministrativo.setId(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getCentroInformacaoInicial().getId());
                        centroInformacaoRequestDTO_tipoProcessoAdministrativo.setNome(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getCentroInformacaoInicial().getNome());
                        centroInformacaoRequestDTO_tipoProcessoAdministrativo.setSigla(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getCentroInformacaoInicial().getSigla());

                        tipoProcessoAdministrativoRequestDTO.setCentroInformacaoInicial(centroInformacaoRequestDTO_tipoProcessoAdministrativo);

                        tipoProcessoAdministrativoRequestDTO.setCategoria(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().getCategoria());
                        tipoProcessoAdministrativoRequestDTO.setAtivo(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getTipoProcesso().getTipoProcessoAdministrativoDocumentos().get(i).getTipoProcessoAdministrativo().isAtivo());

                        item.setTipoProcessoAdministrativo(tipoProcessoAdministrativoRequestDTO);

                        listTipoProcessoAdministrativoDocumentos.add(i, item);
                    }

                    tipoProcesso.setTipoProcessoAdministrativoDocumentos(listTipoProcessoAdministrativoDocumentos);

                    processoAdministrativoRequestDTO.setTipoProcesso(tipoProcesso);
                }

                processoAdministrativoRequestDTO.setSituacaoProcesso(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getSituacaoProcesso());
                processoAdministrativoRequestDTO.setCategoria(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getProcessoAdministrativo().getCategoria());
                processoAdministrativoPendenciaRequestDTO.setProcessoAdministrativo(processoAdministrativoRequestDTO);


                if (model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getResponsavelCriacao() != null) {
                    processoAdministrativoPendenciaRequestDTO.setResponsavelCriacao(carBO.PessoaFisica_Para_PessoaFisicaRequestDTO(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getResponsavelCriacao()));
                }

                if (model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getResponsavelRecebimentoAR() != null) {
                    processoAdministrativoPendenciaRequestDTO.setResponsavelRecebimentoAR(carBO.PessoaFisica_Para_PessoaFisicaRequestDTO(model.getPendenciaAnaliseTecnicas().get(k).getProcessoAdministrativoPendencia().getResponsavelRecebimentoAR()));
                }

                PendenciaAnaliseTecnicaRequestDTO pendenciaAnaliseTecnicaRequestDTO = new PendenciaAnaliseTecnicaRequestDTO();
                pendenciaAnaliseTecnicaRequestDTO.setProcessoAdministrativoPendencia(processoAdministrativoPendenciaRequestDTO);

                listPendenciaAnaliseTecnicasRequestDTO.add(k, pendenciaAnaliseTecnicaRequestDTO);
            }
            analiseTecnicaCARRequestDTO.setPendenciaAnaliseTecnicas(listPendenciaAnaliseTecnicasRequestDTO);

            if (model.getTecnicoConclusao() != null) {
                analiseTecnicaCARRequestDTO.setTecnicoConclusao(carBO.Pessoa_Para_PessoaRequestDTO(model.getTecnicoConclusao()));
            }

            //CarServiceClientImp carServiceClient = new CarServiceClientImp();
            //BlockchainResponseDTO response = carServiceClient.registrarBlockchainAnaliseTecnicaCAR(analiseTecnicaCARRequestDTO, desconectar);

            //return response;
        } catch (Exception e) {
            throw new SGIException("Não foi possível registrar blockchain: " + e.getMessage(), SGIException.Level.ERROR);
        }
    }


    @Override
    public AnaliseTecnicaCAR findByIdAndEvictCacheAnaliseTecnicaCAR(Integer id) {
        return carDAO.findByIdAndEvictCacheAnaliseTecnicaCAR(id);
    }

    @Override
    public void deletePendenciaAnaliseTecnica(PendenciaAnaliseTecnica pendenciaAnaliseTecnica) {
        ProcessoAdministrativoPendencia pendencia = pendenciaAnaliseTecnica.getProcessoAdministrativoPendencia();
        pendenciaAnaliseTecnicaBO.delete(pendenciaAnaliseTecnica);
        processoAdministrativoPendenciaBO.delete(pendencia);
    }

    @Override
    public PendenciaAnaliseTecnica updatePendenciaAnalise(PendenciaAnaliseTecnica pendenciaAnaliseTecnica, Pessoa pessoaLogada) throws SGIException {
        dao.update(pendenciaAnaliseTecnica.getProcessoAdministrativoPendencia());
        PendenciaAnaliseTecnica pendencia = dao.update(pendenciaAnaliseTecnica);
        saveAnaliseTecnicaCAR(pendencia.getAnaliseTecnicaCAR(), false, pessoaLogada);

        return pendencia;
    }


    @Override
    public ProcessoAdministrativoPendencia registrarPendenciaAnalise(CAR car, ProcessoAdministrativoPendencia pendencia, AnaliseTecnicaCAR analiseTecnica, PessoaFisica responsavelCriacao) throws SGIException {
        pendencia.setTitulo("pendência Analise Tecnica CAR");
        pendencia = processoAdministrativoPendenciaBO.registrarPendenciaAnaliseTecnica(pendencia, car, responsavelCriacao);
        PendenciaAnaliseTecnica pendenciaAnaliseTecnica = new PendenciaAnaliseTecnica(analiseTecnica, pendencia);
        dao.insert(pendenciaAnaliseTecnica);

        return pendencia;
    }

    @Override
    public OficioPendencia saveOficioPendenciaCAR(CAR model, OficioPendencia oficio,
                                                  List<ProcessoAdministrativoPendencia> listPendencia, PessoaFisica responsavelCriacao)
            throws SGIException {
        try {

            deletePendenciaAnaliseTecnica(model, oficio, listPendencia);

            for (ProcessoAdministrativoPendencia pendencia : listPendencia) {
                pendencia.setOficio(oficio);
                pendencia = processoAdministrativoPendenciaBO.registrarPendenciaAnaliseTecnica(pendencia, model, responsavelCriacao);
            }

            oficio = oficioPendenciaBO.save(oficio);
            model = save(model);


            return oficio;
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIException(e.getMessage(), Level.ERROR);
        }
    }

    private void deletePendenciaAnaliseTecnica(CAR model, OficioPendencia oficio, List<ProcessoAdministrativoPendencia> listPendencia) {
        if (oficio.isPersistent()) {
            List<ProcessoAdministrativoPendencia> pendencias = oficioPendenciaBO.getListProcessoAdministrativoPendencia(oficio);

            pendencias.removeAll(listPendencia);

            for (ProcessoAdministrativoPendencia p : pendencias) {
                for (AnaliseTecnicaCAR atc : getListAnaliseTecnicaCARByCAR(model)) {
                    PendenciaAnaliseTecnica pendenciaAnaliseTecnica = (PendenciaAnaliseTecnica) ObjectUtil.getObjectFromValue(getListPendenciaByAnaliseTecnica(atc), "processoAdministrativoPendencia", p);
                    if (pendenciaAnaliseTecnica != null) {
                        dao.delete(pendenciaAnaliseTecnica);
                    }
                }
                dao.delete(p);
            }
        }
    }

    @Override
    public void salvarListaVerificacoes(ListaVerificacoes listaVerificacoes,
                                        List<UnidadeConservacao> zonasAmortecimento,
                                        List<UnidadeConservacao> unidadesConservacao,
                                        List<Bioma> biomas) {
        List<ListaVerficacoesZonaAmortecimento> listaVerficacoesZonaAmortecimentos =
                new ListaVerificacoesZonaAmortecimentoBO()
                        .criarListaVerificacaoZonaAmortecimentoPorListaUnidadeConservacao(zonasAmortecimento);

        List<ListaVerificacoesUnidadeConservacao> listaVerificacoesUnidadeConservacao = new ListaVerificacoesUnidadeConservacaoBO()
                .criarListaVerificacoesUnidadeConservacao(listaVerificacoes,
                        unidadesConservacao);

        List<ListaVerificacoesBioma> listaVerificacoesBiomas = new ListaVerificacoesBiomaBO().criarListaVerificacaoBiomaPorListaBioma(biomas);

        if (listaVerificacoes.getAreaRemanescenteConfereAnalisada() != null
                && listaVerificacoes.getAreaRemanescenteConfereAnalisada()) {
            listaVerificacoes.setAreaRemanescenteVegetacaoNativa(null);
        }

        new ListaVerificacoesRepository(dao.getEntityManager()).save(
                listaVerificacoes, listaVerficacoesZonaAmortecimentos,
                listaVerificacoesUnidadeConservacao, listaVerificacoesBiomas);
    }


    @Override
    public void salvarListaVerificacoes(ListaVerificacoes listaVerificacoes) throws SGIException {
        new ListaVerificacoesRepository(dao.getEntityManager()).save(listaVerificacoes);
    }


    @Override
    public ListaVerificacoes getListaVerificacoes(CAR model) {
        return new ListaVerificacoesRepository(dao.getEntityManager()).getListaVerificacoesByCar(model);
    }

    @Override
    public void desconcluirListaVerificacoes(CAR car) {
        List<AnaliseTecnicaCAR> analises = findAnalisesTecnicaByCARAndEtapas(car, EnumSet.of(EtapaAnaliseTecnicaCAR.LISTA_VERIFICACOES));

        if (analises != null && !analises.isEmpty()) {
            AnaliseTecnicaCAR analise = analises.get(0);

            analise.setConcluida(false);

            dao.update(analise);
        }
    }

    @Override
    public List<UnidadeConservacao> getZonasAmortecimentoByListaVerificacoes(ListaVerificacoes listaVerificacoes) {
        List<ListaVerficacoesZonaAmortecimento> listaVerficacoesZonaAmortecimentos = (List<ListaVerficacoesZonaAmortecimento>) new ZonaAmortecimentoRepository(dao.getEntityManager()).getZonaAmortecimentoByListaVerificacoes(listaVerificacoes);
        List<UnidadeConservacao> zonasAmortecimento = new ArrayList<UnidadeConservacao>();

        for (ListaVerficacoesZonaAmortecimento listaVerficacoesZonaAmortecimento : listaVerficacoesZonaAmortecimentos) {
            zonasAmortecimento.add(listaVerficacoesZonaAmortecimento.getUnidadeConservacao());
        }

        return zonasAmortecimento;
    }

    @Override
    public List<Bioma> getBiomasByListaVerificacoes(ListaVerificacoes listaVerificacoes) {
        List<ListaVerificacoesBioma> listaVerificacoesBiomas =
                (List<ListaVerificacoesBioma>) new ListaVerificacoesBiomaRepository(dao.getEntityManager()).getListaVerificacoesBiomaByListaVerificacoes(listaVerificacoes);
        List<Bioma> biomas = new ArrayList<Bioma>();

        for (ListaVerificacoesBioma listaVerficacoesBioma : listaVerificacoesBiomas) {
            biomas.add(listaVerficacoesBioma.getBioma());
        }

        return biomas;
    }

    @Override
    public List<String> buildListTriboFromString(
            String terrasIndigenas) {
        return new TriboIndigenaBO().buildListTriboFromString(terrasIndigenas);
    }

    @Override
    public List<String> getAllTribos() throws Exception {
        return new TriboIndigenaBO().getAllTribos();
    }

    @Override
    public String buildStringFromListTribos(List<String> tribos) {
        return new TriboIndigenaBO().buildStringFromListTribos(tribos);
    }

    @Override
    public List<UnidadeConservacao> getUnidadeConservacaoByListaVerificacoes(ListaVerificacoes listaVerificacoes) {
        List<ListaVerificacoesUnidadeConservacao> listaVerificacoesUnidadeConservacao = (List<ListaVerificacoesUnidadeConservacao>) new ListaVerificacoesUnidadeConservacaoRepository(
                dao.getEntityManager()).getListaVerificacoesUnidadeConservacaoByListaVerificacoes(listaVerificacoes);
        return new ListaVerificacoesUnidadeConservacaoBO().getListaUnidadeConservacaoTest(listaVerificacoesUnidadeConservacao);
    }

    @Override
    public String getSituacaoByAlternativaCompensacao(AlternativaCompensacaoCar alternativa) {
        return movimentacaoCompensacaoBO.getSituacaoByAlternativaCompensacao(alternativa);
    }

    @Override
    public List<MovimentacaoCompensacao> getListMovimentacaoDoacao(CAR model) {
        return movimentacaoCompensacaoBO.getListMovimentacaoDoacao(model);
    }

    @Override
    public List<CAR> getDocumentacaoTCRAECAR(Integer startingAt, Integer maxPerPage) {
        try {
            List<CAR> documentosTCRAECAR = carBO.getDocumentacaoTCRAECAR();

            if (documentosTCRAECAR != null && documentosTCRAECAR.size() > maxPerPage) {
                return documentosTCRAECAR.subList(startingAt, Math.min(documentosTCRAECAR.size(), (maxPerPage + startingAt)));
            }
            return documentosTCRAECAR;
        } catch (SGIException e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public void recusarDocumentacaoTCRAEDoador(CAR model, TcraeCar tcraeCarCompensacao, String motivoRecusa, PessoaFisica tecnico) {
        atualizaTCRAEDoador(tcraeCarCompensacao, tecnico);
        criarPendenciaDocumentalTCRAEValidacaoDocumentoAnalise(model, motivoRecusa, tecnico, true);
    }

    @Override
    public void enviaEmailDeRecusaDocumentalTCRAEdoador(CAR model) throws FalhaEnvioEmailException {
        try {
            for (ProcessoAdministrativoParticipe processoAdministrativoParticipe : model.getProcessoAdministrativoParticipes()) {
                emailCarUtil.enviaEmailDeRecusaDocumentalTCRAEdoador(processoAdministrativoParticipe.getPessoa(), model);
            }
        } catch (Exception e) {
            throw new FalhaEnvioEmailException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contatar o administrador do sistema.");
        }
    }

    @Override
    public void enviaEmailDeRecusaDocumentalTcraeBeneficiario(CAR model) throws FalhaEnvioEmailException {
        try {
            for (ProcessoAdministrativoParticipe processoAdministrativoParticipe : model.getProcessoAdministrativoParticipes()) {
                emailCarUtil.enviaEmailDeRecusaDocumentalTcraeBeneficiario(processoAdministrativoParticipe.getPessoa(), model);
            }
        } catch (Exception e) {
            throw new FalhaEnvioEmailException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contatar o administrador do sistema.");
        }
    }


    public void recusarDocumentacaoTCRAEBeneficiario(CAR model, String motivoRecusa, PessoaFisica tecnico) {
        atualizaTCRAEBeneficiario(model, tecnico);
        criarPendenciaDocumentalTCRAEValidacaoDocumentoAnalise(model, motivoRecusa, tecnico, false);
    }

    private void atualizaTCRAEDoador(TcraeCar tcraeCar, PessoaFisica tecnico) {
        tcraeCar.setTecnicoResponsavelAceiteRecusaTcraeCar(tecnico);
        tcraeCar.setDataAceiteRecusaTcraeCar(new Date());
        tcraeCar.setSituacaoTcraeCar(SituacaoTcraeCar.AGUARDANDODOCUMENTACAO);
        carBO.saveTcrae(tcraeCar);
    }

    private void atualizaTCRAEBeneficiario(CAR model, Pessoa tecnico) {
        List<TransacaoMovimentacaoCompensacao> transacoes = carBO.findTransacaoesMovimentacaoCompensacaoCar(model);
        for (TransacaoMovimentacaoCompensacao transacao : transacoes) {
            if (SituacaoTransacaoMovimentacaoCompensacao.DOCUMENTACAORESPONDIDA.equals(transacao.getSituacaoTransacaoMovimentacaoCompensacao())) {
                transacao.setSituacaoTransacaoMovimentacaoCompensacao(SituacaoTransacaoMovimentacaoCompensacao.AGUARDANDODOCUMENTACAO);
                transacao.setDataAceiteRecusaTransacao(new Date());
                transacao.setTecnicoResponsavelAceiteRecusaTransacao(tecnico);
            }
            transacaoMovimentacaoCompensacaoBO.save(transacao);
        }
    }

    private void criarPendenciaDocumentalTCRAEValidacaoDocumentoAnalise(CAR model, String motivoRecusa, PessoaFisica tecnico, boolean doador) {
        ProcessoAdministrativoPendencia processoAdministrativoPendencia = new ProcessoAdministrativoPendencia();
        processoAdministrativoPendencia.setProcessoAdministrativo(model);
        processoAdministrativoPendencia.setSituacao(SituacaoPendencia.ABERTA);
        if (doador) {
            processoAdministrativoPendencia.setTitulo("Apresentação de Documentação de TCRAE");
        } else {
            processoAdministrativoPendencia.setTitulo("Apresentação de Documentação de Compensasão");
        }
        processoAdministrativoPendencia.setTipo(TipoPendenciaProcessoAdministrativo.DOCUMENTAL_TCRAE);
        processoAdministrativoPendencia.setDataCriacao(new Date());
        processoAdministrativoPendencia.setResponsavelCriacao(tecnico);
        processoAdministrativoPendencia.setDescricao(motivoRecusa + "<br>"
                + "O prazo para apresentação da documentação correta é de até 90 dias a partir da data de aprovação do CAR.");
        processoAdministrativoPendencia.setPrazo(90);
        processoAdministrativoPendenciaBO.save(processoAdministrativoPendencia);
    }

    @Override
    public void recusarCancelamentoTCRAE(CAR model, String motivoRecusaFormar, PessoaFisica tecnico,
                                         List<AlternativaCompensacaoCar> alternativasCompensacaoCar) {
        List<TransacaoMovimentacaoCompensacao> transacoesMovimentacaoTCRAE = new ArrayList<>();
        for (AlternativaCompensacaoCar alternativaCompensacaoCar : alternativasCompensacaoCar) {
            transacoesMovimentacaoTCRAE.add(carBO.getMovimentacaoComTransacaoAndSolicitacaoByAlternativaCompensacao(alternativaCompensacaoCar).getTransacaoMovimentacaoCompensacao());
        }
        alteraSolicitacaoCancelamento(motivoRecusaFormar, transacoesMovimentacaoTCRAE, model, tecnico);
    }

    private void alteraSolicitacaoCancelamento(String motivoRecusaFormar,
                                               List<TransacaoMovimentacaoCompensacao> transacoesMovimentacaoTCRAE,
                                               CAR model, PessoaFisica tecnico) {
        SolicitacaoCancelamentoTCRAE solicitacao;
        for (TransacaoMovimentacaoCompensacao transacao : transacoesMovimentacaoTCRAE) {

            solicitacao = transacaoMovimentacaoCompensacaoBO.findById(TransacaoMovimentacaoCompensacao.class, transacao.getId()).getSolicitacaoCancelamentoTCRAE();

            if (solicitacao.getSituacaoSolicitacaoCancelamentoTCRAE().equals(SituacaoSolicitacaoCancelamentoTCRAE.ENVIADA)) {
                solicitacao.setSituacaoSolicitacaoCancelamentoTCRAE(SituacaoSolicitacaoCancelamentoTCRAE.RECUSADA);
                solicitacao.setTecnicoResponsavelAceiteRecusaTermoCancelamento(tecnico);
                solicitacao.setDataAceiteRecusaTermoCancelamento(new Date());
            } else {
                solicitacao.setSituacaoSolicitacaoCancelamentoTCRAE(SituacaoSolicitacaoCancelamentoTCRAE.AGUARDANDO_DOCUMENTACAO);
                solicitacao.setDataAceiteRecusaSolicitacaoCancelamento(new Date());
                solicitacao.setTecnicoResponsavelAceiteRecusaSolicitacaoCancelamento(tecnico);
                solicitacaoCancelamentoTcraeBO.criaPendenciaValidacaoSolicitacaoCancelamento(model, transacao);
                save(model);
            }
            solicitacao.setMotivo(motivoRecusaFormar);
            solicitacaoCancelamentoTcraeBO.save(solicitacao);
        }
    }

    @Override
    public void enviaEmailDeRecusaSolicitacaoCancelamento(CAR model, String motivoRecusa) throws FalhaEnvioEmailException {

        try {
            for (ProcessoAdministrativoParticipe processoAdministrativoParticipe : model.getProcessoAdministrativoParticipes()) {
                emailCarUtil.enviaEmailDeRecusaSolicitacaoCancelamento(processoAdministrativoParticipe.getPessoa(), model, motivoRecusa);
            }
        } catch (Exception e) {
            throw new FalhaEnvioEmailException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contatar o administrador do sistema.");
        }

    }

    @Override
    public void preparaRecusarCancelamentoTCRAE(CAR model, String motivoRecusaFormar, PessoaFisica tecnico,
                                                List<AlternativaCompensacaoCar> alternativasCompensacaoCar) {
        recusarCancelamentoTCRAE(model, motivoRecusaFormar, tecnico, alternativasCompensacaoCar);

    }

    @Override
    public void enviaEmailDeAceiteTermoCancelamento(CAR model) throws FalhaEnvioEmailException {
        try {
            for (ProcessoAdministrativoParticipe processoAdministrativoParticipe : model.getProcessoAdministrativoParticipes()) {
                emailCarUtil.enviaEmailDeAceiteTermoCancelamento(processoAdministrativoParticipe.getPessoa(), model);
            }
        } catch (Exception e) {
            throw new FalhaEnvioEmailException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contatar o administrador do sistema.");
        }
    }

    @Override
    public void enviaEmailRecusaTermoCancelamentoCompensacao(CAR model, String motivoRecusa) throws FalhaEnvioEmailException {
        try {
            for (ProcessoAdministrativoParticipe processoAdministrativoParticipe : model.getProcessoAdministrativoParticipes()) {
                emailCarUtil.enviaEmailRecusaTermoCancelamentoCompensacao(processoAdministrativoParticipe.getPessoa(), model, motivoRecusa);
            }
        } catch (Exception e) {
            throw new FalhaEnvioEmailException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contatar o administrador do sistema.");
        }

    }

    public List<CAR> findFilteredPautaDocumentacaoTCRAE(Class<CAR> clazz, Map<String, Object> filters, QuerySorting sorting, QueryPaging paging) throws ClassNotFoundException {
        try {
            List<CAR> listDocumentacaoTCRAE = new ArrayList<>();

            String sql = "SELECT * " + criaSqlBasePautaDocumentacaoTCRAE();

            /**
             *  Itera o HashMap para a criação do sql com as cláusulas de filtro.
             */

            sql += getSqlFilteredPautaDocumentacaoTCRAE(filters);

            if (sorting != null && !sorting.isEmpty()) {
                sql += " Order By ";
                sql += sorting.orderBy("obj");
            }


            BaseNativeQuery query = dao.runNativeQuery(sql).setFirstResult(paging.getFirstResult())
                    .setMaxResults(paging.getMaxResults());

//			//TODO criar metodo
//			for (Map.Entry<String, Object> filter : filters.entrySet()) {
//				if (filter.getValue() != null && filter.getValue() != "") {
//
//					String attName = filter.getKey();
//					String paramName = attName.replace(".", "");
//					Object value = filter.getValue();
//					if (attName.equals("numero") || attName.equals("imovel.nome")) {
//						query.setParam(paramName, "%" + value + "%");
//					}
//				}
//			}
//			--------------------------

            for (Object object : query.getResultList()) {
                Object[] objectArray = (Object[]) object;

                Integer id = (Integer) objectArray[0];
                String numero = (String) objectArray[1];
                SituacaoCar situacaoCar = SituacaoCar.values()[(Integer) objectArray[2]];
                Integer imovelId = (Integer) objectArray[3];
                Integer tramitacaoatualId = (Integer) objectArray[4];
                String imovelNome = (String) objectArray[5];
                Boolean loteReformaAgraria = objectArray[6] != null ? Boolean.parseBoolean(objectArray[6].toString()) : null;
                String nomeAssentamento = (String) objectArray[7];
                String nomeMunicipioImovel = (String) objectArray[8];
                String etapaNome = (String) objectArray[9];
                String numeroIdentificacao = (String) objectArray[10];
                String nomeIdentificacao = (String) objectArray[11];
                String situacaoAnalise = (String) objectArray[12];
                Integer numeroRelatorio = objectArray[13] != null ? (Integer) objectArray[13] : null;
                String tipoDocumento = (String) objectArray[14];


                CAR car = new CAR(id, numero, situacaoCar, imovelId, tramitacaoatualId, imovelNome, loteReformaAgraria, nomeAssentamento, nomeMunicipioImovel, etapaNome, numeroIdentificacao, nomeIdentificacao, situacaoAnalise, numeroRelatorio, tipoDocumento);
                listDocumentacaoTCRAE.add(car);
            }

            return listDocumentacaoTCRAE;
        } catch (SGIException e) {
            logger.error(e);
        }
        return null;
    }

    private String criaSqlBasePautaDocumentacaoTCRAE() {
        return "FROM (SELECT DISTINCT c.id," +
                "          pa.numero," +
                "          c.situacaocar_id," +
                "          c.imovel_id," +
                "          pa.tramitacaoatual_id," +
                "          imovel.nome," +
                "          imovel.lotereformaagraria," +
                "          imovel.nomeassentamento," +
                "          municipioDoImovel.nome municipioImovel," +
                "          etapa.nome             etapa," +
                "          NULL                   numeroIdentificacao," +
                "          NULL                   nomeIdentificacao," +
                "          CASE" +
                "          WHEN" +
                "            tcraeCar.id is not null" +
                "            THEN" +
                "              (SELECT valor" +
                "               FROM f_SituacaoTcraeCar where id = tcraeCar.situacaoTcraeCar_id)" +
                "          WHEN" +
                "            tmc.id is not null" +
                "            THEN" +
                "              (SELECT valor" +
                "               FROM f_SituacaoTransacaoMovimentacaoCompensacao where id = tmc.situacaoTransacaoMovimentacaoCompensacao)" +
                "          ELSE NULL" +
                "          END                    AS situacaoAnalise," +
                "          CASE" +
                "          WHEN EXISTS(SELECT tc.id" +
                "                      FROM   f_tcraecar tc" +
                "                      WHERE  tc.car_id = c.id" +
                "                             AND tc.situacaotcraecar_id = 5)" +
                "            THEN" +
                "              tcraeCar.numerorelatorio" +
                "          WHEN" +
                "            EXISTS(SELECT mc.id" +
                "                   FROM   f_movimentacaocompensacao mc" +
                "                     JOIN" +
                "                     f_transacaomovimentacaocompensacao" +
                "                     tmc" +
                "                       ON" +
                "                         mc.transacaomovimentacaocompensacao_id" +
                "                         = tmc.id" +
                "                   WHERE  mc.cardestino_id = c.id" +
                "                          AND mc.razaocompensacao_id = 1" +
                "                          AND" +
                "                          tmc.situacaotransacaomovimentacaocompensacao = 4)" +
                "            THEN" +
                "              tmc.numerorelatorio" +
                "          ELSE NULL" +
                "          END                    AS numeroRelatorio," +
                "          CASE" +
                "          WHEN EXISTS(SELECT tc.id" +
                "                      FROM   f_tcraecar tc" +
                "                      WHERE  tc.car_id = c.id" +
                "                             AND tc.situacaotcraecar_id = 5)" +
                "            THEN" +
                "              'Título de Cotas'" +
                "          WHEN" +
                "            EXISTS(SELECT mc.id" +
                "                   FROM   f_movimentacaocompensacao mc" +
                "                     JOIN" +
                "                     f_transacaomovimentacaocompensacao" +
                "                     tmc" +
                "                       ON" +
                "                         mc.transacaomovimentacaocompensacao_id" +
                "                         = tmc.id" +
                "                   WHERE  mc.cardestino_id = c.id" +
                "                          AND mc.razaocompensacao_id = 1" +
                "                          AND" +
                "                          tmc.situacaotransacaomovimentacaocompensacao = 4)" +
                "            THEN" +
                "              'Termo de Compensasão'" +
                "          ELSE NULL" +
                "          END                    AS tipoDocumento" +
                "        FROM   f_car c" +
                "          JOIN f_processoadministrativo pa" +
                "            ON c.id = pa.id" +
                "          JOIN f_tramitacao tramitacaoProcAdm" +
                "            ON pa.id = tramitacaoProcAdm.processoadministrativo_id" +
                "          JOIN f_etapa etapa" +
                "            ON tramitacaoProcAdm.etapa_id = etapa.pketapa" +
                "          JOIN f_imovel imovel" +
                "            ON c.imovel_id = imovel.pkimovel" +
                "          JOIN f_municipio municipioDoImovel" +
                "            ON imovel.fkmunicipio = municipioDoImovel.pkmunicipio" +
                "          LEFT JOIN f_tcraecar tcraeCar" +
                "            ON c.id = tcraeCar.car_id" +
                "          LEFT JOIN f_movimentacaocompensacao mc" +
                "            ON c.id = mc.cardestino_id" +
                "          LEFT JOIN f_transacaomovimentacaocompensacao tmc" +
                "            ON tmc.id = mc.transacaomovimentacaocompensacao_id" +
                "          LEFT JOIN f_solicitacaocancelamentotcrae sct" +
                "            ON tmc.id = sct.transacaomovimentacaocompensacao_id" +
                "        WHERE  tramitacaoProcAdm.datasaida IS NULL" +
                "               AND ( EXISTS(SELECT tc.id" +
                "                            FROM   f_tcraecar tc" +
                "                            WHERE  tc.car_id = c.id" +
                "                                   AND tc.situacaotcraecar_id = 5" +
                "                                   AND tc.id = tcraeCar.id)" +
                "                     OR EXISTS(SELECT m.id" +
                "                               FROM   f_movimentacaocompensacao m" +
                "                                 JOIN f_transacaomovimentacaocompensacao" +
                "                                      tmc" +
                "                                   ON" +
                "                                     m.transacaomovimentacaocompensacao_id =" +
                "                                     tmc.id" +
                "                               WHERE  mc.cardestino_id = c.id" +
                "                                      AND m.razaocompensacao_id = 1" +
                "                                      AND" +
                "                                      tmc.situacaotransacaomovimentacaocompensacao" +
                "                                      = 4" +
                "                                      AND m.id = mc.id" +
                "                                      AND tmc.numerorelatorio IS NOT NULL) )" +
                "        UNION" +
                "        SELECT DISTINCT c.id," +
                "          pa.numero," +
                "          c.situacaocar_id," +
                "          c.imovel_id," +
                "          pa.tramitacaoatual_id," +
                "          imovel.nome," +
                "          imovel.lotereformaagraria," +
                "          imovel.nomeassentamento," +
                "          municipioDoImovel.nome municipioImovel," +
                "          etapa.nome             etapa," +
                "          NULL                   numeroIdentificacao," +
                "          NULL                   nomeIdentificacao," +
                "          CASE" +
                "          WHEN" +
                "            solicitacaoCancelamentoTCRAE.id is not null" +
                "            THEN" +
                "              (SELECT valor" +
                "                FROM f_SituacaoSolicitacaoCancelamentoTCRAE where id = solicitacaoCancelamentoTCRAE.situacaoSolicitacaoCancelamentoTCRAE_id)" +
                "          ELSE NULL" +
                "          END                    AS situacaoAnalise," +
                "          CASE" +
                "          WHEN EXISTS(SELECT movDestino.id" +
                "                      FROM   f_movimentacaocompensacao" +
                "                             movDestino" +
                "                        JOIN" +
                "                        f_transacaomovimentacaocompensacao" +
                "                        transacao" +
                "                          ON" +
                "                            movDestino.transacaomovimentacaocompensacao_id =" +
                "                            transacao.id" +
                "                        JOIN f_solicitacaocancelamentotcrae" +
                "                             solicitacaoCancelamentoTCRAE" +
                "                          ON transacao.id =" +
                "                             solicitacaoCancelamentoTCRAE.transacaomovimentacaocompensacao_id" +
                "                      WHERE  movDestino.cardestino_id = c.id" +
                "                             AND solicitacaoCancelamentoTCRAE.transacaomovimentacaocompensacao_id =" +
                "                                 movDestino.transacaomovimentacaocompensacao_id" +
                "                             AND solicitacaoCancelamentoTCRAE.situacaosolicitacaocancelamentotcrae_id" +
                "                                 = 0) THEN solicitacaoCancelamentoTCRAE.numerorelatorio" +
                "          WHEN EXISTS(SELECT movDestino.id" +
                "                      FROM   f_movimentacaocompensacao movDestino" +
                "                        JOIN f_transacaomovimentacaocompensacao" +
                "                             transacao" +
                "                          ON" +
                "                            movDestino.transacaomovimentacaocompensacao_id =" +
                "                            transacao.id" +
                "                        JOIN f_solicitacaocancelamentotcrae" +
                "                             solicitacaoCancelamentoTCRAE" +
                "                          ON transacao.id =" +
                "                             solicitacaoCancelamentoTCRAE.transacaomovimentacaocompensacao_id" +
                "                      WHERE  movDestino.cardestino_id = c.id" +
                "                             AND solicitacaoCancelamentoTCRAE.transacaomovimentacaocompensacao_id =" +
                "                                 movDestino.transacaomovimentacaocompensacao_id" +
                "                             AND solicitacaoCancelamentoTCRAE.situacaosolicitacaocancelamentotcrae_id" +
                "                                 = 2) THEN solicitacaoCancelamentoTCRAE.numerorelatorio" +
                "          ELSE NULL" +
                "          END                    AS numeroRelatorio," +
                "          CASE" +
                "          WHEN EXISTS(SELECT movDestino.id" +
                "                      FROM   f_movimentacaocompensacao movDestino" +
                "                        JOIN f_transacaomovimentacaocompensacao" +
                "                             transacao" +
                "                          ON" +
                "                            movDestino.transacaomovimentacaocompensacao_id =" +
                "                            transacao.id" +
                "                        JOIN f_solicitacaocancelamentotcrae" +
                "                             solicitacaoCancelamentoTCRAE" +
                "                          ON transacao.id =" +
                "                             solicitacaoCancelamentoTCRAE.transacaomovimentacaocompensacao_id" +
                "                      WHERE  movDestino.cardestino_id = c.id" +
                "                             AND solicitacaoCancelamentoTCRAE.transacaomovimentacaocompensacao_id =" +
                "                                 movDestino.transacaomovimentacaocompensacao_id" +
                "                             AND solicitacaoCancelamentoTCRAE.situacaosolicitacaocancelamentotcrae_id" +
                "                                 = 0) THEN 'Solicitação de Cancelamento'" +
                "          WHEN EXISTS(SELECT movDestino.id" +
                "                      FROM   f_movimentacaocompensacao movDestino" +
                "                        JOIN f_transacaomovimentacaocompensacao" +
                "                             transacao" +
                "                          ON" +
                "                            movDestino.transacaomovimentacaocompensacao_id =" +
                "                            transacao.id" +
                "                        JOIN f_solicitacaocancelamentotcrae" +
                "                             solicitacaoCancelamentoTCRAE" +
                "                          ON transacao.id =" +
                "                             solicitacaoCancelamentoTCRAE.transacaomovimentacaocompensacao_id" +
                "                      WHERE  movDestino.cardestino_id = c.id" +
                "                             AND solicitacaoCancelamentoTCRAE.transacaomovimentacaocompensacao_id =" +
                "                                 movDestino.transacaomovimentacaocompensacao_id" +
                "                             AND solicitacaoCancelamentoTCRAE.situacaosolicitacaocancelamentotcrae_id" +
                "                                 = 2) THEN 'Termo de Cancelamento'" +
                "          ELSE NULL" +
                "          END                    AS tipoDocumento" +
                "        FROM   f_car c" +
                "          JOIN f_processoadministrativo pa" +
                "            ON c.id = pa.id" +
                "          JOIN f_tramitacao tramitacaoProcAdm" +
                "            ON pa.id = tramitacaoProcAdm.processoadministrativo_id" +
                "          JOIN f_etapa etapa" +
                "            ON tramitacaoProcAdm.etapa_id = etapa.pketapa" +
                "          JOIN f_imovel imovel" +
                "            ON c.imovel_id = imovel.pkimovel" +
                "          JOIN f_municipio municipioDoImovel" +
                "            ON imovel.fkmunicipio = municipioDoImovel.pkmunicipio" +
                "          LEFT JOIN f_movimentacaocompensacao movimentacaoCompensacao" +
                "            ON c.id = movimentacaoCompensacao.cardestino_id" +
                "               OR c.id = movimentacaoCompensacao.carorigem_id" +
                "          LEFT JOIN f_transacaomovimentacaocompensacao" +
                "                    transacaoMovimentacaoCompensacao" +
                "            ON transacaoMovimentacaoCompensacao.id =" +
                "               movimentacaoCompensacao.transacaomovimentacaocompensacao_id" +
                "          LEFT JOIN f_solicitacaocancelamentotcrae solicitacaoCancelamentoTCRAE" +
                "            ON" +
                "              solicitacaoCancelamentoTCRAE.transacaomovimentacaocompensacao_id =" +
                "              transacaoMovimentacaoCompensacao.id" +
                "        WHERE  tramitacaoProcAdm.datasaida IS NULL" +
                "               AND pa.tramitacaoatual_id = tramitacaoProcAdm.id" +
                "               AND EXISTS(SELECT movDestino.id" +
                "                          FROM   f_movimentacaocompensacao movDestino" +
                "                            JOIN f_transacaomovimentacaocompensacao transacao" +
                "                              ON movDestino.transacaomovimentacaocompensacao_id =" +
                "                                 transacao.id" +
                "                            JOIN f_solicitacaocancelamentotcrae" +
                "                                 solicitacaoCancelamentoTCRAE" +
                "                              ON transacao.id =" +
                "                                 solicitacaoCancelamentoTCRAE.transacaomovimentacaocompensacao_id" +
                "                          WHERE  movDestino.cardestino_id = c.id" +
                "                                 AND" +
                "                                 solicitacaoCancelamentoTCRAE.transacaomovimentacaocompensacao_id" +
                "                                 =" +
                "                                 movDestino.transacaomovimentacaocompensacao_id" +
                "                                 AND" +
                "                                 solicitacaoCancelamentoTCRAE.situacaosolicitacaocancelamentotcrae_id" +
                "                                 IN ( 0, 2 ))" +
                "        UNION" +
                "        SELECT DISTINCT c.id," +
                "          pa.numero," +
                "          c.situacaocar_id," +
                "          c.imovel_id," +
                "          pa.tramitacaoatual_id," +
                "          imovel.nome," +
                "          imovel.lotereformaagraria," +
                "          imovel.nomeassentamento," +
                "          municipioDoImovel.nome municipioImovel," +
                "          etapa.nome             etapa," +
                "          p.numeroIdentificacao  numeroIdentificacao," +
                "          p.nome                 nomeIdentificacao," +
                "          (SELECT valor" +
                "           FROM f_SituacaoTransferencia where id = tct.situacao_id) as situacaoAnalise," +
                "          CASE" +
                "          WHEN EXISTS(SELECT transf.id" +
                "                      FROM   f_transferenciacotastcrae transf" +
                "                        JOIN f_contacorrentecompensacao cc" +
                "                          ON transf.contacorrentecarorigem_id =" +
                "                             cc.id" +
                "                      WHERE  transf.situacao_id = 3" +
                "                             AND transf.id = tct.id) THEN tct.numero" +
                "          WHEN EXISTS(SELECT transf.id" +
                "                      FROM   f_transferenciacotastcrae transf" +
                "                        JOIN f_contacorrentecompensacao cc" +
                "                          ON transf.contacorrentecarorigem_id =" +
                "                             cc.id" +
                "                      WHERE  transf.situacao_id = 5" +
                "                             AND transf.id = tct.id) THEN tct.numero" +
                "          ELSE NULL" +
                "          END                    AS numeroRelatorio," +
                "          CASE" +
                "          WHEN EXISTS(SELECT transf.id" +
                "                      FROM   f_transferenciacotastcrae transf" +
                "                        JOIN f_contacorrentecompensacao cc" +
                "                          ON transf.contacorrentecarorigem_id =" +
                "                             cc.id" +
                "                      WHERE  transf.situacao_id = 3" +
                "                             AND transf.id = tct.id) THEN" +
                "            'Solicitação de Transferência'" +
                "          WHEN EXISTS(SELECT transf.id" +
                "                      FROM   f_transferenciacotastcrae transf" +
                "                        JOIN f_contacorrentecompensacao cc" +
                "                          ON transf.contacorrentecarorigem_id =" +
                "                             cc.id" +
                "                      WHERE  transf.situacao_id = 5" +
                "                             AND transf.id = tct.id) THEN" +
                "            'Termo de Transferência'" +
                "          ELSE NULL" +
                "          END                    AS tipoDocumentoTransf" +
                "        FROM   f_car c" +
                "          JOIN f_processoadministrativo pa" +
                "            ON c.id = pa.id" +
                "          JOIN f_tramitacao tramitacaoProcAdm" +
                "            ON pa.tramitacaoatual_id = tramitacaoProcAdm.id" +
                "          JOIN f_etapa etapa" +
                "            ON tramitacaoProcAdm.etapa_id = etapa.pketapa" +
                "          JOIN f_imovel imovel" +
                "            ON c.imovel_id = imovel.pkimovel" +
                "          JOIN f_municipio municipioDoImovel" +
                "            ON imovel.fkmunicipio = municipioDoImovel.pkmunicipio" +
                "          LEFT JOIN f_contacorrentecompensacao ccc" +
                "            ON c.id = ccc.car_id" +
                "          LEFT JOIN f_transferenciacotastcrae tct" +
                "            ON ccc.id = tct.contacorrentecarorigem_id" +
                "          LEFT JOIN f_ContaCorrentePessoa ccp" +
                "            ON tct.contaCorrentePessoaDestino_id = ccp.id" +
                "          LEFT JOIN f_pessoa p" +
                "            ON ccp.pessoa_id = p.pkpessoa" +
                "        WHERE  tct.situacao_id IN ( 3, 5 )) AS obj" +
                " WHERE  1 = 1";
    }

    private String getSqlFilteredPautaDocumentacaoTCRAE(Map<String, Object> filters) {
        String sql = "";
        if (filters != null) {

            for (Map.Entry<String, Object> filter : filters.entrySet()) {
                if (filter.getValue() != null && filter.getValue() != "") {

                    String attName = filter.getKey();

                    if (attName.equals("numero")) {
                        sql += " AND obj." + attName + " LIKE '%" + filter.getValue() + "'";

                    } else if (attName.equals("tipoDocumento")) {
                        sql += " AND obj." + attName + " = '" + CodigoDocumentoTCRAE.valueOf(filter.getValue().toString()).getDescricaoReduzida() + "'";

                    } else if (attName.equals("nome")) {
                        sql += " AND obj." + attName + " LIKE '%" + filter.getValue() + "%'";
                    } else if (attName.equals("numeroRelatorio")) {
                        sql += " AND (EXISTS(SELECT tc.id" +
                                "       FROM f_tcraecar tc" +
                                "          WHERE tc.car_id = obj.id" +
                                "		      AND tc.numeroRelatorio LIKE '%" + Integer.parseInt(filter.getValue().toString()) + "%'" + ")" +
                                "  OR EXISTS(SELECT mc.id" +
                                "						FROM f_movimentacaocompensacao mc" +
                                "						JOIN f_transacaomovimentacaocompensacao" +
                                "						tmc" +
                                "						ON" +
                                "						mc.transacaomovimentacaocompensacao_id = tmc.id" +
                                "						WHERE mc.cardestino_id = obj.id" +
                                "						AND tmc.numeroRelatorio like '%" + Integer.parseInt(filter.getValue().toString()) + "%'" + ")" +
                                " OR  EXISTS(SELECT movDestino.id" +
                                "                FROM f_movimentacaocompensacao movDestino" +
                                "                  JOIN f_transacaomovimentacaocompensacao   transacao" +
                                "                    ON   movDestino.transacaomovimentacaocompensacao_id =  transacao.id" +
                                "                  JOIN f_solicitacaocancelamentotcrae   solicitacaoCancelamentoTCRAE" +
                                "                    ON transacao.id = solicitacaoCancelamentoTCRAE.transacaomovimentacaocompensacao_id" +
                                "                WHERE  " +
                                "                      solicitacaoCancelamentoTCRAE.numeroRelatorio like '%" + Integer.parseInt(filter.getValue().toString()) + "%'" +
                                "                      AND movDestino.carDestino_id = obj.id" + ")" +
                                " OR EXISTS(SELECT transf.id " +
                                "          		FROM f_TransferenciaCotasTCRAE transf " +
                                "                	JOIN f_ContaCorrenteCompensacao cc on transf.contaCorrenteCarOrigem_id = cc.id " +
                                "               WHERE transf.numero LIKE '%" + Integer.parseInt(filter.getValue().toString()) + "%'" +
                                "                     and cc.car_id = obj.id" +
                                "))";
                    } else if (attName.equals("numeroIdentificacao")) {
                        sql += "AND EXISTS(" +
                                "           SELECT c.id" +
                                "           FROM   f_CAR c" +
                                "             JOIN f_ProcessoAdministrativoParticipe pap" +
                                "               ON c.id = pap.processoAdministrativo_id" +
                                "             JOIN f_pessoa p" +
                                "               ON pap.pessoa_id = p.pkpessoa" +
                                "           WHERE" +
                                "              c.id = obj.id" +
                                "            AND p.numeroIdentificacao = '" + filter.getValue() + "'" +
                                ") ";
                    } else if (attName.equals("nomeParticipe")) {
                        sql += "AND EXISTS(" +
                                "           SELECT c.id" +
                                "           FROM   f_CAR c" +
                                "             JOIN f_ProcessoAdministrativoParticipe pap" +
                                "               ON c.id = pap.processoAdministrativo_id" +
                                "             JOIN f_pessoa p" +
                                "               ON pap.pessoa_id = p.pkpessoa" +
                                "           WHERE" +
                                "              c.id = obj.id" +
                                "            AND p.nome like '%" + filter.getValue() + "%'" +
                                ") ";
                    } else {
                        continue;
                    }
                }
            }
        }
        return sql;
    }

    public Long getRowCountFilteredDocumentacaoTCRAE(Map<String, Object> filters,
                                                     Class<CAR> clazz) throws ClassNotFoundException {

        try {
            String sql = "SELECT COUNT(*) " + criaSqlBasePautaDocumentacaoTCRAE();
            sql += getSqlFilteredPautaDocumentacaoTCRAE(filters);

            return new Long((Integer) dao.getEntityManager().createNativeQuery(sql).getSingleResult());
        } catch (SGIException e) {
            logger.debug(e);
        }
        return null;
    }

    @Override
    public void enviaEmailValidacaoSolicitacaoCancelamento(CAR model) throws FalhaEnvioEmailException {
        try {
            for (ProcessoAdministrativoParticipe processoAdministrativoParticipe : model.getProcessoAdministrativoParticipes()) {
                emailCarUtil.enviaEmailValidacaoSolicitacaoCancelamento(processoAdministrativoParticipe.getPessoa(), model);
            }
        } catch (Exception e) {
            throw new FalhaEnvioEmailException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contatar o administrador do sistema.");
        }
    }


    public void criarPendenciaDocumentalTCRAEDoador(CAR model, RazaoCompensacao razaoCompensacao) {
        ProcessoAdministrativoPendencia processoAdministrativoPendencia = new ProcessoAdministrativoPendencia();
        processoAdministrativoPendencia.setProcessoAdministrativo(model);
        processoAdministrativoPendencia.setSituacao(SituacaoPendencia.ABERTA);
        processoAdministrativoPendencia.setTitulo("Apresentação de Documentação de TCRAE");
        processoAdministrativoPendencia.setTipo(TipoPendenciaProcessoAdministrativo.DOCUMENTAL_TCRAE);
        processoAdministrativoPendencia.setPrazo(90);
        processoAdministrativoPendencia.setDataCriacao(new Date());
        processoAdministrativoPendencia.setDescricao(razaoCompensacao.getDescricaoPendenciaDocumentalTCRAEComPrazoByRazaoCompensacao(RazaoCompensacao.DOACAO));
        processoAdministrativoPendenciaBO.save(processoAdministrativoPendencia);
    }

    public void criarPendenciaDocumentalTCRAEBeneficiario(CAR model, RazaoCompensacao razaoCompensacao) {
        ProcessoAdministrativoPendencia processoAdministrativoPendencia = new ProcessoAdministrativoPendencia();
        processoAdministrativoPendencia.setProcessoAdministrativo(model);
        processoAdministrativoPendencia.setSituacao(SituacaoPendencia.ABERTA);
        processoAdministrativoPendencia.setTitulo("Apresentação de Documentação de Compensasão por CRAE");
        processoAdministrativoPendencia.setTipo(TipoPendenciaProcessoAdministrativo.DOCUMENTAL_TCRAE);
        processoAdministrativoPendencia.setPrazo(90);
        processoAdministrativoPendencia.setDataCriacao(new Date());
        processoAdministrativoPendencia.setDescricao(razaoCompensacao.getDescricaoPendenciaDocumentalTCRAEComPrazoByRazaoCompensacao(RazaoCompensacao.PEDIDO));
        processoAdministrativoPendenciaBO.save(processoAdministrativoPendencia);
    }

    /**
     * 1 - Método criado para migrar todos os CARs que possuem TCRAE instituído sem transação e que Não FORAM aprovados
     *
     * @return
     */
    @Override
    public void criarTCRAECARPorContaCorrenteComTCRAEInstituidoENaoAprovadoESemTransacao() {
        List<ContaCorrenteCompensacao> contas = contaCorrenteCompensacaoRepository.findAllContaCorrenteComTCRAEInstituidoENaoAprovadoESemTransacao();

        if (contas != null) {
            for (ContaCorrenteCompensacao conta : contas) {
                salvarTCRAECARPorContaCorrenteComTCRAEInstituidoENaoAprovadoESemTransacao(conta);
            }
        }
    }

    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    private void salvarTCRAECARPorContaCorrenteComTCRAEInstituidoENaoAprovadoESemTransacao(ContaCorrenteCompensacao conta) {
        TcraeCar tcraeCar = new TcraeCar();
        tcraeCar.setSituacaoTcraeCar(SituacaoTcraeCar.PENDENTE);
        tcraeCar.setDataCriacao(conta.getCar().getDataInicio());

        conta.setTcraeCar(tcraeCar);
        contaCorrenteTCRAEBO.save(conta);
        criarPendenciaDocumentalTCRAEDoador(conta.getCar(), RazaoCompensacao.DOACAO);
    }

    /**
     * 2 - Méodo criado para migrar todos os CARs que possuem TCRAE instituído sem transação e que FORAM aprovados.
     * Caso Não tenha numeroTituloCotas, gerar automaticamente.
     *
     * @return
     */
    @Override
    public void criarTCRAECARPorContaCorrenteComTCRAEInstituidoEAprovadoESemTransacao() {
        List<ContaCorrenteCompensacao> contas = contaCorrenteCompensacaoRepository.findAllContaCorrenteComTCRAEInstituidoEAprovadoESemTransacao();

        if (contas != null) {
            for (ContaCorrenteCompensacao conta : contas) {
                salvarTCRAECARPorContaCorrenteComTCRAEInstituidoEAprovadoESemTransacao(conta);
            }
        }
    }

    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    private void salvarTCRAECARPorContaCorrenteComTCRAEInstituidoEAprovadoESemTransacao(ContaCorrenteCompensacao conta) {
        TcraeCar tcraeCar = new TcraeCar();
        tcraeCar.setSituacaoTcraeCar(SituacaoTcraeCar.AGUARDANDODOCUMENTACAO);

        tcraeCar.setDataCriacao(conta.getCar().getDataInicio());
        tcraeCar.setCaminhoRelatorioSolicitacaoTituloCotas("/tituloCotasPadraoMigracaoDados.pdf");
        tcraeCar.setDataAceiteRecusaTcraeCar(new Date());
        tcraeCar.setTecnicoResponsavelAceiteRecusaTcraeCar(conta.getCar().getResponsavelAprovacao());

        carBO.geraNumeroRelatorioTcrae(tcraeCar);

        conta.setTcraeCar(tcraeCar);
        contaCorrenteTCRAEBO.save(conta);


        criarPendenciaDocumentalTCRAEDoador(conta.getCar(), RazaoCompensacao.DOACAO);
    }

    @Override
    public void recusarSolicitacaoTransferencia(TransferenciaCotasTCRAE transferenciaCotasTCRAE, String motivoRecusaFormar, PessoaFisica tecnico) throws FalhaEnvioEmailException {
        transferenciaCotasTCRAE.setDataAceiteRecusaTransferencia(new Date());
        transferenciaCotasTCRAE.setMotivoRecusa(motivoRecusaFormar);
        transferenciaCotasTCRAE.setTecnicoResponsavelAceiteRecusaTransferencia(tecnico);
        transferenciaCotasTCRAE.setSituacaoTransferencia(SituacaoTransferencia.RECUSADA);
        transferenciaCotasBO.save(transferenciaCotasTCRAE);
        enviaEmailRecusarSolicitacaoTransferencia(transferenciaCotasTCRAE);
    }

    private void enviaEmailRecusarSolicitacaoTransferencia(TransferenciaCotasTCRAE transferenciaCotasTCRAE) throws FalhaEnvioEmailException {
        try {
            emailCarUtil.enviaEmailRecusarTransferencia(transferenciaCotasTCRAE);
        } catch (Exception e) {
            throw new FalhaEnvioEmailException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contatar o administrador do sistema.");
        }
    }

    @Override
    public boolean criaTransacaoEMovimentacaoTipoDoacaoComMesmoDadosMovimentacaoPedido() {

        List<MovimentacaoCompensacao> movimentacoesPedido = movimentacaoCompensacaoBO.findAllBySituacaoMovimentacaoCompensacao(RazaoCompensacao.PEDIDO);

        if (movimentacoesPedido != null) {
            for (MovimentacaoCompensacao pedido : movimentacoesPedido) {

                if (pedido.getCarDestino() != null && pedido.getCarDestino().getNumero() != null) {
                    salvarTransacaoEMovimentacaoTipoDoacaoComMesmoDadosMovimentacaoPedido(pedido);
                }
            }
        }

        if (CollectionUtils.isEmpty(movimentacoesPedido)) {
            return false;
        }

        return true;
    }

    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    private void salvarTransacaoEMovimentacaoTipoDoacaoComMesmoDadosMovimentacaoPedido(MovimentacaoCompensacao pedido) {
        TransacaoMovimentacaoCompensacao transacao = criaTransacaoBySituacaoPedidoMovimentacao(pedido);

        if (transacao != null) {

            ContaCorrenteCompensacao contaCorrenteCompensacao = recuperaContaCorrenteERemoveMovimentacaoDoacaoPorPedido(pedido);
            MovimentacaoCompensacao doador = movimentacaoCompensacaoBO.clonaMovimentacaoCompensacao(pedido);

            doador.setRazaoCompensacao(RazaoCompensacao.DOACAO);
            doador.setAlternativaCompensacao(null);
            doador.setContaCorrenteConpensacao(contaCorrenteCompensacao);

            doador.setTransacaoMovimentacaoCompensacao(transacao);
            pedido.setTransacaoMovimentacaoCompensacao(transacao);

            transacaoMovimentacaoCompensacaoBO.save(transacao);
            movimentacaoCompensacaoBO.save(pedido);
            movimentacaoCompensacaoBO.save(doador);

            criaPendenciaCompensacoesPorSituacaoTransacaoMovimentacaoDoPedido(pedido);

        }
    }

    private void criaPendenciaCompensacoesPorSituacaoTransacaoMovimentacaoDoPedido(MovimentacaoCompensacao pedido) {

        ProcessoAdministrativoPendencia pendenciaAberta = processoAdministrativoPendenciaBO.findPendenciaDocumentalTCRAEByProcessoAdministrativo(pedido.getCarDestino(), TipoPendenciaProcessoAdministrativo.DOCUMENTAL_TCRAE);

        if (pendenciaAberta == null) {

            switch (pedido.getTransacaoMovimentacaoCompensacao().getSituacaoTransacaoMovimentacaoCompensacao()) {
                case PENDENTE:
                    pendenciaCarBO.criaPendenciaDocumentacaoTCRAEEDeixaCarPendente(pedido.getCarDestino(), RazaoCompensacao.PEDIDO);
                    break;
                case ACEITA:
                    criarPendenciaDocumentalTCRAEBeneficiario(pedido.getCarDestino(), RazaoCompensacao.PEDIDO);
                    pedido.getCarDestino().setSituacaoCar(SituacaoCar.PENDENTE);
                    save(pedido.getCarDestino());
                    break;
                case AGUARDANDODOCUMENTACAO:
                    criarPendenciaDocumentalTCRAEBeneficiario(pedido.getCarDestino(), RazaoCompensacao.PEDIDO);
                    break;
            }

        }
    }

    private TransacaoMovimentacaoCompensacao criaTransacaoBySituacaoPedidoMovimentacao(MovimentacaoCompensacao pedido) {

        TransacaoMovimentacaoCompensacao transacao = new TransacaoMovimentacaoCompensacao();

        switch (pedido.getSituacaoMovimentoCompensacao()) {
            case PENDENTE:
                transacao.setSituacaoTransacaoMovimentacaoCompensacao(SituacaoTransacaoMovimentacaoCompensacao.PENDENTE);
                break;
            case AGUARDANDOAPROVACAO:
                transacao.setSituacaoTransacaoMovimentacaoCompensacao(SituacaoTransacaoMovimentacaoCompensacao.ACEITA);
                transacao.setDataAceiteRecusa(new Date());
                transacao.setPessoa(processoAdministrativoBO.getRequerentes(pedido.getCarOrigem()).get(0)); //ver proprietario car DOADOR
                break;
//            case APROVADO:
            default:
                //TODO será revisto junto ao ÓRGÃO AMBIENTAL este cenário, por enquanto será ignorado
                transacao = null;


//				pedido.setSituacaoMovimentoCompensacao(SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO);
//
//                transacao.setSituacaoTransacaoMovimentacaoCompensacao(SituacaoTransacaoMovimentacaoCompensacao.AGUARDANDODOCUMENTACAO);
//				transacao.setNumeroRelatorio(transacaoMovimentacaoCompensacaoBO.getNumeroRelatorio());
//				transacao.setDataAceiteRecusa(pedido.getDataAprovacao());
//				transacao.setCaminhoRelatorioSolicitacaoCompensacao("/solicitacaoCompensacaoPadraoMigracaoDados.pdf");
//				transacao.setPessoa(processoAdministrativoBO.getRequerentes(pedido.getCarOrigem()).get(0)); //ver proprietario car DOADOR
//
//				transacao.setTecnicoResponsavelAceiteRecusaTransacao(pedido.getCarDestino().getResponsavelAprovacao());
//				transacao.setDataAceiteRecusaTransacao(pedido.getCarDestino().getDataAprovacao());
//
//				transacao.setDataHoraAprovacao(pedido.getCarDestino().getDataAprovacao());
//				transacao.setResponsavelAprovacao(pedido.getCarDestino().getResponsavelAprovacao());

                break;
        }
        return transacao;
    }

    private ContaCorrenteCompensacao recuperaContaCorrenteERemoveMovimentacaoDoacaoPorPedido(MovimentacaoCompensacao pedido) {
        ContaCorrenteCompensacao contaCorrenteCompensacao = null;

        List<MovimentacaoCompensacao> movimentacaoCompensacoesDoacao = movimentacaoCompensacaoBO.findAllByCarOrigemAndCarDestinoAndTipoAlternativaAndRazaoAndBioma(
                pedido.getCarOrigem(),
                pedido.getCarDestino(),
                TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE,
                RazaoCompensacao.DOACAO,
                pedido.getBioma());

        if (CollectionUtils.isNotEmpty(movimentacaoCompensacoesDoacao)) {
            if (movimentacaoCompensacoesDoacao.size() > 1) {
                throw new SGIException("CAR Pedido: " + pedido.getCarDestino().getNumero() +
                        " com mútiplos Doadores", SGIException.Level.ERROR);
            } else {
                MovimentacaoCompensacao movimentacaoCompensacao = movimentacaoCompensacoesDoacao.get(0);
                contaCorrenteCompensacao = movimentacaoCompensacao.getContaCorrenteConpensacao();
                movimentacaoCompensacao.setContaCorrenteConpensacao(null);
                movimentacaoCompensacaoBO.delete(movimentacaoCompensacao);

            }
        } else {
            contaCorrenteCompensacao = contaCorrenteCompensacaoRepository.getContaByTipoAndBioma(pedido.getCarOrigem(),
                    TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE,
                    pedido.getBioma());
        }

        return contaCorrenteCompensacao;
    }

    @Override
    public void recusarTermoTransferencia(TransferenciaCotasTCRAE transferenciaCotasTCRAE, String motivoRecusaFormar, PessoaFisica tecnico) throws FalhaEnvioEmailException {
        transferenciaCotasTCRAE.setDataAceiteRecusaTransferencia(new Date());
        transferenciaCotasTCRAE.setMotivoRecusa(motivoRecusaFormar);
        transferenciaCotasTCRAE.setTecnicoResponsavelAceiteRecusaTransferencia(tecnico);
        transferenciaCotasTCRAE.setSituacaoTransferencia(SituacaoTransferencia.AGUARDANDODOCUMENTACAO);
        transferenciaCotasBO.save(transferenciaCotasTCRAE);
        enviaEmailRecusarTermoTransferencia(transferenciaCotasTCRAE);
    }

    private void enviaEmailRecusarTermoTransferencia(TransferenciaCotasTCRAE transferenciaCotasTCRAE) throws FalhaEnvioEmailException {
        try {
            emailCarUtil.enviaEmailRecusarTransferencia(transferenciaCotasTCRAE);
        } catch (Exception e) {
            throw new FalhaEnvioEmailException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contatar o administrador do sistema.");
        }
    }

    @Override
    public AnaliseAutomaticaCAR findByIdAndEvictCacheAnaliseAutomaticaCAR(Integer id) {
        return carDAO.findByIdAndEvictCacheAnaliseAutomaticaCAR(id);
    }


    @Override
    public void adicionaFilaVerificaConflito(CAR model) {
        Response response = carServiceClientImp.getConflitoByIdCAR(model.getId());
        if (response.status() != 200) {
            throw new SGIErrorException(response.body().toString());
        }
    }

    @Override
    public boolean findConflitos(CAR model) {
        ResponseConflitoWrapper response = carServiceClientImp.findConflitos(model.getId());
        if (response != null) {
            if (response.getConflitou()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean verificaDataUltimaVerificacaoConflito(CAR model, Date dataVerificacao) {
        ResponseConflitoWrapper response = carServiceClientImp.getDataUltimoConflitoByIdCAR(model.getId());
        if (response != null) {
            if (response.getDataUltimoConflitoFormatado().after(dataVerificacao)) {
                return true;
            }
        }
        return false;
    }
}

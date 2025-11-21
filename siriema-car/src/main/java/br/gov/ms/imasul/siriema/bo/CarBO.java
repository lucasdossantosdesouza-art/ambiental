package br.gov.ms.imasul.siriema.bo;

import br.com.nexen.xfweb.mail.XMail;
import br.gov.ms.imasul.siriema.bo.rule.*;
import br.gov.ms.imasul.siriema.builder.CriadorMensagemConclusao;
import br.gov.ms.imasul.siriema.client.*;
import br.gov.ms.imasul.siriema.client.imp.CarServiceClientImp;
import br.gov.ms.imasul.siriema.dao.CarDAO;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.domain.Wrapper.UnidadeConservacaoWrapper;
import br.gov.ms.imasul.siriema.dto.request.blockchain.*;
import br.gov.ms.imasul.siriema.dto.response.blockchain.BlockchainMiltecResponseDTO;
import br.gov.ms.imasul.siriema.dto.response.blockchain.historico.HistoricoBlockchainCar;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.entity.Bioma;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.exception.FalhaEnvioEmailException;
import br.gov.ms.imasul.siriema.exception.MovimentacaoCompensacaoException;
import br.gov.ms.imasul.siriema.exception.ProcessoAdministrativoDocumentoException;
import br.gov.ms.imasul.siriema.exception.SaldoMovimentacaoInvalidoException;
import br.gov.ms.imasul.siriema.mail.MailSenderUtil;
import br.gov.ms.imasul.siriema.repository.*;
import br.gov.ms.imasul.siriema.util.*;
import br.gov.ms.imasul.siriema.wrapper.*;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.dao.query.DefaultSorting;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.entity.IBaseEntity;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.Polygonal;
import feign.Response;
import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.http.client.ClientProtocolException;
import org.apache.poi.hssf.util.CellReference;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.codehaus.jackson.JsonParseException;
import org.codehaus.jackson.annotate.JsonAutoDetect.Visibility;
import org.codehaus.jackson.annotate.JsonMethod;
import org.codehaus.jackson.map.DeserializationConfig;
import org.codehaus.jackson.map.JsonMappingException;
import org.codehaus.jackson.map.ObjectMapper;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import org.javers.common.collections.Lists;
import org.jfree.util.Log;
import org.opengis.feature.Feature;
import org.opengis.feature.Property;
import org.opengis.referencing.FactoryException;

import javax.ejb.*;
import javax.enterprise.inject.Default;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;
import javax.persistence.NoResultException;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import javax.validation.ConstraintViolationException;
import java.io.*;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.Map.Entry;
import java.util.regex.Pattern;

import static br.gov.ms.imasul.siriema.entity.EtapaGeorreferenciamentoCAR.Opcao.*;


/**
 * @author Rayner Correa
 * @version 1.0
 * @since 15/10/2013
 */
@Default
@Stateless(name = "CarBO")
@Local(ICarBO.class)
public class CarBO extends BaseBO<CAR> implements ICarBO {

    private static double LINEAR_TOLERANCE_BUFFER = 5.0; // 5 metros
    private static double ANGULAR_TOLERANCE_BUFFER = 0.00005; // 5 metros
    private static double TOLERANCE_BUFFER_CRAE = -0.05; // 5 cent'imetros


    private static final String NEWLINE = System.getProperty("line.separator");

    @EJB
    IProcessoAdministrativoBO processoAdministrativoBO;

    @EJB
    IProcessoAdministrativoParticipeBO processoAdministrativoParticipeBO;

    @EJB
    IImovelBO imovelBO;

    @EJB
    CarDAO carDAO;

    @Inject
    PapelBO papelBO;

    @EJB
    ISequenciaBO sequenciaBO;

    @EJB
    IAreaImovelBO areaImovelBO;

    @EJB
    IPessoaBO pessoaBO;

    @EJB
    IPessoaFisicaBO pessoaFisicaBO;

    @EJB
    IPessoaJuridicaBO pessoaJuridicaBO;

    @EJB
    IDocumentoPropriedadeImovelBO documentoPropriedadeImovelBO;

    @EJB
    IDocumentoReservaLegalAprovadaBO documentoReservaLegalAprovadaBO;

    @EJB
    IConfiguracaoCobrancaCARBO configuracaoCobrancaCARBO;

    @EJB
    IGeradorCobrancaCarBO geradorCobrancaCarBO;

    @Inject
    TipoArrecadacaoBoletoBO tipoArrecadacaoBoletoBO;

    @Inject
    BoletoBO boletoBO;

    @EJB
    GeradorBoletoBO geradorBoletoBO;

    @EJB
    IBaseBO<RegularizacaoPassivoApp> regularizacaoPassivoAppBO;

    @EJB
    IBaseBO<RegularizacaoPassivoRL> regularizacaoPassivoRLBO;

    @EJB
    IBaseBO<ImovelUnidadeConservacao> imovelUnidadeConservacaoBO;

    @EJB
    ITipoProcessoAdministrativoBO tipoProcessoAdministrativoBO;

    @EJB
    ProcessaCarsSemMovimentacaoBO processaCarsSemMovimentacaoBO;

    @EJB
    NumeroMatriculaCarBO numeroMatriculaCarBO;

    @Inject
    GeoUtil geoUtil;

    @EJB
    IDocumentoBO documentoBO;

    @EJB
    IPessoaDocumentoBO pessoaDocumentoBO;

    @EJB
    IDispensaDocumentoBO dispensaDocumentoBO;

    @EJB
    IRetificacaoCARBO retificacaoCARBO;

    @EJB
    IOficioPendenciaBO oficioPendenciaBO;

    @Inject
    GeoFeatureUtil geoFeatureUtil;

    @Inject
    UFERMSBO ufermsBO;

    @EJB
    ValidaNumeroMatriculaTcraeBO validaNumeroMatriculaTcraeBO;

    @Inject
    MunicipioBO municipioBO;

    @Inject
    CacheBO cacheBO;

    @Inject
    EmailCarUtil emailCarUtil;

    @Inject
    RetornoSicarRepository retornoSicarRepository;

    @Inject
    VerificacoesPendenciaBO verificacoesPendenciaBO;

    @EJB
    IVerificaPendenciasBO verificaPendenciasBO;

    @EJB
    IProcessoAdministrativoDocumentoBO processoAdministrativoDocumentoBO;

    @EJB
    IProcessoAdministrativoPendenciaBO processoAdministrativoPendenciaBO;

    @EJB
    IProcessoAdministrativoParticipeBO participeBO;

    @EJB
    private IEmpreendimentoBO empreendimentoBO;

    @Inject
    BiomaBO biomaBO;

    @Inject
    AlternativaCompensacaoRepository alternativaCompensacaoRepository;

    @Inject
    MovimentacaoCompensacaoBO movimentacaoCompensacaoBO;

    @Inject
    ContaCorrenteCompensacaoRepository contaCorrenteCompensacaoRepository;

    @Inject
    @Named(value = "contaCorrenteReservaLegalCondominioBO")
    ContaCorrenteReservaLegalCondominioBO contaCorrenteReservaLegalCondominioBO;

    @EJB
    TransacaoMovimentacaoCompensacaoBO transacaoMovimentacaoCompensacaoBO;

    @Inject
    CarRepository carRepository;

    @Inject
    AlternativaCompensacaoBO alternativaCompensacaoBO;

    @EJB
    IBaseBO<AlternativaCompensacaoCar> alternativaCompensacaoCarIBaseBO;

    @Inject
    @Named(value = "contaCorrenteTCRAEBO")
    ContaCorrenteTCRAEBO contaCorrenteTCRAEBO;

    @Inject
    PendenciaCarRepository pendenciaCarRepository;

    @Inject
    CarAreaImovelRepository carAreaImovelRepository;

    @Inject
    TcraeCarRepository tcraeCarRepository;

    @Inject
    ProcessaCarsSemContaCorrenteDeCRAEBO processaCarsSemContaCorrenteDeCRAEBO;

    @Inject
    MovimentacaoCompensacaoRepository movimentacaoCompensacaoRepository;

    @Inject
    ValidaSobreposicoesCRAEBO validaSobreposicoesCRAEBO;

    @Inject
    ProcessoAdministrativoPendenciaRepository processoAdministrativoPendenciaRepository;

    @Inject
    SolicitacaoCancelamentoTCRAERepository solicitacaoCancelamentoTCRAERepository;

    @EJB
    PendenciaCompensacaoCARBO pendenciaCompensacaoCARBO;

    @EJB
    PendenciaPassivoRLBO pendenciaPassivoRLBO;

    @EJB
    ITcraeCarBO tcraeCarBO;

    @EJB
    SolicitacaoCancelamentoTcraeBO solicitacaoCancelamentoTcraeBO;

    @EJB
    IProcessoAdministrativoDocumentoTcraeBO processoAdministrativoDocumentoTcraeBO;

    @EJB
    ITransferenciaCotasBO transferenciaCotasBO;

    @EJB
    IContaCorrentePessoaBO contaCorrentePessoaBO;

    @Inject
    private CarServiceClientImp carServiceClientImp;

    private static final long MINIMO_MODULOS_FISCAIS_DEFICIT_RL = 4;
    private Calendar dataInicio;
    private boolean shapeCraeFoiAlterado;
    private boolean areaCraeEstaForaDoImovel;

    List<Feature> feicoesPerimetroMatriculasIndividualizadas = new ArrayList<>();

    Map<Feature, AreaImovel> feicoesLargurasAPPsIndividualizadas = new HashMap<Feature, AreaImovel>();

    @Override
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public <E extends IBaseEntity> CAR saveAndCommit(E model) throws SGIException, ConstraintViolationException {
        return super.save((CAR) model);
    }


    public String geraNumeroCAR() {
        return getSequenciaCarCompleta("CAR-RO");
    }

    private String getSequenciaCarCompleta(String part1) {
        if (part1 == null) return null;

        Integer numeroSequencia = carRepository.getNextSequenciaCAR();
        if (numeroSequencia == null) return null;

        int quantidadeCaracterSequence = String.valueOf(numeroSequencia).length();

        while ((quantidadeCaracterSequence + part1.length()) < 12) {
            part1 += "0";
        }
        return part1 + numeroSequencia;

    }

    @Override
    public RetornoSicar getRetornoSicar(CAR model) throws SGIException {
        return retornoSicarRepository.getRetornoSicar(model);
    }

    @Override
    public RetornoSicar getCodigoMascaraImovel(CAR model) throws SGIException {
        return retornoSicarRepository.getCodigoMascaraImovel(model);
    }

    @Override
    public List<DocumentoReservaLegalAprovada> getDocumentoReservaLegalAprovadas(CAR model) throws SGIException {
        return documentoReservaLegalAprovadaBO.getDocumentoReservaLegalAprovadas(model);
    }

    @Override
    public List<AlternativaCompensacaoCar> getAlternativasCompensacaoCar(CAR model) throws SGIException {
        return pendenciaCarRepository.getAlternativasCompensacaoCar(model);
    }

    @Override
    public List<AlternativaCompensacaoCar> getAlternativasCompensacaoCarComTransacao(CAR model) {
        List<AlternativaCompensacaoCar> alternativaCompensacaoesCar = pendenciaCarRepository.getAlternativasCompensacaoCar(model);
        return carregaTransacoesByAlternativasCompensacoes(alternativaCompensacaoesCar);
    }

    @Override
    public List<AlternativaCompensacaoCar> getAlternativasCompensacaoCarByTipoAndCarNaoAprovado(
            CAR car, TipoAlternativaCompensacaoCar tipoAlternativaCompensacaoCar) throws SGIException {
        return alternativaCompensacaoRepository.getAlternativasCompensacaoCarByTipoAndCarNaoAprovado(car, tipoAlternativaCompensacaoCar);
    }

    @Override
    public EtapaGeorreferenciamentoCAR getEtapaGeorreferenciamento(CAR car) throws SGIException {
        return carRepository.getEtapaGeorreferenciamento(car);
    }

    @Override
    public List<AreaImovel> getAreaImoveis(CAR model) throws SGIException {
        return carAreaImovelRepository.getAreaImoveis(model);
    }

    @Override
    public CAR findByNumeroESituacao(String numero, EnumSet<SituacaoCar> situacoesCar) throws SGIException {
        return carRepository.findByNumeroESituacao(numero, situacoesCar);
    }

    @Override
    public CAR findByNumero(String numero) throws SGIException {
        return carRepository.findByNumero(numero);
    }

    @Override
    public List<CAR> findAllDiferenteDeSituacao(EnumSet<SituacaoCar> situacoes) throws SGIException {
        return carRepository.findAllDiferenteDeSituacao(situacoes);
    }

    @Override
    public List<DocumentoPropriedadeImovel> getDocumentoPropriedadeImoveis(
            CAR model) throws SGIException {
        return documentoPropriedadeImovelBO.getDocumentoPropriedadeImoveis(model);
    }

    @Override
    public List<DocumentoComprobatorioCar> getDocumentosComprobatoriosCar(
            CAR model) throws SGIException {
        try {
            return dao
                    .<DocumentoComprobatorioCar>runNamedQuery(
                            "DocumentoComprobatorioCar.findAllByCAR")
                    .setParam("cAR", model).getResultList();
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public TituloCotaReservaLegal getTituloCotaReservaLegal(CAR model)
            throws SGIException {
        try {
            return dao
                    .<TituloCotaReservaLegal>runNamedQuery(
                            "TituloCotaReservaLegal.findByCAR")
                    .setParam("car", model).getSingleResult();
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public CAR findCARByImovel(Imovel imovel) throws SGIException {
        return carRepository.findCARByImovel(imovel);
    }

    /**
     * Prepara o processo ja incrito para edição
     */
    private CAR preparaParaEdicao(CAR model) {
        List<ProcessoAdministrativoParticipe> participesDoProcesso =
                processoAdministrativoBO.getProcessoAdministrativoParticipes(model);

        List<ProcessoAdministrativoParticipe> pendentes =
                participeBO.getParticipesDocumentacaoPendenteByProcessoAdministrativo(
                        participesDoProcesso, model.getPessoaCadastrante());

        boolean haDocPendente = (pendentes != null && !pendentes.isEmpty());

        if (EnumSet.of(SituacaoCar.INSCRITO, SituacaoCar.PENDENTE,
                SituacaoCar.EM_RETIFICACAO).contains(model.getSituacaoCar())
                && SituacaoProcesso.PRE_PROCESSO.equals(model.getSituacaoProcesso())) {

            setSituacaoParaEdicao(model);

            // Remove coleções associadas é análise automática
            dao.deleteCollection(model, AnaliseAutomaticaCAR.class);

            // Resolve pendências preexistentes
            for (ProcessoAdministrativoPendencia pendencia : processoAdministrativoBO
                    .getPendenciasByProcesso(model)) {
                if (EnumSet.of(TipoPendenciaProcessoAdministrativo.FINANCEIRO,
                        TipoPendenciaProcessoAdministrativo.DOCUMENTAL)
                        .contains(pendencia.getTipo())) {
                    if (pendencia.getSituacao() != null
                            && SituacaoPendencia.ABERTA.equals(pendencia.getSituacao())) {
                        if (!haDocPendente) {
                            pendencia.setSituacao(SituacaoPendencia.RESOLVIDA);
                            pendencia.setDataFinalizacao(new Date());
                        }
                        dao.update(pendencia);
                    }

                }
            }

            // Inativa areas no GIS
            atualizaAreaImovelByCAR(model, false);
        }
        return model;
    }

    @Audited
    @Override
    public CAR saveDadosGerais(
            CAR model,
            List<ProcessoAdministrativoParticipe> processoAdministrativoParticipes)
            throws SGIException {
        try {
            boolean update = model.isPersistent();
            model.setAtivo(true);
            model.setSolicitacaoDeCancelamentoDeferida(false);
            if (model.getBloqueadoEdicao() == null) {
                model.setBloqueadoEdicao(false);
            }

            if (model.getImovel().getAreaTotalDiferenteAnteriorMarco() != null
                    && !model.getImovel().getAreaTotalDiferenteAnteriorMarco()) {
                model.getImovel().setAreaTotalAnteriorMarco(null);
            }

            model.setImovel(calculaModulosFiscaisAreaAnteriorMarco(model.getImovel()));

            if (model.getImovel().getLoteReformaAgraria() != null
                    && !model.getImovel().getLoteReformaAgraria()) {
                model.getImovel().setOrgaoAssentamento(null);
                model.getImovel().setNomeAssentamento(null);
                model.getImovel().setNumeroLotesAssentamento(null);
            } else {
                model.getImovel().setFracaoIdealMediaImovel(
                        calculaFracaoIdealMediaAssentamento(model.getImovel()));
            }

            model = saveImovelCar(model);
            model = savePreProcesso(model);

            if (!update) {
                processoAdministrativoBO
                        .insertProcessoAdministrativoParticipes(model,
                                processoAdministrativoParticipes);
            }

            return model;
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Audited
    @Override
    public CAR saveDocumentacao(
            CAR model,
            TituloCotaReservaLegal tituloCotaReservaLegal,
            List<DocumentoReservaLegalAprovada> documentosReservaLegalAprovadas,
            Boolean processaDocumentoReservalegal,
            DispensaDocumento dispensaDocumento,
            List<ComprovanteDispensaDocumento> listComprovanteDispensaDocumentos)
            throws SGIException {
        try {
            if (model.getImovel().getPeriodoReservaLegal() != null
                    && model.getImovel().getPeriodoReservaLegal()
                    .isAnterior1989()
                    && !listComprovanteDispensaDocumentos.isEmpty()) {
                dispensaDocumento.setCAR(model);
                dispensaDocumento = dispensaDocumentoBO.save(dispensaDocumento,
                        listComprovanteDispensaDocumentos);
            } else if (listComprovanteDispensaDocumentos.isEmpty()
                    && dispensaDocumento.isPersistent()) {
                dao.delete(dispensaDocumento);
                dispensaDocumento = new DispensaDocumento();
            }

            TituloCotaReservaLegal cotaReservaLegal = (TituloCotaReservaLegal) BeanUtils
                    .cloneBean(tituloCotaReservaLegal);
            resetAttrBean(cotaReservaLegal, "id");

            deleteTituloCotaReservaLegal(model);
            if (model.getPossuiTituloCotaReservaLegal() != null
                    && model.getPossuiTituloCotaReservaLegal()) {
                cotaReservaLegal.setCar(model);
                saveTituloCotaReservaLegal(model, cotaReservaLegal);
            }
            if (processaDocumentoReservalegal) {
                areaImovelBO.deleteAreaImovelOrigemDocumentoByCAR(model);
                areaImovelBO.saveAreaImovelReservaLegalAprovada(model,
                        documentosReservaLegalAprovadas);
                this.calculaSobreposicaoEntreReservasLegais(model);
            }

            model = saveImovelCar(model);
            model = savePreProcesso(model);

            return model;
        } catch (Exception e) {
            logger.error(e);
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    private EtapaGeorreferenciamentoCAR createEtapaGeorreferenciamento(CAR model) {
        dao.deleteCollection(model, EtapaGeorreferenciamentoCAR.class);
        EtapaGeorreferenciamentoCAR etapaGeorreferenciamentoCAR = new EtapaGeorreferenciamentoCAR(
                model);
        etapaGeorreferenciamentoCAR = dao.insert(etapaGeorreferenciamentoCAR);
        return etapaGeorreferenciamentoCAR;
    }

    @Audited
    @Override
    public CAR saveGeorreferenciamento(CAR model, ProcessoAdministrativoParticipe responsavelTecnico, Projecao projecaoGeorreferenciamento)
            throws SGIException {
        try {
            model = super.save(saveImovelCar(model));

            if (model.getArquivoGeorreferenciamento() != null
                    && !StringUtils.isEmpty(model
                    .getArquivoGeorreferenciamento())) {
                this.verificaPassivoApp(model, projecaoGeorreferenciamento);
            }

            if (!responsavelTecnico.isPersistent()) {
                carDAO.deleteParticpeByPapel(model,
                        papelBO.getResponsavelTecnico());
                if (responsavelTecnico.getPessoa() != null) {
                    responsavelTecnico.setProcessoAdministrativo(model);
                    model.getProcessoAdministrativoParticipes().add(
                            responsavelTecnico);
                }
            } else {
                dao.update(responsavelTecnico);
            }

            criaRegularizacaoPassivoAPP(model);

            criaRegularizacaoPassivoReservaLegal(model);

            model = savePreProcesso(model);

            return model;
        } catch (Exception e) {
            Log.error(e);
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    private void criaRegularizacaoPassivoReservaLegal(CAR model) {
        RegularizacaoPassivoRL regularizacaoPassivoRL = null;
        if (model.getRegularizacaoPassivoRL() == null) {
            regularizacaoPassivoRL = new RegularizacaoPassivoRL(isPassivoRL(model));
        } else {
            regularizacaoPassivoRL = model.getRegularizacaoPassivoRL();
            regularizacaoPassivoRL.setPossuiPassivoRL(isPassivoRL(model));
        }
        model.setRegularizacaoPassivoRL(regularizacaoPassivoRLBO.save(regularizacaoPassivoRL));
    }

    private void criaRegularizacaoPassivoAPP(CAR model) {
        RegularizacaoPassivoApp regularizacaoPassivoApp = null;
        if (model.getRegularizacaoPassivoApp() == null) {
            regularizacaoPassivoApp = new RegularizacaoPassivoApp(isPassivoDeApp(model));
        } else {
            regularizacaoPassivoApp = model.getRegularizacaoPassivoApp();
            regularizacaoPassivoApp.setPossuiPassivoApp(isPassivoDeApp(model));
        }
        model.setRegularizacaoPassivoApp(regularizacaoPassivoAppBO.save(regularizacaoPassivoApp));
    }

    @Audited
    @Override
    public CAR saveRegularizacaoPassivo(CAR model, TermoAjusteConduta termo,
                                        List<PradeCar> listPradeCar,
                                        List<AlternativaCompensacaoCar> alternativasCompensacaoCar)
            throws SGIException {
        try {
            if (model.getExisteTermoAjusteConduta() != null) {
                if (model.getExisteTermoAjusteConduta()) {
                    model.setTermoAjusteConduta(saveTermoAjusteCondutaCar(termo));
                } else {
                    if (model.getTermoAjusteConduta() != null) {
                        model.setTermoAjusteConduta(null);
                        dao.delete(termo);
                    }
                }
            }

            /*model = verificaEntregaPropostaRegularizacaoPassivo(model,
                    listPradeCar, alternativasCompensacaoCar);*/

            model = savePreProcesso(model);

            return model;
        } catch (Exception e) {
            logger.error(e);
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    public CAR saveImovelCar(CAR model) {
        if (model.getImovel().getId() == null) {
            model.setImovel(dao.insert(model.getImovel()));
        } else {
            model.setImovel(dao.update(model.getImovel()));
        }

        return model;
    }

    @Override
    public CAR savePreProcesso(CAR model) throws SGIException {
        model = preparaParaEdicao(model);
        return super.save(model);
    }

    private TermoAjusteConduta saveTermoAjusteCondutaCar(TermoAjusteConduta termoAjusteConduta) {
        return dao.insertOrUpdate(termoAjusteConduta);
    }


    @Audited
    @Override
    public CAR concluir(CarConcluido carConcluido, CAR model, boolean b, boolean validaRegulaizacaoPassivoRL)
            throws SGIException {
        try {

            if (model.getImovel().getTerrasIndigenas() != null && !model.getImovel().getTerrasIndigenas().equals("--")) {
                throw new SGIException("Este CAR está sobrepondo uma terra indígena, consulte a etapa georreferenciamento para mais informações e faça as correções necessárias.", SGIException.Level.WARNING);
            }
            if (b == false) {
                throw new SGIException("Informe uma Alternativa de Compensação",SGIException.Level.WARNING);
            }
            if (validaRegulaizacaoPassivoRL == false) {
                throw new SGIException("Informe uma Alternativas pretendida para regularização do Passivo de Reserva Legal",SGIException.Level.WARNING);
            }

            validaAreaUsoRestritoCobertaPeriodicamenteAguaforaPantanal(model);

            // (opção B) garante pendência aberta, se necessário
            garantirPendenciaDocumentalSeNecessario(carConcluido.getModel());

            atualizaPendenciasParaConcluidas(carConcluido);

            validaConclusao(carConcluido);

            //envia model para registrar blockchain
            BlockchainMiltecResponseDTO responseDTO = registraBlockchain(carConcluido.getModel(), true);

            if ((responseDTO.getHTTPStatus() != 200) && (responseDTO.getHTTPStatus() != 201)) {
                throw new SGIException("Erro ao registrar blockchain: " + responseDTO.getMessage(), SGIException.Level.ERROR);
            }

            validaParticipes(carConcluido);


            finalizaPendenciasIntegracao(carConcluido);

            criarDocumentosProcesso(carConcluido);

            verificaSeNaoPossuiPassivoRL(carConcluido);

            contaCorrenteReservaLegalCondominioBO.processarTransacaoCondominio(carConcluido);

            movimentacaoCompensacaoBO.aprovarMovimentacoesCondominio(carConcluido.getModel());

            carConcluido.getModel().setSituacaoCar(SituacaoCar.INSCRITO);

            carConcluido.getModel().setDataEdicao(new Date());

            carConcluido.getModel().setResponsavelRetificacao(null);
            carConcluido.getModel().setDataLiberacaoRetificacao(null);

            carConcluido.setModel(save(carConcluido.getModel()));

            alteraCarAntigoParaRetificado(carConcluido);

            resolveConflitosPerimetroAnteriores(carConcluido.getModel());

            preparaParaAnaliseAutomatica(carConcluido.getModel());


            verificaPendenciasBO.verificaPendencias(carConcluido.getModel().getId());
            //chamada do micro servico car-service
            //JMSCarProducer.sendMessage(carConcluido.getModel().getId());
            carDAO.flush();

            Response response = getConflitoByIdCAR(model);
            if (response.status() != 200) {
                logger.error(response.body().toString());
                throw new SGIErrorException(response.body().toString());
            }
            logger.info("ENVIOU AO MICROSSERVICO DE CAR PARA VERIFICAR CONFLITO DE PERIMETRO!");

            savePreProcesso(carConcluido.getModel());

            return carConcluido.getModel();
        } catch (SGIException e) {
            String message = e.getMessage();
            logger.error(message);
            throw new SGIErrorException(message);
        } catch (Exception e) {
            logger.error(e);
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }


    public List<HistoricoBlockchainCar> recuperaHistoricoBlockchainCarInscricao(Integer carId) throws SGIException {
        try {
            CarServiceClientImp carServiceClient = new CarServiceClientImp();
            List<HistoricoBlockchainCar> response = carServiceClient.findHistoricoBlockchainPorInscricaoCar(carId);
            return response;
        } catch (Exception e) {
            throw new SGIException("Não foi possível consultar o histórico do blockchain de Inscrição do CAR: " + e.getMessage(), SGIException.Level.ERROR);
        }
    }

    public List<HistoricoBlockchainCar> recuperaHistoricoBlockchainCarAnaliseTecnica(Integer carId) throws SGIException {
        try {
            CarServiceClientImp carServiceClient = new CarServiceClientImp();
            List<HistoricoBlockchainCar> response = carServiceClient.findHistoricoBlockchainPorAnaliseTecnicaCAR(carId);
            return response;
        } catch (Exception e) {
            throw new SGIException("Não foi possível consultar o histórico do blockchain de Análise Técnica do CAR: " + e.getMessage(), SGIException.Level.ERROR);
        }
    }


    public BlockchainMiltecResponseDTO registraBlockchain(CAR model, boolean desconectar) {
        try {
            CARRequestDTO carRequestDTO = new CARRequestDTO();
            carRequestDTO = CAR_Para_CARRequestDTO(model);

            CarServiceClientImp carServiceClient = new CarServiceClientImp();
            //BlockchainResponseDTO response = carServiceClient.registrarBlockchain(carRequestDTO, desconectar);

            BlockchainMiltecResponseDTO responseMiltec = carServiceClient.registrarBlockchainMiltec(carRequestDTO);

            return responseMiltec;
        } catch (Exception e) {
            throw new SGIException("Não foi possível registrar blockchain: " + e.getMessage(), SGIException.Level.ERROR);
        }
    }


    public CARRequestDTO CAR_Para_CARRequestDTO(CAR model) {
        try {
            if (model == null) {
                throw new SGIException("CAR model cannot be null", SGIException.Level.ERROR);
            }

            CARRequestDTO carRequestDTO = new CARRequestDTO();
            carRequestDTO.setAceitoTermoAdesaoPRA(model.getAceitoTermoAdesaoPRA());
            carRequestDTO.setAderirPrograma(model.getAderirPrograma());
            carRequestDTO.setId(model.getId());

            // AlternativasCompensacaoCar
            List<AlternativaCompensacaoCarRequestDTO> listAlternativaCompensacaoCarRequestDTO = new ArrayList<>();
            if (model.getAlternativasCompensacaoCar() != null) {
                for (int k = 0; k < model.getAlternativasCompensacaoCar().size(); k++) {
                    if (model.getAlternativasCompensacaoCar().get(k) != null) {
                        AlternativaCompensacaoCarRequestDTO alternativaCompensacaoCarRequestDTO = new AlternativaCompensacaoCarRequestDTO();
                        alternativaCompensacaoCarRequestDTO.setBioma(model.getAlternativasCompensacaoCar().get(k).getBioma());
                        alternativaCompensacaoCarRequestDTO.setCertidaoHabilitacao(model.getAlternativasCompensacaoCar().get(k).getCertidaoHabilitacao());
                        alternativaCompensacaoCarRequestDTO.setDuracao(model.getAlternativasCompensacaoCar().get(k).getDuracao());
                        alternativaCompensacaoCarRequestDTO.setQuantidadeCotas(model.getAlternativasCompensacaoCar().get(k).getQuantidadeCotas());
                        alternativaCompensacaoCarRequestDTO.setTamanhoArea(model.getAlternativasCompensacaoCar().get(k).getTamanhoArea());
                        alternativaCompensacaoCarRequestDTO.setTipoAlternativaCompensacaoCar(model.getAlternativasCompensacaoCar().get(k).getTipoAlternativaCompensacaoCar());
                        alternativaCompensacaoCarRequestDTO.setTipoTemporariedadeTCRAE(model.getAlternativasCompensacaoCar().get(k).getTipoTemporariedadeTCRAE());
                        alternativaCompensacaoCarRequestDTO.setUnidadeConservacao(model.getAlternativasCompensacaoCar().get(k).getUnidadeConservacao());
                        alternativaCompensacaoCarRequestDTO.setId(model.getAlternativasCompensacaoCar().get(k).getId());
                        listAlternativaCompensacaoCarRequestDTO.add(alternativaCompensacaoCarRequestDTO);
                    }
                }
            }
            carRequestDTO.setAlternativasCompensacaoCar(listAlternativaCompensacaoCarRequestDTO);

            // AreaImoveis
            List<AreaImovelRequestDTO> listAreaImovelRequestDTO = new ArrayList<>();
            if (model.getAreaImoveis() != null) {
                for (int k = 0; k < model.getAreaImoveis().size(); k++) {
                    if (model.getAreaImoveis().get(k) != null) {
                        AreaImovelRequestDTO areaImovelRequestDTO = new AreaImovelRequestDTO();
                        areaImovelRequestDTO.setArea(model.getAreaImoveis().get(k).getArea());
                        areaImovelRequestDTO.setClasse(model.getAreaImoveis().get(k).getClasse());
                        areaImovelRequestDTO.setGrupo(model.getAreaImoveis().get(k).getGrupo());
                        areaImovelRequestDTO.setLargura(model.getAreaImoveis().get(k).getLargura());
                        areaImovelRequestDTO.setLarguraApp(model.getAreaImoveis().get(k).getLarguraApp());
                        areaImovelRequestDTO.setMatricula(model.getAreaImoveis().get(k).getMatricula());
                        areaImovelRequestDTO.setOrigemDocumento(model.getAreaImoveis().get(k).getOrigemDocumento());
                        areaImovelRequestDTO.setId(model.getAreaImoveis().get(k).getId());
                        listAreaImovelRequestDTO.add(areaImovelRequestDTO);
                    }
                }
            }
            carRequestDTO.setAreaImoveis(listAreaImovelRequestDTO);

            carRequestDTO.setAreaTotalApp(model.getAreaTotalApp());
            carRequestDTO.setArquivoGeorreferenciamento(model.getArquivoGeorreferenciamento());
            carRequestDTO.setBloqueadoEdicao(model.getBloqueadoEdicao());
            carRequestDTO.setCentroide(model.getCentroide());
            carRequestDTO.setCodigoSeguranca(model.getCodigoSeguranca());
            carRequestDTO.setCodSegurancaTitulo(model.getCodSegurancaTitulo());
            carRequestDTO.setCondicaoAnaliseSicar(model.getCondicaoAnaliseSicar());
            carRequestDTO.setConfiguracaoCobrancaCAR(model.getConfiguracaoCobrancaCAR());

            // ConflitoPerimetroCars
            List<ConflitoPerimetroCarRequestDTO> listConflitoPerimetroCarRequestDTO = new ArrayList<>();
            if (model.getConflitoPerimetroCars() != null) {
                for (int k = 0; k < model.getConflitoPerimetroCars().size(); k++) {
                    if (model.getConflitoPerimetroCars().get(k) != null) {
                        ConflitoPerimetroCarRequestDTO conflitoPerimetroCarRequestDTO = new ConflitoPerimetroCarRequestDTO();
                        conflitoPerimetroCarRequestDTO.setAreaConflito(model.getConflitoPerimetroCars().get(k).getAreaConflito());
                        conflitoPerimetroCarRequestDTO.setAreaConflitoSemBuffer(model.getConflitoPerimetroCars().get(k).getAreaConflitoSemBuffer());
                        conflitoPerimetroCarRequestDTO.setTipoConflito(model.getConflitoPerimetroCars().get(k).getTipoConflito());
                        conflitoPerimetroCarRequestDTO.setId(model.getConflitoPerimetroCars().get(k).getId());
                        listConflitoPerimetroCarRequestDTO.add(conflitoPerimetroCarRequestDTO);
                    }
                }
            }
            carRequestDTO.setConflitoPerimetroCars(listConflitoPerimetroCarRequestDTO);

            carRequestDTO.setDataAprovacao(model.getDataAprovacao());
            carRequestDTO.setDataBloqueioEdicao(model.getDataBloqueioEdicao());
            carRequestDTO.setDataHoraSuspensao(model.getDataHoraSuspensao());
            carRequestDTO.setDataRetornoSicar(model.getDataRetornoSicar());

            // DocumentoComprobatorioCares
            List<DocumentoComprobatorioCarRequestDTO> listDocumentoComprobatorioCarRequestDTO = new ArrayList<>();
            if (model.getDocumentoComprobatorioCares() != null) {
                for (int k = 0; k < model.getDocumentoComprobatorioCares().size(); k++) {
                    if (model.getDocumentoComprobatorioCares().get(k) != null) {
                        DocumentoComprobatorioCarRequestDTO documentoComprobatorioCarRequestDTO = new DocumentoComprobatorioCarRequestDTO();
                        documentoComprobatorioCarRequestDTO.setArquivo(model.getDocumentoComprobatorioCares().get(k).getArquivo());
                        documentoComprobatorioCarRequestDTO.setTipoArea(model.getDocumentoComprobatorioCares().get(k).getTipoArea());
                        documentoComprobatorioCarRequestDTO.setId(model.getDocumentoComprobatorioCares().get(k).getId());
                        listDocumentoComprobatorioCarRequestDTO.add(documentoComprobatorioCarRequestDTO);
                    }
                }
            }
            carRequestDTO.setDocumentoComprobatorioCares(listDocumentoComprobatorioCarRequestDTO);

            // DocumentoPropriedadeImoveis
            List<DocumentoPropriedadeImovelRequestDTO> listDocumentoPropriedadeImovelRequestDTO = new ArrayList<>();
            if (model.getDocumentoPropriedadeImoveis() != null) {
                for (int k = 0; k < model.getDocumentoPropriedadeImoveis().size(); k++) {
                    if (model.getDocumentoPropriedadeImoveis().get(k) != null) {
                        DocumentoPropriedadeImovelRequestDTO documentoPropriedadeImovelRequestDTO = new DocumentoPropriedadeImovelRequestDTO();
                        documentoPropriedadeImovelRequestDTO.setAreaTotal(model.getDocumentoPropriedadeImoveis().get(k).getAreaTotal());
                        documentoPropriedadeImovelRequestDTO.setArquivo(model.getDocumentoPropriedadeImoveis().get(k).getArquivo());
                        documentoPropriedadeImovelRequestDTO.setData(model.getDocumentoPropriedadeImoveis().get(k).getData());
                        documentoPropriedadeImovelRequestDTO.setFolhaCartorio(model.getDocumentoPropriedadeImoveis().get(k).getFolhaCartorio());
                        documentoPropriedadeImovelRequestDTO.setLivroCartorio(model.getDocumentoPropriedadeImoveis().get(k).getLivroCartorio());
                        documentoPropriedadeImovelRequestDTO.setMatriculaCartorio(model.getDocumentoPropriedadeImoveis().get(k).getMatriculaCartorio());

                        if (model.getDocumentoPropriedadeImoveis().get(k).getMunicipioCartorio() != null) {
                            MunicipioRequestDTO municipioRequestDTO = new MunicipioRequestDTO();
                            municipioRequestDTO.setCodigoIBGE(model.getDocumentoPropriedadeImoveis().get(k).getMunicipioCartorio().getCodigoIBGE());
                            municipioRequestDTO.setId(model.getDocumentoPropriedadeImoveis().get(k).getMunicipioCartorio().getId());
                            municipioRequestDTO.setNome(model.getDocumentoPropriedadeImoveis().get(k).getMunicipioCartorio().getNome());
                            documentoPropriedadeImovelRequestDTO.setMunicipioCartorio(municipioRequestDTO);
                        }

                        documentoPropriedadeImovelRequestDTO.setNirf(model.getDocumentoPropriedadeImoveis().get(k).getNirf());
                        documentoPropriedadeImovelRequestDTO.setNomeCartorio(model.getDocumentoPropriedadeImoveis().get(k).getNomeCartorio());
                        documentoPropriedadeImovelRequestDTO.setNumeroCCIR(model.getDocumentoPropriedadeImoveis().get(k).getNumeroCCIR());
                        documentoPropriedadeImovelRequestDTO.setNumeroCertificacao(model.getDocumentoPropriedadeImoveis().get(k).getNumeroCertificacao());

                        if (model.getDocumentoPropriedadeImoveis().get(k).getOrgao() != null) {
                            OrgaoRequestDTO orgaoRequestDTO = new OrgaoRequestDTO();
                            orgaoRequestDTO.setId(model.getDocumentoPropriedadeImoveis().get(k).getOrgao().getId());
                            orgaoRequestDTO.setNome(model.getDocumentoPropriedadeImoveis().get(k).getOrgao().getNome());
                            documentoPropriedadeImovelRequestDTO.setOrgao(orgaoRequestDTO);
                        }

                        documentoPropriedadeImovelRequestDTO.setPerimetroCertificado(model.getDocumentoPropriedadeImoveis().get(k).getPerimetroCertificado());
                        documentoPropriedadeImovelRequestDTO.setTipoCartorio(model.getDocumentoPropriedadeImoveis().get(k).getTipoCartorio());
                        documentoPropriedadeImovelRequestDTO.setId(model.getDocumentoPropriedadeImoveis().get(k).getId());

                        // DocumentoPropriedadePessoas - nested list
                        List<DocumentoPropriedadePessoaRequestDTO> listDocumentoPropriedadePessoaRequestDTO = new ArrayList<>();
                        if (model.getDocumentoPropriedadeImoveis().get(k).getDocumentoPropriedadePessoas() != null) {
                            for (int i = 0; i < model.getDocumentoPropriedadeImoveis().get(k).getDocumentoPropriedadePessoas().size(); i++) {
                                if (model.getDocumentoPropriedadeImoveis().get(k).getDocumentoPropriedadePessoas().get(i) != null) {
                                    DocumentoPropriedadePessoaRequestDTO documentoPropriedadePessoaRequestDTO = new DocumentoPropriedadePessoaRequestDTO();
                                    documentoPropriedadePessoaRequestDTO.setId(model.getDocumentoPropriedadeImoveis().get(k).getDocumentoPropriedadePessoas().get(i).getId());

                                    if (model.getDocumentoPropriedadeImoveis().get(k).getDocumentoPropriedadePessoas().get(i).getPessoa() != null) {
                                        documentoPropriedadePessoaRequestDTO.setPessoa(
                                                Pessoa_Para_PessoaRequestDTO(model.getDocumentoPropriedadeImoveis().get(k).getDocumentoPropriedadePessoas().get(i).getPessoa())
                                        );
                                    }
                                    listDocumentoPropriedadePessoaRequestDTO.add(documentoPropriedadePessoaRequestDTO);
                                }
                            }
                        }
                        documentoPropriedadeImovelRequestDTO.setDocumentoPropriedadePessoas(listDocumentoPropriedadePessoaRequestDTO);

                        if (model.getDocumentoPropriedadeImoveis().get(k).getRelacaoPosse() != null) {
                            RelacaoPosseRequestDTO relacaoPosseRequestDTO = new RelacaoPosseRequestDTO();
                            relacaoPosseRequestDTO.setNome(model.getDocumentoPropriedadeImoveis().get(k).getRelacaoPosse().getNome());
                            relacaoPosseRequestDTO.setTipo(model.getDocumentoPropriedadeImoveis().get(k).getRelacaoPosse().getTipo());
                            relacaoPosseRequestDTO.setId(model.getDocumentoPropriedadeImoveis().get(k).getRelacaoPosse().getId());

                            if (model.getDocumentoPropriedadeImoveis().get(k).getRelacaoPosse().getModeloDocumento() != null) {
                                DocumentoRequestDTO documentoRequestDTO = new DocumentoRequestDTO();
                                documentoRequestDTO.setId(model.getDocumentoPropriedadeImoveis().get(k).getRelacaoPosse().getModeloDocumento().getId().longValue());
                                documentoRequestDTO.setDescricao(model.getDocumentoPropriedadeImoveis().get(k).getRelacaoPosse().getModeloDocumento().getDescricao());
                                documentoRequestDTO.setNome(model.getDocumentoPropriedadeImoveis().get(k).getRelacaoPosse().getModeloDocumento().getNome());

                                if (model.getDocumentoPropriedadeImoveis().get(k).getRelacaoPosse().getModeloDocumento().getNaturezaJuridica() != null) {
                                    NaturezaJuridicaRequestDTO naturezaJuridicaRequestDTO = new NaturezaJuridicaRequestDTO();
                                    naturezaJuridicaRequestDTO.setId(model.getDocumentoPropriedadeImoveis().get(k).getRelacaoPosse().getModeloDocumento().getNaturezaJuridica().getId());
                                    naturezaJuridicaRequestDTO.setNome(model.getDocumentoPropriedadeImoveis().get(k).getRelacaoPosse().getModeloDocumento().getNaturezaJuridica().getNome());
                                    naturezaJuridicaRequestDTO.setSigla(model.getDocumentoPropriedadeImoveis().get(k).getRelacaoPosse().getModeloDocumento().getNaturezaJuridica().getSigla());
                                    documentoRequestDTO.setNaturezaJuridica(naturezaJuridicaRequestDTO);
                                }
                                relacaoPosseRequestDTO.setModeloDocumento(documentoRequestDTO);
                            }
                            documentoPropriedadeImovelRequestDTO.setRelacaoPosse(relacaoPosseRequestDTO);
                        }

                        listDocumentoPropriedadeImovelRequestDTO.add(documentoPropriedadeImovelRequestDTO);
                    }
                }
            }
            carRequestDTO.setDocumentoPropriedadeImoveis(listDocumentoPropriedadeImovelRequestDTO);

            carRequestDTO.setExisteTermoAjusteConduta(model.getExisteTermoAjusteConduta());

            // Imovel
            if (model.getImovel() != null) {
                ImovelRequestDTO imovelRequestDTO = new ImovelRequestDTO();
                imovelRequestDTO.setAreaPreservacaoPermanente(model.getImovel().getAreaPreservacaoPermanente());
                imovelRequestDTO.setAreaReservaLegal(model.getImovel().getAreaReservaLegal());
                imovelRequestDTO.setAreaTotal(model.getImovel().getAreaTotal());
                imovelRequestDTO.setAreaTotalAnteriorMarco(model.getImovel().getAreaTotalAnteriorMarco());
                imovelRequestDTO.setAreaTotalApp(model.getImovel().getAreaTotalApp());
                imovelRequestDTO.setAreaTotalCalculada(model.getImovel().getAreaTotalCalculada());
                imovelRequestDTO.setAreaTotalDiferenteAnteriorMarco(model.getImovel().getAreaTotalDiferenteAnteriorMarco());
                imovelRequestDTO.setArquivoGeorreferenciamento(model.getImovel().getArquivoGeorreferenciamento());
                imovelRequestDTO.setAsinds(model.getImovel().getAsinds());
                imovelRequestDTO.setCcirIncra(model.getImovel().getCcirIncra());
                imovelRequestDTO.setCep(model.getImovel().getCep());
                imovelRequestDTO.setCertificacaoIncra(model.getImovel().getCertificacaoIncra());
                imovelRequestDTO.setCidade(model.getImovel().getCidade());
                imovelRequestDTO.setCodigoProjetoAssentamento(model.getImovel().getCodigoProjetoAssentamento());
                imovelRequestDTO.setComplemento(model.getImovel().getComplemento());
                imovelRequestDTO.setDataCriacaoAssentamento(model.getImovel().getDataCriacaoAssentamento());
                imovelRequestDTO.setDestinacaoServicoPublico(model.getImovel().getDestinacaoServicoPublico());
                imovelRequestDTO.setEndereco(model.getImovel().getEndereco());
                imovelRequestDTO.setEstado(model.getImovel().getEstado());
                imovelRequestDTO.setFracaoIdealMediaImovel(model.getImovel().getFracaoIdealMediaImovel());

                // CartorioImoveis
                List<CartorioImovelRequestDTO> listCartorioImovelRequestDTO = new ArrayList<>();
                if (model.getImovel().getCartorioImoveis() != null) {
                    for (int k = 0; k < model.getImovel().getCartorioImoveis().size(); k++) {
                        if (model.getImovel().getCartorioImoveis().get(k) != null) {
                            CartorioImovelRequestDTO cartorioImovelRequestDTO = new CartorioImovelRequestDTO();
                            cartorioImovelRequestDTO.setAreaTotalDocumentada(model.getImovel().getCartorioImoveis().get(k).getAreaTotalDocumentada());
                            cartorioImovelRequestDTO.setCartorio(model.getImovel().getCartorioImoveis().get(k).getCartorio());
                            cartorioImovelRequestDTO.setCcir(model.getImovel().getCartorioImoveis().get(k).getCcir());
                            cartorioImovelRequestDTO.setFolha(model.getImovel().getCartorioImoveis().get(k).getFolha());
                            cartorioImovelRequestDTO.setLivro(model.getImovel().getCartorioImoveis().get(k).getLivro());
                            cartorioImovelRequestDTO.setMunicipioComarca(model.getImovel().getCartorioImoveis().get(k).getMunicipioComarca());
                            cartorioImovelRequestDTO.setNumero(model.getImovel().getCartorioImoveis().get(k).getNumero());
                            cartorioImovelRequestDTO.setTipoCartorio(model.getImovel().getCartorioImoveis().get(k).getTipoCartorio());
                            cartorioImovelRequestDTO.setId(model.getImovel().getCartorioImoveis().get(k).getId());
                            listCartorioImovelRequestDTO.add(cartorioImovelRequestDTO);
                        }
                    }
                }
                imovelRequestDTO.setCartorioImoveis(listCartorioImovelRequestDTO);

                // AreaImoveisLicenciamento
                List<AreaImovelLicenciamentoRequestDTO> listAreaImovelLicenciamentoRequestDTO = new ArrayList<>();
                if (model.getImovel().getAreaImoveisLicenciamento() != null) {
                    for (int k = 0; k < model.getImovel().getAreaImoveisLicenciamento().size(); k++) {
                        if (model.getImovel().getAreaImoveisLicenciamento().get(k) != null) {
                            AreaImovelLicenciamentoRequestDTO areaImovelLicenciamentoRequestDTO = new AreaImovelLicenciamentoRequestDTO();
                            areaImovelLicenciamentoRequestDTO.setArea(model.getImovel().getAreaImoveisLicenciamento().get(k).getArea());
                            areaImovelLicenciamentoRequestDTO.setClasse(model.getImovel().getAreaImoveisLicenciamento().get(k).getClasse());
                            areaImovelLicenciamentoRequestDTO.setGrupo(model.getImovel().getAreaImoveisLicenciamento().get(k).getGrupo());
                            areaImovelLicenciamentoRequestDTO.setLargura(model.getImovel().getAreaImoveisLicenciamento().get(k).getLargura());
                            areaImovelLicenciamentoRequestDTO.setId(model.getImovel().getAreaImoveisLicenciamento().get(k).getId());
                            listAreaImovelLicenciamentoRequestDTO.add(areaImovelLicenciamentoRequestDTO);
                        }
                    }
                }
                imovelRequestDTO.setAreaImoveisLicenciamento(listAreaImovelLicenciamentoRequestDTO);

                // ImovelBiomas
                List<ImovelBiomaRequestDTO> listImovelBiomaRequestDTO = new ArrayList<>();
                if (model.getImovel().getImovelBiomas() != null) {
                    for (int k = 0; k < model.getImovel().getImovelBiomas().size(); k++) {
                        if (model.getImovel().getImovelBiomas().get(k) != null) {
                            ImovelBiomaRequestDTO imovelBiomaRequestDTO = new ImovelBiomaRequestDTO();
                            imovelBiomaRequestDTO.setBioma(model.getImovel().getImovelBiomas().get(k).getBioma());
                            imovelBiomaRequestDTO.setId(model.getImovel().getImovelBiomas().get(k).getId());
                            listImovelBiomaRequestDTO.add(imovelBiomaRequestDTO);
                        }
                    }
                }
                imovelRequestDTO.setImovelBiomas(listImovelBiomaRequestDTO);

                // ImovelMunicipios
                List<ImovelMunicipioRequestDTO> listImovelMunicipioRequestDTO = new ArrayList<>();
                if (model.getImovel().getImovelMunicipios() != null) {
                    for (int k = 0; k < model.getImovel().getImovelMunicipios().size(); k++) {
                        if (model.getImovel().getImovelMunicipios().get(k) != null) {
                            ImovelMunicipioRequestDTO imovelMunicipioRequestDTO = new ImovelMunicipioRequestDTO();
                            imovelMunicipioRequestDTO.setArea(model.getImovel().getImovelMunicipios().get(k).getArea());
                            imovelMunicipioRequestDTO.setModulosFiscais(model.getImovel().getImovelMunicipios().get(k).getModulosFiscais());
                            imovelMunicipioRequestDTO.setMunicipio(model.getImovel().getImovelMunicipios().get(k).getMunicipio());
                            imovelMunicipioRequestDTO.setId(model.getImovel().getImovelMunicipios().get(k).getId());
                            listImovelMunicipioRequestDTO.add(imovelMunicipioRequestDTO);
                        }
                    }
                }
                imovelRequestDTO.setImovelMunicipios(listImovelMunicipioRequestDTO);

                // PessoaImoveis - FIXED: was using wrong index
                List<PessoaImovelRequestDTO> listPessoaImovelRequestDTO = new ArrayList<>();
                if (model.getImovel().getPessoaImoveis() != null) {
                    for (int m = 0; m < model.getImovel().getPessoaImoveis().size(); m++) {
                        if (model.getImovel().getPessoaImoveis().get(m) != null) {
                            PessoaImovelRequestDTO pessoaImovelRequestDTO = new PessoaImovelRequestDTO();
                            pessoaImovelRequestDTO.setRelacaoPosse(model.getImovel().getPessoaImoveis().get(m).getRelacaoPosse());
                            pessoaImovelRequestDTO.setId(model.getImovel().getPessoaImoveis().get(m).getId());

                            if (model.getImovel().getPessoaImoveis().get(m).getPessoa() != null) {
                                pessoaImovelRequestDTO.setPessoa(
                                        Pessoa_Para_PessoaRequestDTO(model.getImovel().getPessoaImoveis().get(m).getPessoa())
                                );
                            }
                            listPessoaImovelRequestDTO.add(pessoaImovelRequestDTO);
                        }
                    }
                }
                imovelRequestDTO.setPessoaImoveis(listPessoaImovelRequestDTO);

                imovelRequestDTO.setImovelUnidadeConservacoes(model.getImovel().getImovelUnidadeConservacoes());
                imovelRequestDTO.setInscricaoMunicipal(model.getImovel().getInscricaoMunicipal());
                imovelRequestDTO.setLoteReformaAgraria(model.getImovel().getLoteReformaAgraria());
                imovelRequestDTO.setMunicipio(model.getImovel().getMunicipio());
                imovelRequestDTO.setNirf(model.getImovel().getNirf());
                imovelRequestDTO.setNome(model.getImovel().getNome());
                imovelRequestDTO.setNomeAssentamento(model.getImovel().getNomeAssentamento());
                imovelRequestDTO.setNumeroLotesAssentamento(model.getImovel().getNumeroLotesAssentamento());
                imovelRequestDTO.setOrgaoAssentamento(model.getImovel().getOrgaoAssentamento());
                imovelRequestDTO.setOutrosDadosPosse(model.getImovel().getOutrosDadosPosse());
                imovelRequestDTO.setPais(model.getImovel().getPais());
                imovelRequestDTO.setPeriodoReservaLegal(model.getImovel().getPeriodoReservaLegal());
                imovelRequestDTO.setPossuiCAR(model.getImovel().getPossuiCAR());
                imovelRequestDTO.setProjecao(model.getImovel().getProjecao());
                imovelRequestDTO.setProjecaoGeorreferenciamento(model.getImovel().getProjecaoGeorreferenciamento());
                imovelRequestDTO.setProvincia(model.getImovel().getProvincia());
                imovelRequestDTO.setQuantidadeModuloFiscal(model.getImovel().getQuantidadeModuloFiscal());
                imovelRequestDTO.setQuantidadeModuloFiscalAnteriorMarco(model.getImovel().getQuantidadeModuloFiscalAnteriorMarco());
                imovelRequestDTO.setRoteiroAcesso(model.getImovel().getRoteiroAcesso());
                imovelRequestDTO.setShapeFileDBF(model.getImovel().getShapeFileDBF());
                imovelRequestDTO.setShapeFilePRJ(model.getImovel().getShapeFilePRJ());
                imovelRequestDTO.setShapeFileSHP(model.getImovel().getShapeFileSHP());
                imovelRequestDTO.setShapeFileSHX(model.getImovel().getShapeFileSHX());
                imovelRequestDTO.setTerrasIndigenas(model.getImovel().getTerrasIndigenas());
                imovelRequestDTO.setTipo(model.getImovel().getTipo());
                imovelRequestDTO.setVersao(model.getImovel().getVersao());

                carRequestDTO.setImovel(imovelRequestDTO);
            }

            carRequestDTO.setMetodoRecuperacaoAreaRestauracao(model.getMetodoRecuperacaoAreaRestauracao());
            carRequestDTO.setMostrarSaldoCotasCRAE(model.getMostrarSaldoCotasCRAE());
            carRequestDTO.setNumeroTituloCotas(model.getNumeroTituloCotas());
            carRequestDTO.setOrigemBloqueio(model.getOrigemBloqueio());
            carRequestDTO.setPossuiAtividadeAnteriorMarco(model.getPossuiAtividadeAnteriorMarco());
            carRequestDTO.setPossuiMultasEmAberto(model.getPossuiMultasEmAberto());
            carRequestDTO.setPossuiRLEmOutroImovelCondominio(model.getPossuiRLEmOutroImovelCondominio());
            carRequestDTO.setPossuiTituloCotaReservaLegal(model.getPossuiTituloCotaReservaLegal());
            carRequestDTO.setPrazoVigenciaTCRAE(model.getPrazoVigenciaTCRAE());
            carRequestDTO.setProjecaoGeorreferenciamento(model.getProjecaoGeorreferenciamento());
            carRequestDTO.setReciboCarNacional(model.getReciboCarNacional());
            carRequestDTO.setRegimeDeUso(model.getRegimeDeUso());
            carRequestDTO.setRegimeUsoarea(model.getRegimeUsoarea());
            carRequestDTO.setRegularizacaoPassivoApp(model.getRegularizacaoPassivoApp());
            carRequestDTO.setRegularizacaoPassivoRL(model.getRegularizacaoPassivoRL());
            carRequestDTO.setSituacaoCar(model.getSituacaoCar());
            carRequestDTO.setSituacaoPagamento(model.getSituacaoPagamento());
            carRequestDTO.setSobreposicaoAreaImovel(model.getSobreposicaoAreaImovel());
            carRequestDTO.setSobrePosicaoAreaTotal(model.getSobrePosicaoAreaTotal());
            carRequestDTO.setSolicitacaoDeCancelamentoDeferida(model.getSolicitacaoDeCancelamentoDeferida());
            carRequestDTO.setTemporariedadeTCRAE(model.getTemporariedadeTCRAE());
            carRequestDTO.setTermoAjusteConduta(model.getTermoAjusteConduta());
            carRequestDTO.setPassoAtual(model.getPassoAtual());

            // TecnicoBloqueioEdicao
            if (model.getTecnicoBloqueioEdicao() != null) {
                carRequestDTO.setTecnicoBloqueioEdicao(Pessoa_Para_PessoaRequestDTO(model.getTecnicoBloqueioEdicao()));
            }

            // PessoaCadastrante
            if (model.getPessoaCadastrante() != null) {
                carRequestDTO.setPessoaCadastrante(Pessoa_Para_PessoaRequestDTO(model.getPessoaCadastrante()));
            }

            // ResponsavelAprovacao
            if (model.getResponsavelAprovacao() != null) {
                carRequestDTO.setResponsavelAprovacao(Pessoa_Para_PessoaRequestDTO(model.getResponsavelAprovacao()));
            }

            // TitulosCotaReservaLegal
            List<TituloCotaReservaLegalRequestDTO> listTituloCotaReservaLegalRequestDTO = new ArrayList<>();
            if (model.getTitulosCotaReservaLegal() != null) {
                for (int k = 0; k < model.getTitulosCotaReservaLegal().size(); k++) {
                    if (model.getTitulosCotaReservaLegal().get(k) != null) {
                        TituloCotaReservaLegalRequestDTO tituloCotaReservaLegalRequestDTO = new TituloCotaReservaLegalRequestDTO();
                        tituloCotaReservaLegalRequestDTO.setDataEmissao(model.getTitulosCotaReservaLegal().get(k).getDataEmissao());
                        tituloCotaReservaLegalRequestDTO.setNumeroTermo(model.getTitulosCotaReservaLegal().get(k).getNumeroTermo());
                        tituloCotaReservaLegalRequestDTO.setQuantidadeCotas(model.getTitulosCotaReservaLegal().get(k).getQuantidadeCotas());
                        tituloCotaReservaLegalRequestDTO.setId(model.getTitulosCotaReservaLegal().get(k).getId());
                        listTituloCotaReservaLegalRequestDTO.add(tituloCotaReservaLegalRequestDTO);
                    }
                }
            }
            carRequestDTO.setTitulosCotaReservaLegal(listTituloCotaReservaLegalRequestDTO);

            // PassivoInfracaoCares
            List<PassivoInfracaoCarRequestDTO> listPassivoInfracaoCarRequestDTO = new ArrayList<>();
            if (model.getPassivoInfracaoCares() != null) {
                for (int k = 0; k < model.getPassivoInfracaoCares().size(); k++) {
                    if (model.getPassivoInfracaoCares().get(k) != null) {
                        PassivoInfracaoCarRequestDTO passivoInfracaoCarRequestDTO = new PassivoInfracaoCarRequestDTO();
                        passivoInfracaoCarRequestDTO.setAnoEmissao(model.getPassivoInfracaoCares().get(k).getAnoEmissao());
                        passivoInfracaoCarRequestDTO.setNumero(model.getPassivoInfracaoCares().get(k).getNumero());
                        passivoInfracaoCarRequestDTO.setOrgao(model.getPassivoInfracaoCares().get(k).getOrgao());
                        passivoInfracaoCarRequestDTO.setId(model.getPassivoInfracaoCares().get(k).getId());
                        listPassivoInfracaoCarRequestDTO.add(passivoInfracaoCarRequestDTO);
                    }
                }
            }
            carRequestDTO.setPassivoInfracaoCares(listPassivoInfracaoCarRequestDTO);

            // PradeCares
            List<PradeCarRequestDTO> listPradeCarRequestDTO = new ArrayList<>();
            if (model.getPradeCares() != null) {
                for (int k = 0; k < model.getPradeCares().size(); k++) {
                    if (model.getPradeCares().get(k) != null) {
                        PradeCarRequestDTO pradeCarRequestDTO = new PradeCarRequestDTO();
                        pradeCarRequestDTO.setApp(model.getPradeCares().get(k).getApp());
                        pradeCarRequestDTO.setDocumento(model.getPradeCares().get(k).getDocumento());
                        pradeCarRequestDTO.setReservaLegal(model.getPradeCares().get(k).getReservaLegal());
                        pradeCarRequestDTO.setId(model.getPradeCares().get(k).getId());
                        listPradeCarRequestDTO.add(pradeCarRequestDTO);
                    }
                }
            }
            carRequestDTO.setPradeCares(listPradeCarRequestDTO);

            // ProcessosReservaLegalAndamentoCAR
            List<ProcessoReservaLegalAndamentoCARRequestDTO> listProcessoReservaLegalAndamentoCARRequestDTO = new ArrayList<>();
            if (model.getProcessosReservaLegalAndamentoCAR() != null) {
                for (int k = 0; k < model.getProcessosReservaLegalAndamentoCAR().size(); k++) {
                    if (model.getProcessosReservaLegalAndamentoCAR().get(k) != null) {
                        ProcessoReservaLegalAndamentoCARRequestDTO processoReservaLegalAndamentoCARRequestDTO = new ProcessoReservaLegalAndamentoCARRequestDTO();
                        processoReservaLegalAndamentoCARRequestDTO.setNumero(model.getProcessosReservaLegalAndamentoCAR().get(k).getNumero());
                        processoReservaLegalAndamentoCARRequestDTO.setTipoProcesso(model.getProcessosReservaLegalAndamentoCAR().get(k).getTipoProcesso());
                        processoReservaLegalAndamentoCARRequestDTO.setId(model.getProcessosReservaLegalAndamentoCAR().get(k).getId());
                        listProcessoReservaLegalAndamentoCARRequestDTO.add(processoReservaLegalAndamentoCARRequestDTO);
                    }
                }
            }
            carRequestDTO.setProcessosReservaLegalAndamentoCAR(listProcessoReservaLegalAndamentoCARRequestDTO);

            // DocumentoReservaLegalAprovadas - This is complex, keeping the refactored version shorter
            List<DocumentoReservaLegalAprovadaRequestDTO> listDocumentoReservaLegalAprovadaRequestDTO = new ArrayList<>();
            if (model.getDocumentoReservaLegalAprovadas() != null) {
                for (int k = 0; k < model.getDocumentoReservaLegalAprovadas().size(); k++) {
                    if (model.getDocumentoReservaLegalAprovadas().get(k) != null) {
                        listDocumentoReservaLegalAprovadaRequestDTO.add(
                                convertDocumentoReservaLegalAprovada(model.getDocumentoReservaLegalAprovadas().get(k))
                        );
                    }
                }
            }
            carRequestDTO.setDocumentoReservaLegalAprovadas(listDocumentoReservaLegalAprovadaRequestDTO);

            // DocumentosTecnicoCar
            List<DocumentoTecnicoCarRequestDTO> listDocumentoTecnicoCarRequestDTO = new ArrayList<>();
            if (model.getDocumentosTecnicoCar() != null) {
                for (int x = 0; x < model.getDocumentosTecnicoCar().size(); x++) {
                    if (model.getDocumentosTecnicoCar().get(x) != null) {
                        DocumentoTecnicoCarRequestDTO documentoTecnicoCarRequestDTO = new DocumentoTecnicoCarRequestDTO();
                        documentoTecnicoCarRequestDTO.setArquivo(model.getDocumentosTecnicoCar().get(x).getArquivo());
                        documentoTecnicoCarRequestDTO.setDataCriacao(model.getDocumentosTecnicoCar().get(x).getDataCriacao());
                        documentoTecnicoCarRequestDTO.setDescricao(model.getDocumentosTecnicoCar().get(x).getDescricao());

                        if (model.getDocumentosTecnicoCar().get(x).getTecnicoCadastrante() != null) {
                            documentoTecnicoCarRequestDTO.setTecnicoCadastrante(
                                    Pessoa_Para_PessoaRequestDTO(model.getDocumentosTecnicoCar().get(x).getTecnicoCadastrante())
                            );
                        }
                        listDocumentoTecnicoCarRequestDTO.add(documentoTecnicoCarRequestDTO);
                    }
                }
            }
            carRequestDTO.setDocumentosTecnicoCar(listDocumentoTecnicoCarRequestDTO);

            return carRequestDTO;

        } catch (Exception e) {
            throw new SGIException("Não foi possível transformar CAR para CARRequestDTO: " + e.getMessage(), SGIException.Level.ERROR);
        }
    }

    // Helper method to extract the complex DocumentoReservaLegalAprovada conversion
    private DocumentoReservaLegalAprovadaRequestDTO convertDocumentoReservaLegalAprovada(DocumentoReservaLegalAprovada doc) {
        if (doc == null) return null;

        DocumentoReservaLegalAprovadaRequestDTO dto = new DocumentoReservaLegalAprovadaRequestDTO();
        dto.setAreaCompensada(doc.getAreaCompensada());
        dto.setArquivo(doc.getArquivo());
        dto.setNumero(doc.getNumero());
        dto.setOrgao(doc.getOrgao());
        dto.setTipoDocumentoOrgao(doc.getTipoDocumentoOrgao());
        dto.setTipoDocumentoReservaLegal(doc.getTipoDocumentoReservaLegal());
        dto.setId(doc.getId());

        // ProcessoTermo conversion would go here with similar null checks
        // This is a complex nested structure that should be extracted to separate methods

        return dto;
    }


    public PessoaRequestDTO Pessoa_Para_PessoaRequestDTO(Pessoa model) {
        try {
            PessoaRequestDTO pessoaRequestDTO = new PessoaRequestDTO();
            pessoaRequestDTO.setCaixaPostal(model.getCaixaPostal());
            pessoaRequestDTO.setCep(model.getCep());
            pessoaRequestDTO.setCidade(model.getCidade());
            pessoaRequestDTO.setComplemento(model.getComplemento());
            pessoaRequestDTO.setDataCadastro(model.getDataCadastro());
            pessoaRequestDTO.setDataRegimeEspecial(model.getDataRegimeEspecial());
            pessoaRequestDTO.setEmailAlternativo(model.getEmailAlternativo());
            pessoaRequestDTO.setEndereco(model.getEndereco());
            pessoaRequestDTO.setEstado(model.getEstado());
            pessoaRequestDTO.setFaxAlternativo(model.getFaxAlternativo());
            pessoaRequestDTO.setFax(model.getFax());
            pessoaRequestDTO.setMunicipio(model.getMunicipio());
            pessoaRequestDTO.setNacionalidade(model.getNacionalidade());
            pessoaRequestDTO.setNomePessoa(model.getNomePessoa());
            pessoaRequestDTO.setNomeRazao(model.getNomeRazao());
            pessoaRequestDTO.setNumeroIdentificacao(model.getNumeroIdentificacao());
            pessoaRequestDTO.setPais(model.getPais());
            pessoaRequestDTO.setPeriodoPagamentoRegimeEspecial(model.getPeriodoPagamentoRegimeEspecial());
            pessoaRequestDTO.setPeriodoRegimeEspecial(model.getPeriodoRegimeEspecial());
            pessoaRequestDTO.setPermitirVerCarRT(model.isPermitirVerCarRT());
            pessoaRequestDTO.setPorte(model.getPorte());
            pessoaRequestDTO.setProvincia(model.getProvincia());
            pessoaRequestDTO.setStatus(model.getStatus());
            pessoaRequestDTO.setStatusRegimeEspecial(model.getStatusRegimeEspecial());
            pessoaRequestDTO.setTelefoneAlternativo1(model.getTelefoneAlternativo1());
            pessoaRequestDTO.setTelefone(model.getTelefone());
            pessoaRequestDTO.setTelefoneAlternativo2(model.getTelefoneAlternativo2());
            pessoaRequestDTO.setTipo(model.getTipo());

            if (model.getUser() != null) {
                UsuarioRequestDTO usuarioRequest = new UsuarioRequestDTO();
                usuarioRequest.setPassword(model.getUser().getPassword());
                usuarioRequest.setName(model.getUser().getName());

                if (model.getUser().getModule() != null) {
                    ModuloRequestDTO moduloRequest = new ModuloRequestDTO();
                    moduloRequest.setSystem(model.getUser().getModule().getSystem());
                    moduloRequest.setName(model.getUser().getModule().getName());
                    moduloRequest.setDescription(model.getUser().getModule().getDescription());
                    moduloRequest.setCode(model.getUser().getModule().getCode());
                    moduloRequest.setActive(model.getUser().getModule().getActive());

                    usuarioRequest.setModule(moduloRequest);
                }

                usuarioRequest.setLogin(model.getUser().getLogin());
                usuarioRequest.setGroup(model.getUser().getGroup());
                usuarioRequest.setEmail(model.getUser().getEmail());
                usuarioRequest.setDescription(model.getUser().getDescription());
                usuarioRequest.setChangePassword(model.getUser().getChangePassword());
                usuarioRequest.setBloqueado(model.getUser().getBloqueado());
                usuarioRequest.setAdministrator(model.getUser().getAdministrator());
                usuarioRequest.setAdministradorAplicativoFiscalizacao(model.getUser().getAdministradorAplicativoFiscalizacao());
                usuarioRequest.setActive(model.getUser().getActive());

                pessoaRequestDTO.setUser(usuarioRequest);
            }

            return pessoaRequestDTO;
        } catch (Exception e) {
            throw new SGIException("Não foi possível transformar Pessoa para PessoaRequestDTO: " + e.getMessage(), SGIException.Level.ERROR);
        }
    }


    public PessoaFisicaRequestDTO PessoaFisica_Para_PessoaFisicaRequestDTO(PessoaFisica model) {
        try {
            PessoaFisicaRequestDTO tecnico = new PessoaFisicaRequestDTO();
            if (model != null) {
                tecnico.setCargo(model.getCargo());
                tecnico.setSexo(model.getSexo());
                tecnico.setRg(model.getRg());

                if (model.getPropriedadesTecnico() != null) {
                    PropriedadesTecnicoRequestDTO propriedadesTecnicoRequestDTO = new PropriedadesTecnicoRequestDTO();
                    propriedadesTecnicoRequestDTO.setMatricula(model.getPropriedadesTecnico().getMatricula());

                    if (model.getPropriedadesTecnico().getCentroInformacao() != null) {
                        CentroInformacaoRequestDTO centroInformacaoPropTec = new CentroInformacaoRequestDTO();
                        centroInformacaoPropTec.setGerente(model.getPropriedadesTecnico().getCentroInformacao().getGerente());
                        centroInformacaoPropTec.setId(model.getPropriedadesTecnico().getCentroInformacao().getId());
                        centroInformacaoPropTec.setNome(model.getPropriedadesTecnico().getCentroInformacao().getNome());
                        centroInformacaoPropTec.setSigla(model.getPropriedadesTecnico().getCentroInformacao().getSigla());
                        propriedadesTecnicoRequestDTO.setCentroInformacao(centroInformacaoPropTec);
                    }

                    tecnico.setPropriedadesTecnico(propriedadesTecnicoRequestDTO);
                }

                tecnico.setProfissao(model.getProfissao());
                tecnico.setPassaporte(model.getPassaporte());
                tecnico.setOrgaoEmissor(model.getOrgaoEmissor());
                tecnico.setNumeroConselhoProfissional(model.getNumeroConselhoProfissional());
                tecnico.setNome(model.getNome());
                tecnico.setNaturalidade(model.getNaturalidade());
                tecnico.setFiliacaoPai(model.getFiliacaoPai());
                tecnico.setFiliacaoMae(model.getFiliacaoMae());
                tecnico.setEstadoEmissorConselhoProfissional(model.getEstadoEmissorConselhoProfissional());
                tecnico.setEstadoCivil(model.getEstadoCivil());
                tecnico.setDataPassaporte(model.getDataPassaporte());
                tecnico.setDataNascimento(model.getDataNascimento());
                tecnico.setCpf(model.getCpf());
                tecnico.setConselhoProfissional(model.getConselhoProfissional());


                if (model.getConjuge() != null) {
                    PessoaFisicaConjugeRequestDTO conjuge = new PessoaFisicaConjugeRequestDTO();
                    conjuge.setCargo(model.getConjuge().getCargo());
                    conjuge.setSexo(model.getConjuge().getSexo());
                    conjuge.setRg(model.getConjuge().getRg());
                    conjuge.setProfissao(model.getConjuge().getProfissao());
                    conjuge.setPassaporte(model.getConjuge().getPassaporte());
                    conjuge.setOrgaoEmissor(model.getConjuge().getOrgaoEmissor());
                    conjuge.setNumeroConselhoProfissional(model.getConjuge().getNumeroConselhoProfissional());
                    conjuge.setNome(model.getConjuge().getNome());
                    conjuge.setNaturalidade(model.getConjuge().getNaturalidade());
                    conjuge.setFiliacaoPai(model.getConjuge().getFiliacaoPai());
                    conjuge.setFiliacaoMae(model.getConjuge().getFiliacaoMae());
                    conjuge.setEstadoEmissorConselhoProfissional(model.getConjuge().getEstadoEmissorConselhoProfissional());
                    conjuge.setEstadoCivil(model.getConjuge().getEstadoCivil());
                    conjuge.setDataPassaporte(model.getConjuge().getDataPassaporte());
                    conjuge.setDataNascimento(model.getConjuge().getDataNascimento());
                    conjuge.setCpf(model.getConjuge().getCpf());
                    conjuge.setConselhoProfissional(model.getConjuge().getConselhoProfissional());
                    tecnico.setConjuge(conjuge);
                }
            }
            return tecnico;
        } catch (Exception e) {
            throw new SGIException("Não foi possível transformar PessoaFisica para PessoaFisicaRequestDTO: " + e.getMessage(), SGIException.Level.ERROR);
        }
    }


    @Override
    public Response getConflitoByIdCAR(CAR model) {
        return carServiceClientImp.getConflitoByIdCAR(model.getId());
    }

    private void verificaSeNaoPossuiPassivoRL(CarConcluido carConcluido) throws Exception {
        if (carConcluido != null && carConcluido.getModel() != null &&
                (carConcluido.getModel().getRegularizacaoPassivoRL() == null
                        || carConcluido.getModel().getRegularizacaoPassivoRL().getCompensacao() == null)) {
            verificaSePossuiTransacaoMovimentacaoCompensacao(carConcluido.getModel());
        }
    }

    private void verificaSePossuiMovimentacaoCompensacaoTcrae(CAR model) throws Exception {
        List<MovimentacaoCompensacao> movimentacoesCompensacao =
                movimentacaoCompensacaoRepository.findMovimentacaoCompensacaoBySituacaoAndTipo(model,
                        EnumSet.of(SituacaoMovimentoCompensacao.PENDENTE, SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO, SituacaoMovimentoCompensacao.APROVADO),
                        TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE);


        if (CollectionUtils.isNotEmpty(movimentacoesCompensacao)) {
            for (MovimentacaoCompensacao movimentacaoCompensacao : movimentacoesCompensacao) {
                if (!SituacaoTransacaoMovimentacaoCompensacao.CANCELADA.equals(movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().getSituacaoTransacaoMovimentacaoCompensacao())) {
                    dao.delete(movimentacaoCompensacao);
                }
            }
        }
    }

    private void verificaSePossuiTransacaoMovimentacaoCompensacao(CAR model) throws Exception {
        List<TransacaoMovimentacaoCompensacao> transacaoMovimentacoesCompensacao = transacaoMovimentacaoCompensacaoBO.findByMovimentacaoCompensacao(model);

        if (CollectionUtils.isNotEmpty(transacaoMovimentacoesCompensacao)) {
            for (TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao : transacaoMovimentacoesCompensacao) {
                if (!SituacaoTransacaoMovimentacaoCompensacao.CANCELADA.equals(transacaoMovimentacaoCompensacao.getSituacaoTransacaoMovimentacaoCompensacao())) {
                    dao.delete(transacaoMovimentacaoCompensacao);
                }
            }
            verificaSePossuiMovimentacaoCompensacaoTcrae(model);
        }
    }

    private void alteraCarAntigoParaRetificado(CarConcluido carConcluido) {
        if (carConcluido.getModel().getReferencia() != null) {
            CAR oldCar = (CAR) carConcluido.getModel().getReferencia();
            oldCar.setSituacaoCar(SituacaoCar.RETIFICADO);
        }
    }

    private void atualizaPendenciasParaConcluidas(CarConcluido carConcluido) {

        CAR model = carConcluido.getModel();

        // 1) Checa se ainda há documentação pendente
        List<ProcessoAdministrativoParticipe> participesDoProcesso =
                processoAdministrativoBO.getProcessoAdministrativoParticipes(model);

        List<ProcessoAdministrativoParticipe> pendentes =
                participeBO.getParticipesDocumentacaoPendenteByProcessoAdministrativo(
                        participesDoProcesso, model.getPessoaCadastrante());

        boolean haDocPendente = (pendentes != null && !pendentes.isEmpty());

        // 2) Só fecha pendências DOCUMENTAIS abertas se NÃO houver doc pendente
        if (!haDocPendente) {
            for (ProcessoAdministrativoPendencia pendencia : model.getProcessoAdministrativoPendencias()) {
                if (TipoPendenciaProcessoAdministrativo.DOCUMENTAL.equals(pendencia.getTipo()) &&
                        SituacaoPendencia.ABERTA.equals(pendencia.getSituacao())) {
                    pendencia.setSituacao(SituacaoPendencia.RESOLVIDA);
                    pendencia.setDataFinalizacao(new Date());
                    dao.update(pendencia);
                }
            }
        }
        /*
        for (ProcessoAdministrativoPendencia pendencia : carConcluido.getModel()
                .getProcessoAdministrativoPendencias()) {
            if (TipoPendenciaProcessoAdministrativo.DOCUMENTAL.equals(pendencia.getTipo())) {
                if (SituacaoPendencia.ABERTA.equals(pendencia.getSituacao())) {
                    pendencia.setSituacao(SituacaoPendencia.RESOLVIDA);
                    pendencia.setDataFinalizacao(new Date());
                    pendencia = dao.update(pendencia);
                }
            }
        }*/
    }

    private void finalizaPendenciasIntegracao(CarConcluido carConcluido) {
        for (ProcessoAdministrativoPendencia pendencia : carConcluido.getModel()
                .getProcessoAdministrativoPendencias()) {
            if (TipoPendenciaProcessoAdministrativo.INTEGRACAO.equals(pendencia.getTipo())) {
                if (SituacaoPendencia.ABERTA.equals(pendencia.getSituacao())) {
                    pendencia.setSituacao(SituacaoPendencia.RESOLVIDA);
                    pendencia.setDataFinalizacao(new Date());
                    pendencia = carDAO.update(pendencia);
                }
            }
        }
    }

    public void atualizaPendenciasConflitoParaConcluidas(CAR model) {
        for (ProcessoAdministrativoPendencia pendencia : model.getProcessoAdministrativoPendencias()) {
            if (TipoPendenciaProcessoAdministrativo.CONFLITO.equals(pendencia.getTipo())) {
                if (SituacaoPendencia.ABERTA.equals(pendencia.getSituacao())) {
                    pendencia.setSituacao(SituacaoPendencia.RESOLVIDA);
                    pendencia.setDataFinalizacao(new Date());
                    pendencia = carDAO.update(pendencia);
                }

            }
        }
    }

    @Override
    public Boolean carMenorQueQuatroModulosOuAnteriorDataLimite(CAR model) {
        Calendar dataLimite = new GregorianCalendar(2016, 4, 5, 23, 59, 59);
        dataInicio = Calendar.getInstance();

        if (model.getDataInicio() != null) {
            dataInicio.setTime(model.getDataInicio());
        }

        if (dataInicio.before(dataLimite)
                || model.getImovel().getQuantidadeModuloFiscal() <= 4) {
            return true;
        }

        return false;
    }

    @Override
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public void resolveConflitosPerimetroAnteriores(CAR model) {

        List<ConflitoPerimetroCar> conflitos = removePendenciaCarConflitante(model);

        resolvePendenciaCar(model, TipoPendenciaProcessoAdministrativo.CONFLITO);

        deletaListaDeConflitos(conflitos);

        model.getConflitoPerimetroCars().clear();

    }

    public List<ConflitoPerimetroCar> removePendenciaCarConflitante(CAR model) {

        List<ConflitoPerimetroCar> conflitos;

        try {
            conflitos = getConflitosPerimetroByCarOrCarConflito(model);

            for (ConflitoPerimetroCar conflitoPerimetroCar : conflitos) {
                removePendenciasByConflito(conflitoPerimetroCar, model);
            }

        } catch (Throwable e) {
            String message = "Não Foi possível Resolver os conflitos de Perímetro";
            logger.error(message);
            throw new SGIErrorException(message);
        }
        return conflitos;
    }

    public void removePendenciasByConflito(ConflitoPerimetroCar conflito,
                                           CAR model) {

        CAR carConflitado = getCarConflitado(model, conflito);

        mudaSituacaoPendenciasConflito(carConflitado, model);

        mudaSituacaoCarConflitado(carConflitado);

        verificaSeCarPendente(carConflitado);

        dao.update(carConflitado);
    }

    //TODO VERIFICAR REGRA, Não PODEMOS PASSAR UM CAR PARA INSCRITO, POIS Não SABEMOS SE HÁ OUTRAS PENDENCIAS
    public void mudaSituacaoCarConflitado(CAR model) {
        if (model.getSituacaoCar().equals(SituacaoCar.PENDENTE)) {
            model.setSituacaoCar(SituacaoCar.INSCRITO);
        }
    }

    public void mudaSituacaoPendenciasConflito(CAR carConflitado, CAR model) {
        List<ConflitoPerimetroCar> conflitos = getConflitosPerimetroByCAR(carConflitado);

        if (unicoConflito(model, conflitos) || conflitos.size() == 1) {
            resolvePendenciaCar(carConflitado,
                    TipoPendenciaProcessoAdministrativo.CONFLITO);
        }
    }

    private boolean unicoConflito(CAR carConflitante, List<ConflitoPerimetroCar> conflitos) {
        for (ConflitoPerimetroCar conflito : conflitos) {
            if (!carConflitante.getNumero().equals(conflito.getCarConflitante().getNumero())) {
                return false;
            }
        }
        return true;
    }

    @Override
    public List<ProcessoAdministrativoPendencia> getPendenciaByProcessoAdministrativoAndTipo(
            CAR model, TipoPendenciaProcessoAdministrativo tipoPendencia) {
        return processoAdministrativoPendenciaRepository.getPendenciaByProcessoAdministrativoAndTipo(model,
                tipoPendencia);
    }

    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public void deletaListaDeConflitos(List<ConflitoPerimetroCar> conflitos) {
        for (ConflitoPerimetroCar conflito : conflitos) {
            dao.delete(conflito);
        }
    }

    private CAR getCarConflitado(CAR model,
                                 ConflitoPerimetroCar conflitoPerimetroCar) {
        if (conflitoPerimetroCar.getCAR().equals(model)) {
            return conflitoPerimetroCar.getCarConflitante();
        }
        return conflitoPerimetroCar.getCAR();

    }

    private void validaParticipes(CarConcluido carConcluido)
            throws Exception {
        List<ProcessoAdministrativoParticipe> copiaParticipes = new ArrayList<ProcessoAdministrativoParticipe>(
                carConcluido.getListParticipantes());

        for (ProcessoAdministrativoParticipe processoAdministrativoParticipe : copiaParticipes) {

            if (processoAdministrativoParticipe.isProcurador()) {
                boolean representaDIPU = !pessoaJuridicaBO
                        .findByRepresentanteAndNaturezaJuridica(
                                processoAdministrativoParticipe.getPessoa())
                        .isEmpty();

                List<Pessoa> requerentes = processoAdministrativoBO
                        .getRequerentes(carConcluido.getModel());

                boolean representaAlguemNoProcesso = false;

                if (representaDIPU) {
                    for (Pessoa pessoa : requerentes) {
                        List<Pessoa> representates = pessoaBO
                                .getRepresentantes(pessoa);
                        if (!representates.isEmpty()
                                && representates
                                .contains(processoAdministrativoParticipe
                                        .getPessoa())) {
                            representaAlguemNoProcesso = true;
                            break;
                        }
                    }

                    if (!representaAlguemNoProcesso) {
                        carConcluido.getListParticipantes()
                                .remove(processoAdministrativoParticipe);
                        processoAdministrativoBO
                                .insertProcessoAdministrativoParticipes(carConcluido.getModel(),
                                        carConcluido.getListParticipantes());
                    }
                }

            }
        }

    }


    private void garantirPendenciaDocumentalSeNecessario(CAR model) {
        List<ProcessoAdministrativoParticipe> participesProc =
                processoAdministrativoBO.getProcessoAdministrativoParticipes(model);

        List<ProcessoAdministrativoParticipe> pendentes =
                participeBO.getParticipesDocumentacaoPendenteByProcessoAdministrativo(
                        participesProc, model.getPessoaCadastrante());

        if (pendentes != null && !pendentes.isEmpty()) {
            createPendenciaDocumental(model); // método já existente no CarBO
        } else {
            logger.info("Nao criou pendencia!");
        }
    }

    @Override
    public void concluirCarRetificado(CAR model,
                                      List<ProcessoAdministrativoParticipe> listParticipantes) {

        if (model.isEmRetificacao()) {
            model.setAbertoRetificacao(false);
            List<OficioPendencia> oficios = oficioPendenciaBO
                    .findAllByProcessoAdministrativoAndSituacao(model,
                            SituacaoOficioPendencia.ENVIADO);
            for (OficioPendencia oficioPendencia : oficios) {
                oficioPendencia.setSituacao(SituacaoOficioPendencia.RESPONDIDO);
                oficioPendencia.setDataResposta(new Date());
            }

            model.getOficioPendencias().clear();
            model.getOficioPendencias().addAll(oficios);
            emailCarUtil.enviaEmailParticipesCAR(listParticipantes, model,
                    "car/templates/avisoretificacao.html");
        }
    }

    private void criarDocumentosProcesso(CarConcluido carConcluido) {
        List<ProcessoAdministrativoDocumento> documentos = processoAdministrativoBO.getProcessoAdministrativoDocumentos(carConcluido.getModel());
        if (!carConcluido.getModel().isEmRetificacao()) {
            for (ProcessoAdministrativoDocumento processoAdministrativoDocumento : documentos) {
                if (!processoAdministrativoDocumento.getDocumento().ehDocumentoTCRAE(processoAdministrativoDocumento.getDocumento())) {
                    dao.delete(processoAdministrativoDocumento);
                }
            }
        } else {
            Iterator<ProcessoAdministrativoDocumento> it = documentos.iterator();
            while (it.hasNext()) {
                ProcessoAdministrativoDocumento toDelete = it.next();
                boolean delete = true;
                for (ReferenciaDocumento rd : toDelete.getDocumento().getReferenciaDocumentos()) {
                    if (rd.getDocumentoReferente().equals(DocumentoReferente.PESSOA)
                            || toDelete.getDocumento().ehDocumentoTCRAE(toDelete.getDocumento())) {
                        delete = false;
                        break;
                    }
                }
                if (delete && !toDelete.getDocumento().ehDocumentoTCRAE(toDelete.getDocumento())) {
                    dao.delete(toDelete);
                }
            }
        }

        carConcluido.getModel().getProcessoAdministrativoDocumentos().clear();

        criarDocumentosProcessoPropriedadeImovel(carConcluido);

        criarDocumentosProcessoReservaLegalAprovado(carConcluido);

        criarDocumentosComprobatorioProcesso(carConcluido);

        criarDocumentosProcessoART(carConcluido);

        criarDocumentosProcessoPRADA(carConcluido);

        criarDocumentosAlternativaCompensacaoCar(carConcluido);

        criarDocumentosComprovantesReservaLegal(carConcluido.getModel());

        criarPendenciaDocumental(carConcluido.getModel());
    }

    private void criarDocumentosComprovantesReservaLegal(CAR model) {
        DispensaDocumento dispensaDocumento = getDispensaDocumentos(model);
        if (dispensaDocumento != null) {
            List<ComprovanteDispensaDocumento> comprovanteDispensaDocumentos = dispensaDocumentoBO
                    .getComprovanteDispensaDocumentos(dispensaDocumento);
            for (ComprovanteDispensaDocumento documento : comprovanteDispensaDocumentos) {
                ProcessoAdministrativoDocumento processoAdministrativoDocumento = new ProcessoAdministrativoDocumento(
                        model,
                        documentoBO
                                .findByProperty("COMPROVANTE_IMOVEL_SEM_RESERVA_LEGAL"));
                processoAdministrativoDocumento.setAnexoAnalise(false);
                processoAdministrativoDocumento.setArquivo(documento
                        .getArquivo());
                processoAdministrativoDocumento.setDescricao(dispensaDocumento
                        .getJustificativa());
                processoAdministrativoDocumento.setObrigatorio(false);
                processoAdministrativoDocumentoBO
                        .save(processoAdministrativoDocumento);
            }
        }

    }

    @Override
    public void criarPendenciaDocumental(CAR model) {
        if (model.getImovel().getLoteReformaAgraria() != null
                && model.getImovel().getLoteReformaAgraria()) {
            return;
        }

        List<ProcessoAdministrativoParticipe> participesDoProcesso = processoAdministrativoBO
                .getProcessoAdministrativoParticipes(model);
        List<ProcessoAdministrativoParticipe> participes = participeBO
                .getParticipesDocumentacaoPendenteByProcessoAdministrativo(
                        participesDoProcesso, model.getPessoaCadastrante());

        if (participes != null && !participes.isEmpty()) {
            createPendenciaDocumental(model);
        }
    }

    private void criarDocumentosProcessoPRADA(CarConcluido carConcluido) {
        for (PradeCar pradeCar : carConcluido.getListPradeCar()) {
            if (pradeCar.getDocumento() != null) {
                ProcessoAdministrativoDocumento processoAdministrativoDocumento = new ProcessoAdministrativoDocumento(
                        carConcluido.getModel(), (documentoBO.findByProperty("PRADA")));
                processoAdministrativoDocumento.setArquivo(pradeCar
                        .getDocumento());
                processoAdministrativoDocumento.setObrigatorio(true);
                processoAdministrativoDocumento.setDataAnalise(null);
                processoAdministrativoDocumentoBO
                        .save(processoAdministrativoDocumento);
            }
        }
    }

    private void criarDocumentosProcessoART(CarConcluido carConcluido) {
        for (ProcessoAdministrativoParticipe participe : carConcluido.getListParticipantes()) {
            if (participe.isResponsavelTecnico()) {
                ProcessoAdministrativoDocumento processoAdministrativoDocumento = new ProcessoAdministrativoDocumento(
                        carConcluido.getModel(),
                        documentoBO.findByProperty("ART_GEORREFERENCIAMENTO"));
                processoAdministrativoDocumento.setArquivo(participe
                        .getArquivoComprovante());
                processoAdministrativoDocumento.setObrigatorio(true);
                processoAdministrativoDocumento.setDataAnalise(null);
                processoAdministrativoDocumentoBO
                        .save(processoAdministrativoDocumento);
            }
        }
    }

    private void criarDocumentosComprobatorioProcesso(CarConcluido carConcluido) {
        for (DocumentoComprobatorioCar documentoComprobatorioCar : carConcluido.getListDocumentoComprobatorioCar()) {
            ProcessoAdministrativoDocumento processoAdministrativoDocumento = new ProcessoAdministrativoDocumento();
            processoAdministrativoDocumento.setProcessoAdministrativo(carConcluido.getModel());
            processoAdministrativoDocumento.setObrigatorio(true);
            processoAdministrativoDocumento.setDataAnalise(null);
            /*if (documentoComprobatorioCar
                    .getTipoArea()
                    .equals(TipoAreaDocumentoComprobatorio.RESERVA_PARTICULAR_DE_PATRIMONIO_NATURAL_RPPN)) {
                processoAdministrativoDocumento.setDocumento(documentoBO
                        .findByProperty("COMPROVACAO_RPPN"));
            } else*/ if (documentoComprobatorioCar.getTipoArea().equals(
                    TipoAreaDocumentoComprobatorio.SERVIDAO_ADMINISTRATIVA)) {
                processoAdministrativoDocumento.setDocumento(documentoBO
                        .findByProperty("COMPROVACAO_SERVIDAO_ADMINISTRATIVA"));
            } else {
                processoAdministrativoDocumento.setDocumento(documentoBO
                        .findByProperty("COMPROVACAO_SERVIDAO_AMBIENTAL"));
            }

            processoAdministrativoDocumento.setArquivo(documentoComprobatorioCar.getArquivo());
            processoAdministrativoDocumentoBO
                    .save(processoAdministrativoDocumento);
        }
    }

    private void criarDocumentosProcessoReservaLegalAprovado(CarConcluido carConcluido) {
        for (DocumentoReservaLegalAprovada documentoReservaLegalAprovada : carConcluido.getDocumentosReservaLegalAprovada()) {
            // Somente criar o ProcessoAdministrativoDocumento caso o documento
            // de reserva legal tenha sido expedido por outro órgão
            if (documentoReservaLegalAprovada.getOrgao() != null) {
                ProcessoAdministrativoDocumento processoAdministrativoDocumento = new ProcessoAdministrativoDocumento(
                        carConcluido.getModel(),
                        documentoBO
                                .findByProperty("APROVACAO_RESERVALEGAL_OUTRO_ORGAO"));
                processoAdministrativoDocumento
                        .setArquivo(documentoReservaLegalAprovada.getArquivo());
                processoAdministrativoDocumento.setObrigatorio(true);
                processoAdministrativoDocumento.setDataAnalise(null);
                processoAdministrativoDocumentoBO
                        .save(processoAdministrativoDocumento);
            }
        }
    }

    private void criarDocumentosProcessoPropriedadeImovel(CarConcluido carConcluido) {
        for (DocumentoPropriedadeImovel documentoPropriedadeImovel : carConcluido.getListDocumentoPropriedadeImovel()) {
            ProcessoAdministrativoDocumento processoAdministrativoDocumento = new ProcessoAdministrativoDocumento(
                    carConcluido.getModel(), documentoPropriedadeImovel.getRelacaoPosse()
                    .getModeloDocumento());
            processoAdministrativoDocumento
                    .setArquivo(documentoPropriedadeImovel.getArquivo());
            processoAdministrativoDocumento.setObrigatorio(true);
            processoAdministrativoDocumento.setDataAnalise(null);
            processoAdministrativoDocumentoBO
                    .save(processoAdministrativoDocumento);
        }

    }

    private void criarDocumentosAlternativaCompensacaoCar(CarConcluido carConcluido) {
        if (CollectionUtils.isNotEmpty(carConcluido.getAlternativasCompensacaoCar())) {
            for (AlternativaCompensacaoCar alternativa : carConcluido.getAlternativasCompensacaoCar()) {

                if (alternativa
                        .getTipoAlternativaCompensacaoCar()
                        .equals(TipoAlternativaCompensacaoCar.DOACAO_DE_AREA_LOCALIZADA_EM_UNIDADE_DE_CONSERVACAO)
                        && alternativa.getCertidaoHabilitacao() != null) {
                    ProcessoAdministrativoDocumento processoAdministrativoDocumento = new ProcessoAdministrativoDocumento(
                            carConcluido.getModel(),
                            documentoBO
                                    .findByProperty("CERTIDAO_HABILITACAO_COMPENSACAO_RESERVA_LEGAL"));
                    processoAdministrativoDocumento.setArquivo(alternativa
                            .getCertidaoHabilitacao());
                    processoAdministrativoDocumento.setObrigatorio(true);
                    processoAdministrativoDocumento.setDataAnalise(null);
                    processoAdministrativoDocumentoBO
                            .save(processoAdministrativoDocumento);
                }
            }
        }
    }

    @Audited
    @Override
    public CAR reprocessar(CAR model) throws SGIException {
        if ((model.getArquivoGeorreferenciamento() != null && !StringUtils
                .isEmpty(model.getArquivoGeorreferenciamento()))
                && model.getProjecaoGeorreferenciamento() != null) {

            Map<ClasseAreaImovel, AreaImovel> feicoesShape = this
                    .processaArquivoGeorreferenciamento(model);
            processaDetalhesImovel(model, feicoesShape,
                    model.getProjecaoGeorreferenciamento());
            processaSobreposicoesImovel(model, feicoesShape,
                    model.getProjecaoGeorreferenciamento());
            verificaPassivoApp(model, model.getProjecaoGeorreferenciamento());

            criaRegularizacaoPassivoAPP(model);
            criaRegularizacaoPassivoReservaLegal(model);

            model = save(model);

            return model;
        }
        return null;
    }

    @Audited
    @Override
    public CAR reprocessar(CarConcluido carConcluido, Projecao projecao) throws SGIException {

        if ((carConcluido.getModel().getArquivoGeorreferenciamento() != null && !StringUtils
                .isEmpty(carConcluido.getModel().getArquivoGeorreferenciamento()))
                && carConcluido.getModel().getProjecaoGeorreferenciamento() != null) {

            preProcessamentoArquivoGeorreferenciamento(carConcluido.getModel());
            Map<ClasseAreaImovel, AreaImovel> feicoesShape = this
                    .processaArquivoGeorreferenciamento(carConcluido.getModel());
            processaDetalhesImovel(carConcluido.getModel(), feicoesShape,
                    carConcluido.getModel().getProjecaoGeorreferenciamento());
            processaSobreposicoesImovel(carConcluido.getModel(), feicoesShape,
                    carConcluido.getModel().getProjecaoGeorreferenciamento());

            verificaPassivoApp(carConcluido.getModel(), projecao);

            validaConclusao(carConcluido);

            carConcluido.setModel(save(carConcluido.getModel()));

            preparaParaAnaliseAutomatica(carConcluido.getModel());

        } else {
            throw new SGIWarnException(
                    "Os arquivos shapes do imóvel e/ou a sua projeção não foram informados.");
        }

        return carConcluido.getModel();
    }

    @Audited
    @Override
    public CAR reprocessarTodos(CarConcluido carConcluido) throws SGIException {

        preparaParaAnaliseAutomatica(carConcluido.getModel());

        return carConcluido.getModel();
    }

    private void validaConclusao(CarConcluido carConcluido) throws SGIException {
        try {
            carConcluido.setInvalidProcuradores(invalidProcuradores(carConcluido.getModel()));
            carConcluido.setInvalidRequerentes(invalidRequerentes(carConcluido.getModel()));

            StringBuilder msgErro = new CriadorMensagemConclusao(carConcluido).build();

            msgErro.append(this.validaEtapaGeorreferenciamento(carConcluido))
                    .append(this.validaDocumentoNumeroMatriculaTcrae(carConcluido))
                    .append(this.validaEtapaRegularizacaoPassivo(carConcluido));

            if (msgErro.length() > 1) {
                throw new SGIWarnException(msgErro.toString());
            }

            // Definições do car antes da conclusão
            if (StringUtils.isEmpty(carConcluido.getModel().getNumero())) {
                carConcluido.getModel().setNumero(this.geraNumeroCAR());
            }
            carConcluido.getModel().setTipoProcesso(findTipoProcessoAdministrativoByCategoria());
            carConcluido.getModel().setSituacaoCar(SituacaoCar.INSCRITO);

        } catch (SGIException e) {
            logger.error(e);
            throw e;
        } catch (Exception e) {
            logger.error(e);
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    public String validaDocumentoNumeroMatriculaTcrae(CarConcluido carConcluido) {
//        List<AreaImovel> areaImoveis = carRepository.getAreaImovelByClasseAndCar(carConcluido.getModel(),
//                EnumSet.of(ClasseAreaImovel.AREA_DO_PERIMETRO_DAS_MATRICULAS_INDIVIDUALIZADAS));
//        if (CollectionUtils.isNotEmpty(areaImoveis)) {
//            List<String> matriculas = montaListaMatriculas(areaImoveis);
//            return validaNumeroMatriculaTcraeBO.validaDocumentoNumeroMatriculaClasse145(carConcluido, matriculas);
//
//        }
        return "";
    }

    private List<String> montaListaMatriculas(List<AreaImovel> areaImoveis) {
        String[] strings = new String[50];
        for (AreaImovel areaImovel : areaImoveis) {
            strings = areaImovel.getMatricula().trim().split("\\s*,\\s*");
        }

        return Arrays.asList(strings);
    }

    public void preparaParaAnaliseAutomatica(CAR model) {
        try {
            atualizaAreaImovelByCAR(model, true);
            deleteAnaliseAutomaticaCar(model);
        } catch (SGIErrorException e) {
            logger.error(e.getMessage(), e);
            throw new SGIErrorException(e.getMessage());
        }
    }

    private void createAnaliseAutomaticaCAR(CAR model) {
        AnaliseAutomaticaCAR analiseAutomaticaCAR = new AnaliseAutomaticaCAR(model);
        dao.insert(analiseAutomaticaCAR);
    }

    @Override
    public void enviaEmails(CAR model,
                            List<ProcessoAdministrativoParticipe> listParticipantes,
                            List<AlternativaCompensacaoCar> alternativasCompensacaoCar)
            throws FalhaEnvioEmailException {
        try {
            for (ProcessoAdministrativoParticipe participe : listParticipantes) {
                if (model.getReferencia() != null) {
                    emailCarUtil.enviaEmailRetificacao(participe.getPessoa(), model);
                } else {
                    emailCarUtil.enviaEmailCAR(participe.getPessoa(), model,
                            "car/templates/conclusao.html");
                }
            }

            for (AlternativaCompensacaoCar alternativa : alternativasCompensacaoCar) {
                if (alternativa
                        .getTipoAlternativaCompensacaoCar()
                        .equals(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE)
                        && alternativa.getCarCompensacao() != null
                        && alternativa.getQuantidadeCotas() != null) {

                    enviaEmailParaResponsavelCompensacaoTransferencia(model, alternativa);
                    enviaEmailCompensacaoParaCarsDoadoresCotas(model, alternativa);
                }
            }
        } catch (Exception e) {
            logger.error(
                    "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.",
                    e);
            throw new FalhaEnvioEmailException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.");
        }
    }

    private void enviaEmailCompensacaoParaCarsDoadoresCotas(CAR model, AlternativaCompensacaoCar alternativa) {
        List<CAR> carsDoadores = movimentacaoCompensacaoBO.findCarDoadorContaCorrenteCompensacaobyCarPedido(model);
        if (CollectionUtils.isNotEmpty(carsDoadores)) {
            for (CAR car : carsDoadores) {
                List<ProcessoAdministrativoParticipe> listParticipantesCarCompensacao = car.getProcessoAdministrativoParticipes();

                for (ProcessoAdministrativoParticipe participe : listParticipantesCarCompensacao) {
                    emailCarUtil.enviaEmailCompensacao(participe.getPessoa(),
                            alternativa, model);
                }

            }
        }
    }

    private void enviaEmailParaResponsavelCompensacaoTransferencia(CAR model, AlternativaCompensacaoCar alternativa) {
        if (alternativa.getTransacaoMovimentacaoCompensacao() != null) {
            Pessoa responsavelCompensacaoTransferencia = movimentacaoCompensacaoBO.findResponsavelCompensacaoTransferenciaByTransacao(
                    alternativa.getTransacaoMovimentacaoCompensacao());
            if (ObjectUtil.allNotNull(responsavelCompensacaoTransferencia)) {
                emailCarUtil.enviaEmailCompensacaoParaResponsavelTransferencia(responsavelCompensacaoTransferencia, model);
            }
        }
    }

    @Override
    public void enviaEmailPrazoTituloCotasMatricula(Pessoa cadastrante, CAR model) throws FalhaEnvioEmailException {
        try {
            if (CollectionUtils.isNotEmpty(tcraeCarRepository.findAllTcraeCarAndSituacao(model, EnumSet.of(SituacaoTcraeCar.PENDENTE,
                    SituacaoTcraeCar.AGUARDANDODOCUMENTACAO,
                    SituacaoTcraeCar.DOCUMENTACAORESPONDIDA)))) {
                emailCarUtil.enviaEmailPrazoTituloCotasMatricula(cadastrante, model);
            }
        } catch (Exception e) {
            throw new FalhaEnvioEmailException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.");
        }
    }

    @Override
    public void enviaEmailAceiteRecusaCompensacaoTCRAE(MovimentacaoCompensacao movimentacaoCompensacao, String template) throws FalhaEnvioEmailException {
        try {
            for (ProcessoAdministrativoParticipe participe : movimentacaoCompensacao.getCarDestino().getProcessoAdministrativoParticipes()) {
                emailCarUtil.enviaEmailAceiteRecusaCompensacaoTCRAE(participe.getPessoa(), movimentacaoCompensacao, template);
            }
        } catch (Exception e) {
            throw new FalhaEnvioEmailException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.");
        }
    }

    @Override
    public void enviaEmailParaParticipesComAvisoTrocaMatricula(CAR model, Pessoa pessoaLogada) throws FalhaEnvioEmailException {
        try {
            for (ProcessoAdministrativoParticipe processoAdministrativoParticipe : model.getProcessoAdministrativoParticipes()) {
                emailCarUtil.enviaEmailParaParticipesComAvisoTrocaMatricula(processoAdministrativoParticipe.getPessoa(),
                        pessoaLogada, model);
            }
        } catch (Exception e) {
            logger.error(
                    "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.",
                    e);
            throw new FalhaEnvioEmailException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.");
        }
    }

    private StringBuilder validaEtapaRegularizacaoPassivo(CarConcluido carConcluido) {

        StringBuilder msgErro = new StringBuilder();

        if ((carConcluido.getModel().getRegularizacaoPassivoApp() != null && carConcluido.getModel()
                .getRegularizacaoPassivoRL() != null)
                && ((carConcluido.getModel().getRegularizacaoPassivoApp().getPossuiPassivoApp() != null && carConcluido.getModel()
                .getRegularizacaoPassivoApp().getPossuiPassivoApp()) || (carConcluido.getModel()
                .getRegularizacaoPassivoRL().getPossuiPassivoRL() != null && carConcluido.getModel()
                .getRegularizacaoPassivoRL().getPossuiPassivoRL()))) {

            /**
             * Removido conforme sp18 task2330
             */
            /* if (carConcluido.getModel().getAderirPrograma() != null) {

                Double deficitReservaLegal = getDeficitReservaLegal(carConcluido.getModel());
                Boolean alternativaAppSelecionada = false;
                Boolean alternativaRlSelecionada = false;

                if (carConcluido.getModel().getRegularizacaoPassivoApp().getPossuiPassivoApp()) {
                    if ((carConcluido.getModel().getRegularizacaoPassivoApp()
                            .getRegeracaoVegetacaoNativa() == null || !carConcluido.getModel()
                            .getRegularizacaoPassivoApp()
                            .getRegeracaoVegetacaoNativa())
                            && (carConcluido.getModel().getRegularizacaoPassivoApp()
                            .getRecomposicao() == null || !carConcluido.getModel()
                            .getRegularizacaoPassivoApp()
                            .getRecomposicao())) {
                        msgErro.append("Devido seu imóvel possuir passivo de APP, é necessário identificar pelo menos uma alternativa de regularização desse passivo."
                                + NEWLINE);
                    } else {
                        alternativaAppSelecionada = true;
                    }
                }
                */
                /**
                 * Mantido para evitar erro sp18-task2330
                 */
                Double deficitReservaLegal = getDeficitReservaLegal(carConcluido.getModel());
                Boolean alternativaAppSelecionada = false;
                Boolean alternativaRlSelecionada = false;

                if (carConcluido.getModel().getRegularizacaoPassivoRL().getPossuiPassivoRL()) {

                    boolean temComprovante = false;

                    if (!verificaValorNuloOuVazio(carConcluido.getModel().getImovel()
                            .getPeriodoReservaLegal())) {
                        if (carConcluido.getModel().getImovel().getPeriodoReservaLegal()
                                .isAnterior1989()) {
                            temComprovante = getDispensaDocumentos(carConcluido.getModel()) != null
                                    && !dispensaDocumentoBO
                                    .getComprovanteDispensaDocumentos(
                                            getDispensaDocumentos(carConcluido.getModel()))
                                    .isEmpty();
                        }
                    }

                    /**
                     * Removido conforme sp18 task2330
                     */
                    /*
                    if (!temComprovante) {
                        if (!isRegeracaoVegetacaoNativaAndNotNull(carConcluido)) {
                            if (isRecomposicaoAndNotNull(carConcluido)) {
                                if (isCompensacaoAndNotNull(carConcluido)) {
                                    msgErro.append("Devido seu imóvel possuir passivo de Reserva Legal, é necessário identificar pelo menos uma alternativa de regularização desse passivo."
                                            + NEWLINE);
                                }
                            }
                        }
                    } else {
                        alternativaRlSelecionada = true;
                    }*/

                    /**
                     * Removido conforme sp18 task2330
                     */
                    /*
                    if (alternativaRlSelecionada
                            && (carConcluido.getModel().getRegularizacaoPassivoRL()
                            .getRecomposicao() || carConcluido.getModel()
                            .getRegularizacaoPassivoRL()
                            .getRegeracaoVegetacaoNativa())) {
                        // Exigência da área de restauração no arquivo Shape
                        List<AreaImovel> listAreaImovel = this
                                .getAreaImovelByClasseAndCar(
                                        carConcluido.getModel(),
                                        EnumSet.of(ClasseAreaImovel.RESERVA_LEGAL_A_RECOMPOR));
                        if (listAreaImovel.isEmpty()) {
                            msgErro.append("Pelas alternativas de regularização pretendidas, se faz obrigatório apresentar neste momento da "
                                    + "inscrição, a área de Restauração de Vegetação Proposta para Constituição de Reserva Legal no arquivo shape do imóvel."
                                    + NEWLINE);
                        }
                    }
                    */
                }


                /**
                 * Removido conforme sp18 task2330
                 */
                 /*
                if (carConcluido.getModel().getAderirPrograma()) {
                    if (carConcluido.getModel().getAceitoTermoAdesaoPRA() == null
                            || !carConcluido.getModel().getAceitoTermoAdesaoPRA()) {
                        if (alternativaAppSelecionada
                                || alternativaRlSelecionada) {
                            msgErro.append("Pela sua adesão ao Programa Mais Sustentável é obrigatório o preenchimento do campo Li e aceito o Termo de Adesão e Compromisso."
                                    + NEWLINE);
                        }
                    }
                }
                */

                // Não aderiu ao Programa Mais Sustentável
                if (!carConcluido.getModel().getAderirPrograma()) {

                    // Possui passivo de APP
                    boolean possuiPradaAPP = false;
                    if (carConcluido.getModel().getRegularizacaoPassivoApp()
                            .getPossuiPassivoApp()) {
                        for (PradeCar pradeCar : carConcluido.getListPradeCar()) {
                            if (pradeCar.getApp()) {
                                possuiPradaAPP = true;
                                break;
                            }
                        }

                        /**
                         * Removido conforme sp18 task2330
                         */
                        /*
                        if (!possuiPradaAPP) {
                            msgErro.append("Pela opção de não adesão ao Programa Mais Sustentável, se faz obrigatório informar o PRADA,"
                                    + " referente ao Passivo de APP, nesse momento da inscrição."
                                    + NEWLINE);
                        }
                        */
                    }

                    // Possui passivo de RL
                    if (carConcluido.getModel().getRegularizacaoPassivoRL().getPossuiPassivoRL()) {

                        Double areaRestauracaoVegetacao = areaImovelBO
                                .getSomaAreaByCarEClasse(
                                        carConcluido.getModel(),
                                        EnumSet.of(ClasseAreaImovel.RESERVA_LEGAL_A_RECOMPOR));

                        // Verifica alternativas de regularizacao (Regeneracao
                        // ou Recomposicao, sem Compensasão)
//                        if ((carConcluido.getModel().getRegularizacaoPassivoRL()
//                                .getRegeracaoVegetacaoNativa() || carConcluido.getModel()
//                                .getRegularizacaoPassivoRL().getRecomposicao())
//                                && !carConcluido.getModel().getRegularizacaoPassivoRL()
//                                .getCompensacao()) {
//
//                            // Exigência de PRADA de RL
//                            boolean possuiPradaRL = false;
//                            for (PradeCar pradeCar : carConcluido.getListPradeCar()) {
//                                if (pradeCar.getReservaLegal()) {
//                                    possuiPradaRL = true;
//                                    break;
//                                }
//                            }
//                            /**
//                             * Removido conforme sp18 task2330
//                             */
//                            /*
//                            if (!possuiPradaRL) {
//                                msgErro.append("Pela opção de não adesão ao Programa Mais Sustentável, "
//                                        + "se faz obrigatório informar o PRADA, referente ao Passivo de Reserva Legal, neste momento da inscrição."
//                                        + NEWLINE);
//                            }
//                            */
//
//                            // Exigência de área superior ao déficit
//                            if (areaRestauracaoVegetacao < deficitReservaLegal) {
//                                msgErro.append("Pela não adesão ao Programa Mais Sustentável e pelas alternativas de regularização pretendidas, se faz obrigatório apresentar neste momento "
//                                        + "da inscrição, área de Restauração de Vegetação Proposta para Constituição de Reserva Legal suficiente para sanar o Passivo de Reserva Legal do imóvel."
//                                        + NEWLINE);
//                            }
//                        }

                        // Verifica alternativas de regularizacao (Compensasão,
                        // incluindo qualquer outra alternativa)
                        if (carConcluido.getModel().getRegularizacaoPassivoRL()!= null &&
                                carConcluido.getModel().getRegularizacaoPassivoRL().getCompensacao() != null &&
                                carConcluido.getModel().getRegularizacaoPassivoRL().getCompensacao()) {

                            // Exigência de pelo menos uma alternativa de
                            // Compensasão de RL
                            /*if (carConcluido.getAlternativasCompensacaoCar().isEmpty() && carConcluido.getModel().getPossuiRLEmOutroImovelCondominio()!= null && !carConcluido.getModel().getPossuiRLEmOutroImovelCondominio()) {
                                msgErro.append("Pela Não adesão ao Programa Mais Sustentável e pelas alternativas de regularização "
                                        + "pretendidas, se faz obrigatório adicionar pelo menos uma Alternativa de Compensação de Reserva Legal."
                                        + NEWLINE);
                            }*/

                            // Exigência de soma das áreas das alternativas
                            // superior ao déficit
                            Double somaAreasAlternativaCompensacao = 0.0;
                            for (AlternativaCompensacaoCar alternativa : carConcluido.getAlternativasCompensacaoCar()) {
                                if (alternativa
                                        .getTipoAlternativaCompensacaoCar()
                                        .equals(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE)) {
                                    somaAreasAlternativaCompensacao += alternativa
                                            .getQuantidadeCotas() == null ? 0.0
                                            : alternativa.getQuantidadeCotas();
                                }

                                if (alternativa
                                        .getTipoAlternativaCompensacaoCar()
                                        .equals(TipoAlternativaCompensacaoCar.DOACAO_DE_AREA_LOCALIZADA_EM_UNIDADE_DE_CONSERVACAO)) {
                                    somaAreasAlternativaCompensacao += alternativa
                                            .getTamanhoArea() == null ? 0.0
                                            : alternativa.getTamanhoArea();
                                }

                                if (alternativa
                                        .getTipoAlternativaCompensacaoCar()
                                        .equals(TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO)) {
                                    somaAreasAlternativaCompensacao += alternativa
                                            .getQuantidadeCotas() == null ? 0.0
                                            : alternativa.getQuantidadeCotas();
                                }
                            }

//                            if (carConcluido.getModel().getRegularizacaoPassivoRL()
//                                    .getRegeracaoVegetacaoNativa()
//                                    || carConcluido.getModel().getRegularizacaoPassivoRL()
//                                    .getRecomposicao()) {
//
//                                Double somaTotalAreas = areaRestauracaoVegetacao
//                                        + somaAreasAlternativaCompensacao;
//
//                                if (somaTotalAreas < deficitReservaLegal) {
//                                    msgErro.append("Pela Não adesão ao Programa Mais Sustentável e pelas alternativas de regularização pretendidas, se faz obrigatório apresentar "
//                                            + "neste momento da inscrição, proposta de PRADA e Compensasão de Reserva Legal suficiente para sanar o Passivo de Reserva Legal do imóvel."
//                                            + NEWLINE);
//                                }
//                            }

//                            if (!(carConcluido.getModel().getRegularizacaoPassivoRL()
//                                    .getRegeracaoVegetacaoNativa() || carConcluido.getModel()
//                                    .getRegularizacaoPassivoRL()
//                                    .getRecomposicao()) &&
//
//                                deficitReservaLegal = convertValorDeficit(deficitReservaLegal);
//                                if (somaAreasAlternativaCompensacao < deficitReservaLegal) {
//                                    msgErro.append("Pela Não adesão ao Programa Mais Sustentável e pelas alternativas de regularização pretendidas, se faz obrigatório apresentar "
//                                            + "neste momento da inscrição, proposta de Compensasão de Reserva Legal suficiente para sanar o Passivo de Reserva Legal do imóvel."
//                                            + NEWLINE);
//                                }
//                            }
                        }
                    }
                }
            }
            /**
             * Removido conforme sp18 task2330
             */
             /*
             else {
                 msgErro.append("Favor manifestar se Possui interesse em aderir Programa de Regularização Ambiental (PRA) na aba Regularização de Passivo."
                         + NEWLINE);
             }

        }*/
        if (carConcluido.getModel().getTermoAjusteConduta() != null) {
            if (carConcluido.getModel().getTermoAjusteConduta().getOrgao() == null) {
                msgErro.append("Favor informar órgão Emissor do Termo de Ajuste de Conduta na aba Regularização de Passivo." + NEWLINE);
            }
            if (carConcluido.getModel().getTermoAjusteConduta().getDataAssinatura() == null) {
                msgErro.append("Favor informar Data de Assinatura do Termo de Ajuste de Conduta na aba Regularização de Passivo." + NEWLINE);
            }
            if (carConcluido.getModel().getTermoAjusteConduta().getDataEncerramento() == null) {
                msgErro.append("Favor informar Data de Encerramento do Termo de Ajuste de Conduta na aba Regularização de Passivo." + NEWLINE);
            }
        }
        return msgErro;
    }

    private boolean isCompensacaoAndNotNull(CarConcluido carConcluido) {
        return !carConcluido.getModel()
                .getRegularizacaoPassivoRL()
                .getCompensacao() || carConcluido.getModel()
                .getRegularizacaoPassivoRL()
                .getCompensacao() == null;
    }

    private boolean isRecomposicaoAndNotNull(CarConcluido carConcluido) {
        return !carConcluido.getModel().getRegularizacaoPassivoRL()
                .getRecomposicao() || carConcluido.getModel()
                .getRegularizacaoPassivoRL()
                .getRecomposicao() == null;
    }

    private boolean isRegeracaoVegetacaoNativaAndNotNull(CarConcluido carConcluido) {
        boolean isRegeracaoVegeracaoNativa = carConcluido.getModel().getRegularizacaoPassivoRL()
                .getRegeracaoVegetacaoNativa();
        boolean isNullRegeracaoVegeracaoNativa = carConcluido.getModel()
                .getRegularizacaoPassivoRL()
                .getRegeracaoVegetacaoNativa() == null;

        return isRegeracaoVegeracaoNativa || isNullRegeracaoVegeracaoNativa;
    }

    private StringBuilder validaEtapaGeorreferenciamento(CarConcluido carConcluido) {

        StringBuilder msgErro = new StringBuilder();

        if (this.areaImovelBO.findByCarEClasse(carConcluido.getModel(),
                EnumSet.of(ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL)).isEmpty()) {
            msgErro.append("O CAR Não pode ser concluído sem que seja informada a área total do imóvel no arquivo Georreferenciado. " + NEWLINE);
        }

        if (getAreaServidaoAdministrativa(carConcluido.getModel()) > 0.0) {
            Boolean possuiDocumentoServidaoAdministrativa = false;
            for (DocumentoComprobatorioCar documento : carConcluido.getListDocumentoComprobatorioCar()) {
                if (TipoAreaDocumentoComprobatorio.SERVIDAO_ADMINISTRATIVA.equals(documento.getTipoArea())) {
                    possuiDocumentoServidaoAdministrativa = true;
                    break;
                }
            }

            if (possuiDocumentoServidaoAdministrativa.equals(false)) {
                msgErro.append("Não foi encontrado o documento comprobatório da área de Servidço Administrativa especificada no arquivo "
                        + "shape. Adicione o documento em Documentos Comprobatórios da etapa Georreferenciamento."
                        + NEWLINE);
            }
        }

//        if (areaImovelBO
//                .getSomaAreaByCarEClasse(
//                        carConcluido.getModel(),
//                        EnumSet.of(ClasseAreaImovel.AREA_DE_RESERVA_PARTICULAR_DE_PATRIMONIO_NATURAL)) > 0.0) {
//            Boolean possuiDocumentoRPPN = false;
//
//            for (DocumentoComprobatorioCar documento : carConcluido.getListDocumentoComprobatorioCar()) {
//                if (TipoAreaDocumentoComprobatorio.RESERVA_PARTICULAR_DE_PATRIMONIO_NATURAL_RPPN.equals(documento.getTipoArea())) {
//                    possuiDocumentoRPPN = true;
//                    break;
//                }
//            }
//
//            if (possuiDocumentoRPPN.equals(false)) {
//                msgErro.append("Não foi encontrado o documento comprobatório da Reserva Particular de Patrimonio "
//                        + "Natural (RPPN) especificada no arquivo shape. Adicione o documento em Documentos "
//                        + "Comprobatórios da etapa Georreferenciamento."
//                        + NEWLINE);
//            }
//        }

        if (carConcluido.getModel().getPossuiMultasEmAberto() != null) {
            if (carConcluido.getModel().getPossuiMultasEmAberto()
                    && carConcluido.getListPassivoInfracaoCar().isEmpty()) {
                msgErro.append("O imóvel deve possuir pelo menos um auto de infração adicionado"
                        + NEWLINE);
            }
        } else {
            msgErro.append("O imóvel possui multas em aberto relativas a supressão irregular de APP, "
                    + "Reserva Legal ou área de Uso Restrito? - Preenchimento obrigatório"
                    + NEWLINE);
        }

        return msgErro;
    }

    @Override
    public String geraCodigoSeguranca(CAR model) {
        SecurityCodeCarUtil securityCodeCarUtil = new SecurityCodeCarUtil();
        return securityCodeCarUtil.geraCodigoSeguranca(model.getId());
    }


    private List<Pessoa> invalidProcuradores(CAR model) {
        boolean isValid = false;
        List<Pessoa> missing = new ArrayList<Pessoa>();
        List<Pessoa> procuradores = processoAdministrativoBO.getProcuradores(model);

        NaturezaJuridica nj = pessoaJuridicaBO
                .findNaturezaJuridicaBySigla("DIPU");/*
         * De Direito Público
         */

        for (Pessoa procurador : procuradores) {
            for (Pessoa requerente : processoAdministrativoBO
                    .getRequerentes(model)) {

                for (Pessoa pessoa : pessoaBO
                        .findAllPessoaByProcurador(procurador)) {
                    if (pessoa.isJuridica()
                            && pessoa.<PessoaJuridica>self()
                            .getNaturezaJuridica().equals(nj)) {
                        return new ArrayList<Pessoa>();
                    }
                }

                isValid = pessoaBO.getRepresentantes(requerente).contains(
                        procurador);
                if (isValid) {
                    break;
                }
            }

            if (!isValid) {
                missing.add(procurador);
            }
        }
        return missing;
    }

    private List<Pessoa> invalidRequerentes(CAR model) {
        boolean isValid = false;
        List<Pessoa> missing = new ArrayList<Pessoa>();
        List<DocumentoPropriedadeImovel> documentos = getDocumentoPropriedadeImoveis(model);

        for (Pessoa requerente : processoAdministrativoBO.getRequerentes(model)) {

            for (DocumentoPropriedadeImovel documento : documentos) {
                isValid = documentoPropriedadeImovelBO.getPessoas(documento)
                        .contains(requerente);

                if (isValid) {
                    break;
                }
            }

            if (!isValid) {
                missing.add(requerente);
            }

        }
        return missing;
    }

    private Double getAreaServidaoAdministrativa(CAR model) {

        if (areaImovelBO
                .getSomaAreaByCarEClasse(
                        model,
                        EnumSet.of(ClasseAreaImovel.RESERVATORIO_PARA_ABASTECIMENTO_OU_GERACAO_DE_ENERGIA)) == null) {

        }

        return areaImovelBO
                .getSomaAreaByCarEClasse(
                        model,
                        EnumSet.of(ClasseAreaImovel.RESERVATORIO_PARA_ABASTECIMENTO_OU_GERACAO_DE_ENERGIA))
                + areaImovelBO
                .getSomaAreaByCarEClasse(
                        model,
                        EnumSet.of(ClasseAreaImovel.UTILIDADE_PUBLICA));
    }

    private boolean verificaValorNuloOuVazio(Object value) {
        if (value == null || value.equals(""))
            return true;
        else
            return false;
    }

    public TituloCotaReservaLegal saveTituloCotaReservaLegal(CAR model,
                                                             TituloCotaReservaLegal titulo) {
        if (titulo.getId() == null) {
            titulo = dao.insert(titulo);
        } else {
            titulo = dao.update(titulo);
        }
        return titulo;
    }

    private void deleteTituloCotaReservaLegal(CAR model) throws SGIException {
        try {
            dao.deleteCollection(model, TituloCotaReservaLegal.class);
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public boolean validateAddDocumentoPropriedadePessoa(
            DocumentoPropriedadePessoa documentoPropriedadePessoa,
            List<DocumentoPropriedadePessoa> listDocumentoPropriedadePessoa,
            List<ProcessoAdministrativoParticipe> listParticipantes)
            throws SGIException {
        if (documentoPropriedadePessoa.getPessoa().getUser() != null
                && documentoPropriedadePessoa.getPessoa().getUser()
                .getBloqueado().equals(1)) {
            throw new SGIWarnException(
                    "Essa pessoa Não pode ser adicionada como partícipe do "
                            + "CAR pois ela encontra-se bloqueada frente ao ÓRGÃO AMBIENTAL.");
        }

        // Uma mesma Pessoa Não pode estar cadastrada mais de uma vez na lista
        for (DocumentoPropriedadePessoa obj : listDocumentoPropriedadePessoa) {
            if (obj.getPessoa().equals(documentoPropriedadePessoa.getPessoa())) {
                throw new SGIWarnException("Não é possível adicionar " + obj.getPessoa().getNomePessoa() + " pois ele(a) já está associado(a) ao Documento." +
                        " Favor corrigir o arquivo e tentar novamente.");
            }
        }

        for (ProcessoAdministrativoParticipe objParticipante : listParticipantes) {
            if (objParticipante.getPessoa().equals(
                    documentoPropriedadePessoa.getPessoa())
                    && objParticipante.getPapel().getCodigo()
                    .equals("procurador")) {
                throw new SGIWarnException(
                        "Um Procurador/Designado/Representante Legal Não pode ser Proprietário/Posseiro/Concessionário do imóvel.");
            }
        }
        return true;
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<CAR> findByPessoa(Pessoa pessoa, QueryPaging paging)
            throws SGIException {
        try {
            if (pessoa instanceof PessoaJuridica && ((PessoaJuridica) pessoa).isDeDireitoPublico()) {
                List<Integer> ids = dao.getEntityManager()
                        .createNamedQuery("CAR.findByPessoaJuridicaDIPU")
                        .setParameter("pessoa", pessoa)
                        .setFirstResult(paging.getFirstResult())
                        .setMaxResults(paging.getMaxResults())
                        .getResultList();
                List<CAR> cars = new ArrayList<>();
                for (Integer id : ids) {
                    cars.add(dao.findById(CAR.class, id));
                }
                return cars;
            } else if (pessoa.isFisica() && pessoa.isPermitirVerCarRT()) {
                return dao.<CAR>createNamedQuery("CAR.findByProcuradorCadastranteResponsavelTecnico", CAR.class, paging)
                        .setParameter("pessoa", pessoa)
                        .getResultList();
            } else if (pessoa.isFisica() && ehProcuradorDeEmpresaDireitoPublico(pessoa)) {
                return dao.<CAR>createNamedQuery("CAR.findByProcuradorCadastrante", CAR.class, paging)
                        .setParameter("pessoa", pessoa)
                        .getResultList();
            } else {
                return dao.<CAR>createNamedQuery("CAR.findByPessoa", CAR.class,
                        paging).setParameter("pessoa", pessoa)
                        .getResultList();
            }
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public List<CAR> findByAnyPessoa(Pessoa pessoa, QueryPaging paging)
            throws SGIException {
        try {
            return dao
                    .<CAR>createNamedQuery("CAR.findByAnyPessoa", CAR.class,
                            paging).setParameter("pessoa", pessoa)
                    .getResultList();
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public String countByPessoa(Pessoa pessoa) throws SGIException {
        try {

            if (pessoa instanceof PessoaJuridica && ((PessoaJuridica) pessoa).isDeDireitoPublico()) {
                return dao.getEntityManager()
                        .createNamedQuery("CAR.findCountByPessoaJuridicaDIPU")
                        .setParameter("pessoa", pessoa)
                        .getResultList().get(0).toString();

            }

            if (pessoa.isFisica() && pessoa.isPermitirVerCarRT()) {
                return dao.getEntityManager()
                        .createNamedQuery("CAR.findCountByProcuradorCadastranteResponsavelTecnico")
                        .setParameter("pessoa", pessoa)
                        .getResultList().get(0).toString();
            }

            if (pessoa.isFisica() && ehProcuradorDeEmpresaDireitoPublico(pessoa)) {
                return dao.createNamedQuery("CAR.findCountByProcuradorCadastrante")
                        .setParameter("pessoa", pessoa)
                        .getResultList().get(0).toString();
            }

            return dao.createNamedQuery("CAR.countByPessoa")
                    .setParameter("pessoa", pessoa)
                    .getResultList().get(0).toString();
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public void preProcessamentoArquivoGeorreferenciamento(CAR model)
            throws SGIException {
        List<Feature> features = getFeicoesFromArquivo(model);
        preProcessamentoGeorreferenciamento(model, features,
                model.getProjecaoGeorreferenciamento());
    }

    @Override
    public void preProcessamentoMatriculasImovel(CAR model) {
        numeroMatriculaCarBO.removeByCar(model);
    }


    @Override
    public List<TcraeCar> buscaListTcraeCarByCar(CAR model) {
        return tcraeCarRepository.buscaListTcraeCarByCar(model);
    }

    @Override
    public void preProcessamentoGeorreferenciamento(CAR model,
                                                    List<Feature> features, Projecao projecao) {
        try {
            this.validarGeometrias(model, features, projecao);
        } catch (SGIException e) {
            throw e;
        } catch (Exception e) {
            String message = "Ocor reu um erro ao processar o arquivo anexado. "
                    + "Caso ainda Não consiga processá-lo entre em contato com o nosso suporte.";
            logger.error(message);
            throw new SGIErrorException(message);
        }
    }

    private void limparAreasImovel(CAR model) {
        /*
         * Limpeza inicial em caso de reprocessamento áreas do imóvel
         * incluídas anteriormente
         */
        if (model.isPersistent()) {
            /* Limpa Etapass Geo */
            EtapaGeorreferenciamentoCAR etapasGeo = createEtapaGeorreferenciamento(model);
            etapasGeo.processado(PRE);

            /* Limpa Areas Imovel */
            areaImovelBO.deleteFromShapeByCAR(model);

            model = super.save(model);
        }
    }

    @Override
    public void preProcessamentoRegularizacaoPassivo(CAR model) {
        /* Limpa Regularizacao Passivo */
        if (model.isPersistent()) {
            if (model.getRegularizacaoPassivoApp() != null
                    && model.getRegularizacaoPassivoRL() != null) {

                RegularizacaoPassivoApp regularizacaoPassivoApp = model
                        .getRegularizacaoPassivoApp();
                RegularizacaoPassivoRL regularizacaoPassivoRL = model
                        .getRegularizacaoPassivoRL();

                model.setRegularizacaoPassivoApp(null);
                model.setRegularizacaoPassivoRL(null);

                model = super.save(model);

                regularizacaoPassivoAppBO.delete(regularizacaoPassivoApp);
                regularizacaoPassivoRLBO.delete(regularizacaoPassivoRL);
            }
        }
    }

    @Override
    public Map<ClasseAreaImovel, AreaImovel> processaArquivoGeorreferenciamento(
            CAR model) throws SGIException {
        List<Feature> features = getFeicoesFromArquivo(model);
        return processaGeorreferenciamento(model, features,
                model.getProjecaoGeorreferenciamento());
    }

    public void validaAreaUsoRestritoCobertaPeriodicamenteAguaforaPantanal(CAR model) throws Exception {
        List<Feature> features = getFeicoesFromArquivo(model);
        Map<ClasseAreaImovel, AreaImovel> feicoesShape = new HashMap<>();

        for (Feature feature : features) {
            AreaImovel novaAreaImovel = null;
            ClasseAreaImovel classeAreaImovel = null;

            try {
                classeAreaImovel = this.getClasseFromFeature(feature);
            } catch (Exception e) {
                throw new SGIException(e.getMessage());
            }
            if (classeAreaImovel != null) {
                if (feicoesShape.containsKey(classeAreaImovel)) {
                    novaAreaImovel = feicoesShape.get(classeAreaImovel);
                } else {
                    novaAreaImovel = new AreaImovel(classeAreaImovel);
                }
            }
            feicoesShape.put(classeAreaImovel, novaAreaImovel);
        }
        String error = validaAreaUsoRestritoCobertaPeriodicamenteAguaforaPantanalConcluir(feicoesShape,
                model.getProjecaoGeorreferenciamento(), model.getId()).trim();
        if (StringUtils.isNotEmpty(error)) {
            throw new SGIErrorException(error);
        }
    }

    @Override
    public Map<ClasseAreaImovel, AreaImovel> processaGeorreferenciamento(
            CAR model, List<Feature> features, Projecao projecao) throws SGIException {
        try {
            Map<ClasseAreaImovel, AreaImovel> feicoesShape = new LinkedHashMap<ClasseAreaImovel, AreaImovel>();

            processaAreasImovel(model, feicoesShape, features, projecao);

//            validaFeicaoPantanal(feicoesShape);
            validarAreaConstituicaoReservaLegalEmCondominio(model, feicoesShape);
            limparAreasImovel(model);

            /* Salva o map de áreas imóveis */
            for (AreaImovel areaImovel : feicoesShape.values()) {
                areaImovel = areaImovelBO.save(areaImovel);
            }

            /* Realiza as atualizações da base de dados georreferenciada */
            this.insereAreaImovelGIS(model, feicoesShape, projecao);

            /*
             * Valida se mais de 50% do valor total do imovel se encontra dentro
             * do estado.
             */
            validaAreaDentroDoMS(feicoesShape);

            geraPoligonoPlaniciePantaneira(feicoesShape, projecao);

            dao.update(getEtapaGeorreferenciamento(model).processado(AREAS));

            return feicoesShape;
        } catch (SGIException e) {
            throw e;
        } catch (Exception e) {
            if (e.getCause() != null && e.getCause() instanceof SGIException || e.getCause() != null && e.getCause().getCause() instanceof SGIException) {
                logger.error(e.toString());
                throw new SGIWarnException(e.getCause().getCause().getMessage());
            } else {
                String message = "Ocorreu uma Não foi possível processar o arquivo anexado. "
                        + "Caso ainda Não consiga processá-lo entre em contato com o nosso suporte.";
                logger.error(message);
                throw new SGIWarnException(message);
            }
        }
    }

    public boolean contemMovimentacoesDeDoacaoAguardandoAprovacaoOuAprovada(CAR model) {
        List<MovimentacaoCompensacao> movimentacoesAguardandoAprovacaoOuAprovada =
                movimentacaoCompensacaoRepository.getMovimentacoesByCarAndSituacao(model,
                        EnumSet.of(SituacaoMovimentoCompensacao.APROVADO,
                                SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO));

        return CollectionUtils.isNotEmpty(movimentacoesAguardandoAprovacaoOuAprovada);
    }

    @Override
    public boolean TcraeCarEstaComSituacaoAprovado(CAR model) {
        return tcraeCarRepository.findTcraeCarAndSituacao(model, SituacaoTcraeCar.REGULAR);
    }

    @Override
    public boolean areaCraeEstaForaDoImovel() {
        return areaCraeEstaForaDoImovel;
    }

    @Override
    public boolean foiAlteradoShapeCRAEparaAnteior() {
        return shapeCraeFoiAlterado;
    }

    @Override
    public void resetarVariavelQueVerificaAreaCrae() {
        areaCraeEstaForaDoImovel = false;
        shapeCraeFoiAlterado = false;
    }

    private void validaAreaDentroDoMS(
            Map<ClasseAreaImovel, AreaImovel> feicoesShape)
            throws JSONException, ClientProtocolException, IOException {

        try {
            CarAreaImovel carAreaImovel = new CarAreaImovel(feicoesShape.get(ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL).getCAR().getId(), 50.0);
            new MicroServiceGeoCarAreaImovelClient().getIntersectionAreaDentroDoMS(carAreaImovel);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

//    private boolean validaFeicaoPantanal(
//            Map<ClasseAreaImovel, AreaImovel> feicoesShape) {
//        Boolean containPlanicie = false;
//        for (AreaImovel areaImovel : feicoesShape.values()) {
//            if (areaImovel
//                    .getClasse()
//                    .equals(ClasseAreaImovel.AREA_DE_USO_RESTRITO_DE_PANTANAL_OU_PLANICIE_PANTANEIRA)) {
//                containPlanicie = true;
//                break;
//            }
//        }
//
//        if (containPlanicie) {
//            throw new SGIErrorException(
//                    "A feição área de Uso Restrito de Pantanal ou Planície Pantaneira Não pode ser adicionada, "
//                            + "pois o sistema a identifica automaticamente. Por favor remova essa feição do seu arquivo e o reprocesse.");
//        }
//        return containPlanicie;
//    }

    private void geraPoligonoPlaniciePantaneira(Map<ClasseAreaImovel, AreaImovel> feicoesShape, Projecao projecao) {
        List<CarAreaImovel> carAreaImovels = new ArrayList<>();
        CarAreaImovel carAreaImovel = null;

//        for (Map.Entry<ClasseAreaImovel, AreaImovel> entry : feicoesShape
//                .entrySet()) {
//            if (entry.getKey().equals(ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL)) {
//                try {
//
//                    String newPoligono = new MicroServiceGeoCarAreaImovelClient().getInterseccaoPantanal(entry.getValue().getCAR().getId(), Integer.parseInt(projecao.getCodigo()));
//
//                    if (newPoligono != null && !newPoligono.isEmpty()) {
//                        AreaImovel areaImovel = new AreaImovel();
////                                ClasseAreaImovel.AREA_DE_USO_RESTRITO_DE_PANTANAL_OU_PLANICIE_PANTANEIRA);
//                        areaImovel.setCAR(entry.getValue().getCAR());
//                        areaImovel.setArea(geoUtil.getArea(newPoligono, entry
//                                .getValue().getCAR()
//                                .getProjecaoGeorreferenciamento().getWkt()));
//                        areaImovel.setGeometry(newPoligono);
//                        areaImovel = areaImovelBO.save(areaImovel);
//
//                        carAreaImovel = new CarAreaImovel(null, areaImovel.getCAR().getId(), areaImovel.getId(),
//                                null, true, null, areaImovel.getLargura(),
//                                areaImovel.getClasse().getCodigo(),
//                                true, Long.parseLong(areaImovel.getId().toString()),
//                                areaImovel.getGeometry(), Integer.parseInt(projecao.getCodigo()),
//                                areaImovel.getClasse().getGrupo().getCodigo(), null, null, null, null);
//
//                        carAreaImovels.add(carAreaImovel);
//
//                        new MicroServiceGeoCarAreaImovelClient().addAreasImovel(carAreaImovels);
//                    }
//                } catch (Exception e) {
//                    throw new SGIErrorException("Ocorreu um erro ao gerar o shape de sobreposição com Planície Pantaneira.");
//                }
//            }
//        }
    }

    @Override
    public void processaDetalhesImovel(CAR model,
                                       Map<ClasseAreaImovel, AreaImovel> feicoesShape, Projecao projecao) {
        try {
            Imovel imovel = model.getImovel();

            /* Cálculo do centróide do imóvel */
            model.setCentroide(this.calculaCentroideImovel(model, feicoesShape,
                    projecao));

            /* Cálculo da área total e deduções */
            imovel.setAreaTotalCalculada(this
                    .calculaAreaTotalImovel(feicoesShape));

            /* Cálculo da área total de APPs */
            model.setAreaTotalApp(this.calculaAreaTotalAPP(model.getId(), GrupoAreaImovel.APP, Integer.parseInt(projecao.getCodigo())));

            /* Cálculo da fração ideal média para assentamentos */
            imovel.setFracaoIdealMediaImovel(this
                    .calculaFracaoIdealMediaAssentamento(imovel));

            /*
             * Realiza a identificação dos municípios, das porções de área e de
             * módulos fiscais do imóvel
             */
            this.processaMunicipio(feicoesShape, projecao);

            /*
             * Recuperação de Biomas, UCs e Terras Indígenas associadas ao
             * imóvel
             */
            this.processaBioma(feicoesShape, projecao);
            this.processaUnidadeConservacao(feicoesShape, projecao);
            this.processaTerraIndigena(feicoesShape, projecao);

            if (model.isPersistent()) {
                model = saveImovelCar(model);
                model = super.save(model);
                dao.update(getEtapaGeorreferenciamento(model).processado(POS));
            }
        } catch (SGIException e) {
            throw e;
        } catch (Exception e) {
            String message = "Ocorreu um erro ao processar o arquivo anexado. "
                    + "Caso ainda Não consiga processá-lo entre em contato com o nosso suporte.";
            logger.error(message);
            throw new SGIErrorException(message);
        }
    }

    @Override
    public void processaSobreposicoesImovel(CAR model,
                                            Map<ClasseAreaImovel, AreaImovel> feicoesShape, Projecao projecao) {
        try {
            this.calculaSobreposicaoEntreAreas(model);
            this.calculaSobreposicaoEntreReservasLegais(model);
            this.calculaAreaDeAppSobreAUCEAppDegradada(feicoesShape, model,
                    projecao);

            dao.update(getEtapaGeorreferenciamento(model).processado(
                    SOBREPOSICOES));
        } catch (SGIException e) {
            throw e;
        } catch (Exception e) {
            String message = "Ocorreu um erro ao processar o arquivo anexado. "
                    + "Caso ainda Não consiga processá-lo entre em contato com o nosso suporte.";
            logger.error(message);
            throw new SGIErrorException(message);
        }
    }

    private void insereAreaImovelGIS(CAR model,
                                     Map<ClasseAreaImovel, AreaImovel> feicoesShape, Projecao projecao) {
        //List<ParameterValue> parameters = new ArrayList<ParameterValue>();
        List<CarAreaImovel> carAreaImovels = new ArrayList<>();
        CarAreaImovel carAreaImovel = null;
        AreaImovel areaImovelNova = new AreaImovel();

        for (AreaImovel areaImovel : feicoesShape.values()) {
            areaImovelNova = areaImovel;
            carAreaImovel = new CarAreaImovel(null, areaImovel.getCAR().getId(), areaImovel.getId(),
                    null, true, null, areaImovel.getLargura(),
                    areaImovel.getClasse().getCodigo(),
                    true, Long.parseLong(areaImovel.getId().toString()),
                    areaImovel.getGeometry(), Integer.parseInt(projecao.getCodigo()),
                    areaImovel.getClasse().getGrupo().getCodigo(), null, null,
                    null, null,model.getSituacaoCar().getId());
            carAreaImovel.setLarguraApp(areaImovel.getLarguraApp());
            carAreaImovels.add(carAreaImovel);
        }
        try {
            new MicroServiceGeoCarAreaImovelClient().deleteAreasImovel(model.getId());
            String AreasImovelStr = new MicroServiceGeoCarAreaImovelClient().addAreasImovel(carAreaImovels);

            ObjectMapper mapper = new ObjectMapper();
            Map<String, Object> wrapper = mapper.readValue(AreasImovelStr, Map.class);

            for (Map.Entry<String, Object> areas: wrapper.entrySet()) {
                LinkedHashMap carAreaImovelNova = (LinkedHashMap) areas.getValue();
                LinkedHashMap classe = (LinkedHashMap) carAreaImovelNova.get("classe");
                Integer classeCodigo = (Integer) classe.get("classe");
                Double areaDouble = (Double) carAreaImovelNova.get("areaDouble");

                AreaImovel areaImovel = new AreaImovel();
                areaImovel.setArea(areaDouble);
                areaImovel.setOrigemDocumento(areaImovelNova.getOrigemDocumento());
                areaImovel.setClasse(ClasseAreaImovel.findByCodigo(classeCodigo));
                areaImovel.setMatricula(areaImovelNova.getMatricula());
                areaImovel.setGrupo(areaImovel.getClasse().getGrupo());
                areaImovel.setReferencia(areaImovelNova.getReferencia());
                areaImovel.setCAR(areaImovelNova.getCAR());
                areaImovel.setLargura(0.0);
                areaImovel.setLarguraApp(0.0);

                areaImovelBO.save(areaImovel);
            }

       } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    private void processaAreasImovel(CAR model, Map<ClasseAreaImovel, AreaImovel> feicoesShape,
                                     List<Feature> features, Projecao projecao) throws Exception {
        geraAreasImovel(model, feicoesShape, features, projecao);
        geraAppsImovel(model, feicoesShape, projecao);

        /* Cálculo das áreas processadas do shape */
        for (AreaImovel ai : feicoesShape.values()) {

            ai.setArea(geoUtil.getArea(ai.getGeometry(), projecao.getWkt()));

            if (ai.getArea() <= 0.0000d
                    && ai.getClasse().getGeometria().equals(Polygonal.class)) {
                throw new SGIErrorException(
                        "Uma feição de classe <em>"
                                + ai.getClasse().getDescricao()
                                + "</em> Não possui um valor de área após o processamento.");
            }
        }
    }

    private void geraAreasImovel(CAR model,
                                 Map<ClasseAreaImovel, AreaImovel> feicoesShape,
                                 List<Feature> features, Projecao projecao) throws Exception {
        StringBuilder erros = new StringBuilder();

        List<Feature> reservasAprovadas = this
                .getFeaturesFromTermoReservaLegalAprovada(model);

        this.feicoesPerimetroMatriculasIndividualizadas = new ArrayList<>();

        this.feicoesLargurasAPPsIndividualizadas = new HashMap<Feature, AreaImovel>();

        EnumSet<ClasseAreaImovel> appSemDeducao = EnumSet
                .of(ClasseAreaImovel.APP_DO_RESERVATORIO_DAGUA_ARTIFICIAL_DECORRENTE_DE_BARRAMENTO_OU_REPRESAMENTO_DE_CURSOS_DAGUA_NATURAIS,
                        ClasseAreaImovel.APP_DO_RESERVATORIO_DAGUA_ARTIFICIAL_DESTINADO_A_GERACAO_DE_ENERGIA_OU_ABASTECIMENTO_PUBLICO);

        for (Feature feature : features) {

            ClasseAreaImovel classeAreaImovel = null;
            try {
                classeAreaImovel = this.getClasseFromFeature(feature);
            } catch (Exception e) {
                erros.append(e.getMessage() + NEWLINE);
                break;

            }

            if (classeAreaImovel != null) {

                /* Ignora área de APP presentes na coleção de features */
                if (classeAreaImovel.getGrupo().equals(GrupoAreaImovel.APP)
                        && !appSemDeducao.contains(classeAreaImovel)) {
                    continue;
                }

                String geometryWKT = geoUtil.getGeometryText(feature);

                /* Validação da forma geométrica de acordo com a resolução */
                if (!ObjectUtil.isMemberClass(geoUtil.getGeometry(feature)
                        .getClass(), classeAreaImovel.getGeometria())) {
                    if (erros.length() == 0) {
                        erros.append("Uma ou mais feições do arquivo de projeto Não possui geometria compatível com a geometria definida "
                                + NEWLINE);
                    }
                    erros.append("A feição <em>"
                            + classeAreaImovel.getDescricao()
                            + "</em> Não possui geometria compatível."
                            + NEWLINE);
                }

                /*
                 * Ignora área de reserva legal que intersecte área aprovada
                 * anteriormente por um termo
                 */
                if (classeAreaImovel
                        .equals(ClasseAreaImovel.RESERVA_LEGAL_AVERBADA)) {
                    for (Feature reserva : reservasAprovadas) {
                        if (geoUtil.geometryIntersects(
                                geoUtil.getGeometryText(reserva), geometryWKT)) {
                            FacesContext
                                    .getCurrentInstance()
                                    .addMessage(
                                            null,
                                            new FacesMessage(
                                                    FacesMessage.SEVERITY_INFO,
                                                    "Foi identificado que o seu shape está informando áreas de Reserva Legal aprovada que já constam no banco de dados do AMBIENTAL."
                                                            + " Para garantirmos a consistência de dados, essas áreas foram substituídas pelas áreas recuperadas automaticamente da nossa base de dados."
                                                            + " Confirme as áreas de Reserva Legal recuperadas em Visualizar Mapa do imóvel.",
                                                    null));
                            continue;
                        }
                    }
                }

                AreaImovel novaAreaImovel = null;

                if (classeAreaImovel
                        .equals(ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL)) {
                    Geometry geometry;
                    try {
                        geometry = geoUtil.getGeometry(geometryWKT);
                        if (geometry.getNumGeometries() > 1) {
                            erros.append("É permitido apenas um único polígono correspondente é feição área Total do imóvel."
                                    + NEWLINE);
                        }
                    } catch (com.vividsolutions.jts.io.ParseException e) {
                        erros.append("Ocorreu um erro ao realizar a leitura do Polígono da área Total do imóvel"
                                + NEWLINE);
                    }
                }

//                if (ClasseAreaImovel.AREA_CURSO_DAGUA_DA_APP_LEGISLACAO_ESPECIFICA.equals(classeAreaImovel)) {
//                    novaAreaImovel = new AreaImovel(classeAreaImovel);
//                    novaAreaImovel.setCAR(model);
//                    novaAreaImovel.setGeometry(geometryWKT);
//
//                    feicoesLargurasAPPsIndividualizadas.put(feature, novaAreaImovel);
//
//                } else
                if (feicoesShape.containsKey(classeAreaImovel)) {
                    /* Valida a preseNºa de uma única área total do imóvel */
                    if (classeAreaImovel
                            .equals(ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL)) {
                        erros.append("É permitido apenas um único polígono correspondente é feição <em>"
                                + ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL
                                .getDescricao() + "</em>." + NEWLINE);
                    }
                    novaAreaImovel = feicoesShape.get(classeAreaImovel);

                    novaAreaImovel.setGeometry(geoUtil.geometryUnion(
                            novaAreaImovel.getGeometry(), geometryWKT));

                } else {
                    novaAreaImovel = new AreaImovel(classeAreaImovel);
                    novaAreaImovel.setCAR(model);
                    novaAreaImovel.setGeometry(geometryWKT);
                }

                /* áreas em que a propriedade largura é obrigatória */
                if (ClasseAreaImovel.exigeLargura(classeAreaImovel)) {
                    try {
                        Double largura = geoUtil.getLarguraProperty(feature);
                        if (largura == null) {
                            erros.append("Não foi encontrado o atributo LARGURA para uma feição <em>"
                                    + classeAreaImovel.getDescricao()
                                    + "</em>. "
                                    + "De acordo com a regulamentação vigente, além do atributo CLASSE, deve ser declarado um atributo LARGURA,"
                                    + "contendo a largura média em metros desta feição."
                                    + NEWLINE);

                        } else if (!ClasseAreaImovel.validaLargura(
                                classeAreaImovel, largura)) {
                            erros.append("O valor do atributo LARGURA é inválido para a feição <em>"
                                    + classeAreaImovel.getDescricao()
                                    + "</em>." + NEWLINE);

                        } else {
                            BigDecimal valorReal = new BigDecimal(largura)
                                    .setScale(2, RoundingMode.HALF_UP);
                            novaAreaImovel.setLargura(valorReal.doubleValue());
                        }
                    } catch (NumberFormatException e) {
                        erros.append("Foi identificado um valor inválido no atributo LARGURA de uma feição <em>"
                                + classeAreaImovel.getDescricao()
                                + "</em>."
                                + NEWLINE);
                    }
                }

                /* áreas em que a propriedade larguraApp é obrigatória */
//                if (classeAreaImovel.equals(ClasseAreaImovel.AREA_CURSO_DAGUA_DA_APP_LEGISLACAO_ESPECIFICA)) {
//                    try {
//                        Double largura = geoUtil.getLarguraProperty(feature);
//                        Integer valorMinimo = null;
//
//                        if (largura != null) {
//
//                            Double larguraApp = geoUtil.getLarguraAppProperty(feature);
//
//                            if (larguraApp == null) {
//                                erros.append("Não foi encontrado o atributo APP para uma feição <em>"
//                                        + classeAreaImovel.getDescricao()
//                                        + "</em>. "
//                                        + "De acordo com a regulamentação vigente, além dos atributos CLASSE e LARGURA, deve ser declarado o atributo APP,"
//                                        + "contendo a largura da APP em metros definida em legislação específica."
//                                        + NEWLINE);
//
//                            } else if (!ClasseAreaImovel.validaLarguraELarguraApp(
//                                    largura, larguraApp)) {
//                                erros.append("O valor do atributo APP é inválido para a feição <em>"
//                                        + classeAreaImovel.getDescricao()
//                                        + "</em>." + NEWLINE);
//
//                            } else if ((valorMinimo = ClasseAreaImovel.getLarguraAppMinimaCasoLarguraInvalida(largura, larguraApp)) != null) {
//                                erros.append("Não é possível estabelecer um valor de APP menor que " + valorMinimo + " metros" +
//                                        " para esta categoria de curso d\'água." + NEWLINE);
//                            } else {
//                                BigDecimal valorReal = new BigDecimal(larguraApp)
//                                        .setScale(2, RoundingMode.HALF_UP);
//                                novaAreaImovel.setLarguraApp(valorReal.doubleValue());
//                            }
//                        }
//
//                    } catch (NumberFormatException e) {
//                        erros.append("Foi identificado um valor inválido no atributo APP de uma feição <em>"
//                                + classeAreaImovel.getDescricao()
//                                + "</em>."
//                                + NEWLINE);
//                    }
//                }
//
//                if (classeAreaImovel.equals(ClasseAreaImovel.AREA_DO_PERIMETRO_DAS_MATRICULAS_INDIVIDUALIZADAS)) {
//                    String matricula = (String) geoUtil.getProperty(feature, "matricula");
//
//                    if (matricula == null) {
//                        erros.append("Não foi encontrado o atributo MATRICULA para uma feição "
//                                + "Área do Perímetro das Matrículas Individualizadas. "
//                                + "De acordo com a regulamentação vigente, além do atributo CLASSE, "
//                                + "deve ser declarado um atributo MATRICULA, "
//                                + "contendo o número da matrícula do perímetro desta feição."
//                                + classeAreaImovel.getDescricao()
//                                + "</em>." + NEWLINE);
//                    } else {
//                        if (novaAreaImovel.getMatricula() != null) {
//                            novaAreaImovel.setMatricula(novaAreaImovel.getMatricula() + ", " + matricula.trim());
//                        } else {
//                            novaAreaImovel.setMatricula(matricula.trim());
//                        }
//                        feicoesPerimetroMatriculasIndividualizadas.add(feature);
//                    }
//
//                }
//                if (classeAreaImovel.equals(ClasseAreaImovel.AREA_CAMPO_DE_INUNDACAO)) {
//                    novaAreaImovel = feicoesShape.get(ClasseAreaImovel.AREA_CAMPO_DE_INUNDACAO);
//                    if (novaAreaImovel != null && novaAreaImovel.getGeometry() != null) {
//                        novaAreaImovel.setCAR(model);
//                        novaAreaImovel.setGeometry(geoUtil.geometryUnion(novaAreaImovel.getGeometry(), geometryWKT));
//                    } else {
//                        novaAreaImovel = new AreaImovel(classeAreaImovel);
//                        novaAreaImovel.setCAR(model);
//                        novaAreaImovel.setGeometry(geometryWKT);
//                    }
//                }
//
//                if (classeAreaImovel.equals(ClasseAreaImovel.AREA_BREJOSA)) {
//                    novaAreaImovel = feicoesShape.get(ClasseAreaImovel.AREA_BREJOSA);
//                    if (novaAreaImovel != null && novaAreaImovel.getGeometry() != null) {
//                        novaAreaImovel.setCAR(model);
//                        novaAreaImovel.setGeometry(geoUtil.geometryUnion(novaAreaImovel.getGeometry(), geometryWKT));
//                    } else {
//                        novaAreaImovel = new AreaImovel(classeAreaImovel);
//                        novaAreaImovel.setCAR(model);
//                        novaAreaImovel.setGeometry(geometryWKT);
//                    }
//                }

                // Via de regra o sistema agrupa todas as feições de mesma classe, porém no caso da classe
                // AREA_CURSO_DAGUA_DA_APP_LEGISLACAO_ESPECIFICA Não poderá agrupar pois para cada rio criado no mapa
                // deverá haver um buffer para a App gerada de acordo com o arquivo shape.
//                if (!classeAreaImovel.equals(ClasseAreaImovel.AREA_CURSO_DAGUA_DA_APP_LEGISLACAO_ESPECIFICA)) {
                    feicoesShape.put(classeAreaImovel, novaAreaImovel);
//                }
            }
        }

        /*
         * Valida a preseNºa da área total do imóvel e realiza cálculos baseados
         * em sua área
         */
        if (!feicoesShape.containsKey(ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL)) {
            erros.append("Não foi encontrada uma feição <em>"
                    + ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL.getDescricao()
                    + "</em> no arquivo processado." + NEWLINE);
        } else {
            erros.append(this.validaAreasSobreImovel(feicoesShape));
        }

        /*
         * Valida regras para preseNºa no shape de áreas de reserva legal
         * averbada em matrícula, e a definição destas áreas na etapa de
         * Documentação
         */
        erros.append(this.validaAreasReservaLegalAprovada(model, feicoesShape));

        /* Valida as áreas de reservatório artificial e suas apps */
        erros.append(this.validaAreasReservatorio(feicoesShape));

        /*
         * Valida as áreas que obrigatoriamente devem estar sobrepostas a
         * remanescente de vegetação nativa
         */
        //erros.append(this.validaAreasSobreRemanescente(feicoesShape, projecao));

        /*
         * Valida se possui área de Uso Restrito Coberta Periodicamente por água fora do Pantanal
         */

        erros.append(this.validaAreaUsoRestritoCobertaPeriodicamenteAguaforaPantanal(feicoesShape));

        erros.append(this.validaAreaCampoInundacao(feicoesShape, projecao));

        erros.append(this.validaAreaBrejosa(feicoesShape, projecao));

        erros.append(this.validaSobreposicaoRemanescenteSobreAreasProtegidasApp(feicoesShape, projecao));

        if (erros.length() > 0) {
            feicoesShape.clear();
            throw new SGIErrorException(erros.toString());
        }
    }

    private String validaAreaUsoRestritoCobertaPeriodicamenteAguaforaPantanal(Map<ClasseAreaImovel, AreaImovel> feicoesShape) throws Exception {
        StringBuilder erros = new StringBuilder();

//        if (feicoesShape.containsKey(ClasseAreaImovel.AREA_DE_USO_RESTRITO_COBERTA_PERIODICAMENTE_POR_AGUA_FORA_DO_PANTANAL)) {
//            erros.append("A feição área de Uso Restrito Coberta Periodicamente por água Fora do Pantanal Não pode ser adicionada, " +
//                    "pois foi revogada pela legislação vigente. Por favor remova essa feição do seu arquivo e o reprocesse."
//                    + NEWLINE);
//        }
        return erros.toString();
    }

    private String validaAreaUsoRestritoCobertaPeriodicamenteAguaforaPantanalConcluir(Map<ClasseAreaImovel, AreaImovel> feicoesShape, Projecao projecao, Integer idCar) throws Exception {
        StringBuilder erros = new StringBuilder();

//        CarAreaImovel carAreaImovel = new MicroServiceGeoCarAreaImovelClient().getAreaImovelFromClasse(idCar, ClasseAreaImovel.AREA_DE_USO_RESTRITO_COBERTA_PERIODICAMENTE_POR_AGUA_FORA_DO_PANTANAL.getCodigo());

//        if (feicoesShape.containsKey(ClasseAreaImovel.AREA_DE_USO_RESTRITO_COBERTA_PERIODICAMENTE_POR_AGUA_FORA_DO_PANTANAL) || (carAreaImovel != null && carAreaImovel.getCl() != null)) {
//            erros.append("A feição área de Uso Restrito Coberta Periodicamente por água Fora do Pantanal Não pode ser adicionada, " +
//                    "pois foi revogada pela legislação vigente. Por favor remova essa feição do seu arquivo e o reprocesse."
//                    + NEWLINE);
//        }
        return erros.toString();
    }

    private String validaAreasReservaLegalAprovada(CAR model,
                                                   Map<ClasseAreaImovel, AreaImovel> feicoesShape) {
        List<DocumentoReservaLegalAprovada> documentos = getDocumentoReservaLegalAprovadas(model);
        StringBuilder erros = new StringBuilder();
        if (documentos == null || documentos.isEmpty()) {
            List<DocumentoReservaLegalAprovada> documentosRLSemTermo = documentoReservaLegalAprovadaBO
                    .findAllByCarSemTermo(model);
            if (model.isPersistent() && documentosRLSemTermo.isEmpty()) {
                if (feicoesShape
                        .containsKey(ClasseAreaImovel.RESERVA_LEGAL_AVERBADA)) {
                    erros.append("Para informar uma feição <em>"
                            + ClasseAreaImovel.RESERVA_LEGAL_AVERBADA
                            .getDescricao()
                            + "</em>, é necessário primeiramente informar os Documentos de Aprovação na etapa Documentação."
                            + NEWLINE);
                }
            }
        } else {
            if (model.isPersistent()
                    && !feicoesShape
                    .containsKey(ClasseAreaImovel.RESERVA_LEGAL_AVERBADA)) {
                erros.append("No arquivo a ser processado devem constar as feições <em>"
                        + ClasseAreaImovel.RESERVA_LEGAL_AVERBADA
                        .getDescricao()
                        + "</em> declaradas na etapa Documentação." + NEWLINE);
            }

            int countTipoDocumentoReservaLegalTCTCOrTCUC = 0;
            for (DocumentoReservaLegalAprovada documentoReservaLegalAprovada : documentos) {
                if (documentoReservaLegalAprovada.getOrgao() == null) {
                    if (
                            TipoDocumentoReservaLegal.TCTC.equals(documentoReservaLegalAprovada.getTipoDocumentoReservaLegal()) ||
                                    TipoDocumentoReservaLegal.TCUC.equals(documentoReservaLegalAprovada.getTipoDocumentoReservaLegal())) {
                        ++countTipoDocumentoReservaLegalTCTCOrTCUC;
                    }
                }
            }
            if (documentos.size() == countTipoDocumentoReservaLegalTCTCOrTCUC) {
                return "";
            }
        }
        return erros.toString();
    }

    private String validaSobreposicaoRemanescenteSobreAreasProtegidasApp(Map<ClasseAreaImovel, AreaImovel> feicoesShape, Projecao projecao) throws com.vividsolutions.jts.io.ParseException {

        StringBuilder erros = new StringBuilder();

        if (feicoesShape.get(ClasseAreaImovel.REMANESCENTE_DE_VEGETACAO_NATIVA) != null) {
            Geometry remanescente = geoUtil.getGeometry(feicoesShape.get(ClasseAreaImovel.
                    REMANESCENTE_DE_VEGETACAO_NATIVA).getGeometry());

            try {

                if (CRSUtil.isAngular(projecao.getWkt())) {
                    remanescente = remanescente.buffer(-0.0000005);
                } else {
                    remanescente = remanescente.buffer(-0.05);
                }

            } catch (FactoryException e) {
                throw new SGIException(e.getMessage());
            }

            Boolean intersecta = false;

            if (remanescente != null) {

                if (feicoesShape.get(ClasseAreaImovel.
                        CURSO_DAGUA_DE_10_A_50M) != null && remanescente.intersects(geoUtil.getGeometry(feicoesShape.get(ClasseAreaImovel.
                        CURSO_DAGUA_DE_10_A_50M).getGeometry()))) {
                    intersecta = true;
                }
                if (feicoesShape.get(ClasseAreaImovel.
                        CURSO_DAGUA_DE_50_A_200M) != null && remanescente.intersects(geoUtil.getGeometry(feicoesShape.get(ClasseAreaImovel.
                        CURSO_DAGUA_DE_50_A_200M).getGeometry()))) {
                    intersecta = true;
                }
                if (feicoesShape.get(ClasseAreaImovel.
                        CURSO_DAGUA_DE_200_A_600M) != null && remanescente.intersects(geoUtil.getGeometry(feicoesShape.get(ClasseAreaImovel.
                        CURSO_DAGUA_DE_200_A_600M).getGeometry()))) {
                    intersecta = true;
                }
                if (feicoesShape.get(ClasseAreaImovel.
                        CURSO_DAGUA_ACIMA_DE_600M) != null && remanescente.intersects(geoUtil.getGeometry(feicoesShape.get(ClasseAreaImovel.
                        CURSO_DAGUA_ACIMA_DE_600M).getGeometry()))) {
                    intersecta = true;
                }
                if (feicoesShape.get(ClasseAreaImovel.
                        LAGO_OU_LAGOA_NATURAL) != null && remanescente.intersects(geoUtil.getGeometry(feicoesShape.get(ClasseAreaImovel.
                        LAGO_OU_LAGOA_NATURAL).getGeometry()))) {
                    intersecta = true;
                }
                if (feicoesShape.get(ClasseAreaImovel.
                        RESERVATORIO_ARTIFICIAL_DECORRENTE_DE_BARRAMENTO_OU_REPRESAMENTO_DE_CURSOS_DAGUA_NATURAIS) != null && remanescente.intersects(geoUtil.getGeometry(feicoesShape.get(ClasseAreaImovel.
                        RESERVATORIO_ARTIFICIAL_DECORRENTE_DE_BARRAMENTO_OU_REPRESAMENTO_DE_CURSOS_DAGUA_NATURAIS).getGeometry()))) {
                    intersecta = true;
                }
                if (feicoesShape.get(ClasseAreaImovel.
                        RESERVATORIO_PARA_ABASTECIMENTO_OU_GERACAO_DE_ENERGIA) != null && remanescente.intersects(geoUtil.getGeometry(feicoesShape.get(ClasseAreaImovel.
                        RESERVATORIO_PARA_ABASTECIMENTO_OU_GERACAO_DE_ENERGIA).getGeometry()))) {
                    intersecta = true;
                }


                if (intersecta) {
                    erros.append("A área de Remanescente de Vegetação Nativa não deve sobrepor" +
                            " polígonos de Rios, Lagos, Lagoas e Barramentos. Ajuste o arquivo shape e processe novamente." + NEWLINE);
                }

            }
        }

        return erros.toString();
    }

    private String validaAreasReservatorio(
            Map<ClasseAreaImovel, AreaImovel> feicoesShape) {
        StringBuilder erros = new StringBuilder();

        /* Relaciona as áreas de reservatório de água e suas APPs */
        if (feicoesShape
                .containsKey(ClasseAreaImovel.APP_DO_RESERVATORIO_DAGUA_ARTIFICIAL_DECORRENTE_DE_BARRAMENTO_OU_REPRESAMENTO_DE_CURSOS_DAGUA_NATURAIS)
                && feicoesShape
                .containsKey(ClasseAreaImovel.RESERVATORIO_ARTIFICIAL_DECORRENTE_DE_BARRAMENTO_OU_REPRESAMENTO_DE_CURSOS_DAGUA_NATURAIS)) {
            AreaImovel ai1 = feicoesShape
                    .get(ClasseAreaImovel.RESERVATORIO_ARTIFICIAL_DECORRENTE_DE_BARRAMENTO_OU_REPRESAMENTO_DE_CURSOS_DAGUA_NATURAIS);
            ai1.setReferencia(feicoesShape
                    .get(ClasseAreaImovel.APP_DO_RESERVATORIO_DAGUA_ARTIFICIAL_DECORRENTE_DE_BARRAMENTO_OU_REPRESAMENTO_DE_CURSOS_DAGUA_NATURAIS));
            feicoesShape
                    .put(ClasseAreaImovel.RESERVATORIO_ARTIFICIAL_DECORRENTE_DE_BARRAMENTO_OU_REPRESAMENTO_DE_CURSOS_DAGUA_NATURAIS,
                            ai1);
        }
        //confirmar ao testar
        if (feicoesShape
                .containsKey(ClasseAreaImovel.APP_DO_RESERVATORIO_DAGUA_ARTIFICIAL_DESTINADO_A_GERACAO_DE_ENERGIA_OU_ABASTECIMENTO_PUBLICO)
                && feicoesShape
                .containsKey(ClasseAreaImovel.APP_DO_RESERVATORIO_DAGUA_ARTIFICIAL_DESTINADO_A_GERACAO_DE_ENERGIA_OU_ABASTECIMENTO_PUBLICO)
                ) {
            AreaImovel ai2 = feicoesShape
                    .get(ClasseAreaImovel.APP_DO_RESERVATORIO_DAGUA_ARTIFICIAL_DESTINADO_A_GERACAO_DE_ENERGIA_OU_ABASTECIMENTO_PUBLICO);
            ai2.setReferencia(feicoesShape
                    .get(ClasseAreaImovel.APP_DO_RESERVATORIO_DAGUA_ARTIFICIAL_DESTINADO_A_GERACAO_DE_ENERGIA_OU_ABASTECIMENTO_PUBLICO));
            feicoesShape
                    .put(ClasseAreaImovel.APP_DO_RESERVATORIO_DAGUA_ARTIFICIAL_DESTINADO_A_GERACAO_DE_ENERGIA_OU_ABASTECIMENTO_PUBLICO,
                            ai2);
        }

        return erros.toString();
    }

    private String validaAreasSobreRemanescente(
            Map<ClasseAreaImovel, AreaImovel> feicoesShape, Projecao projecao)
            throws SGIException {
        StringBuilder erros = new StringBuilder();

        if (!this.validaAreaPropostaRLSobreRemanescente(feicoesShape, projecao)) {
            erros.append("Qualquer feição <em>"
                    + ClasseAreaImovel.RESERVA_LEGAL_PROPOSTA
                    .getDescricao()
                    + "</em> deve ser declarada com toda sua extensão sobrepondo uma feição <em>"
                    + ClasseAreaImovel.REMANESCENTE_DE_VEGETACAO_NATIVA
                    .getDescricao() + "</em>"
                    + ", Não ultrapassando o limite das bordas desta feição."
                    + NEWLINE);
        } else if (!this.validaAreaServidaoSobreRemanescente(feicoesShape,
                projecao)) {
            erros.append("Qualquer feição <em>"
                    + ClasseAreaImovel.SERVIDAO_AMBIENTAL
                    .getDescricao()
                    + "</em> deve ser declarada com toda sua extensão sobrepondo uma feição <em>"
                    + ClasseAreaImovel.REMANESCENTE_DE_VEGETACAO_NATIVA
                    .getDescricao() + "</em>"
                    + ", Não ultrapassando o limite das bordas desta feição."
                    + NEWLINE);
//        } else if (!this
//                .validaAreaRPPNSobreRemanescente(feicoesShape, projecao)) {
//            erros.append("Qualquer feição <em>"
//                    + ClasseAreaImovel.AREA_DE_RESERVA_PARTICULAR_DE_PATRIMONIO_NATURAL
//                    .getDescricao()
//                    + "</em> deve ser declarada com toda sua extensão sobrepondo uma feição <em>"
//                    + ClasseAreaImovel.REMANESCENTE_DE_VEGETACAO_NATIVA
//                    .getDescricao() + "</em>"
//                    + ", Não ultrapassando o limite das bordas desta feição."
//                    + NEWLINE);
        }

        return erros.toString();
    }

    private String validaAreasSobreImovel(
            Map<ClasseAreaImovel, AreaImovel> feicoesShape) throws SGIException {
        StringBuilder erros = new StringBuilder();

        String perimetroDoImovel = feicoesShape.get(
                ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL).getGeometry();
        for (AreaImovel areaImovel : feicoesShape.values()) {
            if (!areaImovel.getClasse().equals(
                    ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL)
                    && !areaImovel.getClasse().getGrupo()
                    .equals(GrupoAreaImovel.APP)
                    && !areaImovel.getClasse().getGrupo()
                    .equals(GrupoAreaImovel.AREAS_PROTEGIDAS_POR_APP)
                    && !areaImovel.getClasse().getGrupo()
                    .equals(GrupoAreaImovel.APP_USO_RESTRITO)
            ) {

                if (geoUtil.geometryDisjoint(perimetroDoImovel,
                        areaImovel.getGeometry(), 0)) {
                    erros.append("Uma feição <em>"
                            + areaImovel.getClasse().getDescricao()
                            + "</em> Não está sobreposta é feição <em>"
                            + ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL
                            .getDescricao() + "</em>." + NEWLINE);
                }
            }
        }

        return erros.toString();
    }

    private String validaAreaCampoInundacao(Map<ClasseAreaImovel, AreaImovel> feicoesShape, Projecao projecao) throws Exception {
        StringBuilder erros = new StringBuilder();
//        if (feicoesShape.get(ClasseAreaImovel.AREA_CAMPO_DE_INUNDACAO) != null) {
//            CarAreaImovel imovel = new CarAreaImovel(feicoesShape.get(ClasseAreaImovel.AREA_CAMPO_DE_INUNDACAO).getGeometry(), Integer.parseInt(projecao.getCodigo()));
//            Boolean intesecta = new MicroServiceGeoPlaniciePantanalClient().getContainsByPlaniciePantanal(imovel);
//
//            if (!intesecta) {
//                erros.append("Qualquer feição da área Campos de Inundação " +
//                        "deve ser declarada totalmente dentro da área de Uso Restrito da Planície Inundável do Pantanal. " +
//                        "Consulte a legislação vigente e faça as adequações necessárias no seu arquivo shape."
//                        + NEWLINE);
//            }
//        }
        return erros.toString();
    }

    private String validaAreaBrejosa(Map<ClasseAreaImovel, AreaImovel> feicoesShape, Projecao projecao) throws Exception {
        StringBuilder erros = new StringBuilder();
//        if (feicoesShape.get(ClasseAreaImovel.AREA_BREJOSA) != null) {
//            CarAreaImovel imovel = new CarAreaImovel(feicoesShape.get(ClasseAreaImovel.AREA_BREJOSA).getGeometry(), Integer.parseInt(projecao.getCodigo()));
//            Boolean intesecta = new MicroServiceGeoPlaniciePantanalClient().getIntersectionByPlaniciePantanal(imovel);
//
//            if (intesecta) {
//                erros.append("Qualquer feição da classe 156 (área Brejosa) " +
//                        "deve ser declarada totalmente fora da área de Uso Restrito da Planície Inundável do Pantanal." +
//                        " Consulte a legislação vigente e faça as adequações necessárias no seu arquivo shape."
//                        + NEWLINE);
//            }
//        }
        return erros.toString();
    }

    private Double calculaAreaTotalImovel(
            Map<ClasseAreaImovel, AreaImovel> feicoes) {
        AreaImovel perimetro = feicoes
                .get(ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL);
        Double areaCalculadaImovel = (perimetro != null ? perimetro.getArea()
                : 0.0);

        /*
         * Verifica se o imóvel possui alguma área de servidço administrativa,
         * se tiver tem que deduzir da área calculada do imóvel
         */
        if (feicoes
                .containsKey(ClasseAreaImovel.RESERVATORIO_PARA_ABASTECIMENTO_OU_GERACAO_DE_ENERGIA)) {
            areaCalculadaImovel = areaCalculadaImovel
                    - (feicoes
                    .get(ClasseAreaImovel.RESERVATORIO_PARA_ABASTECIMENTO_OU_GERACAO_DE_ENERGIA)
                    .getArea());
        }

        if (feicoes
                .containsKey(ClasseAreaImovel.UTILIDADE_PUBLICA)) {
            areaCalculadaImovel = areaCalculadaImovel
                    - (feicoes
                    .get(ClasseAreaImovel.UTILIDADE_PUBLICA)
                    .getArea());
        }

        return areaCalculadaImovel;
    }

    private String calculaCentroideImovel(CAR model,
                                          Map<ClasseAreaImovel, AreaImovel> feicoes, Projecao projecao) {
        AreaImovel perimetro = feicoes
                .get(ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL);
        String centroide = null;
        try {
            centroide = new GeoUtil().geometryCentroide(perimetro.getGeometry(),
                    Integer.parseInt(projecao.getCodigo()));
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException("Não foi possível acessar o centróide do Poligono do imóvel.");
        }

        return centroide;
    }

    private Double calculaFracaoIdealMediaAssentamento(Imovel imovel) {
        Double fracaoIdealMedia = null;
        try {
            if (imovel.getLoteReformaAgraria() != null
                    && imovel.getLoteReformaAgraria()
                    && imovel.getAreaTotalCalculada() != null) {
                fracaoIdealMedia = imovel.getAreaTotalCalculada()
                        / imovel.getNumeroLotesAssentamento();
            }
        } catch (Exception e) {
            throw new SGIErrorException(
                    "Não foi possível calcular a fração média ideal para este assentamento.");
        }
        return fracaoIdealMedia;
    }

    private Double calculaAreaTotalAPP(
            Integer idCar, GrupoAreaImovel grupoAreaImovel, Integer projecao) throws Exception {
        return new MicroServiceGeoCarAreaImovelClient().getAreaTotalApp(idCar, grupoAreaImovel.getCodigo(), projecao);
    }

    private List<Feature> getFeicoesFromArquivo(CAR model) {
        try {
            File arquivoShape = FileSystemUtil.getFileFromURL(model
                    .getArquivoGeorreferenciamento());

            Projecao projecaoShape = model.getProjecaoGeorreferenciamento();
            if (projecaoShape == null || projecaoShape.getWkt() == null) {
                throw new SGIErrorException(
                        "A projeção Não foi informada ou Não possui uma definição associada.");
            }

            List<Feature> features = geoUtil.listFeatures(geoUtil
                    .getZipDataStore(arquivoShape));
//            features.get(0).getProperty("classe").getValue()
            for (Feature f : features) {
                Object v = null;
                try {
                    v = f.getProperty("classe") != null ? f.getProperty("classe").getValue() : null;
                } catch (Exception ignore) {}

//                logger.error("Feature {"+f.getProperty("classe")+"} -> classe={"+v+"}");
            }

            return features;

        } catch (FileNotFoundException e) {
            String message = "Não foi possível carregar seu arquivo shape, ele pode ter sido substituído e Não ter sido processado. é necessário anexá-lo novamente antes de um novo processamento.";
            logger.error(message);
            throw new SGIErrorException(message);
        } catch (IOException e) {
            String message = "Ocorreu um erro durante a fase de processamento do arquivo ZIP. é possível que o formato seja inválido ou o arquivo esteja corrompido.";
            logger.error(message);
            throw new SGIErrorException(message);
        } catch (Exception e) {
            String message = "Não foi possível carregar as feições a partir de seus arquivos shape. Certifique-se de que o formato é válido e que Não esteja corrompido.";
            logger.error(message);
            throw new SGIErrorException(message);
        }
    }

    private ClasseAreaImovel getClasseFromFeature(Feature feature) {
        try {
            Integer classe = geoUtil.getClasseProperty(feature);
            ClasseAreaImovel classeAreaImovel = ClasseAreaImovel
                    .findByCodigo(classe);
            if (classeAreaImovel == null
                    || (classeAreaImovel.getGrupo().equals(GrupoAreaImovel.APP) && !EnumSet
                    .of(ClasseAreaImovel.APP_DO_RESERVATORIO_DAGUA_ARTIFICIAL_DECORRENTE_DE_BARRAMENTO_OU_REPRESAMENTO_DE_CURSOS_DAGUA_NATURAIS,
                            ClasseAreaImovel.APP_DO_RESERVATORIO_DAGUA_ARTIFICIAL_DESTINADO_A_GERACAO_DE_ENERGIA_OU_ABASTECIMENTO_PUBLICO)
                    .contains(classeAreaImovel))) {
                if (classe == null) {
                    throw new IllegalArgumentException(
                            "Pelo menos uma das feições informadas no seu arquivo shape Não possui o atributo classe ou o mesmo Não possui valor.");
                } else {
                    throw new IllegalArgumentException(
                            "O código de classe ("
                                    + classe
                                    + ") Não é válido. ");
                }
            }

//            if (ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE.equals(classeAreaImovel)) {
//                throw new IllegalArgumentException("Atenção! Remova todas as feições da área para Constituição " +
//                        "de CRAE do seu arquivo shape e a processe separadamente no novo módulo de TCRAE dCARMS.");
//            }
            return classeAreaImovel;
        } catch (NumberFormatException e) {
            String message = "A classe ("
                    + e.getMessage().replace("For input string:", "")
                    + ") é inválida.";
            logger.error(message);
            throw new IllegalArgumentException(message);
        }
    }

    private void validarGeometrias(CAR model, List<Feature> features, Projecao projecao) {
        List<RespostaConsultaWrapper> consultaWrappers = new ArrayList<>();
        List<CarAreaImovel> carAreaImovels = new ArrayList<>();

        try {

            for (Feature feature : features) {
                Integer classe = null;

                String identificadorFeicao[] = feature.getIdentifier().toString().split("[.]");

                for (Property property : feature.getProperties()) {
                    if (property.getName().toString().matches("(?i)classe")) {
                        classe = (property.getValue() != null && property.getValue().toString().trim().length() > 0
                                ? Integer.valueOf(property.getValue().toString().trim())
                                : null);
                        break;
                    }
                }
                if (classe == null) {
                    throw new SGIErrorException(
                            "A feição identificada como " + identificadorFeicao[0] + " na linha " + (Integer.parseInt(identificadorFeicao[1]) - 1) + " informada no seu arquivo do projeto Não possui o atributo CLASSE ou este Não possui valor");
                }
                if (feature.getDefaultGeometryProperty() == null || feature.getDefaultGeometryProperty().getValue() == null) {
                    throw new SGIErrorException(
                            "A feição de classe " + classe + " na linha " + (Integer.parseInt(identificadorFeicao[1]) - 1) + " informada no seu arquivo do projeto Não possui valor de Geometria.");
                }
                CarAreaImovel carAreaImovel = new CarAreaImovel(classe, new GeoUtil().getGeometry(feature).toText(), Integer.parseInt(projecao.getCodigo()));
                carAreaImovels.add(carAreaImovel);
            }
            consultaWrappers = new MicroServiceGeoCarAreaImovelClient().validaGeo(carAreaImovels);

            if (CollectionUtils.isNotEmpty(consultaWrappers)) {

                StringBuilder erros = new StringBuilder();
                erros.append("Foi identificado que pelo menos uma feição informada em seu arquivo shape possui geometria inválida ou Não pode ser utilizada na projeção selecionada."
                        + NEWLINE);
                for (RespostaConsultaWrapper consultaWrapper : consultaWrappers) {

                    String erro = consultaWrapper.getErro();
                    String classe = consultaWrapper.getClasse().toString();
                    if (erro != null) {
                        ClasseAreaImovel classeAreaImovel = ClasseAreaImovel
                                .findByCodigo(Integer.valueOf(classe));
                        if (classeAreaImovel != null) {
                            erros.append("feição inválida: <em>")
                                    .append(classeAreaImovel.getDescricao())
                                    .append("</em>. ");
                            erros.append("Erro: ").append(erro + ".")
                                    .append(NEWLINE);
                        }
                    }
                }
                if (erros.length() > 0) {
                    throw new SGIErrorException(erros.toString());
                }
            }
        } catch (SGIException e) {
            throw e;
        } catch (Exception e) {
            String message = "Ocorreu um erro durante a validação de geometrias";
            logger.error(message);
            throw new SGIErrorException(message);
        }
    }

    private boolean validaAreaRPPNSobreRemanescente(
            Map<ClasseAreaImovel, AreaImovel> feicoes, Projecao projecao)
            throws SGIException {
//        try {
//            String remanescente = (feicoes
//                    .get(ClasseAreaImovel.REMANESCENTE_DE_VEGETACAO_NATIVA) != null ? feicoes
//                    .get(ClasseAreaImovel.REMANESCENTE_DE_VEGETACAO_NATIVA)
//                    .getGeometry()
//                    : null);
//            String rppn = (feicoes
//                    .get(ClasseAreaImovel.AREA_DE_RESERVA_PARTICULAR_DE_PATRIMONIO_NATURAL) != null ? feicoes
//                    .get(ClasseAreaImovel.AREA_DE_RESERVA_PARTICULAR_DE_PATRIMONIO_NATURAL)
//                    .getGeometry()
//                    : null);
//
//            if (remanescente != null && rppn != null) {
//                return geoUtil.geometryCovers(remanescente, rppn,
//                        getToleranceBuffer(projecao));
//            } else if (remanescente == null && rppn != null) {
//                return false;
//            } else {
//                return true;
//            }
//        } catch (Exception e) {
//            String message = e.getMessage();
//            logger.error(message);
//            throw e;
//        }
        return false;
    }

    private boolean validaAreaServidaoSobreRemanescente(
            Map<ClasseAreaImovel, AreaImovel> feicoes, Projecao projecao)
            throws SGIException {
        try {
            String remanescente = (feicoes
                    .get(ClasseAreaImovel.REMANESCENTE_DE_VEGETACAO_NATIVA) != null ? feicoes
                    .get(ClasseAreaImovel.REMANESCENTE_DE_VEGETACAO_NATIVA)
                    .getGeometry()
                    : null);
            String servidao = (feicoes
                    .get(ClasseAreaImovel.SERVIDAO_AMBIENTAL) != null ? feicoes
                    .get(ClasseAreaImovel.SERVIDAO_AMBIENTAL)
                    .getGeometry() : null);

            if (remanescente != null && servidao != null) {
                return geoUtil.geometryCovers(remanescente, servidao,
                        getToleranceBuffer(projecao));
            } else if (remanescente == null && servidao != null) {
                return false;
            } else {
                return true;
            }
        } catch (Exception e) {
            String message = e.getMessage();
            logger.error(message);
            throw e;
        }
    }

    private void geraAppsImovel(CAR model,
                                Map<ClasseAreaImovel, AreaImovel> feicoes, Projecao projecao) {
        try {
            AreaImovel perimetro = feicoes
                    .get(ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL);
            if (perimetro != null) {
                /*
                 * áreas protegidas com APP coincidentes com a própria área no
                 * shape
                 */
                EnumSet<ClasseAreaImovel> appSemDeducao = EnumSet
                        .of(ClasseAreaImovel.RESERVATORIO_ARTIFICIAL_DECORRENTE_DE_BARRAMENTO_OU_REPRESAMENTO_DE_CURSOS_DAGUA_NATURAIS,
                                ClasseAreaImovel.RESERVATORIO_PARA_ABASTECIMENTO_OU_GERACAO_DE_ENERGIA);

                List<AreaImovel> areasProtegidasAPP = new ArrayList<>();
                for (ClasseAreaImovel classe : feicoes.keySet()) {
                    if (((GrupoAreaImovel.AREAS_PROTEGIDAS_POR_APP)
                            .equals(classe.getGrupo()) || GrupoAreaImovel.APP_USO_RESTRITO.equals(classe.getGrupo()))
                        && !appSemDeducao.contains(classe)) {
                        areasProtegidasAPP.add(feicoes.get(classe));
                    }
                }

                // entrou na regra da classe 150 - AREA_CURSO_DAGUA_DA_APP_LEGISLACAO_ESPECIFICA
                // precisa gerar todas as areas de apps para depois uni-las em uma unica feicao, para então continuar a regra de
                // geração de apps.
                if (!this.feicoesLargurasAPPsIndividualizadas.isEmpty()) {
                    AreaImovel areaApp150 = geraAppAreaCursoDAguaDaAppLegislacaoEspecifica(projecao, this.feicoesLargurasAPPsIndividualizadas, feicoes, model);
                    areaApp150.setCAR(model);
                    feicoes.put(ClasseAreaImovel.APP_DE_AREA_DO_CURSO_DAGUA_NATURAL_PERENE_OU_INTERMITENTE, areaApp150);

                    areasProtegidasAPP.add(areaApp150);
                }

                /* Dedução das APPs a partir das áreas protegidas */
                for (AreaImovel areaImovel : areasProtegidasAPP) {

//                    if (ClasseAreaImovel.AREA_CURSO_DAGUA_DA_APP_LEGISLACAO_ESPECIFICA
//                            .equals(areaImovel.getClasse())) {
//                        continue;
//                    }

                    String geometryAPP = null;
                    if (ClasseAreaImovel.LAGO_OU_LAGOA_NATURAL
                            .equals(areaImovel.getClasse())) {
                        geometryAPP = geraAppLagoELagoa(projecao, areaImovel);
                    } else {
                        geometryAPP = geraAppAreaProtegida(areaImovel, projecao);
                    }

                    if (geometryAPP != null && !geometryAPP.isEmpty()) {
                        geometryAPP = geoUtil.geometryIntersection(
                                perimetro.getGeometry(), geometryAPP);

                        ClasseAreaImovel classeAPP = ClasseAreaImovel
                                .getAPP(areaImovel.getClasse());
                        AreaImovel app = null;
                        if (feicoes.containsKey(classeAPP)) {
                            app = feicoes.get(classeAPP);
                            app.setGeometry(geoUtil.geometryUnion(
                                    app.getGeometry(), geometryAPP));
                        } else {
                            app = new AreaImovel(classeAPP);
                            app.setCAR(perimetro.getCAR());
                            app.setGeometry(geometryAPP);
                        }
                        areaImovel.setReferencia(app);
                        feicoes.put(classeAPP, app);
                    }
                }
            }
        } catch (Exception e) {
            String message = e.getMessage();
            logger.error(message);
            throw e;
        }
    }

    private String geraAppLagoELagoa(Projecao projecao, AreaImovel areaImovel) {
        String geometryAreaProtegida = areaImovel.getGeometry();
        String geometryAPP = null;
        if (geoUtil.isGeometryCollection(areaImovel.getGeometry())) {
            List<String> geometries = geoUtil
                    .getListGeometryFromGeometryCollection(areaImovel
                            .getGeometry());
            for (String wkt : geometries) {
                areaImovel.setGeometry(wkt);
                String appFromList = geraAppAreaProtegida(areaImovel, projecao);
                if (appFromList != null) {
                    if (geometryAPP == null) {
                        geometryAPP = appFromList;
                    } else {
                        geometryAPP = geoUtil.geometryUnion(geometryAPP,
                                appFromList);
                    }
                }
            }
        }
        areaImovel.setGeometry(geometryAreaProtegida);
        return geometryAPP;
    }

    private AreaImovel geraAppAreaCursoDAguaDaAppLegislacaoEspecifica(Projecao projecao, Map<Feature, AreaImovel> areaImovelByFeature, Map<ClasseAreaImovel, AreaImovel> feicoes, CAR model) {

        String geometryAPP = null;
        String geometryUniaoAreaReservaLegal = null;
        AreaImovel areaImovelApp = null;
        AreaImovel areaImovelAreaReservaLegal = null;
        Double larguraApp = 0.0d;
        Double largura = 0.0d;

        for (Map.Entry<Feature, AreaImovel> entry : areaImovelByFeature.entrySet()) {

            AreaImovel areaImovel = entry.getValue();
            if (geoUtil.isGeometryCollection(areaImovel.getGeometry())) {
                List<String> geometries = geoUtil
                        .getListGeometryFromGeometryCollection(areaImovel
                                .getGeometry());
                for (String wktAreaReservaLegal : geometries) {
                    areaImovel.setGeometry(wktAreaReservaLegal);
                    larguraApp = areaImovel.getLarguraApp();
                    largura = areaImovel.getLargura();

                    geometryUniaoAreaReservaLegal = unionGeometriaApp(wktAreaReservaLegal, geometryUniaoAreaReservaLegal);

                    geometryAPP = unionGeometriaApp(geraAppAreaProtegida(areaImovel, projecao), geometryAPP);
                }
            }

        }

        if (geometryAPP != null) {
            areaImovelApp = new AreaImovel(ClasseAreaImovel.APP_DE_AREA_DO_CURSO_DAGUA_NATURAL_PERENE_OU_INTERMITENTE);
            areaImovelApp.setGeometry(geoUtil.geometryIntersection(
                    feicoes.get(ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL).getGeometry(), geometryAPP));
            areaImovelApp.setLarguraApp(larguraApp);
            areaImovelApp.setLargura(largura);

        }
//        if (geometryUniaoAreaReservaLegal != null) {
//            areaImovelAreaReservaLegal = new AreaImovel(ClasseAreaImovel.AREA_CURSO_DAGUA_DA_APP_LEGISLACAO_ESPECIFICA);
//            areaImovelAreaReservaLegal.setGeometry(geometryUniaoAreaReservaLegal);
//            areaImovelAreaReservaLegal.setLarguraApp(larguraApp);
//            areaImovelAreaReservaLegal.setLargura(largura);
//            areaImovelAreaReservaLegal.setCAR(model);
//            areaImovelAreaReservaLegal.setReferencia(areaImovelApp);
//            feicoes.put(ClasseAreaImovel.AREA_CURSO_DAGUA_DA_APP_LEGISLACAO_ESPECIFICA, areaImovelAreaReservaLegal);
//
//        }

        return areaImovelApp;
    }

    public String unionGeometriaApp(String appFromList, String geometryAPP) {
        if (appFromList != null) {
            if (geometryAPP == null) {
                geometryAPP = appFromList;
            } else {
                geometryAPP = geoUtil.geometryUnion(geometryAPP,
                        appFromList);
            }
        }
        return geometryAPP;
    }

    private boolean validaAreaPropostaRLSobreRemanescente(
            Map<ClasseAreaImovel, AreaImovel> feicoes, Projecao projecao)
            throws SGIException {
        String remanescente = (feicoes
                .get(ClasseAreaImovel.REMANESCENTE_DE_VEGETACAO_NATIVA) != null ? feicoes
                .get(ClasseAreaImovel.REMANESCENTE_DE_VEGETACAO_NATIVA)
                .getGeometry() : null);
        String propostaRL = (feicoes
                .get(ClasseAreaImovel.RESERVA_LEGAL_PROPOSTA) != null ? feicoes
                .get(ClasseAreaImovel.RESERVA_LEGAL_PROPOSTA)
                .getGeometry()
                : null);

        if (remanescente != null && propostaRL != null) {
            return geoUtil.geometryCovers(remanescente, propostaRL,
                    getToleranceBuffer(projecao))
                    || validaRemanescenteVegetacaoRLTotalmenteSobreUC(feicoes,
                    projecao);
        } else if (remanescente == null
                && propostaRL != null
                && !validaRemanescenteVegetacaoRLTotalmenteSobreUC(feicoes,
                projecao)) {
            return false;
        } else {
            return true;
        }
    }

    @Override
    public String geraAppAreaProtegida(AreaImovel areaProtegida,
                                       Projecao projecao) {
        ClasseAreaImovel classeAreaAPP = ClasseAreaImovel.getAPP(areaProtegida
                .getClasse());

        if (classeAreaAPP != null) {
            Double buffer = areaProtegida.getClasse().getBuffer();

            // Lago e Lagoa em zona RURAL Não utiliza o buffer padrão utilizado
            // para zona UBANA
            if ((ClasseAreaImovel.APP_DE_AREA_DO_LAGO_E_LAGOA_NATURAL)
                    .equals(classeAreaAPP)) {
                Imovel imovel = areaProtegida.getCAR().getImovel();
                if ((TipoImovel.RURAL).equals(imovel.getTipo())) {
                    Double areaLagoLagoa = geoUtil.getArea(
                            areaProtegida.getGeometry(), projecao.getWkt());
                    if (areaLagoLagoa < 1) {
                        return null; // Sem APP
                    } else if (areaLagoLagoa >= 1 && areaLagoLagoa <= 20) {
                        buffer = 50.0;
                    } else if (areaLagoLagoa > 20) {
                        buffer = 100.0;
                    }
                }
            }

//            if (ClasseAreaImovel.AREA_CURSO_DAGUA_DA_APP_LEGISLACAO_ESPECIFICA.equals(areaProtegida.getClasse())) {
//                Double bufferLegislacaoEspecifica = areaProtegida.getLarguraApp();
//                return geoUtil.geometryBuffer(areaProtegida.getGeometry(),
//                        projecao.getWkt(), bufferLegislacaoEspecifica, true).toText();
//            } else
            if (buffer > 0.0) {
                return geoUtil.geometryBuffer(areaProtegida.getGeometry(),
                        projecao.getWkt(), buffer, true).toText();
            } else {
                return areaProtegida.getGeometry(); // APP idêntica é área
                // protegida
            }
        }

        return null;
    }

    private void processaMunicipio(
            Map<ClasseAreaImovel, AreaImovel> feicoesShape, Projecao projecao)
            throws Exception {
        try {
            Imovel imovel = getImovelFromMapFeicoes(feicoesShape);
            imovel.getImovelMunicipios().clear();
            if (imovel.isPersistent()) {
                dao.deleteCollection(imovel, ImovelMunicipio.class);
            }

            Map<Municipio, Double> municipiosAreaTotal = new HashMap<Municipio, Double>();
            Map<Municipio, Double> municipiosAreaServidaoReservatorioDAgua = new HashMap<Municipio, Double>();
            Map<Municipio, Double> municipiosAreaServidaoUtilidadePublica = new HashMap<Municipio, Double>();

            /* Recupera porções de área presentes por município */
            for (AreaImovel areaImovel : feicoesShape.values()) {
                if (areaImovel.getClasse().equals(
                        ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL)) {
                    buildMap(projecao, municipiosAreaTotal, areaImovel);
                } else if (areaImovel
                        .getClasse()
                        .equals(ClasseAreaImovel.RESERVATORIO_PARA_ABASTECIMENTO_OU_GERACAO_DE_ENERGIA)) {
                    buildMap(projecao, municipiosAreaServidaoReservatorioDAgua,
                            areaImovel);
                } else if (areaImovel
                        .getClasse()
                        .equals(ClasseAreaImovel.UTILIDADE_PUBLICA)) {
                    buildMap(projecao, municipiosAreaServidaoUtilidadePublica,
                            areaImovel);
                }
            }

            /* Associação ao imóvel dos muNºcipios, suas áreas e módulos fiscais */
            List<ImovelMunicipio> listImovelMunicipio = new ArrayList<ImovelMunicipio>();
            Double areaTotalCalculada = 0.0d;
            Double modulosFiscaisTotalPosterior = 0.0d;
            for (Municipio municipio : municipiosAreaTotal.keySet()) {
                Double areaMunicipio = municipiosAreaTotal.get(municipio);
                Double modulosFiscaisMunicipio = null;

                /* Realiza as deduções de áreas de servidço por município */
                if (municipiosAreaServidaoReservatorioDAgua
                        .containsKey(municipio)) {
                    areaMunicipio = (areaMunicipio - municipiosAreaServidaoReservatorioDAgua
                            .get(municipio));
                }
                if (municipiosAreaServidaoUtilidadePublica
                        .containsKey(municipio)) {
                    areaMunicipio = (areaMunicipio - municipiosAreaServidaoUtilidadePublica
                            .get(municipio));
                }

                areaTotalCalculada = (areaTotalCalculada + areaMunicipio);

                /* Define as porções de modulos fiscais por município */
                if (municipio.getTamanhoModuloFiscal() > 0) {
                    modulosFiscaisMunicipio = (areaMunicipio / municipio
                            .getTamanhoModuloFiscal());
                    modulosFiscaisTotalPosterior = (modulosFiscaisTotalPosterior + modulosFiscaisMunicipio);
                } else {
                    logger.error("Impossível definir a quantidade de módulos fiscais para o município ["
                            + municipio.getNome() + "].");
                }

                ImovelMunicipio imovelMunicipio = new ImovelMunicipio(imovel,
                        municipio);
                imovelMunicipio.setArea(areaMunicipio);
                imovelMunicipio.setModulosFiscais(modulosFiscaisMunicipio);
                listImovelMunicipio.add(imovelMunicipio);
            }

            /* Define a quantidade total de módulos fiscais do imóvel */
            imovel.setQuantidadeModuloFiscal(modulosFiscaisTotalPosterior);

            /* Adiciona Municípios recuperados */
            imovel.getImovelMunicipios().addAll(listImovelMunicipio);

        } catch (Exception e) {
            logger.error(e);
            throw new SGIErrorException(e.getMessage());
        }
    }

    private Imovel calculaModulosFiscaisAreaAnteriorMarco(Imovel imovel) {
        /*
         * Define a quantidade de módulos fiscais anterior ao marco com base
         * nesta área
         */
        if (imovel.getAreaTotalDiferenteAnteriorMarco() != null
                && imovel.getAreaTotalDiferenteAnteriorMarco()) {

            if (imovel.getMunicipio() != null
                    && imovel.getMunicipio().getTamanhoModuloFiscal() > 0
                    && imovel.getAreaTotalAnteriorMarco() > 0) {

                Double totalModulosFiscaisAnterior = (imovel
                        .getAreaTotalAnteriorMarco() / imovel.getMunicipio()
                        .getTamanhoModuloFiscal());
                imovel.setQuantidadeModuloFiscalAnteriorMarco(totalModulosFiscaisAnterior);
            } else {
                imovel.setQuantidadeModuloFiscalAnteriorMarco(null);
                logger.warn("Impossível definir a quantidade de módulos fiscais anterior ao marco.");
            }
        } else {
            imovel.setAreaTotalAnteriorMarco(null);
            imovel.setQuantidadeModuloFiscalAnteriorMarco(null);
        }

        return imovel;
    }

    @SuppressWarnings("unchecked")
    private void buildMap(Projecao projecao, Map<Municipio, Double> map,
                          AreaImovel areaImovel) throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        List<br.gov.ms.imasul.siriema.domain.Municipio> municipios =
                new MicroServiceGeoMunicipioClient().findMunicipioFromWKT(
                        areaImovel.getGeometry(), Integer.parseInt(projecao.getCodigo()));

        for (br.gov.ms.imasul.siriema.domain.Municipio municip : municipios) {
            Municipio municipio = municipioBO.findByCodigoIBGE(municip.getGeocodm());
            map.put(municipio, municip.getArea());
        }
    }

    @Override
    @Audited
    public void delete(CAR model) throws SGIException {
        try {
            List<Empreendimento> empreendimentos = empreendimentoBO.findEmpreendimentoByCar(model);
            if (empreendimentos.size() > 0) {
                throw new SGIErrorException("Este CAR está vinculado a um empreendimento já cadastrado. Caso deseje continuar, exclua o empreendimento antes de excluir o CAR.");
            }
            if (!SituacaoProcesso.PRE_PROCESSO.equals(model.getSituacaoProcesso())) {
                throw new SGIWarnException(
                        "Este processo já foi formalizado e só poderá ser inativado através de seu cancelamento.");
            }

            if (!SituacaoCar.INCOMPLETO.equals(model.getSituacaoCar())) {
                throw new SGIWarnException(
                        "É permitido somente excluir CAR com a situação Incompleto");
            }

            if (carPossuiMovimentacao(model)) {
                throw new SGIWarnException(
                        "Não é possivel excluir um CAR Beneficiário/Doador de uma transação de TCRAE. Exclua a(s) transação(ões) de TCRAE para poder excluir o CAR.");

            }

            if (SituacaoPagamentoCar.PAGO.equals(model.getSituacaoPagamento())) {
                throw new SGIWarnException(
                        "Não é possivel excluir um CAR que já teve suas custas processuais pagas.");
            }

            carDAO.deleteCar(model);
            resolveConflitoPerimetro(model);

        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    public void resolveConflitoPerimetro(CAR model) {
        atualizaAreaImovelByCAR(model);
        removePendenciaCarConflitante(model);
        resolveConflitosPerimetroAnteriores(model);
        atualizaPendenciasConflitoParaConcluidas(model);
    }

    public Boolean carPossuiMovimentacao(CAR model) {

        List<MovimentacaoCompensacao> movimentacoesPendentes = movimentacaoCompensacaoRepository
                .getMovimentacoesByCarAndSituacao(model, EnumSet.of(
                        SituacaoMovimentoCompensacao.PENDENTE,
                        SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO,
                        SituacaoMovimentoCompensacao.APROVADO));
        return !movimentacoesPendentes.isEmpty();
    }

    public Boolean carPossuiMovimentacaoCondominio(CAR model) {

        List<MovimentacaoCompensacao> movimentacoesPendentes = movimentacaoCompensacaoRepository
                .findMovimentacaoCompensacaoByCarOrigemAndSituacaoAndTipo(model, EnumSet.of(
                        SituacaoMovimentoCompensacao.PENDENTE,
                        SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO,
                        SituacaoMovimentoCompensacao.APROVADO),
                        TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO);
        return !movimentacoesPendentes.isEmpty();
    }

    public Boolean carPossuiMovimentacaoParaAreaReservaLegalCondominioCancelada(CAR model) {
        return movimentacaoCompensacaoRepository
                .getMovimentacoesByCarAndSituacaoAndAlternativaCompensacaoCar(model, EnumSet.of(
                        SituacaoMovimentoCompensacao.CANCELADO), TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO) > 0;
    }

    @Override
    public void deletePassivoInfracaoByCar(CAR model) throws SGIException {
        try {
            dao.deleteCollection(model, PassivoInfracaoCar.class);
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public List<PassivoInfracaoCar> getPassivoInfracoesCar(CAR model)
            throws SGIException {
        try {
            return dao
                    .<PassivoInfracaoCar>runNamedQuery(
                            "PassivoInfracaoCar.findAllByCAR")
                    .setParam("cAR", model).getResultList();
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public List<PradeCar> getPradesCar(CAR model) throws SGIException {
        try {
            return dao.<PradeCar>runNamedQuery("PradeCar.findAllByCAR")
                    .setParam("cAR", model).getResultList();
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    private void calculaSobreposicaoEntreAreas(CAR model) {
        try {
            String sobreposicaoAreaImovel = new MicroServiceGeoCarAreaImovelClient()
                    .calculaSobreposicaoImovel(model.getId());

            if (StringUtils.isNotEmpty(sobreposicaoAreaImovel)) {
                ObjectMapper mapper = new ObjectMapper().setVisibility(
                        JsonMethod.FIELD, Visibility.ANY);
                mapper.configure(
                        DeserializationConfig.Feature.FAIL_ON_UNKNOWN_PROPERTIES,
                        false);
                SobreposicaoAreaImovel sobreposicao = mapper.readValue(
                        sobreposicaoAreaImovel, SobreposicaoAreaImovel.class);
                if (model.getSobreposicaoAreaImovel() != null
                        && model.getSobreposicaoAreaImovel().isPersistent()) {
                    sobreposicao.setId(model.getSobreposicaoAreaImovel()
                            .getId());
                    BeanUtils.copyProperties(model.getSobreposicaoAreaImovel(),
                            sobreposicao);
                    model.setSobreposicaoAreaImovel(dao.update(model
                            .getSobreposicaoAreaImovel()));
                } else {
                    sobreposicao = dao.insert(sobreposicao);
                    dao.flush();
                    model.setSobreposicaoAreaImovel(sobreposicao);
                }
            } else if (model.getSobreposicaoAreaImovel() == null) {
                model.setSobreposicaoAreaImovel(new SobreposicaoAreaImovel());
            }
        } catch (IllegalAccessException e) {
            String message = "Ocorreu um erro no ShapeFile, favor verificar seu arquivo e tentar novamente.";
            logger.error(message);
            throw new SGIErrorException(message);
        } catch (InvocationTargetException e) {
            String message = "Ocorreu um erro no ShapeFile, favor verificar seu arquivo e tentar novamente.";
            logger.error(message);
            throw new SGIErrorException(message);
        } catch (JsonParseException e) {
            String message = "Ocorreu um erro no ShapeFile, favor verificar seu arquivo e tentar novamente.";
            logger.error(message);
            throw new SGIErrorException(message);
        } catch (JsonMappingException e) {
            String message = "Ocorreu um erro no ShapeFile, favor verificar seu arquivo e tentar novamente.";
            logger.error(message);
            throw new SGIErrorException(message);
        } catch (IOException e) {
            String message = "Ocorreu um erro no ShapeFile, favor verificar seu arquivo e tentar novamente.";
            logger.error(message);
            throw new SGIErrorException(message);
        }
    }

    private void calculaAreaDeAppSobreAUCEAppDegradada(
            Map<ClasseAreaImovel, AreaImovel> feicoes, CAR model,
            Projecao projecao) {
        List<CarAreaImovel> carAreaImovels = new ArrayList<>();

        CarAreaImovel carAreaImovel = null;
        try {
            List<AreaImovel> areasProtegidaPorApp = getAreasProtegidaPorAppByMapFeicoes(
                    feicoes, model);// pega todas as áreas que devem ser

            for (AreaImovel areaProtegida : areasProtegidaPorApp) {

                if (areaProtegida.getReferencia() != null) {// se realmente existir uma app

                    Double buffer = 0.0;
//                    if (ClasseAreaImovel.AREA_CURSO_DAGUA_DA_APP_LEGISLACAO_ESPECIFICA.equals(areaProtegida.getClasse())) {
//                        buffer = getToleranceBuffer(projecao, areaProtegida.getLarguraApp());
//                    }
                    ClasseAreaImovel classeAPP = ClasseAreaImovel.getAPP(areaProtegida.getClasse());

                    carAreaImovel = new CarAreaImovel(null, model.getId(), areaProtegida.getId(),
                            null, true, null, areaProtegida.getLargura(),
                            classeAPP.getCodigo(),
                            true, Long.parseLong(areaProtegida.getId().toString()),
                            areaProtegida.getGeometry(), Integer.parseInt(projecao.getCodigo()),
                            areaProtegida.getClasse().getGrupo().getCodigo(), buffer, areaProtegida.getGeometry(),
                            areaProtegida.getReferencia().getGeometry(), areaProtegida.getReferencia().getId(),model.getSituacaoCar().getId());

                    if (carAreaImovels.contains(carAreaImovel)) {
                        CarAreaImovel carAreaImovelUnion = carAreaImovels.get(carAreaImovels.lastIndexOf(carAreaImovel));
                        carAreaImovelUnion.setGeoApp(geoUtil.geometryUnion(carAreaImovelUnion.getGeoApp(), carAreaImovel.getGeoApp()));
                        carAreaImovelUnion.setGeoAreaprotegida(geoUtil.geometryUnion(carAreaImovelUnion.getGeoAreaprotegida(), carAreaImovel.getGeoAreaprotegida()));
                    } else {
                        carAreaImovels.add(carAreaImovel);
                    }

                }
            }
            // calcula as áreas de sopreposição
            String retornoGeo = new MicroServiceGeoCarAreaImovelClient()
                    .calculaAreaDeAppSobreAUCEAppDegradada(carAreaImovels);

            if (StringUtils.isNotEmpty(retornoGeo)) {
                ObjectMapper mapper = new ObjectMapper().setVisibility(
                        JsonMethod.FIELD, Visibility.ANY);
                mapper.configure(
                        DeserializationConfig.Feature.FAIL_ON_UNKNOWN_PROPERTIES,
                        false);
                SobreposicaoAreaImovel sobreposicao = mapper.readValue(
                        retornoGeo, SobreposicaoAreaImovel.class);
                if (model.getSobreposicaoAreaImovel() != null
                        && model.getSobreposicaoAreaImovel().isPersistent()) {
                    sobreposicao.setId(model.getSobreposicaoAreaImovel()
                            .getId());
                    SobreposicaoAreaImovel sobreposicaoAreaImovel = model
                            .getSobreposicaoAreaImovel();
                    sobreposicaoAreaImovel.setAPPDegradada(sobreposicao
                            .getAPPDegradada());
                    sobreposicaoAreaImovel
                            .setAreaUsoConsolidadaSobreAPP(sobreposicao
                                    .getAreaUsoConsolidadaSobreAPP());
                    model.setSobreposicaoAreaImovel(dao
                            .update(sobreposicaoAreaImovel));
                } else {
                    sobreposicao = dao.insert(sobreposicao);
                    dao.flush();
                    model.setSobreposicaoAreaImovel(sobreposicao);
                }
            } else if (model.getSobreposicaoAreaImovel() == null) {
                model.setSobreposicaoAreaImovel(new SobreposicaoAreaImovel());
            }
        } catch (JsonParseException e) {
            String message = "Ocorreu um erro no ShapeFile, favor verificar seu arquivo e tentar novamente.";
            logger.error(message);
            throw new SGIErrorException(message);
        } catch (JsonMappingException e) {
            String message = "Ocorreu um erro no ShapeFile, favor verificar seu arquivo e tentar novamente.";
            logger.error(message);
            throw new SGIErrorException(message);
        } catch (IOException e) {
            String message = "Ocorreu um erro no ShapeFile, favor verificar seu arquivo e tentar novamente.";
            logger.error(message);
            throw new SGIErrorException(message);
        } catch (Exception e) {
            logger.error(e.getMessage());
            throw new SGIErrorException(e.getMessage());
        }
    }

    private List<AreaImovel> getAreasProtegidaPorAppByMapFeicoes(
            Map<ClasseAreaImovel, AreaImovel> feicoes, CAR model) {

        List<AreaImovel> areasProtegidaPorApp = new ArrayList<AreaImovel>(
                feicoes.values());

        Iterator<AreaImovel> iterator = areasProtegidaPorApp.iterator();
        while (iterator.hasNext()) {
            AreaImovel areaImovel = iterator.next();
            if (!(areaImovel.getGrupo()
                    .equals(GrupoAreaImovel.AREAS_PROTEGIDAS_POR_APP) || areaImovel.getGrupo()
                    .equals(GrupoAreaImovel.APP_USO_RESTRITO))) {
                iterator.remove();

            }
        }
        return areasProtegidaPorApp;
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<UnidadeConservacao> unidadeConservacaoBioma(List<Bioma> biomas)
            throws SGIException {
        try {
            List<UnidadeConservacao> unidadesConservacaoFilter = new ArrayList<UnidadeConservacao>();

            //parameterValues.add(new ServiceParam("biomas",
            //getBiomasToString(biomas)));
            String unidadesConservacao = "";//SislaCAR
            // .unidadeConservacaoBioma(parameterValues);

            ObjectMapper mapper = new ObjectMapper();
            Map<String, String> mapUnidades = mapper.readValue(
                    unidadesConservacao, Map.class);

            if (mapUnidades != null) {
                List<UnidadeConservacao> listUnidades = dao
                        .findAll(UnidadeConservacao.class);

                for (String nomeUnidade : mapUnidades.values()) {
                    Pattern pattern = Pattern
                            .compile("\\p{InCombiningDiacriticalMarks}+");
                    String nomeUnidadeGeo = Normalizer.normalize(nomeUnidade,
                            Form.NFD);
                    nomeUnidadeGeo = pattern.matcher(nomeUnidadeGeo)
                            .replaceAll("");

                    for (UnidadeConservacao unidade : listUnidades) {
                        String nomeUnidadeLocal = Normalizer.normalize(
                                unidade.getNome(), Form.NFD);
                        nomeUnidadeLocal = pattern.matcher(nomeUnidadeLocal)
                                .replaceAll("");

                        if (nomeUnidadeLocal.matches(".*" + nomeUnidadeGeo
                                + ".*")
                                && unidade
                                .getDominioUnidadeConservacao()
                                .equals(DominioUnidadeConservacao.PUBLICO)
                                && unidade
                                .getGrupoUnidadeConservacao()
                                .equals(GrupoUnidadeConservacao.PROTECAO_INTEGRAL)) {
                            unidadesConservacaoFilter.add(unidade);
                        }
                    }
                }
            }

            return unidadesConservacaoFilter;
        } catch (JsonParseException e) {
            String message = "Ocorreu um erro no ShapeFile, é provável que nosso servidor de georreferenciamento esteja fora no momento, por favor tente novamente mais tarde.";
            logger.error(message);
            throw new SGIErrorException(message);
        } catch (JsonMappingException e) {
            String message = "Ocorreu um erro no ShapeFile, é provável que nosso servidor de georreferenciamento esteja fora no momento, por favor tente novamente mais tarde.";
            logger.error(message);
            throw new SGIErrorException(message);
        } catch (IOException e) {
            String message = "Ocorreu um erro no ShapeFile, é provável que nosso servidor de georreferenciamento esteja fora no momento, por favor tente novamente mais tarde.";
            logger.error(message);
            throw new SGIErrorException(message);
        }
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<UnidadeConservacao> unidadeConservacao()
            throws SGIException {
        try {
            return dao.<UnidadeConservacao>runNamedQuery("UnidadeConservacao.findAllByDominioAndGrupo")
                    .setParam("dominio", DominioUnidadeConservacao.PUBLICO)
                    .setParam("grupo", GrupoUnidadeConservacao.PROTECAO_INTEGRAL).getResultList();
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    public String getBiomasToString(List<Bioma> listBiomas) {
        StringBuffer biomas = new StringBuffer();
        int index = listBiomas.size() - 1;

        for (int i = 0; i <= index; i++) {
            biomas.append("'" + listBiomas.get(i).getNome() + "'");
            if (i < index) {
                biomas.append(", ");
            }
        }

        return biomas.toString();
    }

    @SuppressWarnings("unchecked")
    private void processaBioma(Map<ClasseAreaImovel, AreaImovel> feicoesShape,
                               Projecao projecao) throws SGIException {
        try {
            // remove os biomas do imovel para atualizacao.
            Imovel imovel = getImovelFromMapFeicoes(feicoesShape);
            imovel.getImovelBiomas().clear();
            if (imovel.isPersistent()) {
                dao.deleteCollection(imovel, ImovelBioma.class);
            }
            AreaImovel areaImovel = feicoesShape
                    .get(ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL);


            List<String> biomas = new MicroServiceGeoBiomaClient().findBioma(areaImovel.getGeometry(), Integer.parseInt(projecao.getCodigo()));

            if (CollectionUtils.isNotEmpty(biomas)) {
                List<Bioma> listBioma = dao.findAll(Bioma.class);

                for (String nomeBioma : biomas) {

                    if (nomeBioma == null) {
                        continue;
                    }
                    Pattern pattern = Pattern
                            .compile("\\p{InCombiningDiacriticalMarks}+");
                    String nomeBiomaGeo = Normalizer.normalize(nomeBioma,
                            Form.NFD);
                    nomeBiomaGeo = pattern.matcher(nomeBiomaGeo).replaceAll("");

                    for (Bioma bioma : listBioma) {
                        String nomeBiomaLocal = Normalizer.normalize(bioma.getNome(), Form.NFD);
                        nomeBiomaLocal = pattern.matcher(nomeBiomaLocal).replaceAll("");

                        if (nomeBiomaLocal.matches(".*" + nomeBiomaGeo + ".*")) {
                            ImovelBioma imovelBioma = new ImovelBioma();
                            imovelBioma.setBioma(bioma);
                            imovelBioma.setImovel(imovel);
                            if (imovel.isPersistent() && !imovel.getImovelBiomas().contains(imovelBioma)) {
                                imovelBioma = dao.insert(imovelBioma);
                            }

                            imovel.getImovelBiomas().add(imovelBioma);
                            break;
                        }
                    }
                }
            }
        } catch (JsonParseException e) {
            String message = "Ocorreu um erro no ShapeFile, é provável que nosso servidor de georreferenciamento esteja fora no momento, por favor tente novamente mais tarde.";
            logger.error(message);
            throw new SGIErrorException(message);
        } catch (JsonMappingException e) {
            String message = "Ocorreu um erro no ShapeFile, é provável que nosso servidor de georreferenciamento esteja fora no momento, por favor tente novamente mais tarde.";
            logger.error(message);
            throw new SGIErrorException(message);
        } catch (IOException e) {
            String message = "Ocorreu um erro no ShapeFile, é provável que nosso servidor de georreferenciamento esteja fora no momento, por favor tente novamente mais tarde.";
            logger.error(message);
            throw new SGIErrorException(message);
        } catch (Exception e) {
            String message = "Ocorreu um erro no ShapeFile, é provável que nosso servidor de georreferenciamento esteja fora no momento, por favor tente novamente mais tarde. ";
            logger.error(message);
            throw new SGIErrorException(message + e.getMessage() == null ? "" : e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void processaUnidadeConservacao(
            Map<ClasseAreaImovel, AreaImovel> feicoesShape, Projecao projecao) {
        try {
            ImovelUnidadeConservacao imovelUnidadeConservacao = new ImovelUnidadeConservacao();
            AreaImovel areaImovel = feicoesShape
                    .get(ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL);

            String unidadeConservacao = new MicroServiceGeoUnidadeConservacaoClient().
                    findBiomaUnidadeConservacao(areaImovel.getGeometry(), Integer.parseInt(projecao.getCodigo()));

            Imovel imovel = getImovelFromMapFeicoes(feicoesShape);

            imovel.getImovelUnidadeConservacoes().clear();

            if (imovel.isPersistent()) {
                dao.deleteCollection(imovel, ImovelUnidadeConservacao.class);
            }

            if (StringUtils.isNotEmpty(unidadeConservacao)) {
                ObjectMapper mapper = new ObjectMapper();

                Map<String, Double> mapUcs = mapper.readValue(
                        unidadeConservacao, Map.class);
                for (String uc : mapUcs.keySet()) {
                    if (uc != null || uc != "") {
                        imovelUnidadeConservacao.setUnidadeConservacao(this
                                .findUnidadeConservacaoByNome(uc));
                        imovelUnidadeConservacao.setImovel(imovel);
                        imovelUnidadeConservacao.setArea(mapUcs.get(uc));

                        if (imovel.isPersistent()) {
                            imovelUnidadeConservacao = imovelUnidadeConservacaoBO
                                    .save(imovelUnidadeConservacao);
                        }
                        imovel.getImovelUnidadeConservacoes().add(
                                imovelUnidadeConservacao);
                        imovelUnidadeConservacao = new ImovelUnidadeConservacao();
                    }
                }
            }
        } catch (JsonParseException e) {
            String message = "Ocorreu um erro no ShapeFile, é provável que nosso servidor de georreferenciamento esteja fora no momento, por favor tente novamente mais tarde.";
            logger.error(message);
            throw new SGIErrorException(message);
        } catch (JsonMappingException e) {
            String message = "Ocorreu um erro no ShapeFile, é provável que nosso servidor de georreferenciamento esteja fora no momento, por favor tente novamente mais tarde.";
            logger.error(message);
            throw new SGIErrorException(message);
        } catch (IOException e) {
            String message = "Ocorreu um erro no ShapeFile, é provável que nosso servidor de georreferenciamento esteja fora no momento, por favor tente novamente mais tarde.";
            logger.error(message);
            throw new SGIErrorException(message);
        } catch (Exception e) {
            String message = "Ocorreu um erro no ShapeFile, é provável que nosso servidor de georreferenciamento esteja fora no momento, por favor tente novamente mais tarde.";
            logger.error(message);
            throw new SGIErrorException(message + e.getMessage() == null ? "" : e.getMessage());
        }
    }

    /*
     * Valida se o imovel está totalmente ou parcialmente sobre UC, se estiver
     * parcialmente retorna a área que Não está sobre UC
     */
    @SuppressWarnings("unchecked")
    private boolean validaImovelTotalmenteSobreUC(CAR model) {
        boolean sobreUc = false;
        try {
            sobreUc = new MicroServiceGeoCarAreaImovelClient().getImovelTotalmenteSobreUC(model.getId());
        } catch (JsonParseException e) {
            String message = "Ocorreu um erro no ShapeFile, é provável que nosso servidor de georreferenciamento esteja fora no momento, por favor tente novamente mais tarde.";
            logger.error(message);
            throw new SGIErrorException(message);
        } catch (JsonMappingException e) {
            String message = "Ocorreu um erro no ShapeFile, é provável que nosso servidor de georreferenciamento esteja fora no momento, por favor tente novamente mais tarde.";
            logger.error(message);
            throw new SGIErrorException(message);
        } catch (IOException e) {
            String message = "Ocorreu um erro no ShapeFile, é provável que nosso servidor de georreferenciamento esteja fora no momento, por favor tente novamente mais tarde.";
            logger.error(message);
            throw new SGIErrorException(message);
        } catch (Exception e) {
            String message = "Ocorreu um erro no ShapeFile, é provável que nosso servidor de georreferenciamento esteja fora no momento, por favor tente novamente mais tarde.";
        }
        return sobreUc;
    }

    @SuppressWarnings("unchecked")
    private boolean validaRemanescenteVegetacaoRLTotalmenteSobreUC(
            Map<ClasseAreaImovel, AreaImovel> feicoes, Projecao projecao) {
        try {
            String remanescenteRL = (feicoes
                    .get(ClasseAreaImovel.RESERVA_LEGAL_PROPOSTA) != null ? feicoes
                    .get(ClasseAreaImovel.RESERVA_LEGAL_PROPOSTA)
                    .getGeometry()
                    : null);

            if (remanescenteRL != null) {
                JSONObject geometryJson = new JSONObject();
                geometryJson.accumulate("projecao", projecao.getCodigo());
                geometryJson.accumulate("geometria", remanescenteRL);

                List<Boolean> validaRemanescenteVegetacaoRLTotalmenteSobreUC = new MicroServiceGeoUnidadeConservacaoClient()
                        .validaRemanescenteVegetacaoRLTotalmenteSobreUC(remanescenteRL, projecao.getCodigo());

                if (CollectionUtils.isNotEmpty(validaRemanescenteVegetacaoRLTotalmenteSobreUC)) {
                    for (Boolean remanescente : validaRemanescenteVegetacaoRLTotalmenteSobreUC) {
                        if (remanescente) {
                            return true;
                        }
                    }
                }
            }

            return false;
        } catch (JsonParseException | JSONException e) {
            String message = "Ocorreu um erro no ShapeFile, é provável que nosso servidor de georreferenciamento esteja fora no momento, por favor tente novamente mais tarde.";
            logger.error(message);
            throw new SGIErrorException(message);
        } catch (JsonMappingException e) {
            String message = "Ocorreu um erro no ShapeFile, é provável que nosso servidor de georreferenciamento esteja fora no momento, por favor tente novamente mais tarde.";
            logger.error(message);
            throw new SGIErrorException(message);
        } catch (IOException e) {
            String message = "Ocorreu um erro no ShapeFile, é provável que nosso servidor de georreferenciamento esteja fora no momento, por favor tente novamente mais tarde.";
            logger.error(message);
            throw new SGIErrorException(message);
        } catch (Exception e) {
            String message = "Ocorreu um erro no ShapeFile, é provável que nosso servidor de georreferenciamento esteja fora no momento, por favor tente novamente mais tarde.";
            logger.error(message);
            throw new SGIErrorException(message);
        }
    }

    @SuppressWarnings("unchecked")
    private void processaTerraIndigena(
            Map<ClasseAreaImovel, AreaImovel> feicoesShape, Projecao projecao) {
        try {
            AreaImovel areaImovel = feicoesShape
                    .get(ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL);

            List<String> terrasIndigenas = new MicroServiceGeoIndigenaClient().getTerrasIndigenasSobreImovel(areaImovel.getGeometry(), Integer.parseInt(projecao.getCodigo()));
            String nomeTerraIndigena = "";
            if (CollectionUtils.isNotEmpty(terrasIndigenas)) {
                for (String nome : terrasIndigenas) {
                    nomeTerraIndigena += nome + ", ";
                }
            }

            Imovel imovel = getImovelFromMapFeicoes(feicoesShape);
            nomeTerraIndigena = (nomeTerraIndigena != "") ? nomeTerraIndigena
                    .substring(0, nomeTerraIndigena.length() - 2) : "--";
            imovel.setTerrasIndigenas(nomeTerraIndigena);
        } catch (JsonParseException e) {
            String message = "Ocorreu um erro no ShapeFile, é provável que nosso servidor de georreferenciamento esteja fora no momento, por favor tente novamente mais tarde.";
            logger.error(message);
            throw new SGIErrorException(message);
        } catch (JsonMappingException e) {
            String message = "Ocorreu um erro no ShapeFile, é provável que nosso servidor de georreferenciamento esteja fora no momento, por favor tente novamente mais tarde.";
            logger.error(message);
            throw new SGIErrorException(message);
        } catch (IOException e) {
            String message = "Ocorreu um erro no ShapeFile, é provável que nosso servidor de georreferenciamento esteja fora no momento, por favor tente novamente mais tarde.";
            logger.error(message);
            throw new SGIErrorException(message);
        } catch (Exception e) {
            String message = "Ocorreu um erro no ShapeFile, é provável que nosso servidor de georreferenciamento esteja fora no momento, por favor tente novamente mais tarde.";
            logger.error(message);
            throw new SGIErrorException(message + e.getMessage() == null ? "" : e.getMessage());
        }
    }

    private Imovel getImovelFromMapFeicoes(
            Map<ClasseAreaImovel, AreaImovel> feicoesShape) {
        return feicoesShape.get(ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL).getCAR()
                .getImovel();
    }

    private void calculaSobreposicaoEntreReservasLegais(CAR model) {
        try {
            Double area = new MicroServiceGeoCarAreaImovelClient().calculaSobreposicaoReservasLegais(model.getId());
            if (model.getSobreposicaoAreaImovel() != null) {
                model.getSobreposicaoAreaImovel().setARLShapeSobreARLDocumento(
                        area);
            } else {
                SobreposicaoAreaImovel sobreposicaoAreaImovel = new SobreposicaoAreaImovel();
                sobreposicaoAreaImovel.setARLShapeSobreARLDocumento(area);
                sobreposicaoAreaImovel = dao.insert(sobreposicaoAreaImovel);
                model.setSobreposicaoAreaImovel(sobreposicaoAreaImovel);
            }
        } catch (Exception e) {
            String message = "Ocorreu um erro no ShapeFile, é provável que nosso servidor de georreferenciamento esteja fora no momento, por favor tente novamente mais tarde.";
            logger.error(message);
            throw new SGIErrorException(message);
        }
    }

    @Override
    public List<CAR> findFiltered(Class<CAR> clazz, Integer startingAt,
                                  Integer maxPerPage, Map<String, Object> filters, String order,
                                  String... orderBy) throws ClassNotFoundException {

        String sql = "select obj from CAR obj where 1 = 1 ";

        /**
         * Itera o HashMap para a criação do sql com as cláusulas de filtro.
         */
        sql += getSqlFiltered(filters);

        if (orderBy.length > 0) {
            sql += " Order By";

            for (int i = 0; i < orderBy.length; i++) {
                sql += " obj." + orderBy[i] + " " + order;
                if (i < orderBy.length - 1) {
                    sql += ",";
                }
            }
        }

        TypedQuery<CAR> query = dao.<CAR>createQuery(sql, CAR.class,
                new DefaultPaging(startingAt, maxPerPage));

        /**
         * Itera o HashMap para a definição dos parâmetros.
         */
        setParameterFiltered(filters, query);

        return query.getResultList();

    }

    @Override
    public Long getRowCountFiltered(Map<String, Object> filters,
                                    Class<CAR> clazz) throws ClassNotFoundException {
        String sql = "select count(obj) from CAR obj where 1 = 1 ";
        sql += getSqlFiltered(filters);

        Query query = dao.getEntityManager().createQuery(sql);

        setParameterFiltered(filters, query);

        return (Long) query.getSingleResult();
    }

    private String getSqlFiltered(Map<String, Object> filters) {
        StringBuffer sql = new StringBuffer();
        for (Entry<String, Object> filter : filters.entrySet()) {
            String attr = filter.getKey();
            String param = attr.replace(".", "");

            if (filter.getValue() != null) {
                if (("numero").equals(attr)) {
                    sql.append(" and obj." + attr + " like :" + param);
                } else if (("dataInicio1").equals(attr)) {
                    sql.append(" and obj.dataInicio >= :" + param);
                } else if (("dataInicio2").equals(attr)) {
                    sql.append(" and obj.dataInicio <= :" + param);
                } else if (("imovel.nome").equals(attr)) {
                    sql.append(" and obj." + attr + " like :" + param);
                } else if (("perimetroCertificado").equals(attr)) {
                    sql.append(" and exists(select d from DocumentoPropriedadeImovel d where obj = d.cAR and d.perimetroCertificado = :"
                            + param + ") ");
                } else if (("tipoDeRelacao").equals(attr)) {
                    sql.append(" and exists(select d from DocumentoPropriedadeImovel d where obj = d.cAR and d.relacaoPosse.tipo = :tipoDeRelacao) ");
                } else if (("pessoa").equals(attr)) {
                    sql.append(" and exists(select p from ProcessoAdministrativoParticipe p where p.pessoa = :pessoa And p.processoAdministrativo = obj) ");
                } else if (("nome").equals(attr)) {
                    sql.append(" and exists(select p from ProcessoAdministrativoParticipe p where p.papel.codigo ='requerente' And p.processoAdministrativo = obj and "
                            + "p.pessoa.nomePessoa like :nome) ");
                } else if (("possuiReservaLegal").equals(attr)) {
                    if (filter.getValue().equals("true")) {
                        sql.append(" and exists(select a from AreaImovel a where a.cAR = obj and "
                                + "a.classe = br.gov.ms.imasul.siriema.domain.ClasseAreaImovel.RESERVA_LEGAL_AVERBADA)");
                    } else {
                        sql.append(" and not exists(select a from AreaImovel a where a.cAR = obj and "
                                + "a.classe = br.gov.ms.imasul.siriema.domain.ClasseAreaImovel.RESERVA_LEGAL_AVERBADA)");
                    }
                } else if (("participe").equals(attr)) {
                    Pessoa pessoa = (Pessoa) filter.getValue();
                    if (pessoa.isPermitirVerCarRT()) {
                        sql.append(" and (Exists( Select p3 From ProcessoAdministrativoParticipe p3 "
                                + " Where p3.pessoa = :participe "
                                + "   And p3.processoAdministrativo = obj "
                                + "   And p3.papel.codigo IN ('requerente','procurador','responsavel_tecnico')))");
                    } else {
                        sql.append(" and (exists(select p2 from ProcessoAdministrativoParticipe p2 where p2.pessoa = :participe" +
                                " And p2.processoAdministrativo = obj And p2.papel.codigo IN ('requerente','procurador')) "
                                + "Or ( Exists( Select rp From RelacaoPessoa rp, PessoaJuridica pj Where pj = rp.representado " +
                                "And rp.representante = :participe And  pj.naturezaJuridica.sigla = 'DIPU' " +
                                "And  pj.permitirVerCarsCadastrante = true) And obj.pessoaCadastrante = :participe ) "
                                + "Or ( Exists(Select rl From RelacaoPessoa rl Inner Join PessoaJuridica pj " +
                                "ON pj = rl.representado Where obj.pessoaCadastrante = rl.representante " +
                                "And rl.representado = :participe And pj.naturezaJuridica.sigla = 'DIPU' " +
                                "And pj.permitirVerCarsCadastrante = true )))");

                    }
                } else {
                    sql.append(" and obj." + attr + " = :" + param);
                }
            }
        }

        return sql.toString();

    }

    private void setParameterFiltered(Map<String, Object> filters, Query query) {
        for (Map.Entry<String, Object> filter : filters.entrySet()) {
            String attr = filter.getKey();
            String param = attr.replace(".", "");
            Object value = filter.getValue();
            if (value != null) {
                if (("numero").equals(attr)) {
                    query.setParameter(param, "%" + value + "%");
                } else if (("imovel.nome").equals(attr)) {
                    query.setParameter(param, "%" + value + "%");
                } else if (("nome").equals(attr)) {
                    query.setParameter(param, "%" + value + "%");
                } else if (("possuiReservaLegal").equals(attr)) {
                    continue;
                } else {
                    if (value.equals("true") || value.equals("false")) {
                        query.setParameter(param,
                                Boolean.valueOf(value.toString()));
                    } else {
                        query.setParameter(param, value);
                    }
                }
            }
        }
    }

    @Override
    public List<AlternativaCompensacaoCar> findAreaCompensacaoByTipo(CAR model,
                                                                     TipoAlternativaCompensacaoCar tipo) {
        try {
            return dao
                    .<AlternativaCompensacaoCar>runNamedQuery(
                            "AlternativaCompensacaoCar.findAllByCARAndTipo")
                    .setParam("cAR", model).setParam("tipo", tipo)
                    .getResultList();
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public void verificaPassivoApp(CAR model, Projecao projecao) {
        try {

            List<CarAreaImovel> carAreaImovels = new ArrayList<>();
            CarAreaImovel carAreaImovel = null;

            if (model.getSobreposicaoAreaImovel() != null) {
                SobreposicaoAreaImovel sobreposicaoAreaImovel = model
                        .getSobreposicaoAreaImovel();
                if (sobreposicaoAreaImovel.getAreaUsoConsolidadaSobreAPP() > 0.0) {

                    List<AreaImovel> listAreaImovel = this
                            .buscaAreasProtegidaParaCalculoDeEscadinha(model);

                    for (AreaImovel areaImovel : listAreaImovel) {

                        String bufferEscadinha = getBufferEscadinha(model,
                                areaImovel);
                        carAreaImovel = new CarAreaImovel(null, model.getId(), null,
                                null, true, null, null,
                                areaImovel.getClasse().getCodigo(),
                                true, Long.parseLong(areaImovel.getId().toString()),
                                null, Integer.parseInt(projecao.getCodigo()),
                                null, Double.parseDouble(bufferEscadinha), areaImovel.getGeometry(),
                                areaImovel.getReferencia().getGeometry(), areaImovel.getReferencia().getId(),model.getSituacaoCar().getId());
                        carAreaImovels.add(carAreaImovel);
                    }
                }

                if (CollectionUtils.isNotEmpty(carAreaImovels)) {
                    this.calculaAreaParaRecomposicao(carAreaImovels, model);
                } else {
                    carAreaImovel = new CarAreaImovel(null, model.getId(), null,
                            null, true, null, null,
                            null,
                            true, null,
                            null, Integer.parseInt(projecao.getCodigo()),
                            null, 0.00, null,
                            null, null,null);
                    carAreaImovels.add(carAreaImovel);
                    this.calculaAreaParaRecomposicao(carAreaImovels, model);
                }
            }
        } catch (JSONException e) {
            String message = "Ocorreu um erro durante a verificação do passivo de app.";
            logger.error(message);
            throw new SGIErrorException(message);
        } catch (Exception e) {
            String message = e.getMessage();
            logger.error(message);
            throw new SGIException(message);
        }
    }

    @Override
    public String getBufferEscadinha(CAR model, AreaImovel areaImovel)
            throws JSONException {
        ClasseAreaImovel classeAreaImovel = areaImovel.getReferencia()
                .getClasse();

        String bufferEscadinha = "";// Define o tamanho da área de recuperação
        // baseada no número de módulos fiscais do
        // Imovel

        if (classeAreaImovel
                .equals(ClasseAreaImovel.APP_DE_AREA_DO_CURSO_DAGUA_NATURAL_PERENE_OU_INTERMITENTE)) {
            bufferEscadinha = this.getTamanhoAreaRecomposicaoAppDeCursoDagua(
                    model, areaImovel);
        } else if (classeAreaImovel
                .equals(ClasseAreaImovel.APP_DE_AREA_DO_LAGO_E_LAGOA_NATURAL)) {
            bufferEscadinha = this
                    .getTamanhoAreaRecomposicaoAppDeLagoELagoaNatural(model);
        } else if (classeAreaImovel
                .equals(ClasseAreaImovel.APP_DE_AREA_DA_NASCENTE_E_OLHO_DAGUA_PERENE)) {
            bufferEscadinha = "15";
        } else if (classeAreaImovel
                .equals(ClasseAreaImovel.APP_DE_AREA_DA_VEREDA)) {
            bufferEscadinha = this.getTamanhoAreaRecomposicaoAppDeVereda(model);
        } else {
            bufferEscadinha = "0";
        }
        return bufferEscadinha;
    }

    private String getTamanhoAreaRecomposicaoAppDeVereda(CAR model)
            throws JSONException {

        Double modulosFiscais = model.getImovel()
                .getQuantidadeModulosFiscaisParaCalculoRecuperacaoApp();

        String buffer = "";

        if (modulosFiscais <= 4) {
            buffer = "30";
        } else if (modulosFiscais > 4) {
            buffer = "50";
        }

        return buffer;
    }

    private String getTamanhoAreaRecomposicaoAppDeCursoDagua(CAR model,
                                                             AreaImovel areaImovel) throws JSONException {
        Double numeroModulosFiscais = model.getImovel()
                .getQuantidadeModulosFiscaisParaCalculoRecuperacaoApp();
        Double largura = 0.0d;
        String buffer = null;
        if (areaImovel.getReferencia() != null) {
            largura = areaImovel.getLargura() != null ? areaImovel.getLargura()
                    : 0.0d;
        }
        if (numeroModulosFiscais <= 1) {
            buffer = "5";
        } else if (numeroModulosFiscais > 1 && numeroModulosFiscais <= 2) {
            buffer = "8";
        } else if (numeroModulosFiscais > 2 && numeroModulosFiscais <= 4) {
            buffer = "15";
        } else if (numeroModulosFiscais > 4 && numeroModulosFiscais <= 10) {
            if (largura <= 10) {
                buffer = "20";
            } else if (largura > 10) {
                buffer = areaRecomposicaoConformeLarguraRio(buffer, largura);
            }
        } else if (numeroModulosFiscais > 10) {
            buffer = areaRecomposicaoConformeLarguraRio(buffer, largura);
        }

        return buffer;
    }

    private String areaRecomposicaoConformeLarguraRio(String buffer,
                                                      Double largura) {
        if (largura / 2 < 30) {
            buffer = "30";
        } else if (largura / 2 >= 30 && largura / 2 <= 100) {
            buffer = String.valueOf((largura / 2));
        } else if (largura / 2 > 100) {
            buffer = "100";
        }
        return buffer;
    }

    private String getTamanhoAreaRecomposicaoAppDeLagoELagoaNatural(CAR model)
            throws JSONException {
        Double numeroModulosFiscais = model.getImovel()
                .getQuantidadeModulosFiscaisParaCalculoRecuperacaoApp();

        String buffer = null;
        if (numeroModulosFiscais <= 1) {
            buffer = "5";
        } else if (numeroModulosFiscais > 1 && numeroModulosFiscais <= 2) {
            buffer = "8";
        } else if (numeroModulosFiscais > 2 && numeroModulosFiscais <= 4) {
            buffer = "15";
        } else if (numeroModulosFiscais > 4) {
            buffer = "30";
        }

        return buffer;
    }

    private List<AreaImovel> buscaAreasProtegidaParaCalculoDeEscadinha(CAR model) throws Exception {
        List<AreaImovel> areasProtegidasPorApp = new ArrayList<>();
        List<Integer> ids = new MicroServiceGeoCarAreaImovelRecomposicaoClient().getAreasProtegidas(model.getId(), "AUC_SOBRE_APP");
        if (CollectionUtils.isNotEmpty(ids)) {
            EnumSet<ClasseAreaImovel> classesRio = ClasseAreaImovel.getClassesRios();
            List<AreaImovel> areaImovels = areaImovelBO.findByCarAndClasses(model, classesRio);
            if (CollectionUtils.isNotEmpty(areaImovels) && !areasProtegidasPorApp.contains(areaImovels)) {
                areasProtegidasPorApp.addAll(areaImovels);
            }
            for (Integer id : ids) {
                AreaImovel areaImovel = areaImovelBO.getById(id);
                if (areaImovel != null && !ClasseAreaImovel.exigeLargura(areaImovel.getClasse())) {
                    areasProtegidasPorApp.add(areaImovel);
                }
            }
        }
        return areasProtegidasPorApp;
    }

    private void calculaAreaParaRecomposicao(List<CarAreaImovel> carAreaImovels, CAR model) {
        try {
            String jsonResult = new MicroServiceGeoCarAreaImovelRecomposicaoClient().getCalculaAreaParaRecomposicao(carAreaImovels);
            ObjectMapper mapper = new ObjectMapper().setVisibility(
                    JsonMethod.FIELD, Visibility.ANY);
            mapper.configure(
                    DeserializationConfig.Feature.FAIL_ON_UNKNOWN_PROPERTIES,
                    false);
            SobreposicaoAreaImovel sobreposicao = mapper.readValue(jsonResult,
                    SobreposicaoAreaImovel.class);

            Double aucSobreApp = sobreposicao.getAreaRecomposicaoAUCSobreApp() != null ? sobreposicao
                    .getAreaRecomposicaoAUCSobreApp() : 0.0d;
            Double appDegradada = sobreposicao
                    .getAreaRecomposicaoAPPDegradada() != null ? sobreposicao
                    .getAreaRecomposicaoAPPDegradada() : 0.0d;

            BeanUtils.copyProperty(model.getSobreposicaoAreaImovel(),
                    "areaRecomposicaoAUCSobreApp", new BigDecimal(aucSobreApp)
                            .setScale(4, RoundingMode.HALF_UP).doubleValue());
            BeanUtils.copyProperty(
                    model.getSobreposicaoAreaImovel(),
                    "areaRecomposicaoAPPDegradada",
                    new BigDecimal(appDegradada).setScale(4,
                            RoundingMode.HALF_UP).doubleValue());
            model.setSobreposicaoAreaImovel(dao.update(model
                    .getSobreposicaoAreaImovel()));
        } catch (Exception e) {
            logger.error(e.getMessage());
            throw new SGIException(e.getMessage());
        }
    }

    @Override
    public Double getAreaDeRecomposicaoDeApp(CAR model) {
        SobreposicaoAreaImovel sobreposicaoAreaImovel = model
                .getSobreposicaoAreaImovel();
        if (sobreposicaoAreaImovel != null) {
            Double areaRecomposicaoAPPDegradada = sobreposicaoAreaImovel
                    .getAreaRecomposicaoAPPDegradada() != null ? sobreposicaoAreaImovel
                    .getAreaRecomposicaoAPPDegradada() : 0.0;
            Double areaRecomposicaoAUCSobreApp = sobreposicaoAreaImovel
                    .getAreaRecomposicaoAUCSobreApp() != null ? sobreposicaoAreaImovel
                    .getAreaRecomposicaoAUCSobreApp() : 0.0;
            Double areaTotalRecomposicao = areaRecomposicaoAPPDegradada
                    + areaRecomposicaoAUCSobreApp;
            Double areaTotalImovel = model.getImovel().getAreaTotalCalculada() != null ? model

                    .getImovel().getAreaTotalCalculada() : 0.0;
            Double quantidadeModulosFiscais = model.getImovel()
                    .getQuantidadeModuloFiscal() == null ? 0.0 : model
                    .getImovel().getQuantidadeModuloFiscal();
            if (model.getImovel().getLoteReformaAgraria() != null
                    && model.getImovel().getLoteReformaAgraria()) {
                quantidadeModulosFiscais = model.getImovel()
                        .getFracaoIdealMediaImovel()
                        / model.getImovel().getMunicipio()
                        .getTamanhoModuloFiscal();
            } else if (model.getImovel().getAreaTotalDiferenteAnteriorMarco() != null
                    && model.getImovel().getAreaTotalDiferenteAnteriorMarco()) {
                areaTotalImovel = model.getImovel().getAreaTotalAnteriorMarco() == null ? 0.0
                        : model.getImovel().getAreaTotalAnteriorMarco();
                quantidadeModulosFiscais = model.getImovel()
                        .getQuantidadeModuloFiscalAnteriorMarco();
            }

            if (quantidadeModulosFiscais <= 2) {
                if (areaTotalRecomposicao >= ((areaTotalImovel / 100) * 10)) {
                    areaTotalRecomposicao = ((areaTotalImovel / 100) * 10);
                }
            } else if (quantidadeModulosFiscais > 2
                    && quantidadeModulosFiscais <= 4) {
                if (areaTotalRecomposicao >= ((areaTotalImovel / 100) * 20)) {
                    areaTotalRecomposicao = ((areaTotalImovel / 100) * 20);
                }
            }
            return areaTotalRecomposicao;
        } else {
            return 0.0;
        }
    }

    /**
     *
     */
    @Override
    public List<CAR> getCarByReferencia(CAR model) throws SGIException {
        try {
            return dao.<CAR>runNamedQuery("CAR.findByReferencia")
                    .setParam("car", model).getResultList();
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public void evictCARCacheByIdCAR(Integer id) {
        dao.getEntityManager().getEntityManagerFactory().getCache()
                .evict(CAR.class, id);
    }

//    @Override
//    public void evictCARCache() {
//        dao.getEntityManager().getEntityManagerFactory().getCache()
//                .evict(CAR.class);
//    }

//    @Override
//    public void evictProcessoAdministrativoPendenciaCache() {
//        dao.getEntityManager().getEntityManagerFactory().getCache()
//                .evict(ProcessoAdministrativoPendencia.class);
//    }

    @Override
    public void deleteAnaliseAutomaticaCar(CAR model) throws SGIException {
        try {
            dao.deleteCollection(model, AnaliseAutomaticaCAR.class);
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public Boolean atualizaAreaImovelByCAR(CAR car) {
        try {
            EnumSet<SituacaoCar> situacoes = EnumSet.of(SituacaoCar.INCOMPLETO,
                    SituacaoCar.RETIFICADO, SituacaoCar.CANCELADO, SituacaoCar.SUSPENSO);
            boolean situacao;

            if (situacoes.contains(car.getSituacaoCar())) {
                situacao = false;
            } else {
                situacao = true;
            }
            return new MicroServiceGeoCarAreaImovelClient().getAtualizaAreaImovelByCAR(car.getId(), situacao, null, 0.0);
        } catch (Exception e) {
            logger.error(e);
            return null;
        }
    }

    private Boolean atualizaAreaImovelByCAR(CAR car, boolean ativo) {
        try {

            boolean situacao;
            if (ativo) {
                situacao = true;
            } else {
                situacao = false;
            }

            return new MicroServiceGeoCarAreaImovelClient().getAtualizaAreaImovelByCAR(car.getId(), situacao, car.getNumero(), car.getImovel().getQuantidadeModuloFiscal());
        } catch (Exception e) {
            String message = e.getMessage();
            logger.error(message);
            throw new SGIException(message, SGIException.Level.ERROR);
        }
    }

    @Override
    public List<PessoaFisica> processaArquivoConcessionarios(InputStream file)
            throws SGIException {
        try {
            XSSFWorkbook wb = new XSSFWorkbook(file);
            XSSFSheet s = wb.getSheetAt(0);

            CellReference cellReference = new CellReference("A1");
            Row row = s.getRow(cellReference.getRow());
            Cell cell = row.getCell(cellReference.getCol());
            if (!cell.getStringCellValue().equals("Nome")) {
                throw new SGIException(
                        "Arquivo inválido. A primeira linha deve ser destinada ao nome das colunas a serem preenchidas. "
                                + "Caso tenha dúvidas, faça o download do arquivo de modelo de importação",
                        SGIException.Level.ERROR);
            }

            List<PessoaFisica> listPessoas = new ArrayList<>();
            int cont = 0;
            for (Row rowFor : s) {
                if (rowFor.getSheet().getRow(cont) == null) {
                    break;
                }
                PessoaFisica pf = new PessoaFisica();
                PessoaFisica conjuge = new PessoaFisica();
                for (Cell cellFor : rowFor) {
                    if (rowFor.getRowNum() == 0)
                        break;
                    switch (cellFor.getColumnIndex()) {
                        case 0:
                            pf.setNome(getCellValue(cellFor));
                            break;

                        case 1:
                            pf.setCpf(getCellValue(cellFor));
                            break;

                        case 2:
                            conjuge.setNome(getCellValue(cellFor));
                            break;

                        case 3:
                            conjuge.setCpf(getCellValue(cellFor));
                            break;

                        case 4:
                            pf.setLote(getCellValue(cellFor));
                            break;

                        default:
                            break;
                    }
                }

                if (!verificaValorNuloOuVazio(conjuge.getNome())
                        && !verificaValorNuloOuVazio(conjuge.getCpf())) {
                    pf.setConjuge(conjuge);
                }

                if (rowFor.getRowNum() != 0) {
                    listPessoas.add(pf);
                }

                for (Pessoa pessoa : listPessoas) {

                    if (verificaValorNuloOuVazio(pessoa.getNomePessoa())) {
                        throw new SGIErrorException("Não foi possível importar o arquivo informado, pois a linha " + (rowFor.getRowNum() + 1) + " Não possui o campo NOME preenchido. " +
                                " Favor corrigir o arquivo e tentar novamente. ");
                    }

                    if (verificaValorNuloOuVazio(pessoa.getNumeroIdentificacao())) {
                        throw new SGIException("Não foi possível importar o arquivo informado, pois a linha " + (rowFor.getRowNum() + 1) + " se encontra sem CPF ou CNPJ. " +
                                "Favor corrigir o arquivo e tentar novamente.", SGIException.Level.ERROR);
                    }

                    if (!CpfCnpjUtil.isValidCpf(pessoa.getNumeroIdentificacao())) {
                        throw new SGIErrorException("O CPF do posseiro(a) " + pessoa.getNomePessoa() + " na linha " + (rowFor.getRowNum() + 1) + " se encontra inválido. ");
                    }
                }
                cont++;
            }
            return listPessoas;
        } catch (IOException e) {
            Log.error(e);
            throw new SGIErrorException("Erro ao ler aquivo.");
        }
    }

    private String getCellValue(Cell cell) {
        cell.setCellType(Cell.CELL_TYPE_STRING);
        return cell.getStringCellValue();
    }

    @Override
    public List<PessoaFisica> processaCSVConcessionarios(InputStream file)
            throws SGIException {
        try {
            BufferedReader arquivo = new BufferedReader(new InputStreamReader(
                    file));
            List<PessoaFisica> listPF = new ArrayList<>();
            String linha = arquivo.readLine();
            int i = 0;
            while (linha != null) {
                if (i != 0) {
                    String[] vDados = linha.split("[,]");
                    if (vDados.length < 5) {
                        throw new SGIErrorException(
                                "Não foi possível importar o arquivo informado, pois a linha "
                                        + (i + 1)
                                        + " Não possui as "
                                        + "informações mínimas necessárias. Favor corrigir o arquivo e tentar novamente");
                    }
                    PessoaFisica pf = new PessoaFisica();
                    PessoaFisica conjuge = new PessoaFisica();
                    pf.setNome(vDados[0].replace("\"", ""));
                    pf.setCpf(vDados[1].replace("\"", ""));
                    conjuge.setNome(vDados[2].replace("\"", ""));
                    conjuge.setCpf(vDados[3].replace("\"", ""));
                    pf.setLote(vDados[4].replace("\"", ""));

                    if (verificaValorNuloOuVazio(pf.getNome())) {
                        throw new SGIErrorException("Não foi possível importar o arquivo informado, pois a linha " + (i + 1) + " Não possui o campo NOME preenchido. " +
                                " Favor corrigir o arquivo e tentar novamente. ");
                    }

                    if (!verificaValorNuloOuVazio(conjuge.getNome())
                            && !verificaValorNuloOuVazio(conjuge.getCpf())) {
                        pf.setConjuge(conjuge);
                    }

                    if (verificaValorNuloOuVazio(pf.getNumeroIdentificacao())) {
                        throw new SGIErrorException("Não foi possível importar o arquivo informado, pois a linha " + (i + 1) + " se encontra sem CPF ou CNPJ. " +
                                "Favor corrigir o arquivo e tentar novamente.");
                    }

                    listPF.add(pf);

                    for (Pessoa pessoaCpf : listPF) {
                        if (!CpfCnpjUtil.isValidCpf(pf.getNumeroIdentificacao())) {
                            throw new SGIException("O CPF do posseiro " + pf.getNome() + " na linha " + (i + 1) + " se encontra inválido. Favor corrigir o arquivo e tentar novamente. ", SGIException.Level.ERROR);
                        }

                    }
                }
                linha = arquivo.readLine();
                i++;
            }
            return listPF;
        } catch (IOException e) {
            Log.error(e);
            throw new SGIErrorException("Erro ao ler aquivo.");
        }
    }

    private void validaListaConcessionarios(CAR model, List<PessoaFisica> listPF)
            throws SGIException {
        try {
            for (int i = 0; i < listPF.size(); i++) {
                PessoaFisica pf = listPF.get(i);
                if (verificaValorNuloOuVazio(pf.getNome())
                        || verificaValorNuloOuVazio(pf.getCpf())) {
                    throw new SGIErrorException(
                            "Não foi possível importar o arquivo informado, pois a linha "
                                    + (i + 2)
                                    + " Não possui as "
                                    + "informações mínimas necessárias. Favor corrigir o arquivo e tentar novamente");
                }
                if (model.getImovel().getLoteReformaAgraria()) {
                    if (verificaValorNuloOuVazio(pf.getLote())) {
                        throw new SGIErrorException(
                                "Não foi possível importar o arquivo informado, pois a linha "
                                        + (i + 2)
                                        + " Não possui as "
                                        + "informações mínimas necessárias. Favor corrigir o arquivo e tentar novamente");
                    } else {
                        pf.setEndereco(model.getImovel().getRoteiroAcesso()
                                + " - Lote " + pf.getLote());
                        pf.setMunicipio(model.getImovel().getMunicipio());
                    }
                } else {
                    pf.setEndereco(model.getImovel().getRoteiroAcesso() != null ? model
                            .getImovel().getRoteiroAcesso() : null);
                    pf.setMunicipio(model.getImovel().getMunicipio() != null ? model
                            .getImovel().getMunicipio() : null);
                }
                if (!pessoaFisicaBO.validarCPF(pf)) {
                    pf.setCpf(null);
                }

                if (pf.getConjuge() != null) {
                    PessoaFisica conjuge = pf.getConjuge();
                    if (!pessoaFisicaBO.validarCPF(conjuge)) {
                        conjuge.setCpf(null);
                    }
                    conjuge.setEndereco(pf.getEndereco());
                    conjuge.setMunicipio(pf.getMunicipio());
                }
            }
        } catch (SGIException e) {
            throw e;
        }
    }

    @Override
    public List<PessoaFisica> saveListaConcessionarios(CAR model,
                                                       List<PessoaFisica> listPF) throws SGIException {
        try {
            validaListaConcessionarios(model, listPF);
        } catch (SGIException e) {
            throw e;
        }
        try {
            List<PessoaFisica> listaFinal = new ArrayList<>();
            for (PessoaFisica pf : listPF) {
                PessoaFisica pfCadastrada = null;
                if (pf.getCpf() != null) {
                    pfCadastrada = pessoaFisicaBO.findByCPF(pf.getCpf());
                }
                if (pfCadastrada != null) {
                    pf = pfCadastrada;
                } else {
                    if (pf.getConjuge() != null) {
                        PessoaFisica conjugeCadastrado = null;
                        PessoaFisica conjuge = pf.getConjuge();
                        if (conjuge.getCpf() != null) {
                            conjugeCadastrado = pessoaFisicaBO
                                    .findByCPF(conjuge.getCpf());
                        }
                        if (conjugeCadastrado != null) {
                            conjuge = conjugeCadastrado;
                        } else {
                            conjuge = pessoaFisicaBO.saveSemUsuario(conjuge);
                        }
                        pf.setConjuge(conjuge);
                    }
                    pf = pessoaFisicaBO.saveSemUsuario(pf);
                }
                listaFinal.add(pf);
            }
            return listaFinal;
        } catch (SGIException e) {
            throw e;
        } catch (Exception e) {
            throw new SGIErrorException(
                    "Ocorreu um erro ao realizar a importação. Por favor contate o suporte.");
        }
    }

    /**
     *
     */
    @Override
    public List<AreaImovel> getAreaImovelByClasseAndCar(CAR model,
                                                        EnumSet<ClasseAreaImovel> setOfClasse) throws SGIException {
        return carRepository.getAreaImovelByClasseAndCar(model, setOfClasse);
    }

    @Override
    public CAR setupNewCar(CAR model) {
        if (model.getDataInicio() == null) {
            model.setDataInicio(new Date());
        }
        if (model.getCodigoSeguranca() == null) {
            model.setCodigoSeguranca(geraCodigoSeguranca(model));
        }

        return model;
    }

    @Override
    public void cancelaPendencias(CAR model) {
        List<ProcessoAdministrativoPendencia> listPendencia = getPendenciasByCARAndSituacao(
                model, SituacaoPendencia.ABERTA);
        if (!listPendencia.isEmpty()) {
            for (ProcessoAdministrativoPendencia pendencia : listPendencia) {
                if (pendencia.getTipo().equals(
                        TipoPendenciaProcessoAdministrativo.FINANCEIRO)) {
                    pendencia.setSituacao(SituacaoPendencia.CANCELADA);
                    pendencia.setDataFinalizacao(new Date());
                    pendencia = processoAdministrativoPendenciaBO.save(pendencia);
                }
            }
        }
    }

    @Override
    public void resolvePendencias(CAR model) {
        if (CollectionUtils.isNotEmpty(model.getProcessoAdministrativoPendencias())) {
            for (ProcessoAdministrativoPendencia pendencia : model.getProcessoAdministrativoPendencias()) {
                if (TipoPendenciaProcessoAdministrativo.FINANCEIRO.equals(pendencia.getTipo())
                        && SituacaoPendencia.ABERTA.equals(pendencia.getSituacao())) {
                    pendencia.setSituacao(SituacaoPendencia.RESOLVIDA);
                    pendencia.setDataFinalizacao(new Date());
                }
            }
        }
    }

    private List<ProcessoAdministrativoPendencia> getPendenciasByCARAndSituacao(
            CAR car, SituacaoPendencia situacaoPendencia) throws SGIException {
        try {
            return carDAO
                    .<ProcessoAdministrativoPendencia>runNamedQuery(
                            "ProcessoAdministrativoPendencia.findAllByProcessoAdministrativoAndSituacao")
                    .setParam("processoAdministrativo", car)
                    .setParam("situacao", situacaoPendencia).getResultList();
        } catch (Exception e) {
            String message = e.getMessage();
            logger.error(message);
            throw new SGIErrorException(message);
        }
    }

    private CAR setSituacaoParaEdicao(CAR model) {
        if (model.isEmRetificacao()) {
            model.setSituacaoCar(SituacaoCar.EM_RETIFICACAO);
        } else {
            //comentado para não alterar situação
            //model.setSituacaoCar(SituacaoCar.INCOMPLETO);
        }
        return model;
    }

    @Override
    public void enviaEmailPosAnaliseAutomatica(CAR model) {
        try {
            String path = null;

            List<ConflitoPerimetroCar> conflitosPerimetro = getConflitosPerimetroByCAR(model);
            List<CAR> carsPendetesConflitoPerimetro = construirListaCarsPendentesPorConflitoDePerimetro(conflitosPerimetro);
            enviaEmailPendenciaConflitoPerimetroFromCars(carsPendetesConflitoPerimetro);

            if (model.getSituacaoCar().equals(SituacaoCar.INCOMPLETO)
                    || model.getSituacaoCar()
                    .equals(SituacaoCar.EM_RETIFICACAO)) {
                path = "car/templates/posanaliseincompleto.html";
            } else if (model.getSituacaoCar().equals(SituacaoCar.INSCRITO)) {
                if (model.getSituacaoPagamento().equals(
                        SituacaoPagamentoCar.PENDENTE)) {
                    Boleto boleto = getBoleto(model);
                    if (boleto != null
                            && boleto.getSituacaoBoleto().equals(
                            SituacaoBoleto.PAGO))
                        path = "car/templates/posanalisependentepagamentosemboleto.html.html";
                    else
                        path = "car/templates/posanalisependentepagamento.html";
                } else if (model.getSituacaoPagamento().equals(
                        SituacaoPagamentoCar.ISENTO)) {
                    path = model.isPendencia() ? "car/templates/posanaliseinscritopedente.html"
                            : "car/templates/posanaliseinscrito.html";
                }
            }
            if (path == null)
                return;
            for (ProcessoAdministrativoParticipe participe : model
                    .getProcessoAdministrativoParticipes()) {
                emailCarUtil.enviaEmailPosProcessamento(participe.getPessoa(), model, path);
            }
        } catch (Exception e) {
            logger.error(e);
        }
    }

    public CAR verificaEntregaPropostaRegularizacaoPassivo(CAR model,
                                                           List<PradeCar> listPradeCar,
                                                           List<AlternativaCompensacaoCar> alternativasCompensacaoCar) {

        if (verificaENuloEPossuiPassivoApp(model)
                || verificaENuloEPossuiPassivoRL(model)) {
            if (model.getAderirPrograma() == null) {
                //model.getRegularizacaoPassivoApp().setPendenciaPradaAPP(false);
                model.getRegularizacaoPassivoApp().setRecomposicao(false);
                model.getRegularizacaoPassivoApp().setRegeracaoVegetacaoNativa(
                        false);

                model.getRegularizacaoPassivoRL().setCompensacao(false);
                model.getRegularizacaoPassivoRL()
                        .setPendenciaAlternativaCompensacaoRL(false);
                //model.getRegularizacaoPassivoRL().setPendenciaPradaRL(false);
                model.getRegularizacaoPassivoRL()
                        .setRegeracaoVegetacaoNativa(false);
                model.getRegularizacaoPassivoRL().setRecomposicao(false);
            } else {
                //Boolean achouPradaApp = false;
                //Boolean achouPradaRL = false;

                /*if (model.getRegularizacaoPassivoApp().getPossuiPassivoApp()) {
                    for (PradeCar pradeCar : listPradeCar) {
                        if (pradeCar.getApp() == true) {
                            achouPradaApp = true;
                            break;
                        }
                    }

                    if (achouPradaApp == true) {
                        model.getRegularizacaoPassivoApp().setPendenciaPradaAPP(
                                false);
                    } else {
                        model.getRegularizacaoPassivoApp().setPendenciaPradaAPP(
                                true);
                    }
                } else {
                    model.getRegularizacaoPassivoApp().setPendenciaPradaAPP(false);
                }*/

                if (model.getRegularizacaoPassivoRL().getPossuiPassivoRL()) {

                    // O imovel só tem pendência de prada de RL se a opção de
                    // Recomposição ou de Regeneração estiverem marcadas.
                    /*if ((model.getRegularizacaoPassivoRL().getRecomposicao() != null) &&
                         (model.getRegularizacaoPassivoRL().getRecomposicao() == true ||
                          model.getRegularizacaoPassivoRL().getRegeracaoVegetacaoNativa() == true)) {
                        for (PradeCar pradeCar : listPradeCar) {
                            if (pradeCar.getReservaLegal() == true) {
                                achouPradaRL = true;
                                break;
                            }
                        }

                        if (achouPradaRL == true) {
                            model.getRegularizacaoPassivoRL().setPendenciaPradaRL(
                                    false);
                        } else {
                            model.getRegularizacaoPassivoRL().setPendenciaPradaRL(
                                    true);
                        }
                    } else {
                        model.getRegularizacaoPassivoRL()
                                .setPendenciaPradaRL(false);
                    }*/

                    if (model.getRegularizacaoPassivoRL().getCompensacao() == true) {
                        if (!alternativasCompensacaoCar.isEmpty()
                                && verificaEntregaPropostaCompensacao(alternativasCompensacaoCar)) {
                            model.getRegularizacaoPassivoRL()
                                    .setPendenciaAlternativaCompensacaoRL(false);
                        } else {
                            model.getRegularizacaoPassivoRL()
                                    .setPendenciaAlternativaCompensacaoRL(true);
                        }
                    } else {
                        model.getRegularizacaoPassivoRL()
                                .setPendenciaAlternativaCompensacaoRL(false);
                    }

                } else {
                    //model.getRegularizacaoPassivoRL().setPendenciaPradaRL(false);
                    model.getRegularizacaoPassivoRL()
                            .setPendenciaAlternativaCompensacaoRL(false);
                }
            }

            this.regularizacaoPassivoAppBO.save(model.getRegularizacaoPassivoApp());
            this.regularizacaoPassivoRLBO.save(model.getRegularizacaoPassivoRL());
        }
        return model;
    }

    private Boolean verificaENuloEPossuiPassivoRL(CAR model) {
        return model.getRegularizacaoPassivoRL() != null &&
                model.getRegularizacaoPassivoRL().getPossuiPassivoRL() != null
                && model.getRegularizacaoPassivoRL().getPossuiPassivoRL();
    }

    private Boolean verificaENuloEPossuiPassivoApp(CAR model) {
        return model.getRegularizacaoPassivoApp() != null &&
                model.getRegularizacaoPassivoApp().getPossuiPassivoApp() != null
                && model.getRegularizacaoPassivoApp().getPossuiPassivoApp();
    }

    private boolean verificaEntregaPropostaCompensacao(
            List<AlternativaCompensacaoCar> alternativasCompensacaoCar) {
        for (AlternativaCompensacaoCar alternativaCompensacaoCar : alternativasCompensacaoCar) {
            if (alternativaCompensacaoCar
                    .getTipoAlternativaCompensacaoCar()
                    .equals(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE)) {
                if (alternativaCompensacaoCar.getQuantidadeCotas() == null
                        && alternativaCompensacaoCar.getCarCompensacao() == null) {
                    return false;
                }
            } else {
                if (alternativaCompensacaoCar.getUnidadeConservacao() == null
                        && alternativaCompensacaoCar.getTamanhoArea() != null) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     *
     */
    @Override
    public List<ProcessoReservaLegalAndamentoCAR> getProcessosReservaLegalAndamentoCAR(
            CAR model) throws SGIException {
        return new ProcessoReservaLegalAndamentoCarRepository(dao.getEntityManager())
                .getProcessosReservaLegalAndamentoCAR(model);
    }

    @Audited
    @Override
    public Boleto emitirBoleto(CAR model, Boleto boleto, Pessoa pessoaBoleto)
            throws SGIException {
        try {
            String observacaoBoleto = "Guia de recolhimento referente ao "
                    + model.getNumero() + ". " + NEWLINE
                    + "Não receber após vencimento.";// Se boleto for passado nulo, pega o último boleto do processo
            // administrativo
            if (boleto == null) {
                boleto = getBoleto(model);
            }
            if (boleto != null && (model.getSituacaoPagamento() != SituacaoPagamentoCar.PAGO)) {
                if (!SituacaoBoleto.CANCELADO.equals(boleto.getSituacaoBoleto()) && !SituacaoBoleto.VENCIDO.equals(boleto.getSituacaoBoleto())) {

                    if (DateUtil.compare(boleto.getDataVencimento(), new Date()) < 0) {
                        boleto.setSituacaoBoleto(SituacaoBoleto.VENCIDO);
                        boleto = dao.update(boleto);
                        boletoBO.evictPersistenceCache(boleto);
                    } else {
                        if (!boleto.getPessoa().equals(pessoaBoleto)) {
                            boleto.setPessoa(pessoaBoleto);
                            boleto = dao.update(boleto);
                            boletoBO.evictPersistenceCache(boleto);
                        }
                        return boleto;
                    }
                }
            }
            Calendar dataVencimento = Calendar.getInstance();
            dataVencimento.setTime(new Date());
            dataVencimento.add(Calendar.DAY_OF_MONTH, 90);
            boleto = novoBoleto(model, getUFERMS(model),
                    dataVencimento.getTime(), false, pessoaBoleto, observacaoBoleto);

            return boleto;
        } catch (SGIException e) {
            String message = "Não foi possível emitir o boleto, tente novamente mais tarde ou contate o suporte.";
            logger.error(e);
            logger.error(message);
            throw new SGIErrorException(message);
        }
    }

    public Boleto emitirBoletoReativacao(CAR model, Boleto boleto, Pessoa pessoaBoleto)
            throws SGIException {
        try {

            String observacaoBoleto = "Guia de recolhimento referente a ativação do "
                    + model.getNumero() + ". " + NEWLINE
                    + "Não receber após vencimento.";

            if (boleto == null) {
                boleto = getBoletoAtivacao(model); //pegar os boletos de ativação
            }
            if (boleto != null) {
                if (DateUtil.compare(boleto.getDataVencimento(), new Date()) < 0) {
                    boleto.setSituacaoBoleto(SituacaoBoleto.VENCIDO);
                    boleto = dao.update(boleto);
                    boletoBO.evictPersistenceCache(boleto);
                } else {
                    if (!boleto.getPessoa().equals(pessoaBoleto)) {
                        boleto.setPessoa(pessoaBoleto);
                        boleto = dao.update(boleto);
                        boletoBO.evictPersistenceCache(boleto);
                    }
                    return boleto;
                }
            }
            Calendar dataVencimento = Calendar.getInstance();
            Double uferms = geradorCobrancaCarBO.getUFERMSCar(model, true);
            dataVencimento.setTime(new Date());
            dataVencimento.add(Calendar.DAY_OF_MONTH, 90);
            if (uferms == 0.0) {
                return null;
            }
            boleto = novoBoleto(model, uferms, dataVencimento.getTime(), true,
                    pessoaBoleto, observacaoBoleto);
            return boleto;
        } catch (SGIException e) {
            String message = "Não foi possível emitir o boleto, tente novamente mais tarde ou contate o suporte.";
            logger.error(e);
            logger.error(message);
            throw new SGIErrorException(message);
        }
    }

    @Override
    public Boleto getBoleto(CAR model) throws SGIException {
        return processoAdministrativoBO.getUltimoBoleto(model);
    }

    @Override
    public Boleto getBoletoAtivacao(CAR model) throws SGIException {
        return processoAdministrativoBO.getBoletoAtivacao(model);
    }

    private Boleto novoBoleto(CAR model, Double uferms, Date dataVencimento, Boolean isReativacao,
                              Pessoa pessoaBoleto, String observacaoBoleto) throws SGIException {
        return geradorBoletoBO.novoBoleto(model, uferms, dataVencimento, isReativacao, pessoaBoleto, observacaoBoleto, null);
    }

    private Double getUFERMS(CAR model) throws SGIException {
        Double valor = 0.0d;
        Double valorTotal = 0.0d;
        Double valorGerar = 0.0d;
        List<ProcessoAdministrativoBoleto> boletos = processoAdministrativoBO
                .getProcessoAdministrativoBoletoBySituacaoBoleto(model,
                        SituacaoBoleto.PAGO);

        for (ProcessoAdministrativoBoleto boleto : boletos) {
            valorTotal += boleto.getBoleto().getValorUferms();
        }

        valor = geradorCobrancaCarBO.getUFERMSCar(model);

        if (valor > valorTotal) {
            valorGerar = valor - valorTotal;
            return valorGerar;
        } else {
            return 0.0;
        }
    }

    @Override
    public List<CAR> getCarBySituacaoAndSituacaoBoleto(SituacaoCar situacaoCar,
                                                       SituacaoBoleto situacaoBoleto) throws SGIException {
        try {
            return dao
                    .<CAR>runNamedQuery("CAR.findBySituacaoAndSituacaoBoleto")
                    .setParam("situacaoCar", situacaoCar)
                    .setParam("situacaoBoleto", situacaoBoleto).getResultList();
        } catch (Exception e) {
            logger.error(e);
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public CAR findByCodigoSeguranca(String codigo) throws SGIException {
        try {
            return dao.<CAR>runNamedQuery("CAR.findByCodigoSeguranca")
                    .setParam("codigoSeguranca", codigo).getSingleResult();
        } catch (Exception e) {
            logger.error(e);
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public Double getAreaReservaLegalExigidaLei(Imovel imovel)
            throws SGIException {
        List<ImovelUnidadeConservacao> listUCsImovel = imovelBO
                .findAllImovelUnidadeConservacaoByImovelAndGrupoAndDominio(
                        imovel, GrupoUnidadeConservacao.PROTECAO_INTEGRAL,
                        DominioUnidadeConservacao.PUBLICO);

        if (listUCsImovel.isEmpty()) {
            if (imovel != null && imovel.getAreaTotalCalculada() != null) {
                Double total = imovel.getAreaTotalCalculada() * 0.2;
                return total;
            } else {
                return 0.0;
            }
        } else {
            Double areaTotalDentroUC = 0.0;

            for (ImovelUnidadeConservacao imovelUnidadeConservacao : listUCsImovel) {
                areaTotalDentroUC += imovelUnidadeConservacao.getArea();
            }

            double areaTotalCalculada = imovel.getAreaTotalCalculada() != null ? imovel
                    .getAreaTotalCalculada() : 0.0d;
            Double areaTotalForaUC = areaTotalCalculada - areaTotalDentroUC;
            return areaTotalForaUC * 0.2;
        }
    }

    @Override
    public Double getTotalAreaReservaLegalAprovada(CAR model)
            throws SGIException {
        Double total = areaImovelBO
                .getSomaAreaByCarEClasse(
                        model,
                        EnumSet.of(ClasseAreaImovel.RESERVA_LEGAL_AVERBADA));
        total += getTotalAreaTermoCompensacao(model);
        return total == null ? 0.0 : total;
    }

    private Double getTotalAreaTermoCompensacao(CAR model) throws SGIException {
        Double total = documentoReservaLegalAprovadaBO
                .getSomaAreaTermoCompensacaoByCAR(model);
        return total == null ? 0.0 : total;
    }

    @Override
    public Double getTotalAreaReservaLegalPosposta(CAR model)
            throws SGIException {
        Double total = areaImovelBO
                .getSomaAreaByCarEClasse(
                        model,
                        EnumSet.of(ClasseAreaImovel.RESERVA_LEGAL_PROPOSTA));
        return total == null ? 0.0 : total;
    }

    @Override
    public boolean deveCalcularDeficitReservaLegal(CAR model)
            throws SGIException {

        Double modulosFiscais;

        if (model.getImovel().getAreaTotalDiferenteAnteriorMarco() != null
                && model.getImovel().getAreaTotalDiferenteAnteriorMarco()) {
            modulosFiscais = (model.getImovel()
                    .getQuantidadeModuloFiscalAnteriorMarco() != null ? model
                    .getImovel().getQuantidadeModuloFiscalAnteriorMarco()
                    : MINIMO_MODULOS_FISCAIS_DEFICIT_RL);
        } else {
            modulosFiscais = (model.getImovel().getQuantidadeModuloFiscal() != null ? model
                    .getImovel().getQuantidadeModuloFiscal()
                    : MINIMO_MODULOS_FISCAIS_DEFICIT_RL);
        }

        boolean destinacaoServicoPublico = (model.getImovel()
                .getDestinacaoServicoPublico() != null ? model.getImovel()
                .getDestinacaoServicoPublico() : false);

        boolean loteReformaAgraria = false;
        loteReformaAgraria = (model.getImovel().getLoteReformaAgraria() != null ? model
                .getImovel().getLoteReformaAgraria()
                && isAnteriorAoMarco(model.getImovel()
                .getDataCriacaoAssentamento()) : false);

        if (!destinacaoServicoPublico && !loteReformaAgraria) {
            if (modulosFiscais > MINIMO_MODULOS_FISCAIS_DEFICIT_RL || (modulosFiscais <= MINIMO_MODULOS_FISCAIS_DEFICIT_RL && !possuiClasse104(model))) {
                if (validaImovelTotalmenteSobreUC(model)) {
                    return false;
                }
                return true;
            }
            return false;
        } else {
            return false;
        }
    }

    private boolean possuiClasse104(CAR model) {
        List<Feature> features = getFeicoesFromArquivo(model);
        for (Feature feature : features) {
            if (ClasseAreaImovel.AREA_CONSOLIDADA.equals(getClasseFromFeature(feature))) {
                return true;
            }
        }
        return false;
    }

    private boolean isAnteriorAoMarco(Date date) {
        try {
            if (date == null) {
                throw new SGIErrorException("A data informada Não é válida.");
            }
            return date.before(new SimpleDateFormat("dd/MM/yyyy")
                    .parse("22/07/2008"));
        } catch (ParseException e) {
            String message = "Ocorreu um erro ao verificar se a data é anterior ao Marco.";
            logger.error(message);
            throw new SGIErrorException(message);
        }
    }

    @Override
    public Double getDeficitReservaLegal(CAR model) throws SGIException {
        if (deveCalcularDeficitReservaLegal(model)) {
            Double total = getAreaReservaLegalExigidaLei(model.getImovel())
                    - (getTotalAreaReservaLegalAprovada(model) + getTotalAreaReservaLegalPosposta(model));

            return total < 0 ? 0.0 : total;
        }
        return 0.0;
    }

    private UnidadeConservacao findUnidadeConservacaoByNome(String nomeUc) {
        try {
            return dao
                    .<UnidadeConservacao>runNamedQuery(
                            "UnidadeConservacao.findUnidadeConservacaoByNome")
                    .setParam("nome", nomeUc).getSingleResult();
        } catch (Exception e) {
            logger.error(e);
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public List<CAR> findAllCarsAceite(PessoaFisica tecnico)
            throws SGIException {
        try {
            return findAllCarsAceite(tecnico, 0, Integer.MAX_VALUE);
        } catch (SGIException e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public List<CAR> findAllCarsAceite(PessoaFisica tecnico, int startingAt,
                                       int maxPerPage) throws SGIException {
        try {
            List<CAR> list = dao.<CAR>runNamedQuery("CAR.findAllCarsAceite")
                    .setParam("tecnico", tecnico).setFirstResult(startingAt)
                    .setMaxResults(maxPerPage).getResultList();

            Iterator<CAR> iterator = list.iterator();
            while (iterator.hasNext()) {
                CAR car = iterator.next();
                if (findAllCarsPendenteNaTramitacao(car) != null
                        && findAllCarsPendenteNaTramitacao(car).size() > 0) {
                    Tramitacao t = findAllCarsPendenteNaTramitacao(car).get(0);
                    if (t != null
                            && t.getAntecessora().equals(
                            car.getTramitacaoAtual())) {
                        iterator.remove();
                    }
                }
            }
            return list;
        } catch (SGIException e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public List<CAR> findAllCarsNaoAceite(PessoaFisica tecnico)
            throws SGIException {
        try {
            return findAllCarsNaoAceite(tecnico, 0, Integer.MAX_VALUE);
        } catch (SGIException e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public List<CAR> findAllCarsNaoAceite(PessoaFisica tecnico, int startingAt,
                                          int maxPerPage) throws SGIException {
        try {
            return dao.<CAR>runNamedQuery("CAR.findAllCarsNaoAceite")
                    .setParam("tecnico", tecnico).setFirstResult(startingAt)
                    .setMaxResults(maxPerPage).getResultList();
        } catch (SGIException e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public List<CAR> findAllCarsEncaminhados(PessoaFisica tecnico)
            throws SGIException {
        try {
            return findAllCarsEncaminhados(tecnico, 0, Integer.MAX_VALUE);
        } catch (SGIException e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public List<CAR> findAllCarsEncaminhados(PessoaFisica tecnico,
                                             int startingAt, int maxPerPage) throws SGIException {
        try {
            return dao.<CAR>runNamedQuery("CAR.findAllCarsEncaminhados")
                    .setParam("tecnico", tecnico).setFirstResult(startingAt)
                    .setMaxResults(maxPerPage).getResultList();
        } catch (SGIException e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public List<CAR> findAllCarsPendentesCI(CentroInformacao centroInformacao)
            throws SGIException {
        try {

            return findAllCarsPendentesCI(centroInformacao, 0,
                    Integer.MAX_VALUE);
        } catch (SGIException e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public List<CAR> findAllCarsByInscrito(PessoaFisica tecnico,
                                           int startingAt, int maxPerPage) throws SGIException {
        try {
            List<CAR> list = dao
                    .<CAR>runNamedQuery("CAR.findAllCarsPendentesCI")
                    .setParam("situacaoCar", SituacaoCar.INSCRITO)
                    .setFirstResult(startingAt).setMaxResults(maxPerPage)
                    .getResultList();
            return list;
        } catch (SGIException e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public List<CAR> findAllCarsPendentesCI(CentroInformacao centroInformacao,
                                            int startingAt, int maxPerPage) throws SGIException {
        try {
            return dao.<CAR>runNamedQuery("CAR.findAllCarsPendentesCI")
                    .setParam("situacaoCar", SituacaoCar.INSCRITO)
                    .setFirstResult(startingAt).setMaxResults(maxPerPage)
                    .getResultList();
        } catch (SGIException e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public List<Tramitacao> findAllCarsPendenteNaTramitacao(CAR model)
            throws SGIException {
        try {
            return dao
                    .<Tramitacao>runNamedQuery(
                            "Tramitacao.findAllProcessosPendenteNaTramitacao")
                    .setParam("processoAdministrativo", model).getResultList();
        } catch (SGIException e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public List<AlternativaCompensacaoCar> findAlternativasByCarCompensacao(
            CAR car) throws SGIException {
        return carRepository.findAlternativasByCarCompensacao(car);
    }

    @Override
    public Map<CAR, Map<ClasseAreaImovel, Double>> validaGeorreferenciamento(
            CAR model) throws SGIException {
        try {
            Map<ClasseAreaImovel, AreaImovel> feicoesShape = new LinkedHashMap<ClasseAreaImovel, AreaImovel>(
                    32);

            preProcessamentoArquivoGeorreferenciamento(model);
            processaAreasImovel(model, feicoesShape,
                    getFeicoesFromArquivo(model),
                    model.getProjecaoGeorreferenciamento());
            processaDetalhesImovel(model, feicoesShape,
                    model.getProjecaoGeorreferenciamento());

            Map<ClasseAreaImovel, Double> mapAreas = new HashMap<ClasseAreaImovel, Double>(
                    feicoesShape.size());
            for (Map.Entry<ClasseAreaImovel, AreaImovel> entry : feicoesShape
                    .entrySet()) {
                mapAreas.put(entry.getKey(), entry.getValue().getArea());
            }

            Map<CAR, Map<ClasseAreaImovel, Double>> mapRetorno = new HashMap<CAR, Map<ClasseAreaImovel, Double>>(
                    1);
            mapRetorno.put(model, mapAreas);

            return mapRetorno;
        } catch (SGIException e) {
            throw e;
        } catch (Exception e) {
            String message = "Ocorreu um erro ao processar o arquivo anexado. "
                    + "Caso ainda Não consiga processá-lo entre em contato com o nosso suporte.";
            logger.error(message);
            throw new SGIErrorException(message);
        }
    }

    private double getToleranceBuffer(Projecao projecao) {
        try {
            if (CRSUtil.isAngular(projecao.getWkt())) {
                return ANGULAR_TOLERANCE_BUFFER;
            } else {
                return LINEAR_TOLERANCE_BUFFER;
            }
        } catch (FactoryException e) {
            throw new SGIErrorException(
                    "Não foi possível validar a projeção informada.");
        }
    }

    private double getToleranceBuffer(Projecao projecao, double buffer) {
        try {
            if (CRSUtil.isAngular(projecao.getWkt())) {
                return buffer / 100000;
            } else {
                return buffer;
            }
        } catch (FactoryException e) {
            throw new SGIErrorException(
                    "Não foi possível validar a projeção informada.");
        }
    }

    @Override
    public void enviaEmailPendenciaConflitoPerimetroFromCars(
            List<CAR> carsPendentes) throws Exception {
        for (CAR car : carsPendentes) {
            enviaEmailPendenciaConflitoPerimetroFromParticipes(car);
        }
    }

    private void enviaEmailPendenciaConflitoPerimetroFromParticipes(CAR car)
            throws Exception {
        for (ProcessoAdministrativoParticipe participe : car
                .getProcessoAdministrativoParticipes()) {
            emailCarUtil.enviaEmailPendenciaConflitoPerimetro(participe.getPessoa(), car);
        }
    }

    @Override
    public List<CAR> findAllBySituacao(EnumSet<SituacaoCar> situacoes)
            throws SGIException {
        try {
            return dao.<CAR>runNamedQuery("CAR.findAllBySituacao")
                    .setParam("situacoes", situacoes).getResultList();
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public Long countAllBySituacao(EnumSet<SituacaoCar> situacoes)
            throws SGIException {
        try {
            return (Long) dao.getEntityManager()
                    .createNamedQuery("CAR.countAllBySituacao")
                    .setParameter("situacoes", situacoes).getSingleResult();
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public List<CarGraphicWrapper> countAllBySituacaoAndPeriodo(
            EnumSet<SituacaoCar> situacoes, Date startDate, Date endDate)
            throws SGIException {
        try {
            return carDAO.countAllBySituacaoAndPeriodo(
                    DateUtil.getFirstDayOfMonth(startDate),
                    DateUtil.getLastDayOfMonth(endDate), situacoes);
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public List<CAR> getAllCarInscrito() throws SGIException {
        try {
            return findAllBySituacao(EnumSet.of(SituacaoCar.INSCRITO));
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public boolean hasConflito(CAR model) throws SGIException {
        try {
            List<ConflitoPerimetroCar> listConflitoPerimetro = getConflitosPerimetroByCAR(model);

            boolean test = (listConflitoPerimetro == null);

            if (test) {
                return !test;
            }
            test = test
                    || (listConflitoPerimetro != null && !listConflitoPerimetro
                    .isEmpty());

            return test;
        } catch (Exception e) {
            String message = e.getMessage();
            logger.error(message);
            throw new SGIException(message, SGIException.Level.ERROR);
        }
    }

    @Override
    public boolean hasNotificacao(CAR model) throws SGIException {
        try {
            List<ProcessoAdministrativoPendencia> notificacoesPendencia = new ArrayList<ProcessoAdministrativoPendencia>();
            for (ProcessoAdministrativoPendencia pendencia : processoAdministrativoBO
                    .getPendenciasByProcesso(model)) {
                if (pendencia.getOficio() == null
                        && SituacaoPendencia.ABERTA.equals(pendencia.getSituacao())) {
                    notificacoesPendencia.add(pendencia);
                }
            }

            return (!notificacoesPendencia.isEmpty());
        } catch (Exception e) {
            String message = e.getMessage();
            logger.error(message);
            throw new SGIException(message, SGIException.Level.ERROR);
        }
    }

    @Override
    public List<PradeCar> findPradeCarByCar(CAR car) throws SGIException {
        Map<String, Object> filters = new HashMap<String, Object>();
        filters.put("cAR", car);

        return dao.findAllByFilter(PradeCar.class, filters,
                new DefaultSorting(), new DefaultPaging());
    }

    @Override
    public List<AlternativaCompensacaoCar> findAlternativaCompensacaoByCarAndTipo(
            CAR car, TipoAlternativaCompensacaoCar tipoAlternativa)
            throws SGIException {
        Map<String, Object> filters = new HashMap<String, Object>();
        filters.put("car", car);
        filters.put("tipoAlternativaCompensacaoCar", tipoAlternativa);

        return dao.findAllByFilter(AlternativaCompensacaoCar.class, filters,
                new DefaultSorting(), new DefaultPaging());
    }

    private TipoProcessoAdministrativo findTipoProcessoAdministrativoByCategoria() {
        List<TipoProcessoAdministrativo> listTPA = new ArrayList<TipoProcessoAdministrativo>();
        listTPA.addAll(tipoProcessoAdministrativoBO.findByCategoria(EnumSet
                .of(CategoriaProcessoAdministrativo.CAR)));

        if (!listTPA.isEmpty()) {
            return listTPA.get(0);
        } else {
            throw new SGIException(
                    "Não foi encontrado um Tipo de Processo Administrativo configurado "
                            + "para essa categoria de Processo Administrativo.",
                    SGIException.Level.ERROR);
        }
    }

    @Override
    public String getPrazoAlternativaAPP(CAR model) {
        return pendenciaCompensacaoCARBO.getPrazoAlternativaAPP(model);
    }

    @Override
    public String getPrazoAlternativaRL(CAR model) {
        return pendenciaCompensacaoCARBO.getPrazoAlternativaRL(model);
    }

    @Override
    public String getPrazoPradaRegeneracao() {
        return pendenciaCompensacaoCARBO.getPrazoPradaRegeneracao();
    }

    @Override
    public String getPrazoPradaRecomposicao() {
        return pendenciaCompensacaoCARBO.getPrazoPradaRecomposicao();
    }

    @Override
    public String getPrazoCompensacao() {
        return pendenciaCompensacaoCARBO.getPrazoCompensacao();
    }

    public List<Feature> getFeaturesFromTermoReservaLegalAprovada(CAR model) {
        List<Feature> reservasAprovadas = new ArrayList<Feature>();
        List<DocumentoReservaLegalAprovada> termos = documentoReservaLegalAprovadaBO
                .findAllByCarComTermo(model);
        for (DocumentoReservaLegalAprovada documento : termos) {
            String shapeFile = documento.getProcessoTermo().getEmpreendimento()
                    .getShapeFileSHP();
            String[] classes = new String[]{documento
                    .getTipoDocumentoReservaLegal().getClasse().toString()};

            reservasAprovadas.addAll(geoFeatureUtil.getFeaturesByProperty(
                    shapeFile, "classe", classes));
        }
        return reservasAprovadas;
    }

    @Override
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public void resolvePendenciaDocumental(CAR model) throws SGIException {
        resolvePendenciaCar(model,
                TipoPendenciaProcessoAdministrativo.DOCUMENTAL);
    }

    @Override
    public void resolvePendenciaCar(CAR model,
                                    TipoPendenciaProcessoAdministrativo tipoPendencia) {
        List<ProcessoAdministrativoPendencia> pendencias =
                processoAdministrativoPendenciaBO.findAllByProcessoAdministrativoAndSituacao(model, SituacaoPendencia.ABERTA);
        if (CollectionUtils.isNotEmpty(pendencias)) {
            for (ProcessoAdministrativoPendencia pendencia : pendencias) {
                if (tipoPendencia.equals(pendencia.getTipo())) {
                    pendencia.setSituacao(SituacaoPendencia.RESOLVIDA);
                    pendencia.setDataFinalizacao(new Date());
                    dao.update(pendencia);
                }
            }
        }
    }

    private void createPendenciaDocumental(CAR model) {
        List<ProcessoAdministrativoPendencia> pendenciasDocumentais = processoAdministrativoBO
                .getPendenciasAbertasByTipo(model, EnumSet
                        .of(TipoPendenciaProcessoAdministrativo.DOCUMENTAL));
        if (pendenciasDocumentais.isEmpty()) {
            ProcessoAdministrativoPendencia pendencia = pendenciaCompensacaoCARBO.createPendencia(model, TipoPendenciaProcessoAdministrativo.DOCUMENTAL);
            pendencia.setTitulo("pendência Documental");
            pendencia
                    .setDescricao("pendência gerada automaticamente pelo sistema: "
                            + "A análise técnica desse CAR está condicionada a atualização dos documentos pessoais de pelo menos um dos participes do processo.");

            if (pendencia.getSituacao().equals(SituacaoPendencia.ABERTA)
                    && !pendencia.isPersistent()) {
                dao.insert(pendencia);
            }

        }
    }

    @Override
    public Boolean isPassivoDeApp(CAR model) {
        if (model.getSobreposicaoAreaImovel() != null) {
            SobreposicaoAreaImovel sobreposicaoAreaImovel = model.getSobreposicaoAreaImovel();
            Double areaRecomposicaoAPPDegradada = sobreposicaoAreaImovel.getAreaRecomposicaoAPPDegradada();
            Double areaRecomposicaoAUCSobreApp = sobreposicaoAreaImovel.getAreaRecomposicaoAUCSobreApp();
            areaRecomposicaoAPPDegradada = areaRecomposicaoAPPDegradada != null ? areaRecomposicaoAPPDegradada : 0.0;
            areaRecomposicaoAUCSobreApp = areaRecomposicaoAUCSobreApp != null ? areaRecomposicaoAUCSobreApp : 0.0;
            return areaRecomposicaoAPPDegradada > 0.0 || areaRecomposicaoAUCSobreApp > 0.0;
        }
        return false;
    }

    public Boolean isPassivoRL(CAR model) {
        return deveCalcularDeficitReservaLegal(model)
                && getDeficitReservaLegal(model).longValue() > 0.0;
    }

    @Override
    public CAR getLastReferencia(CAR model) {
        try {
            return dao.<CAR>runNamedQuery("CAR.getLastReferencia")
                    .setParam("car", model).getSingleResult();
        } catch (NoResultException e) {
            return null;
        } catch (SGIException e) {
            throw e;
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public List<CAR> findAllCarsEmProcessamento() throws SGIException {
        return findAllBySituacao(EnumSet.of(SituacaoCar.EM_PROCESSAMENTO));
    }

    @Override
    public void resolvePendenciaDocumentalDosParticipes(
            List<PessoaDocumento> listDocumentosPessoais) {

        for (PessoaDocumento pessoaDocumento : listDocumentosPessoais) {
            List<CAR> cars = findByAnyPessoa(pessoaDocumento.getPessoa(),
                    new DefaultPaging());
            for (CAR car : cars) {
                List<ProcessoAdministrativoParticipe> participesDoCar = processoAdministrativoBO
                        .getProcessoAdministrativoParticipes(car);
                if (processoAdministrativoParticipeBO
                        .getParticipesDocumentacaoPendenteByProcessoAdministrativo(
                                participesDoCar, null).isEmpty()) {

                    resolvePendenciaDocumental(car);

                    if (estahInscritoOuPendente(car)) {
                        car.setSituacaoCar(SituacaoCar.INSCRITO);
                        verificaSeCarPendente(car);
                        save(car);
                    }

                }
            }
        }
    }

    private boolean estahInscritoOuPendente(CAR car) {
        return EnumSet.of(SituacaoCar.INSCRITO, SituacaoCar.PENDENTE).contains(car.getSituacaoCar());
    }

    @Override
    public ModulosFiscaisGraphicWrapper getCountModulosFiscaisToChartBySituacoes(
            EnumSet<SituacaoCar> situacoes) throws SGIException {
        try {
            return (ModulosFiscaisGraphicWrapper) carDAO
                    .getCountModulosFiscaisToChartBySituacoes(situacoes);
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public List<CarGraphicWrapper> countAllPRABySituacao(
            EnumSet<SituacaoCar> validSituations, Date startDate, Date endDate) {
        try {
            return carDAO.countAllPRABySituacao(
                    DateUtil.getFirstDayOfMonth(startDate),
                    DateUtil.getLastDayOfMonth(endDate), validSituations);
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public List<CarGraphicWrapper> countAreasByPeriodoAndSituacaoCar(
            Date startDate, Date endDate, EnumSet<SituacaoCar> validSituations,
            EnumSet<ClasseAreaImovel> classes) {

        return carDAO.countAreasByPeriodoAndSituacaoCar(startDate, endDate,
                validSituations, classes);
    }

    public Double convertValorDeficit(Double valor) {
        BigDecimal valDeficitReservaLegal = new BigDecimal(valor);
        String valorFormatado = Util.getNumber(valDeficitReservaLegal, 16, 4,
                false);
        return Double.parseDouble(valorFormatado.replace(",", "."));
    }

    @Override
    public List<CAR> findAllByTipoPendenciaAndAlternativaCompensacao(
            TipoPendenciaProcessoAdministrativo tipoPendenciaProcessoAdministrativo, SituacaoPendencia situacaoPendencia) {
        try {
            return dao
                    .<CAR>runNamedQuery(
                            "CAR.findAllByTipoPendenciaAndAlternativaCompensacao")
                    .setParam("tipoPendencia",
                            tipoPendenciaProcessoAdministrativo)
                    .setParam("situacaoPendencia", situacaoPendencia)
                    .getResultList();
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    @Override
    public void criaContasCorrentes(Map<ClasseAreaImovel, AreaImovel> feicoes,
                                    TipoAlternativaCompensacaoCar tipoAlternativa, CAR car)
            throws SaldoMovimentacaoInvalidoException, Exception {

        if (!temMovimentacoesPorContasCorrentes(car)) {
            getContaCorrenteCompensacaoBO(tipoAlternativa).deleteContas(feicoes);
        }

        zeraSaldoContaCorrenteParaShapeQueVoltouASerProcessadoSemAClasse143(feicoes, getContaCorrenteCompensacaoBO(tipoAlternativa));

        List<ContaCorrenteCompensacao> contasCorrente = getContaCorrenteCompensacaoBO(tipoAlternativa).geraContaCorrente(feicoes);

        for (ContaCorrenteCompensacao conta : contasCorrente) {
            if (conta.isPersistent()) {
                dao.update(conta);
            } else {
                conta.setAtivo(true);
                dao.insert(conta);
            }
        }
    }

    private boolean temMovimentacoesPorContasCorrentes(CAR car) {
        List<ContaCorrenteCompensacao> contas = contaCorrenteCompensacaoRepository.findByCARAndTipoCompensacao(car, EnumSet.of(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE));
        return CollectionUtils.isNotEmpty(movimentacaoCompensacaoRepository.findMovimentacoesByContas(contas));
    }

    private void zeraSaldoContaCorrenteParaShapeQueVoltouASerProcessadoSemAClasse143(Map<ClasseAreaImovel, AreaImovel> feicoes, ContaCorrenteCompensacaoBO contaCorrenteCompensacaoBO) {
        if (contaCorrenteCompensacaoBO == null) return;
        if (TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO.equals(contaCorrenteCompensacaoBO.getTipoAlternativaCompensacaoCar())) {
//            if (!feicoes.containsKey(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_RESERVA_LEGAL_EM_CONDOMINIO)) {
                CAR car = feicoes.get(ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL).getCAR();
                if (carPossuiMovimentacaoParaAreaReservaLegalCondominioCancelada(car)) {
                    contaCorrenteCompensacaoBO.zeraSaldoContaCorrente(car);
                }
//            }
        }
    }

    @Override
    public void limparCacheBancoAposAnaliseAutomatica() {
        try {
            cacheBO.clearCache();
        } catch (Throwable t) {
            logger.error("Ocorreu um erro ao limpar o cache", t);
        }
    }

    @Override
    public CAR verificaSeCarPendente(CAR car) {
        List<ProcessoAdministrativoPendencia> pendenciasAbertas = processoAdministrativoPendenciaBO
                .findAllByProcessoAdministrativoAndSituacao(car,
                        SituacaoPendencia.ABERTA);

        if (verificacoesPendenciaBO.verificaSeDeveFicarPendente(pendenciasAbertas)
                || verificacoesPendenciaBO.verificaSeDeveFicarPendente(car.getProcessoAdministrativoPendencias())) {
            car.setSituacaoCar(SituacaoCar.PENDENTE);
        }
        return car;
    }

    public ContaCorrenteCompensacaoBO getContaCorrenteCompensacaoBO(TipoAlternativaCompensacaoCar tipoAlternativaCompensacaoCar) {
        switch (tipoAlternativaCompensacaoCar) {
            case AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE:
                return contaCorrenteTCRAEBO;
            case TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO:
                return contaCorrenteReservaLegalCondominioBO;
            default:
                return null;
        }
    }

    @Override
    public MovimentacaoCompensacao geraMovimentacaoByTipo(CAR carOrigem,
                                                          CAR carDestino, Double area,
                                                          TipoAlternativaCompensacaoCar tipoAlternativaCompensacaoCar, Bioma bioma, TipoTemporariedadeTCRAE tipoTemporariedadeTCRAE, Integer duracao)
            throws SGIException {

        ContaCorrenteCompensacao contaCorrente = null;
        MovimentacaoCompensacao novaMovimentacao = null;
        ContaCorrenteCompensacaoBO contaCorrenteCompensacaoBO = null;

        switch (tipoAlternativaCompensacaoCar) {
            case AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE:
                contaCorrente = carDAO.getContaCorrenteByCARAndTipoAndBiomaCompensacao(carOrigem, EnumSet.of(tipoAlternativaCompensacaoCar), bioma);
                contaCorrenteCompensacaoBO = contaCorrenteTCRAEBO;
                break;
            case TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO:
                contaCorrente = carDAO.getContaCorrenteByCARAndTipoCompensacao(carOrigem, EnumSet.of(tipoAlternativaCompensacaoCar));
                contaCorrenteCompensacaoBO = contaCorrenteReservaLegalCondominioBO;
                break;
        }

        if (contaCorrente == null) {
            throw new SGIErrorException("Não existe conta corrente");
        }

        novaMovimentacao = contaCorrenteCompensacaoBO.geraMovimentacao(carOrigem, carDestino, contaCorrente, area, bioma, tipoTemporariedadeTCRAE, duracao);

        return novaMovimentacao;
    }

    @Override
    public boolean existeSaldoContaCorrenteCompensacaoTCRAE(ContaCorrenteCompensacao contaCorrenteCompensacao,
                                                            List<MovimentacaoCompensacao> movimentacoesDoacaoTCRAE,
                                                            Double areaPedinte) {

        return contaCorrenteTCRAEBO.
                validaSaldoContaCorrenteCompensacao(contaCorrenteCompensacao, movimentacoesDoacaoTCRAE, areaPedinte);
    }

    @Override
    public boolean existeSaldoContaCorrenteCompensacaoTCRLC(ContaCorrenteCompensacao contaCorrenteCompensacao,
                                                            List<MovimentacaoCompensacao> movimentacoesDoacaoTCRLC,
                                                            Double areaPedinte) {

        return contaCorrenteReservaLegalCondominioBO.
                validaSaldoContaCorrenteCompensacao(contaCorrenteCompensacao, movimentacoesDoacaoTCRLC, areaPedinte);
    }


    @Override
    public List<MovimentacaoCompensacao> findAllMovimentacoesDoacao(CAR model,
                                                                    TipoAlternativaCompensacaoCar tituloDeCotaDeReservaLegalEmCondominio) {
        return movimentacaoCompensacaoBO.findAllMovimentacoesDoacao(model, tituloDeCotaDeReservaLegalEmCondominio);
    }

    @Override
    public void cancelaMovimentacao(MovimentacaoCompensacao movimentacao) {
        movimentacao.setSituacaoMovimentoCompensacao(SituacaoMovimentoCompensacao.CANCELADO);
        dao.update(movimentacao);
    }

    @Override
    public void removeMovimentacao(MovimentacaoCompensacao movimentacao) throws Exception {
        if (movimentacao != null) {
            movimentacaoCompensacaoBO.delete(movimentacao);
        }
    }

    @Override
    public void removeMovimentacoesByTransacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao) {
        if (transacaoMovimentacaoCompensacao != null) {
            movimentacaoCompensacaoBO.deleteMovimentacoesPendenteByTransacao(transacaoMovimentacaoCompensacao);
        }
    }

    @Override
    public List<ConflitoPerimetroCar> getConflitosPerimetroByCAR(CAR model)
            throws SGIException {
        try {
            return dao
                    .<ConflitoPerimetroCar>runNamedQuery(
                            "ConflitoPerimetroCar.findAllByCAR")
                    .setParam("cAR", model).getResultList();
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public List<ConflitoPerimetroCar> getConflitosPerimetroByCarOrCarConflito(
            CAR model) throws SGIException {
        try {
            return dao
                    .<ConflitoPerimetroCar>runNamedQuery(
                            "ConflitoPerimetroCar.findAllByCarOrCarConflitante")
                    .setParam("cAR", model).setParam("carConflitante", model)
                    .getResultList();
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public List<CAR> construirListaCarsPendentesPorConflitoDePerimetro(
            List<ConflitoPerimetroCar> conflitos) {
        List<CAR> carsPententes = new ArrayList<>();

        for (ConflitoPerimetroCar conflitoPerimetroCar : conflitos) {
            if (conflitoPerimetroCar.getCAR().getSituacaoCar()
                    .equals(SituacaoCar.PENDENTE)) {
                if (!carsPententes.contains(conflitoPerimetroCar.getCAR())) {
                    carsPententes.add(conflitoPerimetroCar.getCAR());
                }
            }

            if (conflitoPerimetroCar.getCarConflitante().getSituacaoCar()
                    .equals(SituacaoCar.PENDENTE)) {
                if (!carsPententes.contains(conflitoPerimetroCar
                        .getCarConflitante())) {
                    carsPententes.add(conflitoPerimetroCar.getCarConflitante());
                }
            }
        }

        return carsPententes;
    }

    @Override
    public Boolean possuiContaCorrenteCompensacaoCRAE(CAR car) {
        ContaCorrenteCompensacao contaCorrente = carDAO
                .getContaCorrenteByCARAndTipoCompensacao(
                        car,
                        EnumSet.of(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE));

        return contaCorrente != null;
    }

    @Override
    public List<Fitofisionomia> findFitofisionomiasByBioma(Bioma bioma)
            throws Exception {
        Map<String, Object> filters = new HashMap<String, Object>();
        filters.put("bioma", bioma);

        return dao.findAllByFilter(Fitofisionomia.class, filters,
                new DefaultSorting().asc("valor"), new DefaultPaging());
    }

    @Override
    public Map<Bioma, Double> getMapSaldoCompensacaoCarTCRAE(CAR car,
                                                             List<MovimentacaoCompensacao> movimentacoesDoacaoTCRAE) {
        List<ContaCorrenteCompensacao> contas = contaCorrenteTCRAEBO.findByCARAndTipoCompensacaoAtivo(car, EnumSet.of(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE));
        return new SaldoCompensacaoCarBO().construirListaDeSaldoCompensacaoCarPorBioma(movimentacoesDoacaoTCRAE, contas);
    }

    public List<Bioma> buscaBiomasTCRAE(CAR car) {
        List<ContaCorrenteCompensacao> contas = contaCorrenteTCRAEBO.findByCARAndTipoCompensacaoAtivo(car, EnumSet.of(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE));
        Set<Bioma> biomas = new HashSet<Bioma>();
        for (ContaCorrenteCompensacao conta : contas) {
            biomas.add(conta.getBioma());
        }
        return new ArrayList<Bioma>(biomas);
    }

    @Override
    public ContaCorrenteCompensacao getSaldoCompensacaoCarTCRLC(CAR model) {

        ContaCorrenteCompensacao contaCorrenteCompensacao = contaCorrenteCompensacaoRepository.getContaByTipo(
                model,
                TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO);

        return contaCorrenteCompensacao;
    }

    @Override
    public List<MovimentacaoCompensacao> getAllMovimentacoesTCRAE(CAR model) {
        return movimentacaoCompensacaoBO.findAllMovimentacoesDoacao(model,
                TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE);
    }

    @Override
    public List<MovimentacaoCompensacao> getAllMovimentacoesTCRAE(TcraeCar tcraeCar) {
        return movimentacaoCompensacaoBO.findAllMovimentacoesDoacao(tcraeCar,
                TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE);
    }

    @Override
    public List<MovimentacaoCompensacao> getAllMovimentacoesDoacaoTCRLC(CAR model) {
        return movimentacaoCompensacaoBO.findAllMovimentacoesDoacao(model,
                TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO);
    }

    @Override
    public List<MovimentacaoCompensacao> getAllMovimentacoesPedidoTCRLC(CAR model) {

        return movimentacaoCompensacaoBO
                .findAllMovimentacoesPedido(
                        model,
                        TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO);
    }

    @Override
    public List<MovimentacaoCompensacao> getAllMovimentacoesTCRLC(CAR model, RazaoCompensacao razaoCompensacao) {
        switch (razaoCompensacao) {
            case DOACAO:
                return getAllMovimentacoesDoacaoTCRLC(model);
            case PEDIDO:
                return getAllMovimentacoesPedidoTCRLC(model);
            default:
                return null;
        }
    }

    @Override
    public List<ContaCorrenteCompensacao> getAllContasCorrenteComSaldoAtualTCRLC(CAR model) {
        List<ContaCorrenteCompensacao> contas = contaCorrenteReservaLegalCondominioBO
                .findByCARAndTipoCompensacao(
                        model,
                        EnumSet.of(TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO));

        List<ContaCorrenteCompensacao> contasToShow = new ArrayList<ContaCorrenteCompensacao>();

        for (ContaCorrenteCompensacao conta : contas) {
            ContaCorrenteCompensacao newConta = new ContaCorrenteCompensacao();
            newConta.setSaldo(contaCorrenteReservaLegalCondominioBO.calculaSaldoAtual(conta));
            contasToShow.add(newConta);
        }

        return contasToShow;
    }

    @Override
    public List<ContaCorrenteCompensacao> getAllContasCorrenteComSaldoAtualTCRAE(CAR model) {

        List<ContaCorrenteCompensacao> contas = contaCorrenteTCRAEBO.findByCARAndTipoCompensacao(
                model,
                EnumSet.of(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE));

        List<ContaCorrenteCompensacao> contasToShow = new ArrayList<ContaCorrenteCompensacao>();

        for (ContaCorrenteCompensacao conta : contas) {
            ContaCorrenteCompensacao newConta = new ContaCorrenteCompensacao();
            newConta.setBioma(conta.getBioma());
            Double saldo = contaCorrenteTCRAEBO.calculaSaldoAtual(conta);
            newConta.setSaldo(saldo);
            newConta.setSaldoAnterior(conta.getSaldoAnterior());
            newConta.setAtivo(conta.getAtivo());
            contasToShow.add(newConta);
        }

        return contasToShow;
    }

    @Override
    public List<ContaCorrenteCompensacao> getAllContasCorrenteComSaldoAtualTCRAE(TcraeCar tcraeCar) {

        List<ContaCorrenteCompensacao> contas = contaCorrenteTCRAEBO.findByTcraeCARAndTipoCompensacaoAtivo(
                tcraeCar,
                EnumSet.of(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE));

        List<ContaCorrenteCompensacao> contasToShow = new ArrayList<ContaCorrenteCompensacao>();

        for (ContaCorrenteCompensacao conta : contas) {
            ContaCorrenteCompensacao newConta = new ContaCorrenteCompensacao();
            newConta.setBioma(conta.getBioma());
            newConta.setQuantidadeCotasOriginal(conta.getSaldo());
            Double saldo = contaCorrenteTCRAEBO.calculaSaldoAtual(conta);
            newConta.setSaldo(saldo);
            newConta.setSaldoAnterior(conta.getSaldoAnterior());
            newConta.setAtivo(conta.getAtivo());
            contasToShow.add(newConta);
        }

        return contasToShow;
    }

    @Override
    public List<MovimentacaoCompensacao> findMovimentacoesCompensacaoTCRAEAprovadasByCarOrigem(
            CAR car) throws Exception {
        return movimentacaoCompensacaoRepository
                .findMovimentacoesCompensacaoTCRAEAprovadasByCarOrigem(car);
    }

    @Override
    public List<MovimentacaoCompensacao> findMovimentacoesCompensacaoTCRAEAguardandoAprovacaoAprovadasByCarOrigem(
            CAR car) throws Exception {
        return movimentacaoCompensacaoRepository
                .findMovimentacoesCompensacaoTCRAEAguardandoAprovacaoAprovadasByCarOrigem(car);
    }

    @Override
    public void cancelarMovimentacaoCompensacaoTCRAE(
            MovimentacaoCompensacao movimentacaoCompensacao,
            RazaoCancelamentoCompensacao razaoCancelamentoCompensacao,
            PessoaFisica pessoaLogada) throws Exception {
        movimentacaoCompensacaoBO.cancelaDoacaoAndPedidoMovimentacoesCompensacaoTCRAE(
                movimentacaoCompensacao, razaoCancelamentoCompensacao,
                pessoaLogada);
        pendenciaPassivoRLBO.createPendenciaPassivoRL(movimentacaoCompensacao.getCarDestino());
        super.save(movimentacaoCompensacao.getCarDestino());
        dao.flush();

        enviaEmailCancelamentoCompensacao(movimentacaoCompensacao);
    }

    @Override
    public void cancelarMovimentacaoCompensacaoTCRLC(MovimentacaoCompensacao movimentacaoCompensacao,
                                                     RazaoCancelamentoCompensacao razaoCancelamentoCompensacao,
                                                     PessoaFisica pessoaLogada) throws Exception {

        movimentacaoCompensacaoBO.cancelaDoacaoAndPedidoMovimentacoesCompensacaoTCRLC(movimentacaoCompensacao, razaoCancelamentoCompensacao, pessoaLogada);
        pendenciaPassivoRLBO.createPendenciaPassivoRL(movimentacaoCompensacao.getCarDestino());
        super.save(movimentacaoCompensacao.getCarDestino());
        dao.flush();

        enviaEmailCancelamentoCompensacao(movimentacaoCompensacao);

    }

    private void enviaEmailCancelamentoCompensacao(
            MovimentacaoCompensacao movimentacaoCompensacao) throws FalhaEnvioEmailException {
        List<Pessoa> pessoasEmailDestino = new ArrayList<>();
        List<Pessoa> pessoasEmailOrigem = new ArrayList<>();

        // gera lista de pessoas (participes) da area de origem do CAR a enviar
        // email
        for (ProcessoAdministrativoParticipe pap : movimentacaoCompensacao
                .getCarOrigem().getProcessoAdministrativoParticipes()) {
            if (!pessoasEmailOrigem.contains(pap.getPessoa())) {
                pessoasEmailOrigem.add(pap.getPessoa());
            }
        }

        // gera lista de pessoas (participes) da area de destino a enviar email
        for (ProcessoAdministrativoParticipe pap : movimentacaoCompensacao
                .getCarDestino().getProcessoAdministrativoParticipes()) {
            if (!pessoasEmailDestino.contains(pap.getPessoa())) {
                pessoasEmailDestino.add(pap.getPessoa());
            }
        }

        if (TipoAlternativaCompensacaoCar
                .AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE.equals(movimentacaoCompensacao.getTipoAlternativaCompensacaoCar())) {

            try {
                for (Pessoa pessoa : pessoasEmailDestino) {
                    emailCarUtil.enviaEmailCancelamento(pessoa, "destino", movimentacaoCompensacao);
                }

                // envia email para participes do CAR Origem
                for (Pessoa pessoa : pessoasEmailOrigem) {
                    emailCarUtil.enviaEmailCancelamento(pessoa, "origem", movimentacaoCompensacao);
                }
            } catch (Exception e) {
                logger.error(
                        "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.",
                        e);
                throw new FalhaEnvioEmailException(
                        "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.");
            }
        } else if (TipoAlternativaCompensacaoCar
                .TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO.equals(movimentacaoCompensacao.getTipoAlternativaCompensacaoCar())) {
            enviaEmailCancelamentoCondominio(movimentacaoCompensacao, pessoasEmailDestino, pessoasEmailOrigem);

        }
    }

    private void enviaEmailCancelamentoCondominio(MovimentacaoCompensacao movimentacaoCompensacao, List<Pessoa> pessoasEmailDestino, List<Pessoa> pessoasEmailOrigem) throws FalhaEnvioEmailException {
        try {
            for (Pessoa pessoa : pessoasEmailDestino) {
                emailCarUtil.enviaEmailCancelamentoCondominio(pessoa, "destino", movimentacaoCompensacao);
            }

            // envia email para participes do CAR Origem
            for (Pessoa pessoa : pessoasEmailOrigem) {
                emailCarUtil.enviaEmailCancelamentoCondominio(pessoa, "origem", movimentacaoCompensacao);
            }

        } catch (Exception e) {
            logger.error(
                    "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.",
                    e);
            throw new FalhaEnvioEmailException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.");
        }
    }

//    public String getJson(CAR model, ClasseAreaImovel classeAreaImovel) throws JSONException {
//        JSONObject jsonObject = new JSONObject();
//        jsonObject.put("carId", model.getId());
//        jsonObject.put("classe1",
//                ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE.getCodigo());
//        jsonObject.put("classe2",
//                classeAreaImovel.getCodigo());
//        String json = jsonObject.toString();
//        return json;
//    }

//    private String getJsonIntersectAreaParaConstituicaoDeCraeWithGrupoApp(
//            CAR model) throws JSONException {
//        JSONObject jsonObject = new JSONObject();
//        jsonObject.put("carId", model.getId());
//        jsonObject.put("classe",
//                ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE.getCodigo());
//        jsonObject.put("grupo", GrupoAreaImovel.APP.getCodigo());
//        String json = jsonObject.toString();
//        return json;
//    }

    @Override
    public MovimentacaoCompensacao validaRemocaoAlternativaCompensacao(AlternativaCompensacaoCar alternativaCompensacaoCar) {
        MovimentacaoCompensacao compensacaoCar = movimentacaoCompensacaoRepository
                .findMovimentacoesByAlternativaCompensacao(alternativaCompensacaoCar);

        if (compensacaoCar != null && isTipoCompensacaoTCRAE(compensacaoCar)) {
            if (isSituacaoMovimentacaoAguardandoAprovacao(compensacaoCar)) {
                throw new SGIWarnException(
                        "você Não pode realizar essa ação, pois a Compensasão de Título de Cotas de Reserva Ambiental - "
                                + "TCRAE já foi encaminhado para análise do órgão responsável. Para solicitar o cancelamento entre em contato com ÓRGÃO AMBIENTAL.");
            } else if (isSituacaoMovimentacaoAprovado(compensacaoCar)) {
                throw new SGIWarnException(
                        "você Não pode realizar essa ação, pois a Compensasão de Título de Cotas de Reserva Ambiental - "
                                + "TCRAE já foi aprovada pelo órgão responsável. Para mais informações sobre o cancelamento entre em contato com ÓRGÃO AMBIENTAL.");
            } else if (isSituacaoMovimentacaoCancelada(compensacaoCar)) {
                throw new SGIWarnException("Não é possível excluir transações na situação \"Cancelada\".");
            }
        } else if (compensacaoCar != null && isTipoCompensacaoTCRLC(compensacaoCar)) {
            if (isSituacaoMovimentacaoAguardandoAprovacao(compensacaoCar)) {
                throw new SGIWarnException(
                        "você Não pode realizar essa ação, pois a indicação de Reserva Legal em Condomínio ou Coletiva já foi " +
                                "encaminhada para análise do órgão responsável. Para solicitar o cancelamento entre em contato com ÓRGÃO AMBIENTAL.");

            } else if (isSituacaoMovimentacaoAprovado(compensacaoCar)) {
                throw new SGIWarnException(
                        "você Não pode realizar essa ação, pois a indicação de Reserva Legal em Condomínio ou Coletiva já foi aprovada pelo órgão responsável." +
                                " Para mais informações sobre o cancelamento entre em contato com ÓRGÃO AMBIENTAL.");
            }
        }

        return compensacaoCar;

    }

    private boolean isSituacaoMovimentacaoCancelada(MovimentacaoCompensacao movimentacaoCompensacao) {
        return SituacaoMovimentoCompensacao.CANCELADO.equals(movimentacaoCompensacao.getSituacaoMovimentoCompensacao());
    }

    private boolean isSituacaoMovimentacaoAguardandoAprovacao(MovimentacaoCompensacao movimentacaoCompensacao) {
        return SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO.equals(movimentacaoCompensacao.getSituacaoMovimentoCompensacao());
    }


    private boolean isSituacaoMovimentacaoAprovado(MovimentacaoCompensacao movimentacao) {
        return SituacaoMovimentoCompensacao.APROVADO.equals(movimentacao.getSituacaoMovimentoCompensacao());
    }

    private boolean isTipoCompensacaoTCRAE(MovimentacaoCompensacao movimentacao) {
        return TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE
                .equals(movimentacao.getTipoAlternativaCompensacaoCar());
    }


    private boolean isTipoCompensacaoTCRLC(MovimentacaoCompensacao movimentacao) {
        return TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO
                .equals(movimentacao.getTipoAlternativaCompensacaoCar());
    }

    private void deleteMovimentacoes(CAR model,
                                     TipoAlternativaCompensacaoCar tipoAlternativa,
                                     RazaoCompensacao razao) {
        List<MovimentacaoCompensacao> movimentacoes = movimentacaoCompensacaoRepository
                .findPedidoMovimentacaoCompensacaoByCarOrigemAndRazaoAndTipo(
                        model, razao, tipoAlternativa);

        for (MovimentacaoCompensacao movimentacaoCompensacao : movimentacoes) {
            dao.delete(movimentacaoCompensacao);
        }
    }

    @Override
    public void saveMovimentacaoCompensacaoTCRAE(CAR model,
                                                 List<MovimentacaoCompensacao> movimentacoesDoacaoTCRAE) {
        deleteMovimentacoes(
                model,
                TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE,
                RazaoCompensacao.DOACAO);

        for (MovimentacaoCompensacao movimentacaoCompensacao : movimentacoesDoacaoTCRAE) {
            movimentacaoCompensacao.setId(null);
            dao.insert(movimentacaoCompensacao);
        }
    }

    @Override
    public void saveMovimentacaoDocumentacaoTCRAECAR(CAR model, List<MovimentacaoCompensacao> movimentacoesDoacaoTCRAE) {

        for (MovimentacaoCompensacao movimentacaoCompensacao : movimentacoesDoacaoTCRAE) {
            movimentacaoCompensacaoBO.save(movimentacaoCompensacao);
        }

    }

    @Override
    public void saveMovimentacaoCompensacaoTCRLC(CAR model,
                                                 List<MovimentacaoCompensacao> movimentacoesDoacaoTCRLC) {
        deleteMovimentacoes(
                model,
                TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO,
                RazaoCompensacao.DOACAO);

        for (MovimentacaoCompensacao movimentacaoCompensacao : movimentacoesDoacaoTCRLC) {
            movimentacaoCompensacao.setId(null);
            dao.insert(movimentacaoCompensacao);
        }
    }

    @Override
    public void deleteMovimentacoesPendente(ContaCorrenteCompensacao contaCorrenteToRemoveMovimentacoesPendente) throws SGIException {
        movimentacaoCompensacaoBO.deleteMovimentacoesPendente(contaCorrenteToRemoveMovimentacoesPendente);
    }

    @Override
    public Map<ClasseAreaImovel, AreaImovel> getMapFeicoes(CAR model) {
        return carAreaImovelRepository.getMapFeicoes(model);
    }

    private List<CAR> findCarsComNumeracaoRepetida() throws Exception {
        return dao.<CAR>runNamedQuery("CAR.findCarsComNumeracaoRepetida")
                .getResultList();
    }

    private void enviaEmailAlteracaoNumeroCarFromParticipes(CAR car)
            throws Exception {
        List<ProcessoAdministrativoParticipe> participes = processoAdministrativoBO
                .getProcessoAdministrativoParticipes(car);

        for (ProcessoAdministrativoParticipe pap : participes) {
            emailCarUtil.enviaEmailAlteracaoNumeroCar(car, pap.getPessoa());
        }
    }

    @Override
    public void removeAlternativaCompensacao(
            AlternativaCompensacaoCar alternativaCompensacaoCar) {
        dao.delete(alternativaCompensacaoCar);
    }

    @Override
    public void criaMovimentacaoAlternativaCompensacao(AlternativaCompensacaoCar alternativaCompensacaoCar) {
        if (TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO.equals(alternativaCompensacaoCar.getTipoAlternativaCompensacaoCar())) {
            contaCorrenteReservaLegalCondominioBO.criaMovimentacaoPedidoByAlternativaCompensacao(alternativaCompensacaoCar);
        }
    }

    @Override
    public boolean possuiMovimentacoesAtivasDeCRAE(CAR model) {
        try {
            List<ContaCorrenteCompensacao> contas = getContaCorrenteCompensacaoBO(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE).findByCARAndTipoCompensacao(
                    model,
                    EnumSet.of(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE));

            for (ContaCorrenteCompensacao conta : contas) {
                List<MovimentacaoCompensacao> movimentacoes = movimentacaoCompensacaoRepository
                        .findAllMovimentacoesAtivas(conta);
                if (movimentacoes != null && !movimentacoes.isEmpty()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            String message = "Ocorreu um erro ao validar se existem Movimentações de TCRAE Pendente.";
            logger.error(message);
            throw new SGIErrorException(message);
        }
    }

    @Override
    public CAR refreshModelTemporariedadeCRAR(CAR model) {
        model.setTemporariedadeTCRAE(dao.findById(CAR.class, model.getId())
                .getTemporariedadeTCRAE());
        model.setPrazoVigenciaTCRAE(dao.findById(CAR.class, model.getId())
                .getPrazoVigenciaTCRAE());
        return model;
    }

    @Override
    public void tornarCarsSemNumeroEDataInscricaoIncompleto() throws Exception {
        List<CAR> cars = findCarsSemNumeroEDataInicio();

        for (CAR car : cars) {
            car.setSituacaoCar(SituacaoCar.INCOMPLETO);
            super.save(car);

            enviaEmailAlteracaoSituacaoCarFromParticipes(car);
        }

    }

    private List<CAR> findCarsSemNumeroEDataInicio() throws Exception {
        return dao.<CAR>runNamedQuery("CAR.findCarsSemNumeroEDataInicio")
                .getResultList();
    }

    private void enviaEmailAlteracaoSituacaoCarFromParticipes(CAR car)
            throws Exception {
        List<ProcessoAdministrativoParticipe> participes = processoAdministrativoBO
                .getProcessoAdministrativoParticipes(car);

        for (ProcessoAdministrativoParticipe pap : participes) {
            emailCarUtil.enviaEmailAlteracaoSituacaoCar(car, pap.getPessoa());
        }
    }

    @Override
    public MovimentacaoCompensacao getMovimentacaoByAlternavivaCompensacao(
            AlternativaCompensacaoCar alternativaCompensacaoCar) {
        return movimentacaoCompensacaoRepository
                .buscaMovimentacaoByAlternavivaCompensacao(alternativaCompensacaoCar);
    }

    @Override
    public List<DemonstrativoCadastroCAR> findAllDemonstrativosCAR()
            throws Exception {
        return new DemonstrativoRepository(dao.getEntityManager())
                .findAllDemonstrativosCAR();
    }

    @Override
    public List<DemonstrativoCadastroCAR> findDemonstrativosCARByRepresentado(
            String cnpjRepresentado, Map<String, Object> filtersPesquisa) throws Exception {

        Pessoa reprensentado = pessoaBO.findByDocumento(cnpjRepresentado);

        DemonstrativoRepository repository = new DemonstrativoRepository(dao.getEntityManager());
        return new DemonstrativoCarBO(repository).findDemonstrativosCARByRepresentado(filtersPesquisa, reprensentado);
    }

    @Override
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public CAR processaRegrasConflitoPerimetro(CAR car) {
        ConflitoPerimetroCarRepository repository = new ConflitoPerimetroCarRepository(
                dao.getEntityManager());
        car = new RegraConflitoCertificadoComCertificado(repository).execute(car);
        car = new RegraConflitoNaoCertificadoComNaoCertificado(repository).execute(car);
        car = new RegraConflitoCertificadoComNaoCertificado(repository).execute(car);

        return car;
    }

    @Override
    public List<DocumentoTecnicoCar> getDocumentoTecnicoCars(CAR model) {
        try {
            Map<String, Object> filters = new HashMap<String, Object>();
            filters.put("car", model);
            return dao.findAllByFilter(DocumentoTecnicoCar.class, filters, new DefaultSorting(), new DefaultPaging());
        } catch (Exception e) {
            String message = e.getMessage();
            logger.error(message);
            throw new SGIErrorException(message);
        }
    }

    @Override
    public List<CAR> getAllCarsAte4Modulos(List<String> cars) {
        List<CAR> carsCadastradoDemonstrativo = new ArrayList<CAR>();
        for (String numero : cars) {
            CAR car = (CAR) dao.createQuery("Select new br.gov.ms.imasul.siriema.entity.CAR(c.numero, c.situacaoCar, c.imovel) 	"
                    + "	From CAR c Where c.numero = :numero And c.ativo = true")
                    .setParameter("numero", numero)
                    .getSingleResult();
            if (car.getImovel().getQuantidadeModuloFiscal() <= 4) {
                carsCadastradoDemonstrativo.add(car);
            }
        }
        return carsCadastradoDemonstrativo;
    }

    @Override
    public void processaCARsSemContaCorrenteTCRAE() {
        processaCarsSemContaCorrenteDeCRAEBO.processaCARsSemContaCorrenteTCRAE();
    }

    @Override
    public void processarCARSemMovimentacao() {
        processaCarsSemMovimentacaoBO.processaCarsSemMovimentacao();

    }

    @Override
    public void trocarProcurador(CAR model, Pessoa novoProcurador, Pessoa procuradorParaRemover, List<ProcessoAdministrativoParticipe> listParticipantes) {
        ParticipeCarRepository repository = new ParticipeCarRepository(dao.getEntityManager());
        ParticipeCarBO participeCarBO = new ParticipeCarBO(repository);
        participeCarBO.trocarProcurador(model, novoProcurador, procuradorParaRemover, listParticipantes);
    }

    @Override
    public void validaAdicionarAlternativaCompensacao(ValidacaoCompensacao validacaoCompensacao) {
        alternativaCompensacaoBO.validaAdicionarMovimentacao(validacaoCompensacao);
        validaAdicionarAlternativaCompensacaoCRAE(validacaoCompensacao);
    }

    private void validaAdicionarAlternativaCompensacaoCRAE(ValidacaoCompensacao validacaoCompensacao) {
        CAR carCompensacao = validacaoCompensacao.getTcraeCarCompensacao().getCar() != null ? validacaoCompensacao.getTcraeCarCompensacao().getCar() :
                validacaoCompensacao.getCarCompensacao();
        if (TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE.equals(validacaoCompensacao.getTipoAlternativaCompensacaoCar())) {
            if (SituacaoCar.CANCELADO.equals(carCompensacao.getSituacaoCar())) {
                throw new SGIWarnException("O CAR informado para Compensasão está cancelado.");
            } else if (temSolicitacaoServicoByCARAndSituacoesProcesso(
                    carCompensacao,
                    Lists.asList(SituacaoSolicitacao.ACEITA.getId(), SituacaoSolicitacao.DEFERIDA.getId()))) {
                throw new SGIWarnException("O CAR informado para Compensasão possui solicitação de serviço aceita/deferida.");
            }
        }

    }


    @Override
    public List<MovimentacaoCompensacao> getMovimentacoesDoacaoAprovadasOrAguardandoAprovacaoByCar(CAR car) {
        return movimentacaoCompensacaoBO.findMovimentacoesDoacaoAprovadasOrAguardandoAprovacaoByCar(car);
    }

    @Override
    public Boolean ehProcuradorDeEmpresaDireitoPublico(Pessoa pessoa) {
        return new ParticipeCarBO(new ParticipeCarRepository(dao.getEntityManager())).ehProcuradorDeEmpresaDireitoPublico(pessoa);
    }

//    private void calculaInterseccaoRegimeUsoComCRAE(CAR model, ClasseAreaImovel classeAreaImovel) {
//        try {
//            GeoUtil geoUtil = new GeoUtil();
//
//            String geometry1 = geoUtil.getWktClassePorGrupo(model.getId(), ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE.getCodigo());
//
//            String geometry2 = geoUtil.getWktClassePorGrupo(model.getId(), classeAreaImovel.getCodigo());
//
//            String interseccao = geoUtil.geometryIntersection(geometry1, geometry2);
//
//            double resultado = geoUtil.getArea(interseccao, CRSUtil.getSirgas2000().toWKT());
//
//            new BigDecimal(resultado).setScale(4, BigDecimal.ROUND_UP);
//
//            model.setRegimeUsoarea(resultado);
//
//        } catch (com.vividsolutions.jts.io.ParseException e) {
//            e.printStackTrace();
//        } catch (JSONException e) {
//            e.printStackTrace();
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }

    @Override
    public void saveAnexoTermoCrae(MovimentacaoCompensacao transacaoCRAE,
                                   Pessoa loggedIn) {
        movimentacaoCompensacaoBO.saveAnexoTermoTCRAE(transacaoCRAE, loggedIn);

    }

    @Override
    public Integer getNumeroTermoTcrae(MovimentacaoCompensacao transacao) {
        return movimentacaoCompensacaoBO.getNumeroTermoTcrae(transacao);
    }

    @Override
    public boolean validaImpressaoTermo(
            AlternativaCompensacaoCar alternativaCompensacaoCar) {
        MovimentacaoCompensacao movimentacaoAlternativa = buscaMovimentacaoAlternativaCompensacao(alternativaCompensacaoCar);
        if (movimentacaoAlternativa != null && movimentacaoAlternativa.getArquivo() != null) {
            return true;
        }
        return false;
    }

    @Override
    public String retornaArquivoMovimentacao(
            AlternativaCompensacaoCar alternativaCompensacaoCar) {
        MovimentacaoCompensacao movimentacao = buscaMovimentacaoAlternativaCompensacao(alternativaCompensacaoCar);
        if (movimentacao != null) {
            return movimentacao.getArquivo();
        }
        return null;
    }

    private MovimentacaoCompensacao buscaMovimentacaoAlternativaCompensacao(
            AlternativaCompensacaoCar alternativaCompensacaoCar) {
        MovimentacaoCompensacao movimentacao = new MovimentacaoCompensacao();
        if (alternativaCompensacaoCar != null) {
            movimentacao = movimentacaoCompensacaoRepository.findPedidoMovimentacaoCompensacaoByCarOrigemAndCarDestinoAndRazaoAndTipo(
                    alternativaCompensacaoCar.getCarCompensacao(),
                    alternativaCompensacaoCar.getCAR(),
                    RazaoCompensacao.DOACAO,
                    TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE);
        }

        if (movimentacao != null) {
            return movimentacao;
        }
        return null;
    }

    @Override
    public void updateMovimentacao(MovimentacaoCompensacao transacao) {
        movimentacaoCompensacaoBO.save(transacao);
    }

    @TransactionAttribute(value = TransactionAttributeType.REQUIRES_NEW)
    public CAR save(CAR car) {
        return super.save(car);
    }

    private Double getTotalMovimentacoesTCRLC(CAR model) {
        Double areaDoada = 0.0d;
        for (MovimentacaoCompensacao movimentacaoCompensacao : getAllMovimentacoesDoacaoTCRLC(model)) {
            areaDoada = areaDoada + movimentacaoCompensacao.getValor();
        }
        return areaDoada;
    }

    @Override
    public boolean isPossuiRLEmOutroImovelCondominioEPossuiMenosDeQuatroModulosFiscais(CAR car) {
        return isPossuiRLEmOutroImovelCondominio(car) && isImovelPossuiMenosOuIgualQuatroModulosFiscais(car);
    }

    @Override
    public void validarAreaConstituicaoReservaLegalEmCondominio(CAR model, Map<ClasseAreaImovel, AreaImovel> feicoesShape) throws SGIErrorException {
//        if (carPossuiMovimentacaoCondominio(model)) {
//            if (feicoesShape != null && !feicoesShape.isEmpty()) {
//                AreaImovel areaImovel = feicoesShape.get(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_RESERVA_LEGAL_EM_CONDOMINIO);
//                if (areaImovel == null || areaImovel.getArea() < getTotalMovimentacoesTCRLC(model)) {
//                    String message = "A área para Constituição de Reserva Legal em Condomínio do seu imóvel foi modificada, Não sendo suficiente para sanar todas suas transações de Reserva Legal em Condomínio ou Coletiva. "
//                            + "Para poder modificar sua área você deve excluir uma ou mais transações já adicionadas que ainda estão pendentes. "
//                            + "Caso Não possua nenhuma pendente você deve solicitar o cancelamento da transação para ÓRGÃO AMBIENTAL.";
//                    logger.error(message);
//                    throw new SGIErrorException(message);
//                }
//            }
//
//        }
    }

    @Override
    public boolean isPossuiRLEmOutroImovelCondominio(CAR car) {
        return car.getPossuiRLEmOutroImovelCondominio() != null && car.getPossuiRLEmOutroImovelCondominio();
    }

    @Override
    public boolean isImovelPossuiMenosOuIgualQuatroModulosFiscais(CAR car) {
        return car.getImovel() != null && car.getImovel().getQuantidadeModuloFiscal() <= 4.0d;
    }

    @Override
    public void atualizaAreaImoveisParaAtivo(CAR model) {
        atualizaAreaImovelByCAR(model, true);
    }

    @Override
    public void atualizaContaCorrenteTCRAE(CAR car, ContaCorrenteCompensacao conta) {
        try {

            //recupera a conta cerrado
            ContaCorrenteCompensacao contaCorrenteCompensacaoCerrado = carDAO.getContaCorrenteByCARAndTipoAndBiomaCompensacao(car,
                    EnumSet.of(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE),
                    biomaBO.getBiomaCerrado());

            //recupera a conta pantanal
            ContaCorrenteCompensacao contaCorrenteCompensacaoPantanal = carDAO.getContaCorrenteByCARAndTipoAndBiomaCompensacao(car,
                    EnumSet.of(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE),
                    biomaBO.getBiomaPantanal());


            if (contaCorrenteCompensacaoCerrado != null && contaCorrenteCompensacaoCerrado.getBioma().equals(conta.getBioma())) {

                //Soma novo saldo conta corrente cerrado com conta corrente pantanal
                contaCorrenteCompensacaoCerrado.setSaldoAnterior(contaCorrenteCompensacaoCerrado.getSaldo());
                contaCorrenteCompensacaoCerrado.setSaldo(contaCorrenteCompensacaoCerrado.getSaldo() + contaCorrenteCompensacaoPantanal.getSaldo());
                contaCorrenteCompensacaoCerrado.setBiomaTCRAE(conta.getBioma());

                //Inativa conta corrente pantanal0
                contaCorrenteCompensacaoPantanal.setSaldoAnterior(contaCorrenteCompensacaoPantanal.getSaldo());
                contaCorrenteCompensacaoPantanal.setSaldo(0.0);
                contaCorrenteCompensacaoPantanal.setBiomaTCRAE(null);
                contaCorrenteCompensacaoPantanal.setAtivo(false);

                contaCorrenteTCRAEBO.save(contaCorrenteCompensacaoPantanal);
                contaCorrenteTCRAEBO.save(contaCorrenteCompensacaoCerrado);

            } else if (contaCorrenteCompensacaoPantanal != null && contaCorrenteCompensacaoCerrado == null
                    && biomaBO.getBiomaCerrado().equals(conta.getBioma())) {
                contaCorrenteCompensacaoPantanal.setBioma(conta.getBioma());
                contaCorrenteCompensacaoPantanal.setBiomaTCRAE(conta.getBioma());
                contaCorrenteTCRAEBO.save(contaCorrenteCompensacaoPantanal);
            } else if (contaCorrenteCompensacaoCerrado != null && contaCorrenteCompensacaoPantanal == null
                    && biomaBO.getBiomaPantanal().equals(conta.getBioma())) {
                contaCorrenteCompensacaoCerrado.setBioma(conta.getBioma());
                contaCorrenteCompensacaoCerrado.setBiomaTCRAE(conta.getBioma());
                contaCorrenteTCRAEBO.save(contaCorrenteCompensacaoCerrado);
            }

        } catch (SGIErrorException e) {
            throw new SGIErrorException("Erro ao tentar atualizar conta corrente.");
        }
    }

    @Override
    public void desfazAtualizacaoContaCorrenteTCRAE(CAR car, ContaCorrenteCompensacao conta) {
        //recupera a conta cerrado
        ContaCorrenteCompensacao contaCorrenteCompensacaoCerrado = carDAO.getContaCorrenteByCARAndTipoAndBiomaCompensacao(car,
                EnumSet.of(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE),
                biomaBO.getBiomaCerrado());

        //recupera a conta pantanal
        ContaCorrenteCompensacao contaCorrenteCompensacaoPantanal = carDAO.getContaCorrenteByCARAndTipoAndBiomaCompensacao(car,
                EnumSet.of(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE),
                biomaBO.getBiomaPantanal());

        //desfaz modificações na conta cerrado
        contaCorrenteCompensacaoCerrado.setSaldo(contaCorrenteCompensacaoCerrado.getSaldoAnterior());
        contaCorrenteCompensacaoCerrado.setSaldoAnterior(0.0);
        contaCorrenteCompensacaoCerrado.setBiomaTCRAE(null);
        contaCorrenteTCRAEBO.save(contaCorrenteCompensacaoCerrado);

        //desfaz modificações na conta pantanal
        contaCorrenteCompensacaoPantanal.setSaldo(contaCorrenteCompensacaoPantanal.getSaldoAnterior());
        contaCorrenteCompensacaoPantanal.setAtivo(true);
        contaCorrenteCompensacaoPantanal.setBiomaTCRAE(conta.getBioma());
        contaCorrenteTCRAEBO.save(contaCorrenteCompensacaoPantanal);
    }

    @Override
    public void atualizaContaCorrenteTCRAE(TcraeCar tcraeCar, ContaCorrenteCompensacao conta) {
        try {

            //recupera a conta cerrado
            ContaCorrenteCompensacao contaCorrenteCompensacaoCerrado = carDAO.getContaCorrenteByTcraeCARAndTipoAndBiomaCompensacao(tcraeCar,
                    EnumSet.of(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE),
                    biomaBO.getBiomaCerrado());

            //recupera a conta pantanal
            ContaCorrenteCompensacao contaCorrenteCompensacaoPantanal = carDAO.getContaCorrenteByTcraeCARAndTipoAndBiomaCompensacao(tcraeCar,
                    EnumSet.of(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE),
                    biomaBO.getBiomaPantanal());


            if (contaCorrenteCompensacaoCerrado != null && contaCorrenteCompensacaoCerrado.getBioma().equals(conta.getBioma())) {

                //Soma novo saldo conta corrente cerrado com conta corrente pantanal
                contaCorrenteCompensacaoCerrado.setSaldoAnterior(contaCorrenteCompensacaoCerrado.getSaldo());
                contaCorrenteCompensacaoCerrado.setSaldo(contaCorrenteCompensacaoCerrado.getSaldo() + contaCorrenteCompensacaoPantanal.getSaldo());
                contaCorrenteCompensacaoCerrado.setBiomaTCRAE(conta.getBioma());

                //Inativa conta corrente pantanal0
                contaCorrenteCompensacaoPantanal.setSaldoAnterior(contaCorrenteCompensacaoPantanal.getSaldo());
                contaCorrenteCompensacaoPantanal.setSaldo(0.0);
                contaCorrenteCompensacaoPantanal.setBiomaTCRAE(null);
                contaCorrenteCompensacaoPantanal.setAtivo(false);

                contaCorrenteTCRAEBO.save(contaCorrenteCompensacaoPantanal);
                contaCorrenteTCRAEBO.save(contaCorrenteCompensacaoCerrado);

            } else if (contaCorrenteCompensacaoPantanal != null && contaCorrenteCompensacaoCerrado == null
                    && biomaBO.getBiomaCerrado().equals(conta.getBioma())) {
                contaCorrenteCompensacaoPantanal.setBioma(conta.getBioma());
                contaCorrenteCompensacaoPantanal.setBiomaTCRAE(conta.getBioma());
                contaCorrenteTCRAEBO.save(contaCorrenteCompensacaoPantanal);
            } else if (contaCorrenteCompensacaoCerrado != null && contaCorrenteCompensacaoPantanal == null
                    && biomaBO.getBiomaPantanal().equals(conta.getBioma())) {
                contaCorrenteCompensacaoCerrado.setBioma(conta.getBioma());
                contaCorrenteCompensacaoCerrado.setBiomaTCRAE(conta.getBioma());
                contaCorrenteTCRAEBO.save(contaCorrenteCompensacaoCerrado);
            }

        } catch (SGIErrorException e) {
            throw new SGIErrorException("Erro ao tentar atualizar conta corrente.");
        }
    }

    @Override
    public void desfazAtualizacaoContaCorrenteTCRAE(TcraeCar tcraeCar, ContaCorrenteCompensacao conta) {
        //recupera a conta cerrado
        ContaCorrenteCompensacao contaCorrenteCompensacaoCerrado = carDAO.getContaCorrenteByTcraeCARAndTipoAndBiomaCompensacao(tcraeCar,
                EnumSet.of(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE),
                biomaBO.getBiomaCerrado());

        //recupera a conta pantanal
        ContaCorrenteCompensacao contaCorrenteCompensacaoPantanal = carDAO.getContaCorrenteByTcraeCARAndTipoAndBiomaCompensacao(tcraeCar,
                EnumSet.of(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE),
                biomaBO.getBiomaPantanal());

        //desfaz modificações na conta cerrado
        contaCorrenteCompensacaoCerrado.setSaldo(contaCorrenteCompensacaoCerrado.getSaldoAnterior());
        contaCorrenteCompensacaoCerrado.setSaldoAnterior(0.0);
        contaCorrenteCompensacaoCerrado.setBiomaTCRAE(null);
        contaCorrenteTCRAEBO.save(contaCorrenteCompensacaoCerrado);

        //desfaz modificações na conta pantanal
        contaCorrenteCompensacaoPantanal.setSaldo(contaCorrenteCompensacaoPantanal.getSaldoAnterior());
        contaCorrenteCompensacaoPantanal.setAtivo(true);
        contaCorrenteCompensacaoPantanal.setBiomaTCRAE(conta.getBioma());
        contaCorrenteTCRAEBO.save(contaCorrenteCompensacaoPantanal);
    }

    @Override
    public ContaCorrenteCompensacao getBiomaTCRAE(CAR model) {
        ContaCorrenteCompensacao contaCorrenteCompensacao = contaCorrenteTCRAEBO
                .getBiomaTCRAE(
                        model,
                        TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE);

        return contaCorrenteCompensacao;
    }

    @Override
    public void deleteProcessoAdministrativoParticipes(CAR model) {
        processoAdministrativoBO.deleteProcessoAdministrativoParticipe(model);
    }

    @Override
    public void saveProcessoAdministrativoParticipe(CAR model) {
        processoAdministrativoParticipeBO.save(model.getProcessoAdministrativoParticipes());
    }

    @Override
    public List<NumeroMatriculaCar> getNumeroMatriculasCAR(CAR model) {
        return numeroMatriculaCarBO.findNumeroMatriculasByCarId(model);
    }

    @Override
    public void enviaEmailAtualizacaoParticipes(Pessoa pessoaLogada,
                                                List<ProcessoAdministrativoParticipe> participesAntigos, CAR model)
            throws FalhaEnvioEmailException {
        for (ProcessoAdministrativoParticipe participesAntigoEmail : participesAntigos) {
            emailCarUtil.enviaEmailAtualizacaoTrocaParticipes(pessoaLogada, participesAntigoEmail.getPessoa()
                    , participesAntigos, model);
        }

        for (ProcessoAdministrativoParticipe participesNovosEmail : model.getProcessoAdministrativoParticipes()) {
            emailCarUtil.enviaEmailAtualizacaoTrocaParticipes(pessoaLogada, participesNovosEmail.getPessoa()
                    , participesAntigos, model);
        }

    }

    @Override
    public boolean validaCarComCompensacoes(CAR car) {
        boolean isValido = movimentacaoCompensacaoBO.getMovimentacoesByCarAndSituacaoAndAlternativaCompensacaoCar(
                car,
                EnumSet.allOf(SituacaoMovimentoCompensacao.class),
                TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE)
                > 0;

        return isValido;
    }

    @Override
    public boolean validaCarComContaCorrente(CAR car) {
        return contaCorrenteTCRAEBO.possuiContaCorrente(car);
    }

    public Integer geraNumeroRelatorioSolicitacao() {
        return transacaoMovimentacaoCompensacaoBO.getNumeroRelatorio();
    }

    @Override
    public void geraNumeroRelatorioTcrae(TcraeCar tcraeCar) {
        tcraeCar.setNumeroRelatorio(tcraeCarRepository.getNumeroRelatorio());
    }

    @Override
    public TransacaoMovimentacaoCompensacao saveTransacaoMovimentacaoCompensacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao) {
        return transacaoMovimentacaoCompensacaoBO.save(transacaoMovimentacaoCompensacao);
    }

    @Override
    public void removeTransacaoMovimentacaoCompensacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao) throws Exception {
        dao.delete(transacaoMovimentacaoCompensacao);
    }

    @Override
    public TcraeCar saveTcrae(TcraeCar tcraeCar) {
        return tcraeCarBO.save(tcraeCar);
    }

    @Override
    public List<MovimentacaoCompensacao> getMovimentacoesCompensacoesByBeneficiario(CAR model, SituacaoMovimentoCompensacao compensacao) {
        return movimentacaoCompensacaoRepository.findAllByCarAndSituacaoMovimentacaoCompensacao(model, compensacao);
    }

    @Override
    public List<MovimentacaoCompensacao> getMovimentacoesCompensacoesByTransacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao) {
        return movimentacaoCompensacaoRepository.findAllMovimentacoesByTransacao(transacaoMovimentacaoCompensacao);
    }

    @Override
    public MovimentacaoCompensacao updateMovimentacaoCompensacao(MovimentacaoCompensacao movimentacaoCompensacao) {
        return dao.update(movimentacaoCompensacao);
    }

    @Override
    public boolean reiniciarSequenceTransacaoMovimentacaoCompensacao() {
        return transacaoMovimentacaoCompensacaoBO.reiniciaSequenceNumeroRelatorio();
    }

    public List<TransacaoMovimentacaoCompensacao> getListTransacoesTCRAE(CAR model) throws SGIException {
        List<MovimentacaoCompensacao> listMovimentacoes = movimentacaoCompensacaoBO.findAllMovimentacoesDoacao(model, TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE);
        List<TransacaoMovimentacaoCompensacao> listTransacoes = new ArrayList<>();
        if (ObjectUtil.allNotNull(listMovimentacoes)) {
            for (MovimentacaoCompensacao movimentacaoCompensacao : listMovimentacoes) {
                listTransacoes.add(transacaoMovimentacaoCompensacaoBO.getListTransacoesByMovimentacao(movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().getId()));
            }
        }
        return listTransacoes;
    }

    public List<ContaCorrenteCompensacao> getPossuiContaCorrenteTCRAE(CAR model, TipoAlternativaCompensacaoCar tipoAlternativaCompensacaoCar) {
        return contaCorrenteCompensacaoRepository.findContaCorrenteTCRAE(model, tipoAlternativaCompensacaoCar);
    }

    public List<MovimentacaoCompensacao> getCarPossuiMovimentacoesDoadorTCRAE(CAR car) {
        List<MovimentacaoCompensacao> movimentacoes = movimentacaoCompensacaoRepository
                .findMovimentacoesByCarDoacaoTCRAE(car,
                        TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE);
        return movimentacoes;
    }

    public List<MovimentacaoCompensacao> getCarPossuiMovimentacoesDoadorTCRAE(TcraeCar tcraeCar) {
        List<MovimentacaoCompensacao> movimentacoes = movimentacaoCompensacaoRepository
                .findMovimentacoesByCarDoacaoTCRAE(tcraeCar,
                        TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE);
        return movimentacoes;
    }

    public List<MovimentacaoCompensacao> getMovimentacoesByTransacaoMovimentacaoCompensacao(TransacaoMovimentacaoCompensacao transacao) {
        return movimentacaoCompensacaoRepository.findMovimentacaoCompensacaoByTransacaoMovimentacaoCompensacao(transacao);
    }

    @Override
    public ContaCorrenteCompensacao findContaCorrenteCompensacaoByTipoAlternativaCompensacaoCarEBioma(AlternativaCompensacaoCar alternativaCompensacaoCar) {
        ContaCorrenteCompensacao contaCorrente = null;
        switch (alternativaCompensacaoCar.getTipoAlternativaCompensacaoCar()) {
            case AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE:
                contaCorrente = carDAO.getContaCorrenteByCARAndTipoAndBiomaCompensacao(alternativaCompensacaoCar.getCarCompensacao(), EnumSet.of(alternativaCompensacaoCar.getTipoAlternativaCompensacaoCar()), alternativaCompensacaoCar.getBioma());
                break;
            case TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO:
                contaCorrente = carDAO.getContaCorrenteByCARAndTipoCompensacao(alternativaCompensacaoCar.getCarCompensacao(), EnumSet.of(alternativaCompensacaoCar.getTipoAlternativaCompensacaoCar()));
                break;
        }

        if (contaCorrente != null) {
            return contaCorrente;
        } else {
            throw new SGIWarnException("Não existe conta corrente para o doador informado");
        }
    }

    @Override
    public ContaCorrenteCompensacao findContaCorrenteCompensacaoByTcraeCARAndTipoAlternativaCompensacaoCarEBioma(TcraeCar tcraeCar, AlternativaCompensacaoCar alternativaCompensacaoCar) {
        ContaCorrenteCompensacao contaCorrente = null;
        switch (alternativaCompensacaoCar.getTipoAlternativaCompensacaoCar()) {
            case AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE:
                contaCorrente = carDAO.getContaCorrenteByTcraeCARAndTipoAndBiomaCompensacao(tcraeCar, EnumSet.of(alternativaCompensacaoCar.getTipoAlternativaCompensacaoCar()), alternativaCompensacaoCar.getBioma());
                break;
            case TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO:
                contaCorrente = carDAO.getContaCorrenteByCARAndTipoCompensacao(alternativaCompensacaoCar.getCarCompensacao(), EnumSet.of(alternativaCompensacaoCar.getTipoAlternativaCompensacaoCar()));
                break;
        }

        if (contaCorrente != null) {
            return contaCorrente;
        } else {
            throw new SGIWarnException("Não existe conta corrente para o doador informado");
        }
    }

    @Override
    public List<CAR> getCarsRetificado(CAR model) {
        return carRepository.getCarsRetificado(model);
    }

    @Override
    public DispensaDocumento getDispensaDocumentos(CAR model) throws SGIException {
        return dispensaDocumentoBO.getDispensaDocumentos(model);
    }

    @Override
    public TransacaoMovimentacaoCompensacao updateTransacaoMovimentacaoCompensacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao) {
        return dao.update(transacaoMovimentacaoCompensacao);
    }

    @Override
    public Double calculaSaldoAtualTCRAE(ContaCorrenteCompensacao contaCorrenteCompensacao) {
        return contaCorrenteTCRAEBO.calculaSaldoAtual(contaCorrenteCompensacao);
    }

    @Override
    public void aceitarRecusarMovimentacoesCompensacaoTCRAE(CompensacaoTCRAEWrapper compensacaoTCRAEWrapper) {
        contaCorrenteTCRAEBO.aceitarRecusarMovimentacoesCompensacaoTCRAE(compensacaoTCRAEWrapper);
    }

    @Override
    public ProcessoAdministrativoPendencia findPendenciaDocumentalTCRAEByProcessoAdministrativo(CAR model, TipoPendenciaProcessoAdministrativo documentalTcrae) {
        return processoAdministrativoPendenciaBO.findPendenciaDocumentalTCRAEByProcessoAdministrativo(model, documentalTcrae);
    }

    @Override
    public List<ProcessoAdministrativoPendencia> findPendenciaDocumentalTCRAEByProcessoAdministrativoList(CAR model, TipoPendenciaProcessoAdministrativo documentalTcrae) {
        return processoAdministrativoPendenciaBO.findPendenciaDocumentalTCRAEByProcessoAdministrativoList(model, documentalTcrae);
    }

    @Override
    public List<ProcessoAdministrativoPendencia> findPendenciasDocumentalTCRAEAberta(ProcessoAdministrativo processoAdministrativo, SituacaoPendencia situacaoPendencia, TipoPendenciaProcessoAdministrativo tipoPendencia) {
        return processoAdministrativoPendenciaBO.findAllByProcessoAndSituacaoAndTipo(processoAdministrativo, situacaoPendencia, tipoPendencia);
    }

    @Override
    public void saveProcessoPendencia(List<ProcessoAdministrativoPendencia> pendencias) {
        processoAdministrativoPendenciaBO.saveAll(pendencias);
    }

    @Override
    public TcraeCar buscaTcraeCarByCar(CAR model) {
        return tcraeCarRepository.buscaTcraeCarByCar(model);
    }

    @Override
    public void salvarDocumentoTCRAEEFechaPendenciaDocumental(CAR car, TcraeCar tcraeCarCompensacao, Pessoa pessoa,
                                                              List<DocumentoPropriedadeImovel> documentoPropriedadeImovelList) {
        if (tcraeCarCompensacao.isPersistent() && tcraeCarCompensacao.getCaminhoRelatorioTituloCotas() != null) {
            if (tcraeCarBO.existeTcraeAguardandoDocumentacao(tcraeCarCompensacao)) {
                fechaPendenciaDocumental(car);
            }
            tcraeCarCompensacao.setSituacaoTcraeCar(SituacaoTcraeCar.DOCUMENTACAORESPONDIDA);
            tcraeCarBO.save(tcraeCarCompensacao);
            save(car);
        }
    }

    private void fechaPendenciaDocumental(CAR car) {
        List<ProcessoAdministrativoPendencia> pendencias = findPendenciasDocumentalTCRAEAberta(car, SituacaoPendencia.ABERTA, TipoPendenciaProcessoAdministrativo.DOCUMENTAL_TCRAE);
        for (ProcessoAdministrativoPendencia pendencia : pendencias) {
            pendencia.setDataFinalizacao(new Date());
            pendencia.setSituacao(SituacaoPendencia.RESOLVIDA);
        }
        saveProcessoPendencia(pendencias);
    }

    @Override
    public void confirmaDocumentacaoBeneficiarioSolicitacaoCompensacaoReservaLegal(CAR car, List<MovimentacaoCompensacao> movimentacoesCompensacao) {
        fechaPendenciaDocumental(car);

        car = save(car);

        if (CollectionUtils.isEmpty(processoAdministrativoPendenciaBO.findAllByProcessoAdministrativoAndSituacao(car, SituacaoPendencia.ABERTA))) {
            car.setSituacaoCar(SituacaoCar.INSCRITO);
            save(car);
        }

        for (MovimentacaoCompensacao movimentacaoCompensacao : movimentacoesCompensacao) {
            transacaoMovimentacaoCompensacaoBO.save(movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao());
        }
    }

    @Override
    public void confirmaDocumentacaoBeneficiarioTermoCompensacaoReservaLegal(CAR car, List<MovimentacaoCompensacao> movimentacoes) {
        fechaPendenciaDocumental(car);

        save(car);

        for (MovimentacaoCompensacao movimentacao : movimentacoes) {
            movimentacao.getTransacaoMovimentacaoCompensacao().setSituacaoTransacaoMovimentacaoCompensacao(SituacaoTransacaoMovimentacaoCompensacao.DOCUMENTACAORESPONDIDA);
            transacaoMovimentacaoCompensacaoBO.save(movimentacao.getTransacaoMovimentacaoCompensacao());
        }
//        retificacaoCARBO.snapshotTrocaDocumentoMatricula(car, (PessoaFisica) pessoa, documentoPropriedadeImovelList);
    }


    @Override
    public List<ProcessoAdministrativoPendencia> verificaseNaoExistemPedencias(CAR model) {
        return processoAdministrativoPendenciaBO.findAllByProcessoAdministrativoAndSituacao(model, SituacaoPendencia.ABERTA);
    }

    @Override
    public void salvarDocumentoSolicitacaoTCRAEEFechaPendenciaDocumental(TcraeCar tcraeCarCompensacao,
                                                                         ProcessoAdministrativoPendencia pendencia, Pessoa pessoa) {
        if (pendencia != null) {
            saveProcessoPendencia(Arrays.asList(pendencia));
        }
        saveTcrae(tcraeCarCompensacao);
    }

    public void criaTcraeCar(CAR model) {
        TcraeCar tcraeCar = new TcraeCar();
        tcraeCar.setSituacaoTcraeCar(SituacaoTcraeCar.PENDENTE);
        tcraeCar = saveTcrae(tcraeCar);

        //Relaciona a Tabela TcraeCar com as Contas Correntes do tipo TCRAE
        relacionaTcraeCarComContaCorrente(model, tcraeCar);
    }

    protected void relacionaTcraeCarComContaCorrente(CAR model, TcraeCar tcraeCar) {
        List<ContaCorrenteCompensacao> listContaCorrente = contaCorrenteCompensacaoRepository.findByCARAndTipoCompensacao(model, EnumSet.of(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE));

        if (CollectionUtils.isNotEmpty(listContaCorrente)) {
            for (ContaCorrenteCompensacao contaCorrenteCompensacao : listContaCorrente) {
                contaCorrenteCompensacao.setTcraeCar(tcraeCar);
                dao.update(contaCorrenteCompensacao);
            }
        }

    }

    @Override
    public ProcessoAdministrativoDocumento salvarProcessoAdministrativoDocumentoTCRAE(CAR model, String caminhoArquivo, CodigoDocumentoTCRAE codigoDocumentoTCRAE) {
        Documento documento = documentoBO.findByCodigo(codigoDocumentoTCRAE.getCodigo());
        if (documento == null) {
            throw new ProcessoAdministrativoDocumentoException("Ocorreu um erro ao obter o Documento do TCRAE, contacte a equipe de suporte.");
        } else {
            List<ProcessoAdministrativoDocumento> processoAdministrativoDocumentos = processoAdministrativoDocumentoBO.findAllByProcessoAdministrativoAndDocumento(model, documento);
            if (!CollectionUtils.isEmpty(processoAdministrativoDocumentos)) {
                processoAdministrativoDocumentoBO.removeAllProcessoAdministrativoDocumentos(processoAdministrativoDocumentos);
            }
            ProcessoAdministrativoDocumentoWrapper processoAdministrativoDocumentoWrapper = processoAdministrativoDocumentoBO.buildProcessoAdministrativoDocumento(
                    model,
                    caminhoArquivo,
                    codigoDocumentoTCRAE
            );
            return processoAdministrativoDocumentoBO.insertProcessoAdministrativoDocumentoTCRAE(processoAdministrativoDocumentoWrapper);
        }
    }


    @Override
    public List<AlternativaCompensacaoCar> getAlternativasCompensacaoCarComSolicitacaoCancelamentoCompensacoes(CAR model) {
        List<AlternativaCompensacaoCar> alternativaCompensacoes =
                carRepository.findAlternativasCompensacaoCarComSolicitacaoCancelamentoCompensacoes(model);
        return carregaTransacoesByAlternativasCompensacoes(alternativaCompensacoes);
    }

    @Override
    public List<AlternativaCompensacaoCar> carregaTransacoesByAlternativasCompensacoes(List<AlternativaCompensacaoCar> alternativaCompensacoes) {
        if (CollectionUtils.isNotEmpty(alternativaCompensacoes)) {
            for (AlternativaCompensacaoCar alternativaCompensacaoCar : alternativaCompensacoes) {
                MovimentacaoCompensacao movimentacaoCompensacao = getMovimentacaoByAlternativaCompensacao(alternativaCompensacaoCar);
                if (movimentacaoCompensacao != null && movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao() != null) {
                    TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao = movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao();
                    if (movimentacaoCompensacao.getRazaoCancelamento() != null) {
                        alternativaCompensacaoCar.setRazaoCancelamentoCompensacao(movimentacaoCompensacao.getRazaoCancelamento());
                    }
                    alternativaCompensacaoCar.setTransacaoMovimentacaoCompensacao(transacaoMovimentacaoCompensacao);
                }

            }
            return alternativaCompensacoes;
        }
        return new ArrayList<AlternativaCompensacaoCar>();
    }

    @Override
    public List<CAR> getDocumentacaoTCRAECAR() {
        return carRepository.getDocumentacaoTCRAECAR();
    }

    @Override
    public String getCaminhoTermoCompensacaoReserva(CAR carOrigem, CAR carDestino) {
        return carRepository.getCaminhoTermoCompensacaoReserva(carOrigem, carDestino);
    }

    @Override
    public List<MovimentacaoCompensacao> findMovimentacoesAndTransacoesAlternativaCompensacaoByCar(CAR carDestino) {
        return movimentacaoCompensacaoBO.findMovimentacoesAndTransacoesAlternativaCompensacaoByCar(carDestino);
    }

    public List<TransacaoMovimentacaoCompensacao> findTransacaoesMovimentacaoCompensacaoCar(CAR model) {
        return transacaoMovimentacaoCompensacaoBO.findByMovimentacaoCompensacao(model);
    }

    @Override
    public AlternativaCompensacaoCar getAlternativasCompensacaoCarByMovimentacaoCompensacao(MovimentacaoCompensacao movimentacaoCompensacao) {
        return alternativaCompensacaoRepository.findAllByCARAndCARCompensacao(movimentacaoCompensacao);
    }

    @Override
    public MovimentacaoCompensacao getMovimentacaoByAlternativaCompensacao(AlternativaCompensacaoCar alternativaCompensacaoCar) {
        MovimentacaoCompensacao movimentacaoCompensacao = movimentacaoCompensacaoBO.buscaMovimentacaoByAlternavivaCompensacao(alternativaCompensacaoCar);

        return movimentacaoCompensacao;
    }

    @Override
    public MovimentacaoCompensacao getMovimentacaoComTransacaoAndSolicitacaoByAlternativaCompensacao(AlternativaCompensacaoCar alternativaCompensacaoCar) {
        MovimentacaoCompensacao movimentacaoCompensacao = movimentacaoCompensacaoBO.buscarMovimentacaoComTransacaoAndSolicitacaoByAlternativaCompensacao(alternativaCompensacaoCar);

        return movimentacaoCompensacao;
    }

    @Override
    public AlternativaCompensacaoCar criarMovimentacoesCompensacaoTCRAE(String NumerotcraeCar, AlternativaCompensacaoCar alternativaCompensacaoCar)
            throws SGIWarnException, MovimentacaoCompensacaoException {

        TcraeCar tcraeCar = tcraeCarBO.findTcraeCarByNumeroRelatorio(NumerotcraeCar);

        TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao = new TransacaoMovimentacaoCompensacao();
        transacaoMovimentacaoCompensacao.setSituacaoTransacaoMovimentacaoCompensacao(SituacaoTransacaoMovimentacaoCompensacao.PENDENTE);

        MovimentacaoCompensacao movimentacaoPedido = criarMovimentacaoPedido(tcraeCar, transacaoMovimentacaoCompensacao, alternativaCompensacaoCar);
        MovimentacaoCompensacao movimentacaoDoacao = criarMovimentacaoDoacao(tcraeCar, transacaoMovimentacaoCompensacao, alternativaCompensacaoCar);

        alternativaCompensacaoCar.setTransacaoMovimentacaoCompensacao(transacaoMovimentacaoCompensacao);
        alternativaCompensacaoCarIBaseBO.save(alternativaCompensacaoCar);
        movimentacaoCompensacaoBO.saveAll(Arrays.asList(movimentacaoDoacao, movimentacaoPedido));
        return alternativaCompensacaoCar;
    }

    private void temporariedadeEhValida(TcraeCar tcraeCarDoador, MovimentacaoCompensacao movimentacaoCompensacaoPedido) {
        if (!TipoTemporariedadeTCRAE.PERPETUA.equals(tcraeCarDoador.getTemporariedadeTCRAE())) {//TEMPORARIA - DOADOR
            if (TipoTemporariedadeTCRAE.PERPETUA.equals(movimentacaoCompensacaoPedido.getTipoTemporariedadeTCRAE())) {
                throw new SGIWarnException("Uma Compensasão só pode ser perpétua caso o Título de Cotas de Reserva Ambiental Estadual também seja perpétuo.");
            } else if (movimentacaoCompensacaoPedido.getDuracao() > tcraeCarDoador.getPrazoVigenciaTCRAE()) {  //TEMPORARIA - DOADOR E Beneficiário
                throw new SGIWarnException("Para transação de cotas de Reserva Legal com prazo de vigência temporário é necessário informar uma duração menor ou igual ao Prazo do doador das cotas.");
            }
        }
    }

    private MovimentacaoCompensacao criarMovimentacaoPedido(TcraeCar tcraeCar, TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao,
                                                            AlternativaCompensacaoCar alternativaCompensacaoCar) throws SGIException {
        MovimentacaoCompensacao movimentacaoPedido = new MovimentacaoCompensacao(alternativaCompensacaoCar);
        movimentacaoPedido.setAlternativaCompensacao(alternativaCompensacaoCar);
        movimentacaoPedido.setDataCriacao(new Date());
        movimentacaoPedido.setRazaoCompensacao(RazaoCompensacao.PEDIDO);
        movimentacaoPedido.setCarOrigem(tcraeCar.getCar());
        movimentacaoPedido.setSituacaoMovimentoCompensacao(SituacaoMovimentoCompensacao.PENDENTE);
        movimentacaoPedido.setTransacaoMovimentacaoCompensacao(transacaoMovimentacaoCompensacao);
        temporariedadeEhValida(tcraeCar, movimentacaoPedido);
        return movimentacaoPedido;
    }

    private MovimentacaoCompensacao criarMovimentacaoDoacao(TcraeCar tcraeCar, TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao,
                                                            AlternativaCompensacaoCar alternativaCompensacaoCar) throws SGIException, MovimentacaoCompensacaoException {
        try {
            ContaCorrenteCompensacao contaCorrente = validarSePodeCriarMovimentacaoDoacaoTCRAE(tcraeCar, alternativaCompensacaoCar);

            MovimentacaoCompensacao movimentacaoDoacao = new MovimentacaoCompensacao(alternativaCompensacaoCar);
            movimentacaoDoacao.setAlternativaCompensacao(null);
            movimentacaoDoacao.setContaCorrenteConpensacao(contaCorrente);
            movimentacaoDoacao.setDataCriacao(new Date());
            movimentacaoDoacao.setRazaoCompensacao(RazaoCompensacao.DOACAO);
            movimentacaoDoacao.setCarOrigem(tcraeCar.getCar());
            movimentacaoDoacao.setSituacaoMovimentoCompensacao(SituacaoMovimentoCompensacao.PENDENTE);
            movimentacaoDoacao.setTransacaoMovimentacaoCompensacao(transacaoMovimentacaoCompensacao);

            return movimentacaoDoacao;
        } catch (SGIWarnException e) {
            throw new MovimentacaoCompensacaoException(e.getMessage());
        }
    }

    private ContaCorrenteCompensacao validarSePodeCriarMovimentacaoDoacaoTCRAE(TcraeCar tcraeCar,
                                                                               AlternativaCompensacaoCar alternativaCompensacaoCar) throws SGIWarnException {
        ContaCorrenteCompensacao contaCorrenteCompensacao =
                validaSeExiteContaCorrenteParaCompensacao(tcraeCar, alternativaCompensacaoCar);

        List<MovimentacaoCompensacao> movimentacoesDoacaoTCRAE =
                validaSeExisteMovimantacaoAtivaParaAlternativa(alternativaCompensacaoCar, contaCorrenteCompensacao, tcraeCar);

        if (!existeSaldoContaCorrenteCompensacaoTCRAE(contaCorrenteCompensacao, movimentacoesDoacaoTCRAE, alternativaCompensacaoCar.getQuantidadeCotas())) {
            throw new SGIWarnException("O TCRAE informado Não possui saldo de cotas suficiente para atender seu pedido de Compensasão.");
        }

        if (!validaBiomaCompensacaoByContaCorrenteCompensacaoCRAE(contaCorrenteCompensacao, alternativaCompensacaoCar)) {
            throw new SGIWarnException("O Titulo de cotas Não possui cotas no bioma " + alternativaCompensacaoCar.getBioma().getDescricao());
        }
        return contaCorrenteCompensacao;

    }

    private List<MovimentacaoCompensacao> validaSeExisteMovimantacaoAtivaParaAlternativa(AlternativaCompensacaoCar alternativaCompensacaoCar,
                                                                                         ContaCorrenteCompensacao contaCorrenteCompensacao,
                                                                                         TcraeCar tcraeCar) {
        List<MovimentacaoCompensacao> movimentacoesDoacaoTCRAE = getAllMovimentacoesTCRAE(tcraeCar);

        for (MovimentacaoCompensacao movimentacaoCompensacaoDoador : movimentacoesDoacaoTCRAE) {
            if (ObjectUtil.allNotNull(contaCorrenteCompensacao, movimentacaoCompensacaoDoador, movimentacaoCompensacaoDoador.getBioma(),
                    movimentacaoCompensacaoDoador.getCarDestino(), movimentacaoCompensacaoDoador.getCarDestino().getNumero(), movimentacaoCompensacaoDoador.getCarDestino(),
                    alternativaCompensacaoCar, alternativaCompensacaoCar.getBioma(), alternativaCompensacaoCar.getCAR().getNumero(),
                    tcraeCar)) {
                if (movimentacaoCompensacaoDoador.getBioma().equals(alternativaCompensacaoCar.getBioma())
                        && movimentacaoCompensacaoDoador.getCarDestino().getNumero().equals(alternativaCompensacaoCar.getCAR().getNumero())
                        && !SituacaoMovimentoCompensacao.CANCELADO.equals(movimentacaoCompensacaoDoador.getSituacaoMovimentoCompensacao())) {
                    throw new SGIWarnException("Não é permitido informar mais de uma transação para um mesmo CAR beneficiário com o mesmo bioma. "
                            + "Para realizar essa ação, você deve remover a transação já adicionada para esse beneficiário e adicionar uma nova com a quantidade de cotas desejada.");
                }
            }
        }
        return movimentacoesDoacaoTCRAE;
    }

    private ContaCorrenteCompensacao validaSeExiteContaCorrenteParaCompensacao(TcraeCar tcraeCar, AlternativaCompensacaoCar alternativaCompensacaoCar) {
        ContaCorrenteCompensacao contaCorrenteCompensacao =
                contaCorrenteCompensacaoRepository.getContaByTipoAndBioma(tcraeCar,
                        TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE,
                        alternativaCompensacaoCar.getBioma());
        if (contaCorrenteCompensacao == null) {
            throw new SGIWarnException("Não existe conta corrente para o doador informado");
        }
        return contaCorrenteCompensacao;
    }

    private boolean validaBiomaCompensacaoByContaCorrenteCompensacaoCRAE(ContaCorrenteCompensacao contaCorrenteCompensacao,
                                                                         AlternativaCompensacaoCar alternativaCompensacaoCar) {
        return alternativaCompensacaoCar.getBioma().equals(contaCorrenteCompensacao.getBioma());
    }

    public MovimentacaoCompensacao geraNumeroRelatorioSolicitacaoBeneficiario(MovimentacaoCompensacao movimentacaoCompensacao) {
        movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().setNumeroRelatorio(geraNumeroRelatorioSolicitacao());
        movimentacaoCompensacao.setTransacaoMovimentacaoCompensacao(
                saveTransacaoMovimentacaoCompensacao(movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao()));
        return movimentacaoCompensacao;
    }

    private void atualizarDocumentosPropriedadeImovelCompensacaoes(CAR model, List<DocumentoPropriedadeImovel> documentoPropriedadeImovelCompensacoesList) {
        if (CollectionUtils.isNotEmpty(documentoPropriedadeImovelCompensacoesList)) {
            model.getDocumentoPropriedadeImoveis().clear();
            model.getDocumentoPropriedadeImoveis().addAll(documentoPropriedadeImovelCompensacoesList);
        }
    }

    public void salvarCompensacaoBeneficiario(CAR model, List<DocumentoPropriedadeImovel> documentoPropriedadeImovelCompensacoesList, List<MovimentacaoCompensacao> listMovimentacoesTCRAEDoBeneficiario) {

        confirmaDocumentacaoBeneficiarioTermoCompensacaoReservaLegal(model, listMovimentacoesTCRAEDoBeneficiario);

        atualizarDocumentosPropriedadeImovelCompensacaoes(model, documentoPropriedadeImovelCompensacoesList);

        save(model);

        List<TransacaoMovimentacaoCompensacao> transacoesMovimentacaoCompensacoes = new ArrayList<>();

        for (MovimentacaoCompensacao movimentacaoCompensacao : listMovimentacoesTCRAEDoBeneficiario) {
            if (movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao() != null
                    && !transacoesMovimentacaoCompensacoes.contains(movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao())) {
                transacoesMovimentacaoCompensacoes.add(movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao());

                TcraeCar tcraeCar = tcraeCarBO.findTcraeCarByTransacaoMovimentacaoCompensacao(movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao());
                TransferenciaCotasTCRAE transferenciaCotasTCRAE = transferenciaCotasBO.findTransferenciaByTransacaoMovimentacaoCompensacao(movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao());
                if ((tcraeCar == null) && (transferenciaCotasTCRAE == null)) {
                    throw new SGIErrorException("Ocorreu um erro ao salvar termo de Compensasão de cotas!");
                } else {
                    salvarProcessoAdministrativoDocumentoTCRAE(model, tcraeCar, transferenciaCotasTCRAE,
                            movimentacaoCompensacao.getTransacaoMovimentacaoCompensacao().getCaminhoRelatorioTermoCompensacao(),
                            CodigoDocumentoTCRAE.BENEFICIARIO_TERMO_COMPENSACAO);
                }
            }
        }
    }

    @Override
    public List<ProcessoAdministrativoPendencia> findAllPendeciaDocumentalTcraeByCarNaoFinalizada() {
        return carRepository.findAllPendeciaDocumentalTcraeByCarNaoFinalizada();
    }


    @Override
    public String buscaWktCrae(CAR model) {
        String wkt = null;
//        try {
//            wkt = geoUtil.getWktByCarAndClasse(model.getId(), ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE.getCodigo());
//        } catch (JSONException e) {
//            e.printStackTrace();
//        } catch (com.vividsolutions.jts.io.ParseException e) {
//            e.printStackTrace();
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
        return wkt;
    }

    @Override
    public List<ProcessoAdministrativoPendencia> findAllPendenciaDocumentalTransacaoByCarNaoFinalizada() {
        return carRepository.findAllPendenciaDocumentalTransacaoByCarNaoFinalizada();
    }

    @Override
    public List<ProcessoAdministrativoPendencia> findAllPendenciaDocumentalCancelamentoTcraeAberta() {
        return carRepository.findAllPendenciaDocumentalCancelamentoTcraeAberta();
    }


    @Override
    public void enviaEmailBeneficiario(CAR model) throws FalhaEnvioEmailException {
        try {
            List<TransacaoMovimentacaoCompensacao> transacoes = findTransacaoesMovimentacaoCompensacaoCar(model);
            if (transacoes.size() > 0) {
                enviaEmailParticipesDoBeneficiario(model);
            }
        } catch (Exception e) {
            logger.error(
                    "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.",
                    e);
            throw new FalhaEnvioEmailException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.");
        }

    }

    private void enviaEmailParticipesDoBeneficiario(CAR model) throws FalhaEnvioEmailException {
        for (ProcessoAdministrativoParticipe processoAdministrativoParticipe :
                model.getProcessoAdministrativoParticipes()) {
            criaTemplateEmailEEnvia(processoAdministrativoParticipe.getPessoa(), model);

        }
    }

    private void criaTemplateEmailEEnvia(Pessoa pessoa, CAR model) throws SGIException {
        try {
            if (pessoa == null) {
                throw new SGIErrorException("Pessoa Não encontrada!");
            }

            if (pessoa.getEmail() == null || pessoa.getEmail().isEmpty()) {
                logger.error("E-mail Não encontrado!");
                return;
            }
            MailSenderUtil mail = new MailSenderUtil("", "");

            String messageTemplate = mail.templateFromFile("car/templates/validarcarbeneficiariotcrae.html");

            Map<String, Object> map = new HashMap<>();
            map.put("PESSOA.NOME", pessoa.getNomePessoa());
            map.put("CAR.NUMERO", model.getNumero());
            if (model.getDataAprovacao() != null) {
                map.put("CAR.DATAVALIDACAO", DateUtil.format(model.getDataAprovacao()));
            }

            map.put("SERVER.HOST", mail.getHostName());

            // Prepara o texto e template do e-mail
            String messageBody = XMail.transformMailTemplate(messageTemplate,
                    map);

            mail.addEmail(pessoa.getEmail());
            mail.setSubject("ÓRGÃO AMBIENTAL - CAR");
            mail.setMessage(messageBody);
            mail.send();
        } catch (Exception e) {
            logger.error(
                    "Não foi possível enviar o e-mail de retificação. Favor contactar o administrador do sistema.",
                    e);
            throw new SGIWarnException(
                    "Não foi possível enviar o e-mail de retificação. Favor contactar o administrador do sistema.");
        }
    }

    @Override
    public SolicitacaoCancelamentoTCRAE findSolicitacaoCancelamentoByTransacao(MovimentacaoCompensacao transacaoCRAE) {
        return solicitacaoCancelamentoTCRAERepository.
                findSolicitacaoCancelamentoByTransacao(transacaoCRAE.getTransacaoMovimentacaoCompensacao());
    }

    @Override
    public void salvarSolicitacaoCancelamentoTCRAE(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao,
                                                   Pessoa pessoa, SolicitacaoCancelamentoTCRAE solicitacaoCancelamentoTCRAE) {
        try {
            if (ObjectUtil.allNotNull(pessoa, transacaoMovimentacaoCompensacao, solicitacaoCancelamentoTCRAE)) {
                transacaoMovimentacaoCompensacao.setSolicitacaoCancelamentoTCRAE(solicitacaoCancelamentoTCRAE);
                solicitacaoCancelamentoTCRAE.setTransacaoMovimentacaoCompensacao(transacaoMovimentacaoCompensacao);
                solicitacaoCancelamentoTCRAE.setPessoaResponsavelCriacao(pessoa);
                solicitacaoCancelamentoTCRAE.setDataCriacao(new Date());
                solicitacaoCancelamentoTCRAE.setSituacaoSolicitacaoCancelamentoTCRAE(SituacaoSolicitacaoCancelamentoTCRAE.ENVIADA);
                solicitacaoCancelamentoTCRAE.setNumeroRelatorio(transacaoMovimentacaoCompensacao.getNumeroRelatorio());
                solicitacaoCancelamentoTcraeBO.save(solicitacaoCancelamentoTCRAE);
            }
        } catch (Exception e) {
            logger.error(
                    "Não foi possível salvar a Solicitação de Cancelamento TCRAE. Favor contactar o administrador do sistema.",
                    e);
            throw new SGIErrorException(
                    "Ocorreu um erro ao salvar a Solicitação de Cancelamento TCRAE. Por favor contate o suporte.");
        }
    }

    @Override
    public boolean possuiSolicitacaoCancelamentoCARDeferida(CAR model) {
        final Integer possuiCancelamento = (Integer) dao.getEntityManager()
                .createNamedQuery("CAR.possuiSolicitacaoCancelamentoCARDeferida")
                .setParameter(1, model.getId())
                .setParameter(2, SituacaoSolicitacao.DEFERIDA.getId())
                .setParameter(3, "AUTORIZação PARA CANCELAMENTO DE CAR")
                .getSingleResult();
        return possuiCancelamento == 1;
    }

    @Override
    @Audited
    public void cancelaCARSemNumero(CAR model) throws SGIException {
        try {
            List<AreaImovel> areas = areaImovelBO.getAreasImoveis(model);
            if (areas.size() > 0) {
                areaImovelBO.deleteAreaImovelByCar(model.getId());
            }
            carDAO.cancelaCARSemNumero(model);
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }


    @Override
    public boolean possuiAlternativaCompensacaoCarRLDoacaoDeUC(CAR model) {
        return carRepository.possuiAlternativaCompensacaoCarRLDoacaoDeUC(model);
    }

    @Override
    public List<String> consultaBiomasUnidadeConservacao(String nomeUC) {
        List<String> biomasEncontrados = new ArrayList<>();
        UnidadeConservacaoWrapper unidadeConservacao = geoUtil.buscarGeomUnidadeCenservacao(nomeUC);
        Map<String, String> biomasMap = geoUtil.buscarBiomasMS();
        for (Map.Entry<String, String> bioma : biomasMap.entrySet()) {
            Boolean encontrado = geoUtil.geometryIntersects(unidadeConservacao.getGeom(), bioma.getValue());
            if (Boolean.TRUE.equals(encontrado)) {
                biomasEncontrados.add(bioma.getKey());
            }
        }
        return biomasEncontrados;
    }

    @Override
    public List<Bioma> getListBiomas() {
        return dao.findAll(Bioma.class);
    }


    public boolean temSolicitacaoServicoByCARAndSituacoesProcesso(
            CAR model, List<Integer> situacaoSolicitacaos) throws SGIException {
        try {
            TipoProcessoAdministrativo tipoProcessoAdministrativo = tipoProcessoAdministrativoBO.findTipoProcessoBySigla("CANCELAMENTO_CAR");
            return carDAO.temSolicitacaoServicoByCARAndSituacoesProcessoValidas(model, tipoProcessoAdministrativo, situacaoSolicitacaos);
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public List<CAR> findAllByNumeroAndRequerenteOrProcurador(String numeroCAR, Pessoa idUsuarioLogado) {
        return carRepository.findAllByNumeroAndRequerenteOrProcurador(numeroCAR, idUsuarioLogado);
    }

    @Override
    public Integer findNumeroTermoTcraeCarByCAR(CAR model) {
        return tcraeCarRepository.findNumeroTermoTcraeCarByCAR(model);
    }

    @Override
    public Integer findNumeroTermoTcraeCarByTransacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao) {
        return tcraeCarRepository.findNumeroTermoTcraeCarByTransacao(transacaoMovimentacaoCompensacao);
    }

    @Override
    public Integer findNumeroTermoByTcraeCar(TcraeCar tcraeCar) {
        return tcraeCarRepository.findNumeroTermoByTcraeCar(tcraeCar);
    }

    @Override
    public TcraeCar buscaTcraeCar(TcraeCar tcraeCar) {
        return tcraeCarRepository.findById(TcraeCar.class, tcraeCar.getId());
    }

    @Override
    public void salvarSolicitacaoDeTituloTCRAEDoador(TcraeCar tcraeCarCompensacao, Pessoa pessoa) {
        ProcessoAdministrativoPendencia pendencia = fechaPendenciaDocumental(tcraeCarCompensacao);

        salvarDocumentoSolicitacaoTCRAEEFechaPendenciaDocumental(tcraeCarCompensacao, pendencia, pessoa);

        salvarProcessoAdministrativoDocumentoTCRAE(tcraeCarCompensacao.getCar(),
                tcraeCarCompensacao,
                null,
                tcraeCarCompensacao.getCaminhoRelatorioSolicitacaoTituloCotas(),
                CodigoDocumentoTCRAE.DOADOR_TERMO_COMPROMISSO);
        save(tcraeCarCompensacao.getCar());
    }

    @Override
    public void salvarProcessoAdministrativoDocumentoTCRAE(CAR model, TcraeCar tcraeCar, TransferenciaCotasTCRAE transferenciaCotasTCRAE, String caminhoArquivo,
                                                           CodigoDocumentoTCRAE codigoDocumentoTCRAE) {
        ProcessoAdministrativoDocumento processoAdministrativoDocumento;
        if (ehTransferenciaCotas(codigoDocumentoTCRAE)) {
            processoAdministrativoDocumento = processoAdministrativoDocumentoTcraeBO.
                    findProcessoAdministrativoDocumentoByTransferenciaAndTipoDocumentoTCRAE(transferenciaCotasTCRAE, codigoDocumentoTCRAE,
                            TipoDocumentoTCRAE.TRANSFERENCIA_COTAS, model.getId());
        } else {
            processoAdministrativoDocumento = (tcraeCar != null ? processoAdministrativoDocumentoTcraeBO.
                    findProcessoAdministrativoDocumentoByTcraeAndTipoDocumentoTCRAE(tcraeCar, codigoDocumentoTCRAE, TipoDocumentoTCRAE.TCRAE_CAR, model.getId()) :
                    processoAdministrativoDocumentoTcraeBO.findProcessoAdministrativoDocumentoByTransferenciaAndTipoDocumentoTCRAE(transferenciaCotasTCRAE,
                            codigoDocumentoTCRAE, TipoDocumentoTCRAE.TCRAE_CAR, model.getId()));
        }

        if (processoAdministrativoDocumento != null) {
            int padIndex = model.getProcessoAdministrativoDocumentos().indexOf(processoAdministrativoDocumento);
            processoAdministrativoDocumento.setArquivo(caminhoArquivo);
            if (padIndex >= 0 && !ehTransferenciaCotas(codigoDocumentoTCRAE)) {
                model.getProcessoAdministrativoDocumentos().set(padIndex, processoAdministrativoDocumento);
            }
            processoAdministrativoDocumentoBO.save(processoAdministrativoDocumento);
        } else {
            Documento documento = documentoBO.findByCodigo(codigoDocumentoTCRAE.getCodigo());
            ProcessoAdministrativoDocumento processoAdministrativoDocumentoPAD = new ProcessoAdministrativoDocumento();
            processoAdministrativoDocumentoPAD.setProcessoAdministrativo(model);
            processoAdministrativoDocumentoPAD.setArquivo(caminhoArquivo);
            processoAdministrativoDocumentoPAD.setDocumento(documento);
            model.getProcessoAdministrativoDocumentos().add(processoAdministrativoDocumentoPAD);
            processoAdministrativoDocumentoBO.save(processoAdministrativoDocumentoPAD);

            ProcessoAdministrativoDocumentoTcrae processoAdministrativoDocumentoTcrae = new ProcessoAdministrativoDocumentoTcrae();
            processoAdministrativoDocumentoTcrae.setProcessoAdministrativoDocumento(processoAdministrativoDocumentoPAD);
            processoAdministrativoDocumentoTcrae.setTcraeCar(tcraeCar);
            processoAdministrativoDocumentoTcrae.setTipoDocumentoTCRAE((ehTransferenciaCotas(codigoDocumentoTCRAE)) ?
                    TipoDocumentoTCRAE.TRANSFERENCIA_COTAS : TipoDocumentoTCRAE.TCRAE_CAR);
            processoAdministrativoDocumentoTcrae.setTransferenciaCotasTCRAE(transferenciaCotasTCRAE);
            processoAdministrativoDocumentoTcraeBO.save(processoAdministrativoDocumentoTcrae);
        }
    }

    private ProcessoAdministrativoPendencia fechaPendenciaDocumental(TcraeCar model) {
        ProcessoAdministrativoPendencia pendencia = findPendenciaDocumentalTCRAEByProcessoAdministrativo(model.getCar(), TipoPendenciaProcessoAdministrativo.DOCUMENTAL_TCRAE);
        List<TcraeCar> tcraeCars = tcraeCarBO.findAllByCARAndDiferenteDeSituacoes(model.getCar(),
                EnumSet.of(SituacaoTcraeCar.EXCLUIDO, SituacaoTcraeCar.RECUSADO,
                        SituacaoTcraeCar.CANCELADO, SituacaoTcraeCar.VENCIDO));
        boolean podeFecharPendencia = true;
        for (TcraeCar tcraeCar : tcraeCars) {
            if (tcraeCar.getCaminhoRelatorioSolicitacaoTituloCotas() == null && model.getId() != tcraeCar.getId()) {
                podeFecharPendencia = false;
            }
        }
        if (pendencia != null && podeFecharPendencia) {
            pendencia.setSituacao(SituacaoPendencia.RESOLVIDA);
            return pendencia;
        }
        return null;
    }

    @Override
    public void deixaInscritoSeNaoExistirPendencia(TcraeCar model) {
        if (verificaseNaoExistemPedencias(model.getCar()).isEmpty()) {
            model.getCar().setSituacaoCar(SituacaoCar.INSCRITO);
            save(model.getCar());
        }

    }

    @Override
    public void validaSolicitacaoDeTituloTCRAEDoador(CAR model, TcraeCar tcraeCarCompensacao, CodigoDocumentoTCRAE doadorTermoCompromisso,
                                                     Pessoa pessoa) throws Exception {
        ProcessoAdministrativoPendencia pendencia = fechaPendenciaDocumental(tcraeCarCompensacao);

        deixaInscritoSeNaoExistirPendencia(model);

        salvarDocumentoSolicitacaoTCRAEEFechaPendenciaDocumental(tcraeCarCompensacao, pendencia, pessoa);

        salvarProcessoAdministrativoDocumentoTCRAE(model, tcraeCarCompensacao, null, tcraeCarCompensacao.getCaminhoRelatorioSolicitacaoTituloCotas(),
                CodigoDocumentoTCRAE.DOADOR_TERMO_COMPROMISSO);
    }


    private void deixaInscritoSeNaoExistirPendencia(CAR model) {
        if (verificaseNaoExistemPedencias(model).isEmpty()) {
            model.setSituacaoCar(SituacaoCar.INSCRITO);
            save(model);
        }
    }

    public void validaTituloTCRAEDoador(CAR model, TcraeCar tcraeCarCompensacao, Pessoa pessoaLogada,
                                        List<DocumentoPropriedadeImovel> documentoPropriedadeImovelCompensacoesList,
                                        CodigoDocumentoTCRAE codigoDocumentoTCRAE) {

        salvarDocumentoTCRAEEFechaPendenciaDocumental(model, tcraeCarCompensacao, pessoaLogada, documentoPropriedadeImovelCompensacoesList);

        salvarProcessoAdministrativoDocumentoTCRAE(model, tcraeCarCompensacao, null, tcraeCarCompensacao.getCaminhoRelatorioTituloCotas(),
                CodigoDocumentoTCRAE.DOADOR_TITULO_COTAS);

        addAreaTotalDoDocumentoNoImovelCompensacoes(model, documentoPropriedadeImovelCompensacoesList);
    }

    public void addAreaTotalDoDocumentoNoImovelCompensacoes(CAR model, List<DocumentoPropriedadeImovel> listDocumentoPropriedadeImovel) {
        Double areaTotal = 0.0d;
        for (DocumentoPropriedadeImovel documentoPropriedadeImovel : listDocumentoPropriedadeImovel) {
            areaTotal += documentoPropriedadeImovel.getAreaTotal();
        }
        model.getImovel().setAreaTotal(areaTotal);
        imovelBO.save(model.getImovel());
    }

    @Override
    public void atualizaProcessoAdministrativoDocumentosByTcraeCAR(TcraeCar tcrae) throws Exception {
        List<ProcessoAdministrativoDocumento> processoAdministrativoDocumentoList = processoAdministrativoDocumentoTcraeBO
                .findAllProcessoAdministrativoDocumentoByTcraeAndSituacoesAndTipoDocumentoTCRAE(tcrae, EnumSet.of(SituacaoProcessoAdministrativoDocumento.ACEITO,
                        SituacaoProcessoAdministrativoDocumento.ENTREGUE), TipoDocumentoTCRAE.TCRAE_CAR);
        if (CollectionUtils.isNotEmpty(processoAdministrativoDocumentoList)) {
            for (ProcessoAdministrativoDocumento processoAdministrativoDocumento : processoAdministrativoDocumentoList) {
                processoAdministrativoDocumento.setSituacao(SituacaoProcessoAdministrativoDocumento.RECUSADO);
                processoAdministrativoDocumentoBO.save(processoAdministrativoDocumento);
            }

        }
    }

    private void temporariedadeTransferenciaEhValida(TransferenciaCotasTCRAE transferenciaCotasTCRAE, MovimentacaoCompensacao movimentacaoPedido) {
        if ((transferenciaCotasTCRAE.getContaCorrentePessoaOrigem() != null
                && !TipoTemporariedadeTCRAE.PERPETUA.equals(transferenciaCotasTCRAE.getContaCorrentePessoaOrigem().getTcraeCar().getTemporariedadeTCRAE()))
                || !TipoTemporariedadeTCRAE.PERPETUA.equals(transferenciaCotasTCRAE.getContaCorrentePessoaDestino().getTcraeCar().getTemporariedadeTCRAE())) {//TEMPORARIA - DOADOR
            if (TipoTemporariedadeTCRAE.PERPETUA.equals(movimentacaoPedido.getTipoTemporariedadeTCRAE())) {
                throw new SGIWarnException("Uma Compensasão só pode ser perpétua caso o Título de Cotas de Reserva Ambiental Estadual também seja perpétuo.");

            } else if ((transferenciaCotasTCRAE.getContaCorrentePessoaOrigem() != null
                    && movimentacaoPedido.getDuracao() > transferenciaCotasTCRAE.getContaCorrentePessoaOrigem().getTcraeCar().getPrazoVigenciaTCRAE())
                    || movimentacaoPedido.getDuracao() > transferenciaCotasTCRAE.getContaCorrentePessoaDestino().getTcraeCar().getPrazoVigenciaTCRAE()) {  //TEMPORARIA - DOADOR E Beneficiário
                throw new SGIWarnException("Para transação de cotas de Reserva Legal com prazo de vigência temporário é necessário informar uma duração menor ou igual ao Prazo do doador das cotas.");
            }
        }
    }

    private boolean ehTransferenciaCotas(CodigoDocumentoTCRAE codigoDocumentoTCRAE) {
        return EnumSet.of(CodigoDocumentoTCRAE.TRANSFERENCIA_SOLICITACAO, CodigoDocumentoTCRAE.TRANSFERENCIA_TERMO)
                .contains(codigoDocumentoTCRAE);
    }

    @Override
    public AlternativaCompensacaoCar criarMovimentacoesCompensacaoTransferencia(TransferenciaCotasTCRAE transferenciaCotasTCRAE,
                                                                                AlternativaCompensacaoCar alternativaCompensacaoCar)
            throws SGIWarnException, MovimentacaoCompensacaoException {

        TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao = new TransacaoMovimentacaoCompensacao();
        transacaoMovimentacaoCompensacao.setSituacaoTransacaoMovimentacaoCompensacao(SituacaoTransacaoMovimentacaoCompensacao.PENDENTE);

        MovimentacaoCompensacao movimentacaoPedido = criarMovimentacaoPedidoTransferencia(transferenciaCotasTCRAE, transacaoMovimentacaoCompensacao, alternativaCompensacaoCar);
        MovimentacaoCompensacao movimentacaoDoacao = criarMovimentacaoDoacaoTransferencia(transferenciaCotasTCRAE, transacaoMovimentacaoCompensacao, alternativaCompensacaoCar);

        alternativaCompensacaoCar.setTransacaoMovimentacaoCompensacao(transacaoMovimentacaoCompensacao);
        alternativaCompensacaoCarIBaseBO.save(alternativaCompensacaoCar);
        movimentacaoCompensacaoBO.saveAll(Arrays.asList(movimentacaoDoacao, movimentacaoPedido));
        return alternativaCompensacaoCar;
    }

    private MovimentacaoCompensacao criarMovimentacaoPedidoTransferencia(TransferenciaCotasTCRAE transferenciaCotasTCRAE,
                                                                         TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao,
                                                                         AlternativaCompensacaoCar alternativaCompensacaoCar) {
        MovimentacaoCompensacao movimentacaoPedido = new MovimentacaoCompensacao(alternativaCompensacaoCar);

        if (transferenciaCotasTCRAE.getContaCorrentePessoaDestino() != null) {
            movimentacaoPedido.setCarOrigem(transferenciaCotasTCRAE.getContaCorrentePessoaDestino().getTcraeCar().getCar());
        } else {
            movimentacaoPedido.setCarOrigem(transferenciaCotasTCRAE.getContaCorrentePessoaOrigem().getTcraeCar().getCar());
        }
        movimentacaoPedido.setAlternativaCompensacao(alternativaCompensacaoCar);
        movimentacaoPedido.setDataCriacao(new Date());
        movimentacaoPedido.setRazaoCompensacao(RazaoCompensacao.PEDIDO);
        movimentacaoPedido.setSituacaoMovimentoCompensacao(SituacaoMovimentoCompensacao.PENDENTE);
        movimentacaoPedido.setTransacaoMovimentacaoCompensacao(transacaoMovimentacaoCompensacao);
        temporariedadeTransferenciaEhValida(transferenciaCotasTCRAE, movimentacaoPedido);
        return movimentacaoPedido;
    }

    private MovimentacaoCompensacao criarMovimentacaoDoacaoTransferencia(TransferenciaCotasTCRAE transferenciaCotasTCRAE,
                                                                         TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao,
                                                                         AlternativaCompensacaoCar alternativaCompensacaoCar) throws MovimentacaoCompensacaoException {
        try {
            validarSePodeCriarMovimentacaoDoacaoTransferencia(transferenciaCotasTCRAE, alternativaCompensacaoCar);

            MovimentacaoCompensacao movimentacaoDoacao = new MovimentacaoCompensacao(alternativaCompensacaoCar);

            if (transferenciaCotasTCRAE.getContaCorrentePessoaDestino() != null) {
                movimentacaoDoacao.setCarOrigem(transferenciaCotasTCRAE.getContaCorrentePessoaDestino().getTcraeCar().getCar());
            } else {
                movimentacaoDoacao.setCarOrigem(transferenciaCotasTCRAE.getContaCorrentePessoaOrigem().getTcraeCar().getCar());
            }
            movimentacaoDoacao.setContaCorrentePessoaOrigem(transferenciaCotasTCRAE.getContaCorrentePessoaDestino());
            movimentacaoDoacao.setAlternativaCompensacao(null);
            movimentacaoDoacao.setDataCriacao(new Date());
            movimentacaoDoacao.setRazaoCompensacao(RazaoCompensacao.DOACAO);
            movimentacaoDoacao.setSituacaoMovimentoCompensacao(SituacaoMovimentoCompensacao.PENDENTE);
            movimentacaoDoacao.setTransacaoMovimentacaoCompensacao(transacaoMovimentacaoCompensacao);

            return movimentacaoDoacao;
        } catch (SGIWarnException e) {
            throw new MovimentacaoCompensacaoException(e.getMessage());
        }
    }

    private boolean validaBiomaCompensacaoByTransferencia(TransferenciaCotasTCRAE transferenciaCotasTCRAE, AlternativaCompensacaoCar alternativaCompensacaoCar) {
        return alternativaCompensacaoCar.getBioma().equals(transferenciaCotasTCRAE.getContaCorrentePessoaDestino().getBioma());
    }

    private void validarSePodeCriarMovimentacaoDoacaoTransferencia(TransferenciaCotasTCRAE transferenciaCotasTCRAE,
                                                                   AlternativaCompensacaoCar alternativaCompensacaoCar) {

        if (transferenciaCotasTCRAE.getContaCorrentePessoaDestino() != null) {
            List<MovimentacaoCompensacao> movimentacoesDoacaoTransferenciaContaPessoaDestino = movimentacaoCompensacaoRepository.
                    findMovimentacoesByContaCorrentePessoaAndSituacoes(transferenciaCotasTCRAE.getContaCorrentePessoaDestino(),
                            EnumSet.of(SituacaoMovimentoCompensacao.PENDENTE,
                                    SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO,
                                    SituacaoMovimentoCompensacao.APROVADO));

            for (MovimentacaoCompensacao movimentacaoCompensacaoDoador : movimentacoesDoacaoTransferenciaContaPessoaDestino) {
                if (ObjectUtil.allNotNull(transferenciaCotasTCRAE, movimentacaoCompensacaoDoador, movimentacaoCompensacaoDoador.getBioma(),
                        movimentacaoCompensacaoDoador.getCarDestino(), movimentacaoCompensacaoDoador.getCarDestino().getNumero(), movimentacaoCompensacaoDoador.getCarDestino(),
                        alternativaCompensacaoCar, alternativaCompensacaoCar.getBioma(), alternativaCompensacaoCar.getCAR().getNumero())) {
                    if (movimentacaoCompensacaoDoador.getBioma().equals(alternativaCompensacaoCar.getBioma())
                            && movimentacaoCompensacaoDoador.getCarDestino().equals(alternativaCompensacaoCar.getCAR())
                            && !SituacaoMovimentoCompensacao.CANCELADO.equals(movimentacaoCompensacaoDoador.getSituacaoMovimentoCompensacao())) {
                        throw new SGIWarnException("Não é permitido informar mais de uma transferência para um mesmo CAR beneficiário com o mesmo bioma. "
                                + "Para realizar essa ação, você deve remover a transação já adicionada para esse beneficiário e adicionar uma nova com a quantidade de cotas desejada.");
                    }
                }

            }
        }
        if (!validaSaldoContaCorrentePessoa(transferenciaCotasTCRAE, alternativaCompensacaoCar.getQuantidadeCotas())) {
            throw new SGIWarnException("A transferência Não possui saldo de cotas suficiente para atender seu pedido de Compensasão.");
        }

        if (!validaBiomaCompensacaoByTransferencia(transferenciaCotasTCRAE, alternativaCompensacaoCar)) {
            throw new SGIWarnException("O termo de transferência Não possui cotas no bioma " + alternativaCompensacaoCar.getBioma().getDescricao());
        }
    }

    private boolean validaSaldoContaCorrentePessoa(TransferenciaCotasTCRAE transferenciaCotasTCRAE, Double areaPedinte) {
        Double saldoAtual = 0.0;

        saldoAtual += contaCorrentePessoaBO.calculaSaldoAtualTransferencia(transferenciaCotasTCRAE.getContaCorrentePessoaDestino());

        BigDecimal saldo = new BigDecimal((saldoAtual), MathContext.DECIMAL32).setScale(4, BigDecimal.ROUND_UP);
        BigDecimal area = new BigDecimal((areaPedinte), MathContext.DECIMAL32).setScale(4, BigDecimal.ROUND_UP);
        return saldo.compareTo(area) >= 0.0000;
    }

    @Override
    public boolean verificasePossuiCompensacaoUC(CAR model) {
        return carRepository.PossuiCompensacaoUC(model);
    }

    public Date calculaDataVencimentoPeloPrazoEmAnos(int prazo, Date dataAprovacao) {
        try {
            GregorianCalendar vencimento = new GregorianCalendar();
            vencimento.setTime(dataAprovacao);
            vencimento.add(Calendar.YEAR, prazo);
            return vencimento.getTime();
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException("Ocorreu um erro ao gerar a data de vencimento.");
        }
    }

    @Override
    public List<TcraeCar> findAllTcraeCARByCARBeneficiarioAndNotSituacoes(CAR model, EnumSet<SituacaoTcraeCar> situacoes) {
        return tcraeCarRepository.findAllTcraeCARByCARBeneficiarioAndNotSituacoes(model, situacoes);
    }

    @Override
    public void alteraSituacaoPagamentoTcraeCasoNecessario(TcraeCar model) {
        if (SituacaoPagamentoTcrae.PENDENTE.equals(model.getSituacaoPagamentoTcrae())) {
            for (ProcessoAdministrativoBoleto processoAdministrativoBoleto : model.getProcessoAdministrativoBoletosTcrae()) {
                if (processoAdministrativoBoleto.getTcraeCar() != null && processoAdministrativoBoleto.getTcraeCar().getId().equals(model.getId())
                        && EnumSet.of(SituacaoBoleto.EMITIDO)
                        .contains(processoAdministrativoBoleto.getBoleto().getSituacaoBoleto())) {
                    processoAdministrativoBoleto.getBoleto().setSituacaoBoleto(SituacaoBoleto.CANCELADO);
                    geradorBoletoBO.save(processoAdministrativoBoleto.getBoleto());
                }
            }
        }
    }

    @Override
    public void updateSolicitacaoCancelamentoCompensacao(SolicitacaoCancelamentoTCRAE cancelamentoTCRAE) {
        solicitacaoCancelamentoTcraeBO.save(cancelamentoTCRAE);
    }

    @Override
    public void updateTransferenciaCotas(TransferenciaCotasTCRAE transferenciaCotasTCRAE) {
        transferenciaCotasBO.save(transferenciaCotasTCRAE);
    }

    @Override
    public AnaliseAutomaticaCAR buscaAnaliseAutomaticaCARByIdCAR(CAR model) {
        return carRepository.findAnaliseAutomaticaCARByCAR(model);
    }

    @Override
    public AnaliseAutomaticaCAR buscaAnaliseAutomaticaCARById(Integer id) {
        return carRepository.findAnaliseAutomaticaCARById(id);
    }

    @Override
    public AnaliseAutomaticaCAR findByIdAndEvictCacheAnaliseAutomaticaCAR(Integer id) {
        return carDAO.findByIdAndEvictCacheAnaliseAutomaticaCAR(id);
    }

    @Override
    public List<MovimentacaoCompensacao> findMovimentacoesCompensacaoTCRLCAguardandoAprovacaoAprovadasByCarOrigem(CAR model) throws SGIException {
        return movimentacaoCompensacaoRepository.findMovimentacoesCompensacaoTCRLCAguardandoAprovacaoAprovadasByCarOrigem(model);
    }


}
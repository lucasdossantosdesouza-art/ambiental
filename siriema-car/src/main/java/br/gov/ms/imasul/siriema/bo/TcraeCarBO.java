package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.bo.rule.ContaCorrenteTCRAEBO;
import br.gov.ms.imasul.siriema.bo.rule.IProcessoAdministrativoDocumentoTcraeBO;
import br.gov.ms.imasul.siriema.bo.rule.TransacaoMovimentacaoCompensacaoBO;
import br.gov.ms.imasul.siriema.client.MicroServiceGeoBiomaClient;
import br.gov.ms.imasul.siriema.client.MicroServiceGeoCarAreaImovelClient;
import br.gov.ms.imasul.siriema.client.MicroServiceGeoCarAreaImovelTcraeClient;
import br.gov.ms.imasul.siriema.dao.CarDAO;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.entity.Bioma;
import br.gov.ms.imasul.siriema.repository.*;
import br.gov.ms.imasul.siriema.util.CRSUtil;
import br.gov.ms.imasul.siriema.util.FileSystemUtil;
import br.gov.ms.imasul.siriema.util.GeoUtil;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.imasul.siriema.wrapper.RespostaConsultaWrapper;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.BaseQuery;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.dao.query.QuerySorting;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.Polygonal;
import com.vividsolutions.jts.io.ParseException;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang.StringUtils;
import org.codehaus.jettison.json.JSONException;
import org.opengis.feature.Feature;
import org.opengis.feature.Property;
import org.opengis.referencing.FactoryException;

import javax.ejb.*;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import javax.validation.ConstraintViolationException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.*;

@Default
@Stateless
@Local(ITcraeCarBO.class)
public class TcraeCarBO extends BaseBO<TcraeCar> implements ITcraeCarBO {

    private static double TOLERANCE_BUFFER_CRAE = -0.05; // 5 centímetros

    @EJB
    private ICarBO carBO;

    @EJB
    IProcessoAdministrativoPendenciaBO processoAdministrativoPendenciaBO;

    @EJB
    CarDAO carDAO;

    @EJB NumeroMatriculaCarBO numeroMatriculaCarBO;

    @EJB
    IProcessoAdministrativoDocumentoTcraeBO processoAdministrativoDocumentoTcraeBO;

    @Inject
    BiomaBO biomaBO;

    @Inject
    MovimentacaoCompensacaoBO movimentacaoCompensacaoBO;

    @Inject
    ContaCorrenteTCRAEBO contaCorrenteTCRAEBO;

    @Inject
    GeoUtil geoUtil;

    @EJB GeradorCobrancaTcraeCarBO geradorCobrancaTcraeCarBO;

    @EJB
    IProcessoAdministrativoBO processoAdministrativoBO;


    @Inject
    private TcraeCarRepository tcraeCarRepository;

    @Inject
    ValidaSobreposicoesCRAEBO validaSobreposicoesCRAEBO;

    @Inject
    CarRepository carRepository;

    @Inject
    MovimentacaoCompensacaoRepository movimentacaoCompensacaoRepository;

    @Inject
    ProcessoAdministrativoBoletoRepository processoAdministrativoBoletoRepository;

    @Inject
    ContaCorrenteCompensacaoRepository contaCorrenteCompensacaoRepository;

    @Inject
    TransacaoMovimentacaoCompensacaoBO transacaoMovimentacaoCompensacaoBO;

    @Inject
    VerificacoesPendenciaBO verificacoesPendenciaBO;

    List<Feature> feicoesPerimetroMatriculasIndividualizadas = new ArrayList<>();

    @EJB ITramitacaoBO tramitacaoBO;

    @EJB
    private PendenciaFinanceiraTcraeCarBO pendenciaFinanceiraTcraeCarBO;

    @Override
    public CAR findByNumero(String numero) {
        return carBO.findByNumero( numero );
    }

    @Override
    public List<CAR> findAllByNumeroAndRequerenteOrProcurador(String numero, Pessoa pessoa) {
        return carBO.findAllByNumeroAndRequerenteOrProcurador(numero, pessoa);
    }

    @Override
    public List<TcraeCar> findlistTcraeCar(Pessoa pessoa) throws SGIException {
        try {
            if (pessoa instanceof PessoaJuridica && ((PessoaJuridica) pessoa).isDeDireitoPublico()) {
                List<TcraeCar> listTcrae = dao.getEntityManager().createNamedQuery( "TcraeCar.findByPessoaJuridicaDIPU" ).setParameter( "pessoa", pessoa ).getResultList();

                return listTcrae;
            } else if (pessoa.isFisica() && carBO.ehProcuradorDeEmpresaDireitoPublico( pessoa )) {
                return dao.<TcraeCar>createNamedQuery( "TcraeCar.findByProcuradorCadastrante" ).setParameter( "pessoa", pessoa ).getResultList();
            } else {
                return dao.<TcraeCar>createNamedQuery( "TcraeCar.findByPessoa" ).setParameter( "pessoa", pessoa ).getResultList();
            }
        } catch (Exception e) {
            throw new SGIException( e.getMessage(), SGIException.Level.ERROR );
        }
    }

    private static final String NEWLINE = System.getProperty( "line.separator" );

    @Override
    public Map<ClasseAreaImovel, AreaImovel> processaGeorreferenciamento(TcraeCar model, List<Feature> features, Projecao projecao) throws SGIException {
        try {
            Map<ClasseAreaImovel, AreaImovel> feicoesShape = new LinkedHashMap<>();

            validaSePossuiMovimentacaoesDoacaoPendente(model);

            processaAreasImovel(model, feicoesShape, features, projecao );

            validaSobreposicoesCRAEBO.validaSobreposicoesCRAE(feicoesShape,projecao,model.getId());

            verificaSobreposicaoDeAreaCRAEComAreaAPP(feicoesShape, model.getCar(),projecao);

//            model.setArea(feicoesShape.get(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE).getArea());

            return feicoesShape;
        } catch (SGIException e) {
            throw e;
        } catch (Exception e) {
            if (e.getCause() instanceof SGIException || e.getCause().getCause() instanceof SGIException) {
                logger.error( e.toString() );
                throw new SGIWarnException( e.getCause().getCause().getMessage() );
            } else {
                //String message = "Ocorreu um erro ao processar o arquivo anexado. " + "Confirme se o mesmo encontra-se de acordo com a <em>Resolução SEMAC Nº 12 de 17 de Julho de 2014</em> para eventuais correções. " + "Caso ainda Não consiga processá-lo entre em contato com o nosso suporte.";
                String message = "Ocorreu um erro ao processar o arquivo anexado. " + "Caso ainda Não consiga processá-lo entre em contato com o nosso suporte.";
                logger.error( message );
                throw new SGIWarnException( message );
            }
        }
    }

    public Map<Integer, AreaImovel> verificaSobreposicaoAreaTcraeEMatriculasIndividualizada(Map<ClasseAreaImovel, AreaImovel> feicoesCrae, CAR car, Projecao projecao)
                                                                                                        throws SGIWarnException, ParseException {
        Map<Integer, AreaImovel> feicoesShapeMatriculas = geraAreasImovelMatricula(car);
        Map<Integer, AreaImovel> feicoesShapeMatriculasQueIntersectacomCrae = new HashMap<>() ;

        if(feicoesShapeMatriculas.isEmpty()){
            throw new SGIWarnException("Qualquer feição da área para Constituição de CRAE deve ser declarada com " +
                    "toda sua extensão sobrepondo uma feição área do Perímetro das Matrículas Individualizadas. " +
                    "Processe essa área junto ao arquivo shape do imóvel dentro do CAR.");
        }

        GeoUtil geoUtil = new GeoUtil();
        String geometriaCrae = null; //feicoesCrae.get(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE).getGeometry();

        int contador = 0;
        String geometriaUnionMatricula = new String();

        for (AreaImovel areaImovel : feicoesShapeMatriculas.values()) {
            if (contador == 0) {
                geometriaUnionMatricula = areaImovel.getGeometry();
            } else {
                geometriaUnionMatricula = geoUtil.geometryUnion(areaImovel.getGeometry(), geometriaUnionMatricula);
            }
            contador++;
        }
        contador = 0;
        if (StringUtils.isNotEmpty(geometriaUnionMatricula)){
            Geometry areaCrae = geoUtil.getGeometry(geometriaCrae);

            try {

                if (CRSUtil.isAngular(projecao.getWkt())) {
                    areaCrae = areaCrae.buffer( -0.0000005 );
                }else{
                    areaCrae = areaCrae.buffer( -0.05 );
                }

            } catch (FactoryException e) {
                throw  new SGIException(e.getMessage());
            }
            if (geoUtil.geometryContains(geometriaUnionMatricula, areaCrae.toText())){
                for (AreaImovel areaImovel : feicoesShapeMatriculas.values()) {
                    if (geoUtil.geometryIntersects(areaImovel.getGeometry(), geometriaCrae)){
                        feicoesShapeMatriculasQueIntersectacomCrae.put(contador, areaImovel);
                        contador++;
                    }
                }

            } else {
                throw new SGIWarnException("Qualquer feição Área para Constituição de CRAE deve ser declarada com " +
                        "toda sua extensão sobrepondo uma feição Área do Perímetro das Matrículas Individualizadas. " +
                        "Processe a Área do Perímetro das Matrículas Individualizadas junto ao arquivo shape do imóvel dentro do CAR.");
            }
        }
        return feicoesShapeMatriculasQueIntersectacomCrae;
    }

    @Override
    @TransactionAttribute(value = TransactionAttributeType.REQUIRES_NEW)
    public TcraeCar save(TcraeCar model) throws SGIException, ConstraintViolationException {
        TcraeCar tcraeCar = super.save( model );
        dao.flush();
        return tcraeCar;
    }

    @Override
    public void validaSePossuiMovimentacaoesDoacaoPendente(TcraeCar model) throws IOException, JSONException {
        List<MovimentacaoCompensacao> movimentacoesDoacaoTCRAEPendente =
                movimentacaoCompensacaoRepository.buscaMovimentacoesDoacaoPendenteByTipoAndTcraeCar(model,
                        TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE);
        if(CollectionUtils.isNotEmpty(movimentacoesDoacaoTCRAEPendente)){
            throw new SGIWarnException("Existem solicitações de Compensasão pendentes de confirmação. " +
                    "Para continuar o processamento do seu shape é necessário que você aceite ou recuse as solicitações pendentes na tela de Compensações.");
        }
    }

    @Override
    public void armazenaRegimeDeUsoTcraeCar(TcraeCar tcraeCar, Map<ClasseAreaImovel, AreaImovel> feicoes, Projecao projecao) throws Exception{

        int quantidadeDeRegimeNoShape = 0;
        boolean estaSobreReservaLegal = false;

        tcraeCar.setRegimeDeUso(null);
        tcraeCar.setTemporariedadeTCRAE(null);
        tcraeCar.setPrazoVigenciaTCRAE(null);

//        String geometriaCRAEComBuffer = geoUtil.geometryBuffer(feicoes.get(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE).getGeometry(),
//                projecao.getWkt(), TOLERANCE_BUFFER_CRAE, false).toText();
//
//        if (intersectAreaParamComCRAE(tcraeCar.getCar(), ClasseAreaImovel.AREA_DE_RESERVA_PARTICULAR_DE_PATRIMONIO_NATURAL,
//                geometriaCRAEComBuffer, projecao )) {
//            tcraeCar.setRegimeDeUso(RegimeDeUso.RPPN);
//            tcraeCar.setTemporariedadeTCRAE(TipoTemporariedadeTCRAE.PERPETUA);
//            quantidadeDeRegimeNoShape++;
//        }
//
//        if (intersectAreaParamComCRAE(tcraeCar.getCar(), ClasseAreaImovel.SERVIDAO_AMBIENTAL,
//                geometriaCRAEComBuffer, projecao )) {
//            tcraeCar.setRegimeDeUso(RegimeDeUso.SERVIDAO_AMBIENTAL);
//            quantidadeDeRegimeNoShape++;
//        }
//
//        if (estaSobrepostoAAreaDeReservaLegal(tcraeCar.getCar(), geometriaCRAEComBuffer, projecao)) {
//            estaSobreReservaLegal = true;
//            tcraeCar.setRegimeDeUso(RegimeDeUso.RESERVA_LEGAL_SOBRE_PERCENTUAL_EXCEDENTE_DE_RESERVA_LEGAL_SUPERIOR_A_20);
//            tcraeCar.setTemporariedadeTCRAE(TipoTemporariedadeTCRAE.PERPETUA);
//            quantidadeDeRegimeNoShape++;
//        }
//
//        if (intersectAreaParamComCRAE(tcraeCar.getCar(), ClasseAreaImovel.REMANESCENTE_DE_VEGETACAO_NATIVA,
//                geometriaCRAEComBuffer, projecao)) {
//            if (quantidadeDeRegimeNoShape == 0) {
//                tcraeCar.setRegimeDeUso(RegimeDeUso.REMANESCENTE_EXCEDENTE_RESERVA_LEGAL);
//                quantidadeDeRegimeNoShape++;
//            }
//        }
//
//        if (intersectAreaParamComCRAE(tcraeCar.getCar(), ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL,
//                geometriaCRAEComBuffer, projecao)) {
//            if (quantidadeDeRegimeNoShape == 0) {
//                throw new SGIWarnException("A área para constituição de CRAE deve ser estar sobreposta a pelo menos um regime de CRAE. Consulte os regimes no Decreto Estadual 13.977 de 5 de Junho de 2014.");
//            }
//        }

        if (quantidadeDeRegimeNoShape > 1) {
            tcraeCar.setRegimeDeUso(null);
            //throw new SGIWarnException("Não é possível propor Título de Cota de Reserva Ambiental Estadual com mais de um regime. Verifique os regimes de TCRAE no Decreto Estadual 13.977 de 5 de Junho de 2014.");
            throw new SGIWarnException("Não é possível propor Título de Cota de Reserva Ambiental Estadual com mais de um regime. Verifique os regimes de TCRAE.");
        }
    }

    private Map<Integer, AreaImovel> geraAreasImovelMatricula(CAR car) throws SGIException {
        List<Feature> features = getFeicoesFromArquivo(car);
        Map<Integer, AreaImovel> feicoesShapeMatriculas = new LinkedHashMap<>();
        AreaImovel novaAreaImovel = null;
        Integer contador = 0;

        for (Feature feature : features) {
            ClasseAreaImovel  classeAreaImovel = this.getClasseFromFeature(feature);

            if(classeAreaImovel.getCodigo().equals(145)){

                if (classeAreaImovel != null) {
                    String geometryWKT = geoUtil.getGeometryText(feature);
                    novaAreaImovel = new AreaImovel(classeAreaImovel);
                    novaAreaImovel.setCAR(car);
                    novaAreaImovel.setGeometry(geometryWKT);
                    String matricula = (String) geoUtil.getProperty(feature, "matricula");

                    if (matricula == null) {
                        throw new SGIWarnException("Não foi encontrado o atributo MATRICULA no shape do "
                                + car.getNumero()+" para uma feição"
                                + " área do Perímetro das Matrículas Individualizadas. "
                                + "De acordo com a regulamentação vigente, além do atributo CLASSE, "
                                + "deve ser declarado um atributo MATRICULA, "
                                + "contendo o número da matrícula do perímetro desta feição."
                                + classeAreaImovel.getDescricao());
                    }

                    if (novaAreaImovel.getMatricula() != null) {
                        novaAreaImovel.setMatricula(novaAreaImovel.getMatricula() + ", " + matricula.trim());
                    } else {
                        novaAreaImovel.setMatricula(matricula.trim());
                    }
                    feicoesShapeMatriculas.put(contador, novaAreaImovel);
                    contador++;
                }
            }
        }
        return feicoesShapeMatriculas;
    }

    private List<Feature> getFeicoesFromArquivo(CAR car) {
        try {
            File arquivoShape = FileSystemUtil.getFileFromURL(car
                    .getArquivoGeorreferenciamento());

            Projecao projecaoShape = car.getProjecaoGeorreferenciamento();
            if (projecaoShape == null || projecaoShape.getWkt() == null) {
                throw new SGIErrorException(
                        "A projeção Não foi informada ou Não possui uma definição associada.");
            }

            List<Feature> features = geoUtil.listFeatures(geoUtil
                    .getZipDataStore(arquivoShape));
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

    public boolean estaSobrepostoAAreaDeReservaLegal(CAR model, String geometriaCRAEComBuffer, Projecao projecao) throws Exception {
        return intersectAreaParamComCRAE(model, ClasseAreaImovel.RESERVA_LEGAL_PROPOSTA,
                geometriaCRAEComBuffer, projecao)
                || intersectAreaParamComCRAE(model, ClasseAreaImovel.RESERVA_LEGAL_AVERBADA,
                geometriaCRAEComBuffer, projecao);
    }

    public boolean intersectAreaParamComCRAE(CAR car, ClasseAreaImovel classeAreaImovel, String geometry, Projecao projecao) throws Exception {
        CarAreaImovel carAreaImovel = new CarAreaImovel(car.getId(),classeAreaImovel.getCodigo(),geometry,
                Integer.parseInt(projecao.getCodigo()) );

        Boolean checkIntersectsBetweenClasses = new MicroServiceGeoCarAreaImovelClient().verificaInterseccaoClasses(carAreaImovel);

        if (checkIntersectsBetweenClasses) {
            return true;
        }

        return false;

    }

    public boolean intersectComApp(CAR car, Integer grupo, String geometry, Projecao projecao) throws Exception {
        CarAreaImovel carAreaImovel = new CarAreaImovel(geometry,grupo,car.getId(),
                Integer.parseInt(projecao.getCodigo()) );

        Boolean checkIntersectsBetweenClasses = new MicroServiceGeoCarAreaImovelClient().verificaInterseccaoGrupo(carAreaImovel);

        if (checkIntersectsBetweenClasses) {
            return true;
        }

        return false;

    }



    private Boolean possuiContaCorrenteCompensacaoCRAE(CAR car) {
        ContaCorrenteCompensacao contaCorrente = carDAO
                .getContaCorrenteByCARAndTipoCompensacao(
                        car,
                        EnumSet.of(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE));

        return contaCorrente != null;
    }

//    private void salvarTcraeCar(TcraeCar model, Map<ClasseAreaImovel, AreaImovel> feicoesShape) {
//        model.setArea(feicoesShape.get(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE).getArea());
//        model.setSituacaoTcraeCar(SituacaoTcraeCar.PENDENTE);
//        save(model);
//    }

    private void verificaSobreposicaoDeAreaCRAEComAreaAPP(Map<ClasseAreaImovel, AreaImovel> feicoesShape, CAR car, Projecao projecao)
            {
//        if (feicoesShape
//                .containsKey(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE)) {
//            String geometryAreaTCrae = feicoesShape.get(
//                    ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE)
//                    .getGeometry();
//            String geometryCraeComBuffer = geoUtil.geometryBuffer(geometryAreaTCrae,
//                    car.getProjecaoGeorreferenciamento().getWkt(),
//                    TOLERANCE_BUFFER_CRAE, false).toText();
//            try {
//                if(intersectComApp( car,ClasseAreaImovel.APP_DE_AREA_DO_LAGO_E_LAGOA_NATURAL.getGrupo().getCodigo(),
//                        geometryCraeComBuffer,projecao )){
//                    throw new SGIWarnException(
//                            "Não é possível instituir Título de Cotas de Reserva Ambiental Estadual, "
//                                    + "pois o polígono está sobrepondo a uma área de Preservação Permanente - APP.");
//                }
//            } catch (Exception e) {
//                throw new SGIWarnException(e.getMessage());
//            }
//
//        }
    }

    public void validaDocumentoNumeroMatriculaClasse145(CAR car){
//        List<AreaImovel> areaImoveis = carRepository.
//                getAreaImovelByClasseAndCar(car, EnumSet.of(ClasseAreaImovel.AREA_DO_PERIMETRO_DAS_MATRICULAS_INDIVIDUALIZADAS));
//
//        boolean contem = false;
//        List<String> matriculas = montaListaMatriculas(areaImoveis);
//
//
//        if (!areaImoveis.isEmpty()) {
//            for (DocumentoPropriedadeImovel dpi : car.getDocumentoPropriedadeImoveis()) {
//                if (matriculas.contains(dpi.getMatriculaCartorio())) {
//                    contem = true;
//                    break;
//                }
//            }
//
//            if (!contem) {
//                throw new SGIWarnException( "Para informar uma feição (145) área do Perímetro das Matrículas Individualizadas, "
//                        + "todos o(s) número(s) de matrícula(s) informado(s) no atributo MATRICULA devem "
//                        + "ser informados nos Documentos de Propriedade do imóvel, na etapa Documentação."
//                        + NEWLINE);
//            }
//        }
    }

    private List<String> montaListaMatriculas(List<AreaImovel> areaImoveis) {
        String[] strings = new String[50];
        for (AreaImovel areaImovel : areaImoveis) {
            strings = areaImovel.getMatricula().trim().split("\\s*,\\s*");
        }

        return Arrays.asList(strings);
    }

    private List<NumeroMatriculaCar> findNumeroMatriculaById(CAR model) {
        return numeroMatriculaCarBO.findNumeroMatriculasByCarId(model);
    }

    public boolean contemMovimentacoesDeDoacaoAguardandoAprovacaoOuAprovada(TcraeCar model) {
        List<MovimentacaoCompensacao> movimentacoesAguardandoAprovacaoOuAprovada = tcraeCarRepository.getMovimentacoesByCarAndTcraeSituacao( model.getCar(), EnumSet.of( SituacaoMovimentoCompensacao.APROVADO, SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO ) );

        return CollectionUtils.isNotEmpty( movimentacoesAguardandoAprovacaoOuAprovada );
    }

    @Override
    public boolean TcraeCarEstaComSituacaoAprovado(CAR model) {
        return tcraeCarRepository.findTcraeCarAndSituacao( model, SituacaoTcraeCar.REGULAR);
    }

    @Override
    public void insereAreaImovelGIS(TcraeCar model, Map<ClasseAreaImovel, AreaImovel> feicoesShape, Projecao projecao) throws Exception {
        CarAreaImovelTcrae carAreaImovelTcrae = new CarAreaImovelTcrae(  );
        for (AreaImovel areaImovel : feicoesShape.values()) {
            carAreaImovelTcrae.setClasse(areaImovel.getClasse().getCodigo());
            carAreaImovelTcrae.setWkt(areaImovel.getGeometry());
            carAreaImovelTcrae.setCar(model.getCar().getId());
            carAreaImovelTcrae.setTcraeId(model.getId());
            carAreaImovelTcrae.setProjecao(Integer.parseInt(projecao.getCodigo()));
            carAreaImovelTcrae.setNumerotcrae(String.valueOf(model.getNumeroRelatorio()));
        }
        new MicroServiceGeoCarAreaImovelTcraeClient().addAreasImovelTcrae( carAreaImovelTcrae );

    }

    private void validarGeometrias(TcraeCar model, List<Feature> features, Projecao projecao) {
        List<RespostaConsultaWrapper> consultaWrappers = new ArrayList<>();
        List<CarAreaImovel> carAreaImovels = new ArrayList<>();

        try {

            for(Feature feature: features){
                Integer classe = null;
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
                            "Pelo menos uma das feições informadas no seu arquivo do projeto Não possui o atributo CLASSE ou este Não possui valor.");
                }
                CarAreaImovel carAreaImovel = new CarAreaImovel(classe, new GeoUtil().getGeometry(feature).toText(), Integer.parseInt(projecao.getCodigo()));
                carAreaImovels.add(carAreaImovel);
            }
            consultaWrappers = new MicroServiceGeoCarAreaImovelClient().validaGeo(carAreaImovels);

            if (CollectionUtils.isNotEmpty(consultaWrappers) && consultaWrappers.size() > 2) {

                StringBuilder erros = new StringBuilder();
                erros.append("Foi identificado que pelo menos uma feição informada em seu arquivo shape possui geometria inválida ou Não pode ser utilizada na projeção selecionada."
                        + NEWLINE);
                for (RespostaConsultaWrapper consultaWrapper: consultaWrappers) {

                    String erro = consultaWrapper.getErro();
                    String classe = consultaWrapper.getClasse().toString();
                    if (erro != null) {
                        ClasseAreaImovel classeAreaImovel = ClasseAreaImovel
                                .findByCodigo(Integer.valueOf(classe));
                        if(classeAreaImovel != null){
                            erros.append("Feição inválida: <em>")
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

    @Override
    public void preProcessamentoArquivoGeorreferenciamento(TcraeCar model) throws SGIException {
        List<Feature> features = getFeicoesFromArquivo( model );
        preProcessamentoGeorreferenciamento( model, features, model.getProjecaoGeorreferenciamento() );
    }

    @Override
    public void preProcessamentoGeorreferenciamento(TcraeCar model, List<Feature> features, Projecao projecao) {
        try {
            this.validarGeometrias( model, features, projecao );
        } catch (SGIException e) {
            throw e;
        } catch (Exception e) {
            String message = "Ocorreu um erro ao processar o arquivo anexado. " + "Confirme se o mesmo encontra-se de acordo com a <em>Resolução SEMAC Nº 12 de 17 de Julho de 2014</em> para eventuais correções. " + "Caso ainda Não consiga processá-lo entre em contato com o nosso suporte.";
            logger.error( message );
            throw new SGIErrorException( message );
        }
    }

    @Override
    public Map<ClasseAreaImovel, AreaImovel> processaArquivoGeorreferenciamento(TcraeCar tcraeCar) throws SGIException {
        List<Feature> features = getFeicoesFromArquivo( tcraeCar );
        return processaGeorreferenciamento( tcraeCar, features, tcraeCar.getProjecaoGeorreferenciamento() );
    }

    private List<Feature> getFeicoesFromArquivo(TcraeCar tcraeCar) {
        try {
            File arquivoShape = FileSystemUtil.getFileFromURL( tcraeCar.getArquivoGeorreferenciamento() );

            Projecao projecaoShape = tcraeCar.getProjecaoGeorreferenciamento();
            if (projecaoShape == null || projecaoShape.getWkt() == null) {
                throw new SGIErrorException( "A projeção Não foi informada ou Não possui uma definição associada." );
            }

            List<Feature> features = geoUtil.listFeatures( geoUtil.getZipDataStore( arquivoShape ) );
            return features;

        } catch (FileNotFoundException e) {
            String message = "Não foi possível carregar seu arquivo shape, ele pode ter sido substituído e Não ter sido processado. é necessário anexá-lo novamente antes de um novo processamento.";
            logger.error( message );
            throw new SGIErrorException( message );
        } catch (IOException e) {
            String message = "Ocorreu um erro durante a fase de processamento do arquivo ZIP. é possível que o formato seja inválido ou o arquivo esteja corrompido.";
            logger.error( message );
            throw new SGIErrorException( message );
        } catch (Exception e) {
            String message = "Não foi possível carregar as feições a partir de seus arquivos shape. Certifique-se de que o formato é válido e que Não esteja corrompido.";
            logger.error( message );
            throw new SGIErrorException( message );
        }
    }

    private void processaAreasImovel(TcraeCar model, Map<ClasseAreaImovel, AreaImovel> feicoesShape, List<Feature> features, Projecao projecao) throws Exception {
        geraAreasImovel( model, feicoesShape, features, projecao );

        /* Cálculo das áreas processadas do shape */
        for (AreaImovel ai : feicoesShape.values()) {
            ai.setArea( geoUtil.getArea( ai.getGeometry(), projecao.getWkt() ) );
            if (ai.getArea() <= 0.0000d && ai.getClasse().getGeometria().equals( Polygonal.class )) {
                throw new SGIErrorException( "Foi identificado que pelo menos uma feiçõo informada em seu arquivo shape possui geometria inválida ou Não pode ser utilizada na projeção selecionada." );
            }
        }
    }

    private void geraAreasImovel(TcraeCar model, Map<ClasseAreaImovel, AreaImovel> feicoesShape, List<Feature> features, Projecao projecao) throws Exception {
        StringBuilder erros = new StringBuilder();

        for (Feature feature : features) {

            ClasseAreaImovel classeAreaImovel = null;
            try {
                classeAreaImovel = this.getClasseFromFeature( feature );
            } catch (Exception e) {
                erros.append( e.getMessage() + NEWLINE );
                continue;
            }

//            if (classeAreaImovel != null && (classeAreaImovel.equals( ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE ))) {
//                String geometryWKT = geoUtil.getGeometryText( feature );
//
//                /* Validação da forma geométrica de acordo com a resolução */
//                if (!ObjectUtil.isMemberClass( geoUtil.getGeometry( feature ).getClass(), classeAreaImovel.getGeometria() )) {
//                    if (erros.length() == 0) {
//                        erros.append( "Uma ou mais feições do arquivo de projeto Não possui geometria compatível com a geometria definida " + "na TABELA 1 da <a href=\"http://www.imasul.ms.gov.br/controle/ShowFile.php?id=165811\" target=\"_blank\">" + "Resolução SEMAC nº 12 de 17 de Julho de 2014</a>. " + NEWLINE );
//                    }
//                    erros.append( "A feição <em>" + classeAreaImovel.getDescricao() + "</em> Não possui geometria compatível." + NEWLINE );
//                }
//
//                AreaImovel novaAreaImovel = null;
//                if (feicoesShape.containsKey( classeAreaImovel )) {
//                    novaAreaImovel = feicoesShape.get( classeAreaImovel );
//                    novaAreaImovel.setGeometry( geoUtil.geometryUnion( novaAreaImovel.getGeometry(), geometryWKT ) );
//                } else {
//                    novaAreaImovel = new AreaImovel( classeAreaImovel );
//                    novaAreaImovel.setCAR( model.getCar() );
//                    novaAreaImovel.setGeometry( geometryWKT );
//                }
//
//                if (classeAreaImovel.equals( ClasseAreaImovel.AREA_DO_PERIMETRO_DAS_MATRICULAS_INDIVIDUALIZADAS )) {
//                    String matricula = (String) geoUtil.getProperty( feature, "matricula" );
//
//                    if (matricula == null) {
//                        erros.append( "Não foi encontrado o atributo MATRICULA para uma feição (145) " + "Área do Perímetro das Matrículas Individualizadas. " + "De acordo com a regulamentação vigente, além do atributo CLASSE, " + "deve ser declarado um atributo MATRICULA, " + "contendo o número da matrícula do perímetro desta feição." + classeAreaImovel.getDescricao() + "</em>." + NEWLINE );
//                    } else {
//                        if (novaAreaImovel.getMatricula() != null) {
//                            novaAreaImovel.setMatricula( novaAreaImovel.getMatricula() + ", " + matricula.trim() );
//                        } else {
//                            novaAreaImovel.setMatricula( matricula.trim() );
//                        }
//                        feicoesPerimetroMatriculasIndividualizadas.add( feature );
//                    }
//
//                }
//
//                feicoesShape.put( classeAreaImovel, novaAreaImovel );
//            } else {
                erros.append( "Esta área é destinada apenas ao processamento da área para Constituição de CRAE." +
                        " Remova as outras classes e processe o shape novamente." );
                throw new SGIErrorException( erros.toString() );
//            }
        }

        if (erros.length() > 0) {
            feicoesShape.clear();
            throw new SGIErrorException( erros.toString() );
        }
    }

    public String getGeometry(CAR car, ClasseAreaImovel cl) throws Exception {
        List<CarAreaImovel> areas = new MicroServiceGeoCarAreaImovelClient().getAreasImovelFromGrupo( car.getId(), 0 );
        if (CollectionUtils.isNotEmpty( areas )) {
            for (CarAreaImovel carAreaImovel : areas) {
                String the_geom = carAreaImovel.getWkt();
                Integer classe = carAreaImovel.getCl();
                if (ClasseAreaImovel.findByCodigo( classe ).equals( cl)) {
                    return new GeoUtil().getGeometry( the_geom ).toText();
                }
            }
        }else{
            throw new SGIErrorException("favor processar o seu ShapeFile na inscrição do car");
        }
        return null;
    }

    private String validaAreasSobreImovel(Map<ClasseAreaImovel, AreaImovel> feicoesShape, String areaTotalImovel) throws SGIException {
        StringBuilder erros = new StringBuilder();


        for (AreaImovel areaImovel : feicoesShape.values()) {

            if (geoUtil.geometryDisjoint( areaTotalImovel, areaImovel.getGeometry(), 0 )) {

                erros.append( "Uma feição <em>" + areaImovel.getClasse().getDescricao() + "</em> Não está sobreposta é feição <em>" + ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL.getDescricao() + "</em>." + NEWLINE );
            }
        }

        return erros.toString();
    }

    private ClasseAreaImovel getClasseFromFeature(Feature feature) {
        try {
            Integer classe = geoUtil.getClasseProperty( feature );
            return ClasseAreaImovel.findByCodigo( classe );

        } catch (NumberFormatException e) {
            String message = "A classe (" + e.getMessage().replace( "For input string:", "" ) + ") é inválida.";
            logger.error( message );
            throw new IllegalArgumentException( message );
        }
    }

    @Override
    public void criaContasCorrenteTcrae(Map<ClasseAreaImovel, AreaImovel> feicoes, TcraeCar model) throws Exception {
        List<ContaCorrenteCompensacao> contas = verificaSaldoTcraeNegativo(model, feicoes);
        model.getContaCorrenteCompensacoes().clear();
        if(CollectionUtils.isNotEmpty( contas )) {
            model.getContaCorrenteCompensacoes().addAll( contas );
        }
    }

    @Override
    public TcraeCar saveTcrae(TcraeCar model) throws  Exception {
        preparaCarParaAnaliseTecnica(model);

        validaCriarPendenciaDocumentalTcrae(model);

        //geradorCobrancaTcraeCarBO.gerarCobrancaBoletoTcrae(model);

        this.save(model);

        verificaSeDocumentoITRFoiAnexado(model);

        return model;
    }

    private void verificaSeDocumentoITRFoiAnexado(TcraeCar model) {
        if(ObjectUtil.allNotNull(model.getCaminhoCertidaoITR())) {
            carBO.salvarProcessoAdministrativoDocumentoTCRAE(model.getCar(), model, null,
                    model.getCaminhoCertidaoITR(), CodigoDocumentoTCRAE.DOADOR_CERTIDAO_NEGATIVA_ITR);
        }
    }

    private void validaCriarPendenciaDocumentalTcrae(TcraeCar model) {
        if(!model.isPersistent()) {
            if(SituacaoTcraeCar.PENDENTE.equals(model.getSituacaoTcraeCar())) {
                if(processoAdministrativoPendenciaBO.findPendenciaDocumentalTCRAEByProcessoAdministrativo
                        (model.getCar(), TipoPendenciaProcessoAdministrativo.DOCUMENTAL_TCRAE) == null){
                    criaPendenciaDocumentacaoTCRAEEDeixaCarPendente(model, RazaoCompensacao.DOACAO);
                }
            }
        }
    }


    private void preparaCarParaAnaliseTecnica(TcraeCar model) throws ClassNotFoundException, IllegalAccessException, NoSuchFieldException, InstantiationException {

        if (model.getCar().getDataAprovacao() != null) {
            Map<String, Object> filters = new HashMap<>();
            filters.put("processoAdministrativo", model.getCar());
            filters.put("antecessora", null);

            Tramitacao tramitacaoInicial = tramitacaoBO.findFiltered(Tramitacao.class, filters).get(0);

            Tramitacao tramitacao = ObjectUtil.cloneObject(tramitacaoInicial, true);
            tramitacao.setDataCriacao(new Date());
            tramitacao.setDataAceite(new Date());
            tramitacao.setAntecessora(model.getCar().getTramitacaoAtual());
            model.getCar().setTramitacaoAtual(tramitacaoBO.saveWithoutFlush(tramitacao));
        }
    }

    @Override
    public void saveContaCorrenteComPantanalCerrado(List<ContaCorrenteCompensacao> contaCorrenteCompensacoesCrae, TcraeCar model){
        model.getContaCorrenteCompensacoes().clear();
        model.getContaCorrenteCompensacoes().addAll(contaCorrenteCompensacoesCrae);
    }

    @Override
    public List<MovimentacaoCompensacao> verificaPossuiCompensacoesVinculadas(TcraeCar tcraeCar) {
        return movimentacaoCompensacaoBO.findByTcraeAndSituacaoTransacao(tcraeCar);

    }
    public TcraeCar findTcraeCarByNumeroRelatorio(String numeroTituloCotas) {
        return tcraeCarRepository.findTcraeCarByNumeroRelatorio(numeroTituloCotas);
    }

    private void excluirTransacaoMovimentacaoContaCorrente(TcraeCar model) {
        List<MovimentacaoCompensacao> movimentacoes = movimentacaoCompensacaoBO.findMovimentacoesExclusao(model);
        for (MovimentacaoCompensacao movimentacao :movimentacoes) {
            movimentacao.getTransacaoMovimentacaoCompensacao().
                    setSituacaoTransacaoMovimentacaoCompensacao(SituacaoTransacaoMovimentacaoCompensacao.CANCELADA);
            movimentacao.setSituacaoMovimentoCompensacao(SituacaoMovimentoCompensacao.CANCELADO);
            if(movimentacao.getContaCorrenteConpensacao() != null){
                movimentacao.getContaCorrenteConpensacao().setAtivo(false);
            }
            movimentacaoCompensacaoBO.save(movimentacao);
        }
    }

    @Override
    public void excluirTcrae(TcraeCar model, Pessoa loggedIn) {
        excluirTransacaoMovimentacaoContaCorrente(model);

        model.setSituacaoTcraeCar(SituacaoTcraeCar.EXCLUIDO);
        model.setPessoaExclusao(loggedIn);
        model.setDataHoraExclusao(new Date());

        removerMatriculasTcrae(model);
        if(validaSePodeResolverPendenciaDocumental(model)){
          carBO.resolvePendenciaCar(model.getCar(), TipoPendenciaProcessoAdministrativo.DOCUMENTAL_TCRAE);
        }
        carBO.alteraSituacaoPagamentoTcraeCasoNecessario(model);
        pendenciaFinanceiraTcraeCarBO.resolvePendenciaFinanceiraTcrae(model.getCar());
        verificaSeCarPendente(model.getCar());
        save(model);
    }

    private void verificaSeCarPendente(CAR car) {
        List<ProcessoAdministrativoPendencia> pendenciasAbertas = processoAdministrativoPendenciaBO
                .findAllByProcessoAdministrativoAndSituacao(car,
                        SituacaoPendencia.ABERTA);
        if(verificacoesPendenciaBO.verificaSeDeveFicarPendente(pendenciasAbertas)) {
            car.setSituacaoCar(SituacaoCar.PENDENTE);
            carBO.save(car);
            return;
        }
        car.setSituacaoCar(SituacaoCar.INSCRITO);
        carBO.save(car);
    }


    private boolean validaSePodeResolverPendenciaDocumental(TcraeCar model) {
        boolean possuiTcraeAtivo = true;
        if (model != null) {
            List<TcraeCar> tcraeCars = findAllByCARAndDiferenteDeSituacoes(model.getCar(),
                    EnumSet.of(SituacaoTcraeCar.EXCLUIDO, SituacaoTcraeCar.RECUSADO,
                            SituacaoTcraeCar.CANCELADO, SituacaoTcraeCar.VENCIDO));
            if (CollectionUtils.isNotEmpty(tcraeCars)) {
                for (TcraeCar tcraeCar : tcraeCars) {
                    if (tcraeCar.getId().equals(model.getId()) ) {
                       continue;
                    }
                    possuiTcraeAtivo = false;

                }
            }
        }
        return possuiTcraeAtivo;
    }

    private void removerMatriculasTcrae(TcraeCar model) {
        List<NumeroMatriculaCar> numeroMatriculasCars = numeroMatriculaCarBO.findNumeroMatriculasByTCRAECar(model);
        if (CollectionUtils.isNotEmpty(numeroMatriculasCars)) {
            numeroMatriculaCarBO.removeMatriculas(numeroMatriculasCars);
            model.getMatriculas().clear();
        }
    }

    @Override
    public List<CarAreaImovelTcrae> findGeoCarmsAreaTCRAE(TcraeCar model) {
        try {
            return new MicroServiceGeoCarAreaImovelTcraeClient().getFindbytcrae(model.getId());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void criaPendenciaDocumentacaoTCRAEEDeixaCarPendente(TcraeCar model, RazaoCompensacao razaoCompensacao) {
        List<ProcessoAdministrativoPendencia> processoAdministrativoPendencias = new ArrayList<>();
        ProcessoAdministrativoPendencia pendencia = new ProcessoAdministrativoPendencia();
        pendencia.setTitulo(razaoCompensacao.getTituloPendenciaDocumentalTCRAEByRazaoCompensacao(razaoCompensacao));
        pendencia.setTipo(TipoPendenciaProcessoAdministrativo.DOCUMENTAL_TCRAE);
        pendencia.setDescricao(razaoCompensacao.getDescricaoPendenciaDocumentalTCRAEByRazaoCompensacao(razaoCompensacao));
        pendencia.setSituacao(SituacaoPendencia.ABERTA);
        pendencia.setDataCriacao(new Date());
        pendencia.setProcessoAdministrativo(model.getCar());
        model.getCar().setSituacaoCar(SituacaoCar.PENDENTE);

        processoAdministrativoPendencias.add(pendencia);

        carBO.saveWithoutFlush(model.getCar());
        processoAdministrativoPendenciaBO.saveWithoutFlush(pendencia);
    }

    @Override
    public boolean validaTeporariedadeDeCompensacoes(TcraeCar model) {
        try {
            List<ContaCorrenteCompensacao> contas = contaCorrenteCompensacaoRepository.findByTcraeCARAndTipoCompensacao(
                    model,
                    EnumSet.of(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE));

            for (ContaCorrenteCompensacao conta : contas) {
                List<MovimentacaoCompensacao> movimentacoes = movimentacaoCompensacaoRepository
                        .findAllMovimentacoesByTemporariedadeMaiorQueTCRAE(conta, model.getPrazoVigenciaTCRAE());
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
    public boolean possuiMovimentacoesAtivasDeCRAE(TcraeCar model) {
        try {
            List<ContaCorrenteCompensacao> contas = contaCorrenteCompensacaoRepository.findByTcraeCARAndTipoCompensacao(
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
    public List<TcraeCar> findAllByCAR(CAR car) throws SGIException {
        return tcraeCarRepository.findAllByCAR(car);
    }

    @Override
    public List<TcraeCar> findAllByCARAndDiferenteDeSituacoes(CAR car, EnumSet<SituacaoTcraeCar> situacoes) throws SGIException {
        return tcraeCarRepository.findAllByCARAndDiferenteDeSituacoes(car, situacoes);
    }

    @Override
    public boolean contemBiomaPantanal(String geometry, Projecao projecaoGeorreferenciamento) throws Exception {
        if(ObjectUtil.allNotNull(geometry,projecaoGeorreferenciamento )) {

            br.gov.ms.imasul.siriema.domain.Bioma bio = new br.gov.ms.imasul.siriema.domain.Bioma(geometry, Integer.parseInt(projecaoGeorreferenciamento.getCodigo()));
            List<br.gov.ms.imasul.siriema.domain.Bioma> biomaList = new MicroServiceGeoBiomaClient().getIntersectionByBioma(bio);
            if(!CollectionUtils.isEmpty(biomaList)) {
                for (br.gov.ms.imasul.siriema.domain.Bioma bioGeo : biomaList) {
                    if (bioGeo.getCdLegenda().equals(biomaBO.getBiomaPantanal().getNome())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public List<br.gov.ms.imasul.siriema.domain.Bioma> getTcraeBiomas(String geometry, Projecao projecaoGeorreferenciamento) throws Exception {
        try {
            br.gov.ms.imasul.siriema.domain.Bioma bio = new br.gov.ms.imasul.siriema.domain.Bioma(geometry, Integer.parseInt(projecaoGeorreferenciamento.getCodigo()));
            List<br.gov.ms.imasul.siriema.domain.Bioma> biomaList = new MicroServiceGeoBiomaClient().getIntersectionByBioma(bio);

            if (CollectionUtils.isNotEmpty(biomaList)) {
                return biomaList;
            }
            return null;
        } catch (Exception e) {
            throw new SGIErrorException("Ocorreu um erro ao buscar biomas. ");
        }
    }

    @Override
    public void recusarTCRAE(TcraeCar tcraeCar, Pessoa tecnicoResponsavelRecusa, String motivoRecusaTCRAE,
                             List<TransacaoMovimentacaoCompensacao> transacoes) {
        try {
            Date dataAtual = new Date();
            tcraeCar.setDataRecusaAnaliseTcraeCar(dataAtual);
            tcraeCar.setSituacaoTcraeCar(SituacaoTcraeCar.RECUSADO);
            tcraeCar.setMotivoRecusaAnaliseTcraeCar(motivoRecusaTCRAE);
            tcraeCar.setTecnicoResponsavelRecusaTcraeCar(tecnicoResponsavelRecusa);
            save(tcraeCar);
            recusarProcessoAdministrativoDocumento(tcraeCar);
            if(CollectionUtils.isNotEmpty(transacoes)) {
                cancelarTransacoesTCRAE(tcraeCar, tecnicoResponsavelRecusa, motivoRecusaTCRAE, transacoes, dataAtual);
            }
        } catch (Exception e) {
            throw new SGIErrorException("Ocorreu um erro ao salvar recusa de proposta de TCRAE.");
        }
    }

    @Override
    public List<TransacaoMovimentacaoCompensacao> findTransacoesByTcraeCar(TcraeCar tcraeCar) {
        return transacaoMovimentacaoCompensacaoBO.findTransacoesByTcraeCar(tcraeCar);
    }

    @Override
    public boolean existeTcraeAguardandoDocumentacao(TcraeCar tcraeCar) {
        return tcraeCarRepository.findAllTcraeSituacao(tcraeCar).isEmpty();
    }

    private void cancelarTransacoesTCRAE(TcraeCar tcraeCar, Pessoa tecnicoResponsavelRecusa, String motivoRecusaTCRAE,
                                        List<TransacaoMovimentacaoCompensacao> transacoes, Date dataAtual) throws Exception {
        for(TransacaoMovimentacaoCompensacao transacao: transacoes) {
            transacao.setDataAceiteRecusa(dataAtual);
            transacao.setTecnicoResponsavelAceiteRecusaTransacao(tecnicoResponsavelRecusa);
            transacao.setSituacaoTransacaoMovimentacaoCompensacao(SituacaoTransacaoMovimentacaoCompensacao.CANCELADA);
            cancelarMovimentacoesTCRAE(transacao, dataAtual, tecnicoResponsavelRecusa, tcraeCar);
        }
    }

    private void cancelarMovimentacoesTCRAE(TransacaoMovimentacaoCompensacao transacao, Date dataAtual, Pessoa responsavelCancelamento,
                                           TcraeCar tcrae) throws Exception {
        List<MovimentacaoCompensacao> movimentacoes = movimentacaoCompensacaoBO.findAllMovimentacoesByTransacao(transacao);
        for (MovimentacaoCompensacao movimentacao: movimentacoes) {
            movimentacao.setDataCancelamento(dataAtual);
            movimentacao.setResponsavelCancelamento((PessoaFisica) responsavelCancelamento);
            movimentacao.setSituacaoMovimentoCompensacao(SituacaoMovimentoCompensacao.CANCELADO);
            movimentacao.setRazaoCancelamento(RazaoCancelamentoCompensacao.CANCELAMENTO_AUTOMATICO);
            movimentacao.setTransacaoMovimentacaoCompensacao(transacao);
            if(movimentacao.getContaCorrenteConpensacao() != null) {
                movimentacao.getContaCorrenteConpensacao().setTcraeCar(tcrae);
            }
        }
        movimentacaoCompensacaoBO.saveAll(movimentacoes);
    }

    private void recusarProcessoAdministrativoDocumento(TcraeCar tcrae) throws Exception {
        carBO.atualizaProcessoAdministrativoDocumentosByTcraeCAR(tcrae);
    }


    @Override
    public String buscaWktCrae(TcraeCar model) throws Exception {
        try {
            List<CarAreaImovelTcrae> carAreaImovelTcraeList = findGeoCarmsAreaTCRAE(model);
            if (CollectionUtils.isNotEmpty(carAreaImovelTcraeList)) {
                return String.valueOf(new GeoUtil().getGeometry(carAreaImovelTcraeList.get(0).getWkt()));
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException("Erro ao buscar as coordenadas do polígono do TCRAE para gerar o Título de cotas");
        }
        return null;
    }

    @Override
    public double somaAreaTCRAEByCAR(CAR car) throws SGIException {
        Double areaTotalTcrae = 0D;
        try {
            List<TcraeCar> listTcraeCar = findAllByCARAndDiferenteDeSituacoes(car, EnumSet.of(SituacaoTcraeCar.CANCELADO,
                    SituacaoTcraeCar.RECUSADO, SituacaoTcraeCar.EXCLUIDO));
            if (CollectionUtils.isNotEmpty(listTcraeCar)) {
                for (TcraeCar tcraeCar : listTcraeCar) {
                    areaTotalTcrae += tcraeCar.getArea();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException("Erro ao buscar as coordenadas do polígono do TCRAE para gerar o Título de cotas");
        }
        return areaTotalTcrae;
    }

    @Override
    public List<TcraeCar> findAllTCRAEsByFilters(Class<TcraeCar> clazz, Map<String, Object> filters,
                                                 QuerySorting sorting, QueryPaging paging) throws ClassNotFoundException {
        try {
            String sql = sqlDefaultTCRAEsByFilters();
            sql += addFilteredListTCRAEs(filters);
            sql += " Order By tcrae.numeroRelatorio";
            BaseQuery<TcraeCar> query = dao.<TcraeCar> runQuery(sql)
                        .setParam("situacoes", filters.get("situacoes"))
                        .setFirstResult(paging.getFirstResult())
                        .setMaxResults(paging.getMaxResults());
            return query.getResultList();
        } catch (SGIException e) {
            logger.error(e);
        }
        return null;
    }

    @Override
    public Long countAllTCRAEsByFilters(Map<String, Object> filters) throws SGIException {
        try {
            String sql = sqlCountDefaultTCRAEsByFilters();
            sql += addFilteredListTCRAEs(filters);
            BaseQuery<TcraeCar> query = dao.<TcraeCar> runQuery(sql)
                    .setParam("situacoes", filters.get("situacoes"));
            return Long.valueOf(String.valueOf(query.getSingleResult()));
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    private String sqlDefaultTCRAEsByFilters() {
        return "SELECT DISTINCT tcrae FROM TcraeCar tcrae" +
                " JOIN tcrae.car car" +
                " JOIN car.processoAdministrativoParticipes participe" +
                " WHERE car.numero IS NOT NULL" +
                " AND tcrae.situacaoTcraeCar IN :situacoes";
    }

    private String sqlCountDefaultTCRAEsByFilters() {
        return "SELECT COUNT(DISTINCT tcrae.id) FROM TcraeCar tcrae" +
                " JOIN tcrae.car car" +
                " JOIN car.processoAdministrativoParticipes participe" +
                " WHERE car.numero IS NOT NULL" +
                " AND tcrae.situacaoTcraeCar IN :situacoes";
    }

    private String addFilteredListTCRAEs(Map<String, Object> filters) {
        String sql = "";
        if(filters!=null) {
            for (Map.Entry<String, Object> filter : filters.entrySet()) {
                if (filter.getValue() != null && filter.getValue() != "") {
                    String attName = filter.getKey();
                    if (attName.equals("car.numero")) {
                        sql += " AND " + attName + " LIKE '%" + filter.getValue() + "'";
                    } else if (attName.equals("tcrae.numeroRelatorio")) {
                        sql += " AND " + attName + " = " + filter.getValue();
                    } else if (attName.equals("participe.pessoa.nomePessoa")) {
                        sql += " AND " + attName + " LIKE '%" + filter.getValue() + "%'";
                    } else if (attName.equals("participe.pessoa.numeroIdentificacao")) {
                        sql += " AND " + attName + " LIKE '%" + filter.getValue() + "%'";
                    } else {
                        continue;
                    }
                }
            }
        }
        return sql;
    }

    @Override
    public TcraeCar findTcraeCarByTransacaoMovimentacaoCompensacao(TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao) {
        return tcraeCarRepository.findTcraeCarByTransacaoMovimentacaoCompensacao(transacaoMovimentacaoCompensacao);
    }

    @Override
    public List<ProcessoAdministrativoBoleto> findBoletosByTcraeCarAndSituacoes(TcraeCar tcraeCar, EnumSet<SituacaoBoleto> situacoes) {
        return processoAdministrativoBoletoRepository.findBoletosByTcraeCarAndSituacoes(tcraeCar, situacoes);

    }

    @Override
    public List<ProcessoAdministrativoBoleto> findAllBySituacaoUltimoBoletoByTcraeCar(EnumSet<SituacaoBoleto> situacaoBoleto, TcraeCar tcraeCar) throws SGIException {
        return processoAdministrativoBoletoRepository.findAllBySituacaoUltimoBoletoByTcraeCar(situacaoBoleto, tcraeCar);
    }

    @Override
    public List<ProcessoAdministrativoBoleto> geraProcessosAdministrativosBoletosEGeraBoletoQuandoVencido(CAR car) throws SGIException {
        return verificaBoletoVencidoTcraeEGeraUmNovoBoleto(car);
    }

    @Override
    public List<ProcessoAdministrativoBoleto> verificaBoletoVencidoTcraeEGeraUmNovoBoleto(CAR car) {
        List<ProcessoAdministrativoBoleto> processoAdministrativoBoletos = new ArrayList<>();
        List<TcraeCar> tcraeCars = findAllByCARAndDiferenteDeSituacoes(car, EnumSet.of(SituacaoTcraeCar.CANCELADO,
                SituacaoTcraeCar.EXCLUIDO,
                SituacaoTcraeCar.VENCIDO,
                SituacaoTcraeCar.RECUSADO));
        if(CollectionUtils.isNotEmpty(tcraeCars)){
            for (TcraeCar tcraeCar : tcraeCars) {
                geradorCobrancaTcraeCarBO.gerarCobrancaBoletoTcrae(tcraeCar);
                super.save(tcraeCar);
                if(CollectionUtils.isNotEmpty(tcraeCar.getProcessoAdministrativoBoletosTcrae())){
                    processoAdministrativoBoletos.addAll(tcraeCar.getProcessoAdministrativoBoletosTcrae());
                }
            }

        }
        return processoAdministrativoBoletos;
    }

    @Override
    public void verificaBoletoVencidoEGeraUmNovoBoleto(List<ProcessoAdministrativoBoleto> boletosEmitidos) throws SGIException {
        for ( ProcessoAdministrativoBoleto boleto: boletosEmitidos ) {
            if (SituacaoBoleto.VENCIDO.equals(boleto.getBoleto().getSituacaoBoleto())) {
                verificaBoletoVencidoTcraeEGeraUmNovoBoleto(boleto.getTcraeCar().getCar());
            }
        }
    }

    @Override
    public List<TcraeCar> findAllTcraeCarAndSituacao(CAR model, EnumSet<SituacaoTcraeCar> situacaoesTcraeCar) {
        return tcraeCarRepository.findAllTcraeCarAndSituacao(model, situacaoesTcraeCar);
    }

    @Override
    public List<ContaCorrenteCompensacao> verificaSaldoTcraeNegativo(TcraeCar model, Map<ClasseAreaImovel, AreaImovel> feicoes) throws SGIException {
        List<ContaCorrenteCompensacao> contasTela = new ArrayList(); //contaCorrenteTCRAEBO.criaContaCorrenteCrae(feicoes.get(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE), model);
        possuiMovimentacaoCompensacaoPorContaCorrente(model, contasTela);
        return contasTela;
    }

    @Override
    public void possuiMovimentacaoCompensacaoPorContaCorrente(TcraeCar model, List<ContaCorrenteCompensacao> contasTela) {
        if(model.getId() != null && CollectionUtils.isNotEmpty(contasTela)) {
            for (ContaCorrenteCompensacao conta : contasTela) {
                Double saldoJaAlocadoPorBioma = contaCorrenteTCRAEBO.
                        saldoAlocadoPorContaCorrenteCompensacao(conta);
                if(conta.getSaldo() - saldoJaAlocadoPorBioma < 0){
                    throw new SGIWarnException("Atenção! " +
                            "A área da classe 144 informada Não é suficiente para atender as compensações já realizadas. " +
                            "Para realizar essa alteração, é necessário que a área do seu shape seja igual ou maior que a soma de todas as compensações já realizadas. " +
                            "Como alternativa, você pode solicitar o cancelamento de compensações até que o saldo seja suficiente.");
                }
            }
        }
    }

    @Override
    public CarAreaImovel convertWKT(CarAreaImovelTcrae carAreaImovelTcrae) throws Exception {
        try{
           CarAreaImovel carAreaImovel =  new MicroServiceGeoCarAreaImovelClient().convertGeometriaSirgas2000(carAreaImovelTcrae);
           return carAreaImovel;

        }catch (Exception e){
            throw new SGIException( "Ocorreu um erro ao converter WKT. Entre em contato com nosso suporte.", SGIException.Level.ERROR );
        }
    }
}
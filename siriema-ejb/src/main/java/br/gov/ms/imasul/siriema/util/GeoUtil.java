package br.gov.ms.imasul.siriema.util;

import br.com.nexen.florestal.webservice.ClienteSISLA;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.XContext;
import br.gov.ms.imasul.siriema.bo.ICorpoDaguaBO;
import br.gov.ms.imasul.siriema.client.*;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.domain.Bacia;
import br.gov.ms.imasul.siriema.domain.PontoInterferencia;
import br.gov.ms.imasul.siriema.domain.Wrapper.UnidadeConservacaoWrapper;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.model.CoordenadaDMS;
import br.gov.ms.imasul.siriema.webservice.IClienteSISLA;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import com.sun.xml.ws.fault.ServerSOAPFaultException;
import com.vividsolutions.jts.geom.*;
import com.vividsolutions.jts.io.ParseException;
import com.vividsolutions.jts.io.WKTReader;
import com.vividsolutions.jts.precision.GeometryPrecisionReducer;
import com.vividsolutions.jts.precision.SimpleGeometryPrecisionReducer;
import org.apache.commons.beanutils.PropertyUtils;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.codehaus.jettison.json.JSONException;
import org.geotools.coverage.grid.GridCoverage2D;
import org.geotools.coverage.grid.io.AbstractGridFormat;
import org.geotools.coverage.grid.io.OverviewPolicy;
import org.geotools.data.DataStore;
import org.geotools.data.DataStoreFinder;
import org.geotools.data.FeatureSource;
import org.geotools.data.directory.DirectoryDataStore;
import org.geotools.data.shapefile.ShapefileDataStoreFactory;
import org.geotools.factory.Hints;
import org.geotools.feature.FeatureCollection;
import org.geotools.feature.FeatureIterator;
import org.geotools.filter.AreaFunction;
import org.geotools.gce.geotiff.GeoTiffReader;
import org.geotools.geometry.DirectPosition2D;
import org.geotools.geometry.jts.JTS;
import org.geotools.referencing.CRS;
import org.opengis.coverage.PointOutsideCoverageException;
import org.opengis.feature.Feature;
import org.opengis.feature.Property;
import org.opengis.feature.simple.SimpleFeature;
import org.opengis.feature.simple.SimpleFeatureType;
import org.opengis.geometry.DirectPosition;
import org.opengis.geometry.MismatchedDimensionException;
import org.opengis.parameter.GeneralParameterValue;
import org.opengis.referencing.FactoryException;
import org.opengis.referencing.crs.CoordinateReferenceSystem;
import org.opengis.referencing.operation.MathTransform;
import org.opengis.referencing.operation.TransformException;

import javax.annotation.Resource;
import javax.ejb.EJB;
import javax.inject.Inject;
import javax.inject.Named;
import javax.persistence.EntityManager;
import javax.persistence.Persistence;
import javax.persistence.Query;
import javax.xml.soap.SOAPFault;
import java.io.*;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.nio.channels.FileChannel;
import java.text.DecimalFormat;
import java.text.Normalizer;
import java.text.NumberFormat;
import java.util.*;

/**
 * Essa classe é um utilitário para transformação do arquivo shape para string, assim como recuperação
 * de dados como área, perímetro...
 *
 * @author Isis do Val
 */

@Named
public class GeoUtil implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	private Logger log = Logger.getLogger(GeoUtil.class);

	public static final Integer SIRGAS_2000 = 4674;


	/**
	 * Converte o shapeFile informado em string.
	 *
	 * @return String
	 */

	@EJB
	private ICorpoDaguaBO corpoDaguaBO;
	@EJB
	private IClienteSISLA clienteSISLA;

	@Inject
	private ZipUtil zipUtil;

	@Resource(lookup = "java:app/data/uploads")
	private String path = null;

	@Resource(lookup = "java:app/data/uploadURLPath")
	private String uploadURLPath = null;

	private String shp, shx, dbf, prj;

	public ZipUtil getZipUtil() {
		return zipUtil;
	}

	public void setZipUtil(ZipUtil zipUtil) {
		this.zipUtil = zipUtil;
	}

	public String shapeFileToString() {
		this.copiaShxDbfParaShp(shp, shx, dbf, prj);
		String the_geom = "";


		try {

			File file = new File(shp);

			Map<String, URI> connect = new HashMap<String, URI>();
			connect.put("url", file.toURI());
			DataStore dataStore = DataStoreFinder.getDataStore(connect);
			String[] typeNames = dataStore.getTypeNames();
			String typeName = typeNames[0];
			FeatureSource<?, ?> featureSource = dataStore.getFeatureSource(typeName);
			FeatureCollection<?, ?> collection = featureSource.getFeatures();
			FeatureIterator<?> iterator = collection.features();

			while (iterator.hasNext()) {
				Feature feature = iterator.next();
				the_geom = getGeometryText(feature);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return the_geom;
	}

	@SuppressWarnings("deprecation")
	public String municipiosFromShapeFile(String shapeFileSHP) {
		String the_geom = "";

		try {
			File file = new File(shapeFileSHP);

			Map<String, URL> connect = new HashMap<String, URL>();
			connect.put("url", file.toURL());

			DataStore dataStore = DataStoreFinder.getDataStore(connect);
			String[] typeNames = dataStore.getTypeNames();
			String typeName = typeNames[0];

			FeatureSource<?, ?> featureSource = dataStore.getFeatureSource(typeName);
			FeatureCollection<?, ?> collection = featureSource.getFeatures();
			FeatureIterator<?> iterator = collection.features();


			while (iterator.hasNext()) {
				Feature feature = iterator.next();
				the_geom = getGeometryText(feature);
			}
			iterator.close();
			dataStore.dispose();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return the_geom;
	}

	public Double getAreaFromShapeFile(String shapeFile) {
		Double area = 0.0;
		try{
			Geometry geo = getGeometry(shapeFile);
			area = new AreaFunction().getArea(geo);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return area;
	}

	public Double getPerimeterFromShapeFile(String shapeFile) {
		Double perimetro = 0.0;
		try{
			Geometry geo = getGeometry(shapeFile);
			perimetro = new AreaFunction().getPerimeter(geo);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return perimetro;
	}

	public String getFileName(String file){
		StringTokenizer tk1 = new StringTokenizer(file, "{");
		tk1.nextToken();
		StringTokenizer nome = new StringTokenizer(tk1.nextToken(), "}");
		return nome.nextToken();
	}


	public String shapeFileToWKT(String shapeFile) throws IOException{
		String realPath = path.replace(uploadURLPath, "");
		File file = new File(realPath + shapeFile);

		return this.shapeFileToWKT(file);
	}

	@Deprecated
	public String shapeFileToWKT(String shp, String shx, String dbf) throws IOException, SGIException {
		//this.copiaShxDbfParaShp(shp, shx, dbf);
		String shapeWKT = "";
		try{
			String realPath = path.replace(uploadURLPath, "");
			File file = new File(realPath + shp);
			shapeWKT = this.shapeFileToWKT(file);
		} catch (Exception e){
			throw new SGIErrorException("Erro ao carregar shape file, favor verificar se os arquivos anexados estão corretos.");
		}
		return shapeWKT;
	}

	@SuppressWarnings("deprecation")
	public String shapeFileToWKT(File file) throws IOException{
		Map<String, URL> connect = new HashMap<String, URL>();
		connect.put("url", file.toURL());
		DataStore dataStore = DataStoreFinder.getDataStore(connect);
		String[] typeNames = dataStore.getTypeNames();
		String typeName = typeNames[0];
		FeatureSource<SimpleFeatureType, SimpleFeature> featureSource = dataStore.getFeatureSource(typeName);
		FeatureCollection<SimpleFeatureType, SimpleFeature> collection = featureSource.getFeatures();
		FeatureIterator<SimpleFeature> iterator = collection.features();

		String the_geom = "";
		if (iterator.hasNext()){
			Feature feature = iterator.next();
			the_geom = getGeometryText(feature);
			the_geom = normalizaWKT(the_geom);
		}
		iterator.close();
		dataStore.dispose();

		return the_geom;
	}


	/**
	 * Método utilitário que retira o espaço entre o tipo do the_geom e as suas coordenadas,
	 * se isso não for feito o web br.gov.ms.imasul.siriema.service do SISLA retorna erro.
	 *
	 * @param the_geom
	 * @return
	 *
	 * @author jkuhnen
	 */
	public String normalizaWKT(String the_geom){
		StringBuilder sb = new StringBuilder(the_geom);
		sb.deleteCharAt(the_geom.indexOf(" ("));
		return sb.toString();
	}

	/**
	 * Valida se os shapefiles estão com a extensão passada no parametro.
	 * @param extensao -  "dbf", "shp" ou "shx"
	 * @param shapefiles - arquivos recebidos por upload
	 * @return
	 *
	 * @author jkuhnen
	 */
	public Boolean ehShapeValido(String extensao, String... shapefiles){
		for(String item : shapefiles){
			StringTokenizer tk = new StringTokenizer(this.getFileName(item), ".");
			tk.nextToken();
			if (!tk.nextToken().equals(extensao)){
				return false;
			}
		}
		return true;
	}

	/**
	 *
	 * @param arquivoSHP
	 * @param arquivoDBF
	 * @param atributoSHP
	 * @param atributoDBF
	 * @param facadeContext
	 */
	public void tratarArquivosShape( String arquivoSHP, String arquivoDBF, String arquivoSHX, String atributoSHP, String atributoDBF, String atributoSHX, XFacadeContext facadeContext ) {
		// ** RETIRANDO O ACENTOS DO NOME DO ARQUIVO .SHP*//*
		File fileSHP = new File( XContext.getRealUploadedPath( arquivoSHP ) );
		String novoArquivoSHP = AcentoUtil.RemoveAcento( arquivoSHP );
		fileSHP.renameTo( new File( XContext.getRealUploadedPath( novoArquivoSHP ) ) );
		facadeContext.getFields().remove( atributoSHP );
		facadeContext.getFields().put( atributoSHP, novoArquivoSHP );

		// ** RENOMEANDO O NOME DO ARQUIVO DBF PARA O MESMO DO SHP*//*
		StringTokenizer nomeSHP = new StringTokenizer( novoArquivoSHP, "}" );
		String nomeDBF = nomeSHP.nextToken() + "}.dbf";
		File file = new File( XContext.getRealUploadedPath( arquivoDBF ) );
		file.renameTo( new File( XContext.getRealUploadedPath( nomeDBF ) ) );
		facadeContext.getFields().remove( atributoDBF );
		facadeContext.getFields().put( atributoDBF, nomeDBF );

		// ** RENOMEANDO O NOME DO ARQUIVO DBF PARA O MESMO DO SHP*//*
		nomeSHP = null;
		nomeSHP = new StringTokenizer( novoArquivoSHP, "}" );
		String nomeSHX = nomeSHP.nextToken() + "}.shx";
		File fileSHX = new File( XContext.getRealUploadedPath( arquivoSHX ) );
		fileSHX.renameTo( new File( XContext.getRealUploadedPath( nomeSHX ) ) );
		facadeContext.getFields().remove( atributoSHX );
		facadeContext.getFields().put( atributoSHX, nomeSHX );

	}

	@SuppressWarnings("deprecation")
	public List<Feature> getFeatureIterator(File file) throws IOException{
		Map<String, Serializable> connect = new HashMap<String, Serializable>();
		connect.put("url", file.toURL());

		DataStore dataStore = DataStoreFinder.getDataStore(connect);
		String[] typeNames = dataStore.getTypeNames();
		String typeName = typeNames[0];
		FeatureSource<SimpleFeatureType, SimpleFeature> featureSource = dataStore.getFeatureSource(typeName);
		FeatureCollection<SimpleFeatureType, SimpleFeature> collection = featureSource.getFeatures();

		List<Feature> features = new ArrayList<Feature>();

		FeatureIterator<SimpleFeature> iterator = collection.features();
		while(iterator.hasNext()){
			features.add(iterator.next());
		}
		iterator.close();
		dataStore.dispose();

		return features;
	}

	public DataStore getZipDataStore(File file) throws IOException{
		String zipDir = zipUtil.extract(file, true);
		File dir = new File(zipDir);
		Map<String, Serializable> connect = new HashMap<String, Serializable>();
		connect.put("url", dir.toURI().toURL());

		DataStore dataStore = new DirectoryDataStore(dir, new ShapefileDataStoreFactory.ShpFileStoreFactory(new ShapefileDataStoreFactory(), connect));
		return dataStore;
	}

	public List<Feature> listFeatures(DataStore dataStore) throws IOException{
		List<Feature> features = new ArrayList<Feature>();
		try {
			String[] typeNames = dataStore.getTypeNames();
			for (int i = 0; i < typeNames.length; i++) {
				String typeName = typeNames[i];
				FeatureSource<SimpleFeatureType, SimpleFeature> featureSource = dataStore.getFeatureSource(typeName);
				FeatureIterator<SimpleFeature> iterator = featureSource.getFeatures().features();
				while(iterator.hasNext()){
					features.add(iterator.next());
				}
				iterator.close();
			}
		} finally {
			dataStore.dispose();
		}
		return features;
	}

	/*
	 *
	 * MÉTODOS PONTO MONITORAMENTO
	 *
	 */

	/**
	 *
	 * @param id ID do Ponto de Monitoramento a ser removido.
	 * @return
	 * @throws SGIErrorException
	 */
	public boolean removerPontoMonitoramento(Integer id) throws  Exception{

		try {
			return new MicroServiceGeoPontoMonitoramentoClient().deletePonto(id);
		} catch (IOException e) {
			throw new SGIErrorException("Não foi possível remover Ponto de Monitoramento no SISLA! " + e.getMessage());
		}
	}

	/**
	 *
	 * @param ativo boolean indicando se o Ponto de Monitoramento deve ser cadastrado como ativo ou inativo
	 * @param projecao Projeção do Ponto de Monitoramento
	 * @param latitude Latitude no formato -54°37'32.0"
	 * @param longitude Longitude no formato -20°49'49.0"
	 * @param numero Número gerado do Ponto de Monitoramento
	 * @param codigoImasul CódigÓRGÃO AMBIENTAL do Ponto de Monitoramento
	 * @param tipoSistemaId ID do Tipo de Sistema
	 * @return Retorna ID do Ponto de Monitoramento inserido no SISLA
	 * @throws SGIErrorException
	 */
	public Integer inserirPontoMonitoramento(boolean ativo, Integer projecao, String latitude, String longitude, String numero, String codigoImasul, Integer tipoSistemaId) throws SGIErrorException{
		try {
			if(tipoSistemaId == null)
				throw new SGIErrorException("Erro durante inserção do Ponto de Monitoramento. O Tipo de Sistema deve ser fornecido.");
			if(numero == null || numero.isEmpty())
				throw new SGIErrorException("Erro durante inserção do Ponto de Monitoramento. O Número deve ser fornecido.");
			String latitudeMin = latitude.replace("°", " ");
			latitudeMin = latitudeMin.replace("'", " ");
			latitudeMin = latitudeMin.replace("\"", "");

			String longitudeMin = longitude.replace("°", " ");
			longitudeMin = longitudeMin.replace("'", " ");
			longitudeMin = longitudeMin.replace("\"", "");

			longitude = segundoDecimalToGrauDecimal(longitude).toString();
			latitude = segundoDecimalToGrauDecimal(latitude).toString();
			String shapeWKT = "POINT(" + longitude + " " + latitude + ")";
			PontoMonitoramento pontoMonitoramento = new PontoMonitoramento(  null, shapeWKT,
					projecao, null,
					numero, ativo, codigoImasul,
					tipoSistemaId,latitudeMin,
					longitudeMin );
			try {
				return new MicroServiceGeoPontoMonitoramentoClient().savePontoMonitoramento( pontoMonitoramento );
			} catch (Exception e) {
				throw new SGIErrorException("Não foi possível inserir Ponto de Monitoramento no SISLA! " + e.getMessage());
			}
		} catch (SGIException e) {
			throw new SGIErrorException("Não foi possível inserir Ponto de Monitoramento no SISLA! " + e.getMessage());
		}
	}

	/**
	 *
	 * @param latGrau
	 * @param latMin
	 * @param latSeg
	 * @param longGrau
	 * @param longMin
	 * @param longSeg
	 * @param codigoProjecao Código da projeção
	 * @param margemErro Margem de erro (em metros)
	 * @return Retorna uma Lista de Integers com os pontos de monitoramento encontrados.
	 * @throws SGIErrorException
	 */
	public List<Integer> pesquisaPontosMonitoramentoPorCoordenada(String latGrau, String latMin, String latSeg, String longGrau, String longMin, String longSeg, Integer codigoProjecao, Integer margemErro) throws SGIErrorException{
		if(latGrau == null || latMin == null || latSeg == null)
			throw new SGIErrorException("Erro durante pesquisa de Pontos de Monitoramento por Coordenadas. Latitude deve ser informada.");
		if(latGrau == null || latMin == null || latSeg == null || longGrau == null || longMin == null || longSeg == null)
			throw new SGIErrorException("Erro durante pesquisa de Pontos de Monitoramento por Coordenadas. Longitude deve ser informada.");

		String latitude = segundoDecimalToGrauDecimal(latGrau, latMin, latSeg).toString();
		String longitude = segundoDecimalToGrauDecimal(longGrau, longMin, longSeg).toString();

		return pesquisaPontosMonitoramentoPorCoordenada(latitude, longitude, codigoProjecao, margemErro);
	}

	/**
	 *
	 * @param latitude Latitude da Coordenada (Formato -20.83028)
	 * @param longitude Longitude da Coordenada (Formato -54.62556)
	 * @param codigoProjecao Código da projeção
	 * @param margemErro Margem de erro (em metros)
	 * @return Retorna uma Lista de Integers com os pontos de monitoramento encontrados.
	 * @throws SGIErrorException
	 */
	public List<Integer> pesquisaPontosMonitoramentoPorCoordenada(String latitude, String longitude, Integer codigoProjecao, Integer margemErro) throws SGIErrorException{
		if(latitude.isEmpty())
			throw new SGIErrorException("Erro durante pesquisa de Pontos de Monitoramento por Coordenadas. Latitude deve ser informada.");
		if(longitude.isEmpty())
			throw new SGIErrorException("Erro durante pesquisa de Pontos de Monitoramento por Coordenadas. Longitude deve ser informada.");

		String shapeWKT = "POINT (" + longitude + " " + latitude + ")";
		return pesquisaPontosMonitoramentoPorCoordenada(shapeWKT, codigoProjecao, margemErro);
	}

	/**
	 * @param shapeWKT Coordenada em WKT
	 * @param codigoProjecao Código da projeção
	 * @param margemErro Margem de erro (em metros)
	 * @return Retorna uma Lista de Integers com os pontos de monitoramento encontrados.
	 * @throws SGIErrorException
	 */
	public List<Integer> pesquisaPontosMonitoramentoPorCoordenada(String shapeWKT, Integer codigoProjecao, Integer margemErro) throws SGIErrorException{
		if(shapeWKT.isEmpty())
			throw new SGIErrorException("Erro durante pesquisa de Pontos de Monitoramento por Coordenadas. WKT deve ser informado.");
		if(codigoProjecao == null)
			throw new SGIErrorException("Erro durante pesquisa de Pontos de Monitoramento por Coordenadas. Projeção deve ser informada.");
		if(margemErro == null)
			throw new SGIErrorException("Erro durante pesquisa de Pontos de Monitoramento por Coordenadas. Margem de erro deve ser informada.");
		PontoMonitoramento pontoMonitoramento = new PontoMonitoramento(  null, shapeWKT,
				codigoProjecao, margemErro,
				null, null, null,
				null,null,
				null );
		List<Integer> pontosMoni = new ArrayList<>();
		try {
			List<PontoMonitoramento> pontoMonitoramentos = new MicroServiceGeoPontoMonitoramentoClient().findPontosByCordenadas( pontoMonitoramento);
			for ( PontoMonitoramento monitoramento : pontoMonitoramentos ) {
				pontosMoni.add(monitoramento.getId());
			}
		} catch (Exception e) {
			throw new SGIErrorException("Erro durante pesquisa de Pontos de Monitoramento");
		}
		return pontosMoni;
	}

	/**
	 * Método para a pesquisa de pontos de monitoramento a partir de corpos d'água
	 * @param corposDagua Corpos D'água onde os pontos de monitoramento devem ser pesquisados
	 * @param margemErro Margem de erro (em metros)
	 * @return Retorna uma lista de Integers com os pontos de monitoramento encontrados.
	 * @throws SGIErrorException
	 */
	public List<Integer> pesquisaPontoMonitoramentoPorCorposDagua(List<Integer> corposDagua, Integer margemErro) throws SGIErrorException{
		if(margemErro == null || margemErro < 0)
			margemErro = 0;
		List<Integer> pontosMoni = new ArrayList<>();
		String idCorpos = "";
		List<Integer> pontosCorpoDagua = new ArrayList<>();

		for(Integer i=0;i<corposDagua.size();i++){
			if(i != 0)
				idCorpos += ",";
			idCorpos += corposDagua.get(i);
		}

		try {
			List<PontoMonitoramento> pontoMonitoramentos = new MicroServiceGeoPontoMonitoramentoClient().findPontosPorCorposDagua(idCorpos, margemErro);
			for ( PontoMonitoramento monitoramento : pontoMonitoramentos ) {
				pontosMoni.add(monitoramento.getId());
			}
		} catch (Exception e) {
			throw new SGIErrorException("Erro durante pesquisa de Pontos de Monitoramento por Corpo D'água");
		}
		return pontosMoni;
	}

	/*
	 *
	 * MÉTODOS PARA BUSCA DO CORPO D'ÁGUA
	 *
	 */

	/**
	 * Método para remover o Corpo D'água a partir do ID
	 * @param idCorpoDagua ID do Corpo D'água do SISAMA
	 * @param gid ID do Corpo D'água do SISLA (geometry do SISAMA)
	 * @return Retorna 1 ok, 0 false
	 * @throws SGIException
	 */
	public Integer removerCorpoDagua(Integer idCorpoDagua, Integer gid) throws Exception {
		Bacia bacia = new Bacia();
		bacia.setId(gid);
		bacia.setIdBacia(idCorpoDagua);
		Integer atualizado=null;
		try {
			atualizado = new MicroServiceGeoBaciaClient().alteraSituacaoBacia(bacia);
			if(atualizado != null && atualizado > 0){
				new MicroServiceGeoBaciaClient().deleteBacia(idCorpoDagua, gid);
			}
		} catch (Exception e) {
			throw new Exception(e);
		}

		return atualizado;
	}
	/**
	 * Método para inserir corpo d'água a partir do WKT
	 * @param bacia ID do Corpo D'água do SISAMA
	 * @return Retorna o gid (id do corpo d'água cadastrado no SISLA)
	 * @throws SGIErrorException
	 */
	public Integer insereCorpoDagua( Bacia bacia) throws Exception,SGIException {
		if(bacia.getIdBacia() == null)
			throw new SGIErrorException("Id do Corpo D'água inválido.");
		if(bacia.getProjecao() == null)
			throw new SGIErrorException("Projeção inválida.");
		if(bacia.getWkt() == null || bacia.getWkt().isEmpty())
			throw new SGIErrorException("WKT inválido.");

		try {
			return new MicroServiceGeoBaciaClient().saveBacia( bacia );
		} catch (Exception e) {
			throw new Exception(e);
		}
	}

	/**
	 * Método para busca de corpos d'água a partir da Projeção e dos Shapefiles
	 * @param projecaoLocalizacaoPonto Projeção do Corpo D'água
	 * @param shp Shapefile SHP
	 * @param shx Shapefile SHX
	 * @param dbf Shapefile DBF
	 * @param recuperaBaciaSubBacia boolean indicando se deve recuperar corpos d'água do tipo bacia e sub-bacia
	 * @return List<CorpoDagua> Retorna uma lista de corpos d'água encontrados
	 * @throws SGIErrorException
	 */
	public List<CorpoDagua> buscarCorposDagua(Projecao projecaoLocalizacaoPonto, String shp, String shx, String dbf, boolean recuperaBaciaSubBacia) throws  Exception{
		this.copiaShxDbfParaShp(shp, shx, dbf);
		String shapeWKT = "";
		try{
			shapeWKT = this.shapeFileToWKT(shp);
		} catch (Exception e){
			throw new SGIErrorException("Erro ao carregar shape file.");
		}
		return this.buscarCorposDagua(projecaoLocalizacaoPonto, shapeWKT, recuperaBaciaSubBacia);
	}

	/**
	 * Método para busca de corpos d'água a partir da Projeção e da latitude e longitude
	 * @param projecaoLocalizacaoPonto Projeção do Corpo D'água
	 * @param latGrau Grau da Latitude (Integer)
	 * @param latMinuto Minuto da Latitude (Integer)
	 * @param latSegundo Segundo da Latitude (Double)
	 * @param longGrau Grau da Longitude (Integer)
	 * @param longMinuto Minuto da Longitude (Integer)
	 * @param longSegundo Segundo da Longitude (Double)
	 * @param recuperaBaciaSubBacia boolean indicando se deve recuperar corpos d'água do tipo bacia e sub-bacia
	 * @return List<CorpoDagua> Retorna uma lista de corpos d'água encontrados
	 * @throws SGIErrorException
	 */
	public List<CorpoDagua> buscarCorposDagua(Projecao projecaoLocalizacaoPonto, Integer latGrau, Integer latMinuto, Double latSegundo, Integer longGrau, Integer longMinuto, Double longSegundo, boolean recuperaBaciaSubBacia) throws Exception{
		String latitude = segundoDecimalToGrauDecimal(latGrau, latMinuto, latSegundo).toString();
		String longitude = segundoDecimalToGrauDecimal(longGrau, longMinuto, longSegundo).toString();
		return this.buscarCorposDagua(projecaoLocalizacaoPonto, latitude, longitude, recuperaBaciaSubBacia);
	}

	public List<CorpoDagua> buscarCorposDagua(CoordenadaDMS coordenada) throws Exception{
		String latitude = segundoDecimalToGrauDecimal(
				coordenada.getLatGrau(),
				coordenada.getLatMin(),
				coordenada.getLatSeg().doubleValue()).toString();
		String longitude = segundoDecimalToGrauDecimal(
				coordenada.getLongGrau(),
				coordenada.getLongMin(),
				coordenada.getLongSeg().doubleValue()).toString();

		return this.buscarCorposDagua(coordenada.getProjecao(), latitude, longitude, false);
	}

	/**
	 * Método para busca de corpos d'água a partir da latitude e longitude
	 * @param projecaoLocalizacaoPonto Projeção do Corpo D'água
	 * @param latitude Latitude do Corpo D'água (String)
	 * @param longitude Longitude do Corpo D'água (String)
	 * @param recuperaBaciaSubBacia boolean indicando se deve recuperar corpos d'água do tipo bacia e sub-bacia
	 * @return List<CorpoDagua> Retorna uma lista de corpos d'água encontrados
	 * @throws SGIErrorException
	 */
	public List<CorpoDagua> buscarCorposDagua(Projecao projecaoLocalizacaoPonto, String latitude, String longitude, boolean recuperaBaciaSubBacia) throws  Exception{
		String shapeWKT = "POINT(" + longitude + " " + latitude + ")";
		return this.buscarCorposDagua(projecaoLocalizacaoPonto, shapeWKT, recuperaBaciaSubBacia);
	}

	/**
	 * Método para busca de corpos d'água a partir do WKT
	 * @param projecaoLocalizacaoPonto Projeção do Corpo D'água
	 * @param shapeWKT String WKT
	 * @param recuperaBaciaSubBacia boolean indicando se deve recuperar corpos d'água do tipo bacia e sub-bacia
	 * @return List<CorpoDagua> Retorna uma lista de corpos d'água encontrados
	 * @throws SGIErrorException
	 */
	public List<CorpoDagua> buscarCorposDagua(Projecao projecaoLocalizacaoPonto, String shapeWKT, boolean recuperaBaciaSubBacia) throws  Exception{
		//Recuperando ids dos corpos d'água pelo webservice
		List<Integer> idsCorpoDagua = new ArrayList<>(  );
		List<CorpoDagua> corposDagua = null;
		List<Integer> bacias=null;
		try {
			bacias = new MicroServiceGeoBaciaClient().recuperarBaciaWkt(shapeWKT, Integer.parseInt(projecaoLocalizacaoPonto.getCodigo()));
			for (Integer bacia : bacias ) {
				idsCorpoDagua.add(bacia);
			}
		} catch (Exception e) {
			throw new SGIErrorException("Corpo D'água não localizado.");
		}

		if(idsCorpoDagua != null && idsCorpoDagua.size() > 0){
			//Buscando corpos d'água
			if(recuperaBaciaSubBacia == false)
				corposDagua = corpoDaguaBO.findNotBaciaSubBaciaByIds(idsCorpoDagua);
			else
				corposDagua = corpoDaguaBO.findByIds(idsCorpoDagua);
		}
		if(corposDagua == null || corposDagua.size() < 1){
			throw new SGIErrorException("Corpo D'água não localizado.");
		}
		return corposDagua;
	}

	/**
	 * Busca o CorpoDagua mais próximo na base de rios do Sisla (ambiental_rio) pela coordenada do ponto de interferencia passada
	 * como parâmetro.
	 * @param coordenada
	 * @return
	 */
	public CorpoDagua buscarCorpoDagua(CoordenadaDMS coordenada) {

		EntityManager emGis = Persistence.createEntityManagerFactory("siriemaGis").createEntityManager();

		String latitude = segundoDecimalToGrauDecimal(
				coordenada.getLatGrau(),
				coordenada.getLatMin(),
				coordenada.getLatSeg().doubleValue()).toString();
		String longitude = segundoDecimalToGrauDecimal(
				coordenada.getLongGrau(),
				coordenada.getLongMin(),
				coordenada.getLongSeg().doubleValue()).toString();

		String projecao = coordenada.getProjecao().getCodigo();

		String shapePontoWKT = "POINT(" + longitude + " " + latitude + ")";

		// Consulta no Sisla para determinar os trechos de rios que estão a uma distancia
		// menor que 0.01 do ponto e os trechos que interceptam o ponto
		String sql = "SELECT t1.gid, st_asText(the_geom) as the_geom FROM hidrico.ambiental_rio t1 WHERE "+
				"	   ("+
				"	ST_Within("+
				"	st_transform("+
				"	ST_GeomFromText('"+ shapePontoWKT +"',"+projecao+") "+
				"	,4674"+
				"	),"+
				"	t1.the_geom ) "+
				" OR ST_Distance ( "+
				"	st_transform( "+
				"	ST_GeomFromText('"+ shapePontoWKT +"',"+projecao+") "+
				"   ,4674),  "+
				"   t1.the_geom ) "+
				"	 < 0.01 "+
				") "+
				" ORDER BY "+
				"	ST_Distance ( "+
				"		st_transform( "+
				"	ST_GeomFromText('"+ shapePontoWKT +"',"+projecao+") "+
				"			,4674 "+
				"		), "+
				" 		t1.the_geom "+
				") ASC";

		Query query = emGis.createNativeQuery(sql);
		List<Object[]> rios =  query.getResultList();
		Double menorDistanciaAtual = 1000d;
		Double distanciaPontoTrechoRio;
		String theGeomMenorDistancia="";
		String the_geom;
		Integer gidMenorDistancia=null;
		// Achar o trecho de rio com menor distância do ponto dentre os encontrados na consulta anterior
		for (Object[] rio : rios) {
			the_geom =   (String)rio[1];
			distanciaPontoTrechoRio=calculaDistanciaPonto(the_geom,shapePontoWKT,projecao,emGis);
			if(distanciaPontoTrechoRio<menorDistanciaAtual){
				gidMenorDistancia = (Integer)rio[0];
				menorDistanciaAtual =distanciaPontoTrechoRio;
				theGeomMenorDistancia=the_geom;
			}
			System.out.println("the_geom rio novo: " + the_geom);
		}
		System.out.println("Trecho de rio com menor distancia: " + theGeomMenorDistancia);

		CorpoDagua corpoDagua = corpoDaguaBO.findByGeometryId(gidMenorDistancia);
		return corpoDagua;
	}

	/**
	 * Calcula distância entre um Multiline String (ex: trecho de rio) e um ponto (ex: ponto de interferencia)
	 * @param the_geom Multiline String
	 * @param shapeWKT Ponto
	 * @param projecaoPonto
	 * @param em Entity manager para o banco de dados do Sisla
	 * @return
	 * @throws Exception
	 */
	private Double calculaDistanciaPonto(String the_geom, String shapeWKT,String projecaoPonto, EntityManager em) {
		//  Projeção é 4674 pois a tabela de ambiental_rio foi convertida para essa projeção
		String sql = "select  ST_Distance ( "+
				"	st_transform( "+
				"	ST_GeomFromText('"+ shapeWKT +"',"+projecaoPonto+") "+
				"   ,4674),  "+
				"ST_GeomFromText('"+the_geom+"',4674 )) as dist";
		Query query = em.createNativeQuery(sql);
		Double distancia = (Double)query.getSingleResult();
		return distancia;
	}

	/**
	 * Método para busca de sub-bacias a partir da coordenada
	 * @param coordenada Coordenada do ponto
	 * @return CorpoDagua Retorna a sub-bacia encontrada
	 * @throws SGIErrorException
	 */
	public CorpoDagua findSubBacia(CoordenadaDMS coordenada) throws SGIException{
		String latitude = segundoDecimalToGrauDecimal(
				coordenada.getLatGrau(),
				coordenada.getLatMin(),
				coordenada.getLatSeg().doubleValue()).toString();
		String longitude = segundoDecimalToGrauDecimal(
				coordenada.getLongGrau(),
				coordenada.getLongMin(),
				coordenada.getLongSeg().doubleValue()).toString();

		return this.findSubBacia(coordenada.getProjecao(), latitude, longitude);
	}

	/**
	 * Método para busca de sub-bacias a partir da latitude e longitude
	 * @param projecao Projeção do ponto
	 * @param latitude Latitude do ponto (String)
	 * @param longitude Longitude do ponto (String)
	 * @return CorpoDagua Retorna a sub-bacia encontrada
	 * @throws SGIErrorException
	 */
	public CorpoDagua findSubBacia(Projecao projecao, String latitude, String longitude) throws SGIException{
		String shapeWKT = "POINT(" + longitude + " " + latitude + ")";
		return this.findSubBacia(projecao, shapeWKT);
	}

	/**
	 * Método para busca de sub-bacias a partir do WKT e projeção fornecida
	 * @param projecao Projeção do ponto
	 * @param shapeWKT String WKT
	 * @return CorpoDagua Retorna a sub-bacia encontrada
	 * @throws SGIErrorException
	 */
	public CorpoDagua findSubBacia(Projecao projecao, String shapeWKT) throws SGIException{
		//Recuperando ids dos corpos d'água pelo webservice
		List<Integer> idsCorpoDagua = new ArrayList<>();
		List<CorpoDagua> corposDagua = null;
		List<Integer> bacias=null;
		try {
			bacias = new MicroServiceGeoBaciaClient().recuperarBaciaWkt(shapeWKT, Integer.parseInt(projecao.getCodigo()));
			for (Integer bacia : bacias ) {
				idsCorpoDagua.add(bacia);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		if(idsCorpoDagua != null && idsCorpoDagua.size() > 0){
			//Buscando sub-bacias
			corposDagua = corpoDaguaBO.findSubBaciaById(idsCorpoDagua);
		}
		if(corposDagua == null || corposDagua.size() < 1){
			return null;
		}
		return corposDagua.get(0);
	}

	public Integer inserirAproximacao(Integer id, Integer numero) throws SGIErrorException{
		try {
			return clienteSISLA.inserirAproximacao(id, numero);
		} catch (SGIException e) {
			log.error("Não foi possível inserir aproximação " + id + " no SISLA! " + e.getMessage());
			throw new SGIErrorException("Não foi possível inserir aproximação.");
		}
	}

	public Integer removerAproximacao(Integer id) throws SGIErrorException{
		try {
			return clienteSISLA.removerAproximacao(id);
		} catch (SGIException e) {
			log.error("Não foi possível remover aproximação " + id + " no SISLA! " + e.getMessage());
			throw new SGIErrorException("Não foi possível remover aproximação.");
		}
	}

	/*
	 *
	 * MÉTODOS PARA MANIPULAÇÃO DE APROXIMAÇÃO
	 *
	 */

	public Integer inserirZonaEcologicaEconomica(String shapeFileSHP, String shapeFileSHX, String shapeFileDBF, String projecao, Integer id, String sigla, String nome, Double areaTotal, Integer aproximacaoId, String municipios) throws SGIErrorException{
		try {
			String wkt = shapeFileToWKT(shapeFileSHP, shapeFileSHX, shapeFileDBF);
			return clienteSISLA.inserirZonaEcologicaEconomica(Integer.parseInt(projecao), wkt, id, sigla, nome, areaTotal, aproximacaoId, municipios);
		} catch (Exception e) {
			log.error("Não foi possível inserir a Zona Ecológica Econômica ["+id+"]na Base de dados Georreferenciada. "+ e.getMessage());
			throw new SGIErrorException("Não foi possível inserir a Zona Ecológica Econômica na Base de dados Georreferenciada.");
		}
	}

	public Integer removerZonaEcologicaEconomica(Integer id) throws SGIErrorException{
		try {
			return clienteSISLA.removerZonaEcologicaEconomica(id);
		} catch (SGIException e) {
			log.error("Não foi possível remover a Zona Ecológica Econômica " + id + " da Base de dados Georreferenciada. " + e.getMessage());
			throw new SGIErrorException("Não foi possível remover a Zona Ecológica Econômica da Base de dados Georreferenciada.");
		}
	}

	/*
	 *
	 * MÉTODOS PARA MANIPULAÇÃO DE POTENCIAL CORREDOR BIODIVERSIDADE
	 *
	 */

	public Integer inserirPotencialCorredorBiodiversidade(String shapeFileSHP, String shapeFileSHX, String shapeFileDBF, String projecao, Integer id, String nome, Integer aproximacaoId, String municipios) throws SGIErrorException{
		try {
			String wkt = shapeFileToWKT(shapeFileSHP, shapeFileSHX, shapeFileDBF);
			return clienteSISLA.inserirPotencialCorredorBiodiversidade(Integer.parseInt(projecao), wkt, id, nome, aproximacaoId, municipios);
		} catch (Exception e) {
			log.error("Não foi possível inserir potencial corredor de biodiversidade " + id + " no SISLA! " + e.getMessage());
			throw new SGIErrorException("Não foi possível inserir potencial corredor de biodiversidade.");
		}
	}

	public Integer removerPotencialCorredorBiodiversidade(Integer id) throws SGIErrorException{
		try {
			return clienteSISLA.removerPotencialCorredorBiodiversidade(id);
		} catch (SGIException e) {
			log.error("Não foi possível remover potencial corredor de biodiversidade " + id + " no SISLA! " + e.getMessage());
			throw new SGIErrorException("Não foi possível remover potencial corredor de biodiversidade.");
		}
	}

	/*
	 *
	 * MÉTODOS PARA MANIPULAÇÃO DE ARCO EXPANSAO
	 *
	 */

	public Integer inserirArcoExpansao(String shapeFileSHP, String shapeFileSHX, String shapeFileDBF, String projecao, Integer id, String sigla, String nome, Integer aproximacaoId, String municipios) throws SGIErrorException{
		try {
			String wkt = shapeFileToWKT(shapeFileSHP, shapeFileSHX, shapeFileDBF);
			return clienteSISLA.inserirArcoExpansao(Integer.parseInt(projecao), wkt, id, sigla, nome, aproximacaoId, municipios);
		} catch (Exception e) {
			log.error("Não foi possível inserir arco expansao " + id + " no SISLA! " + e.getMessage());
			throw new SGIErrorException("Não foi possível inserir arco expansao.");
		}
	}

	public Integer removerArcoExpansao(Integer id) throws SGIErrorException{
		try {
			return clienteSISLA.removerArcoExpansao(id);
		} catch (SGIException e) {
			log.error("Não foi possível remover arco expansao " + id + " no SISLA! " + e.getMessage());
			throw new SGIErrorException("Não foi possível remover arco expansao.");
		}
	}

	/*
	 *
	 * MÉTODOS PARA MANIPULAÇÃO DE EIXO DE DESENVOLVIMENTO
	 *
	 */

	public Integer inserirEixoDesenvolvimento(String shapeFileSHP, String shapeFileSHX, String shapeFileDBF, String projecao, Integer id, String sigla, String nome, Integer aproximacaoId, String municipios) throws SGIErrorException{
		try {
			String wkt = shapeFileToWKT(shapeFileSHP, shapeFileSHX, shapeFileDBF);
			return clienteSISLA.inserirEixoDesenvolvimento(Integer.parseInt(projecao), wkt, id, sigla, nome, aproximacaoId, municipios);
		} catch (Exception e) {
			log.error("Não foi possível inserir arco expansao " + id + " no SISLA! " + e.getMessage());
			throw new SGIErrorException("Não foi possível inserir arco expansao.");
		}
	}

	public Integer removerEixoDesenvolvimento(Integer id) throws SGIErrorException{
		try {
			return clienteSISLA.removerEixoDesenvolvimento(id);
		} catch (SGIException e) {
			log.error("Não foi possível remover arco expansao " + id + " no SISLA! " + e.getMessage());
			throw new SGIErrorException("Não foi possível remover arco expansao.");
		}
	}

	/* IMOVEL */

	public Integer inserirImovel(Integer pkImovel, Integer tipoShapeImovel, boolean ativo, Integer codigoProjecao, String latitude, String longitude) throws SGIErrorException{
		try {
			longitude = segundoDecimalToGrauDecimal(longitude).toString();
			latitude = segundoDecimalToGrauDecimal(latitude).toString();
			String shapeWKT = "POINT(" + longitude + " " + latitude + ")";
			return clienteSISLA.inserirImovel(pkImovel, tipoShapeImovel, ativo, codigoProjecao, shapeWKT);
		} catch (SGIException e) {
			throw new SGIErrorException("Não foi possível inserir imovel geoUtil!");
		}
	}

	public Integer ativarDesativarImovel(Integer gid, boolean ativo) throws SGIErrorException{
		try {
			return clienteSISLA.ativarDesativarImovel(gid, ativo);
		} catch (SGIException e) {
			throw new SGIErrorException("Não foi possível atualizar imóvel geoUtil!");
		}
	}

	public Integer removerImovel(Integer gid, String tipoShapeImovel) throws SGIErrorException{
		try {
			return clienteSISLA.removerImovel(gid, tipoShapeImovel);
		} catch (SGIException e) {
			throw new SGIErrorException("Não foi possível remover imóvel geoUtil!");
		}
	}


	/**
	 * Método para a pesquisa de pontos de interferência a partir de corpos d'água
	 * @param corposDagua Corpos D'água onde os pontos devem ser pesquisados
	 * @param margemErro Margem de erro (em metros)
	 * @return Retorna um array de Integer com os pontos encontrados.
	 * @throws SGIErrorException
	 */
	public List<Integer> pesquisaPontosPorCorposDagua(Integer[] corposDagua, Integer margemErro) throws SGIErrorException{
		if(margemErro == null || margemErro < 0)
			margemErro = 0;
		String idBacias = "";
		List<br.gov.ms.imasul.siriema.domain.PontoInterferencia> pontoInterferencias = null;
		List<Integer> pontosCorpoDagua = new ArrayList<>();

		for(Integer i=0;i<corposDagua.length;i++){
			if(i != 0)
				idBacias += ",";
			idBacias += corposDagua[i];
		}

		try {
			pontoInterferencias = new MicroServiceGeoPontoInterferenciaClient().findPontosPorCorposDagua(idBacias, margemErro);
			for (PontoInterferencia interferencia:pontoInterferencias ) {
				pontosCorpoDagua.add(interferencia.getId());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return  pontosCorpoDagua;
	}

	public Integer[] pesquisaPontosPorCoordenada(CoordenadaDMS coordenada) throws SGIErrorException {
		String latitude = segundoDecimalToGrauDecimal(
				coordenada.getLatGrau(),
				coordenada.getLatMin(),
				coordenada.getLatSeg().doubleValue()).toString();
		String longitude = segundoDecimalToGrauDecimal(
				coordenada.getLongGrau(),
				coordenada.getLongMin(),
				coordenada.getLongSeg().doubleValue()).toString();

		return pesquisaPontosPorCoordenada(latitude, longitude, new Integer(coordenada.getProjecao().getCodigo()), coordenada.getMargemErro());
	}

	public Integer[] pesquisaPontosPorCoordenadaMonitoramento(CoordenadaDMS coordenada) throws SGIErrorException {
		String latitude = segundoDecimalToGrauDecimal(
				coordenada.getLatGrau(),
				coordenada.getLatMin(),
				coordenada.getLatSeg().doubleValue()).toString();
		String longitude = segundoDecimalToGrauDecimal(
				coordenada.getLongGrau(),
				coordenada.getLongMin(),
				coordenada.getLongSeg().doubleValue()).toString();
		String shapeWKT = "POINT (" + longitude + " " + latitude + ")";
		Integer [] monitoramentos = null;
		Integer i = 0;
		List<Integer> monitoramentosResult= pesquisaPontosMonitoramentoPorCoordenada(shapeWKT, new Integer(coordenada.getProjecao().getCodigo()), coordenada.getMargemErro());
		monitoramentos=new Integer[monitoramentosResult.size()];
		for (Integer monitoramento : monitoramentosResult ) {
			monitoramentos[i]=monitoramento;
		}
		return monitoramentos;
	}

	/**
	 * @return Retorna um array de Integer com os pontos encontrados.
	 */
	public Integer[] pesquisaPontosPorCoordenada(String latitude, String longitude, Integer codigoProjecao, Integer margemErro) throws SGIErrorException{
		Integer [] pontos = null;
		Integer i = 0;
		List<br.gov.ms.imasul.siriema.domain.PontoInterferencia> pontoInterferencias = null;

		if(latitude.isEmpty())
			throw new SGIErrorException("Erro durante pesquisa de Pontos de Interferência por Coordenadas. Latitude deve ser informada.");
		if(longitude.isEmpty())
			throw new SGIErrorException("Erro durante pesquisa de Pontos de Interferência por Coordenadas. Longitude deve ser informada.");

		String shapeWKT = "POINT (" + longitude + " " + latitude + ")";
		br.gov.ms.imasul.siriema.domain.PontoInterferencia pontoInterferencia = new br.gov.ms.imasul.siriema.domain.PontoInterferencia
				(null, null,null, null, null, null,
						null,
						null, null, shapeWKT,margemErro);
		try {
			pontoInterferencias = new MicroServiceGeoPontoInterferenciaClient().findPontoInterferenciaByDistance(pontoInterferencia);
		} catch (Exception e) {
			e.printStackTrace();
		}

		if(pontoInterferencias !=null && pontoInterferencias.size() > 0) {
			pontos = new Integer[pontoInterferencias.size()];
			for (br.gov.ms.imasul.siriema.domain.PontoInterferencia interferencia : pontoInterferencias) {
				pontos[i] = interferencia.getId();
				i++;
			}
		}
		return pontos;
	}

	/*
	 *
	 * MÉTODOS PARA CONVERSÃO DE COORDENADAS
	 *
	 */
	/**
	 * @return Retorna uma String com as coordenadas concatenadas.
	 */
	public String concatenaCoordenadas(String grau, String minuto, String segundo, boolean inverte){
		if(grau != null && minuto != null && segundo != null)
			return concatenaCoordenadas(Integer.parseInt(grau), Integer.parseInt(minuto), Double.parseDouble(segundo), inverte);
		else
			return "";
	}

	/**
	 * @return Retorna uma String com as coordenadas concatenadas.
	 */
	public String concatenaCoordenadas(Integer grau, Integer minuto, Double segundo, boolean inverte){
		if(grau != null && minuto != null && segundo != null){
			if (inverte == true)
				grau = grau * (-1);
			return grau.toString() + "°" + minuto.toString() + '\'' + segundo.toString() + '"';
		}else
			return "";
	}

	/**
	 * @return Retorna um Double com o valor no formato grau decimal (-20.830162863477298)
	 */
	public Double segundoDecimalToGrauDecimal(String valor){
		//Declarações
		String[] valores;
		Double retorno = 0.0;
		Integer graus;
		Integer minutos;
		Double segundos;
		//Removendo espaços antes e depois da string
		valor = valor.trim();
		//Convertendo de Letras para sinal
		if(valor.indexOf("S") != -1 || valor.indexOf("W") != -1){
			valor = valor.replace("S"," ");
			valor = valor.replace("W"," ");
			valor = "-" + valor;
		}
		//Colocando espaços no lugar de caracteres especiais
		valor = valor.replaceAll("N"," ");
		valor = valor.replaceAll("E"," ");
		valor = valor.replaceAll("'"," ");
		valor = valor.replaceAll("\""," ");
		valor = Normalizer.normalize(valor, Normalizer.Form.NFKD).replaceAll("[^\\p{ASCII}]", "");
		//Removendo espaços duplos
		while(valor.indexOf("  ") != -1)
			valor = valor.replaceAll("  ", " ");
		//Detectando cada elemento
		valores = valor.split(" ");
		if(valores.length == 3){
			try{
				graus = Integer.parseInt(valores[0]);
				minutos = Integer.parseInt(valores[1]);
				segundos = Double.parseDouble(valores[2]);
				retorno = segundoDecimalToGrauDecimal(graus, minutos, segundos);
			}catch(NumberFormatException nfe){
				nfe.printStackTrace();
			}
		}
		return retorno;
	}

	/**
	 * @return Retorna um Double com o valor no formato grau decimal (-20.830162863477298)
	 */
	public Double segundoDecimalToGrauDecimal(String graus, String minutos, String segundos){
		if(graus.isEmpty() || minutos.isEmpty() || segundos.isEmpty())
			return null;
		else{
			try{
				Integer grausInteger = Integer.parseInt(graus);
				Integer minutosInteger = Integer.parseInt(minutos);
				Double segundosDouble = Double.parseDouble(segundos);
				return segundoDecimalToGrauDecimal(grausInteger, minutosInteger, segundosDouble);
			}catch (Exception e) {
				return null;
			}
		}
	}

	/**
	 * @return Retorna um Double com o valor no formato grau decimal (-20.830162863477298)
	 */
	public Double segundoDecimalToGrauDecimal(Integer graus, Integer minutos, Double segundos){
		//Declarações
		Double dms;
		Double absGrau;
		//Pega valor absoluto do grau
		absGrau = (double) java.lang.Math.abs(graus);
		//Calculando saída
		dms = absGrau +  ((double) minutos / 60) + ((double) segundos / 3600 );
		if(graus < 0)
			dms = dms * (-1);
		//Arredondando
		dms = (double)Math.round(dms * 100000) / 100000;

		return dms;
	}

	/**
	 * @return Retorna um objeto [0] graus (Integer) [1] minutos (Integer) [2] segundos (Double)
	 */
	public Object[] grauDecimalToSegundoDecimal(String grauDecimal){
		//Removendo espaços
		grauDecimal = grauDecimal.replaceAll(" ", "");
		if(grauDecimal.equals(""))
			return null;
		Double num = Double.parseDouble(grauDecimal);
		return grauDecimalToSegundoDecimal(num);
	}

	/**
	 * @return Retorna um objeto [0] graus (Integer) [1] minutos (Integer) [2] segundos (Double)
	 */
	public Object[] grauDecimalToSegundoDecimal(Double grauDecimal){
		//Declarações
		Double absGrauDecimal;
		Integer graus;
		Integer minutos;
		Double segundos;
		Double decimais;
		Object[] retorno = new Object[3];

		absGrauDecimal = java.lang.Math.abs(grauDecimal);
		//Calculando grau
		graus = (int) Math.floor(absGrauDecimal);
		//Retornando apenas as casas decimais
		decimais = absGrauDecimal - graus;
		//Convertendo casas decimais para segundos
		segundos = decimais * 3600;
		//Contando número de minutos contidos nos segundos
		minutos = (int) Math.floor( segundos / 60 );
		//Jogando o restante para os segundos
		segundos = segundos - (minutos * 60);
		//Arredondando segundos
		segundos = (double)Math.round(segundos * 100000) / 100000;

		//Corrigindo erros de arredondamento
		if ( Math.rint(segundos) == 60 ){
			minutos++;
			segundos = (double) 0;
		}
		if ( Math.rint(minutos) == 60 )
		{
			graus++;
			minutos = 0;
		}

		//Corrigindo sinal
		if(grauDecimal < 0) {
			graus = graus * (-1);
		}

		retorno[0] = graus;
		retorno[1] = minutos;
		retorno[2] = segundos;


		return retorno;
	}

	/*
	 *
	 * MÉTODOS PARA MANIPULAÇÃO DE ARQUIVOS
	 *
	 */

	public void copiaShxDbfParaShp(String shp, String shx, String dbf, String prj) throws SGIException{
		//SHP
		File fileShp = new File(shp);
		String caminhoShp = fileShp.getAbsolutePath().substring(0,fileShp.getAbsolutePath().lastIndexOf(File.separator));
		//SHX
		File fileShx = new File(shx);
		File nFileShx = new File(caminhoShp + File.separator + fileShx.getName());
		//DBF
		File fileDbf = new File(shx);
		File nfileDbf = new File(caminhoShp + File.separator + fileDbf.getName());

		File filePrj = null;
		File nFilePrj = null;
		if (prj != null) {
			filePrj = new File(shx);
			nFilePrj = new File(caminhoShp + File.separator + fileDbf.getName());
		}
		//Copiando arquivos
		try{
			this.copyFile(fileShx,nFileShx);
			this.copyFile(fileDbf,nfileDbf);
			if (prj != null ) {
				this.copyFile(filePrj,nFilePrj);
			}
		}catch (Exception e){
			throw new SGIErrorException("Erro ao copiar arquivos para pasta do SHP.");
		}
	}


	//Método que copia os arquivos SHX e DBF para a mesma pasta do SHP
	public void copiaShxDbfParaShp(String shp, String shx, String dbf) throws SGIException{
		copiaShxDbfParaShp(shp, shx, dbf, null);
	}

	//Método que deleta os arquivos criados
	@SuppressWarnings("unused")
	private void deletaShxDbf(String shp, String shx, String dbf) throws SGIException{
		//SHP
		File fileShp = new File(shp);
		String caminhoShp = fileShp.getAbsolutePath().substring(0,fileShp.getAbsolutePath().lastIndexOf(File.separator));
		//SHX
		File fileShx = new File(shx);
		File nFileShx = new File(caminhoShp + File.separator + fileShx.getName());
		//DBF
		File fileDbf = new File(shx);
		File nfileDbf = new File(caminhoShp + File.separator + fileDbf.getName());
		//Deletando arquivos
		try{
			if(nFileShx.exists()){
				nFileShx.delete();
			}
			if(nfileDbf.exists()){
				nfileDbf.delete();
			}
		} catch (Exception e){
			throw new SGIErrorException("Erro ao deletar arquivos.");
		}
	}

	//Método para cópia de arquivos
	private void copyFile(File in, File out) throws IOException {
		FileInputStream inStream = new FileInputStream(in);
		FileChannel inChannel = inStream.getChannel();
		FileOutputStream outputStream = new FileOutputStream(out);
		FileChannel outChannel = outputStream.getChannel();
		try {
			inChannel.transferTo(0, inChannel.size(), outChannel);
		} catch (IOException e) {
			throw e;
		} finally {
			inStream.close();
			outputStream.close();
		}
	}
	public Boolean hasShapes(Imovel imovel) {
		return (imovel.getShapeFileDBF() != null && imovel.getShapeFileSHP() != null && imovel.getShapeFileSHX() != null);
	}
	public Boolean hasShapes(Empreendimento empreendimento) {
		return (empreendimento.getShapeFileDBF() != null && empreendimento.getShapeFileSHP() != null && empreendimento.getShapeFileSHX() != null);
	}

	public void saveImovelToSisla(Imovel imovel, boolean update) {
		br.com.nexen.florestal.webservice.IClienteSISLA cliente = new ClienteSISLA();
		if (hasShapes(imovel)) {

			setShp(imovel.getShapeFileSHP());
			setShx(imovel.getShapeFileSHX());
			setDbf(imovel.getShapeFileDBF());

			File file;
			try {
				file = FileSystemUtil.getFileFromURL(shp);
			} catch (FileNotFoundException e) {
				throw new SGIErrorException(e.getMessage());
			}

			Iterator<Feature> iterator;
			try {
				String the_geom = "";
				iterator = getFeatureIterator(file).iterator();

				// ao editar, remover o imovel no sisla
				if (update) {
					try{
						cliente.removerImovel(imovel.getId());
					}catch(Exception e){
						log.info("Provalmente houve um retorno de erro 200 mal interpretado, se esse não for o caso avalie o stacktrace a seguir.",
								e);
					}
				}

				while (iterator.hasNext()) {
					Feature feature = iterator.next();
					the_geom = getGeometryText(feature);
					the_geom = normalizaWKT(the_geom);

					Integer projecao = Integer.valueOf(imovel.getProjecao().getCodigo());
					Integer classe = null;

					Collection<Property> properties = feature.getProperties();

					for (Property property : properties) {
						if (property.getName().toString().matches(".*[cC][lL][aA][sS][sS][eE].*")) {
							classe = Integer.valueOf(property.getValue().toString());
						}
					}

					cliente.validarShapeFile(projecao, the_geom);
					cliente.inserirImovel(imovel.getId(), classe, true, projecao, the_geom);
				}

			}catch (ServerSOAPFaultException e) {
				SOAPFault fault = e.getFault();
				String faultMessage = fault.getFaultString();
				if (fault.getFaultCode().equals("1")) {
					throw new SGIErrorException(faultMessage);
				} else {
					throw new SGIErrorException("Ocorreu um erro no ShapeFile, favor verificar seu arquivo e tentar novamente.");
				}
			} catch (MalformedURLException e) {
				log.error("URL mal definida.",e);
				throw new SGIErrorException("Ocorreu um erro ao salvar o Shape File, favor verificar seu arquivo e tentar novamente.");
			} catch (IOException e) {
				log.error("Erro de I/O ao processar o arquivo Shape File .",e);
				throw new SGIErrorException("Ocorreu um erro ao salvar o Shape File, favor verificar seu arquivo e tentar novamente.");
			} catch (NullPointerException e) {
				log.error("Ocorreu um erro ao acessar uma propriedade ao processar o arquivo Shape File .",e);
				throw new SGIErrorException("Ocorreu um erro ao processar o arquivo ShapeFile. Tente novamente ou entre em contato com nosso suporte.");
			} catch (Exception e) {
				log.error("Ocorreu um erro ao acessar uma propriedade ao processar o arquivo Shape File .",e);
				throw new SGIErrorException("Ocorreu um erro ao processar o arquivo ShapeFile. Tente novamente ou entre em contato com nosso suporte.");
			}

		}
	}

	private void treatShapeFile(String commonName, File file){
		String extension = FilenameUtils.getExtension(file.getName());

		file.renameTo(new File(file.getParentFile(),commonName+"."+extension));
	}

	private String treatShapeURL(String commonName, String fileURL){
		int lastIndexOfSeparator = fileURL.lastIndexOf("/");
		String extension = FilenameUtils.getExtension(fileURL);

		return fileURL.substring(0, lastIndexOfSeparator)+"/"+commonName+"."+extension;
	}

	public void treatShape(Object model, String shp, String dbf, String shx) {
		try {

			String commonName = String.valueOf(new Date().getTime());

			String arquivoSHP = String.valueOf(PropertyUtils.getProperty(model,	shp));
			String arquivoDBF = String.valueOf(PropertyUtils.getProperty(model, dbf));
			String arquivoSHX = String.valueOf(PropertyUtils.getProperty(model, shx));

			File fileSHP = null;
			File fileDBF = null;
			File fileSHX = null;

			try {
				if (arquivoSHP != null) {
					fileSHP = FileSystemUtil.getFileFromURL(arquivoSHP);
				}
				if (arquivoDBF != null) {
					fileDBF = FileSystemUtil.getFileFromURL(arquivoDBF);
				}
				if (arquivoSHX != null) {
					fileSHX = FileSystemUtil.getFileFromURL(arquivoSHX);
				}
			} catch (FileNotFoundException e) {
				throw new SGIErrorException(e.getMessage());
			}

			/**
			 * Cuida de renomear tudo
			 */
			doRename(model, commonName, shp, shx, dbf, arquivoSHP, arquivoSHX, arquivoDBF, fileSHP, fileSHX, fileDBF);
		} catch (IllegalAccessException e) {
			log.error("Ocorreu um erro de acesso indevido. A classe detentora do shape deve ter métodos de acesso públicos get/set para todos os atributos de shape.",e);
			throw new SGIErrorException("Ocorreu um erro inesperado na sua solicitação. Favor tentar novamente ou contactar o nosso suporte.");
		} catch (InvocationTargetException e) {
			log.error("Ocorreu um erro de acesso indevido. A classe detentora do shape deve ter métodos de acesso públicos get/set para todos os atributos de shape.",e);
			throw new SGIErrorException("Ocorreu um erro inesperado na sua solicitação. Favor tentar novamente ou contactar o nosso suporte.");
		} catch (NoSuchMethodException e) {
			log.error("Ocorreu um erro de acesso indevido. A classe detentora do shape deve ter métodos de acesso públicos get/set para todos os atributos de shape.",e);
			throw new SGIErrorException("Ocorreu um erro inesperado na sua solicitação. Favor tentar novamente ou contactar o nosso suporte.");
		}
	}

	private void doRename(Object model, String commonName, String shp,
						  String shx, String dbf, String arquivoSHP, String arquivoSHX,
						  String arquivoDBF, File fileSHP, File fileSHX, File fileDBF) throws IllegalAccessException, InvocationTargetException, NoSuchMethodException{
		/** trata o SHP **/
		PropertyUtils.setProperty(model, shp,
				treatShapeURL(commonName, arquivoSHP));
		treatShapeFile(commonName, fileSHP);

		/** trata do shx **/
		PropertyUtils.setProperty(model, shx,
				treatShapeURL(commonName, arquivoSHX));
		treatShapeFile(commonName, fileSHX);

		/** trata do dbf **/
		PropertyUtils.setProperty(model, dbf,
				treatShapeURL(commonName, arquivoDBF));
		treatShapeFile(commonName, fileDBF);
	}

	private File getFileFromUrl(String url){
		File file;
		try {
			file = FileSystemUtil.getFileFromURL(shp);
		} catch (FileNotFoundException e) {
			throw new SGIErrorException(e.getMessage());
		}
		return file;
	}

	private void removeEmpreendimentoBeforeInsert(Empreendimento empreendimento, br.com.nexen.florestal.webservice.IClienteSISLA cliente){
		// ao editar, remover o imovel no sisla
		if (empreendimento.isPersistent()) {
			try {
				cliente.removerEmpreendimento(empreendimento
						.getId());
			} catch (Exception e) {
				log.info(
						"Provalmente houve um retorno de erro 200 mal interpretado, se esse não for o caso avalie o stacktrace a seguir.",
						e);
			}
		}
	}

	private void setPropertiesShape(Empreendimento empreendimento){
		setShp(empreendimento.getShapeFileSHP());
		setShx(empreendimento.getShapeFileSHX());
		setDbf(empreendimento.getShapeFileDBF());
	}

	public void saveEmpredimento(Empreendimento empreendimento,boolean contemCar, CAR car, Geometry geoEmpreendimento) {
		if (hasShapes(empreendimento)) {
			try {
				if (contemCar) {
					empreendimento.setCarId(car.getId());
				}
				empreendimento.setWkt(geoEmpreendimento.toText());
				empreendimento.setProjecaoStr(empreendimento.getProjecao().getCodigo());
				new MicroServiceGeoEmpreendimentoClient().addEmpreendimento(empreendimento);
			} catch (MalformedURLException e) {
				log.error("URL mal definida.",e);
				throw new SGIErrorException("Ocorreu um erro ao salvar o Shape File, favor verificar seu arquivo e tentar novamente.");
			} catch (IOException e) {
				log.error("Erro de I/O ao processar o arquivo Shape File .",e);
				throw new SGIErrorException("Ocorreu um erro ao salvar o Shape File, favor verificar seu arquivo e tentar novamente.");
			} catch (NullPointerException e) {
				log.error("Ocorreu um erro ao acessar uma propriedade ao processar o arquivo Shape File .",e);
				throw new SGIErrorException("Ocorreu um erro ao processar o arquivo ShapeFile. Tente novamente ou entre em contato com nosso suporte.");
			}
			catch (SGIErrorException e) {
				log.error("Ocorreu um erro ao acessar uma propriedade ao processar o arquivo Shape File .",e);
				throw new SGIErrorException(e.getMessage());
			}catch (Exception e) {
				log.error(e.getMessage());
				throw new SGIErrorException(e.getMessage());
			}
		}
	}

	private boolean validaClasseAtividade(List<ShapeEmpreendimento> shapesEmpreendimento) {
		try {

			List<AreaRestrita> areasRestritas = new ArrayList<>(  );
			for (ShapeEmpreendimento empreendimento: shapesEmpreendimento) {
				AreaRestrita  areaRestrita = new AreaRestrita( empreendimento.getTheGeom(), empreendimento.getProjecao());
				areasRestritas.add( areaRestrita );
			}
			return new MicroServiceGeoAreaRestritaClient().validaClasseAtividade(areasRestritas);
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Ocorreu um erro ao processar ao tentar validar atividades no Siriema Geo.",e);
			throw new SGIErrorException("Ocorreu um erro ao processar ao tentar validar atividades no Siriema Geo. Tente novamente ou entre em contato com nosso suporte.");
		}
	}

	public List<ShapeEmpreendimento> buildShapeEmpreendimento(Empreendimento empreendimento) throws IOException {
		this.setPropertiesShape(empreendimento);
		Iterator<Feature> iterator = this.getFeatureIterator(this.getFileFromUrl(this.shp)).iterator();

		List<ShapeEmpreendimento> shapesEmpreendimento = new ArrayList<ShapeEmpreendimento>();

		String the_geom = "";
		while (iterator.hasNext()) {
			Feature feature = iterator.next();
			the_geom = getGeometryText(feature);
			the_geom = normalizaWKT(the_geom);

			Integer projecao = Integer.valueOf( empreendimento.getProjecao().getCodigo());

			Collection<Property> properties = feature.getProperties();

			String classe = "";
			for (Property property : properties) {
				if (property.getName().toString().matches(".*[cC][lL][aA][sS][sS][eE].*")) {
					classe = property.getValue().toString();
				}
			}

			shapesEmpreendimento.add(new ShapeEmpreendimento(classe, projecao, the_geom));
		}

		return shapesEmpreendimento;
	}

	/**
	 * Método para renomear os arquivos recebidos no HashMap para o mesmo nome, e alocá-los no mesmo diretório
	 *
	 * @return
	 */
	public Map<String, String> sameName(Map<String, String> arquivos) throws SGIException{
		//Gerando nome único
		String commonName = String.valueOf(new Date().getTime());
		//Caminho único
		String commonPath = null;
		Map<String, String> retorno = new HashMap<String, String>();
		String realPath = path.replace(uploadURLPath, "");

		try{
			for (Map.Entry<String, String> entry : arquivos.entrySet()) {
				String key = (String)entry.getKey();
				String value = (String)entry.getValue();

				//Renomeando e movendo arquivo
				File arquivo = new File(realPath + value);
				String extension = FilenameUtils.getExtension(arquivo.getName());
				String path = FilenameUtils.getFullPath(arquivo.getAbsolutePath());
				if(commonPath == null){
					commonPath = path;
				}
				String url = commonPath + commonName + "." + extension;
				arquivo.renameTo(new File(url));

				//Montando nova URL
				realPath = realPath.replace("\\", "/");
				realPath = realPath.replace("//", "/");
				url = url.replace("\\", "/");
				url = url.replace("//", "/");
				url = url.replace(realPath, "");
				retorno.put(key, url);
			}
		}catch(Exception e){
			log.error("Erro ao mover/renomear arquivos shape");
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro ao mover/renomear arquivos shape.");
		}
		return retorno;
	}

	public String[] shapeToWKT(String shp, String shx, String dbf) throws IOException{
		setShp(shp);
		setShx(shx);
		setDbf(dbf);
		File file = FileSystemUtil.getFileFromURL(this.shp);
		Iterator<Feature> iterator;

		List<String> listaWKT = new ArrayList<String>();
		iterator = getFeatureIterator(file).iterator();
		while(iterator.hasNext()){
			Feature feature = iterator.next();
			listaWKT.add(getGeometryText(feature));
		}

		return  (String[]) listaWKT.toArray (new String[listaWKT.size()]);
	}

	public String getTokenZee(String alvo, Integer id){
		String token = "0";
		if(id != null){
			token = alvo + ((int)(Math.random() * 9)) + id;
		}
		//Invertendo a String
		token = new StringBuffer(token).reverse().toString();
		//Base64
		token = new String(Base64.encodeBase64(token.getBytes()));
		return token;
	}

	/**
	 * Retorna a area em HA, note que caso uma Linha ou Ponto sejam passado a área será sempre 0.0d. Para cálculo da área o método faz uma transformação matemárica
	 * da projecao passada para a projecao com SRID 9102033
	 * @param geometry
	 * @param textCRS
	 * @return
	 * @throws SGIErrorException
	 */
	public Double getArea(Geometry geometry, String textCRS) throws SGIErrorException {
		try {
			CoordinateReferenceSystem crs = CRS.parseWKT(textCRS);
			if (CRSUtil.isAngular(crs)) {
				geometry = getValidGeometry(JTS.transform(geometry, CRSUtil.getAlbersTransform(crs)));
			}

			Double area = geometry.getArea() / 10000;
			BigDecimal scaledArea = new BigDecimal(area).setScale(4, RoundingMode.HALF_UP);

			return scaledArea.doubleValue();
		} catch (FactoryException e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro durante o cálculo de área. Não foi possível validar a projeção informada.");
		} catch (MismatchedDimensionException | TransformException e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro durante o cálculo de área. Não foi possível realizar a transformação para uma projeção cônica.");
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro inesperado durante o cálculo de área.");
		}
	}

	public Double getArea(String textGeometry){
		try {
			Geometry geometry = JTS.transform(getGeometry(textGeometry), CRSUtil.getCRSTransform(CRSUtil.getConicaAlbers()));
			Double area = geometry.getArea() / 10000;
			BigDecimal scaledArea = new BigDecimal(area).setScale(4, RoundingMode.HALF_UP);
			return scaledArea.doubleValue();
		} catch (FactoryException e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro durante o cálculo de área. Não foi possível validar a projeção informada.");
		} catch (MismatchedDimensionException | TransformException e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro durante o cálculo de área. Não foi possível realizar a transformação para uma projeção cônica.");
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro inesperado durante o cálculo de área.");
		}
	}

	public Double getArea(Feature feature, String textCRS) throws SGIErrorException{
		try {
			Geometry geometry = getGeometry(feature);
			return getArea(geometry, textCRS);
		} catch (SGIException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro inesperado durante o cálculo de área.");
		}
	}

	public Double getArea(String wkt, String textCRS) throws SGIErrorException {
		try {
			Geometry geometry = getGeometry(wkt);
			return getArea(geometry, textCRS);
		} catch (ParseException e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro durante o cálculo de área. Não foi possível processar a geometria.");
		} catch (SGIException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro inesperado durante o cálculo de área.");
		}
	}

	public Geometry geometryBuffer(Geometry geometry, String textCRS, Double distance, boolean difference) throws SGIErrorException {
		try {
			Geometry origin = geometry;
			CoordinateReferenceSystem crs = CRS.parseWKT(textCRS);

			if (CRSUtil.isAngular(crs)) {
				origin = getValidGeometry(JTS.transform(origin, CRSUtil.getAlbersTransform(crs)));
			}

			Geometry buffer = getValidGeometry(origin.buffer(distance, 12));

			if (difference) {
				buffer = getValidGeometry(buffer.difference(origin));
			}

			if (CRSUtil.isAngular(crs)) {
				buffer = getValidGeometry(JTS.transform(buffer, CRSUtil.getCRSTransform(crs)));
			}

			return buffer;
		} catch (FactoryException e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro durante a geração de área de buffer. Não foi possível validar a projeção informada.");
		} catch (MismatchedDimensionException | TransformException e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro durante a geração de área de buffer. Não foi possível realizar a transformação para uma projeção cônica.");
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro inesperado durante a geração de área de buffer.");
		}
	}

	public Geometry geometryBuffer(String wkt, String textCRS, Double distance, boolean difference) throws SGIErrorException {
		try {
			Geometry geometry = getGeometry(wkt);
			return geometryBuffer(geometry, textCRS, distance, difference);
		} catch (ParseException e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro durante a geração de área de buffer. Não foi possível processar a geometria.");
		} catch (SGIException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro durante a geração de área de buffer.");
		}
	}

	/**
	 * verifica se uma geometria se encontra totalmente no interior da outra
	 * */
	public boolean geometryContains(String geom1, String geom2){
		try {
			Geometry geometry1 = getGeometry(geom1);
			Geometry geometry2 = getGeometry(geom2);
			return contains(geometry1, geometry2);
		} catch (ParseException e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu uma falha na leitura da geometria informada.");
		}
	}

	public String geometryUnion(String geom1, String geom2){
		try {
			Geometry geometry1 = getGeometry(geom1);
			Geometry geometry2 = getGeometry(geom2);
			return geometry1.union(geometry2).toText();
		} catch(TopologyException e){
			try {
				Geometry geometry1 = geometryPrecisionReducer(getGeometry(geom1));

				Geometry geometry2 = geometryPrecisionReducer(getGeometry(geom2));

				return geometry1.union(geometry2).toText();
			} catch (ParseException e1) {
				throw new SGIErrorException("Ocorreu uma falha na leitura da geometria informada.");
			}

		} catch (ParseException e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu uma falha na leitura da geometria informada.");
		}
	}

	public String geometryIntersection(String geom1, String geom2) {
		try {
			Geometry geometry1 = getGeometry(geom1);
			Geometry geometry2 = getGeometry(geom2);
			Geometry result = null;
			try {
				result = geometry1.intersection(geometry2);
			} catch (TopologyException e) {
				geometry1 = geometryPrecisionReducer(geometry1);
				geometry2 = geometryPrecisionReducer(geometry2);
				try {
					result = geometry1.intersection( geometry2 );
				}catch (TopologyException e1){
					geometry1 = ajustarPrecisao(geometry1);
					geometry2 = ajustarPrecisao(geometry2);
					result = geometry1.intersection( geometry2 );
				}
			}
			return result.toText();
		} catch (ParseException e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu uma falha na leitura da geometria informada.");
		}
	}
	public Geometry ajustarPrecisao(Geometry geo) {
		PrecisionModel pmFixed3 = new PrecisionModel(3);
		return SimpleGeometryPrecisionReducer.reduce(geo, pmFixed3);
	}
	public Boolean geometryIntersects(String geom1, String geom2) {
		try {
			Geometry geometry1 = getGeometry(geom1);
			Geometry geometry2 = getGeometry(geom2);
			return geometry1.intersects(geometry2);
		} catch (ParseException e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu uma falha na leitura da geometria informada.");
		}
	}

	public String geometryDifference(String geom1, String geom2) {
		Geometry geometry1 = null;
		Geometry geometry2 = null;
		try {
			geometry1 = getGeometry(geom1);
			geometry2 = getGeometry(geom2);
			return geometry1.difference(geometry2).toText();
		} catch (TopologyException e) {
			geometry1 = geometryPrecisionReducer(geometry1);
			geometry2 = geometryPrecisionReducer(geometry2);
			try {
				return geometry1.difference(geometry2).toText();
			} catch (TopologyException e2) {
				geometry1 = GeometryPrecisionReducer.reduce(geometry1, new PrecisionModel(PrecisionModel.FLOATING_SINGLE));
				geometry2 = GeometryPrecisionReducer.reduce(geometry2, new PrecisionModel(PrecisionModel.FLOATING_SINGLE));
				return geometry1.difference(geometry2).toText();
			}
		}catch (ParseException e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu uma falha na leitura da geometria informada.");
		}
	}

	public boolean isGeometryCollection(String wkt){
		try {
			if(wkt == null){
				return false;
			}
			Geometry geometry = getGeometry(wkt);
			return geometry != null ? geometry.getNumGeometries() > 0 : false;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu uma falha na leitura da geometria informada.");
		}
	}

	public List<String> getListGeometryFromGeometryCollection(String wkt){
		List<String> geometries = new ArrayList<String>();
		try {

			if(wkt == null){
				return null;
			}

			Geometry geometry = getGeometry(wkt);
			for(int i= 0 ; i< geometry.getNumGeometries();i++){
				geometries.add(geometry.getGeometryN(i).toText());
			}
			return geometries;
		} catch (ParseException e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu uma falha na leitura da geometria informada.");
		}
	}

	public String getShp() {
		return shp;
	}
	public void setShp(String shp) {
		this.shp = shp;
	}
	public String getShx() {
		return shx;
	}
	public void setShx(String shx) {
		this.shx = shx;
	}
	public String getDbf() {
		return dbf;
	}
	public void setDbf(String dbf) {
		this.dbf = dbf;
	}
	public String getPrj() {
		return prj;
	}
	public void setPrj(String prj) {
		this.prj = prj;
	}

	public Object getProperty(Feature feature, String name) {
		Object value = null;
		for (Property p : feature.getProperties()) {
			if (p.getName().toString().matches("(?i)"+name)) {
				value = (p.getValue() != null && p.getValue().toString().trim().length() > 0
						? p.getValue().toString().trim()
						: null);
				break;
			}
		}
		return value;
	}

	public Integer getClasseProperty(Feature feature) throws NumberFormatException {
		Integer value = null;
		for (Property property : feature.getProperties()) {
			if (property.getName().toString().matches("(?i)classe")) {
				value = (property.getValue() != null && property.getValue().toString().trim().length() > 0
						? Integer.valueOf(property.getValue().toString().trim())
						: null);
				break;
			}
		}
		return value;
	}

	public Double getLarguraProperty(Feature feature) throws NumberFormatException {
		Double value = null;
		for (Property property : feature.getProperties()) {
			if (property.getName().toString().matches("(?i)largura")) {
				if(property.getValue() != null && property.getValue().toString().trim().length() > 0){
					try{
						return Double.valueOf(property.getValue().toString().trim());
					} catch(NumberFormatException e){

						NumberFormat nf = NumberFormat.getInstance(new Locale("pt", "BR"));

						try {
							return nf.parse(property.getValue().toString()).doubleValue();
						} catch (java.text.ParseException e1) {
							throw new NumberFormatException(e.getMessage());
						}

					}
				}
			}
		}
		return value;
	}

	public Double getLarguraAppProperty(Feature feature) throws NumberFormatException {
		Double value = null;
		for (Property property : feature.getProperties()) {
			if (property.getName().toString().matches("(?i)app")) {
				if(property.getValue() != null && property.getValue().toString().trim().length() > 0){
					try{
						return Double.valueOf(property.getValue().toString().trim());
					} catch(NumberFormatException e){

						NumberFormat nf = NumberFormat.getInstance(new Locale("pt", "BR"));

						try {
							return nf.parse(property.getValue().toString()).doubleValue();
						} catch (java.text.ParseException e1) {
							throw new NumberFormatException(e.getMessage());
						}

					}
				}
			}
		}
		return value;
	}

	public Geometry getGeometry(Feature feature) {
		Geometry geometry = (Geometry) feature.getDefaultGeometryProperty().getValue();
		return getValidGeometry(geometry);
	}

	public String getGeometryText(Feature feature) {
		final Geometry geometria = getGeometry(feature);
		if(geometria == null){
			throw new SGIErrorException("Não há feição(ões) criadas no arquivo shape.");
		}
		return geometria.toText();
	}

	public Geometry getGeometry(String wkt) throws ParseException {
		Geometry geometry = new WKTReader().read(wkt);
		return getValidGeometry(geometry);
	}

	public Geometry getValidGeometry(Geometry geometry){
		if (geometry instanceof GeometryCollection) {
			Geometry geometryCollection = geometryCollectionUnion(geometry);
			if (geometryCollection.getArea() > 0) {
				geometry = geometryCollection;
			}
		}
		if (geometry != null && !geometry.isValid()) {
			log.debug("##### INVALID GEOMETRY #####" + System.getProperty("line.separator")	+ geometry.toText());
			geometry = geometryPrecisionReducer(geometry);
		}

		return geometry;
	}

	public Geometry geometryCollectionUnion(Geometry geometry) {
		Geometry union = null;
		if (!geometry.isEmpty() && geometry instanceof GeometryCollection) {
			for (int i = 0; i < geometry.getNumGeometries(); i++) {
				if (union == null) {
					union = geometry.getGeometryN(i).buffer(0);
				} else {
					union = union.union(geometry.getGeometryN(i).buffer(0));
				}
			}
		}else{
			return geometry;
		}

		return union;
	}

	public boolean geometryCovers(Geometry geometry1, Geometry geometry2, double tolerance) {
		if (tolerance > 0.0) {
			geometry1 = geometry1.buffer(tolerance, 12);
		}
		return geometry1.covers(geometry2);
	}

	public boolean geometryCovers(Feature feature1, Feature feature2, double tolerance) {
		Geometry geometry1 = getGeometry(feature1);
		Geometry geometry2 = getGeometry(feature2);
		return geometryCovers(geometry1, geometry2, tolerance);
	}

	public boolean geometryCovers(String wkt1, String wkt2, double tolerance) {
		try {
			Geometry geometry1 = getGeometry(wkt1);
			Geometry geometry2 = getGeometry(wkt2);
			return geometryCovers(geometry1, geometry2, tolerance);
		} catch (ParseException e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro durante a validação de cobertura. Não foi possível processar a geometria.");
		}
	}

	public boolean geometryDisjoint(Geometry geometry1, Geometry geometry2, double tolerance) {
		if (tolerance > 0.0) {
			geometry1 = geometry1.buffer(tolerance, 12);
		}
		return geometry1.disjoint(geometry2);
	}

	public boolean geometryDisjoint(Feature feature1, Feature feature2, double tolerance) {
		Geometry geometry1 = getGeometry(feature1);
		Geometry geometry2 = getGeometry(feature2);
		return geometryDisjoint(geometry1, geometry2, tolerance);
	}

	public boolean geometryDisjoint(String wkt1, String wkt2, double tolerance) {
		try {
			Geometry geometry1 = getGeometry(wkt1);
			Geometry geometry2 = getGeometry(wkt2);
			return geometryDisjoint(geometry1, geometry2, tolerance);
		} catch (ParseException e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro durante a validação de proximidade. Não foi possível processar a geometria.");
		}
	}

	public boolean isPuntal(Geometry geometry) {
		return Puntal.class.isAssignableFrom(geometry.getClass());
	}

	public boolean isLineal(Geometry geometry) {
		return Lineal.class.isAssignableFrom(geometry.getClass());
	}

	public boolean isPolygonal(Geometry geometry) {
		return Polygonal.class.isAssignableFrom(geometry.getClass());
	}

	private Geometry geometryPrecisionReducer(Geometry geometry) {
		if(ObjectUtil.isMemberClass(geometry.getClass(), Polygonal.class)){
			Geometry reduced = GeometryPrecisionReducer.reduce(geometry, new PrecisionModel(PrecisionModel.FLOATING));
			log.debug(">>>>> REDUCED GEOMETRY <<<<<" + System.getProperty("line.separator")	+ reduced.toText());
			return reduced;
		}
		return geometry;
	}

	public String geometryCentroide(String wkt, Integer codigoProjecao) {
		try {

			if(StringUtils.isEmpty(wkt)){
				throw new SGIErrorException("Geometria para o calculo do centroide não informada.");
			}
			String retornoSisla =  new MicroServiceGeoCarAreaImovelClient().getCentroideFromGeometry(wkt,codigoProjecao);
			Point point = getGeometry(retornoSisla).getCentroid();
			String coordenadas = getCoordenadas(point);

			return coordenadas.toString();
		} catch (ParseException e) {
			e.printStackTrace();
			throw new SGIErrorException("Não foi possível acessar o centróide do Poligono do Imóvel.");
		} catch (JSONException e) {
			e.printStackTrace();
			throw new SGIErrorException("Não foi possível acessar o centróide do Poligono do Imóvel.");
		}catch (Exception e){
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}

	private String getCoordenadas(Point point) {
		StringBuilder coordenadas = new StringBuilder();

		DecimalFormat format = new DecimalFormat("#.##");

		Object[] objects = grauDecimalToSegundoDecimal(point.getY());
		coordenadas.append(objects[0]).append("º ").append(objects[1])
				.append("' ").append(format.format(objects[2])).append("\"");

		coordenadas.append(", ");

		objects = grauDecimalToSegundoDecimal(point.getX());
		coordenadas.append(objects[0]).append("º ").append(objects[1])
				.append("' ").append(format.format(objects[2])).append("\" ");

		return coordenadas.toString();
	}

	public Point getPoint(String latitude, String longitude){

		Double latitudeTranformed = segundoDecimalToGrauDecimal(latitude);
		Double longitudeTranformed = segundoDecimalToGrauDecimal(longitude);

		String pontoString = "POINT("+longitudeTranformed+" "+latitudeTranformed+")";
		try {
			return (Point)new WKTReader().read(pontoString);
		} catch (ParseException e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro durante a validação de proximidade. Não foi possível processar a geometria.");
		}
	}

	public Geometry transformTo(Geometry geometry, String crsOrigin, String crsDestin){
		try {
			MathTransform mathTransform = CRS.findMathTransform(CRS.parseWKT(crsOrigin), CRS.parseWKT(crsDestin), true);
			return JTS.transform(geometry, mathTransform);
		} catch (MismatchedDimensionException e) {
			e.printStackTrace();
		} catch (TransformException e) {
			e.printStackTrace();
		} catch (FactoryException e) {
			e.printStackTrace();
		}
		return null;
	}

	public float[] extractValuesOfCoordinate(Double x, Double y, String urlMap) {
		File file = new File(urlMap);

		CoordinateReferenceSystem crs = CRSUtil.getSirgas2000();

		try {
			org.opengis.parameter.ParameterValue<OverviewPolicy> policy = AbstractGridFormat.OVERVIEW_POLICY.createValue();
			policy.setValue(OverviewPolicy.IGNORE);
			org.opengis.parameter.ParameterValue<String> gridsize = AbstractGridFormat.SUGGESTED_TILE_SIZE.createValue();
			org.opengis.parameter.ParameterValue<Boolean> useJaiRead = AbstractGridFormat.USE_JAI_IMAGEREAD.createValue();
			useJaiRead.setValue(true);

			// hint for CRS
			final Hints hint = new Hints();
			hint.put(Hints.DEFAULT_COORDINATE_REFERENCE_SYSTEM, crs);

			GridCoverage2D coverage = new GeoTiffReader(file, hint).read(new GeneralParameterValue[]{policy, gridsize, useJaiRead});
			DirectPosition position = new DirectPosition2D( crs, x, y);

			float[] sample = (float[]) coverage.evaluate( position );
			sample = coverage.evaluate( position, sample );

			return sample;

		} catch (IOException e) {
			e.printStackTrace();
			throw new SGIErrorException("Não foi possível realizar a leitura do arquivo Raster.");
		} catch (PointOutsideCoverageException e){
			e.printStackTrace();
			return new float[] {0.0f};
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro ao realizar a leitura do arquivo Raster.");
		}
	}

	public List<Geometry> transformMultiGeometryInListGeometries(Geometry geometry){
		int lenght = geometry.getNumGeometries();

		List<Geometry> polygons = new ArrayList<>();

		for (int i = 0; i < lenght; i++) {
			polygons.add(geometry.getGeometryN(i));
		}

		return polygons;
	}

	class ShapeEmpreendimento{
		String classe;
		Integer projecao;
		String the_geom;

		public ShapeEmpreendimento(String classe, Integer projecao, String the_geom){
			this.classe = classe;
			this.projecao = projecao;
			this.the_geom = the_geom;
		}

		public String getClasse(){
			return this.classe;
		}

		public Integer getProjecao(){
			return this.projecao;
		}

		public String getTheGeom(){
			return this.the_geom;
		}
	}

	public String getUnionFromShapeFile(String shapeFile) throws IOException {
		File file;
		String classe = null;
		String feicao = null;

		String realPath = path.replace(uploadURLPath, "");
		file = new File(realPath + shapeFile);

		Iterator<Feature> iterator;
		try {
			iterator = getFeatureIterator(file).iterator();

			while (iterator.hasNext()) {
				Feature feature = iterator.next();
				Collection<Property> properties = feature.getProperties();

				for (Property property : properties) {
					if (checkClasseRegex(property.getName().toString())) {
						if(classe != null) {
							if (property.getValue().toString().equals(classe)) {
								feicao = geometryUnion(feicao, normalizaWKT(getGeometryText(feature)));
							} else {
								throw new SGIErrorException("INFORME APENAS O SHAPE DO EMPREENDIMENTO atual, pois todas as outras áreas do imóvel serão recuperadas do CAR.");
							}
						}
						else {
							classe = property.getValue().toString();
							feicao = normalizaWKT(getGeometryText(feature));
						}
					}
				}
			}
		} catch (SGIException e) {
			throw  new SGIErrorException(e.getMessage());
		}
		return feicao;
	}

	private Boolean checkClasseRegex(String classe) {
		return classe != null && classe.matches(".*[cC][lL][aA][sS][sS][eE].*");
	}

	public Double getAreaFromShapeFileEmpreendimento(String shapeFile) {
		Double area;
		try{
			Geometry geo = getGeometry(shapeFile);
			area = new AreaFunction().getArea(geo);
			area = area / 10000;
			BigDecimal scaledArea = new BigDecimal(area).setScale(4, RoundingMode.HALF_UP);
			return scaledArea.doubleValue();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public String getClasseFromShapeFile(String shapeFile) throws IOException {
		File file;
		String classe = null;

		String realPath = path.replace(uploadURLPath, "");
		file = new File(realPath + shapeFile);

		Iterator<Feature> iterator;
		try {
			iterator = getFeatureIterator(file).iterator();

			while (iterator.hasNext()) {
				Feature feature = iterator.next();
				Collection<Property> properties = feature.getProperties();

				for (Property property : properties) {
					if (checkClasseRegex(property.getName().toString())) {
						classe = property.getValue().toString();
					}
				}
			}
		} catch (SGIException e) {
			throw new SGIErrorException("Não foi possível tentar recuperar a classe!");
		}
		return classe;
	}



	public String getWktClassePorClasse(Integer carId, Integer classe) throws Exception {
		CarAreaImovel carAreaImovel = new MicroServiceGeoCarAreaImovelClient().getAreaImovelFromClasse(carId,classe);
		if(carAreaImovel != null) {
			return getGeometry(carAreaImovel.getWkt()).toText();
		}
		return null;
	}

	public String getWktClassePorGrupo(Integer carId, Integer grupo) throws Exception {
		List<CarAreaImovel> carAreaImovels = new ArrayList<>();
		carAreaImovels = new MicroServiceGeoCarAreaImovelClient().getAreasImovelFromGrupo(carId,grupo);
		for (CarAreaImovel carAreaImovel: carAreaImovels) {
			if(carAreaImovel.getCl() == grupo){
				return getGeometry(carAreaImovel.getWkt()).toText();
			}
		}
		return null;
	}

	public String getWktByCarAndClasse(Integer carId, Integer classe) throws Exception {
		String wkt = new MicroServiceGeoCarAreaImovelClient().getAreaByCarAndClasse(carId, classe);
		return wkt;
	}


	public UnidadeConservacaoWrapper buscarGeomUnidadeCenservacao(String nomeUC) {
		UnidadeConservacaoWrapper unidadeConservacao = new UnidadeConservacaoWrapper();
		EntityManager emGis = Persistence.createEntityManagerFactory("siriemaGis").createEntityManager();

		String sql = "SELECT t1.nome_uc, st_asText(st_force2d(the_geom)) as the_geom FROM ucs_mosaico t1 WHERE t1.nome_uc = '"+nomeUC+"'";

		Query query = emGis.createNativeQuery(sql);
		List<Object[]> ucs = query.getResultList();
		for (Object[] uc : ucs) {
			unidadeConservacao.setNome((String)uc[0]);
			unidadeConservacao.setGeom((String)uc[1]);
		}
		return unidadeConservacao;
	}

	public Map<String, String> buscarBiomasMS() {
		Map<String, String> biomasMap = new HashMap<>();
		EntityManager emGis = Persistence.createEntityManagerFactory("siriemaGis").createEntityManager();

		String sql = "SELECT t1.cd_legenda, st_asText(the_geom) as the_geom FROM biomas_5milhoes t1";

		Query query = emGis.createNativeQuery(sql);
		List<Object[]> biomasList = query.getResultList();
		for (Object[] bioma : biomasList) {
			biomasMap.put((String)bioma[0], (String)bioma[1]);
		}
		return biomasMap;
	}

	public String converterGeometriaDeSirgas2000ParaOutraProjecaoWKT(String shapeWKT, String projecaoPonto) {

		EntityManager emGis = Persistence.createEntityManagerFactory("siriemaGis").createEntityManager();
		String sql ="SELECT st_astext(st_transform(ST_geomFromText('"+shapeWKT+"', 4674),"+projecaoPonto+"))";

		Query query = emGis.createNativeQuery(sql);
		List<String> areas =  query.getResultList();

		if(areas!=null & areas.size()>0){
			return areas.get(0);
		}
		return null;
	}

	public String converterProjecaoDeGeometriaWKT(String shapeWKT, Integer projecaoOriginal, Integer novaProjecao) {

		EntityManager emGis = Persistence.createEntityManagerFactory("siriemaGis").createEntityManager();
		String sql ="SELECT st_astext(st_transform(ST_geomFromText('"+shapeWKT+"', "+projecaoOriginal+"),"+novaProjecao+"))";

		Query query = emGis.createNativeQuery(sql);
		List<String> areas =  query.getResultList();

		if(areas!=null & areas.size()>0){
			return areas.get(0);
		}
		return null;
	}

	public boolean contains(Geometry geom1, Geometry geom2) {
		EntityManager emGis = Persistence.createEntityManagerFactory("siriemaGis").createEntityManager();
		String sql = "select st_contains(ST_geomFromText('"+geom1+"'), ST_geomFromText('"+geom2+"'))";
		Query query = emGis.createNativeQuery(sql);
		List<Boolean> results = query.getResultList();
		for (Boolean resultado: results) {
			if (resultado.equals(false)) {
				return false;
			}
		}return true;
	}

}

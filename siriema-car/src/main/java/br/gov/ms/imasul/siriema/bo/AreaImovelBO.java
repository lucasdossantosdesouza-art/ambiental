
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.client.sisla.*;
import br.gov.ms.imasul.siriema.bo.rule.ContaCorrenteTCRAEBO;
import br.gov.ms.imasul.siriema.client.MicroServiceGeoCarAreaImovelClient;
import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.domain.GrupoAreaImovel;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.util.GeoFeatureUtil;
import br.gov.ms.imasul.siriema.util.GeoUtil;
import br.gov.ms.imasul.siriema.util.NumberUtil;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import com.sun.xml.ws.fault.ServerSOAPFaultException;
import com.vividsolutions.jts.io.ParseException;
import org.apache.commons.collections.CollectionUtils;
import org.codehaus.jettison.json.JSONException;
import org.opengis.feature.Feature;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import javax.persistence.Query;
import javax.xml.soap.SOAPFault;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.*;

/**
 *
 */
@Default
@Stateless(name = "AreaImovelBO")
@Local(IAreaImovelBO.class)
public class AreaImovelBO extends BaseBO<AreaImovel> implements IAreaImovelBO {
	
	@Inject
	GeoFeatureUtil geoFeatureUtil;

	@Inject
    ContaCorrenteTCRAEBO contaCorrenteTCRAEBO;

	@Inject
	GeoUtil geoUtil;


	//Classe responsável por setar os valores dos atributos usados nos parametros do serviço 
	static class ServiceParam extends ParameterValue{
		public ServiceParam(String paramName, String paramValue){
			super();
			this.setName(paramName);
			//this.setValue(paramValue);
		}
	}
	
	@Override
	public List<AreaImovel> findByCarEClasse(CAR car, EnumSet<ClasseAreaImovel> setOfClasse) throws SGIException {
		try {
			return dao.<AreaImovel> runNamedQuery("AreaImovel.findAllByCarEClasse")
						.setParam("car", car)
						.setParam("classes", setOfClasse).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<AreaImovel> findByCarEGrupo(CAR car, EnumSet<GrupoAreaImovel> setOfClasse) throws SGIException {
		try {
			return dao.<AreaImovel> runNamedQuery("AreaImovel.findAllByCarEGrupo")
						.setParam("car", car)
						.setParam("grupo", setOfClasse).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public AreaImovel findAreaOrigemDocumentoByCar(CAR car) throws SGIException {
		try {
			return dao.<AreaImovel> runNamedQuery("AreaImovel.FindAreaOrigemDocumentoByCar")
					.setParam("car", car).getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public Double getSomaAreaByCarEClasse(CAR car, EnumSet<ClasseAreaImovel> setOfClasse) throws SGIException {
		try {
			Double soma = (Double) dao.getEntityManager()
									.createNamedQuery("AreaImovel.SomaAreaByCarEClasse")
										.setParameter("car", car)
										.setParameter("classes", setOfClasse)
											.getSingleResult();
			
			return (soma != null) ? soma : 0.0;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public Double getAreaByCar (CAR car, EnumSet<ClasseAreaImovel> setOfClasse) throws SGIException {
		try {
			Query area = dao.getEntityManager()
					.createNamedQuery("AreaImovel.findAreaByCarAndClasse")
					.setParameter("car", car)
					.setParameter("classes", setOfClasse)
					.setFirstResult(0)
					.setMaxResults(1);

			return area.getResultList().size() > 0 ? (Double) area.getSingleResult() : 0.0;

		}catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}


	@Override
	public double getValorDaAreaDoImovel(ClasseAreaImovel classe, Map<ClasseAreaImovel, Double> areasImovel, CAR model){
		if (classe != null) {
			if (!areasImovel.containsKey(classe)) {
				Double area = getSomaAreaByCarEClasse(model, EnumSet.of(classe));
				if (area != null && area > 0.0d) {
					areasImovel.put(classe, area);
				} else {
					return 0.0d;
				}
			}
			return areasImovel.get(classe);
		} else {
			return 0.0d;
		}
	}

	private double getDoubleFormatado(BigDecimal value){
	    if(value == null) return 0.0;
        return formataDecimal(value).doubleValue();
    }

    public BigDecimal formataDecimal(BigDecimal value){
        BigDecimal numFormatado  = value.setScale(2, BigDecimal.ROUND_UP);
        return numFormatado;
    }

    private DecimalFormat getApplicationDecimalFormat() {
        Locale brasil = new Locale( "pt", "BR" );
        DecimalFormat numberFormat = new DecimalFormat( "#######0.0000", new DecimalFormatSymbols( brasil ) );
        numberFormat.setParseBigDecimal( true );
        numberFormat.setDecimalSeparatorAlwaysShown( true );
        numberFormat.setMinimumFractionDigits( 4 );
        return numberFormat;
    }

    @Override
    public double descontarAreaDoBiomaMataAtlanticaNoBiomaPantanal(Map<ClasseAreaImovel, Double> areasImovel, CAR model, Bioma mataAtlantica){
//        return getValorDaAreaDoImovel(ClasseAreaImovel.AREA_DE_USO_RESTRITO_DE_PANTANAL_OU_PLANICIE_PANTANEIRA,areasImovel,model);
		return 0.0;
    }

	@Override
	public Double getSomaAreaByCarEGrupo(CAR car, EnumSet<GrupoAreaImovel> setOfGrupo) throws SGIException {
		try {
			Double soma = (Double) dao.getEntityManager()
									.createNamedQuery("AreaImovel.SomaAreaByCarEGrupo")
										.setParameter("car", car)
										.setParameter("grupo", setOfGrupo)
											.getSingleResult();
			
			return (soma != null) ? soma : 0.0;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Audited
	@Override
	public AreaImovel save(AreaImovel model) throws SGIException {
		try {
			model = super.save(model);
			dao.flush();
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public Integer insertAreaImovelFromFeature(String wkt, Integer car, Integer areaReferencia, Integer classe, String projecao, Integer grupo) throws SGIException{
		try {
			Sisla client = new Sisla();
			SislaPortType service = client.getSislaPort();
			
//			String WKT = geoUtil.featureToWKT(wkt);
			List<ParameterValue> parameters = new ArrayList<ParameterValue>();
		
			parameters.add(new ServiceParam("car", car.toString()));
			parameters.add(new ServiceParam("referencia", areaReferencia.toString()));
			parameters.add(new ServiceParam("classe", classe.toString()));
			parameters.add(new ServiceParam("wkt", wkt));
			parameters.add(new ServiceParam("projecao", projecao));
			parameters.add(new ServiceParam("grupo", grupo.toString()));
			
			ArrayOfParameterValue arrayOfParameterValue = new ArrayOfParameterValue();
			arrayOfParameterValue.getParameterValue().addAll(parameters);
			
			InsertAreaImovelRequestType request = new InsertAreaImovelRequestType();
			request.setParameters(arrayOfParameterValue);
			Integer id = service.insertAreaImovel(request).getReturn();
			
			return id;
		} catch (ServerSOAPFaultException e) {
			SOAPFault fault = e.getFault();
			String faultMessage = fault.getFaultString();
			if (fault.getFaultCode().equals("1")) {
				throw new SGIErrorException(faultMessage);
			} else {
				throw new SGIErrorException("Ocorreu um erro no ShapeFile, favor verificar seu arquivo e tentar novamente.");
			}
		}
		catch (Exception e) {
			throw new SGIErrorException(" "+e);
		}
	}
	
	@Override
	public void deleteAreaImovelFromGISByAreaReferencia(Integer idReferencia) throws SGIException{
		try {
			Sisla client = new Sisla();
			SislaPortType service = client.getSislaPort();
			
			List<ParameterValue> parameters = new ArrayList<ParameterValue>();
			
			parameters.add(new ServiceParam("referencia", idReferencia.toString()));
			
			ArrayOfParameterValue arrayOfParameterValue = new ArrayOfParameterValue();
			arrayOfParameterValue.getParameterValue().addAll(parameters);
			
			DelAreaImovelRequestType request = new DelAreaImovelRequestType();
			request.setParameters(arrayOfParameterValue);
			service.delAreaImovel(request).getReturn();
			
		} catch (ServerSOAPFaultException e) {
			SOAPFault fault = e.getFault();
			String faultMessage = fault.getFaultString();
			if (fault.getFaultCode().equals("1")) {
				throw new SGIErrorException(faultMessage);
			} else {
				throw new SGIErrorException("Ocorreu um erro no ShapeFile, favor verificar seu arquivo e tentar novamente.");
			}
		}catch (Exception e) {
			throw new SGIErrorException(" "+e);
		}
	}

	@Override
	public void deleteFromShapeByCAR(CAR car) throws SGIException {
		dao.getEntityManager()
				.createNamedQuery("AreaImovel.deleteFromShapeByCar")
					.setParameter("car", car)
						.executeUpdate();
	}
	
	@Override
	public boolean deleteAreaImovelByCar(Integer idCar) throws SGIException{
		try {
			/*Sisla client = new Sisla();
			SislaPortType service = client.getSislaPort();
			
			List<ParameterValue> parameters = new ArrayList<ParameterValue>();
			
			parameters.add(new ServiceParam("car", idCar.toString()));
			
			ArrayOfParameterValue arrayOfParameterValue = new ArrayOfParameterValue();
			arrayOfParameterValue.getParameterValue().addAll(parameters);
			
			DelAreaImovelFromCarRequestType request = new DelAreaImovelFromCarRequestType();
			request.setParameters(arrayOfParameterValue);
			service.delAreaImovelFromCar(request).isReturn();*/

			return new MicroServiceGeoCarAreaImovelClient().deleteAreasImovel(idCar);
			
		} catch (ServerSOAPFaultException e) {
			SOAPFault fault = e.getFault();
			String faultMessage = fault.getFaultString();
			if (fault.getFaultCode().equals("1")) {
				throw new SGIErrorException(faultMessage);
			} else {
				throw new SGIErrorException("Ocorreu um erro ao deletar. Tente novamente ou entre em contato com nosso suporte.");
			}
		}catch (Exception e) {
			throw new SGIErrorException("Ocorreu um erro ao deletar. Tente novamente ou entre em contato com nosso suporte. "+e);
		}
	}
	
	@Override
	public AreaImovel saveAreaImovelReservaLegalAprovada(CAR car, List<DocumentoReservaLegalAprovada> documentosReservaLegalAprovadas) throws SGIException{
		try {
			AreaImovel areaImovel = null;
			List<ParameterValue> parameters = new ArrayList<ParameterValue>();
			Map<Projecao, List<Feature>> map = new HashMap<>();
			List<Feature> features = new ArrayList<>();
			Double areaTotal = 0.0d;
			for(DocumentoReservaLegalAprovada documento : documentosReservaLegalAprovadas){
				if(documento.getProcessoTermo() != null){
					if(documento.getProcessoTermo().getEmpreendimento().getShapeFileSHP() != null){
						String[] arrayClasse = new String []{documento.getTipoDocumentoReservaLegal().getClasse().toString()};
						features.addAll(geoFeatureUtil.getFeaturesByProperty(documento.getProcessoTermo().getEmpreendimento().getShapeFileSHP(), "classe", arrayClasse));
						if(!map.containsKey(documento.getProcessoTermo().getEmpreendimento().getProjecao())){
							map.put(documento.getProcessoTermo().getEmpreendimento().getProjecao(), new ArrayList<>(features));
						} else {
							map.get(documento.getProcessoTermo().getEmpreendimento().getProjecao()).addAll(features);
						}
						areaTotal += geoFeatureUtil.getSomaAreasFromFeatures(features, documento.getProcessoTermo().getEmpreendimento().getProjecao().getWkt());
						features.clear();
					}
				}
			}
			if(!map.isEmpty()){
				areaImovel = new AreaImovel();
				areaImovel.setClasse(ClasseAreaImovel.RESERVA_LEGAL_AVERBADA);
				areaImovel.setGrupo(GrupoAreaImovel.RESERVA_LEGAL);
				areaImovel.setArea(areaTotal);
				areaImovel.setOrigemDocumento(true);
				areaImovel.setCAR(car);
				areaImovel = save(areaImovel);
				
				for(Projecao projecao : map.keySet()){
					for(Feature feature : map.get(projecao)){
						String the_geom = feature.getProperty("the_geom").getValue().toString();
						parameters.add(new ServiceParam("carjson", buildJSONParameter(areaImovel, the_geom, projecao)));
					}
				}
				insertAreaImovelFromFeature(parameters);
			}
			return areaImovel;
		} catch(Exception e){
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro ao processar os Documentos de Reserva Legal, favor verificar seu arquivo e tentar novamente.");
		}
	}
	
	@Override
	public Integer insertAreaImovelFromFeature(List<ParameterValue> parameters) throws SGIException{
		try {
			Sisla client = new Sisla();
			SislaPortType service = client.getSislaPort();
				
			ArrayOfParameterValue arrayOfParameterValue = new ArrayOfParameterValue();
			arrayOfParameterValue.getParameterValue().addAll(parameters);
			
			InsertAreaImovelReservaLegalRequestType request = new InsertAreaImovelReservaLegalRequestType();
			request.setParameters(arrayOfParameterValue);
			Integer id = service.insertAreaImovelReservaLegal(request).getReturn();
			
			return id;
		} catch (ServerSOAPFaultException e) {
			SOAPFault fault = e.getFault();
			String faultMessage = fault.getFaultString();
			if (fault.getFaultCode().equals("1")) {
				throw new SGIErrorException(faultMessage);
			} else {
				throw new SGIErrorException("Ocorreu um erro no ShapeFile, favor verificar seu arquivo e tentar novamente.");
			}
		}
		catch (Exception e) {
			throw new SGIErrorException("Ocorreu um erro ao processar o arquivo ShapeFile. Tente novamente ou entre em contato com nosso suporte. "+e);
		}
	}
	
	public String buildJSONParameter(AreaImovel areaImovel, String wkt, Projecao projecao){
		
		StringBuffer buffer = new StringBuffer();
		buffer.append("{");
		buffer.append(buildJSONPairValue("car", areaImovel.getCAR().getId().toString(),true));
		buffer.append(buildJSONPairValue("referencia", areaImovel.getId().toString(),true));
		buffer.append(buildJSONPairValue("classe", String.valueOf(areaImovel.getClasse().getCodigo()),true));
		buffer.append(buildJSONPairValue("grupo", String.valueOf(areaImovel.getClasse().getGrupo().getCodigo()),true));
		buffer.append(buildJSONPairValue("wkt", wkt,true));
		buffer.append(buildJSONPairValue("projecao", projecao.getCodigo(),false));
		buffer.append("}");
		return buffer.toString();
	}

	public String buildJSONPairValue(String key, String value, boolean comma){
		String result =  "\""+key+"\":"+"\""+value+"\"";
		if(comma)
			result = result+",";
		return result;
	}
	
	@Override
	public void deleteAreaImovelOrigemDocumentoByCAR(CAR car) throws SGIException{
		try {
			AreaImovel areaImovel = findAreaOrigemDocumentoByCar(car);
			if(areaImovel != null){	
				deleteAreaImovelFromGISByAreaReferencia(areaImovel.getId());
				delete(areaImovel);
			}
		} catch (SGIException e) {
			throw new SGIErrorException("Ocorreu um erro ao processar a Reserva Legal Aprovada. Tente novamente ou entre em contato com nosso suporte.");
		}
	}
	
	@Audited
	@Override
	public List<AreaImovel> save(List<AreaImovel> list){
		List<AreaImovel> listAreaImovel = new ArrayList<AreaImovel>();
		try {
			for(AreaImovel obj : list){
				listAreaImovel.add(super.save(obj));
			}

			return listAreaImovel;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public AreaImovel getById(Integer id) {
		return dao.getEntityManager().find(AreaImovel.class, id);
	}
	
	@Override
	public List<AreaImovel> getAreasImoveis(CAR car) throws SGIException {
		try {
			return dao.<AreaImovel> runNamedQuery("AreaImovel.findAllByCAR")
					.setParam("cAR", car).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public AreaImovel getAreaImovelWithGeometryByCarAndClasse(CAR car, ClasseAreaImovel classe){
//		try {
//			List<AreaImovel> areas = findByCarEClasse(car, EnumSet.of(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE));
//			if(CollectionUtils.isNotEmpty(areas)){
//				contaCorrenteTCRAEBO.deleteContas((Map<ClasseAreaImovel, AreaImovel>) areas);
//				return null;
//			}
//			areas.get(0).setGeometry(geoUtil.getWktClassePorGrupo(car.getId(), classe.getCodigo()));
//			return areas.get(0);
//		} catch (JSONException | ParseException e) {
//			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
//		}catch (Exception e) {
//			logger.error(e.getMessage(), e);
			return null;
//		}
	}

	@Override
	public AreaImovel findByCarAndClasse(CAR car, EnumSet<ClasseAreaImovel> setOfClasse) throws SGIException {
		try {
			return dao.<AreaImovel> runNamedQuery("AreaImovel.findByCarAndClasse")
					.setParam("car", car)
					.setParam("classe", setOfClasse).getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<AreaImovel> findByCarAndClasses(CAR car, EnumSet<ClasseAreaImovel> setOfClasse) throws SGIException {
		try {
			return dao.<AreaImovel> runNamedQuery("AreaImovel.findByCarAndClasse")
					.setParam("car", car)
					.setParam("classe", setOfClasse).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public Double obterAreaPropostaReservaLegalPeloCAR(CAR car) {
		if (car != null) {

			Double areaRemanescente;
			Double areaRestauracao;
			Double areaAprovada;

			areaRemanescente = getSomaAreaByCarEClasse(car, EnumSet.of(ClasseAreaImovel.RESERVA_LEGAL_PROPOSTA));
			areaRestauracao = getSomaAreaByCarEClasse(car, EnumSet.of(ClasseAreaImovel.RESERVA_LEGAL_A_RECOMPOR));
			areaAprovada = getSomaAreaByCarEClasse(car, EnumSet.of(ClasseAreaImovel.RESERVA_LEGAL_AVERBADA));

			areaRemanescente = areaRemanescente != null ? areaRemanescente : 0.0;
			areaRestauracao = areaRestauracao != null ? areaRestauracao : 0.0;
			areaAprovada = areaAprovada != null ? areaAprovada : 0.0;
			return (NumberUtil.format(areaRestauracao, 4) + NumberUtil.format(areaRemanescente, 4) + NumberUtil.format(areaAprovada, 4));
		}
		return null;
	}
}
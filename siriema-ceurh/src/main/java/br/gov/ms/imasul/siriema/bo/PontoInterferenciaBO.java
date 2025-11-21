package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.client.sisla.ParameterValue;
import br.gov.ms.imasul.siriema.client.MicroServiceGeoPontoInterferenciaClient;
import br.gov.ms.imasul.siriema.domain.PontoInterferencia;
import br.gov.ms.imasul.siriema.entity.Barramento;
import br.gov.ms.imasul.siriema.util.GeoUtil;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.json.simple.parser.ParseException;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import java.io.IOException;

@Default
@Local(IPontoInterferenciaBO.class)
@Stateless(name = "PontoInterferenciaBO")
public class PontoInterferenciaBO extends BaseBO<br.gov.ms.imasul.siriema.entity.PontoInterferencia> implements IPontoInterferenciaBO {
	
	@Inject	GeoUtil geoUtil;
	
	//Classe responsável por setar os valores dos atributos usados nos parametros do serviço 
	static class ServiceParam extends ParameterValue {
		public ServiceParam(String paramName, String paramValue) {
			super();
			this.setName(paramName);
			this.setValue(paramValue);
		}
	}
	
	@Override
	public Integer insertPontoInterferenciaGIS(br.gov.ms.imasul.siriema.entity.PontoInterferencia model, String numero, boolean ativo) throws SGIErrorException{
		try {
			String pontoInterferenciaWKT = getPontoInterferenciaWKT(model);
			String projecao = model.getProjecaoLocalizacaoPonto().getCodigo();
			
			return addPontoInterferenciaGIS(ativo, projecao, pontoInterferenciaWKT, numero);
		} catch (Exception e) { 
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}

	
	
	@Override
	public void delete(br.gov.ms.imasul.siriema.entity.PontoInterferencia model) throws SGIException {
		super.delete(model);
	}

	@Override
	public String getPontoInterferenciaWKT(br.gov.ms.imasul.siriema.entity.PontoInterferencia model) {
		String longitude;
		String latitude;
		
		if(geoUtil == null){
			geoUtil = new GeoUtil();
		}
		
		if(model instanceof Barramento){
			longitude = geoUtil.segundoDecimalToGrauDecimal(((Barramento) model).getLongitudeEixo()).toString();
			latitude = geoUtil.segundoDecimalToGrauDecimal(((Barramento) model).getLatitudeEixo()).toString();
		}else{
			longitude = geoUtil.segundoDecimalToGrauDecimal(model.getLongitude()).toString();
			latitude = geoUtil.segundoDecimalToGrauDecimal(model.getLatitude()).toString();
		}
		return "POINT(" + longitude + " " + latitude + ")";
	}
	
	/*Atualiza o ponto de interferencia no sisla */
	public Integer modPontoInterferenciaGIS(boolean ativo, Integer projecao, String longitude, String latitude, String numero){
		longitude = geoUtil.segundoDecimalToGrauDecimal(longitude).toString();
		latitude = geoUtil.segundoDecimalToGrauDecimal(latitude).toString();

		PontoInterferencia pontoInterferencia = new PontoInterferencia(null, ativo, null, null, null, numero, projecao, null, null, "POINT(" + longitude + " " + latitude + ")",null);
		try {
			return new MicroServiceGeoPontoInterferenciaClient().alteraPontoInterferencia( pontoInterferencia );
		} catch (Exception e) {
				e.printStackTrace();
		}

		return null;
	}
	
	/*Insere um novo ponto de insterferencia no sisla*/
	@Override
	public Integer addPontoInterferenciaGIS(boolean ativo, String projecao, String wkt, String numero) {

		PontoInterferencia pontoInterferencia = new PontoInterferencia(null, ativo, null, null, null, numero, Integer.parseInt(projecao), null, null, wkt,null);
		try {
			return new MicroServiceGeoPontoInterferenciaClient().savePontoInterferencia( pontoInterferencia );
		} catch (Exception e) {
			throw new SGIErrorException( "Ocorreu um erro ao inserir o Ponto de Interferencia." );
		}
	}
	
	@Override
	public Boolean ativarDesativarPontoInterferencia(br.gov.ms.imasul.siriema.entity.PontoInterferencia ponto, boolean ativarDesativar){
		PontoInterferencia pontoInterferencia = new PontoInterferencia(ponto.getGeometry(), ativarDesativar, null, null, null, null, null, null, null, null, null);
		try {
			return new MicroServiceGeoPontoInterferenciaClient().alteraSituacaoPontoInterferencia( pontoInterferencia );
		}catch (Exception e) {
			throw new SGIErrorException( "Ocorreu um erro ao ativar/desativar o Ponto de Interferencia." );
		}
	}
}

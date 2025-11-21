package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.client.MicroServiceGeoCarAreaImovelTcraeClient;
import br.gov.ms.imasul.siriema.client.MicroServiceGeoIndigenaClient;
import br.gov.ms.imasul.siriema.client.MicroServiceGeoUnidadeConservacaoClient;
import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.domain.SituacaoTcraeCar;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.util.GeoUtil;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.io.ParseException;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.http.client.ClientProtocolException;
import org.codehaus.jackson.map.ObjectMapper;
import org.codehaus.jettison.json.JSONException;

import javax.ejb.EJB;
import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import java.io.Serializable;
import java.util.*;
import java.util.Map.Entry;

@Default
@Stateless
@LocalBean
public class ValidaSobreposicoesCRAEBO implements Serializable{

	private static final long serialVersionUID = 1L;

	private static double TOLERANCE_BUFFER = -0.05; // 5 cent?metros

	private Map<ClasseAreaImovel, AreaImovel> feicoesShape;

	private AreaImovel areaCRAE;

	private AreaImovel areaUmida;

	private List<AreaImovel> areasMatriculaIndividualizada = new ArrayList<AreaImovel>();

	@EJB
	NumeroMatriculaCarBO matriculaCarBO;

	@EJB
	ITcraeCarBO tcraeCarBO;

	@EJB ValidaNumeroMatriculaTcraeBO validaNumeroMatriculaTcraeBO;

	List<String> geoInterctionsMatriculasCRAE = new ArrayList<>();

	private Map<ClasseAreaImovel, AreaImovel> feicoesPerimetroMatriculasIndividualizadas = new HashMap<>();

	@Inject
	private GeoUtil geoUtil;

	private List<NumeroMatriculaCar> matriculas = new ArrayList<>();

	public void validaSobreposicoesCRAE(Map<ClasseAreaImovel, AreaImovel> feicoesShape, Projecao projecao, Integer tcraeId) throws Exception {
		this.feicoesShape = feicoesShape;
//		AreaImovel areaOriginal = feicoesShape.get(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE);
//		this.areaCRAE = new AreaImovel(areaOriginal.getArea(), areaOriginal.getLargura(),
//				areaOriginal.getMatricula(), areaOriginal.getOrigemDocumento(), areaOriginal.getCAR(),
//				areaOriginal.getClasse(), areaOriginal.getGrupo(), areaOriginal.getReferencia(), areaOriginal.getGeometry());

		if (getAreaCRAE() != null){
			String areaBuffer = geoUtil.geometryBuffer(areaCRAE.getGeometry(),
					areaCRAE.getCAR().getProjecaoGeorreferenciamento().getWkt(),
					TOLERANCE_BUFFER, false).toText();

			this.getAreaCRAE().setGeometry(areaBuffer);
		}

		this.setAreasMatriculaIndividualizada(getListAreasMatriculasIndividualizadas());

		if (getAreaCRAE() != null) {
			validaSobreposicaoComAreaUmida();
			validaSobreposicaoComTerrasIndigenas();
			validaSobreposicaoComUnidadeConservacao();
//			validaSobreposicaoComOutroTCRAE(feicoesShape.get(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE).getGeometry(),
//											feicoesShape.get(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE).getClasse(), projecao,tcraeId);
		}

	}

	public void validaSobreposicaoComUnidadeConservacao() throws JSONException, ClientProtocolException, Exception {

		List<Boolean> validaTcraeSobreUC = new MicroServiceGeoUnidadeConservacaoClient().validaRemanescenteVegetacaoRLTotalmenteSobreUC(getAreaCRAE()
						.getGeometry(),
				getAreaCRAE().getCAR().getProjecaoGeorreferenciamento().getCodigo());

		if (CollectionUtils.isNotEmpty(validaTcraeSobreUC)) {
				throw new SGIWarnException( "A solicitação de instituição de Título de Cotas de Reserva Ambiental Estadual sobre Unidade de Consevação de Proteção Integral e Domínio Público está suspensa. Para maiores informações procure ÓRGÃO AMBIENTAL." );
		}
	}

	public void validaSobreposicaoComOutroTCRAE(String geometry, ClasseAreaImovel classe, Projecao projecao, Integer tcrae) throws Exception {
		try {
			List<Integer> intersecta =  new MicroServiceGeoCarAreaImovelTcraeClient().validaInterseccaoAreaTcrae( geometry, classe.getCodigo() , Integer.parseInt(projecao.getCodigo()),tcrae);
			if(CollectionUtils.isNotEmpty(intersecta)){
				for (Integer tcraeId : intersecta ) {
					TcraeCar tcraeCar = tcraeCarBO.findById(TcraeCar.class, tcraeId);
					if(tcraeCar != null && !EnumSet.of(SituacaoTcraeCar.EXCLUIDO, SituacaoTcraeCar.RECUSADO).contains(tcraeCar.getSituacaoTcraeCar())){
						throw new SGIWarnException("O arquivo shape está em conflito com outra proposta de TCRAE já existente no sistema. Corrija o arquivo shape e processe novamente.");
					}
				}

			}
		} catch (Exception e) {
			throw new SGIWarnException(e.getMessage());
		}
	}

	public boolean possuiUCDominioPublicoAndProtecaoIntegralByCAR(CAR car) throws  Exception {
		if (ObjectUtil.allNotNull(car, car.getId())) {
			return new MicroServiceGeoUnidadeConservacaoClient().
					possuiUCDominioPublicoAndProtecaoIntegralByIdCAR(car.getId());
		}
		return false;
	}


	public List<AreaImovel> getListAreasMatriculasIndividualizadas(){
//		for (Entry<ClasseAreaImovel, AreaImovel>  feicao : feicoesShape.entrySet()) {
//			if (feicao.getKey().equals(ClasseAreaImovel.AREA_DO_PERIMETRO_DAS_MATRICULAS_INDIVIDUALIZADAS)) {
//				getAreasMatriculaIndividualizada().add(feicao.getValue());
//			}
//		}
		return getAreasMatriculaIndividualizada();
	}

	public void validaSobreposicaoComTerrasIndigenas() throws  Exception {

		List<String> intersectAreaIndigena = new MicroServiceGeoIndigenaClient()
				.getTerrasIndigenasSobreImovel(getAreaCRAE()
								.getGeometry(),
						Integer.parseInt(getAreaCRAE().getCAR().getProjecaoGeorreferenciamento().getCodigo()));

		if(CollectionUtils.isNotEmpty(intersectAreaIndigena)){
			throw new SGIWarnException(
					"Não é possível instituir Título de Cotas de Reserva Ambiental - TCRAE dentro de terras indígenas.");
		}
	}

	public void validaSobreposicaoComAreaUmida() {

		Boolean estaSobreAreaUmida = areasTemInterseccao(getAreaCRAE(), getAreaUmida());
		
		if (estaSobreAreaUmida) {
			throw new SGIWarnException(
					"A feição de Área para Constituição de CRAE não pode se sobrepor a feições de Áreas Úmidas. "
							+ "Por favor corrija essas feições do seu arquivo e o reprocesse.");
		}
	}

    private void salvarMatriculaTcrae(List<NumeroMatriculaCar> matriculas) throws Exception {
	    matriculaCarBO.saveAll(matriculas);
    }

	public void  validaNumeroMatriculaCar(Map<Integer, AreaImovel> feicoes, TcraeCar tcraeCar) throws Exception {
		validaMatriculaComDocumentoPropriedade(tcraeCar, feicoes);
		List<NumeroMatriculaCar> numeroMatriculasCars = matriculaCarBO.findNumeroMatriculasByTCRAECar(tcraeCar);
		if (CollectionUtils.isNotEmpty(numeroMatriculasCars)) {
			atualizaNumeroMatriculasIntersectsTcrae(tcraeCar, numeroMatriculasCars, feicoes);
		} else {
			createNumeroMatriculasIntersectsTcrae(feicoes, tcraeCar);
		}
	}

	private void validaMatriculaComDocumentoPropriedade(TcraeCar tcraeCar, Map<Integer, AreaImovel> feicoes) {
		CarConcluido carConcluido = new CarConcluido(tcraeCar.getCar(),null, tcraeCar.getCar().getDocumentoPropriedadeImoveis(),
				null,null,null,null,null,
				null);
		List<String> matriculas = new ArrayList<>();

		for (Map.Entry<Integer, AreaImovel> feicao : feicoes.entrySet()) {
			matriculas.add(feicao.getValue().getMatricula());
		}

		String validaMatriculaComDocumentoPropriedade = validaNumeroMatriculaTcraeBO.validaDocumentoNumeroMatriculaClasse145(carConcluido, matriculas);
		if (StringUtils.isNotEmpty(validaMatriculaComDocumentoPropriedade)) {
			throw new SGIWarnException(validaMatriculaComDocumentoPropriedade);
		}
	}

	public void atualizaNumeroMatriculasIntersectsTcrae(TcraeCar tcraeCar, List<NumeroMatriculaCar> numeroMatriculasCars,
														Map<Integer, AreaImovel> feicoes) {
		try {
			matriculaCarBO.removeMatriculas(numeroMatriculasCars);
			tcraeCar.getMatriculas().clear();
			List<NumeroMatriculaCar> matriculasAtualizadas = new ArrayList<>();

			for(AreaImovel areaImovel : feicoes.values()){
				NumeroMatriculaCar numeroMatriculaCar = new NumeroMatriculaCar();
				numeroMatriculaCar.setCar(tcraeCar.getCar());
				numeroMatriculaCar.setGeometry(areaImovel.getGeometry());
				numeroMatriculaCar.setNumeroMatricula(areaImovel.getMatricula());
				numeroMatriculaCar.setTcraeCar(tcraeCar);
				numeroMatriculaCar.setVinculadaAoTcrae(true);
				matriculasAtualizadas.add(numeroMatriculaCar);

			}
			tcraeCar.setMatriculas(matriculasAtualizadas);
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException("Erro ao atualizar matrícula ao criar um novo TCRAE");
		}
	}

    public void createNumeroMatriculasIntersectsTcrae(Map<Integer, AreaImovel> feicoesIntersectsTcrae,
                                                      TcraeCar tcraeCar) {
		try {
			NumeroMatriculaCar novaMatricula;
			matriculas.clear();
			for (AreaImovel feature : feicoesIntersectsTcrae.values()) {
				novaMatricula = new NumeroMatriculaCar();
				novaMatricula.setCar(tcraeCar.getCar());
				novaMatricula.setGeometry(feature.getGeometry());
				novaMatricula.setNumeroMatricula(feature.getMatricula());
				novaMatricula.setTcraeCar(tcraeCar);
				novaMatricula.setVinculadaAoTcrae(true);
				matriculas.add(novaMatricula);
			}
			tcraeCar.setMatriculas(matriculas);
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException("Erro ao inserir matrícula ao criar um novo TCRAE");
		}
	}
	
	private List<String> filterGeometriesByIntersectsTcrae(List<String> feicoesMatriculas) throws ParseException {
		
		List<String> feicoesIntersects = new ArrayList<>();

		for (String feature : feicoesMatriculas) {
			
			Geometry geometry  = geoUtil.getGeometry(feature);

			if (geoUtil.geometryIntersects(areaCRAE.getGeometry(), geometry.toString())) {
				feicoesIntersects.add(feature);
			}
		}
		
		return feicoesIntersects;
	}

	private Boolean areasTemInterseccao(AreaImovel areaCRAE, AreaImovel areaUmida) {
		if (areaUmida != null) {
			
			if (geoUtil.getArea(geoUtil.geometryIntersection(areaCRAE.getGeometry(),
					areaUmida.getGeometry()) ) > 0 ) {
				return true;
			}
		}
		return false;
	}

	public AreaImovel getAreaCRAE() {
		return areaCRAE;
	}

	public void setAreaCRAE(AreaImovel areaCRAE) {
		this.areaCRAE = areaCRAE;
	}

	public List<AreaImovel> getAreasMatriculaIndividualizada() {
		return areasMatriculaIndividualizada;
	}

	public void setAreasMatriculaIndividualizada(List<AreaImovel> areasMatriculaIndividualizada) {
		this.areasMatriculaIndividualizada = areasMatriculaIndividualizada;
	}

	public AreaImovel getAreaUmida() {
		return areaUmida;
	}

	public void setAreaUmida(AreaImovel areaUmida) {
		this.areaUmida = areaUmida;
	}

	

	public NumeroMatriculaCarBO getMatriculaCarBO() {
		return matriculaCarBO;
	}

	public void setMatriculaCarBO(NumeroMatriculaCarBO matriculaCarBO) {
		this.matriculaCarBO = matriculaCarBO;
	}

	public Map<ClasseAreaImovel, AreaImovel> getFeicoesShape() {
		return feicoesShape;
	}

	public void setFeicoesShape(Map<ClasseAreaImovel, AreaImovel> feicoesShape) {
		this.feicoesShape = feicoesShape;
	}
}

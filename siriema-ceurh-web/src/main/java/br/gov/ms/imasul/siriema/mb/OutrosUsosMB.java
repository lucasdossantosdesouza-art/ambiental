package br.gov.ms.imasul.siriema.mb;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.ICorpoDaguaBO;
import br.gov.ms.imasul.siriema.bo.MunicipioBO;
import br.gov.ms.imasul.siriema.domain.DominioCorpoDagua;
import br.gov.ms.imasul.siriema.entity.CorpoDagua;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.entity.OutrosUsos;
import br.gov.ms.imasul.siriema.util.GeoUtil;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

import java.util.Collections;
import java.util.List;

/**
 * ManagedBean de Outros Usos
 * 
 * @author Helton M. Leite
 * @since 28/03/2012
 * @version 1.0
 */
@Named
@ConversationScoped
public class OutrosUsosMB extends BaseMB<OutrosUsos> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private boolean showDescricaoCorpoDagua = false;

	@EJB IBaseBO<OutrosUsos> outrosUsosBO;

	@EJB
	ICorpoDaguaBO corpoDaguaBO;

	@Inject GeoUtil geoUtil;
	@Inject MunicipioBO municipioBO;

	/**
	 * @return the showDescricaoCorpoDagua
	 */
	public boolean getShowDescricaoCorpoDagua() {
		return showDescricaoCorpoDagua;
	}

	/**
	 * @param showDescricaoCorpoDagua the showDescricaoCorpoDagua to set
	 */
	public void setShowDescricaoCorpoDagua(boolean showDescricaoCorpoDagua) {
		this.showDescricaoCorpoDagua = showDescricaoCorpoDagua;
	}

	public void setCoordenadas() {
		
		validacaoUtil
		.assertRequired(model.getCoordenada().getProjecao(),"Projeção - Preenchimento obrigatório.", "inserirCoordenadasDialog")
		.assertRequired(model.getCoordenada().getLatitude(),"Latitude - Preenchimento obrigatório.", "inserirCoordenadasDialog")
		.assertRequired(model.getCoordenada().getLongitude(),"Longitude - Preenchimento obrigatório.", "inserirCoordenadasDialog")
		.assertRequired(model.getCoordenada().getAltimetria(),"Altimetria - Preenchimento obrigatório.", "inserirCoordenadasDialog");
		
		if (!validacaoUtil.isValid())return;


		model.setLatitude(model.getCoordenada().getLatitude());
		model.setLongitude(model.getCoordenada().getLongitude());
		model.setProjecaoLocalizacaoPonto(model.getCoordenada().getProjecao());
		model.setAltimetria(model.getCoordenada().getAltimetria());
		
		model.setLatitudeSaida(model.getCoordenadaSaida().getLatitude());
		model.setLongitudeSaida(model.getCoordenadaSaida().getLongitude());
		model.setAltimetriaSaida(model.getCoordenadaSaida().getAltimetria());
		
		

		// Recuperação do município através coordenada
		try {
			model.setMunicipioPonto(null);
			Municipio municipio = municipioBO.buscarMunicipio(model.getCoordenada());
			model.setMunicipioPonto(municipio);
		} catch (SGIException e) {
			facesUtil.addMessage("attr_municipio", e);
		}
		
		// Recuperação da sub-bacia através coordenada
		try {
			model.setSubBacia(null);
			model.setBacia(null);

			CorpoDagua subBacia = geoUtil.findSubBacia(model.getCoordenada());
			model.setSubBacia(subBacia);
			CorpoDagua bacia = corpoDaguaBO.findBaciaById(Collections.singletonList(subBacia.getIdBaciaH()));
			model.setBacia(bacia);
		} catch (SGIException e) {
			facesUtil.addMessage("attr_subBacia", e);
		}

		// Recuperação do corpo d'água através coordenada
		try {
			model.setCorpoDagua(null);
			model.setDescricaoCorpoDagua(null);
			this.showDescricaoCorpoDagua = false;
			CorpoDagua corpoDagua = (geoUtil.buscarCorposDagua(model.getCoordenada())).get(0);
			if (corpoDagua.getDominioCorpoDagua().equals(DominioCorpoDagua.FEDERAL)) {
				model.setCorpoDagua(null);
				facesUtil.addWarningMessage("attr_corpoDagua",	"A Declaração de Uso deve estar vinculada a um Corpo D'água de domínio Estadual.");
			} else {
				model.setCorpoDagua(corpoDagua);
			}	
		} catch (SGIException e) {
			this.showDescricaoCorpoDagua = true;
			facesUtil.addWarningMessage("attr_corpoDagua", e.getMessage()+" Por favor, informe o nome do Corpo D'água.");
		} catch (Exception e) {
			throw new SGIErrorException("Houve algum problema ao atribuir coordenadas, favor tentar novamente.");
		}

	}

	/** 
	 * @see br.gov.ms.sgi.crud.view.mb.BaseMB#viewEdit()
	 */
	@Override
	public String viewEdit() {
		if (this.model.getCorpoDagua() == null) {
			this.showDescricaoCorpoDagua = true;
		}
		return super.viewEdit();
	}

}
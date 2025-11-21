package br.gov.ms.imasul.siriema.mb;

import static br.gov.ms.imasul.siriema.domain.UnidadeVazao.LITROS_POR_SEGUNDO;
import static br.gov.ms.imasul.siriema.domain.UnidadeVazao.METROS_CUBICOS_POR_HORA;
import static br.gov.ms.imasul.siriema.util.Util.formatNumber;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.ICorpoDaguaBO;
import br.gov.ms.imasul.siriema.bo.MunicipioBO;
import br.gov.ms.imasul.siriema.domain.DominioCorpoDagua;
import br.gov.ms.imasul.siriema.domain.UnidadeVazao;
import br.gov.ms.imasul.siriema.entity.Barramento;
import br.gov.ms.imasul.siriema.entity.CorpoDagua;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.util.GeoUtil;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

import java.util.Collections;
import java.util.List;

@Named
@ConversationScoped
public class BarramentoMB extends BaseMB<Barramento> {

	private static final long serialVersionUID = 1L;

	@Inject GeoUtil geoUtil;
	@Inject MunicipioBO municipioBO;

	@EJB
	ICorpoDaguaBO corpoDaguaBO;

	private boolean showDescricaoCorpoDagua = false;

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.view.mb.BaseMB#viewEdit()
	 */
	@Override
	public String viewEdit() {
		if (this.model.getCorpoDagua() == null) {
			this.showDescricaoCorpoDagua = true;
		}
		return super.viewEdit();
	}	

	public void setCoordenadas() {
		
		validacaoUtil
		.assertRequired(model.getCoordenada().getProjecao(),"Projeção - Preenchimento obrigatório.", "inserirCoordenadasDialog")
		.assertRequired(model.getCoordenada().getLatitude(),"Latitude da Coordenada de Entrada - Preenchimento obrigatório.", "inserirCoordenadasDialog")
		.assertRequired(model.getCoordenada().getLongitude(),"Longitude da Coordenada de Entrada - Preenchimento obrigatório.", "inserirCoordenadasDialog")
		.assertRequired(model.getCoordenada().getAltimetria(),"Altimetria da Coordenada de Entrada - Preenchimento obrigatório.", "inserirCoordenadasDialog")
		.assertRequired(model.getCoordenadaEixo().getLatitude(),"Latitude da Coordenada de Eixo - Preenchimento obrigatório.", "inserirCoordenadasDialog")
		.assertRequired(model.getCoordenadaEixo().getLongitude(),"Longitude da Coordenada de Eixo - Preenchimento obrigatório.", "inserirCoordenadasDialog")
		.assertRequired(model.getCoordenadaEixo().getAltimetria(),"Altimetria da Coordenada de Eixo - Preenchimento obrigatório.", "inserirCoordenadasDialog");
		
		
		if (!validacaoUtil.isValid())return;

		model.setLatitude(model.getCoordenada().getLatitude());
		model.setLongitude(model.getCoordenada().getLongitude());
		model.setAltimetria(model.getCoordenada().getAltimetria());

		
		model.setLatitudeEixo(model.getCoordenadaEixo().getLatitude());
		model.setLongitudeEixo(model.getCoordenadaEixo().getLongitude());
		model.setProjecaoLocalizacaoPonto(model.getCoordenada().getProjecao());
		model.setAltimetriaEixo(model.getCoordenadaEixo().getAltimetria());
		
		model.getCoordenadaEixo().setProjecao(model.getCoordenada().getProjecao());

		
		
		// Recuperação do município através coordenada
		try {
			model.setMunicipioPonto(null);
			Municipio municipio = municipioBO.buscarMunicipio(model.getCoordenadaEixo());
			model.setMunicipioPonto(municipio);
		} catch (SGIException e) {
			facesUtil.addMessage("attr_municipio", e);
		}
		
		// Recuperação da sub-bacia através coordenada
		try {
			model.setSubBacia(null);
			model.setBacia(null);

			CorpoDagua subBacia = geoUtil.findSubBacia(model.getCoordenadaEixo());
			model.setSubBacia(subBacia);
			CorpoDagua bacia = corpoDaguaBO.findBaciaById(Collections.singletonList(subBacia.getIdBaciaH()));
			model.setBacia(bacia);
		} catch (SGIException e) {
			facesUtil.addMessage("attr_subBacia", e);
		}

		// Recuperação do corpo d'água através coordenada
		try {
			model.setCorpoDagua(null);
			CorpoDagua corpoDagua = geoUtil.buscarCorpoDagua(model.getCoordenadaEixo());
			
			if(corpoDagua == null){
				throw new SGIWarnException("Nenhum objeto foi encontrado na base de dados georreferenciados.");
			}
			
			if (corpoDagua.getDominioCorpoDagua().equals(DominioCorpoDagua.FEDERAL)) {
				model.setCorpoDagua(null);
				facesUtil.addWarningMessage("attr_corpoDagua",	"A Declaração de Uso deve estar vinculada a um Corpo D'água de domínio Estadual.");
			} else {
				model.setCorpoDagua(corpoDagua);
			}	
		} catch (SGIException e) {
			this.setShowDescricaoCorpoDagua(true);
			facesUtil.addWarningMessage("attr_corpoDagua", e.getMessage()+" Por favor, informe o nome do Corpo D'água.");
		}

	}

	public boolean isShowDescricaoCorpoDagua() {
		return showDescricaoCorpoDagua;
	}

	public void setShowDescricaoCorpoDagua(boolean showDescricaoCorpoDagua) {
		this.showDescricaoCorpoDagua = showDescricaoCorpoDagua;
	}
	
	public String getVazaoCaptacao() {
		Double valorVazao = model.getVazaoDefluente();;
		UnidadeVazao unidadeVazao = model.getUnidadeVazao();
			
		if (valorVazao != null && unidadeVazao != null) {
			String capacidadeEquipamento = String.format("%s %s", formatNumber(valorVazao), unidadeVazao.getSimbolo() );
			
			switch (unidadeVazao) {
			case LITROS_POR_SEGUNDO:
				capacidadeEquipamento = String.format("%s ou %s %s",
						capacidadeEquipamento,
						formatNumber(valorVazao * METROS_CUBICOS_POR_HORA.getFator()),
							METROS_CUBICOS_POR_HORA.getSimbolo());
				break;
			case METROS_CUBICOS_POR_HORA:
				capacidadeEquipamento = String.format("%s %s ou %s", 
						formatNumber(valorVazao * LITROS_POR_SEGUNDO.getFator()),
							LITROS_POR_SEGUNDO.getSimbolo(), 
							capacidadeEquipamento);
				break;
			}
			
			return capacidadeEquipamento;			
		} else {
			return null;
		}
	}
	

}
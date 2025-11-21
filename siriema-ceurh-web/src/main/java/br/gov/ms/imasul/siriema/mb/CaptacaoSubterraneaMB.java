package br.gov.ms.imasul.siriema.mb;

import static br.gov.ms.imasul.siriema.domain.UnidadeVazao.LITROS_POR_SEGUNDO;
import static br.gov.ms.imasul.siriema.domain.UnidadeVazao.METROS_CUBICOS_POR_HORA;
import static br.gov.ms.imasul.siriema.util.Util.formatNumber;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.application.FacesMessage;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.ICaptacaoSubterraneaBO;
import br.gov.ms.imasul.siriema.bo.ICorpoDaguaBO;
import br.gov.ms.imasul.siriema.bo.MunicipioBO;
import br.gov.ms.imasul.siriema.domain.DominioCorpoDagua;
import br.gov.ms.imasul.siriema.domain.FonteCaptacaoSubterranea;
import br.gov.ms.imasul.siriema.domain.UnidadeVazao;
import br.gov.ms.imasul.siriema.entity.CaptacaoSubterranea;
import br.gov.ms.imasul.siriema.entity.CorpoDagua;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.entity.TipoCorpoDagua;
import br.gov.ms.imasul.siriema.util.GeoUtil;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;

import java.util.Collections;
import java.util.List;

/**
 * ManagedBean de Captação Subterranea
 * @author Helton M. Leite
 * @since 28/03/2012
 * @version 1.0
 */
@Named("captacaoSubterraneaMB")
@ConversationScoped
public class CaptacaoSubterraneaMB extends BaseMB<CaptacaoSubterranea> {

	private static final long serialVersionUID = 1L;

	@Inject GeoUtil geoUtil;
	@Inject MunicipioBO municipioBO;
	@Inject UploadMB uploadMB;

	@EJB
	private ICaptacaoSubterraneaBO captacaoSubterraneaBO;

	@EJB
	private ICorpoDaguaBO corpoDaguaBO;
	
	private boolean showDescricaoCorpoDagua = false;
	private String caminhoArquivoVisualizador;

	@Override
	public String save(Boolean endConversation) {
		try {
			if (model.getFonteCaptacaoSubterranea().equals(FonteCaptacaoSubterranea.POCOCACIMBA) 
					|| model.getFonteCaptacaoSubterranea().equals(FonteCaptacaoSubterranea.POCOTUBULAR)) {
				if(model.getUsaAgua().equals(true)){
					model.setPocoPerfurado(true);
				}
			}else {
				model.setPocoPerfurado(null);
			}
			captacaoSubterraneaBO.save(model);
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
		}
		return super.viewDefault();
	}

	/**
	 * Método para recuperar a captacao subterranea pelo id
	 * @param id
	 * @return
	 * @throws SGIException
	 */
	public CaptacaoSubterranea findById(Integer id) throws SGIException {
		return captacaoSubterraneaBO.findById(CaptacaoSubterranea.class, id);
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.view.mb.BaseMB#viewEdit()
	 */
	@Override
	public String viewEdit() {
		if (this.model.getCorpoDagua() == null) {
			this.setShowDescricaoCorpoDagua(true);
		}
		return super.viewEdit();
	}

	public void setCoordenadas() {
		validacaoUtil
		.assertRequired(model.getCoordenada().getProjecao(),"Projeção - Preenchimento obrigatório.", "inserirCoordenadasDialog")
		.assertRequired(model.getCoordenada().getLatitude(),"Latitude - Preenchimento obrigatório.", "inserirCoordenadasDialog")
		.assertRequired(model.getCoordenada().getLongitude(),"Longitude - Preenchimento obrigatório.", "inserirCoordenadasDialog")
		.assertRequired(model.getCoordenada().getAltimetria(),"Altimetria - Preenchimento obrigatório.", "inserirCoordenadasDialog");
		
		if (!validacaoUtil.isValid())return;
			
		
		
		if (model.getCoordenada().getLatitude() != null && model.getCoordenada().getLongitude() != null 
					&& model.getCoordenada().getProjecao() != null && model.getCoordenada().getAltimetria() != null) {
			model.setLatitude(model.getCoordenada().getLatitude());
			model.setLongitude(model.getCoordenada().getLongitude());
			model.setProjecaoLocalizacaoPonto(model.getCoordenada()
					.getProjecao());
			model.setAltimetria(model.getCoordenada().getAltimetria());
			// Recuperação do município através coordenada
			try {
				model.setMunicipioPonto(null);
				Municipio municipio = municipioBO.buscarMunicipio(model
						.getCoordenada());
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
				this.setShowDescricaoCorpoDagua(false);
				model.setCorpoDagua(null);
				CorpoDagua corpoDagua = captacaoSubterraneaBO
						.findCorpoDAguaByPonto(model);
				if (corpoDagua == null) {
					model.setCorpoDagua(null);
					facesUtil
							.addWarningMessage(
									"",
									"Corpo D'água não existe! Para continuar o cadastro é obrigatório existir Corpo D'água.");
				}
				else
				if (corpoDagua.getDominioCorpoDagua() == null) {
					model.setCorpoDagua(null);
					facesUtil
							.addWarningMessage(
									"",
									"O domínio do Corpo D'água é nulo.");
				}
				else
				if (corpoDagua.getDominioCorpoDagua().equals(
						DominioCorpoDagua.FEDERAL)) {
					model.setCorpoDagua(null);
					facesUtil
							.addWarningMessage(
									"",//attr_corpoDagua
									"A Declaração de Uso deve estar vinculada a um Corpo D'água de domínio Estadual.");
				} else {
					model.setCorpoDagua(corpoDagua);
				}
			} catch (SGIException e) {
				this.setShowDescricaoCorpoDagua(true);
				facesUtil.addWarningMessage("attr_corpoDagua", e.getMessage()
						+ " Por favor, informe o nome do Corpo D'água.");
			}
		}

	}
	public boolean isShowDescricaoCorpoDagua() {
		return showDescricaoCorpoDagua;
	}
	public void setShowDescricaoCorpoDagua(boolean showDescricaoCorpoDagua) {
		this.showDescricaoCorpoDagua = showDescricaoCorpoDagua;
	}
	
	public String getCapacidadeEquipamento() {
		Double valorVazao = model.getCapacidadeEquipamento();
		UnidadeVazao unidadeVazao = model.getUnidadeCapacidadeEquipamento();
			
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
	
	public String getCaminhoArquivoVisualizador() {
		return caminhoArquivoVisualizador;
	}
	
	public void setCaminhoArquivoVisualizador(String caminhoArquivoVisualizador) {
		this.caminhoArquivoVisualizador = caminhoArquivoVisualizador;
	}

}
package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.ICorpoDaguaBO;
import br.gov.ms.imasul.siriema.bo.IDeclaracaoUsoBO;
import br.gov.ms.imasul.siriema.bo.ILancamentoBO;
import br.gov.ms.imasul.siriema.bo.MunicipioBO;
import br.gov.ms.imasul.siriema.domain.DominioCorpoDagua;
import br.gov.ms.imasul.siriema.domain.TipoPontoInterferencia;
import br.gov.ms.imasul.siriema.entity.CorpoDagua;
import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;
import br.gov.ms.imasul.siriema.entity.Lancamento;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.util.GeoUtil;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

@Named
@ConversationScoped
public class LancamentoMB extends BaseMB<Lancamento> {

	private static final long serialVersionUID = 1L;
	
	@EJB ILancamentoBO lancamentoBO;

	@Inject GeoUtil geoUtil;
	@Inject MunicipioBO municipioBO;
	
	private List<DeclaracaoUso> listDeclaracoesMesmoRequerente = new ArrayList<DeclaracaoUso>();
	
	@EJB IDeclaracaoUsoBO declaracaoUsoBO;

	@EJB
	private ICorpoDaguaBO corpoDaguaBO;

	@Inject SecurityMB security;
	
	private boolean showDescricaoCorpoDagua = false;

	@Override
	public String save(Boolean endConversation) {
		try {
			handleUpload();
			
			if(model.getCaptarDeBarramento() == null || !model.getCaptarDeBarramento()){
				model.setBarramentoMesmoRequerente(false);
				model.setDurhBarramento(null);
				model.setNomeReservatorio(null);
			}
			
			if(model.getBarramentoMesmoRequerente() != null && model.getBarramentoMesmoRequerente()){
				model.setNomeReservatorio(null);
			}
			
			lancamentoBO.save(model);
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
		}
		return viewDefault();
	}
	
	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.view.mb.BaseMB#viewEdit()
	 */
	@Override
	public String viewEdit() {
		if (this.model.getCorpoDagua() == null) {
			this.setShowDescricaoCorpoDagua(true);
		}
		
		setListDeclaracoesMesmoRequerente();
		
		return super.viewEdit();
	}
	
	public boolean isShowDescricaoCorpoDagua() {
		return showDescricaoCorpoDagua;
	}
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
			CorpoDagua corpoDagua = geoUtil.buscarCorpoDagua(model.getCoordenada());
			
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
	
	public List<DeclaracaoUso> getListDeclaracoesMesmoRequerente() {
		resetListDeclaracoesMesmoRequerente();
		return listDeclaracoesMesmoRequerente;
	}

	public void setListDeclaracoesMesmoRequerente() {
		if (resetListDeclaracoesMesmoRequerente()) {
			return;
		}
		listDeclaracoesMesmoRequerente = declaracaoUsoBO.findAllByRequerenteAndTipoPontoInterferencia(security.getLoggedIn(), TipoPontoInterferencia.BARRAMENTO);
	}

	private boolean resetListDeclaracoesMesmoRequerente() {
		if(model.getBarramentoMesmoRequerente() != null && !model.getBarramentoMesmoRequerente()){
			listDeclaracoesMesmoRequerente = new ArrayList<DeclaracaoUso>();
			return true;
		}
		return false;
	}
}
package br.gov.ms.imasul.siriema.mb;

import static br.gov.ms.imasul.siriema.domain.UnidadeVazao.LITROS_POR_SEGUNDO;
import static br.gov.ms.imasul.siriema.domain.UnidadeVazao.METROS_CUBICOS_POR_HORA;
import static br.gov.ms.imasul.siriema.util.Util.formatNumber;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.*;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.ListUtils;
import org.primefaces.event.SelectEvent;

import br.gov.ms.imasul.siriema.domain.CaptacaoBarramento;
import br.gov.ms.imasul.siriema.domain.DominioCorpoDagua;
import br.gov.ms.imasul.siriema.domain.TipoPontoInterferencia;
import br.gov.ms.imasul.siriema.domain.UnidadeVazao;
import br.gov.ms.imasul.siriema.entity.CaptacaoSuperficial;
import br.gov.ms.imasul.siriema.entity.CorpoDagua;
import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.util.GeoUtil;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * ManagedBean de Captação Superficial
 * @author Helton M. Leite
 * @since 26/03/2012
 * @version 1.0
 */
@Named("captacaoSuperficialMB")
@ConversationScoped
public class CaptacaoSuperficialMB extends BaseMB<CaptacaoSuperficial> {


	private static final long serialVersionUID = 1L;

	@Inject GeoUtil geoUtil;
	@Inject SecurityMB security;
	@Inject MunicipioBO municipioBO;

	private List<String> selectedMeses;

	@EJB
	private ICaptacaoSuperficialBO captacaoSuperficialBO;
	
	@EJB IPessoaBO pessoaBO;
	
	@EJB
	private IDeclaracaoUsoBO declaracaoUsoBO;

	@EJB
	private ICorpoDaguaBO corpoDaguaBO;

	private boolean showDescricaoCorpoDagua = false;
	
	private Integer souRequerenteBarramento;
	
	private DeclaracaoUso declaracaoUsoRequerente;
	private String declaracaoUsoFind;
	
	private List<DeclaracaoUso> listDeclaracoesEncontradas = new ArrayList<DeclaracaoUso>();

	@Override
	public String save(Boolean endConversation) {
		try {
			captacaoSuperficialBO.save(model);
		} catch (SGIException e) {
			throw new SGIErrorException(e.getMessage());
		}
		return super.viewDefault();
	}

	/**
	 * Método para recuperar a captacao superficial pelo id
	 * @param id
	 * @return
	 * @throws SGIException
	 */
	public CaptacaoSuperficial findById(Integer id) throws SGIException {
		return captacaoSuperficialBO.findById(CaptacaoSuperficial.class, id);
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.view.mb.BaseMB#viewEdit()
	 */
	@Override
	public String viewEdit() {
		if (this.model.getCorpoDagua() == null) {
			this.setShowDescricaoCorpoDagua(true);
		}
		if(this.model.getCaptacaoBarramento().equals(CaptacaoBarramento.SIM)){
			if(this.model.getDeclaracaoUsoBarramentoCaptacao() != null){
				this.souRequerenteBarramento = 0;
			} else {
				this.souRequerenteBarramento = 1;
			}
		}
		
		return super.viewEdit();
	}

	public boolean isShowDescricaoCorpoDagua() {
		return showDescricaoCorpoDagua;
	}
	
	
	public void searchListDeclaracoes() {

		if (!filters.isEmpty() ) {
			if (filters.get("documento") != null && this.declaracaoUsoFind == null) {
				Pessoa representado = pessoaBO.findByDocumento(filters.get("documento").toString());
				if (representado == null) {
					this.facesUtil.addWarningMessage("componentMessages", "A pessoa informada para a consulta não foi encontrada.");
					return;
				}
				
				List<Pessoa> representantes = pessoaBO.getRepresentantes(representado);
				if (!representantes.contains(security.getLoggedIn())) {
					if(!representado.equals(security.getLoggedIn())){
						this.facesUtil.addWarningMessage("componentMessages", "Você não está identificado como Procurador ou Representante Legal desta Pessoa.");
						return;
					}
				}
				
				try {
					this.listDeclaracoesEncontradas = new ArrayList<DeclaracaoUso>();
					this.listDeclaracoesEncontradas = listByRequerenteAndTipoPontoInterferencia(representado);
					filters.clear();
					return;
				} catch (Exception e) {
					this.facesUtil.addErrorMessage(null, e.getMessage());
				}
			}
			
			if(filters.get("documento") == null && this.declaracaoUsoFind != null){
				try {
					this.listDeclaracoesEncontradas = new ArrayList<DeclaracaoUso>();
					this.listDeclaracoesEncontradas = declaracaoUsoBO.findDeclaracaoUsoByNumeroAndTipoPontoInterferencia(this.declaracaoUsoFind, TipoPontoInterferencia.BARRAMENTO);
					this.declaracaoUsoFind = null;
					return;
				} catch (Exception e) {
					this.facesUtil.addErrorMessage(null, e.getMessage());
				}
			}
			
			if(filters.get("documento") != null && this.declaracaoUsoFind != null){
				Pessoa representado = pessoaBO.findByDocumento(filters.get("documento").toString());
				if (representado == null) {
					this.facesUtil.addWarningMessage("componentMessages", "A pessoa informada para a consulta não foi encontrada.");
					return;
				}
				
				List<Pessoa> representantes = pessoaBO.getRepresentantes(representado);
				if (!representantes.contains(security.getLoggedIn())) {
					if(!representado.equals(security.getLoggedIn())){
						this.facesUtil.addWarningMessage("componentMessages", "Você não está identificado como Procurador ou Representante Legal desta Pessoa.");
						return;
					}
				}
				
				try {
					this.listDeclaracoesEncontradas = new ArrayList<DeclaracaoUso>();
					this.listDeclaracoesEncontradas = declaracaoUsoBO.findDeclaracaoUsoByNumeroRequerenteAndTipoPontoInterferencia(representado, this.declaracaoUsoFind, TipoPontoInterferencia.BARRAMENTO);
					this.declaracaoUsoFind = null;
					this.filters.clear();
					return;
				} catch (Exception e) {
					this.facesUtil.addErrorMessage(null, e.getMessage());
				}
			}
			
			if(filters.get("documento") == null && this.declaracaoUsoFind == null){
				this.facesUtil.addWarningMessage("componentMessages", "É necessario preencher um dos campos abaixo.");
				return;
			}
		}
	}
	
	public List<DeclaracaoUso> listByRequerenteAndTipoPontoInterferencia(Pessoa requerente){
		try {
			return declaracaoUsoBO.findAllByRequerenteAndTipoPontoInterferencia(requerente, TipoPontoInterferencia.BARRAMENTO);
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, e.getMessage());
		}
		return null;
	}
	
	public List<DeclaracaoUso> getListDeclaracoesUsoByRequerente(){
		try {
			return declaracaoUsoBO.findAllByRequerenteAndTipoPontoInterferencia(security.getLoggedIn(), TipoPontoInterferencia.BARRAMENTO);
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, e.getMessage());
		}
		return null;
	}
	
	public void atualizaCaptacaoSuperficialDeclaracaoUso(SelectEvent event){
		DeclaracaoUso declaracaoUso = (DeclaracaoUso) event.getObject();
		
		if(!declaracaoUso.getRequerente().equals(security.getLoggedIn()) 
				&& !pessoaBO.getRepresentantes(declaracaoUso.getRequerente()).contains(security.getLoggedIn())){
			this.facesUtil.addWarningMessage("componentMessages", "Você não pode selecionar uma declaração que não seja Requerente ou Procurador.");
			return;
		}
		
		this.model.setDeclaracaoUsoBarramentoCaptacao(declaracaoUso);
		
	}
	
	//Getters e Setters
	
	public Integer getSouRequerenteBarramento() {
		return souRequerenteBarramento;
	}
	public void setSouRequerenteBarramento(Integer souRequerenteBarramento) {
		this.souRequerenteBarramento = souRequerenteBarramento;
	}
	
	/**
	 * @return the selectedMeses
	 */
	public List<String> getSelectedMeses() {
		return selectedMeses;
	}
	/**
	 * @param selectedMeses the selectedMeses to set
	 */
	public void setSelectedMeses(List<String> selectedMeses) {
		this.selectedMeses = selectedMeses;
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
			this.setShowDescricaoCorpoDagua(false);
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

	public DeclaracaoUso getDeclaracaoUsoRequerente() {
		return declaracaoUsoRequerente;
	}

	public void setDeclaracaoUsoRequerente(DeclaracaoUso declaracaoUsoRequerente) {
		this.declaracaoUsoRequerente = declaracaoUsoRequerente;
	}

	public String getDeclaracaoUsoFind() {
		return declaracaoUsoFind;
	}

	public void setDeclaracaoUsoFind(String declaracaoUsoFind) {
		this.declaracaoUsoFind = declaracaoUsoFind;
	}

	public List<DeclaracaoUso> getListDeclaracoesEncontradas() {
		return listDeclaracoesEncontradas;
	}

	public void setListDeclaracoesEncontradas(
			List<DeclaracaoUso> listDeclaracoesEncontradas) {
		this.listDeclaracoesEncontradas = listDeclaracoesEncontradas;
	}
	
	
	
}
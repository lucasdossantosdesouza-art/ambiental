package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.ICarBO;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.DemonstrativoCadastroCAR;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

@Named
@ConversationScoped
public class DemonstrativoExternoMB extends BaseMB<CAR>{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@EJB
	ICarBO carBO;
	
	@Inject 
	SecurityMB security;
	
	private List<DemonstrativoCadastroCAR> listCarDemonstrativoExterno = new ArrayList<DemonstrativoCadastroCAR>();
	
	private final String PAGINA_DEMONSTRATIVO_EXTERNO = "Inscrições por procurador";
	
	private final String PAGINA_DEMONSTRATIVO_CARS = "CARs";
	
	private Integer indiceDemonstrativoExterno;
	
	private String paginaDemonstratioAtual;
	
	private List<String> breadCrumbDemonstrativo = new ArrayList<String>();
	
	private List<CAR> carsCadastradoDemonstrativo = new ArrayList<CAR>();
	
	private String nomeCadastrante;
	
	public String viewDemonstrativoExterno(){
		beginConversation();
		filters.put("demonstrativoExterno", true);
		populaListaDemonstrativoExterno();
		return "/car/indicadores/externo.xhtml?faces-redirect=true";
	}

	public void populaListaDemonstrativoExterno(){
		try {
			
			Object dataInicio = filters.get("dataInicio");
			Object dataFim = filters.get("dataFim");
			if(dataInicio != null && dataFim != null){
				if(((Date)dataFim).before((Date)dataInicio)){
					facesUtil.addErrorMessage(null, "O intervalo de data informado não é valido.");
					return;
				}
			}
			
			this.listCarDemonstrativoExterno = carBO.findDemonstrativosCARByRepresentado(security.getLoggedIn().getNumeroIdentificacao(), filters);
			this.paginaDemonstratioAtual = getPagina(PAGINA_DEMONSTRATIVO_EXTERNO);
		} catch (Exception e) {
			e.printStackTrace();
			facesUtil.addErrorMessage(null, "Ocorreu um erro ao carregar a listagem.");
		}
	}
	
	@Override
	public void clearFilters() {
		try {
			super.clearFilters();
			filters.put("demonstrativoExterno", true);
			this.listCarDemonstrativoExterno = carBO.findDemonstrativosCARByRepresentado(security.getLoggedIn().getNumeroIdentificacao(), filters);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public String viewWelcomePage() {
		endConversation();
		String welcomePage = "welcome?faces-redirect=true";
		return "/car/imovel/".concat(welcomePage);
	}

	public List<DemonstrativoCadastroCAR> getListCarDemonstrativoExterno() {
		return listCarDemonstrativoExterno;
	}

	public void setListCarDemonstrativoExterno(
			List<DemonstrativoCadastroCAR> listCarDemonstrativoExterno) {
		this.listCarDemonstrativoExterno = listCarDemonstrativoExterno;
	}

	public Integer getIndiceDemonstrativoExterno() {
		return indiceDemonstrativoExterno;
	}

	public void setIndiceDemonstrativoExterno(Integer indiceDemonstrativoExterno) {
		this.indiceDemonstrativoExterno = indiceDemonstrativoExterno;
	}

	public String getPaginaDemonstratioAtual() {
		return paginaDemonstratioAtual;
	}

	public void setPaginaDemonstratioAtual(Integer indice) {
		switch (indice) {
		case 0:
			paginaDemonstratioAtual = getPagina(PAGINA_DEMONSTRATIVO_EXTERNO);
			break;
		case 1:
			paginaDemonstratioAtual = getPagina(PAGINA_DEMONSTRATIVO_CARS);
			break;	
		default:
			break;
		}
	}
	
	public List<String> getBreadCrumbDemonstrativo(){
		populaBreadCrumb();
		if(getIndiceDemonstrativoExterno() == null || getIndiceDemonstrativoExterno() == 0){
			return Arrays.asList(PAGINA_DEMONSTRATIVO_EXTERNO);
		}
		
		if(getIndiceDemonstrativoExterno() >= (breadCrumbDemonstrativo.size() - 1)){
			return breadCrumbDemonstrativo.subList(0, breadCrumbDemonstrativo.size());
		}
		
		return breadCrumbDemonstrativo.subList(0, getIndiceDemonstrativoExterno() +1);
	}

	private void populaBreadCrumb() {
		if(breadCrumbDemonstrativo == null || breadCrumbDemonstrativo.isEmpty()){
			breadCrumbDemonstrativo.add(PAGINA_DEMONSTRATIVO_EXTERNO);
			breadCrumbDemonstrativo.add(PAGINA_DEMONSTRATIVO_CARS);
		}
	}
	
	private String getPagina(String name){
		if(name.equalsIgnoreCase(PAGINA_DEMONSTRATIVO_EXTERNO)){
			this.indiceDemonstrativoExterno = 0;
		}else{
			this.indiceDemonstrativoExterno = 1;
		}
		return name.toLowerCase().replace("ç", "c").replace("õ", "o").replace(" ", "_");
	}
	
	public void populaListaCARsDemonstrativo(List<String> cars, String nomePessoa){
		carsCadastradoDemonstrativo = carBO.getAllCarsAte4Modulos(cars);	
		this.paginaDemonstratioAtual = getPagina(this.PAGINA_DEMONSTRATIVO_CARS);
		this.nomeCadastrante = nomePessoa;
	}

	public List<CAR> getCarsCadastradoDemonstrativo() {
		return carsCadastradoDemonstrativo;
	}

	public void setCarsCadastradoDemonstrativo(
			List<CAR> carsCadastradoDemonstrativo) {
		this.carsCadastradoDemonstrativo = carsCadastradoDemonstrativo;
	}
	
	public String getNomeCadastrante() {
		return nomeCadastrante;
	}

	public void setNomeCadastrante(String nomeCadastrante) {
		this.nomeCadastrante = nomeCadastrante;
	}
}

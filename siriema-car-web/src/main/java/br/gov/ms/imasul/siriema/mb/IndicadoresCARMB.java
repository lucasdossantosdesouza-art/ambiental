package br.gov.ms.imasul.siriema.mb;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.EnumSet;
import java.util.GregorianCalendar;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import org.javers.common.collections.Lists;
import org.primefaces.model.DashboardColumn;
import org.primefaces.model.DashboardModel;
import org.primefaces.model.DefaultDashboardColumn;
import org.primefaces.model.DefaultDashboardModel;
import org.primefaces.model.chart.BarChartSeries;
import org.primefaces.model.chart.CartesianChartModel;
import org.primefaces.model.chart.ChartSeries;
import org.primefaces.model.chart.MeterGaugeChartModel;
import org.primefaces.model.chart.PieChartModel;

import br.gov.ms.imasul.siriema.bo.ICarBO;
import br.gov.ms.imasul.siriema.bo.IImovelBO;
import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.domain.GrupoAreaImovel;
import br.gov.ms.imasul.siriema.domain.SituacaoCar;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.DemonstrativoCadastroCAR;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.imasul.siriema.wrapper.CarGraphicWrapper;
import br.gov.ms.imasul.siriema.wrapper.ModulosFiscaisGraphicWrapper;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

@Named
@ConversationScoped
public class IndicadoresCARMB extends BaseMB<CAR> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final String AREA_TOTAL_IMOVEL = "Área Total do Imóvel";
	private static final String AREA_DE_REMANESCENTE = "Remanescente de vegetação nativa";
	private static final String AREA_DE_RESERVA_LEGAL = "Área de Reserva Legal";
	private static final String APP = "APP";
	private static final String AREA_DE_USO_RESTRITO = "Área de Uso Restrito";
	
	private DashboardModel  dashboard;
	
	private MeterGaugeChartModel totalRegistrationChart;
	private CartesianChartModel registrationPerMonthChart = new CartesianChartModel();
	private PieChartModel quantityModulosFiscais;
	private CartesianChartModel totalPRAPerMonth = new CartesianChartModel();
	private CartesianChartModel totalAreaPerMonth = new CartesianChartModel();
	private List<DemonstrativoCadastroCAR> listCar = new ArrayList<DemonstrativoCadastroCAR>();
	private List<DemonstrativoCadastroCAR> listCarToDialog = new ArrayList<DemonstrativoCadastroCAR>();
	
	private List<String> breadCrumbDemonstrativo = new ArrayList<String>();
	
	private final static String DEMONSTRATIVO = "Demonstrativos";
	private final static String DEMONSTRATIVO_CADASTRANTE = "Procuradores/Representantes Legais";
	
	private String paginaDemonstratioAtual = "";
	
	private String itemSelected = "";
	
	private Date startDate;
	private Date endDate;
	
	private String viewEndDate;
	
	@EJB
	ICarBO carBO;
	
	@EJB IImovelBO imovelBO;

	private Long totalCars;
	
	private Integer indice;
	
	public String viewDefaultAnalise(){
		return "/car/analise/"+super.viewDefaultRedirect();
	}
	
	@PostConstruct
	public void init() {
		
		dashboard = new DefaultDashboardModel();
	
		
		DashboardColumn column1 = new DefaultDashboardColumn();
		DashboardColumn column2 = new DefaultDashboardColumn();
		DashboardColumn column3 = new DefaultDashboardColumn();
		
		column1.addWidget("total_inscricoes");
		column1.addWidget("quantidade_modulos_fiscais");
		column2.addWidget("total_inscricoes_mensais");
		column2.addWidget("total_aderiram_PRA");
		column3.addWidget("total_areas_cadastradas");
		
		dashboard.addColumn(column1);
		dashboard.addColumn(column2);
		dashboard.addColumn(column3);
		
		invokeBuild();
	}

	
	private void invokeBuild() {
		setInitialDate();
		buildRegistrationPerMonthChart();
		buildTotalRegistrations();
		buildQuantityModulosFiscais();
		buildTotalPRAPerMonth();
		buildTotalAreaPerMonth();
		findAllDemonstrativosCAR();
		populaBreadCrumb();
	}
	
	private void findAllDemonstrativosCAR() {
		try {
			listCar = carBO.findAllDemonstrativosCAR();
			paginaDemonstratioAtual = getPagina(DEMONSTRATIVO);
			indice = 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void buildListCarToDialog(String cnpjPessoaJuridica){
		try {
			listCarToDialog = carBO.findDemonstrativosCARByRepresentado(cnpjPessoaJuridica, null);
			paginaDemonstratioAtual = getPagina(DEMONSTRATIVO_CADASTRANTE);
			indice = 1;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	private void buildTotalAreaPerMonth() {
		try {
			validDate();
			totalAreaPerMonth = new CartesianChartModel();
			
			ChartSeries area = new ChartSeries();
			
			if(itemSelected == null || itemSelected == ""){
				itemSelected = AREA_TOTAL_IMOVEL;
			}
			
			area.setLabel(itemSelected+" em Hectare");
			
			List<ClasseAreaImovel> classes = getClasses();
			
			List<CarGraphicWrapper> wrappers = carBO.countAreasByPeriodoAndSituacaoCar(startDate, endDate, getNotSituations(), EnumSet.copyOf(classes));
			
			buildCartesianChart(totalAreaPerMonth, area, wrappers);
			
		} catch (SGIException e) {
			facesUtil.addErrorMessage(null, e.getMessage());
		}catch (Exception e) {
			facesUtil.addErrorMessage(null, "Ocorreu um erro durante a geração do gráfico de Total de inscrições de áreas por mês.");
		}
	}

	
	private void buildTotalPRAPerMonth() {
		try {
			validDate();
			ChartSeries series = new BarChartSeries();
			series.setLabel("Total de Registros");
			List<CarGraphicWrapper> list = carBO.countAllPRABySituacao(getNotSituations(), startDate, endDate);
			
			totalPRAPerMonth = new CartesianChartModel();
			buildCartesianChart(totalPRAPerMonth, series, list);
		} catch (SGIException e) {
			facesUtil.addErrorMessage(null, e.getMessage());
		}catch (Exception e) {
			facesUtil.addErrorMessage(null, "Ocorreu um erro durante a geração do gráfico de Total de inscrições por mês que aderiram ao PRA.");
		}
	}

	private void buildQuantityModulosFiscais() {
		quantityModulosFiscais = new PieChartModel();
		ModulosFiscaisGraphicWrapper modulosFiscaisGraphicWrapper = carBO.getCountModulosFiscaisToChartBySituacoes(getNotSituations());
		quantityModulosFiscais.set("Até 4", modulosFiscaisGraphicWrapper.getAteQuatro());
		quantityModulosFiscais.set("Maior que 4 até 15", modulosFiscaisGraphicWrapper.getMaiorQueQuatroAteQuinze());
		quantityModulosFiscais.set("Maior que 15", modulosFiscaisGraphicWrapper.getMaiorQueQuinze());
	}

	private void setInitialDate() {
		Calendar c = Calendar.getInstance();
		//O grafico começara a mostrar a partir de janeiro do ano corrente
		c.set(DateUtil.getYear(new Date()), Calendar.JANUARY, 1);
		startDate = c.getTime();
	}

	private void buildTotalRegistrations() {
		List<Number> intervals = Lists.<Number>asList(5000, 10000, 20000, 40000, 60000, 80000);
		totalCars = carBO.countAllBySituacao(getNotSituations());
		totalRegistrationChart = new MeterGaugeChartModel(totalCars, intervals);
	}

	private void buildRegistrationPerMonthChart() {
		try {
			validDate();
			ChartSeries series = new BarChartSeries();
			series.setLabel("Total de Registros");
			List<CarGraphicWrapper> list = carBO.countAllBySituacaoAndPeriodo(getNotSituations(), startDate, endDate);
			
			registrationPerMonthChart = new CartesianChartModel();
			buildCartesianChart(registrationPerMonthChart, series, list);
		} catch (SGIException e) {
			facesUtil.addErrorMessage(null, e.getMessage());
		}catch (Exception e) {
			facesUtil.addErrorMessage(null, "Ocorreu um erro durante a geração do gráfico de Total de inscrições por mês.");
		}
	}

	private void buildCartesianChart(CartesianChartModel chart, ChartSeries series,
			List<CarGraphicWrapper> list) {
		if(list != null && !list.isEmpty()){
			for (CarGraphicWrapper cgw: list) {
				if(cgw.getClasse() == null){
					series.set(buildKey(cgw), cgw.getCount());
				}else{
					series.set(buildKey(cgw), cgw.getArea());
				}
			}
		}else if(list == null || list.isEmpty()){
			series.set("", 0);
		}
		chart.addSeries(series);
	}

	private String buildKey(CarGraphicWrapper cgw) {
		String month = cgw.getMonth() < 10 ? ("0" + cgw.getMonth()) : ""+cgw.getMonth();
		return month+ "/"+cgw.getYear();
	}

	public void validDate() throws ParseException{
		if(startDate == null){
			setInitialDate();
		}
		
		if(endDate == null){
			endDate = DateUtil.today();
		}
		
		if(startDate.equals(endDate)){
			endDate = DateUtil.add(DateUtil.getFirstDayOfMonth(startDate), DateUtil.getDay(DateUtil.getLastDayOfMonth(startDate)), Calendar.DAY_OF_MONTH);
		}
		
		if (startDate.after(endDate)){
			throw new SGIErrorException("A Data final deve ser maior que a Data inicial.");
		}
	}
	
	public void update() {
		setInitialDate();
		invokeBuild();
		endDate = null;
	}


	private EnumSet<SituacaoCar> getNotSituations(){
		return EnumSet.of(SituacaoCar.CANCELADO, SituacaoCar.RETIFICADO);
	}
	
	public Date getEndDate() {
		return endDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public String getViewStartDate() {
		if(startDate == null){
			return "";
		}
		return new SimpleDateFormat("MM/yyyy").format(startDate);
	}

	public void setViewStartDate(String viewStartDate) {
		try {
			if(viewStartDate == null){
				Calendar c = new GregorianCalendar();
				c.setTime(new Date());
				c.set(Calendar.YEAR, 1900);
				c.set(Calendar.MONTH, 0);
				this.startDate = c.getTime();
			}
			else{
				this.startDate = new SimpleDateFormat("MM/yyyy").parse(viewStartDate);
			}
		} catch (ParseException e) {
			e.printStackTrace();
		}
	}


	public String getViewEndDate() {
		if(endDate == null || viewEndDate == null){
			return "";
		}
		return new SimpleDateFormat("MM/yyyy").format(endDate);
	}

	public void setViewEndDate(String viewEndDate) {
		try {
			this.viewEndDate = viewEndDate;
			if(viewEndDate == null || viewEndDate.isEmpty()){
				endDate = DateUtil.today();
				return;
			}
			this.endDate = new SimpleDateFormat("MM/yyyy").parse(viewEndDate);
		} catch (ParseException e) {
			e.printStackTrace();
		}
	}
	
	private List<ClasseAreaImovel> getClasses() {
		List<ClasseAreaImovel> classes = new ArrayList<ClasseAreaImovel>();
		
		if(itemSelected.equalsIgnoreCase(AREA_TOTAL_IMOVEL)){
			classes.addAll(Arrays.asList(ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL));
		}else if(itemSelected.equalsIgnoreCase(AREA_DE_REMANESCENTE)){
			classes.addAll(Arrays.asList(ClasseAreaImovel.REMANESCENTE_DE_VEGETACAO_NATIVA));
		}else if(itemSelected.equalsIgnoreCase(AREA_DE_USO_RESTRITO)){
			classes.addAll(ClasseAreaImovel.getAreasByGrupo(GrupoAreaImovel.AREAS_DE_USO_RESTRITO));
		}else if(itemSelected.equalsIgnoreCase(APP)){
			classes.addAll(ClasseAreaImovel.getAreasByGrupo(GrupoAreaImovel.APP));
		}else if(itemSelected.equalsIgnoreCase(AREA_DE_RESERVA_LEGAL)){
			classes.addAll(ClasseAreaImovel.getAreasByGrupo(GrupoAreaImovel.RESERVA_LEGAL));
		}
		
//		classes.remove(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_RESERVA_LEGAL_EM_CONDOMINIO);
//		classes.remove(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE);
		return classes;
	}
	
	public PieChartModel getQuantityModulosFiscais() {
		return quantityModulosFiscais;
	}
	
	public DashboardModel getDashboard() {
		return dashboard;
	}
	
	public MeterGaugeChartModel getTotalRegistrationChart() {
		return totalRegistrationChart;
	}
	
	public CartesianChartModel getRegistrationPerMonthChart() {
		return registrationPerMonthChart;
	}

	public CartesianChartModel getTotalPRAPerMonth() {
		return totalPRAPerMonth;
	}

	public CartesianChartModel getTotalAreaPerMonth() {
		return totalAreaPerMonth;
	}
	
	public String getDatatipFormat(){
		return "<span style=\"color:#1B0773;font-size:12px;\">%s</span>";
	}
	
	public List<String> getItens(){
		return Arrays.asList(AREA_TOTAL_IMOVEL, AREA_DE_REMANESCENTE, AREA_DE_RESERVA_LEGAL, APP, AREA_DE_USO_RESTRITO);
	}

	public String getItemSelected() {
		return itemSelected;
	}

	public void setItemSelected(String itemSelected) {
		this.itemSelected = itemSelected;
	}

	public Long getTotalCars() {
		return totalCars;
	}

	public void setTotalCars(Long totalCars) {
		this.totalCars = totalCars;
	}

	public List<DemonstrativoCadastroCAR> getListCar() {
			return listCar;
	}

	public void setListCar(List<DemonstrativoCadastroCAR> listCar) {
		this.listCar = listCar;
	}

	public List<DemonstrativoCadastroCAR> getListCarToDialog() {
		return listCarToDialog;
	}

	public void setListCarToDialog(List<DemonstrativoCadastroCAR> listCarToDialog) {
		this.listCarToDialog = listCarToDialog;
	}

	public String getPaginaDemonstratioAtual() {
		return paginaDemonstratioAtual;
	}

	public void setPaginaDemonstratioAtual(Integer index) {
		this.indice = index;
		switch (index) {
		case 0:
			paginaDemonstratioAtual = getPagina(DEMONSTRATIVO);
			break;
		case 1:
			paginaDemonstratioAtual = getPagina(DEMONSTRATIVO_CADASTRANTE);
			break;	
		default:
			paginaDemonstratioAtual = "";
			break;
		}
	}
	
	public List<String> getBreadCrumbDemonstrativo(){
		populaBreadCrumb();
		if(getIndice() == null || getIndice() == 0){
			return Arrays.asList(DEMONSTRATIVO);
		}
		
		if(getIndice() >= (breadCrumbDemonstrativo.size() - 1)){
			return breadCrumbDemonstrativo.subList(0, breadCrumbDemonstrativo.size());
		}
		
		return breadCrumbDemonstrativo.subList(0, getIndice() +1);
	}

	private void populaBreadCrumb() {
		if(breadCrumbDemonstrativo == null || breadCrumbDemonstrativo.isEmpty()){
			breadCrumbDemonstrativo.add(DEMONSTRATIVO);
			breadCrumbDemonstrativo.add(DEMONSTRATIVO_CADASTRANTE);
		}
	}

	public Integer getIndice() {
		return indice;
	}

	public void setIndice(Integer indice) {
		this.indice = indice;
	}
	
	private String getPagina(String name){
		return name.toLowerCase().replace(" ", "_").replace("/", "_");
	}
}

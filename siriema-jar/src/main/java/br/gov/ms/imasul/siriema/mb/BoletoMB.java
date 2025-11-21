/**
 * 
 */
package br.gov.ms.imasul.siriema.mb;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.model.SelectItem;
import javax.inject.Inject;
import javax.inject.Named;

import net.sf.jasperreports.engine.JasperPrint;
import br.com.nexen.florestal.model.Etapa;
import br.gov.ms.imasul.siriema.bo.IBoletoEJBBO;
import br.gov.ms.imasul.siriema.bo.ProcessoBO;
import br.gov.ms.imasul.siriema.bo.UFERMSBO;
import br.gov.ms.imasul.siriema.domain.FormaPagamento;
import br.gov.ms.imasul.siriema.domain.SituacaoBoleto;
import br.gov.ms.imasul.siriema.domain.SituacaoMovimento;
import br.gov.ms.imasul.siriema.domain.StatusMovimento;
import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.imasul.siriema.entity.Boleto;
import br.gov.ms.imasul.siriema.entity.JustificativaBoleto;
import br.gov.ms.imasul.siriema.entity.MovimentoBoleto;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.PessoaJuridica;
import br.gov.ms.imasul.siriema.entity.Processo;
import br.gov.ms.imasul.siriema.util.BoletoUtil;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;
import br.gov.ms.sgi.crud.view.util.ReportUtil;

/**
 * @author helton
 *
 */
@Named
@ConversationScoped
public class BoletoMB extends BaseMB<Boleto> {

	// Flag para denotar o tipo de protocolo SPI 
	private boolean tipoProtocoloSPI;
	
	private boolean vencimentoMesAtual;
	
	private Integer quantidadeParcelas;
	
	private Integer diaVencimento;
	
	private String caminhoBoletoImpresso;
	
	private String justificativaBaixa;
	
	private String observacaoRestituicao;
	
	private Double valorRestituicao;
	
	private Date dataBaixa;
	
	private Integer boletoImpressoId;
	
	private Double valorReaisCalculado;
	
	private Double valorUfermsCalculado;
	
	private String novoNumeroProcesso;
	
	@EJB IBaseBO<MovimentoBoleto> movimentoBoletoBO;
	
	@EJB IBaseBO<JustificativaBoleto> justificativaBoletoBO;
	
	@Inject
	private PessoaFisicaMB pessoaFisicaMB;
	
	@Resource(lookup = "java:app/data/temp")
	private String reportPath = null;
	
	private String caminhoRelatorio;
	
	@EJB IBoletoEJBBO boletoBO;
	
	@Inject ProcessoBO processoBO;
	
	@Inject UFERMSBO ufermsBO;
	
	protected Map<String, Object> reportFilters = new HashMap<String, Object>();
	
	public void changeSPI()
	{
				
	}
	
	public BoletoMB() {
		super();
	}

	private static final long serialVersionUID = 1L;

	@Override
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void lazySearchList() throws Exception {
		if (!filters.isEmpty()) {
			lazyList = new FilteredLazyDataModel(Boleto.class, boletoBO, filters);
		}
	}
	
	/**
	 * Gera os selectItens para a seleção de dias no combo 
	 * da página de novo boleto parcelado - de 1 a 25
	 * @return
	 */
	public List<SelectItem> getDiasVencimento()
	{
		List<SelectItem> dias = new ArrayList<SelectItem>();
		for(int i=1;i<=25;i++){
			SelectItem item = new SelectItem();
			item.setValue(i);
			item.setLabel(i+"");
			dias.add(item);
		}
		return dias;
	}
	
	
	public void calculaValorReais() {
		Double valorCalculado = model.getValorUferms() * getValorUfermsAtual() ;
		BigDecimal valorReal = new BigDecimal(valorCalculado).setScale(2, RoundingMode.HALF_UP);
		this.valorReaisCalculado=valorReal.doubleValue();
	}
	
	
	private void calculaValorUferms() {
		Double valorCalculado =	model.getValorReal()/ getValorUfermsAtual();
		BigDecimal valorUferms = new BigDecimal(valorCalculado).setScale(2, RoundingMode.HALF_UP);
		this.valorUfermsCalculado=valorUferms.doubleValue();
	}
	
	@Override
	public String viewEdit() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		} else if(model.getSituacaoBoleto()!=SituacaoBoleto.EMITIDO){
			// Nao pode editar caso não esteja no estado Emitido:
			facesUtil.addErrorMessage(null, "O boleto está "+model.getSituacaoBoleto().getValor()+ ", logo não pode ser alterado.");
			return null;
		}
		else{
			beginConversation();
			return "edit?faces-redirect=true";
		}
	}

	/**
	 * Usado pra popular lista de formas de pagamento no relatório de Arrecadação Diária
	 * @return
	 */
	public List<FormaPagamento> getListFormaPagamentos(){
		return new ArrayList<FormaPagamento>(Arrays.asList(FormaPagamento.values()));
	}
	
	/**
	 * Usado pra popular lista de situações no relatório Listagem de Boletos
	 * @return
	 */
	public List<SituacaoBoleto> getListSituacoesBoleto(){
		return new ArrayList<SituacaoBoleto>(Arrays.asList(SituacaoBoleto.values()));
	}
	
	public void clearReportFilters() {
		reportFilters.clear();
	}
	
	/**
	 * Action para restituir boletoss
	 * @return
	 */
	public String restituir() {

		try {
			
			if (!validacaoUtil.isValid()){
				return null; 
			}
			
			PessoaFisica tecnico = getSessionTecnico();

			MovimentoBoleto movimentoBoleto = new MovimentoBoleto();
			movimentoBoleto.setBoleto(model);
			movimentoBoleto.setDataCadastro(new Date());
			movimentoBoleto.setPessoa(tecnico);
			movimentoBoleto.setDataMovimento(model.getDataEmissao());
			movimentoBoleto
					.setSituacaoMovimento(SituacaoMovimento.RESTITUIDO);
			movimentoBoleto.setStatusMovimento(StatusMovimento.DEBITO);
			movimentoBoleto.setValorMovimento(valorRestituicao);
			movimentoBoletoBO.save(movimentoBoleto);

			JustificativaBoleto justificativaBoleto = new JustificativaBoleto();
			justificativaBoleto.setBoleto(model);
			justificativaBoleto.setDataCadastro(new Date());
			justificativaBoleto.setObservacao(observacaoRestituicao);
			justificativaBoleto.setPessoa(tecnico);
			justificativaBoletoBO.save(justificativaBoleto);
			
			return viewDefaultRedirect();
		}
		catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
	}
	/**
	 * Action para dar baixa em um boleto
	 * @return
	 */
	public String darBaixa() {

		try {

			// Preenchimento da Pessoa é obrigatório
			if(model.getPessoa()==null){
				facesUtil.addErrorMessage(null, "O contribuinte deve ser preenchido.");
			}

			model.setSituacaoBoleto(SituacaoBoleto.PAGO);
			model.setValorPago(model.getValorReal());
			boletoBO.save(model);
			
			if (!validacaoUtil.isValid()){
				return null; 
			}
			
			PessoaFisica tecnico = getSessionTecnico();
			Date hoje  = new Date();

			MovimentoBoleto movimento = new MovimentoBoleto();
			movimento.setBoleto(model);
			movimento.setPessoa(tecnico);
			movimento.setStatusMovimento(StatusMovimento.CREDITO);
			movimento.setSituacaoMovimento(SituacaoMovimento.BAIXADO);
			movimento.setValorMovimento(model.getValorReal());
			movimento.setDataCadastro(hoje);
			movimento.setDataMovimento(hoje);
			movimento.setDataCredito(dataBaixa);
			movimento.setObservacao(justificativaBaixa);
			movimentoBoletoBO.save(movimento);
			return viewDefaultRedirect();
		}
		catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
	}
	
	@Override
	public String save() {
		try {
			
			// Preenchimento da Pessoa é obrigatório
			if(model.getPessoa()==null){
				facesUtil.addErrorMessage(null, "O contribuinte deve ser preenchido.");
			}

			// Valor em Real e Uferms não foram preenchidos
			if(model.getValorReal() == null && model.getValorUferms() == null){
				facesUtil.addErrorMessage(null, "O valor em Uferms ou Real deve ser preenchido.");
			} // Calcula um ou outro.
			else if(model.getValorReal()==null){
				calculaValorReais();
				model.setValorReal(valorReaisCalculado);
			}
			else{
				calculaValorUferms();
				model.setValorUferms(valorUfermsCalculado);
			}

			model.setDataEmissao(new Date());
			model.setSituacaoBoleto(SituacaoBoleto.EMITIDO);
			
			Calendar cal = Calendar.getInstance();
			cal.set( Calendar.HOUR, 0 );
			cal.set( Calendar.MINUTE, 0 );
			cal.set( Calendar.SECOND, 0 );
			cal.set( Calendar.MILLISECOND, 0 );
		    int hoje = cal.get(Calendar.DAY_OF_MONTH);
		    cal.set(Calendar.DAY_OF_MONTH,hoje-1);
			Date now = cal.getTime();
			if ( model.getDataVencimento() .before( now ) ) {
				facesUtil.addErrorMessage(null, "A data de vencimento deve ser igual ou maior que a data de hoje." );
			} 
			// Se tipo de protocolo for S.I.R.I.E.M.A e não encontrar o processo temos um erro
			if(!isTipoProtocoloSPI()){
				List<Processo> processos = processoBO.findAllByNumero(model.getNumeroProcesso());
				if(processos.isEmpty()){
					facesUtil.addErrorMessage(null, "O processo não foi encontrado.");
				}else{
					model.setProcesso(processos.get(0));
				}
			}
			
			if (!validacaoUtil.isValid()){ return null; }
			
			model = boletoBO.save(model);
			return viewDefaultRedirect();
		}
		catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
	}
	
	
 
	/**
	 * Action pra salvar o boleto parcelado
	 * @return
	 */
	public String saveParcelado() {
		
		// Valor em Real e Uferms não foram preenchidos
		if(model.getValorReal() == null && model.getValorUferms() == null){
			facesUtil.addErrorMessage(null, "O valor em Uferms ou Real deve ser preenchido.");
		}
		
		try {

			// Preenchimento da Pessoa é obrigatório
			if(model.getPessoa()==null){
				facesUtil.addErrorMessage(null, "O contribuinte deve ser preenchido.");
			}
			
			// Se tipo de protocolo for S.I.R.I.E.M.A e não encontrar o processo temos um erro
			if(!isTipoProtocoloSPI()){
				List<Processo> processos = processoBO.findAllByNumero(model.getNumeroProcesso());
				if(processos.isEmpty()){
					facesUtil.addErrorMessage(null, "O processo não foi encontrado.");
				}else{
					model.setProcesso(processos.get(0));
				}
			}
			if (!validacaoUtil.isValid()){ return null; }
			
			
			//Atribui o usuário logado na sessão como técnico
			model.setTecnico(getSessionTecnico());
			
			boletoBO.parcelaBoleto(model,getValorUfermsAtual(),getQuantidadeParcelas(),isVencimentoMesAtual(),getDiaVencimento());
			return viewDefaultRedirect();
		}catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		
	}


	/**
	 * Retorna o valor da Uferms de hoje
	 * 
	 * @return
	 */
	private Double getValorUfermsAtual() {
		Date hoje = new Date();
		return ufermsBO.getUfermsByData(hoje).getValor();
	}

	/**
	 * Método para impressão do boleto pelo botão imprimir.
	 */
	public void imprimirBoleto() {
		if (this.model != null && this.model.isPersistent()) {
			ReportUtil reportUtil = new ReportUtil();
			Connection conn = reportUtil.getConnection(); 
			try {
				BoletoUtil butil = new BoletoUtil();
				byte[] boletoGerado = butil.gerarGuia(model);
				reportUtil.viewRelatorio("application/pdf", boletoGerado);
			} catch (Exception e) {
				e.printStackTrace();
				this.facesUtil.addErrorMessage(null, e.getMessage());
			} finally {
				try {
					conn.close();
				} catch (SQLException e2) {
					this.facesUtil.addErrorMessage(null, e2.getMessage());	
				}
			}
		} else {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para esta operação.");
		}
	}
	
	/**
	 * Método para gerar o boleto após ele ser salvo
	 */
	public void geraBoleto() {
			ReportUtil reportUtil = new ReportUtil();
			Boleto boleto = boletoBO.findById(Boleto.class,boletoImpressoId);
			Connection conn = reportUtil.getConnection(); 
			try {
				BoletoUtil butil = new BoletoUtil();
				byte[] boletoGerado = butil.gerarGuia(boleto);
				pdfGenerate(boletoGerado,"BOLETO_"+boleto.getId());
			} catch (Exception e) {
				e.printStackTrace();
				this.facesUtil.addErrorMessage(null, e.getMessage());
			} finally {
				try {
					conn.close();
				} catch (SQLException e2) {
					this.facesUtil.addErrorMessage(null, e2.getMessage());	
				}
			}
	}
	
	private void pdfGenerate(byte[] pdf, String fileprefix) throws FileNotFoundException, IOException {
		String pdfName = fileprefix.concat(".pdf");
		this.caminhoBoletoImpresso="/temp/"+pdfName;
		FileOutputStream fileOutputStream = new FileOutputStream(new File(reportPath+"/"+pdfName));
		OutputStream stream = new BufferedOutputStream(fileOutputStream);
		stream.write(pdf);
		stream.flush();
		stream.close();
	}
	
	public void imprimir(Boleto boleto){
		try {
			ReportUtil reportUtil = new ReportUtil();
			BoletoUtil butil = new BoletoUtil();
			byte[] boletoGerado = butil.gerarGuia(model);
			reportUtil.imprimeRelatorio("application/pdf", "Boleto "+ boleto.getId() , boletoGerado);
		} catch (Exception e) {
			e.printStackTrace();
		} 
	}
	
	public String viewEditarProcessoVinculado() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		} else {
			beginConversation();
			return "editProcesso?faces-redirect=true";
		}
	}
	
	public String cancelar() throws SGIException {
		try {
			validacaoUtil.assertRequired(this.model.getObservacao(), "Motivo do Cancelamento - Preenchimento obrigatório.");
			if (!validacaoUtil.isValid()){
				return null; 
			}
			model = boletoBO.cancelar(model);
			return viewDefaultRedirect();
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null; 
		}
	}
	
	public String editarProcessoVinculado() throws SGIException {
		try {
			validacaoUtil.assertRequired(this.getNovoNumeroProcesso(), "Número do novo processo a ser vinculado - Preenchimento obrigatório.");
			
			if(model.getProcesso()!=null){
				boolean naoPodeDesvincular = model.getProcesso().getStatusProcesso().equals(Processo.StatusProcesso.Ativo) && model.getSituacaoBoleto().equals(SituacaoBoleto.PAGO); 
				naoPodeDesvincular = naoPodeDesvincular && (!model.getProcesso().getCaminho().getEtapa().getTipo().equals(Etapa.ARQUIVO_INDEFERIDO)); 
				if(naoPodeDesvincular){
					this.facesUtil.addWarningMessage(null, "O processo precisa estar cancelado ou indeferido para ser desvinculado de um boleto pago.");
				}
			}
			
			if (!validacaoUtil.isValid()){
				return null;
			}
			Processo novo = processoBO.findByNumero(novoNumeroProcesso);
			
			model.setProcesso(novo);
			if(model.getSituacaoBoleto().equals(SituacaoBoleto.PAGO)){
				novo.setStatusPagamento(Processo.StatusPagamento.Pago);
			}
			
			boletoBO.save(model);
			
			return viewDefaultRedirect();
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
	}

	public boolean isTipoProtocoloSPI() {
		return tipoProtocoloSPI;
	}

	public void setTipoProtocoloSPI(boolean tipoProtocoloSPI) {
		this.tipoProtocoloSPI = tipoProtocoloSPI;
	}

	public boolean isVencimentoMesAtual() {
		return vencimentoMesAtual;
	}

	public void setVencimentoMesAtual(boolean vencimentoMesAtual) {
		this.vencimentoMesAtual = vencimentoMesAtual;
	}

	public Integer getQuantidadeParcelas() {
		return quantidadeParcelas;
	}

	public void setQuantidadeParcelas(Integer quantidadeParcelas) {
		this.quantidadeParcelas = quantidadeParcelas;
	}
	
	public Integer getDiaVencimento() {
		return diaVencimento;
	}

	public void setDiaVencimento(Integer diaVencimento) {
		this.diaVencimento = diaVencimento;
	}

	public String viewNewParcelado() {
		this.model = getModelInstance();
		return "newParcelado?faces-redirect=true";
	}
	
	public String viewCancelar() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		// Não pode cancelar um boleto pago
		}else if(SituacaoBoleto.PAGO.equals(model.getSituacaoBoleto()))
		{
			facesUtil.addErrorMessage(null, "Não é possível cancelar um boleto pago." );
			
			return null;
		} else {
			beginConversation();
			return "cancelar?faces-redirect=true";
		}
	}
	
	
	public String viewRestituir() {
		List<MovimentoBoleto> movimentoBoleto = boletoBO.getMovimentoBoletos(model);
		
		
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null,
					"Favor selecionar um item para essa operação.");
			return null;

		// Situações do Boleto em que se permite Restituição
		} else if (EnumSet.of(SituacaoBoleto.PAGO, SituacaoBoleto.CANCELADO,
				SituacaoBoleto.DUPLICADO).contains(model.getSituacaoBoleto())) {
			if (!movimentoBoleto.isEmpty()) {
				beginConversation();
				return "restituir?faces-redirect=true";
			} else {
				facesUtil
						.addErrorMessage(
								null,
								"Não foi possível realizar a restituição do "
										+ "Boleto selecionado, pois não foram encontradas "
										+ "movimentações de pagamento para o mesmo.");
				return null;
			}
		} else {
			facesUtil.addErrorMessage(null, "O boleto está "
					+ model.getSituacaoBoleto().getValor()
					+ ", logo não pode ser restituído.");
			return null;
		}

	}
	public String viewDarBaixa() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
			// Não pode dar baixa quando o boleto estiver nos estados abaixo:
		}else if(EnumSet.of(SituacaoBoleto.PAGO,
				SituacaoBoleto.CANCELADO,
				SituacaoBoleto.RESTITUIDO,
				SituacaoBoleto.DUPLICADO).contains(model.getSituacaoBoleto()))
		{
			facesUtil.addErrorMessage(null, "Não é possível dar baixa em um boleto "+model.getSituacaoBoleto().getValor()+".");
			return null;
		}
		else{
			beginConversation();
			return "darBaixa?faces-redirect=true";
		}
	}
	
	public String viewListagemArrecadacaoDiaria() {
		beginConversation();
		return "listagemArrecadacaoDiaria?faces-redirect=true";
	}
	
	public String viewListagemArrecadacao() {
		beginConversation();
		return "listagemArrecadacao?faces-redirect=true";
	}
	
	public String viewListagemBoletos() {
		beginConversation();
		return "listagemBoletos?faces-redirect=true";
	}
	 
	public void imprimirListagemBoletos() {
		ReportUtil reportUtil = new ReportUtil();
		Connection conn = reportUtil.getConnection(); 
		try {
			String  caminhoReports= reportUtil.getCaminho("/jsp/florestal/Reports/");
			
			Map<String,Object> params = new HashMap<String, Object>(); 
			
			params.put("dtInicio", convertDate((Date)reportFilters.get("dtInicio")));
			params.put("dtFim", convertDate((Date)reportFilters.get("dtFim")));
			params.put("dtInicioPagamento",  convertDate((Date)reportFilters.get("dtInicioPagamento")));
			params.put("dtFimPagamento", convertDate((Date)reportFilters.get("dtFimPagamento")));
			params.put("pkBoleto", reportFilters.get("pkBoleto") );
			System.out.println("#null pointer");
			//Tratar pessoa
			Pessoa contribuinte = (Pessoa)reportFilters.get("pessoa");
			String cpfCnpj;
			if(contribuinte==null){
				cpfCnpj="";
			}else if(contribuinte.getTipo().equals(TipoPessoa.JURIDICA)){
				cpfCnpj=((PessoaJuridica)contribuinte).getCnpj();
			}
			else{
				cpfCnpj=((PessoaFisica)contribuinte).getCpf();
			}
				
			params.put("numeroCpfCnpj", cpfCnpj);
			SituacaoBoleto situacao = (SituacaoBoleto)reportFilters.get("situacaoBoleto");
			params.put("situacaoBoleto", situacao==null?"":situacao.getId());
			params.put("REPORT_PATH", caminhoReports );
			
			JasperPrint print = boletoBO.imprimirListagemBoletos(params,caminhoReports, conn);
			
			reportUtil.viewRelatorio("application/pdf", print);
		} catch (Exception e) {
			e.printStackTrace();
			this.facesUtil.addErrorMessage(null, e.getMessage());
		} finally {
			try {
				conn.close();
			} catch (SQLException sqlExceptione) {
				
				this.facesUtil.addErrorMessage(null, sqlExceptione.getMessage());	
			}
		}
	}
	
	
	public void imprimirArrecadacaoConsolidada() {
		ReportUtil reportUtil = new ReportUtil();
		Connection conn = reportUtil.getConnection(); 
		try {
			String  caminhoReports= reportUtil.getCaminho("/jsp/florestal/Reports/");
			
			Map<String,Object> params = new HashMap<String, Object>(); 
			
			params.put("dtInicio", convertDate((Date)reportFilters.get("dtInicio")));
			params.put("dtFim", convertDate((Date)reportFilters.get("dtFim")));
			params.put("REPORT_PATH", caminhoReports );
			JasperPrint print = boletoBO.imprimirArrecadacaoConsolidada(params,caminhoReports, conn);
			reportUtil.viewRelatorio("application/pdf", print);
		} catch (Exception e) {
			e.printStackTrace();
			this.facesUtil.addErrorMessage(null, e.getMessage());
		} finally {
			try {
				conn.close();
			} catch (SQLException sqlExceptione) {
				
				this.facesUtil.addErrorMessage(null, sqlExceptione.getMessage());	
			}
		}
	}
	
	public void imprimirListagemArrecadacaoDiaria() {
		ReportUtil reportUtil = new ReportUtil();
		Connection conn = reportUtil.getConnection(); 
		try {
			String  caminhoReports= reportUtil.getCaminho("/jsp/florestal/Reports/");
			
			Map<String,Object> params = new HashMap<String, Object>(); 
			
			params.put("dataInicioCredito", convertDate((Date)reportFilters.get("dataInicioCredito")));
			params.put("dataFimCredito", convertDate((Date)reportFilters.get("dataFimCredito")));
			params.put("dataInicioMovimento",  convertDate((Date)reportFilters.get("dataInicioMovimento")));
			params.put("dataFimMovimento", convertDate((Date)reportFilters.get("dataFimMovimento")));
			params.put("formaPagamento", reportFilters.get("formaPagamento") );
			params.put("numeroGuia", reportFilters.get("codigoBoleto") );
			params.put("REPORT_PATH", caminhoReports );
			JasperPrint print = boletoBO.imprimirListagemArrecadacaoDiaria(params,caminhoReports, conn);
			
			reportUtil.viewRelatorio("application/pdf", print);
		} catch (Exception e) {
			e.printStackTrace();
			this.facesUtil.addErrorMessage(null, e.getMessage());
		} finally {
			try {
				conn.close();
			} catch (SQLException sqlExceptione) {
				
				this.facesUtil.addErrorMessage(null, sqlExceptione.getMessage());	
			}
		}
	}
	
	private String convertDate(Date date) {
		if(date==null)
			return "";
		SimpleDateFormat format = new SimpleDateFormat( "dd/MM/yyyy" );
		String str = format.format(date);
		return str;
	}

	
	
	public String getCaminhoRelatorio() {
		return caminhoRelatorio;
	}

	public void setCaminhoRelatorio(String caminhoRelatorio) {
		this.caminhoRelatorio = caminhoRelatorio;
	}
	

	public Double getValorReaisCalculado() {
		return valorReaisCalculado;
	}

	public void setValorReaisCalculado(Double valorReaisCalculado) {
		this.valorReaisCalculado = valorReaisCalculado;
	}
	
	public String getNovoNumeroProcesso() {
		return novoNumeroProcesso;
	}

	public void setNovoNumeroProcesso(String novoNumeroProcesso) {
		this.novoNumeroProcesso = novoNumeroProcesso;
	}

	public Map<String, Object> getReportFilters() {
		return reportFilters;
	}

	public void setReportFilters(Map<String, Object> reportFilters) {
		this.reportFilters = reportFilters;
	}

	public Integer getBoletoImpressoId() {
		return boletoImpressoId;
	}

	public void setBoletoImpressoId(Integer boletoImpressoId) {
		this.boletoImpressoId = boletoImpressoId;
	}

	public String getCaminhoBoletoImpresso() {
		return caminhoBoletoImpresso;
	}

	public void setCaminhoBoletoImpresso(String caminhoBoletoImpresso) {
		this.caminhoBoletoImpresso = caminhoBoletoImpresso;
	}

	public String getJustificativaBaixa() {
		return justificativaBaixa;
	}

	public void setJustificativaBaixa(String justificativaBaixa) {
		this.justificativaBaixa = justificativaBaixa;
	}

	public Date getDataBaixa() {
		return dataBaixa;
	}

	public void setDataBaixa(Date dataBaixa) {
		this.dataBaixa = dataBaixa;
	}
	
	public PessoaFisica getSessionTecnico() throws SGIException {
		return (PessoaFisica) pessoaFisicaMB.getSessionPessoaFisica();
	}

	public String getObservacaoRestituicao() {
		return observacaoRestituicao;
	}

	public void setObservacaoRestituicao(String observacaoRestituicao) {
		this.observacaoRestituicao = observacaoRestituicao;
	}

	public Double getValorRestituicao() {
		return valorRestituicao;
	}

	public void setValorRestituicao(Double valorRestituicao) {
		this.valorRestituicao = valorRestituicao;
	}
	
}
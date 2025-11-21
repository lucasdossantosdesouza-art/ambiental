
package br.gov.ms.imasul.siriema.mb;

import java.io.IOException;
import java.io.OutputStream;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletResponse;
import javax.xml.bind.JAXBException;
import javax.xml.ws.WebServiceException;

import br.gov.ms.imasul.siriema.annotation.PessoaLoggedIn;
import br.gov.ms.imasul.siriema.bo.IDAEMSBO;
import br.gov.ms.imasul.siriema.bo.IDeclaracaoTFRMBO;
import br.gov.ms.imasul.siriema.domain.MesesAno;
import br.gov.ms.imasul.siriema.domain.SituacaoDeclaracaoTFRM;
import br.gov.ms.imasul.siriema.domain.SituacaoPessoaJuridica;
import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.imasul.siriema.entity.DAEMS;
import br.gov.ms.imasul.siriema.entity.DeclaracaoMinerio;
import br.gov.ms.imasul.siriema.entity.DeclaracaoTFRM;
import br.gov.ms.imasul.siriema.entity.IPessoa;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaJuridica;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named
@ConversationScoped
public class DeclaracaoTFRMMB extends BaseMB<DeclaracaoTFRM> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@EJB IDeclaracaoTFRMBO declaracaoTFRMBO;
	
	@EJB IDAEMSBO daemsBO;	
	
	@Inject
	private SearchPessoaMB searchPessoaMB;
	
	@Inject @PessoaLoggedIn IPessoa pessoaLoggedIn;
	
	@Inject
	private SecurityMB security;

	private String mesAnoReferencia;
	
	private DeclaracaoMinerio extracao = new DeclaracaoMinerio();
	
	private List<DeclaracaoMinerio> extracoes = new ArrayList<DeclaracaoMinerio>();
	
	private Double quantidadeTotalDentroEstado = 0.0, quantidadeTotalForaEstado = 0.0;
	
	private boolean checkDeclaracaoOk;
	
	private Pessoa contribuinte = null;
	
	private DAEMS selectedDAEMS;
	
	private DeclaracaoTFRM declaracaoTFRM;
	
	private DAEMS daems;
	
	private Date dataPagamento = new Date();
	
	public String getMesAnoReferencia() {
		return mesAnoReferencia;
	}

	public void setMesAnoReferencia(String mesAnoReferencia) {
		this.mesAnoReferencia = mesAnoReferencia;
	}

	public DeclaracaoMinerio getExtracao() {
		return extracao;
	}

	public void setExtracao(DeclaracaoMinerio extracao) {
		this.extracao = extracao;
	}

	public List<DeclaracaoMinerio> getExtracoes() {
		return extracoes;
	}

	public void setExtracoes(List<DeclaracaoMinerio> extracoes) {
		this.extracoes = extracoes;
	}

	public boolean isCheckDeclaracaoOk() {
		return checkDeclaracaoOk;
	}

	public void setCheckDeclaracaoOk(boolean checkDeclaracaoOk) {
		this.checkDeclaracaoOk = checkDeclaracaoOk;
	}

	public Pessoa getContribuinte() {
		return contribuinte;
	}

	public void setContribuinte(Pessoa contribuinte) {
		this.contribuinte = contribuinte;
	}

	@Override
	public void loadList() {
		if (security.getProfile().equals(TipoPessoa.TECNICO)) {
			list = declaracaoTFRMBO.findAll();
		} else {
			list = declaracaoTFRMBO.findAllByContribuinte((Pessoa)pessoaLoggedIn);
		}
	}

	public String getMesAno(DeclaracaoTFRM declaracaoTFRM) {
		return declaracaoTFRM.getMesReferencia().getValor() + " / " + declaracaoTFRM.getAnoReferencia();
	}
	
	public String viewNewTFRM() {
		this.model = getModelInstance();
		super.beginConversation();
		return "newDeclaracaoTFRM?faces-redirect=true";
	}
	
	public String viewConfirmacaoDeclaracaoTFRM() {
		try {
			if (extracoes.isEmpty()) {
				facesUtil.addErrorMessage(null, "Toda declaração deve estar associada a uma Extração de Minério.");
				return null;
			}
			
			model.setContribuinte((Pessoa)pessoaLoggedIn);
			declaracaoTFRMBO.validaMesAnoReferencia(model);
			
			mesAnoReferencia = model.getMesReferencia().getValor() + " / " + model.getAnoReferencia().toString();
			model.setTotalDentroEstado(quantidadeTotalDentroEstado);
			model.setTotalForaEstado(quantidadeTotalForaEstado);
			model.setUferms(declaracaoTFRMBO.getValorUFERMSMesReferencia(model));
			model.setValorTFRM(declaracaoTFRMBO.calculaValorTFRM(model));
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		}
		
		return "confirmationDeclaracaoTFRM?faces-redirect=true";
	}
	
	public String backToNewDeclaracaoTFRM() {
		return "newDeclaracaoTFRM?faces-redirect=true";
	}
	
	public String viewNewSemMovimento() {
		this.model = getModelInstance();
		super.beginConversation();
		return "newDeclaracaoSemMovimento?faces-redirect=true";
	}
	
	public String viewRetificar() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return viewDefault();
		} else {
			beginConversation();
			if (model.getSituacao().equals(SituacaoDeclaracaoTFRM.CANCELADA) || (model.getPaga() != null && model.getPaga() == true) ) {
				this.facesUtil.addWarningMessage(null, "Somente é possível retificar Declarações que não foram pagas ou que não foram canceladas.");
				return viewDefault();
			} else {
				mesAnoReferencia = model.getMesReferencia().getValor() + " / " +model.getAnoReferencia().toString();
				setupModelDeclaracaoTFRM();
				if (extracoes.isEmpty()) {
					return "retificarDeclaracaoSemMovimento?faces-redirect=true";
				} else {
					return "retificarDeclaracaoTFRM?faces-redirect=true";
				}
			}
		}
	}
	
	public String viewDetail() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return viewDefault();
		} else {
			beginConversation();
			mesAnoReferencia = model.getMesReferencia().getValor() + " / " +model.getAnoReferencia().toString();
			setupModelDeclaracaoTFRM();
			if (extracoes.isEmpty()) {
				return "detailDeclaracaoSemMovimento?faces-redirect=true";
			} else {
				return "detailDeclaracaoTFRM?faces-redirect=true";
			}
		}
	}
	
	private void setupModelDeclaracaoTFRM() {
		extracoes = declaracaoTFRMBO.getDeclaracaoMinerios(model);
	}
	
	public String cancelarDeclaracao() {
		if (model.getSituacao().equals(SituacaoDeclaracaoTFRM.CANCELADA)) {
			this.facesUtil.addWarningMessage(null, "Esta declaração já está cancelada.");
			return null;
		}
		
		try {
			declaracaoTFRMBO.cancelarDeclaracaoTFRM(model);
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		
		this.facesUtil.addInfoMessage(null, "Declaração cancelada com sucesso.");
		return viewDefault();
	}
	
	public void addExtracao() {
		validacaoUtil.assertRequired(extracao.getMinerio(), "Minério - Preenchimento obrigatório.");
		validacaoUtil.assertRequired(extracao.getQuantidadeDentroEstado(), "Quantidade Extraída e Destinada para Dentro do Estado (t) - Preenchimento obrigatório.");
		validacaoUtil.assertRequired(extracao.getQuantidadeForaEstado(), "Quantidade Extraída e Destinada para Fora do Estado (t) - Preenchimento obrigatório.");

		if (!validacaoUtil.isValid()) return;
		
		for (DeclaracaoMinerio d : extracoes) {
			if (d.getMinerio().equals(extracao.getMinerio())) {
				facesUtil.addErrorMessage(null, "Esse Minério extraído já foi inserido.");
				return;
			}
		}

		try {
			extracoes.add(extracao);
			extracao = new DeclaracaoMinerio();
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}
	
	public void removeExtracao(DeclaracaoMinerio extracao){
		extracoes.remove(extracao);
	}
	
	public Double getTotalExtraidoMinerio(DeclaracaoMinerio extracao) {
		return extracao.getQuantidadeDentroEstado() + extracao.getQuantidadeForaEstado();
	}
	
	public Double getQuantidadeTotalDentroEstado() {
		quantidadeTotalDentroEstado = 0.0;
		
		for (DeclaracaoMinerio extracao : extracoes) {
			quantidadeTotalDentroEstado += extracao.getQuantidadeDentroEstado();
		}
		
		return quantidadeTotalDentroEstado;
	}
	
	public Double getQuantidadeTotalForaEstado() {
		quantidadeTotalForaEstado = 0.0;
		
		for (DeclaracaoMinerio extracao : extracoes) {
			quantidadeTotalForaEstado += extracao.getQuantidadeForaEstado();
		}
		
		return quantidadeTotalForaEstado;
	}
	
	public Double getQuantidadeTotalExtraida() {
		Double total = 0.0;
		
		for (DeclaracaoMinerio extracao : extracoes) {
			total += extracao.getQuantidadeDentroEstado() + extracao.getQuantidadeForaEstado();
		}
		
		return total;
	}
		
	public MesesAno getMesReferenciaModel(String mesAnoReferencia) throws SGIException {
		try {
			String[] arrayMesAnoReferencia = mesAnoReferencia.split("/");
			String mesReferencia = arrayMesAnoReferencia[0].trim().toUpperCase().replace("Ç", "C");
			
			MesesAno mes = MesesAno.valueOf(mesReferencia);
			
			if (mes == null) {
				facesUtil.addErrorMessage(null, "Erro na recuperação do Mês de Referência.");
				log.error("Não foi possível recuperar o Mês de Referência a partir do " + mesAnoReferencia);
				return null;
			} 
			
			return mes;
			
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	public String saveDeclaracaoTFRM() {
		try {
			model.setSituacao(SituacaoDeclaracaoTFRM.EMITIDA);
			model.setPaga(false);
			model.setDaems(null);
			
			declaracaoTFRMBO.save(model, extracoes);
			if (!super.getConversation().isTransient()) {
				super.getConversation().end();
			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		return viewDefaultRedirect();
	}
	
	public String saveDeclaracaoSemMovimento() {
		try {
			model.setSituacao(SituacaoDeclaracaoTFRM.SEM_MOVIMENTACAO);
			model.setContribuinte((Pessoa)pessoaLoggedIn);
			
			declaracaoTFRMBO.validaMesAnoReferencia(model);
			
			declaracaoTFRMBO.save(model);
			if (!super.getConversation().isTransient()) {
				super.getConversation().end();
			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		return viewDefaultRedirect();
	}
	
	public List<Integer> getlistAnoReferencia() {
		List <Integer> anosReferencia = new ArrayList<Integer>();
		Calendar cal = Calendar.getInstance();
        int anoAtual = cal.get(Calendar.YEAR);
		@SuppressWarnings("static-access")
		int anoDecreto = DeclaracaoTFRM.DATA_DECRETO.get(DeclaracaoTFRM.DATA_DECRETO.YEAR);
        
        for (int ano = anoAtual; ano >= anoDecreto ; ano--) {
        	anosReferencia.add(ano);
        }
		return anosReferencia;
	}
	
	public boolean pessoaHasPorteSituacao() {
		if (((PessoaJuridica)pessoaLoggedIn).getPorteEmpresa() == null || ((PessoaJuridica)pessoaLoggedIn).getSituacaoPessoaJuridica() == null) {
			return false;
		}
		
		return true;
	}
	
	public boolean pessoaHasSituacaoAtiva() {
		if (((PessoaJuridica)pessoaLoggedIn).getSituacaoPessoaJuridica().equals(SituacaoPessoaJuridica.ATIVA)) {
			return true;
		}
		
		return false;
	}
	
	@SuppressWarnings("unchecked")
	public String search() {
		if (!filters.isEmpty()) {
			try {
				super.beginConversation();
				if (contribuinte != null && !contribuinte.toString().equals("")) {
					filters.put("contribuinte", contribuinte);
				}

				list = declaracaoTFRMBO.findFiltered((Class<DeclaracaoTFRM>)getModelInstance().getClass(), filters, (Pessoa)pessoaLoggedIn);
			}catch (Exception e) {
				this.facesUtil.addErrorMessage(null, e.getMessage());
				return null;
			}
			return "default?faces-redirect=true";
		}
		return viewDefault();
	}
	
	@Override
	public void clearFilters() {
		contribuinte = null;
		searchPessoaMB.setAutoCompleteSelected(null);
		super.clearFilters();
	}
	
	public String getRazaoSocialPessoa(DeclaracaoTFRM declaracaoTFRM) {
		return ((PessoaJuridica)declaracaoTFRM.getContribuinte()).getRazaoSocial();
	}

	/**
	 * @return the selectedDAEMS
	 */
	public DAEMS getSelectedDAEMS() {
		return selectedDAEMS;
	}

	/**
	 * @param selectedDAEMS the selectedDAEMS to set
	 */
	public void setSelectedDAEMS(DAEMS selectedDAEMS) {
		this.selectedDAEMS = selectedDAEMS;
	}
	
	
	public String viewPagamento(DeclaracaoTFRM tfrm){
		beginConversation();
		declaracaoTFRM = tfrm;
		
		if (!declaracaoTFRM.getSituacao().equals(SituacaoDeclaracaoTFRM.EMITIDA)) {
			this.facesUtil.addWarningMessage(null, "Não há dados de pagamento para esta declaração.");
			return null;
		}
		
		return "pagamento?faces-redirect=true";
	}

	
	public void gerarDAEMS(){
		try {
			if (this.dataPagamento.before(DateUtil.today())) {
				facesUtil.addErrorMessage(null, "A data de pagamento informada não pode ser anterior à data atual.");
				return;
			}
			
			daems = declaracaoTFRM.getDaems();
			if (daems == null) {
				daems = declaracaoTFRMBO.getDAEMSInstance(declaracaoTFRM);
				daems.setDataPagamento(daems.getVencida() ? this.dataPagamento : daems.getDataVencimento());
			} else if (daems.getVencida()
							&& !(DateUtil.compareDateOnly(this.dataPagamento, daems.getDataPagamento()) == 0)) {
				daems = declaracaoTFRMBO.getDAEMSInstance(declaracaoTFRM);
				daems.setDataPagamento(this.dataPagamento); // Define data de pagamento da view
			}

			daems = daemsBO.gerarTFRM(daems);
			declaracaoTFRM.setDaems(daems);
			declaracaoTFRM = declaracaoTFRMBO.save(declaracaoTFRM);
			
		} catch (SGIException e) {
			facesUtil.addErrorMessage(null, "Ocorreu um erro durante a geração da DAEMS, por favor contate o administrador do sistema.");
			log.error(e);
		} catch (JAXBException e) {
			facesUtil.addErrorMessage(null, "Ocorreu um erro durante a geração da DAEMS, por favor contate o administrador do sistema.");
			log.error(e);
		} catch (WebServiceException e) {
			facesUtil.addErrorMessage(null, "Ocorreu um erro durante a geração da DAEMS, por favor contate o administrador do sistema.");
			log.error(e);
		} catch (ParseException e) {
			facesUtil.addErrorMessage(null, "Ocorreu um erro durante a geração da DAEMS, por favor contate o administrador do sistema.");
			log.error("Erro durante a formatação de datas.", e);
		} catch (Throwable e) {
			facesUtil.addErrorMessage(null, "Ocorreu um erro durante a geração da DAEMS, por favor contate o administrador do sistema.");
			log.error(e);
		}
		
	}

	public void imprimirDAEMS() throws ServletException, IOException {
		FacesContext facesContext = FacesContext.getCurrentInstance();
	    ExternalContext externalContext = facesContext.getExternalContext();
	    HttpServletResponse response = (HttpServletResponse) externalContext.getResponse();

	    response.reset(); 
	    response.setContentType("application/pdf");
	    response.setHeader("Content-disposition", "inline; filename=\"TFRM_"+ daems.getNumeroDocumento().replaceAll("\\D+", "") + ".pdf\"");
	    
	    byte[] buffer = new byte[4096];

	    try {
		    buffer = daemsBO.gerarPDF(daems);
		} catch (Exception e) {
			log.error(e);
			facesUtil.addErrorMessage(null, "Ocorreu um erro durante a impressão da TFRM, por favor tente novamente. Persistindo o erro contate o suporte ao sistema.");
		}

		OutputStream output = response.getOutputStream();
		output.write(buffer);
		output.close();
	    
	    facesContext.responseComplete();
	}
	public DeclaracaoTFRM getDeclaracaoTFRM() {
		return declaracaoTFRM;
	}

	public void setDeclaracaoTFRM(DeclaracaoTFRM declaracaoTFRM) {
		this.declaracaoTFRM = declaracaoTFRM;
	}

	public DAEMS getDaems() {
		return daems;
	}

	public void setDaems(DAEMS daems) {
		this.daems = daems;
	}

	/**
	 * @return the dataPagamento
	 */
	public Date getDataPagamento() {
		return dataPagamento;
	}

	/**
	 * @param dataPagamento the dataPagamento to set
	 */
	public void setDataPagamento(Date dataPagamento) {
		this.dataPagamento = dataPagamento;
	}
	
	/**
	 * @return the dataVencimento
	 */
	public Date getDataVencimento() {
		try {
			return declaracaoTFRMBO.getDataVencimento(model);
		} catch (ParseException e) {
			facesUtil.addErrorMessage(null, "Não foi possível recuperar a data de vencimento para a data informada.");
		}
		return null;
	}
	
	/**
	 * 
	 */
	public boolean isVencida() {
		try {
			return DateUtil.compareDateOnly(DateUtil.today(), getDataVencimento()) > 0;
		} catch (ParseException e) {
			facesUtil.addErrorMessage(null, "Não foi possível recuperar a data de vencimento para a data informada.");
		}
		return false;
	}
	
}
				
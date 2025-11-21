package br.gov.ms.imasul.siriema.mb;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;
import javax.naming.NamingException;

import br.gov.ms.imasul.siriema.service.EflorestalService;
import net.sf.jasperreports.engine.JasperPrint;

import org.primefaces.model.SortOrder;
import org.richfaces.component.UITree;
import org.richfaces.event.TreeSelectionChangeEvent;

import br.gov.ms.imasul.siriema.bo.IAtividadeIsentaBO;
import br.gov.ms.imasul.siriema.bo.IDeclaracaoAtividadeIsentasBO;
import br.gov.ms.imasul.siriema.bo.IPessoaBO;
import br.gov.ms.imasul.siriema.domain.StatusDeclaracaoAtividadeIsenta;
import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.imasul.siriema.entity.AtividadeIsentas;
import br.gov.ms.imasul.siriema.entity.DeclaracaoAtividadeIsentas;
import br.gov.ms.imasul.siriema.util.JasperUtil;
import br.gov.ms.imasul.siriema.view.AtividadeIsentaNode;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.model.BaseLazyDataModel;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;
import br.gov.ms.sgi.crud.view.util.ReportUtil;

import com.google.common.collect.Lists;

/**
 *
 */
@Named
@ConversationScoped
public class DeclaracaoAtividadeIsentasMB extends BaseMB<DeclaracaoAtividadeIsentas> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	
	@EJB IDeclaracaoAtividadeIsentasBO declaracaoAtividadeIsentaBO;
	
	@EJB IPessoaBO pessoaBO;
	
	@EJB IAtividadeIsentaBO atividadeIsentaBO;
	
	@Inject SecurityMB security;
	
	@Resource(lookup = "java:app/data/temp")
	private String pathTemp = null;
	
	private String codigoSeguranca;
	private String numeroDocumentoPessoa = "";
	private String numeroDeclaracao;
	private String tipoDeIdentificacaoPessoa = "cpf";
	
	private AtividadeIsentas atividadeIsentas;
	private AtividadeIsentas atividadeIsentaLocalizar;
	private AtividadeIsentaNode currentSelection;
	
	private StatusDeclaracaoAtividadeIsenta statusDeclaracao;
	
	private List<AtividadeIsentaNode> atividadeIsentaRoot;
	private List<DeclaracaoAtividadeIsentas> declaracoes;
	
	private String arquivo;
	
	public List<DeclaracaoAtividadeIsentas> getDeclaracoes() {
		return declaracoes;
	}

	public void setDeclaracoes(List<DeclaracaoAtividadeIsentas> declaracoes) {
		this.declaracoes = declaracoes;
	}

	private boolean isPesquisa = false;
	
	public List<DeclaracaoAtividadeIsentas> list(){
		return declaracaoAtividadeIsentaBO.findAll();
	}
	
	public String validacaoDeclaracao() {
		if (codigoSeguranca != null && !codigoSeguranca.equals("")) {
			try {
				this.setModel(declaracaoAtividadeIsentaBO.findDeclaracaoByCodigoSeguranca(codigoSeguranca));
				if (this.model == null) {
					this.facesUtil.addErrorMessage(null, "O código informado não pertence a uma Declaração Ambiental Eletrônica válida.");
				} else if(StatusDeclaracaoAtividadeIsenta.CANCELADO.equals(this.model.getStatusDeclaracao())) {
					this.facesUtil.addErrorMessage(null, "Essa Declaração está cancelada.");
				} else {
					this.imprimirDeclaracaoAtividadeIsentaPeloEflorestal(this.model.getId());
				}
			} catch (SGIException e) {
				this.facesUtil.addMessage(e);
			}
		} else {
			this.facesUtil.addErrorMessage(null, "Código Segurança - Preenchimento obrigatório.");
		}
		return null;
	}
	
	public void imprimirDeclaracaoAmbiental() {
		ReportUtil reportUtil = new ReportUtil();
		Connection conn = reportUtil.getConnection(); 
		try {
			JasperPrint print = declaracaoAtividadeIsentaBO.imprimirDeclaracaoAmbiental(reportUtil.getCaminhoArquivo(),
					reportUtil.getCaminho("/jsp/florestal/Reports/"), this.model, conn);
			reportUtil.viewRelatorio("application/pdf", print);
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, e.getMessage());
		} finally {
			try {
				conn.close();
			} catch (SQLException sqlExceptione) {
				this.facesUtil.addErrorMessage(null, sqlExceptione.getMessage());	
			}
		}
	}
	
	public String getRelatorio(){
		if (model.isPersistent()) {
			byte[] relatorio = buildRelatorio();
			if (relatorio != null) {
				try {
					String nomeRelatorio;
					if (model.getNumero() != null) {
						nomeRelatorio = "DeclaracaoAtividadeIsenta"
								+ model.getNumero() + ".pdf";
					} else {
						nomeRelatorio = "DeclaracaoAtividadeIsenta"
								+ System.currentTimeMillis() + ".pdf";
					}

					File caminho = new File(pathTemp, nomeRelatorio);
					if (!caminho.exists()) {
						caminho.createNewFile();
					} else {
						caminho.delete();
					}
					FileOutputStream fos = new FileOutputStream(caminho);
					OutputStream stream = new BufferedOutputStream(fos);
					stream.write(relatorio);
					stream.close();
					return "/temp/".concat(nomeRelatorio);
				} catch (FileNotFoundException e) {
					e.printStackTrace();
					facesUtil
							.addErrorMessage(null,
									"Não foi possível gerar o arquivo da Declaração de Atividade Isenta.");
				} catch (IOException e) {
					e.printStackTrace();
					facesUtil
							.addErrorMessage(null,
									"Ocorreu um erro ao escrever dados na Declaração de Atividade Isenta.");
				}
			}
		}
		return null;
	}
	
	private byte[] buildRelatorio() {
		ReportUtil reportUtil = new ReportUtil();
		Connection conn = reportUtil.getConnection();
		try {
			JasperPrint print = declaracaoAtividadeIsentaBO.
					imprimirDeclaracaoAtividadeIsenta(
							reportUtil.getCaminhoArquivo(), this.model, conn);
			return JasperUtil.export(print);
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, e.getMessage());
		} finally {
			try {
				conn.close();
			} catch (SQLException sqlExceptione) {
				this.facesUtil
						.addErrorMessage(null, sqlExceptione.getMessage());
			}
		}
		return new byte[]{(byte)0xe0};
	}

	@Override
	public String save() {
		if (!model.isPersistent()) {
			this.model.setAtividadeIsentas(this.atividadeIsentas);
			this.model.setDataDeclaracao(new Date());
			this.model.setPessoa(security.getLoggedIn());
			this.model = declaracaoAtividadeIsentaBO.save(this.model);
			this.arquivo = getRelatorio();
			return viewDefaultRedirect();
		}
		return viewDefaultRedirect();
	}
	
	public void selectionChangeListener(TreeSelectionChangeEvent event) {
        List<Object> selection = new ArrayList<Object>(event.getNewSelection());
        Object currentSelectionKey = selection.get(0);
        UITree tree = (UITree) event.getSource();
        Object storedKey = tree.getRowKey();
        tree.setRowKey(currentSelectionKey);
        if(((AtividadeIsentaNode) tree.getRowData()).isLeaf()){
	        currentSelection = (AtividadeIsentaNode) tree.getRowData();
	        atividadeIsentas = currentSelection.getAtividadeIsenta();
        }else{
        	currentSelection = null;
        	atividadeIsentas = null;
        }
        tree.setRowKey(storedKey);
	}
	
	public void selectionChangeListenerLocalizar(TreeSelectionChangeEvent event) {
		selectionChangeListener(event);
		setAtividadeIsentaLocalizar(currentSelection.getAtividadeIsenta());
		setAtividadeIsentas(null);
	}
	
	public List<AtividadeIsentaNode> getAtividadeIsentaRoot() {
		try {
			if (atividadeIsentaRoot == null) {
				atividadeIsentaRoot = Lists.newArrayList();
				List<AtividadeIsentas> roots;

				roots = atividadeIsentaBO.getRootNodes();

				for(AtividadeIsentas root : roots) {
					atividadeIsentaRoot.add(new AtividadeIsentaNode(root, "root"));
				}
			}
		}
	    catch (SGIException e) {
	    	facesUtil.addMessage(e);
		} catch (NamingException e) {
			e.printStackTrace();
		}
		return atividadeIsentaRoot;

	}
	
	@Override
	public List<DeclaracaoAtividadeIsentas> getList() {
		try {
			if (list == null) {
				loadList();
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return list;
	}
	
	@Override
	public void loadList() {
		if (security.getProfile().equals(TipoPessoa.TECNICO)) {
			list = declaracaoAtividadeIsentaBO.findAll(DeclaracaoAtividadeIsentas.class, orderListBy);
		} else {
			list = declaracaoAtividadeIsentaBO.findAllByPessoa(security.getLoggedIn());
		}
	}
	
	@Override
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void lazySearchList() throws Exception {
		if (!filters.isEmpty()) {
			if (atividadeIsentaLocalizar != null) {
				filters.put("atividadeIsentas", atividadeIsentaLocalizar);
			}
			if(security.getProfile()!=TipoPessoa.TECNICO){
				filters.put("pessoa",security.getLoggedIn());
			}
			lazyList = new FilteredLazyDataModel(DeclaracaoAtividadeIsentas.class, declaracaoAtividadeIsentaBO, filters);
		}
	}
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void limparCamposBusca(){
		filters.clear(); 
		atividadeIsentaLocalizar = null;
		lazyList = new FilteredLazyDataModel(DeclaracaoAtividadeIsentas.class, declaracaoAtividadeIsentaBO, filters);
	}
	
	public void cancelar(){
		if(model != null){
			if(model.getStatusDeclaracao() != StatusDeclaracaoAtividadeIsenta.CANCELADO){
				model.setStatusDeclaracao(StatusDeclaracaoAtividadeIsenta.CANCELADO);
				bo.save(model);
			}else{
				this.facesUtil.addWarningMessage(null, "A Declaração de Atividade Isenta já está cancelada");
			}
		}else{
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
		}
	}
	
	public void validaImpressaoDeclaracaoAtividadeIsenta() {
		if (this.model != null && this.model.isPersistent()) {
			if(this.getModel().getStatusDeclaracao().equals(StatusDeclaracaoAtividadeIsenta.CANCELADO))
			{
				this.facesUtil.addWarningMessage(null, "Declarações de Atividades Isentas canceladas não podem ser impressas .");
			}
		} else {
			this.facesUtil.addWarningMessage(null, "Favor selecionar uma declaração de atividade isenta na listagem abaixo.");
		}
	}
	
	public void validaSaveDeclaracaoAtividadeIsenta(){
		if(this.atividadeIsentas == null){
			this.facesUtil.addErrorMessage(null, "Atividade Isenta - Campo Obrigatório");
		}
		if(security.getLoggedIn().getMunicipio() == null){
			this.facesUtil.addWarningMessage(null, "Você deve preencher o município em seu cadastro .");
		}
		if(security.getLoggedIn().getEstado() == null){
			this.facesUtil.addWarningMessage(null, "Você deve preencher o estado em seu cadastro .");
		}
	}
	
	public void imprimir(DeclaracaoAtividadeIsentas declaracao){
		try {
			ReportUtil reportUtil = new ReportUtil();
			Connection conn = reportUtil.getConnection(); 
			JasperPrint print = declaracaoAtividadeIsentaBO.imprimirDeclaracaoAtividadeIsenta(reportUtil.getCaminhoArquivo(), declaracao, conn);
			reportUtil.imprimeRelatorio("application/pdf", "Certificado "+ declaracao.getNumero() , print);
		} catch (Exception e) {
			e.printStackTrace();
		} 
		
	}

	public void imprimirDeclaracao(){
		imprimirDeclaracaoAtividadeIsentaPeloEflorestal(model.getId());
	}

	private void imprimirDeclaracaoAtividadeIsentaPeloEflorestal(Integer id) {
		final EflorestalService eflorestalService = new EflorestalService();
		try {
			byte[] pdf = eflorestalService.gerarDeclaracaoAtividadeIsenta(id);
			String fileprefix = "DECLARAÇÃO DE ATIVIDADE ISENTA";
			ReportUtil.view(fileprefix, pdf);
		} catch (Exception e) {
			e.printStackTrace();
			facesUtil.addErrorMessage(null, "Ocorreu um erro ao imprimir a declaração de atividade isenta.");
		}
	}

	public String getCodigoSeguranca() {
		return codigoSeguranca;
	}

	public void setCodigoSeguranca(String codigoSeguranca) {
		this.codigoSeguranca = codigoSeguranca;
	}

	public AtividadeIsentas getAtividadeIsentas() {
		return atividadeIsentas;
	}

	public void setAtividadeIsentas(AtividadeIsentas atividadeIsentas) {
		this.atividadeIsentas = atividadeIsentas;
	}

	public boolean isPesquisa() {
		return isPesquisa;
	}
	
	public void setPesquisa(boolean isPesquisa) {
		this.isPesquisa = isPesquisa;
	}
	
	public boolean getIsPesquisa() {
		return isPesquisa;
	}
	
	private BaseLazyDataModel<DeclaracaoAtividadeIsentas> getBaseLazyList() {
		BaseLazyDataModel<DeclaracaoAtividadeIsentas> baselLazyDataModel = new BaseLazyDataModel<DeclaracaoAtividadeIsentas>(){
			private static final long serialVersionUID = 1L;
				
			@Override
			public List<DeclaracaoAtividadeIsentas> load(int startingAt, int maxPerPage, String sortField, SortOrder sortOrder, Map<String, String> filters) {
				
				if (security.getProfile().equals(TipoPessoa.TECNICO)) {
					datasource = declaracaoAtividadeIsentaBO.findAll(DeclaracaoAtividadeIsentas.class, startingAt, maxPerPage, sortOrder.toString(), sortField);
					declaracoes = datasource;
					if (getRowCount() == 0) {
						setRowCount(declaracaoAtividadeIsentaBO.getRowCount(DeclaracaoAtividadeIsentas.class).intValue());
					}
				} else {
					datasource = declaracaoAtividadeIsentaBO.findAllByPessoa(security.getLoggedIn(), startingAt, maxPerPage, sortField, sortOrder.toString());
					declaracoes = datasource;
					if (getRowCount() == 0) {
						setRowCount(declaracaoAtividadeIsentaBO.countFindAllByPessoa(security.getLoggedIn()));
					}
				}
				setPageSize(maxPerPage);

				return datasource;
			}
			
			@Override
			public int getRowCount() {
				if (security.getProfile().equals(TipoPessoa.TECNICO)) {
					return declaracaoAtividadeIsentaBO.getRowCount(DeclaracaoAtividadeIsentas.class).intValue();
				}else{
					return declaracaoAtividadeIsentaBO.countFindAllByPessoa(security.getLoggedIn());
				}
			}
				
		};
		return baselLazyDataModel;
	}
	
	@Override
	public void loadLazyList() {
		lazyList = getBaseLazyList();
	}

	public String getNumeroDocumentoPessoa() {
		return numeroDocumentoPessoa;
	}

	public void setNumeroDocumentoPessoa(String numeroDocumentoPessoa) {
		this.numeroDocumentoPessoa = numeroDocumentoPessoa;
	}

	public StatusDeclaracaoAtividadeIsenta getStatusDeclaracao() {
		return statusDeclaracao;
	}

	public void setStatusDeclaracao(StatusDeclaracaoAtividadeIsenta statusDeclaracao) {
		this.statusDeclaracao = statusDeclaracao;
	}

	public String getNumeroDeclaracao() {
		return numeroDeclaracao;
	}

	public void setNumeroDeclaracao(String numeroDeclaracao) {
		this.numeroDeclaracao = numeroDeclaracao;
	}

	public String getTipoDeIdentificacaoPessoa() {
		return tipoDeIdentificacaoPessoa;
	}

	public void setTipoDeIdentificacaoPessoa(String tipoDeIdentificacaoPessoa) {
		this.tipoDeIdentificacaoPessoa = tipoDeIdentificacaoPessoa;
	}

	public AtividadeIsentas getAtividadeIsentaLocalizar() {
		return atividadeIsentaLocalizar;
	}
	

	public void setAtividadeIsentaLocalizar(
			AtividadeIsentas atividadeIsentaLocalizar) {
		this.atividadeIsentaLocalizar = atividadeIsentaLocalizar;
	}

	public String getArquivo() {
		return arquivo;
	}

	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
	}
	@Override
	public String cancel() {
		return viewDefaultRedirect(false);
	}
	
	@Override
	public void endConversation() {
		super.endConversation();
	}
	
}
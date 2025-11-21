
package br.gov.ms.imasul.siriema.mb;

import br.gov.ms.imasul.siriema.annotation.PessoaLoggedIn;
import br.gov.ms.imasul.siriema.bo.NotificacaoBO;
import br.gov.ms.imasul.siriema.domain.StatusNotificacao;
import br.gov.ms.imasul.siriema.domain.TipoNotificacaoProcesso;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import br.gov.ms.sgi.crud.view.util.ReportUtil;
import net.sf.jasperreports.engine.JasperPrint;

import javax.ejb.EJB;
import javax.ejb.EJBException;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;
import javax.transaction.RollbackException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Date;
import java.util.EnumSet;
import java.util.List;

/**
 * 
 */
@Named
@ConversationScoped
public class NotificacaoMB extends BaseMB<Notificacao> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject NotificacaoBO notificacaoBO;
	
	@EJB
	private IBaseBO<PessoaProcesso> pessoaProcessoBO;
	
	@Inject @PessoaLoggedIn IPessoa pessoa;

	@Inject SecurityMB security;
	
	private Integer id;
	private Processo processoSelecionado;
	
	
	public NotificacaoMB(){
	}
	
	@Override
	public void preRenderView() {
		security.check("#1108", false, "VIEWCOMENTARIO");
		beginConversation();
		super.preRenderView();
	}
	
	@Override
	public List<Notificacao> getList() {
		try {
			loadList();
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return list;
	}
	
	@Override
	public void loadList() {
		list = notificacaoBO.findAllByProcessoAndStatusNotificacao(processoSelecionado,
				EnumSet.of(StatusNotificacao.CRIADO, StatusNotificacao.CONCLUIDO));
	}
	
	@Override
	public String viewNew() {
		beginConversation();
		String retorno = super.viewNew();
		model.setProcesso(processoSelecionado);
		return retorno;
	}
	
	@Override
	public String cancel() {
		return viewDefaultRedirect(false);
	}
	
	@Override
	public String save() { 
		if ((model.getProcesso() != null) && (model.getProcesso().getNumero().contains("PRE"))) {
			facesUtil.addErrorMessage(null, "Apenas processos já formados podem receber despachos.");
		}
		
		if (!security.getLoggedIn().isTecnico()) {
			facesUtil.addErrorMessage(null, "Apenas um técnico pode cadastrar um despacho.");
		}
		
		model.setPessoa((Pessoa) pessoa);
		model.setData(new Date());
		model.setStatusNotificacao(StatusNotificacao.CRIADO);
		model.setTipoNotificacao(TipoNotificacaoProcesso.DESPACHO);
		model.setHost(FacesUtil.getRemoteAddr());
		
		try {
			handleUpload();
			bo.save(model);
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		return viewDefaultRedirect(false);
	}
	
	@Override
	public String delete() {
		try {
			validaExclusaoDespacho();
			model.setStatusNotificacao(StatusNotificacao.EXCLUIDO);
			bo.save(model);
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return viewDefault();
		} catch (EJBException e) {
			RollbackException re = (RollbackException) e.getCause();
			if (re !=null) {
				this.facesUtil.addErrorMessage(null, "Este registro não pode ser excluído, pois pode estar associado a outro cadastro.");
			} else {
				this.facesUtil.addErrorMessage(null,e.getMessage());
			}
			return "default";
		}

		//Definindo o model como null para que o crudBar desabilite o botão de excluir.
		model = null;

		FacesUtil.getFlash().setKeepMessages(true);
		this.facesUtil.addInfoMessage(null, "Item excluído com sucesso.");
		return viewDefault(false);
	}

	private void validaExclusaoDespacho() {
		if(!model.getPessoa().equals((PessoaFisica)pessoa)){
			throw new SGIWarnException("Você não pode excluir um Despacho elaborado por outro técnico. " +
					"Apenas Revisores podem fazê-lo.");
		}
		if(!StatusNotificacao.CRIADO.equals(model.getStatusNotificacao())) {
			throw new SGIWarnException("Não é possível excluir um Despacho " +
					"de um processo que já foi encaminhado. Se necessário, crie um novo Despacho.");
		}
	}
	
	@Override
	public String viewDetail() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return viewDefault(false);
		} else {
			beginConversation();
			return "detail?faces-redirect=true";
		}
	}

	@Override
	public String viewEdit() {
		if(!StatusNotificacao.CRIADO.equals(model.getStatusNotificacao())) {
			facesUtil.addWarningMessage(null, "Não é possível editar um Despacho " +
					"de um processo que já foi encaminhado. Se necessário, crie um novo Despacho.");
			return null;
		}
		beginConversation();
		return super.viewEdit();
	}
	
	public void imprimirDespacho() {
		ReportUtil reportUtil = new ReportUtil();
		Connection conn = reportUtil.getConnection(); 
		try {
			JasperPrint print = notificacaoBO.imprimirDespacho(reportUtil.getCaminhoArquivo(), 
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

	public Boolean isOwner(){
		if(processoSelecionado.getCaminho().getTecnico() != null){
			if(!processoSelecionado.getCaminho().getTecnico().equals((PessoaFisica)pessoa)){
				return false;
			}else{
				return true;
			}
		}
		return false;
	}
	
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
		if(id != null){
			notificacaoBO.evictCache(id);
			PessoaProcesso pessoaProcesso = pessoaProcessoBO.findById(PessoaProcesso.class, id);
			processoSelecionado = pessoaProcesso.getProcesso();
		}
	}

	public Processo getProcessoSelecionado() {
		return processoSelecionado;
	}

	public void setProcessoSelecionado(Processo processoSelecionado) {
		this.processoSelecionado = processoSelecionado;
	}	
}
				
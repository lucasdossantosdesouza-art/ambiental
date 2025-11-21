
package br.gov.ms.imasul.siriema.mb;

import br.gov.ms.imasul.siriema.bo.IModalidadeBO;
import br.gov.ms.imasul.siriema.domain.PeriodoModalidadePesca;
import br.gov.ms.imasul.siriema.entity.Modalidade;
import br.gov.ms.imasul.siriema.entity.ModalidadePeriodo;
import br.gov.ms.imasul.siriema.view.SecurityMB;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 
 */
@Named
@ConversationScoped
public class ModalidadeMB extends BaseMB<Modalidade> {

	private static final long serialVersionUID = 1L;
	
	private ModalidadePeriodo modalidadePeriodo = new ModalidadePeriodo();
	
	private List<ModalidadePeriodo> listModalidadePeriodo = new ArrayList<ModalidadePeriodo>();
	
	@EJB
	private IModalidadeBO modalidadeBO;

	@Inject
	private SecurityMB security;

	/**
	 * @return the modalidadePeriodo
	 */
	public ModalidadePeriodo getModalidadePeriodo() {
		return modalidadePeriodo;
	}

	/**
	 * @param modalidadePeriodo the modalidadePeriodo to set
	 */
	public void setModalidadePeriodo(ModalidadePeriodo modalidadePeriodo) {
		this.modalidadePeriodo = modalidadePeriodo;
	}

	/**
	 * @return the listModalidadePeriodo
	 */
	public List<ModalidadePeriodo> getListModalidadePeriodo() {
		return listModalidadePeriodo;
	}

	/**
	 * @param listModalidadePeriodo the listModalidadePeriodo to set
	 */
	public void setListModalidadePeriodo(
			List<ModalidadePeriodo> listModalidadePeriodo) {
		this.listModalidadePeriodo = listModalidadePeriodo;
	}
	
	public void addRowModalidadePerido(){
		validacaoUtil.assertRequired(modalidadePeriodo.getQuantidadeUFERMS(), "Quantidade UFERMS - Preenchimento Obrigatório");
		validacaoUtil.assertRequired(modalidadePeriodo.getPeriodoModalidadePesca(), "Período - Preenchimento Obrigatório");
		
		if (modalidadePeriodo.getQuantidadeUFERMS() != null && modalidadePeriodo.getQuantidadeUFERMS().doubleValue() <= 0) {
			this.facesUtil.addErrorMessage(null, "Informe um valor valido para Quantidade de UFERMS.");
		}
		
		if (!validacaoUtil.isValid()) return;
		try {
			if (modalidadeBO.validateModalidadePeriodo(listModalidadePeriodo, modalidadePeriodo) == null) {
				listModalidadePeriodo.add(modalidadePeriodo);
				modalidadePeriodo = new ModalidadePeriodo();
			} else {
				this.facesUtil.addWarningMessage(null, "Não é permitido a inclusão de um mesmo período para está modalidade!");
			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
		}
	}
	
	public String deleteRowModalidadePeriodo(ModalidadePeriodo modalidadePeriodo) {
		try {
//			modalidadeBO.validateDeleteModalidadePeriodo(modalidadePeriodo);
			modalidadeBO.deleteModalidadePeriodo(modalidadePeriodo);
			listModalidadePeriodo.remove(modalidadePeriodo);
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		
		return null;
	}
	
	@Override
	public String viewEdit() {
        if (verificaModalidadeTodas()) return null;
        String returnViewEdit = super.viewEdit();
		try {
			listModalidadePeriodo = modalidadeBO.getModalidadePeriodos(model);
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
		}
		return returnViewEdit;
	}

    private boolean verificaModalidadeTodas() {
        if ((model != null) && ("TODAS").equals(model.getNome().toUpperCase())) {
            this.facesUtil.addWarningMessage(null,
                    "Não é possível Editar a modalidade 'TODAS'. Contate o suporte técnico.");
            return true;
        }
        return false;
    }

    @Override
	public String viewDetail() {
		String returnViewDetail = super.viewDetail();
		try {
			listModalidadePeriodo = modalidadeBO.getModalidadePeriodos(model);
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return super.viewDefault();
		}
		return returnViewDetail;
	}	
	
	public String testLanguage() {
		return "defaultlanguage";
	}
	
	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.view.bean.BaseMB#save()
	 */
	@Override
	public String save(Boolean endConversation) {
		try {
			modalidadeBO.save(model, getListModalidadePeriodo(), security.getLoggedIn());
			if (!getConversation().isTransient()) {
				getConversation().end();
			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}		
		return viewDefaultRedirect();
	}
	
	@Override
	public String viewNew() {
		super.beginConversation();
		return super.viewNew();
	}

	public boolean mostrarBotaoExcluirPeriodo(ModalidadePeriodo modalidadePeriodo) {
		return !PeriodoModalidadePesca.INDETERMINADO.equals(modalidadePeriodo.periodoModalidadePesca);
	}

	public void atualizarQuantidadeUFERMS(ModalidadePeriodo modalidadePeriodo) {
	    if (modalidadePeriodo != null && modalidadePeriodo.getQuantidadeUFERMS() != null
				&& (modalidadePeriodo.getQuantidadeUFERMS() >= 0)) {
			updateModalidade(modalidadePeriodo);
			this.facesUtil.addInfoMessage(null,"Quantidade de UFERMS atualizado com sucesso.");
			return;
        }
		this.facesUtil.addErrorMessage(null,"Informe um valor válido para Quantidade de UFERMS.");
	}

	public void ativaOuInativaModalidadePeriodo(ModalidadePeriodo modalidadePeriodo) {
		if (modalidadePeriodo != null && modalidadePeriodo.getAtivo() != null
				&& model.getModalidadePeriodos().contains(modalidadePeriodo)) {
			updateModalidade(modalidadePeriodo);
			this.facesUtil.addInfoMessage(null,"Período de modalidade atualizado com sucesso.");
		}
	}

	private void updateModalidade(ModalidadePeriodo modalidadePeriodo) {
		for (ModalidadePeriodo periodo : this.model.getModalidadePeriodos()) {
			if (modalidadePeriodo.equals(periodo)) {
				model.setDataAtualizacao(new Date());
				model.setResponsavelAtualizacao(this.security.getLoggedIn());
				if(!periodo.getAtivo().equals(modalidadePeriodo.getAtivo())) {
					periodo.setAtivo(modalidadePeriodo.getAtivo());
				}
				if (!periodo.getQuantidadeUFERMS().equals(modalidadePeriodo.getQuantidadeUFERMS())) {
					periodo.setQuantidadeUFERMS(modalidadePeriodo.getQuantidadeUFERMS());
				}
			}
		}
		modalidadeBO.updateModalidade(model);
	}
}
				
package br.gov.ms.sgi.crud.view.mb;

import java.lang.reflect.ParameterizedType;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.ejb.EJBException;
import javax.enterprise.context.Conversation;
import javax.inject.Inject;
import javax.inject.Named;
import javax.transaction.RollbackException;

import org.apache.log4j.Logger;

import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.entity.IBaseEntity;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.model.BaseLazyDataModel;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModel;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import br.gov.ms.sgi.crud.view.util.ValidacaoUtil;

@Named
public class BaseMB<E extends IBaseEntity> implements IBaseMB<E> {

	private static final long serialVersionUID = 1L;
	private static final String MULTIPART_FORMDATA = "MULTIPART/FORM-DATA";
	private static final long CONVERSATION_TIMEOUT = 600000;
	protected static final Logger log = Logger.getLogger(BaseMB.class);

	@EJB
	protected IBaseBO<E> bo;

	@Inject
	protected FacesUtil facesUtil;

	@Inject
	private Conversation conversation;

	@Inject
	private UploadMB upload;
	
	@Inject
	private PreferenciaMB preferencias;

	@Inject
	protected ValidacaoUtil validacaoUtil;

	protected E model;

	protected List<E> list;

	protected BaseLazyDataModel<E> lazyList;

	protected String orderListBy = "id";

	protected Map<String, Object> filters = new HashMap<String, Object>();

	private boolean editable;
	
	@PostConstruct
	private void init() {
		if (preferencias.getBean().equals(this.getClass().getSimpleName())) {
			for (Entry<String, Object> pFilter : preferencias.getFilters().entrySet()) {
				filters.put(pFilter.getKey(), pFilter.getValue());
			}
		}
	}

	@SuppressWarnings("unchecked")
	public E getModelInstance() {
		Object superClass = getClass().getGenericSuperclass();
		if (!(getClass().getGenericSuperclass() instanceof ParameterizedType)) {
			superClass = getClass().getSuperclass().getGenericSuperclass();
		}

		if (superClass instanceof ParameterizedType) {
			Class<E> clazz = (Class<E>) ((ParameterizedType) superClass).getActualTypeArguments()[0];
			try {
				return clazz.newInstance();
			} catch (InstantiationException e) {
				e.printStackTrace();
			} catch (IllegalAccessException e) {
				e.printStackTrace();
			}
		}
		return null;
	}

	public E getModel() {
		if (this.model == null) {
			this.model = getModelInstance();
		}
		return model;
	}

	public void setModel(E model) {
		this.model = model;
	}

	public List<E> listOrderedBy(String order) {
		orderListBy = order;
		return getList();
	}

	public List<E> getList() {
		try {
			if (list == null) {
				loadList();
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return list;
	}

	public void setList(List<E> list) {
		this.list = list;
	}

	/**
	 * @return the lazyList
	 */
	public BaseLazyDataModel<E> getLazyList() {
		beginConversation();
		if (lazyList == null) {
			try {
				if (filters.isEmpty()) {
					loadLazyList();
				} else {
					lazySearchList();
				}
			} catch (Exception e) {
				facesUtil.addErrorMessage(null, "Ocorreu um erro ao recuperar a lista de registros.");
			}
		}
		return lazyList;
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void loadLazyList() throws Exception {
		lazyList = new BaseLazyDataModel(getModelInstance().getClass(), bo);
	}

	/**
	 * @param lazyList the lazyList to set
	 */
	public void setLazyList(BaseLazyDataModel<E> lazyList) {
		this.lazyList = lazyList;
	}

	/**
	 * @return the orderListBy
	 */
	public String getOrderListBy() {
		return orderListBy;
	}

	/**
	 * @param orderListBy
	 *            the orderListBy to set
	 */
	public void setOrderListBy(String orderListBy) {
		this.orderListBy = orderListBy;
	}

	@Override
	public String viewNew() {
		this.model = getModelInstance();
		return "new?faces-redirect=true";
	}

	@Override
	public void beginConversation() {
		beginConversation(CONVERSATION_TIMEOUT);
	}

	@Override
	public void beginConversation(long timeout) {
		if (this.conversation.isTransient()) {
			conversation.begin();
			conversation.setTimeout(timeout);
		}
	}

	@Override
	public void endConversation() {
		if (!this.conversation.isTransient()) {
			conversation.end();
		}
	}

	@Override
	public String viewEdit() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		} else {
			beginConversation();
			return "edit?faces-redirect=true";
		}
	}

	@Override
	public String viewDetail() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		} else {
			beginConversation();
			return "detail?faces-redirect=true";
		}
	}

	@Override
	public String viewDelete() {

		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		} else {
			beginConversation();
			return "delete?faces-redirect=true";
		}
	}

	@Override
	public String viewDefault() {
			return viewDefault(true);
	}

	public String viewDefault(Boolean endConversation) {
		try {
			if (endConversation) {
				endConversation();
			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
		}
		return "default";
	}

	public String viewDefaultRedirect() {
		return viewDefault() + "?faces-redirect=true";
	}

	public String viewDefaultRedirect(Boolean endConversation) {
		return viewDefault(endConversation) + "?faces-redirect=true";
	}

	@Override
	public String save() {
		return save(true);
	}

	public String save(Boolean endConversation) {
		try {
			handleUpload();
			bo.save(model);
			if (!this.conversation.isTransient() && endConversation) {
				this.conversation.end();
			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		return viewDefaultRedirect();
	}

	@Override
	public String delete() {
		try {
			bo.delete(model);
		} catch (SGIException e) {
			this.facesUtil.addErrorMessage(null, e.getMessage());
			return viewDefault();
		} catch (EJBException e) {
			RollbackException re = (RollbackException) e.getCause();
			if (re != null) {
				this.facesUtil.addErrorMessage(null, "Não foi possível excluir o registro selecionado. A associação com algum outro cadastro pode estar impedindo a realização desta ação.");
			} else {
				this.facesUtil.addErrorMessage(null, e.getMessage());
			}
			return viewDefault();
		}

		//Definindo o model como null para que o crudBar desabilite o botão de excluir.
		model = null;

		FacesUtil.getFlash().setKeepMessages(true);
		this.facesUtil.addInfoMessage(null, "Item excluído com sucesso.");
		return viewDefaultRedirect();
	}

	@Override
	public String cancel() {
		return viewDefaultRedirect();
	}

	protected void handleUpload() {
		handleUpload(this.model);
	}

	protected void handleUpload(Object model) {
		if (FacesUtil.getHttpServletRequest().getContentType().toUpperCase().startsWith(MULTIPART_FORMDATA)) {
			try {
				upload.doUpload(this, model);
			} catch (SGIException e) {
				this.facesUtil.addMessage(e);
			}
		}
	}

	/**
	 * @return the conversation
	 */
	public Conversation getConversation() {
		return conversation;
	}

	/**
	 * @param conversation
	 *            the conversation to set
	 */
	public void setConversation(Conversation conversation) {
		this.conversation = conversation;
	}

	/**
	 * @return the bo
	 */
	public IBaseBO<E> getBo() {
		return bo;
	}

	/**
	 * @param bo
	 *            the bo to set
	 */
	public void setBo(IBaseBO<E> bo) {
		this.bo = bo;
	}

	public UploadMB getUpload() {
		return upload;
	}

	public void setUpload(UploadMB upload) {
		this.upload = upload;
	}

	public void preRenderView() {
		if (!FacesUtil.isPostback()) {
			// Parâmetros de inicialização da view
		}
	}

	public Map<String, Object> getFilters() {
		return filters;
	}

	public void setFilters(Map<String, Object> filters) {
		this.filters = filters;
	}

	public String refreshDefault() {
		endConversation();
		return "default?faces-redirect=true";
	}

	@SuppressWarnings("unchecked")
	public void loadList() {
		list = bo.findAll((Class<E>) getModelInstance().getClass(), orderListBy);
	}

	public String viewFilter() {
		beginConversation();
		return "localizar?faces-redirect=true";
	}

	public String search() {
		if (!filters.isEmpty()) {
			beginConversation();
			try {
				searchList();
				preferencias.setFilters(this.getClass().getSimpleName(), filters);
				preferencias.setFirst(0);
			} catch (Exception e) {
				this.facesUtil.addErrorMessage(null, e.getMessage());
				return null;
			}
			return viewDefaultRedirect(false);
		}
		return viewDefault();
	}
	
	@SuppressWarnings("unchecked")
	public void searchList() throws Exception {
		if (!filters.isEmpty()) {
			list = bo.findFiltered((Class<E>) getModelInstance().getClass(), filters, orderListBy);
		}
	}
	
	public String lazySearch() {
		if (!filters.isEmpty()) {
			beginConversation();
			try {
				lazySearchList();
				preferencias.setFilters(this.getClass().getSimpleName(), filters);
				preferencias.setFirst(0);
			} catch (Exception e) {
				this.facesUtil.addErrorMessage(null, e.getMessage());
				return null;
			}
			return viewDefaultRedirect(false);
		}
		return viewDefault();
	}
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void lazySearchList() throws Exception {
		if (!filters.isEmpty()) {
			lazyList = new FilteredLazyDataModel(getModelInstance().getClass(), bo, filters);
		}
	}
	
	public void clearFilters() {
		filters.clear();
		list = null;
		lazyList = null;
		preferencias.setFilters(this.getClass().getSimpleName(), new HashMap<String, Object>());
		preferencias.setFirst(0);
	}

	public String viewDefaultRedirectMessage(String message) {
		return facesUtil.redirectToPageWithMessage("default?faces-redirect=true", message, SGIException.Level.INFO);
	}

	public boolean getEditable() {
		return editable;
	}

	public void setEditable(boolean editable) {
		this.editable = editable;
	}
}

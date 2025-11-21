package br.gov.ms.sgi.crud.view.mb;

import br.gov.ms.imasul.siriema.annotation.EnableClientResponseInterceptor;
import br.gov.ms.imasul.siriema.bo.BaseConsumer;
import br.gov.ms.imasul.siriema.util.ConsumerUtil;
import br.gov.ms.sgi.crud.entity.IBase;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.model.FilteredLazyDataModelMicroServices;
import br.gov.ms.sgi.crud.view.model.LazyDataModelServices;
import br.gov.ms.sgi.crud.view.model.LazyDataModelServicesIgnoreUser;
import br.gov.ms.sgi.crud.view.util.FacesUtil;
import br.gov.ms.sgi.crud.view.util.ValidacaoUtil;
import org.apache.commons.lang.ArrayUtils;
import org.apache.log4j.Logger;

import javax.annotation.PostConstruct;
import javax.enterprise.context.Conversation;
import javax.inject.Inject;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public abstract class BaseCDIMB<E extends IBase> implements IBaseCDIMB<E> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final String MULTIPART_FORMDATA = "MULTIPART/FORM-DATA";
	private static final long CONVERSATION_TIMEOUT = 600000;
	protected static final Logger log = Logger.getLogger(BaseCDIMB.class);


	protected BaseConsumer<E> bo;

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

	private ConsumerUtil<E> consumerUtil;

	protected E model;

	protected Class<E> clazz;

	protected LazyDataModelServices<E> lazyList;

	protected LazyDataModelServicesIgnoreUser<E> lazyListIgnoreUser;

	protected String orderListBy = "id";

	protected Map<String, Object> filters = new HashMap<String, Object>();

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
		if (getClass().getGenericSuperclass() instanceof ParameterizedType) {
			Class<E> clazz = (Class<E>) ((ParameterizedType) getClass().getGenericSuperclass())
					.getActualTypeArguments()[0];
			try {
				return clazz.newInstance();
			} catch (InstantiationException e) {
				e.printStackTrace();
			} catch (IllegalAccessException e) {
				e.printStackTrace();
			}
		}else {
			try {
				Constructor<E> constructor = (Constructor<E>) getClass().getConstructors()[0];

				Class<?>[] parameters = getClass().getDeclaredClasses();
				if(ArrayUtils.isNotEmpty(parameters)){
					parameters[0].getGenericInterfaces();
					for (Class p : parameters) {

//                    Type o = p.get;
//                    for (Type s :) {
//
//                    }
					}

					E e = constructor.newInstance() ;
					return e;
				}
			} catch (InstantiationException | IllegalAccessException | InvocationTargetException e) {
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

	public boolean isPersistent() {
		return (model.getId() != null);
	}

	public void setModel(E model) {
		this.model = model;
	}

	/**
	 * @param lazyList
	 *            the lazyList to set
	 */
	public void setLazyList(LazyDataModelServices<E> lazyList) {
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
	public String viewEdit() throws Exception {
		if (model == null) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		} else {
			beginConversation();
			return "edit?faces-redirect=true";
		}
	}

	@Override
	public String viewDetail() {
		if (model == null) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		} else {
			beginConversation();
			return "detail?faces-redirect=true";
		}
	}

	@Override
	public String viewDelete() {

		if (model == null) {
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
		return facesUtil.redirectToPage(viewDefault());
	}

    public String viewDefaultRedirect(Boolean endConversation) {
        return viewDefault(endConversation) + "?faces-redirect=true";
    }

	@Override
	public String save() {
		return save(true);
	}

	@EnableClientResponseInterceptor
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
	@EnableClientResponseInterceptor
	public String delete() {
		try {
			bo.delete(model.getId());
		} catch (Exception e) {
			String defaultMessage = "Não foi possivel excluir o item selecionado";
			String message = e.getMessage() == null ? defaultMessage : e.getMessage();
			this.facesUtil.addErrorMessage(null, message);
			return viewDefault();
		}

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
     * @param conversation the conversation to set
     */
    public void setConversation(Conversation conversation) {
        this.conversation = conversation;
    }

	/**
	 * lazyList
	 *
	 * @return the bo
	 */
	public BaseConsumer<E> getBo() {
		return bo;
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

	public void searchList() {
		lazyList = getLazyList();
	}

	public String lazySearch() {
		if (!filters.isEmpty()) {
			beginConversation();
			try {
				lazySearchListFiltered();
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

	public LazyDataModelServices<E> getLazyList() {
		beginConversation();
		if (lazyList == null) {
			try {
				if (filters.isEmpty() || filters.size() == 0) {
					loadLazyList();
				} else {
					lazySearchListFiltered();
				}
			} catch (Exception e) {
				e.printStackTrace();
				facesUtil.addErrorMessage(null, "Ocorreu um erro ao recuperar a lista de registros.");
			}
		}
		return lazyList;
	}

	public LazyDataModelServicesIgnoreUser<E> getLazyListIgnoreUser() {
		beginConversation();
		try {
			loadLazyList();
		} catch (Exception e) {
			e.printStackTrace();
			facesUtil.addErrorMessage(null, "Ocorreu um erro ao recuperar a lista de registros.");
		}
		return lazyListIgnoreUser;
	}

	@EnableClientResponseInterceptor
	public void loadLazyList() throws Exception {
		lazyList = new LazyDataModelServices<E>(bo, filters);
		if (lazyList == null) {
			throw new Exception();
		}
	}

	@EnableClientResponseInterceptor
	public void loadLazyListIgnoreUser() throws Exception {
		lazyListIgnoreUser = new LazyDataModelServicesIgnoreUser<E>(bo, filters);
		if (lazyList == null) {
			throw new Exception();
		}
	}

	@EnableClientResponseInterceptor
	public void lazySearchListFiltered() throws Exception {
		if (!filters.isEmpty()) {
			lazyList = new FilteredLazyDataModelMicroServices<E>(bo, filters);
		}
		if (lazyList == null) {
			throw new Exception();
		}
	}

	public Map<String, String> convertObjectMapForStringMap(Map<String, Object> map) {
		Map<String, String> newMap = new HashMap<String, String>();
		for (Entry<String, Object> entry : map.entrySet()) {
			if (entry.getValue() instanceof String) {
				newMap.put(entry.getKey(), (String) entry.getValue());
			}
		}
		return newMap;
	}

	public void clearFilters() {
		filters.clear();
		lazyList = null;
		preferencias.setFilters(this.getClass().getSimpleName(), new HashMap<String, Object>());
		preferencias.setFirst(0);
	}

	public ConsumerUtil<E> getConsumerUtil() {
		return consumerUtil;
	}

	public void setConsumerUtil(ConsumerUtil<E> consumerUtil) {
		this.consumerUtil = consumerUtil;
	}


	public void setBo(BaseConsumer<E> bo) {
		this.bo = bo;
	}
}

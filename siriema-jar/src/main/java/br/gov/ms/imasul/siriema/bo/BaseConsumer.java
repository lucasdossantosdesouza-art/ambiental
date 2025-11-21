package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.util.ConsumerUtil;
import br.gov.ms.sgi.crud.dao.query.QuerySorting;
import br.gov.ms.sgi.crud.view.util.Pagination;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import org.apache.http.client.ClientProtocolException;

import javax.enterprise.context.spi.CreationalContext;
import javax.enterprise.inject.spi.Bean;
import javax.enterprise.inject.spi.BeanManager;
import javax.naming.NamingException;
import javax.xml.bind.PropertyException;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static br.gov.ms.imasul.siriema.util.cdi.CDIServiceLocator.getBeanManager;

public abstract class BaseConsumer<E> {

    private String controller;

    private Map<String, Object> parameters;

    protected ConsumerUtil<E> consumerUtil;

    private String porta;

    /**
     * Contrutor que recebe o nome do controller definido no microserviço
     *
     * @param controller
     */
    public BaseConsumer(String controller) {
        this.controller = controller;
        try {
            buildConsumerUtil();
            getConsumerUtil().setClasse(getThisClass());
        } catch (Exception e) {}
        parameters = new HashMap<>();
    }

    private Object buildConsumerUtil() {
        BeanManager bm;
        try {
            bm = getBeanManager();
            Bean mb = bm.getBeans(ConsumerUtil.class).iterator().next();
            CreationalContext ctx = bm.createCreationalContext(mb);
            consumerUtil = (ConsumerUtil<E>) bm.getReference(mb, mb.getBeanClass(), ctx);
            return consumerUtil;
        } catch (NamingException e) {
            e.printStackTrace();
        }
        return null;
    }

    public E findById(Integer id) {
        try {
            return consumerUtil.getSingleResultByExecuteGetPathVariable(id, getUrlFindById(), getPorta());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Usado para pegar a lista de objetos do tipo E
     *
     * @param pagination
     * @return
     */
    public List<E> findAll(Pagination pagination) {
        try {
            return consumerUtil.getListResultByExecutePostObject(pagination, getUrlFindAll(), getPorta());
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<E>();
        }
    }

    /**
     * Usado para pegar a lista de objetos do tipo E sem paginação
     *
     * @return
     */
    public List<E> findAll() {
        try {
            return consumerUtil.getListResultByExecuteGet(getUrlFindAll(), getPorta());
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<E>();
        }
    }

    /**
     * Usado somente para o findAll
     *
     * @param startingAt
     * @param maxPerPage
     * @param filters
     * @param order
     * @param orderBy
     * @return
     * @throws ClassNotFoundException
     * @throws ClientProtocolException
     * @throws IOException
     */
    @Deprecated
    public List<E> findFiltered(Integer startingAt, Integer maxPerPage, Map<String, String> filters, String order,
                                String orderBy) {

        try {
            parameters = new HashMap<>();
            addMapParameters("paginaAtual", startingAt.toString());
            addMapParameters("tamanho", maxPerPage.toString());
            addMapParameters("ascendente", order);
            addMapParameters("campoOrder", orderBy);
            return consumerUtil.getListResultByExecutePostMapObject(parameters, getUrlFindFiltered(),getPorta());
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<E>();
        }
    }

    /**
     * Usado para o findFiltered pois o mesmo precisa de um Map<String, Object>
     * para passar para o microserviço de filtragem
     *
     * @param pagination
     * @return
     */
    public List<E> findFiltered(Pagination pagination) {
        try {
            return consumerUtil.getListResultByExecutePostObject(pagination, getUrlFindFiltered(),getPorta());
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<E>();
        }
    }


    /**
     * Usado para pegar a quantidade total de registros de E
     *
     * @return
     */
    public Integer getRowCount(Pagination pagination) {
        try {
            return consumerUtil.getIntegerResultByExecutePostObject(pagination, getUrlGetRowCount(),getPorta());
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public E save(E model) {
        try {
            return consumerUtil.getSingleResultByExecutePostJson(getJsonModel(model), getUrlSave(), getPorta());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void delete(Integer id) throws Exception {
        try {
            consumerUtil.getSingleResultByExecuteDeletePathVariable(id, getUrlDelete(),getPorta());
        } catch (PropertyException e) {
            e.printStackTrace();
            throw new PropertyException(e.getMessage(), e);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public Integer getRowCountFiltered(Pagination pagination) throws ClassNotFoundException {
        try {
            return consumerUtil.getIntegerResultByExecutePostObject(pagination, getUrlGetRowCountFiltered(),getPorta());
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public ConsumerUtil<E> getConsumerUtil() {
        return consumerUtil;
    }

    public void setConsumerUtil(ConsumerUtil<E> consumerUtil) {
        this.consumerUtil = consumerUtil;
    }

    @SuppressWarnings("unchecked")
    public Class<E> getThisClass() {
        if (getClass().getGenericSuperclass() instanceof ParameterizedType) {
            Class<E> clazz = (Class<E>) ((ParameterizedType) getClass().getGenericSuperclass())
                    .getActualTypeArguments()[0];
            return clazz;

        }
        return null;
    }

    public String generateSorting(QuerySorting sorting) {
        String sort = "";
        if (!sorting.isEmpty()) {
            sort += " Order By ";
            sort += sorting.orderBy("obj");
        }
        return sort;
    }

    public String getController() {
        return controller;
    }

    public void setController(String controller) {
        this.controller = controller;
    }

    public void addMapParameters(String key, Object value) {
        parameters.put(key, value);
    }

    public String getUrlFindAll() {
        return getUrlRoot() + controller + "/" + consumerUtil.getConsumerBundle().getString("url.findAll");
    }

    public String getUrlFindFiltered() {
        return getUrlRoot() + controller + "/" + consumerUtil.getConsumerBundle().getString("url.findFiltered");
    }

    public String getUrlFindById() {
        return getUrlRoot() + controller + "/" + consumerUtil.getConsumerBundle().getString("url.findById");
    }

    public String getUrlSave() {
        return getUrlRoot() + controller + "/" + consumerUtil.getConsumerBundle().getString("url.save");
    }

    public String getUrlDelete() {
        return getUrlRoot() + controller + "/" + consumerUtil.getConsumerBundle().getString("url.delete");
    }

    public String getJsonModel(E model) throws JsonParseException, JsonMappingException, IOException {
        return consumerUtil.serializeEntity(model);
    }

    private String getUrlGetRowCount() {
        return getUrlRoot() + controller + "/" + consumerUtil.getConsumerBundle().getString("url.getRowCount");
    }

    private String getUrlGetRowCountFiltered() {
        return getUrlRoot() + controller + "/" + consumerUtil.getConsumerBundle().getString("url.getRowCountFiltered");
    }

    protected String getUrlRoot() {
        return "api/";
    }

    public String getPorta() {
        return porta;
    }

    public void setPorta(String porta) {
        this.porta = porta;
    }
}

package br.gov.ms.imasul.siriema.util;

import br.gov.ms.imasul.siriema.annotation.ConsumerObjMapper;
import br.gov.ms.imasul.siriema.annotation.ConsumerResourceBundle;
import br.gov.ms.imasul.siriema.annotation.ConsumerRestInject;
import br.gov.ms.imasul.siriema.http.util.ClientExecutor;
import br.gov.ms.imasul.siriema.produces.ClientRestInject;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import org.apache.cxf.jaxrs.client.WebClient;
import org.apache.http.client.ClientProtocolException;

import javax.annotation.PostConstruct;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;

@Named
public class ConsumerUtil<E> implements Serializable {

    @Inject
    @ConsumerResourceBundle
    private ResourceBundle consumerBundle;

    @Inject
    @ConsumerObjMapper
    private ObjectMapper objMapper;

    @Inject @ConsumerRestInject
    private ClientRestInject clientRestInject;

    @Inject
    private HttpUtil httpUtil;

    private ClientExecutor clientExecutor;

    private Class<E> classe;

    public ConsumerUtil() {
        try {
            this.classe = getThisClass();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Class<E> getThisClass() {
        if (getClass().getGenericSuperclass() instanceof ParameterizedType) {
            Class<E> clazz = (Class<E>) ((ParameterizedType) getClass().getGenericSuperclass())
                    .getActualTypeArguments()[0];
            return clazz;

        }
        return null;
    }

    @Deprecated
    public ConsumerUtil(Class<E> classe) {
        httpUtil = new HttpUtil();
        this.classe = classe;
        clientExecutor = new ClientExecutor(clientRestInject.getClient());
        objMapper = new ObjectMapper();
        objMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    }

    @PostConstruct
    public void init() {
        clientExecutor = new ClientExecutor(clientRestInject.getClient());
    }

    public String postJson(Map<String, String> parameters, String url, String porta) throws ClientProtocolException, IOException {
        return httpUtil.executeHttpPost(createLink(url, porta), parameters);
    }

    public String postJsonByMapObject(Map<String, Object> parameters, String url, String porta)
            throws ClientProtocolException, IOException {
        return httpUtil.executeHttpPost(createLink(url, porta), serializeMap(parameters));
    }

    public E deserializeJson(String json) throws JsonParseException, JsonMappingException, IOException {
        objMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        return (E) objMapper.readValue(json, classe);
    }

    public Boolean deserializeJsonForBoolean(String json) throws JsonParseException, JsonMappingException, IOException {
        objMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        return objMapper.readValue(json, Boolean.class);
    }

    public List<E> deserializeJsonList(String json) throws JsonParseException, JsonMappingException, IOException {
        CollectionType typeReference = TypeFactory.defaultInstance().constructCollectionType(List.class, classe);
        return objMapper.readValue(json, typeReference);
    }

    public Integer deserializeJsonForInteger(String json) throws JsonParseException, JsonMappingException, IOException {
        return objMapper.readValue(json, Integer.class);
    }

    public String deserializeJsonForString(String json) throws JsonParseException, JsonMappingException, IOException {
        return json;
    }

    public String serializeListObjects(List<E> objects) throws JsonParseException, JsonMappingException, IOException {
        return objMapper.writeValueAsString(objects);
    }

    public String serializeEntity(E object) throws JsonParseException, JsonMappingException, IOException {
        return objMapper.writeValueAsString(object);
    }

    public String serializeObject(Object object) throws JsonParseException, JsonMappingException, IOException {
        return objMapper.writeValueAsString(object);
    }

    public String serializeMap(Map<String, Object> object)
            throws JsonParseException, JsonMappingException, IOException {
        return objMapper.writeValueAsString(object);
    }

    public Integer getIntegerResultByExecutePost(String url, String porta) throws Exception {
        return deserializeJsonForInteger(
                clientExecutor.post.executePostByJsonParam(createLink(url, porta), ""));
    }

    public Integer getIntegerResultByExecutePost(Map<String, Object> parameters, String url, String porta) throws Exception {
        return deserializeJsonForInteger(
                clientExecutor.post.executePostByJsonParam(createLink(url, porta), serializeMap(parameters)));
    }

    public Integer getIntegerResultByExecutePostObject(Object parameter, String url, String porta)
            throws Exception {
        return deserializeJsonForInteger(
                clientExecutor.post.executePostByJsonParam(createLink(url, porta), serializeObject(parameter)));
    }

   /* public E getSingleResultByExecutePost(Map<String, String> parameters, String url, String porta)
            throws ClientProtocolException, IOException {
        return deserializeJson(postJson(parameters, createLink(url, porta)));
    }*/

    public E getSingleResultByExecutePostMapObject(Map<String, Object> parameters, String url, String porta)
            throws Exception {
        return deserializeJson(clientExecutor.post.executePostByUrlParam(createLink(url, porta), parameters));
    }

    public E getSingleResultByExecutePostJson(String json, String url, String porta)
            throws Exception {
        return deserializeJson(clientExecutor.post.executePostByJsonParam(createLink(url, porta), json));
    }

    public void getNoResultByExecutePostJson(String json, String url, String porta)
            throws Exception {
        clientExecutor.post.executePostByJsonParam(createLink(url, porta), json);
    }

    public Boolean getBooleanResultByExecutePostJson(String json, String url, String porta)
            throws Exception {
        return deserializeJsonForBoolean(clientExecutor.post.executePostByJsonParam(createLink(url, porta), json));
    }

    /*public List<E> getListResultByExecutePost(Map<String, String> parameters, String url, String porta)
            throws ClientProtocolException, IOException {
        return deserializeJsonList(postJson(parameters, createLink(url, porta)));
    }
*/
    public List<E> getListResultByExecutePostMapObject(Map<String, Object> parameters, String url, String porta)
            throws Exception {
        return deserializeJsonList(
                clientExecutor.post.executePostByJsonParam(createLink(url, porta), serializeMap(parameters)));
    }

    public List<E> getListResultByExecutePostObject(Object parameter, String url, String porta)
            throws Exception {

        String jsonResponse = clientExecutor.post.executePostByJsonParam(createLink(url, porta), serializeObject(parameter));

        return deserializeJsonList(jsonResponse);
    }

    public String getStringResultByExecutePostObject(Object parameter, String url, String porta)
            throws Exception {

        String jsonResponse = clientExecutor.post.executePostByJsonParam(createLink(url, porta), serializeObject(parameter));

        return deserializeJsonForString(jsonResponse);
    }

    public List<E> getListResultByExecuteGetPathVariable(Object param, String url, String porta) throws Exception {
        String uri = createLink(url, porta) + "/" + param;
        return deserializeJsonList(clientExecutor.get.executeGet(uri));
    }

    public E getSingleResultByExecuteGetPathVariable(Object param, String url, String porta) throws Exception {
        String uri = createLink(url, porta) + "/" + param;
        return deserializeJson(clientExecutor.get.executeGet(uri));
    }

    public List<E> getListResultByExecuteGet(String url, String porta) throws Exception {
        String uri = createLink(url, porta) + "/";
        return deserializeJsonList(clientExecutor.get.executeGet(uri));
    }

    public E getSingleResultByExecutePutPathVariable(Object param, String url, String porta) throws Exception {

//        String uri = createLink(url, porta) + "/" + param;
//        return deserializeJson(clientExecutor.put.executePut(uri));

        String uri = createLink(url, porta);
        return deserializeJson(clientExecutor.put.executePut(uri, param));
    }

    public E getSingleResultByExecuteDeletePathVariable(Object param, String url, String porta) throws Exception {

        String uri = createLink(url, porta) + "/" + param;
        return deserializeJson(clientExecutor.delete.execute(uri));
    }

    public String getStringResultByExecuteDeletePathVariable(Object param, String url, String porta) throws Exception {

        String uri = createLink(url, porta) + "/" + param;
        return deserializeJsonForString(clientExecutor.delete.execute(uri));
    }

    public String getStringResultByExecuteGet(String url, Object param, String porta) throws Exception {
        return deserializeJsonForString(
                clientExecutor.get.executeGet(createLink(url, porta) + "/" + param));
    }

    public Boolean getBooleanResultByExecuteGet(String url, Object param, String porta) throws Exception {
        return deserializeJsonForBoolean(clientExecutor.get.executeGet(createLink(url, porta) + "/" + param));
    }

    public Boolean getBooleanResultByExecutePut(String url, Object param, String porta) throws Exception {
        return deserializeJsonForBoolean(clientExecutor.put.executePut(createLink(url, porta), param));
    }

    public String createLink(String url, String porta) {
        String hostDev = consumerBundle.getString("hostMicroservicoDev");
        if (hostDev == null || hostDev.isEmpty()) {
            return consumerBundle.getString("hostMicroservico") + "/" + url.trim();
        }

        String paramsUrl[] = url.split("/");
        if (url.contains("oficio-mp")){
            return (hostDev + ":" + porta +" / "+ "oficio-mp" + " / " + paramsUrl[2] + "/" + paramsUrl[3]).trim();
        }
        return (hostDev + ":" + porta + "/" + paramsUrl[2] + "/" + paramsUrl[3]).trim();

    }


    public ResourceBundle getConsumerBundle() {
        return consumerBundle;
    }

    public void setConsumerBundle(ResourceBundle consumerBundle) {
        this.consumerBundle = consumerBundle;
    }

    public Class<E> getClasse() {
        return classe;
    }

    public void setClasse(Class<E> classe) {
        this.classe = classe;
    }

    public void populateDependencies(WebClient client, Class<E> classe) {
        this.classe = classe;
        this.clientExecutor = new ClientExecutor(client);
    }
}

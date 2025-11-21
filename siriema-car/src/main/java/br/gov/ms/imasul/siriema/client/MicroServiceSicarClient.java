package br.gov.ms.imasul.siriema.client;

import br.gov.ms.imasul.siriema.util.HttpUtil;
import br.gov.ms.imasul.siriema.util.StringUtil;
import com.google.gson.Gson;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.apache.log4j.Logger;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class MicroServiceSicarClient {
    private static Logger logger = Logger.getLogger(MicroServiceSicarClient.class);

    private final static String SERVER_PROPERTIES = "META-INF/server.properties";

    Gson gson = new Gson();

    public String retificarCar(Integer car) throws  Exception {

        HttpGet httpGet = new HttpGet(String.valueOf(StringUtil.replaceParams(HostClient.HOSTSICAR + "/retificarCarNoSicar/{0}", car.toString())));
        CloseableHttpClient client = HttpClients.createDefault();
        HttpResponse response = client.execute(httpGet);
        String jsonResult = null;

        if (HttpServletResponse.SC_OK == response.getStatusLine().getStatusCode()) {
            jsonResult = "A retificação do seu imóvel foi enviada com sucesso. Aguarde alguns minutos para que os dados sejam sincronizados e em seguida imprima novamente seu recibo.";
        }else{
            jsonResult = "Não foi possível enviar a retificação do seu imóvel. Aguarde alguns minutos e tente novamente.";
        }
        client.close();
        return jsonResult;
    }

    public String integrarCar(Integer car)throws  Exception {

        HttpGet httpGet = new HttpGet(String.valueOf(StringUtil.replaceParams(HostClient.HOSTSICAR + "/enviarCarParaSicar/{0}", car.toString())));
        CloseableHttpClient client = HttpClients.createDefault();
        HttpResponse response = client.execute(httpGet);
        String jsonResult = null;
        HttpResponse httpResponse = null;


        if (HttpServletResponse.SC_OK == response.getStatusLine().getStatusCode()) {
            jsonResult = "A integração do seu imóvel foi enviada com sucesso. Aguarde alguns minutos para que os dados sejam sincronizados e em seguida imprima novamente seu recibo.";
        }
        else if (HttpServletResponse.SC_NO_CONTENT == response.getStatusLine().getStatusCode()) {
            jsonResult = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        }
        else if (HttpServletResponse.SC_INTERNAL_SERVER_ERROR == response.getStatusLine().getStatusCode()) {
            jsonResult = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        }
        else if (HttpServletResponse.SC_GATEWAY_TIMEOUT == response.getStatusLine().getStatusCode()) {
            jsonResult = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        }
        else if (HttpServletResponse.SC_BAD_REQUEST == response.getStatusLine().getStatusCode()) {
            jsonResult = new String(EntityUtils.toByteArray(httpResponse.getEntity()));
        }
        else{
            jsonResult = "Não foi possível enviar a integração do seu imóvel. Aguarde alguns minutos e tente novamente.";
        }
        client.close();
        return jsonResult;
    }

    public String getUrlReciboSicar(String urlReciboSicar) throws Exception {
        HttpResponse httpResponse = null;
        String jsonResponse = null;
        httpResponse = new HttpUtil().executeGet(String.valueOf(urlReciboSicar));
        jsonResponse = new String(EntityUtils.toByteArray(httpResponse.getEntity()));

        return jsonResponse.toString();
    }

    public void enviaCarsCanceladosSicar() throws IOException {
        HttpGet httpGet = new HttpGet(String.valueOf(StringUtil.replaceParams(HostClient.HOSTSICAR + "/cancelarCarsSicar/")));
        CloseableHttpClient client = HttpClients.createDefault();
        client.execute(httpGet);
        client.close();
    }
}

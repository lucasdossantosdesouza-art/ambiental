package br.gov.ms.imasul.siriema.client;

import org.apache.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class HostClient {
    public static Properties prop = new Properties();
    private static Logger logger = Logger.getLogger(HostClient.class);
    private final static String SERVER_PROPERTIES = "META-INF/server.properties";
    public final static String HOSTGEO = getHostName().replaceAll("porta","9052") + (getHostName().contains("porta") ? "": "geo");
    public final static String HOSTSICAR = getHostName().replaceAll("porta","9055") + (getHostName().contains("porta") ? "sicar/" : "integracao-sicar/sicar/");
    public final static String HOST_URL_RECIBO_SICAR = getHostName().replaceAll("porta","9055") + (getHostName().contains("porta") ? "sicar/gerarUrlRecibo" : "integracao-sicar/sicar/gerarUrlRecibo");
    public final static String HOST_SGI_TOKEN = getHostSGIToken();
    public final static String HOST_SGI_CAR_SERVICE = getHostCARServiceSGI();
    public final static String CLIENT_ID_CAR_SERVICE = getHostCARServiceSGIClient();
    public final static String SECRET_CAR_SERVICE = getHostCARServiceSGISecret();
    public final static String HOST_SOLICITACAO = getHostName().replaceAll("porta","9062") + (getHostName().contains("porta") ? "/d9062/ambiental-solicitacao/v1/" : "/d9062/ambiental-solicitacao/v1/");

    public final static String HOST_SGI_TOKEN_OUTORGA_SERVICE = getHostSGIToken();
    public final static String HOST_SGI_OUTORGA_SERVICE = getHostOUTORGAServiceSGI();
    public final static String CLIENT_ID_OUTORGA_SERVICE = getHostOUTORGAServiceSGIClient();
    public final static String SECRET_OUTORGA_SERVICE = getHostOUTORGAServiceSGISecret();

    public final static String HOST_URL_EFLORESTAL = getHostName().replaceAll("porta","9010") +
            (getHostName().contains("/licencatransparencia"));

    public final static String CLIENT_ID_EFLORESTAL_SERVICE = getIdEflorestalServiceSGIClient();
    public final static String SECRET_EFLORESTAL_SERVICE = getHostEflorestalServiceSGISecret();
    public final static String HOST_SGI_EFLORESTAL_SERVICE = getHostEflorestalerviceSGI();

    public final static String CLIENT_ID_FISCALIZACAO_SERVICE = getHostFiscalizacaoServiceSGIClient();
    public final static String SECRET_FISCALIZACAO_SERVICE = getHostFiscalizacaoServiceSGISecret();
    public final static String HOST_SGI_FISCALIZACAO_SERVICE = getHostFiscalizacaoServiceSGI();
    public final static String HOST_URL_BLOCKCHAIN = getURLBlockchain();
    public final static String HOST_URL_BLUETRIX = getURLBluetrix();

    public final static Integer ESTADO_ID = getESTADO_ID();

    public final static String HOST_URL_AMBIENTAL_PESSOA_SERVICE = getURLAmbientalPessoaService();

    public static String getHostName() {

        try {
            InputStream input = HostClient.class.getClassLoader().getResourceAsStream(SERVER_PROPERTIES);

            if (input == null) {
                logger.error("Arquivo de proprieadade não encontrado: " + SERVER_PROPERTIES);
                return null;
            }
            prop.load(input);

        } catch (IOException e) {
            e.printStackTrace();
        }
        if (Boolean.parseBoolean(prop.getProperty("isUrlMicroserviceProd"))) {
            return prop.getProperty("urlMicroserviceProd");
        }else  if(Boolean.parseBoolean(prop.getProperty("isUrlMicroserviceHomo"))) {
            return prop.getProperty("urlMicroserviceHomo");
        }else{
            return prop.getProperty("urlMicroserviceTest");
        }

    }

    private static Properties getProperties() {
        try {
            InputStream input = HostClient.class.getClassLoader().getResourceAsStream(SERVER_PROPERTIES);
            if (input == null) {
                logger.error("Arquivo de proprieadade Não encontrado: " + SERVER_PROPERTIES);
                return null;
            }
            prop.load(input);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return prop;
    }

    private static String getHostSGIToken() {
        if (prop == null) {
            prop = getProperties();
        }
        if (Boolean.parseBoolean(prop.getProperty("isSgiTokenProd"))) {
            return prop.getProperty("urlSgiTokenProd");
        } else {
            return prop.getProperty("urlSgiTokenHom");
        }
    }

    private static String getHostCARServiceSGI() {
        if (prop == null) {
            prop = getProperties();
        }
        if (Boolean.parseBoolean(prop.getProperty("isSgiTokenProd"))) {
            return prop.getProperty("urlSgiCarProd");
        } else {
            return prop.getProperty("urlSgiCarHom");
        }

    }


    private static String getHostFiscalizacaoServiceSGI() {
        if (prop == null) {
            prop = getProperties();
        }
        if (Boolean.parseBoolean(prop.getProperty("isSgiTokenProd"))) {
            return prop.getProperty("urlSgiFiscalizacaoProd");
        } else {
            return prop.getProperty("urlSgiFiscalizacaoHom");
        }

    }

    private static String getURLAmbientalPessoaService() {
        if (HOST_URL_AMBIENTAL_PESSOA_SERVICE == null) {
            prop = getProperties();
        }
        if (prop == null) {
            prop = getProperties();
        }
        return prop.getProperty("urlAmbientalPessoaService");
    }

    private static String getURLBlockchain() {
        if (prop == null) {
            prop = getProperties();
        }
        return prop.getProperty("urlBlockchain");
    }

    private static Integer getESTADO_ID() {
        if (prop == null) {
            prop = getProperties();
        }
        return Integer.valueOf(prop.getProperty("ESTADO_ID"));
    }

    private static String getURLBluetrix() {
        if (prop == null) {
            prop = getProperties();
        }
        return prop.getProperty("urlBluetrix");
    }

    private static String getHostOUTORGAServiceSGI() {
        if (prop == null) {
            prop = getProperties();
        }
        if (Boolean.parseBoolean(prop.getProperty("isSgiTokenProd"))) {
            return prop.getProperty("urlSgiOutorgaProd");
        } else {
            return prop.getProperty("urlSgiOutorgaHom");
        }

    }

    private static String getHostCARServiceSGISecret() {
        if (prop == null) {
            prop = getProperties();
        }
        if (Boolean.parseBoolean(prop.getProperty("isSgiTokenProd"))) {

            return prop.getProperty("secretCarServiceProd");
        } else {
            return prop.getProperty("secretCarServiceHom");

        }
    }

    private static String getHostFiscalizacaoServiceSGISecret() {
        if (prop == null) {
            prop = getProperties();
        }
        if (Boolean.parseBoolean(prop.getProperty("isSgiTokenProd"))) {
            return prop.getProperty("secretFiscalizacaoServiceProd");
        } else {
            return prop.getProperty("secretFiscalizacaoServiceHom");

        }
    }

    private static String getHostOUTORGAServiceSGISecret() {
        if (prop == null) {
            prop = getProperties();
        }
        if (Boolean.parseBoolean(prop.getProperty("isSgiTokenProd"))) {

            return prop.getProperty("secretOutorgaServiceProd");
        } else {
            return prop.getProperty("secretOutorgaServiceHom");

        }
    }

    private static String getHostCARServiceSGIClient() {
        if (prop == null) {
            prop = getProperties();
        }
        if (Boolean.parseBoolean(prop.getProperty("isSgiTokenProd"))) {

           return prop.getProperty("clientIdCarServiceProd");
        } else {
            return prop.getProperty("clientIdCarServiceHom");

        }
    }

    private static String getHostFiscalizacaoServiceSGIClient() {
        if (prop == null) {
            prop = getProperties();
        }
        if (Boolean.parseBoolean(prop.getProperty("isSgiTokenProd"))) {

            return prop.getProperty("clientIdFiscalizacaoServiceProd");
        } else {
            return prop.getProperty("clientIdFiscalizacaoServiceHom");

        }
    }

    public static boolean isProfileProducao() {
        return Boolean.parseBoolean(prop.getProperty("isSgiTokenProd"));
    }

    private static String getHostOUTORGAServiceSGIClient() {
        if (prop == null) {
            prop = getProperties();
        }
        if (Boolean.parseBoolean(prop.getProperty("isSgiTokenProd"))) {

            return prop.getProperty("clientIdOutorgaServiceProd");
        } else {
            return prop.getProperty("clientIdOutorgaServiceHom");

        }
    }

    private static String getHostEflorestalerviceSGI() {
        if (prop == null) {
            prop = getProperties();
        }
        if (Boolean.parseBoolean(prop.getProperty("isSgiTokenProd"))) {
            return prop.getProperty("urlSgiEflorestalProd");
        } else {
            return prop.getProperty("urlSgiEflorestalHom");
        }
    }

    private static String getHostEflorestalServiceSGISecret() {
        if (prop == null) {
            prop = getProperties();
        }
        if (Boolean.parseBoolean(prop.getProperty("isSgiTokenProd"))) {

            return prop.getProperty("secretEflorestalServiceProd");
        } else {
            return prop.getProperty("secretEflorestalServiceHom");

        }
    }

    private static String getIdEflorestalServiceSGIClient() {
        return prop.getProperty("clientIdEflorestalService");
    }
}

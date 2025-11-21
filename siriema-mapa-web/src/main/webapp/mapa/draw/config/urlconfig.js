var gisserver = "www.pinms.ms.gov.br/";

var service_baseurl = "https://" + gisserver + "/arcgis/rest/services";
var service_basemaps = service_baseurl + "/Imagens";
var service_municipios = service_baseurl + "/Imagens/Mosaico_RapidEye/ImageServer";
var service_loadEmpreendimento = "${server.hosturl}/rest/empreendimento/desenho/load";
var service_sendEmpreendimento = "${server.hosturl}/rest/empreendimento/desenho/override";
var service_validateAPP = "${server.hosturl}/rest/empreendimento/desenho/app";

var service_loadCar = "${server.hosturl}/rest/car/desenho/load";
var service_loadImovel = "${server.hosturl}/rest/imovel/desenho/load";
var url_classes = "config/classes.xml";
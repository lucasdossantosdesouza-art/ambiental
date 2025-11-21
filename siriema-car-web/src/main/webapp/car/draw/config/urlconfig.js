var gisserver = "sampleserver6.arcgisonline.com";

var service_baseurl = "https://" + gisserver + "/arcgis/rest/services";
var service_basemaps = service_baseurl;
var service_municipios = service_baseurl + "/Toronto/ImageServer";

var service_loadCAR = "${server.hosturl}/rest/car/desenho/load";
var service_sendCAR = "${server.hosturl}/rest/car/desenho/override";
var service_validateAPP = "${server.hosturl}/rest/car/desenho/app";

var url_classes = "config/classes.xml";
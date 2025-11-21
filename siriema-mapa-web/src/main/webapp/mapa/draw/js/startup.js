require([
    "widgets/mapWidget",
    "esri/config",
    "esri/tasks/GeometryService",
    "utils/wicket",
    "dojo/domReady!"
],
function (mapWidget, esriConfig, GeometryService, wicket) {
    Wkt = wicket;
    window.globals = {};

    var getParameterByName = function (name) {
        name = name.replace(/[\[]/, "\\[").replace(/[\]]/, "\\]");
        var regex = new RegExp("[\\?&]" + name + "=([^&#]*)"),
            results = regex.exec(location.search);
        return results === null ? "" : decodeURIComponent(results[1].replace(/\+/g, " "));
    };

    window.globals.empreendimentoId = getParameterByName('empreendimentoId');
    if (getParameterByName('carId')){
        window.globals.carId = getParameterByName('carId');
    }
    window.globals.munId = getParameterByName('munId');
    window.globals.versaoProcesso = getParameterByName('versao');


    window.globals.enableEditing = true;

    //$('#sidebarMenu').BootSideMenu({
    //    side: "left", // left or right
    //    autoClose: false // auto close when page loads
    //});

    // initialize map
    mapWidget.initMap("mapRegion");

    esriConfig.defaults.geometryService = new GeometryService(service_baseurl + "/Utilities/Geometry/GeometryServer");
    //esriConfig.defaults.io.proxyUrl = "http://localhost:24904/proxy/proxy.ashx";
    //esriConfig.defaults.io.alwaysUseProxy = true;

    esriConfig.defaults.io.corsEnabledServers = false;
    //esriConfig.defaults.io.corsEnabledServers.push("sampleserver3.arcgisonline.com");

	//esriConfig.defaults.io.corsEnabledServers.push(gisserver);

});
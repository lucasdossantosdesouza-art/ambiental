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
        window.globals.conflito = getParameterByName('conflito');
        window.globals.recomposicao = getParameterByName('recomposicao');
        window.globals.carId = getParameterByName('carId');
        window.globals.munId = getParameterByName('munId');

        window.globals.enableEditing = false;

        // initialize map
        mapWidget.initMap("mapRegion");

        esriConfig.defaults.geometryService = new GeometryService(service_baseurl + "/Utilities/Geometry/GeometryServer");
        esriConfig.defaults.io.corsEnabledServers = false;

        //esriConfig.defaults.io.corsEnabledServers.push(gisserver);

    });
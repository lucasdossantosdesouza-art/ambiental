define(function () {
    return {
        initMap: function (divElement) {
            require(["widgets/mapWidget",
                "esri/map",
                "esri/dijit/Scalebar",
                "dojo/domReady!"
            ], function (mapWidget, Map, Scalebar) {

                window.globals.map = new Map(divElement, {
                    basemap: "satellite",
                    extent: new esri.geometry.Extent(-61.264283729, -24.413672615, -47.826072195, -16.821535781, new esri.SpatialReference({ wkid: 4326 })),
                    wrapAround180: false,
                    logo: false,
                    showAttribution: false,
                    sliderPosition: "top-left"
                });

                var load = function () {
                    mapWidget.zoomToCities();
                };

                dojo.connect(window.globals.map, "onLoad", load);

                var scalebar = new Scalebar({
                    map: window.globals.map,
                    scalebarUnit: "metric",
                    attachTo: "bottom-right"
                });
            });
        },
        zoomToCities: function () {
            require(["widgets/mapWidget",
                "esri/graphic",
                "esri/graphicsUtils",
                "esri/symbols/SimpleFillSymbol",
                "esri/symbols/SimpleLineSymbol",
                "utils/gisUtils"
            ], function (mapWidget, Graphic, graphicsUtils, SimpleFillSymbol, SimpleLineSymbol, gisUtils) {

                var getCityGeometry = function (result) {
                    if (result.features.length == 0) {
                        return;
                    }

                    var feature = result.features[0];

                    getNearbyCities(feature);
                };

                var getNearbyCities = function (feature) {
                    gisUtils.query(service_municipios, null, true, feature.geometry, zoomToCities);
                };

                var zoomToCities = function (result) {
                    window.globals.map.graphics.clear();

                    for (i = 0; i < result.features.length; i++) {
                        var feature = result.features[i];

                        if (feature.geometry) {
                            var graphic = new Graphic();
                            graphic.geometry = feature.geometry;
                            window.globals.map.graphics.add(graphic);
                        }
                    }

                    var featuresExtent = graphicsUtils.graphicsExtent(result.features);

                    if (featuresExtent) {
                        window.globals.map.setExtent(featuresExtent);

                        mapWidget.loadGraphicLayers();
                    }

                };

                gisUtils.query(service_municipios, null, true, null, getCityGeometry);
            });
        },
        loadGraphicLayers: function () {
            require(["utils/jsUtils",
                "esri/layers/GraphicsLayer",
                "widgets/widgetsRegister"
            ], function (jsUtils, GraphicsLayer, widgetsRegister) {

                $.get(url_classes, function (data, status) {
                    var json = $.xml2json(data);

                    const classesList = JSON.parse(JSON.stringify(json));

                    window.globals.graphicLayerAPP = new GraphicsLayer({
                        id: 'graphicLayerAPP'
                    });
                    window.globals.map.addLayer(window.globals.graphicLayerAPP);

                    window.globals.groups = [];

                    if (window.globals.versaoProcesso === '0' && !window.globals.carId) {
                        classesList.grupo
                            .filter(grupo => grupo.id !== '3')
                            .map(grupo => {

                                grupo.classe.map(classe => {

                                    var graphicLayer = new GraphicsLayer({
                                        id: 'graphicLayerClasse' + classe.id
                                    });
                                    classe.graphiclayer = graphicLayer;

                                    window.globals.map.addLayer(graphicLayer);
                                });

                                window.globals.groups.push(grupo);
                            });

                        widgetsRegister.initWidgets();
                        return;
                    }

                    classesList.grupo
                        .filter(grupo => grupo.id !== '10')
                        .map(grupo => {

                            grupo.classe.map(classe => {

                                var graphicLayer = new GraphicsLayer({
                                    id: 'graphicLayerClasse' + classe.id
                                });
                                classe.graphiclayer = graphicLayer;

                                window.globals.map.addLayer(graphicLayer);
                            });

                            window.globals.groups.push(grupo);
                        });

                    widgetsRegister.initWidgets();
                });

            });
        }
    };
});

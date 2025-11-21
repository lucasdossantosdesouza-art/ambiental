define(['dojo/text!widgets/basemapWidget/basemapWidget.html',
        "dojo/_base/lang",
        "dojo/dom",
        "esri/dijit/Basemap",
        "esri/dijit/BasemapGallery",
        "esri/dijit/BasemapLayer",
        "esri/arcgis/utils",
        "dojo/parser"
],
function (htmlString, lang, dom, Basemap, BasemapGallery, BasemapLayer, utils, parser) {

    function BaseMapWidgetViewModel(params) {
        var self = this;

        setTimeout(function () {
            self.initializeWidget();
        }, 1000);
    }

    BaseMapWidgetViewModel.prototype.initializeWidget = function () {
        var self = this;

        self.basemapGallery = new BasemapGallery({
            showArcGISBasemaps: true,
            map: window.globals.map
        }, "basemapsList");

        self.basemapGallery.on("load", lang.hitch(self, self.basemapWidgetLoaded));
        self.basemapGallery.startup();
    };

    BaseMapWidgetViewModel.prototype.basemapWidgetLoaded = function () {
        var self = this;

        var layersRequest = esri.request({
            url: service_basemaps,
            content: { f: "json" },
            handleAs: "json",
            callbackParamName: "callback"
        });

        layersRequest.then(
        function (response) {
            $(response.services).each(function (i, item) {
                if (item.type === 'MapServer') {
                    var layer = new BasemapLayer({
                        url: service_baseurl + "/" + item.name + "/" + item.type
                    });
                    var basemap = new Basemap({
                        layers: [layer],
                        title: item.name.substring(item.name.indexOf('/') + 1),
                        thumbnailUrl: layer.url + "/info/thumbnail"
                    });
                    self.basemapGallery.add(basemap);
                }
            });
        }, function (error) {
            console.log("Error: ", error.message);
        });
    };

    return { viewModel: BaseMapWidgetViewModel, template: htmlString };
});
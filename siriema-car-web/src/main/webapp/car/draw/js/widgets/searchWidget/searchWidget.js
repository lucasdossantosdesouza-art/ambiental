// Recommended AMD module pattern for a Knockout component that:
//  - Can be referenced with just a single 'require' declaration
//  - Can be included in a bundle using the r.js optimizer
define(['dojo/text!widgets/searchWidget/searchWidget.html',
        'esri/tasks/QueryTask',
        'esri/tasks/query',
        'esri/tasks/StatisticDefinition',
        'esri/symbols/SimpleFillSymbol',
        'esri/symbols/SimpleLineSymbol',
        'esri/symbols/SimpleMarkerSymbol',
        'esri/layers/FeatureLayer',
        'vm/customLayer'],
function (htmlString, QueryTask, Query, StatisticDefinition, SimpleFillSymbol, SimpleLineSymbol, SimpleMarkerSymbol, FeatureLayer) {
    function SearchWidgetViewModel() {
        var self = this;

        self.layers = ko.observableArray([]);
        self.selectedLayer = ko.observable();
        self.sortedLayers = ko.computed(function () {
            return self.layers().sort(function (l, r) {
                return l.name() > r.name() ? 1 : -1
            });
        });

        self.selectedMethod = ko.observable();

        self.selectedAttribute = ko.observable();
        self.uniqueValues = ko.observableArray([]);

        self.queryText = ko.observable("");

        self.loadWidget();
    }

    SearchWidgetViewModel.prototype.loadWidget = function () {
        var layerList = [];

        $($(window.globals.services).get().reverse()).each(function (i, service) {
            $(service.featureLayers).each(function (i, layer) {
                layerList.push(new CustomLayer(layer.id, layer.name, layer.url, layer.visible, layer.fields, ''));
            });
        });

        ko.utils.arrayPushAll(this.layers, layerList);
    }

    SearchWidgetViewModel.prototype.layerSelectionChanged = function () {
        this.uniqueValues([]);
    }

    SearchWidgetViewModel.prototype.getUniqueValues = function () {
        var self = this;

        self.uniqueValues([]);

        var queryTask = new QueryTask(self.selectedLayer().url());
        var query = new Query();

        var statisticDefinition = new StatisticDefinition();
        statisticDefinition.statisticType = "count";
        statisticDefinition.onStatisticField = self.selectedAttribute();
        statisticDefinition.outStatisticFieldName = "ResultUniqueValue";

        query.returnGeometry = true;
        query.where = '1=1';
        query.outFields = ['*'];
        query.groupByFieldsForStatistics = [self.selectedAttribute()];
        query.outStatistics = [statisticDefinition];

        queryTask.execute(query, function handleQuery(result) {
            var fieldType = result.fields[0].type;
            var valueList = [];
            $(result.features).each(function (i, item) {
                var value = item.attributes[self.selectedAttribute()];
                if (fieldType == "esriFieldTypeString") {
                    if (value == null) {
                        value = 'NULL';
                    } else {
                        value = item.attributes[self.selectedAttribute()] != " " ? "'" + item.attributes[self.selectedAttribute()] + "'" : "''";
                    }
                }
                valueList.push(value);
            });

            ko.utils.arrayPushAll(self.uniqueValues, valueList);
            self.uniqueValues.valueHasMutated();
        }, function handleQuery(error) {
            console.log("erro!");
        });
    }

    SearchWidgetViewModel.prototype.updateQueryText = function (data, event) {
        var self = this;
        var target;

        if (event.target) target = event.target;
        else if (event.srcElement) target = event.srcElement;

        if (target.nodeType == 3) // defeat Safari bug
            target = target.parentNode;

        var newString = self.queryText() + " " + target.value;

        self.queryText(newString);
    }

    SearchWidgetViewModel.prototype.checkQuery = function () {
        var self = this;
        var featureLayer;

        for (var j = 0; j < window.globals.map.graphicsLayerIds.length; j++) {
            var layer = window.globals.map.getLayer(window.globals.map.graphicsLayerIds[j]);

            if (layer.url == self.selectedLayer().url().toString()) {
                featureLayer = layer;
            }
        }

        var query = new Query();
        //query.geometry = app.windowSearchAttribute.geometry;
        query.where = self.queryText();

        featureLayer.queryCount(query, function (count) {
            if (count > 1) {
                bootbox.alert(count + " feições satisfazem a expressão.");
            } else {
                bootbox.alert(count + " feição satisfaz a expressão.");
            }
        }, function (error) {
            bootbox.alert("Expressão usada é inválida.");
        });
    }

    SearchWidgetViewModel.prototype.clearForm = function () {
        this.queryText("");
        this.selectedAttribute();
        this.uniqueValues([]);
    }

    SearchWidgetViewModel.prototype.apply = function () {
        var self = this;

        var featureLayer;

        for (var j = 0; j < window.globals.map.graphicsLayerIds.length; j++) {
            var layer = window.globals.map.getLayer(window.globals.map.graphicsLayerIds[j]);

            if (layer.url == self.selectedLayer().url().toString()) {
                featureLayer = layer;
            }
        }

        //symbolcolor = new dojo.colorFromString($('#colorpickersearchAtt').css('background-color'));
        //symbolcolor = dojo.colorFromString('rgba(' + symbolcolor.r + ', ' + symbolcolor.g + ',' + symbolcolor.b + ', 0.7)');
        var symbolcolor = dojo.colorFromString('rgba(' + 0 + ', ' + 0 + ',' + 255 + ', 0.7)');
        var symbol;

        if (featureLayer.geometryType == "esriGeometryPolygon") {
            symbol = new SimpleFillSymbol();
            symbol.color = symbolcolor;
            symbol.outline.color = symbolcolor;
        } else if (featureLayer.geometryType == "esriGeometryPolyline") {
            symbol = new SimpleLineSymbol();
            symbol.width = 3;
            symbol.color = symbolcolor;
        } else if (featureLayer.geometryType == "esriGeometryPoint") {
            symbol = new SimpleMarkerSymbol();
            symbol.color = symbolcolor;
            symbol.outline.color = symbolcolor;
        }

        featureLayer.setSelectionSymbol(symbol);

        //if (featureLayer != null && (app.windowSearchAttribute.component.find('.textWhere').val().length > 0 || (app.windowSearchAttribute.geometry !== undefined && app.windowSearchAttribute.geometry != null))) {
        var selectionMethod = FeatureLayer.SELECTION_ADD;
        if (self.selectedMethod() == "SELECTION_SUBTRACT") {
            selectionMethod = FeatureLayer.SELECTION_SUBTRACT;
        } else if (self.selectedMethod() == "SELECTION_NEW") {
            selectionMethod = FeatureLayer.SELECTION_NEW;
        }

        var query = new Query();
        query.where = self.queryText();

        //if (app.windowSearchAttribute.geometry !== undefined && app.windowSearchAttribute.geometry != null) {
        //    query.geometry = app.windowSearchAttribute.geometry;
        //}

        featureLayer.selectFeatures(query, selectionMethod, function (callback) {
            //if (document.getElementById("SearchZoom").checked == true) {
            //    if (featureLayer.getSelectedFeatures().length == 1 && featureLayer.getSelectedFeatures()[0].geometry.type == 'point') {
            //        app._map.centerAndZoom(featureLayer.getSelectedFeatures()[0].geometry, app._map.getMaxZoom());
            //    } else {
            //        var zoomExtent = esri.graphicsExtent(featureLayer.getSelectedFeatures());
            //        app._map.setExtent(zoomExtent.expand(1.5));
            //    }
            //}
            if (callback.length >= featureLayer.maxRecordCount) {
                bootbox.alert(featureLayer.maxRecordCount + " registros foram afetados.");
            }
            else
            {
                bootbox.alert(callback.length + " registros foram afetados.");
            }
        },
            function (errback) {
                bootbox.alert("Não foi possível realizar a pesquisa.");
            }
        );
        //}
    }

    // Return component definition
    return { viewModel: SearchWidgetViewModel, template: htmlString };
});
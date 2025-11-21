define(['dojo/text!widgets/tocWidget/tocWidget.html',
        "dojo/_base/connect",
        "dojo/_base/lang"],
    function (htmlString, connect, lang) {

        function TocWidgetViewModel(params) {
            var self = this;

            self.listLayers = ko.observableArray();

            self.selectAllText = ko.observable("Desmarcar Todos");
            self.highlighted = ko.observable();

            self.createToc();

        }

        TocWidgetViewModel.prototype.createToc = function (graphic) {

            var self = this;

            self.listLayers([]);

            $(window.globals.groups).each(function (Igroup, group) {
                $(group.classe).each(function (Iclase, classe) {
                    if (group.id < 11) {
                        if (!graphic) {
                            classe.graphiclayer.on("graphic-add", lang.hitch(self, self.createToc));
                        }

                        if (classe.graphiclayer.graphics.length > 0) {

                            classe.isVisible = ko.observable(true);

                            var graphics = classe.graphiclayer.graphics;

                            if (classe.id === '144') {
                                var descricaoDaClasse = '';

                                graphics.forEach(function (graphic, index) {
                                    descricaoDaClasse = descricaoDaClasse + graphic.attributes.numeroTcrae;

                                    if (graphics[index + 1])
                                        descricaoDaClasse = descricaoDaClasse + '/';

                                });

                                classe.descricao = classe.descricao.replace('{0}', descricaoDaClasse);

                                self.listLayers.push(classe);

                                classe.descricao = classe.descricao.replace(descricaoDaClasse, '{0}');

                                return;
                            }
                            self.listLayers.push(classe);
                            self.highlightLayer(classe, 1)
                        }
                    }
                });
            });
            self.createTocOuter(null);
        };

        TocWidgetViewModel.prototype.createTocOuter = function (graphic) {

            var self = this;

            $(window.globals.groups).each(function (Igroup, group) {
                $(group.classe).each(function (Iclase, classe) {
                    if (group.id >= 11) {
                        if (!graphic) {
                            classe.graphiclayer.on("graphic-add", lang.hitch(self, self.createTocOuter));
                        }

                        if (classe.graphiclayer.graphics.length > 0) {

                            classe.isVisible = ko.observable(true);

                            var graphics = classe.graphiclayer.graphics;

                            self.listLayers.push(classe);
                            self.highlightLayer(classe, 1)
                        }
                    }
                });
            });
            self.toggleOuters(null);
        };

        TocWidgetViewModel.prototype.selectLayer = function (item) {
            var self = this;

            var count = 0;
            for (var i = 0; i < self.listLayers().length; i++) {
                var classe = self.listLayers()[i];
                if (classe.isVisible()) {
                    count++;
                }
            }

            if (count === 0) {
                self.selectAllText("Marcar Todos");
            } else if (count === self.listLayers().length) {
                self.selectAllText("Desmarcar Todos");
            }

            item.graphiclayer.setVisibility(item.isVisible());
        };

        TocWidgetViewModel.prototype.highlightLayer = function (item, acao) {
            var self = this;

            if (self.highlighted() === item.descricao) {
                self.highlighted("");
            } else {
                self.highlighted(item.descricao);
            }

            for (var i = 0; i < self.listLayers().length; i++) {
                var classe = self.listLayers()[i];
                if (classe.descricao === self.highlighted()) {
                    self.highlightGraphics(classe, acao);
                } else {
                    self.unhighlightGraphics(classe);
                }
            }
        };

        TocWidgetViewModel.prototype.highlightGraphics = function (classe, acao) {
            for (var j = 0; j < classe.graphiclayer.graphics.length; j++) {
                var geometry = classe.graphiclayer.graphics[j].geometry;
                var color = classe.SymbolColor;
                var blendedColor = new dojo.Color.fromHex(color);

                var lineSymbol = new esri.symbol.SimpleLineSymbol(esri.symbol.SimpleLineSymbol.STYLE_SOLID, blendedColor, 1);
                var polySymbol = new esri.symbol.SimpleFillSymbol(esri.symbol.SimpleFillSymbol.STYLE_SOLID, lineSymbol, blendedColor);
                var symbol;

                if (geometry.type == "point" || geometry.type == "multipoint") {
                    symbol = new esri.symbol.SimpleMarkerSymbol(esri.symbol.SimpleMarkerSymbol.STYLE_CIRCLE, 30, lineSymbol, blendedColor);
                }
                else if (geometry.type == "line" || geometry.type == "polyline") {
                    lineSymbol.setWidth(10);
                    symbol = lineSymbol;
                }
                else {
                    symbol = new esri.symbol.SimpleFillSymbol(esri.symbol.SimpleFillSymbol.STYLE_SOLID, polySymbol, blendedColor);
                }

                classe.graphiclayer.graphics[j].setSymbol(symbol);

                if(acao != 1)
                    window.globals.map.setExtent(geometry.getExtent(), true);
            }
        };

        TocWidgetViewModel.prototype.unhighlightGraphics = function (classe) {
            for (var j = 0; j < classe.graphiclayer.graphics.length; j++) {
                var geometry = classe.graphiclayer.graphics[j].geometry;
                var color = classe.SymbolColor;
                var blendedColor = new dojo.Color.fromHex(color);

                var lineSymbol = new esri.symbol.SimpleLineSymbol(esri.symbol.SimpleLineSymbol.STYLE_SOLID, blendedColor, 1);
                var polySymbol = new esri.symbol.SimpleFillSymbol(esri.symbol.SimpleFillSymbol.STYLE_SOLID, lineSymbol, blendedColor);
                var symbol;

                if (geometry.type == "point" || geometry.type == "multipoint") {
                    symbol = new esri.symbol.SimpleMarkerSymbol(esri.symbol.SimpleMarkerSymbol.STYLE_CIRCLE, 20, lineSymbol, blendedColor);
                }
                else if (geometry.type == "line" || geometry.type == "polyline") {
                    lineSymbol.setWidth(5);
                    symbol = lineSymbol;
                }
                else {
                    if (classe.mostrar === "0") {
                        symbol = new esri.symbol.SimpleFillSymbol(esri.symbol.SimpleFillSymbol.STYLE_SOLID, polySymbol, blendedColor);
                    } else {
                        lineSymbol.setWidth(3);
                        symbol = new esri.symbol.SimpleFillSymbol(esri.symbol.SimpleFillSymbol.STYLE_NULL, lineSymbol, blendedColor);
                    }
                }

                classe.graphiclayer.graphics[j].setSymbol(symbol);
                //window.globals.map.setExtent(geometry.getExtent(), true);
            }
        };

        TocWidgetViewModel.prototype.toggleAll = function (item) {
            var self = this;

            if (self.selectAllText() === "Desmarcar Todos") {
                self.selectAllText("Marcar Todos");

                for (var i = 0; i < self.listLayers().length; i++) {
                    var classe = self.listLayers()[i];
                    classe.isVisible(false);
                    classe.graphiclayer.setVisibility(false);
                }
            } else {
                self.selectAllText("Desmarcar Todos");

                for (var i = 0; i < self.listLayers().length; i++) {
                    var classe = self.listLayers()[i];
                    classe.isVisible(true);
                    classe.graphiclayer.setVisibility(true);
                }
            }
        };

        TocWidgetViewModel.prototype.toggleOuters = function (item) {
            var self = this;

            for (var i = 0; i < self.listLayers().length; i++) {

                var classe = self.listLayers()[i];

                if (classe.mostrar === "0") {
                    classe.isVisible(false);
                    classe.graphiclayer.setVisibility(false);
                }

            }
        };

        return {viewModel: TocWidgetViewModel, template: htmlString};
    });
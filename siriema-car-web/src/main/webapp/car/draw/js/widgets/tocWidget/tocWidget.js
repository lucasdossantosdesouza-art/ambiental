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
                        if (!graphic) {
                            classe.graphiclayer.on("graphic-add", lang.hitch(self, self.createToc));
                        }

                        if (classe.graphiclayer.graphics.length > 0) {
                            classe.isVisible = ko.observable(true);
                            self.listLayers.push(classe);
                        }
                    });
                });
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

            TocWidgetViewModel.prototype.highlightLayer = function (item) {
                var self = this;

                if(self.highlighted() === item.descricao) {
                    self.highlighted("");
                } else {
                    self.highlighted(item.descricao);
                }

                for (var i = 0; i < self.listLayers().length; i++) {
                    var classe = self.listLayers()[i];
                    if (classe.descricao === self.highlighted()) {
                        self.highlightGraphics(classe);
                    } else {
                        self.unhighlightGraphics(classe);
                    }
                }
            };

            TocWidgetViewModel.prototype.highlightGraphics = function (classe) {
                for (var j = 0; j < classe.graphiclayer.graphics.length; j++) {
                    var geometry = classe.graphiclayer.graphics[j].geometry;
                    var color = classe.SymbolColor;
                    var lineSymbol = new esri.symbol.SimpleLineSymbol(esri.symbol.SimpleLineSymbol.STYLE_SOLID, new dojo.Color.fromHex(color), 3);

                    if (geometry.type == "point" || geometry.type == "multipoint") {
                        symbol = new esri.symbol.SimpleMarkerSymbol(esri.symbol.SimpleMarkerSymbol.STYLE_CIRCLE, 30, lineSymbol, new dojo.Color.fromHex(color));
                    }
                    else if (geometry.type == "line" || geometry.type == "polyline") {
                        lineSymbol.setWidth(10);
                        symbol = lineSymbol;
                    }
                    else {
                        lineSymbol.setWidth(10);
                        symbol = new esri.symbol.SimpleFillSymbol(esri.symbol.SimpleFillSymbol.STYLE_BACKWARD_DIAGONAL, lineSymbol, new dojo.Color([255, 0, 0, 1]));
                    }

                    classe.graphiclayer.graphics[j].setSymbol(symbol);
                }
            };

            TocWidgetViewModel.prototype.unhighlightGraphics = function (classe) {
                for (var j = 0; j < classe.graphiclayer.graphics.length; j++) {
                    var color = classe.SymbolColor;
                    var lineSymbol = new esri.symbol.SimpleLineSymbol(esri.symbol.SimpleLineSymbol.STYLE_SOLID, new dojo.Color.fromHex(color), 3);

                    var geometry = classe.graphiclayer.graphics[j].geometry;
                    var symbol;
                    if (geometry.type == "point" || geometry.type == "multipoint") {
                        symbol = new esri.symbol.SimpleMarkerSymbol(esri.symbol.SimpleMarkerSymbol.STYLE_CIRCLE, 10, lineSymbol, new dojo.Color.fromHex(color));
                    }
                    else if (geometry.type == "line" || geometry.type == "polyline") {
                        symbol = lineSymbol;
                    }
                    else {
                        symbol = new esri.symbol.SimpleFillSymbol(esri.symbol.SimpleFillSymbol.STYLE_SOLID, lineSymbol, new dojo.Color([255, 255, 255, 0]));
                    }

                    classe.graphiclayer.graphics[j].setSymbol(symbol);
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

            return { viewModel: TocWidgetViewModel, template: htmlString };
        });
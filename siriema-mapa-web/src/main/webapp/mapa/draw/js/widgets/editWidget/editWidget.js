define(["dojo/_base/lang",
    "utils/jsonConverters",
    "widgets/tocWidget/tocWidget",
    "utils/wicket",
    "utils/wicket-arcgis",
    "vm/empreendimentoCARModel",
    "vm/imovelModel",
    "vm/carModel",
    "esri/toolbars/draw",
    "esri/toolbars/edit",
    "esri/graphic",
    "esri/SnappingManager",

    "esri/symbols/SimpleFillSymbol",
    "esri/symbols/SimpleMarkerSymbol",
    "esri/symbols/SimpleLineSymbol"
], function (lang, jsonConverter, tocWidged, Wkt,
             Draw, Edit, Graphic, SnappingManager,
             SimpleFillSymbol, SimpleMarkerSymbol, SimpleLineSymbol) {

    var self, drawToolbar, editToolbar;

    function EditWidgetViewModel() {
        self = this;

        var empreendimentoId = window.globals.empreendimentoId;
        var recomposicao = window.globals.recomposicao;
        var conflito = window.globals.conflito;
        var imovel =window.globals.imovelId;

        if (empreendimentoId) {
            self.empreendimentoCAR = new empreendimentoCARModel(empreendimentoId, window.globals.carId != null ?  window.globals.carId : '', null);
        }else if(conflito){
            self.imovelCar = new carModel(window.globals.carId, null, window.globals.recomposicao, window.globals.conflito);
        }else if(recomposicao){
            self.imovelCar = new carModel(window.globals.carId, null, window.globals.recomposicao, null);
        }else if (imovel){
            self.imovelLicenciamento = new imovelModel(window.globals.imovelId, null);
        }else {
            self.imovelCar = new carModel(window.globals.carId, null, window.globals.recomposicao, null);
        }

        self.selectedClassStep1 = ko.observable();
        self.selectedClassStep2 = ko.observable();
        self.selectedClassStep3 = ko.observable();
        self.selectedClassStep4 = ko.observable();
        self.selectedClassStep5 = ko.observable();
        self.selectedClassStep6 = ko.observable();
        self.selectedClassStep7 = ko.observable();
        self.selectedClassStep8 = ko.observable();

        self.selectedGraphic = ko.observable();

        self.areaImovelList = ko.observableArray();
        self.areaProtegidaList = ko.observableArray();
        self.areaPreservacaoPermanenteList = ko.observableArray();
        self.areaUsoRestritoList = ko.observableArray();
        self.areaReservaLegalList = ko.observableArray();
        self.areaExcedenteVegetacaoList = ko.observableArray();
        self.areaRecomposicaoList = ko.observableArray();
        self.areaConflitoList = ko.observableArray();

        self.graphicChanged = ko.observable();

        if (self.drawToolsViewModel == null) {
            self.drawToolsViewModel = null;
        }

        self.steps = [];
        self.numberOfSteps = ["Áreas do Imóvel", "Áreas Protegidas por APP", "Áreas de Preservação Permanente (APP)",
            "Áreas de Uso Restrito", "Áreas de Reserva Legal", "Áreas de Uso do Excedente de Vegetação Remanescente", "Áreas de Recomposição", "Áreas de Conflito", "Finalizar"];
        self.currentStep = ko.observable(0);

        for (var i = 0; i < self.numberOfSteps.length; i++) {
            var visible = (self.currentStep() === i) ? true : false
            self.steps[i] = { IsVisible: ko.observable(visible) };
        }

        self.backFwdButtonsVisibility = ko.computed(function () {
            if (self.currentStep() == 0) {
                return false;
            } else {
                return true;
            }
        });
        self.canGoBack = ko.computed(function () {
            return self.currentStep() > 0;
        });
        self.canGoFwd = ko.computed(function () {
            return self.currentStep() < (self.numberOfSteps.length - 1);
        });
        self.canGoFwdFirstStep = ko.computed(function () {
            self.graphicChanged();
            var graphicLayer = window.globals.map.getLayer('graphicLayerClasse101');
            return graphicLayer.graphics.length > 0;
        });
        self.previousStepName = ko.computed(function () {
            return self.numberOfSteps[self.currentStep() - 1];
        });
        self.nextStepName = ko.computed(function () {
            return self.numberOfSteps[self.currentStep() + 1];
        });

        $('#dialogEdit').on("dialogclose", self.closeWidget);

        drawToolbar = new esri.toolbars.Draw(window.globals.map, {
            showTooltips: true
        });
        drawToolbar.on("draw-end", lang.hitch(self, self.drawComplete));

        editToolbar = new esri.toolbars.Edit(window.globals.map);
        editToolbar.on("vertex-move-stop", lang.hitch(self, self.vertexMove));
        editToolbar.on("deactivate", self.deactivateEdit);

        window.globals.map.on("click", self.mapClick);

        $(window.globals.groups).each(function (_, grupo) {
            $(grupo.classe).each(function (_, classe) {
                var graphicLayer = classe.graphiclayer;

                graphicLayer.on("click", self.activateEdit);
            });
        });

        window.globals.map.enableSnapping({
            alwaysSnap: true,
            tolerance: 5
        });

        if (self.empreendimentoCAR) {
            self.loadEmpreendimentoCAR();
        }

        if (self.imovelCar) {
            self.loadImovelCar();
        }
        if(self.imovelLicenciamento) {
            self.loadImovel();
        }

    }

    EditWidgetViewModel.prototype.setDrawToolsViewModel = function (vm) {
        this.drawToolsViewModel = vm;
    }

    EditWidgetViewModel.prototype.nextStep = function () {
        //a cada estapa, chamar siriema para validar os desenhos. Se a validação da(s) geometria(s) falhar(em), exibir o(s) erro(s) na
        //tela de forma amigável para o usuário. O usuário só poderá avançar se os erros forem totalmente corrigidos.
        self.sendGeometriesToSIRIEMA();
    }

    EditWidgetViewModel.prototype.prevStep = function () {
        self.currentStep(self.currentStep() - 1);
        if (self.currentStep() >= 0) {
            self.hideSteps();
            self.steps[self.currentStep()].IsVisible(true);
        } else {
            self.currentStep(0);
        }
    }

    EditWidgetViewModel.prototype.hideSteps = function () {
        for (step in self.steps) {
            self.steps[step].IsVisible(false);
        }
    }

    EditWidgetViewModel.prototype.loadEmpreendimentoCAR = function () {
        $.ajax({
            dataType: "json",
            contentType: "application/json; charset=utf-8",
            crossDomain: false,
            type: "POST",
            url: service_loadEmpreendimento,
            data: JSON.stringify(self.empreendimentoCAR),
            success: function (response) {
                self.checkExistingCAR(JSON.parse(JSON.stringify(response)));
            },
            error: function (xhr, textStatus, errorThrown) {
                bootbox.alert(xhr.responseText);
            }
        });
    }

    EditWidgetViewModel.prototype.checkExistingCAR = function (response) {
        if (response) {
            if (response.status == "ok") {
                if (response.desenho) {
                    for (i = 0; i < response.desenho.features.length; i++) {
                        var feature = response.desenho.features[i];

                        var wkt = new Wkt.Wkt();

                        var coordinate = feature.geometry.geometry;
                        wkt = wkt.read(coordinate);

                        var config = {
                            spatialReference: {
                                wkid: 4674
                            }
                        };

                        var esriObject = wkt.toObject(config);

                        var geometry = new esri.geometry.geographicToWebMercator(esriObject);

                        if (feature.properties.classe) {
                             if (feature.properties.classe == "101") {
                                 window.globals.map.setExtent(geometry.getExtent(), true);
                             }
                             if (feature.properties.classe == "000" && window.globals.recomposicao == 1) {
                                 window.globals.map.setExtent(geometry.getExtent(), true);
                             }
                             if (feature.properties.classe == "001" && window.globals.conflito != null) {
                                 window.globals.map.setExtent(geometry.getExtent(), true);
                             }
                         }

                        self.addGraphicToGraphicLayer(geometry, feature.properties, false);
                    }
                }
            }
        }

        self.loadStep1();
    }


    EditWidgetViewModel.prototype.loadImovelCar = function () {
      $.ajax({
          dataType: "json",
          contentType: "application/json; charset=utf-8",
          crossDomain: false,
          type: "POST",
          url: service_loadCar,
          data: JSON.stringify(self.imovelCar),
          success: function (response) {
              self.checkExistingCAR(JSON.parse(JSON.stringify(response)));
          },
          error: function (xhr, textStatus, errorThrown) {
              bootbox.alert(xhr.responseText);
          }
      });
    };


    
    EditWidgetViewModel.prototype.loadImovel = function () {
        $.ajax({
            dataType: "json",
            contentType: "application/json; charset=utf-8",
            crossDomain: false,
            type: "POST",
            url: service_loadImovel,
            data: JSON.stringify(self.imovelLicenciamento),
            success: function (response) {
                self.checkExistingCAR(JSON.parse(JSON.stringify(response)));
            },
            error: function (xhr, textStatus, errorThrown) {
                bootbox.alert(xhr.responseText);
            }
        });
    };

    EditWidgetViewModel.prototype.closeWidget = function (event, ui) {
        //TODO: resetar configurações
    }

    EditWidgetViewModel.prototype.mapClick = function (evt) {
        editToolbar.deactivate();
    }

    EditWidgetViewModel.prototype.comboSelectionChanged = function () {
        self.drawToolsViewModel.viewModel.prototype.setDrawPoint(false);
        self.drawToolsViewModel.viewModel.prototype.setDrawPolygon(false);
        self.drawToolsViewModel.viewModel.prototype.setDrawLine(false);
        self.drawToolsViewModel.viewModel.prototype.setCopyPolygon(false);
        self.drawToolsViewModel.viewModel.prototype.setDeleteDraw(false);

        editToolbar.deactivate();

        var selectedClass = self.getSelectedClass();

        if (!selectedClass)
            return;

        var geometries = selectedClass.geometria.split("|");

        $(geometries).each(function (_, geometry) {
            switch (geometry) {
                case "POLIGONO":
                    self.drawToolsViewModel.viewModel.prototype.setDrawPolygon(true);
                    break;
                case "LINHA":
                    self.drawToolsViewModel.viewModel.prototype.setDrawLine(true);
                    break;
                case "PONTO":
                    self.drawToolsViewModel.viewModel.prototype.setDrawPoint(true);
                    break;
            }
        });
    }

    EditWidgetViewModel.prototype.drawPoint = function () {
        self.activateDraw(esri.toolbars.Draw.POINT);
    }

    EditWidgetViewModel.prototype.drawPolygon = function () {
        self.activateDraw(esri.toolbars.Draw.POLYGON);
    }

    EditWidgetViewModel.prototype.drawLine = function () {
        self.activateDraw(esri.toolbars.Draw.POLYLINE);
    }

    EditWidgetViewModel.prototype.copyPolygon = function () {
        //Disponibilizar a recurso de copiar um polígono podendo alterar sua classe.
        var classes = self.loadClassList("0");

        var select = "<select id='selectClasses' class='form-control'>";

        $(classes).each(function (i, classe) {
            var geometries = classe.geometria.split("|");

            var graphicToCopy = self.getClassFromId(self.selectedGraphic().attributes.classe);

            if (classe.id != graphicToCopy.id) {
                if (geometries.indexOf(graphicToCopy.geometria) > -1) {
                    select += "<option value='" + classe.id + "'>" + classe.id + ' - ' + classe.descricao + "</option>";
                }
            }
        });

        select += "</select>";

        bootbox.dialog({
                title: "Escolha a classe",
                message: '<div class="row">  ' +
                '<div class="col-md-12"> ' +
                '<form class="form-horizontal"> ' +
                '<div class="form-group"> ' +
                '<label class="col-md-2 control-label">Classe</label> ' +
                '<div class="col-md-10"> ' +
                select +
                '</div> ' +
                '</div> ' +
                '</form> </div>  </div>',
                buttons: {
                    success: {
                        label: "Copiar",
                        className: "btn-primary",
                        callback: function () {
                            var classToCopy = $("#selectClasses").val();

                            var newGeometry = self.selectedGraphic().geometry;

                            self.checkOverlappingGeometries(newGeometry, classToCopy);
                        }
                    }
                }
            }
        );
    }

    EditWidgetViewModel.prototype.removeDraw = function () {
        bootbox.dialog({
            message: "Confirma a exclusão do desenho?",
            title: "Excluir desenho",
            buttons: {
                cancel: {
                    label: "Não",
                    className: "btn",
                    callback: function () {
                        editToolbar.deactivate();
                    }
                },
                ok: {
                    label: "Sim",
                    className: "btn-primary",
                    callback: function () {
                        var graphicLayer = window.globals.map.getLayer('graphicLayerClasse' + self.selectedGraphic().attributes.classe);

                        $(graphicLayer.graphics).each(function (i, graphic) {
                            if (graphic.geometry == self.selectedGraphic().geometry) {
                                graphicLayer.remove(graphic);
                                self.selectedGraphic("");
                            }
                        });

                        editToolbar.deactivate();

                        self.graphicChanged.notifySubscribers();
                    }
                }
            }
        });
    }

    EditWidgetViewModel.prototype.activateDraw = function (geometryType) {
        drawToolbar.activate(geometryType);

        window.globals.enableEditing = false;
    }

    EditWidgetViewModel.prototype.activateEdit = function (evt) {
        if (!window.globals.enableEditing) {
            return;
        }

        var graphic;

        if (Object.prototype.toString.call(evt).slice(8, -1) == "Object")
            graphic = evt;
        else
            graphic = evt.graphic;

        var classes = self.loadClassList(self.currentStep() + 1);

        var classIsCurrentStep;

        $(classes).each(function (i, classe) {
            if (classe.id == graphic.attributes.classe) {
                classIsCurrentStep = true;
                return false;
            }
        });

        if (!classIsCurrentStep) {
            return;
        }

        var tool = esri.toolbars.Edit.EDIT_VERTICES | esri.toolbars.Edit.MOVE;

        var options = {
            allowAddVertices: true,
            allowDeleteVertices: true,
            uniformScaling: true
        };

        self.selectedGraphic(graphic);

        editToolbar.activate(tool, graphic, options);

        if (graphic.geometry.type == "polygon") {
            self.drawToolsViewModel.viewModel.prototype.setCopyPolygon(true);
        }

        self.drawToolsViewModel.viewModel.prototype.setDeleteDraw(true);
    }

    EditWidgetViewModel.prototype.deactivateEdit = function (evt) {
        self.drawToolsViewModel.viewModel.prototype.setCopyPolygon(false);
        self.drawToolsViewModel.viewModel.prototype.setDeleteDraw(false);
    }

    EditWidgetViewModel.prototype.vertexMove = function (evt) {
        var self = this;

        var group = self.getGroupByClassId(evt.graphic.attributes.classe);

        console.log(evt.graphic.attributes);

        if (group) {
            var step = group.id - 1;
            var widthAttribute = evt.graphic.attributes.largura ? evt.graphic.attributes.largura : 0;

            self.validateGeometries(evt.graphic.geometry, evt.graphic.attributes.classe.toString(), step, widthAttribute, evt.graphic);
        }
    }

    EditWidgetViewModel.prototype.drawComplete = function (evt) {
        var self = this;

        drawToolbar.deactivate();

        window.globals.enableEditing = true;

        self.validateGeometries(evt.geometry, self.getSelectedClass().id, self.currentStep(), 0, null);
    }

    EditWidgetViewModel.prototype.validateGeometries = function (geometry, selectedClass, currentStep, widthAttribute, graphic) {
        //se for area protegida por app, ao termino de cada desenho da geometria a ferramenta deve enviar uma requisição(JSON) ao SIRIEMA que deve
        //valida-las, e como retorno do SISAMA além do OK o sistema enviará a APP gerada em torno dessas áreas e as mesmas devem ser adicionadas a
        //camada de visualização da aplicação.
        if (currentStep == 1) {

            var classesWithWidthAttribute = ["121", "122", "123", "124", "125"];

            if (classesWithWidthAttribute.indexOf(selectedClass) > -1 && widthAttribute === 0) {
                var onSubmit = function () {
                    var value = $("#widthAttribute").val();

                    if (parseInt(value) > 0) {
                        self.validateAPP(geometry, value, selectedClass, graphic);
                    } else {
                        return false;
                    }
                }

                var formEL = $('<form class="form-horizontal">');
                formEL.on('submit', onSubmit);

                bootbox.dialog({
                    closeButton: false,
                    title: "Classe " + selectedClass,
                    message: '<div class="row">  ' +
                    '<div class="col-md-12" style="padding-left: 0px"> ' +
                    '<form class="form-horizontal"> ' +
                    '<div class="form-group"> ' +
                    '<label class="col-md-7 control-label" for="name" style="padding-left: 0px">Informe a largura: </label> ' +
                    '<div class="col-md-5" style="padding-left: 0px"> ' +
                    '<input id="widthAttribute" name="name" type="text" placeholder="Largura (m)" class="form-control input-md"> ' +
                    '</div> ' +
                    '</div>' +
                    '</form> </div>  </div>',
                    buttons: {
                        main: {
                            label: "OK",
                            callback: onSubmit
                        }
                    }
                }).find("div.modal-dialog").addClass("modal-sm");
            } else {
                self.validateAPP(geometry, widthAttribute, selectedClass, graphic);
            }
        } else {
            if (geometry.type == "point" || geometry.type == "multipoint" || geometry.type == "line" || geometry.type == "polyline") {
                self.addGraphicToGraphicLayer(geometry, { "classe": selectedClass }, true);
            }
            else {
                if (esri.geometry.polygonSelfIntersecting(geometry)) {
                    bootbox.alert('Geometria inválida. Desenhe novamente.');
                    return;
                }

                self.checkOverlappingGeometries(geometry, selectedClass, graphic);
            }
        }
    }

    EditWidgetViewModel.prototype.validateAPP = function (geometry, widthAttribute, selectedClass, existingGraphic) {
        var converter = jsonConverter.esriConverter();

        var newGraphic = new esri.Graphic();
        newGraphic.setGeometry(esri.geometry.webMercatorToGeographic(geometry));
        newGraphic.setAttributes({ "classe": selectedClass, "largura": widthAttribute, "car": self.car.car });

        var feature = converter.toGeoJson(newGraphic.toJson());

        $.ajax({
            dataType: "json",
            contentType: "application/json; charset=utf-8",
            crossDomain: true,
            type: "POST",
            url: service_validateAPP,
            data: JSON.stringify(feature),
            success: function (response) {
                if (response) {
                    if (response.status == "ok") {
                        if (geometry.type == "point" || geometry.type == "multipoint" || geometry.type == "line" || geometry.type == "polyline") {
                            if (existingGraphic) {
                                existingGraphic.setAttributes({ "classe": selectedClass, "largura": widthAttribute });
                            } else {
                                self.addGraphicToGraphicLayer(geometry, { "classe": selectedClass, "largura": widthAttribute }, true);
                            }
                        }
                        else {
                            if (esri.geometry.polygonSelfIntersecting(geometry)) {
                                bootbox.alert('Geometria inválida. Desenhe novamente.');
                                return;
                            }

                            self.checkOverlappingGeometries(geometry, selectedClass, graphic, widthAttribute);
                        }

                        if (response.desenho) {
                            var converter = jsonConverter.geoJsonConverter();
                            var gcFeats = converter.toEsri(response.desenho);

                            for (i = 0; i < response.desenho.features.length; i++) {
                                //atribuir simbologia referente a classe

                                var lineSymbol = new esri.symbol.SimpleLineSymbol(esri.symbol.SimpleLineSymbol.STYLE_SOLID, new dojo.Color([255, 0, 0, 0]), 1);
                                var polySymbol = new esri.symbol.SimpleFillSymbol(esri.symbol.SimpleFillSymbol.STYLE_SOLID, lineSymbol, new dojo.Color([255, 0, 0, 0.2]));

                                var geom = esri.geometry.geographicToWebMercator(new esri.geometry.Polygon(gcFeats.features[i].geometry));
                                var graphic = new esri.Graphic(geom, polySymbol, { "classe": selectedClass, "largura": widthAttribute });

                                for (var j = 0; j < window.globals.graphicLayerAPP.graphics.length; j++) {
                                    var g = window.globals.graphicLayerAPP.graphics[j];
                                    if (g.attributes.classe == gcFeats.features[i].attributes.classe) {
                                        window.globals.graphicLayerAPP.remove(g);
                                    }
                                }

                                window.globals.graphicLayerAPP.add(graphic);
                            }
                        }
                    }
                    else {
                        bootbox.alert('Erro ao validar geometrias. Tente novamente mais tarde.');
                    }
                }
            },
            error: function (xhr, textStatus, errorThrown) {
                bootbox.alert(xhr.responseText);
            }
        });
    }

    EditWidgetViewModel.prototype.checkOverlappingGeometries = function (geometry, classId, graphic, widthAttribute) {
        var graphicLayer = window.globals.map.getLayer('graphicLayerClasse' + classId);

        geometry = new esri.geometry.fromJson(geometry.toJson());

        // Todos os polígonos de mesma classe que se sobrepõem devem ser unidos resultando em um único polígono.
        if (graphicLayer.graphics.length > 0) {
            var geometries = [];

            for (i = 0; i < graphicLayer.graphics.length; i++) {
                geometries.push(graphicLayer.graphics[i].geometry);
            }

            esriConfig.defaults.geometryService.intersect(geometries, geometry, function (geometryList) {
                var intersects = false;
                var geometriesToUnion = [geometry];

                for (i = 0; i < geometryList.length; i++) {
                    if (geometryList[i].rings.length > 0) {
                        intersects = true;
                        geometriesToUnion.push(geometries[i]);
                    }
                }

                if (!intersects) {
                    self.addGraphicToGraphicLayer(geometry, { "classe": classId }, true);
                }
                else {
                    esriConfig.defaults.geometryService.union(geometriesToUnion, function (unionGeometry) {
                        for (i = 0; i < graphicLayer.graphics.length; i++) {
                            for (j = 1; j < geometriesToUnion.length; j++) {
                                if (graphicLayer.graphics[i].geometry == geometriesToUnion[j]) {
                                    graphicLayer.remove(graphicLayer.graphics[i]);
                                }
                            }
                        }

                        self.addGraphicToGraphicLayer(unionGeometry, { "classe": classId }, true);
                    });
                }
            });
        }
        else {
            self.addGraphicToGraphicLayer(geometry, { "classe": classId, "largura": widthAttribute }, true);
        }
    }

    EditWidgetViewModel.prototype.addGraphicToGraphicLayer = function (geometry, attributes, activateEdit) {
        var color;

        $(window.globals.groups).each(function (_, grupo) {
            $(grupo.classe).each(function (_, classe) {
                if (classe.id == attributes.classe) {
                    color = classe.SymbolColor;
                }
            });
        });

        if (!color) {
            return;
        }

        var symbol;

        var lineSymbol = new esri.symbol.SimpleLineSymbol(esri.symbol.SimpleLineSymbol.STYLE_SOLID, new dojo.Color.fromHex(color), 3);

        if (geometry.type == "point" || geometry.type == "multipoint") {
            symbol = new esri.symbol.SimpleMarkerSymbol(esri.symbol.SimpleMarkerSymbol.STYLE_CIRCLE, 10, lineSymbol, new dojo.Color.fromHex(color));
        }
        else if (geometry.type == "line" || geometry.type == "polyline") {
            symbol = lineSymbol;
        }
        else {
            symbol = new esri.symbol.SimpleFillSymbol(esri.symbol.SimpleFillSymbol.STYLE_SOLID, lineSymbol, new dojo.Color([255, 255, 255, 0]));
        }

        var graphicLayer = window.globals.map.getLayer('graphicLayerClasse' + attributes.classe);

        var graphic = new esri.Graphic();
        graphic.setGeometry(geometry);
        graphic.symbol = symbol;
        graphic.setAttributes(attributes);
        graphicLayer.add(graphic);

        if (activateEdit) {
            self.activateEdit(graphic);
        }

        self.graphicChanged.notifySubscribers();
    }

    EditWidgetViewModel.prototype.loadStep1 = function () {
        var layerList = self.loadClassList("1");

        ko.utils.arrayPushAll(self.areaImovelList, layerList);
    }

    EditWidgetViewModel.prototype.loadStep2 = function () {
        var layerList = self.loadClassList("2");

        ko.utils.arrayPushAll(self.areaProtegidaList, layerList);
    }

    EditWidgetViewModel.prototype.loadStep3 = function () {
        var layerList = self.loadClassList("3");

        ko.utils.arrayPushAll(self.areaPreservacaoPermanenteList, layerList);
    }

    EditWidgetViewModel.prototype.loadStep4 = function () {
        var layerList = self.loadClassList("4");

        ko.utils.arrayPushAll(self.areaUsoRestritoList, layerList);
    }

    EditWidgetViewModel.prototype.loadStep5 = function () {
        var layerList = self.loadClassList("5");

        ko.utils.arrayPushAll(self.areaReservaLegalList, layerList);
    }

    EditWidgetViewModel.prototype.loadStep6 = function () {
        var layerList = self.loadClassList("6");

        ko.utils.arrayPushAll(self.areaExcedenteVegetacaoList, layerList);
    }
    EditWidgetViewModel.prototype.loadStep7 = function () {
        var layerList = self.loadClassList("7");

        ko.utils.arrayPushAll(self.areaRecomposicaoList, layerList);
    }

    EditWidgetViewModel.prototype.loadStep8 = function () {
        var layerList = self.loadClassList("8");

        ko.utils.arrayPushAll(self.areaConflitoList, layerList);
    }

    EditWidgetViewModel.prototype.loadClassList = function (groupId) {
        var layerList = [];

        $(window.globals.groups).each(function (_, group) {
            if (group.id == groupId || groupId == "0") {
                $(group.classe).each(function (_, classe) {
                    layerList.push(classe);
                });
            }
        });

        return layerList;
    }

    EditWidgetViewModel.prototype.getGroupByClassId = function (classId) {
        var group;

        $(window.globals.groups).each(function (_, g) {
            $(g.classe).each(function (_, classe) {
                if (classe.id == classId) {
                    group = g;
                    return false;
                }
            });
        });

        return group;
    }

    EditWidgetViewModel.prototype.getClassFromId = function (classId) {
        var classes = self.loadClassList("0");

        var retVal;

        $(classes).each(function (i, classe) {
            if (classe.id == classId) {
                retVal = classe;
                return false;
            }
            if (retVal)
                return false;
        });

        return retVal;
    }

    EditWidgetViewModel.prototype.getSelectedClass = function () {
        switch (self.currentStep()) {
            case 0:
                return self.selectedClassStep1();
                break;
            case 1:
                return self.selectedClassStep2();
                break;
            case 2:
                return self.selectedClassStep3();
                break;
            case 3:
                return self.selectedClassStep4();
                break;
            case 4:
                return self.selectedClassStep5();
                break;
            case 5:
                return self.selectedClassStep6();
                break;
            case 6:
                return self.selectedClassStep7();
                break;
            case 7:
                return self.selectedClassStep8();
                break;
            default:
                return self.selectedClassStep1();
                break;
        }
    }

    EditWidgetViewModel.prototype.sendGeometriesToSIRIEMA = function () {
        var converter = jsonConverter.esriConverter();

        var featureCollection = {
            type: "FeatureCollection",
            features: []
        }

        $(window.globals.groups).each(function (_, grupo) {
            $(grupo.classe).each(function (_, classe) {
                $(classe.graphiclayer.graphics).each(function (_, graphic) {
                    var geometry = esri.geometry.fromJson(graphic.geometry);

                    var newGraphic = new esri.Graphic();
                    newGraphic.setGeometry(esri.geometry.webMercatorToGeographic(geometry));
                    newGraphic.setAttributes(graphic.attributes);

                    var feature = converter.toGeoJson(newGraphic.toJson());
                    featureCollection.features.push(feature);
                });
            });
        });

        self.car.desenho = featureCollection;

        $.ajax({
            dataType: "json",
            contentType: "application/json; charset=utf-8",
            crossDomain: true,
            type: "POST",
            url: service_sendCAR,
            data: JSON.stringify(self.car),
            success: function (response) {
                if (response) {
                    if (response.status == "ok") {
                        self.drawToolsViewModel.viewModel.prototype.setDrawPoint(false);
                        self.drawToolsViewModel.viewModel.prototype.setDrawPolygon(false);
                        self.drawToolsViewModel.viewModel.prototype.setDrawLine(false);
                        self.drawToolsViewModel.viewModel.prototype.setCopyPolygon(false);
                        self.drawToolsViewModel.viewModel.prototype.setDeleteDraw(false);

                        self.selectedGraphic("");
                        editToolbar.deactivate();

                        self.currentStep(self.currentStep() + 1);

                        if (self.currentStep() <= (self.numberOfSteps.length - 1)) {
                            self.hideSteps();
                            self.steps[self.currentStep()].IsVisible(true);
                        } else {
                            self.currentStep(self.numberOfSteps.length - 1);
                        }

                        if (self.currentStep() == 1) {
                            self.loadStep2();
                        }
                        else if (self.currentStep() == 2) {
                            self.loadStep3();
                        }
                        else if (self.currentStep() == 3) {
                            self.loadStep4();
                        }
                        else if (self.currentStep() == 4) {
                            self.loadStep5();
                        }
                        else if (self.currentStep() == 5) {
                            self.loadStep6();
                        }
                        else if (self.currentStep() == 6) {
                            self.loadStep7();
                        }
                        else if (self.currentStep() == 7) {
                            console.log(self.currentStep())
                            self.loadStep8();
                        }
                    }
                    else {
                        var errors;
                        if (response.errors) {
                            errors = "<strong>Atenção! Para avançar é necessário corrigir o(s) seguinte(s) erro(s): </strong><br/><br/>";
                            if (response.errors.length > 1) {
                                errors += "<ul>";
                                $(response.errors).each(function (_, error) {
                                    errors += "<li>" + error + "</li>";
                                });
                                errors += "</ul>";
                            } else {
                                errors += response.errors[0];
                            }
                        }

                        bootbox.alert(errors);
                    }
                }
            },
            error: function (xhr, textStatus, errorThrown) {
                bootbox.alert(xhr.responseText);
            }
        });
    }

    // Return component definition
    return { viewModel: EditWidgetViewModel };
});
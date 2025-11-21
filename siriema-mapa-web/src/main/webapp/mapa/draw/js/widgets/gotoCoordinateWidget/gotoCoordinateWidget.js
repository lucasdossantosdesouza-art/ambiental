define([
    'dojo/text!widgets/gotoCoordinateWidget/gotoCoordinateWidget.html',
    "esri/tasks/GeometryService",
    "esri/tasks/ProjectParameters",

    "esri/config",
    "esri/SpatialReference"
], function (htmlString, GeometryService, ProjectParameters, esriConfig, SpatialReference) {

    function GotoCoordinateWidgetViewModel() {
        var self = this;

        var patterns = {
            latitude: /^-?(?:90(?:(?:\.0{1,6})?)|(?:[0-9]|[1-8][0-9])(?:(?:\.[0-9]{1,6})?))$/,
            longitude: /^-?(?:180(?:(?:\.0{1,6})?)|(?:[0-9]|[1-9][0-9]|1[1-7][0-9])(?:(?:\.[0-9]{1,6})?))$/,
        };

        this.latitude = ko.observable().extend({
            required: true,
            //pattern: {
            //    params: patterns.latitude
            //}
        });
        this.longitude = ko.observable().extend({
            required: true,
            //pattern: {
            //    params: patterns.longitude
            //}
        });

        this.x = ko.observable().extend({
            required: true
        });
        this.y = ko.observable().extend({
            required: true
        });
        this.zone = ko.observable().extend({
            required: true
        });

        this.enableFindLatLong = ko.computed(function() {
            if (self.latitude() && self.longitude() && self.latitude.isValid() && self.longitude.isValid())
                return true;
            else
                return false;
        });

        this.enableFindUTM = ko.computed(function () {
            if (self.x() && self.y() && self.zone() && self.x.isValid() && self.y.isValid() && self.zone.isValid())
                return true;
            else
                return false;
        });
    }

    GotoCoordinateWidgetViewModel.prototype.findLatLong = function () {
        window.globals.map.graphics.clear();

        var point = new esri.geometry.Point({ "x": this.longitude(), "y": this.latitude(), "spatialReference": new esri.SpatialReference(4326) });

        var symbol = new esri.symbol.PictureMarkerSymbol('http://images.clipartpanda.com/location-icon-vector-red-pin.svg', 50, 50);

        var graphic = new esri.Graphic(new esri.geometry.geographicToWebMercator(point), symbol);
        window.globals.map.graphics.add(graphic);

        window.globals.map.centerAndZoom(new esri.geometry.geographicToWebMercator(point), 15);
    }

    GotoCoordinateWidgetViewModel.prototype.findUTM = function () {
        var spatialReference = 0;

        if (this.zone() == "21") {
            spatialReference = 31981;
        } else if (this.zone() == "22") {
            spatialReference = 31982;
        }

        var mapPoint = [];
        //mapPoint[0] = new esri.geometry.Point(748491.183828626, 7735459.526997045, new SpatialReference({ wkid: 31981 }));
        mapPoint[0] = new esri.geometry.Point(this.x(), this.y(), new SpatialReference({ wkid: spatialReference }));
         
        var outSR = new SpatialReference(4674);

        var params = new ProjectParameters();
        params.geometries = mapPoint;
        params.outSR = outSR;

        esriConfig.defaults.geometryService.project(params, function callback(mp) {
            window.globals.map.graphics.clear();

            var point = new esri.geometry.geographicToWebMercator(mp[0]);

            var symbol = new esri.symbol.PictureMarkerSymbol('http://images.clipartpanda.com/location-icon-vector-red-pin.svg', 50, 50);

            var graphic = new esri.Graphic(point, symbol);
            window.globals.map.graphics.add(graphic);
            
            window.globals.map.centerAndZoom(point, 15);
        });

    }

    return { viewModel: GotoCoordinateWidgetViewModel, template: htmlString };
});
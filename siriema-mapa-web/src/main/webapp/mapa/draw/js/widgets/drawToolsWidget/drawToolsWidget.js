define(function () {

    var self;

    function DrawToolsWidgetViewModel() {
        self = this;

        self.canDrawPoint = ko.observable(false);
        self.canDrawPolygon = ko.observable(false);
        self.canDrawLine = ko.observable(false);
        self.canCopyPolygon = ko.observable(false);
        self.canDeleteDraw = ko.observable(false);

        if (self.editWidgetViewModel == null) {
            self.editWidgetViewModel = null;
        }
    }

    DrawToolsWidgetViewModel.prototype.setEditViewModel = function (vm) {
        this.editWidgetViewModel = vm;
    }

    DrawToolsWidgetViewModel.prototype.setDrawPoint = function (value) {
        self.canDrawPoint(value);
    }

    DrawToolsWidgetViewModel.prototype.setDrawPolygon = function (value) {
        self.canDrawPolygon(value);
    }

    DrawToolsWidgetViewModel.prototype.setDrawLine = function (value) {
        self.canDrawLine(value);
    }

    DrawToolsWidgetViewModel.prototype.setCopyPolygon = function (value) {
        self.canCopyPolygon(value);
    }

    DrawToolsWidgetViewModel.prototype.setDeleteDraw = function (value) {
        self.canDeleteDraw(value);
    }

    DrawToolsWidgetViewModel.prototype.drawPoint = function () {
        self.editWidgetViewModel.viewModel.prototype.activateDraw(esri.toolbars.Draw.POINT);
    }

    DrawToolsWidgetViewModel.prototype.drawPolygon = function () {
        self.editWidgetViewModel.viewModel.prototype.activateDraw(esri.toolbars.Draw.POLYGON);
    }

    DrawToolsWidgetViewModel.prototype.drawLine = function () {
        self.editWidgetViewModel.viewModel.prototype.activateDraw(esri.toolbars.Draw.POLYLINE);
    }

    DrawToolsWidgetViewModel.prototype.copyPolygon = function () {
        self.editWidgetViewModel.viewModel.prototype.copyPolygon();
    }

    DrawToolsWidgetViewModel.prototype.removeDraw = function () {
        self.editWidgetViewModel.viewModel.prototype.removeDraw();
    }

    // Return component definition
    return { viewModel: DrawToolsWidgetViewModel };
});
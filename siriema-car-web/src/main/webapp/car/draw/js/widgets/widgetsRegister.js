define(["widgets/editWidget/editWidget",
        "widgets/drawToolsWidget/drawToolsWidget"], function (editViewModel, drawToolsWidget) {
    return {
        initWidgets: function () {
            if (!ko.components.isRegistered('navigation-widget')) {
                ko.components.register('navigation-widget', { require: 'widgets/navigationWidget/navigationWidget' });
            }

            if (!ko.components.isRegistered('toc-widget')) {
                ko.components.register('toc-widget', { require: 'widgets/tocWidget/tocWidget' });
            }

            if (!ko.components.isRegistered('edit-widget')) {
                ko.components.register('edit-widget', {
                    viewModel: editViewModel,
                    template: { require: 'dojo/text!widgets/editWidget/editWidget.html' },
                });
            }

            if (!ko.components.isRegistered('drawtools-widget')) {
                ko.components.register('drawtools-widget', {
                    viewModel: drawToolsWidget,
                    template: { require: 'dojo/text!widgets/drawToolsWidget/drawToolsWidget.html' }
                });
            }

            editViewModel.viewModel.prototype.setDrawToolsViewModel(drawToolsWidget);
            drawToolsWidget.viewModel.prototype.setEditViewModel(editViewModel);

            if (!ko.components.isRegistered('measure-widget')) {
                ko.components.register('measure-widget', { require: 'widgets/measureWidget/measureWidget' });
            }

            if (!ko.components.isRegistered('basemap-widget')) {
                ko.components.register('basemap-widget', { require: 'widgets/basemapWidget/basemapWidget' });
            }

            if (!ko.components.isRegistered('baseareas-widget')) {
                ko.components.register('baseareas-widget', { require: 'widgets/baseareasWidget/baseareasWidget' });
            }

            if (!ko.components.isRegistered('gotocoordinate-widget')) {
                ko.components.register('gotocoordinate-widget', { require: 'widgets/gotoCoordinateWidget/gotoCoordinateWidget' });
            }

            if (!ko.components.isRegistered('editlegend-widget')) {
                ko.components.register('editlegend-widget', { require: 'widgets/editLegendWidget/editLegendWidget' });
            }

            ko.bindingHandlers.numericLatLong = {
				    init: function (element, valueAccessor) {
				        $(element).on("keydown", function (event) {
				            // Allow: backspace, delete, tab, escape, and enter
				            if (event.keyCode == 46 || event.keyCode == 8 || event.keyCode == 9 || event.keyCode == 27 || event.keyCode == 13 ||
				                // Allow: Ctrl+A
				                (event.keyCode == 65 && event.ctrlKey === true) || (event.keyCode == 86 && event.ctrlKey === true) ||
				                // Allow: .
				                (event.keyCode == 190 || event.keyCode == 110) ||
				                // Allow: + -
                                (event.keyCode == 107 || event.keyCode == 109 || event.keyCode == 189 || (event.keyCode == 187 && event.shiftKey === true)) ||
				                // Allow: home, end, left, right
				                (event.keyCode >= 35 && event.keyCode <= 39)) {
				                // let it happen, don't do anything
				                return;
				            }
				            else {
				                // Ensure that it is a number and stop the keypress
				                if (event.shiftKey || (event.keyCode < 48 || event.keyCode > 57) && (event.keyCode < 96 || event.keyCode > 105)) {
				                    event.preventDefault();
				                }
				            }
				        });
				    }
            };

            ko.applyBindings();
        }
    }
});
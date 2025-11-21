define([
    'dojo/text!widgets/navigationWidget/navigationWidget.html',
    'esri/toolbars/navigation'
], function (htmlString, Navigation) {

    function NavigationWidgetViewModel() {
        this.navToolbar = new Navigation(window.globals.map);
    }

    NavigationWidgetViewModel.prototype.enableZoomIn = function (vm, element) {
        this.toolChanged(element);

        this.navToolbar.activate(Navigation.ZOOM_IN);
    }

    NavigationWidgetViewModel.prototype.enableZoomOut = function (vm, element) {
        this.toolChanged(element);

        this.navToolbar.activate(Navigation.ZOOM_OUT);
    }

    NavigationWidgetViewModel.prototype.enablePan = function (vm, element) {
        this.toolChanged(element);

        this.navToolbar.activate(Navigation.PAN);
    }

    NavigationWidgetViewModel.prototype.toolChanged = function (element) {
        $(element.target.parentElement.parentElement).children("div").each(function () {
            $(this).removeClass("navigationToolActive");
        });

        $(element.target.parentElement).addClass("navigationToolActive");
    }

    return { viewModel: NavigationWidgetViewModel, template: htmlString };
});
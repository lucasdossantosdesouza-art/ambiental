// Recommended AMD module pattern for a Knockout component that:
//  - Can be referenced with just a single 'require' declaration
//  - Can be included in a bundle using the r.js optimizer
define(['dojo/text!widgets/measureWidget/measureWidget.html',
        'esri/dijit/Measurement',
        "dojo/dom"
], function (htmlString, Measurement, dom) {
    function MeasureWidgetViewModel(params) {
        this.loadWidget();
    }

    var counter, currentTitle;

    MeasureWidgetViewModel.prototype.loadWidget = function () {
        var self = this;

        var measurement = new Measurement({
            map: window.globals.map,
            defaultAreaUnit: esri.Units.HECTARES,
            defaultLengthUnit: esri.Units.METERS,
            defaultLocationUnit: esri.Units.DEGREE_MINUTE_SECONDS
        }, dom.byId("measurementDiv"));

        var measureMode = dojo.query(".esriButton .dijitButtonNode").some(function (node, index, arr) {
            $(node.childNodes[0]).click(self.toolChecked);
        });

        measurement.startup();

        counter = 0;
    }

    MeasureWidgetViewModel.prototype.toolChecked = function (evt) {
        if (evt.currentTarget.title != currentTitle) {
            currentTitle = evt.currentTarget.title;
            counter = 0;
        }

        counter++;

        if (counter % 2 == 0)
            window.globals.enableEditing = true;
        else
            window.globals.enableEditing = false;
    }


    // Return component definition
    return { viewModel: MeasureWidgetViewModel, template: htmlString };
});
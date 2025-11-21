define(['dojo/text!widgets/editLegendWidget/editLegendWidget.html'
], function (htmlString) {

    function EditLegendWidgetViewModel() {
        this.groups = ko.observableArray();

        this.loadClasses();
    }

    EditLegendWidgetViewModel.prototype.loadClasses = function () {
        var layerList = [];

        $(window.globals.groups).each(function (_, group) {
            layerList.push(group);
        });

        //ko.utils.arrayPushAll(this.groups, layerList);
    }

    // Return component definition
    return { viewModel: EditLegendWidgetViewModel, template: htmlString };
});
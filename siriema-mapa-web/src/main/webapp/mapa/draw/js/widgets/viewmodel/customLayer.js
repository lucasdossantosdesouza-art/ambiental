function CustomLayer(id, name, url, visible, fields, legend) {
    var self = this;

    self.id = ko.observable(id);
    self.name = ko.observable(name);
    self.url = ko.observable(url);
    self.visible = ko.observable(visible);
    self.fields = ko.observableArray(fields);

    self.legend = ko.observable(legend);
    self.legendUrl = ko.computed(function () {
        return self.legend() ? 'data:image/png;base64,' + self.legend().imageData : '';
    });
}
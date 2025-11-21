// host path regular expression
var pathRegex = new RegExp(/\/[^\/]+$/);
var locationPath = location.pathname.replace(pathRegex, '');

// Dojo Config
var dojoConfig = {
    async: true,
    parseOnLoad: false,
    packages: [
    {
        name: "libraries",
        location: "/mapa/draw/js/libs"
    },
    {
        name: "utils",
        location: "/mapa/draw/js/utils"
    },
    {
        name: "widgets",
        location: "/mapa/draw/js/widgets"
    },
    {
        name: "vm",
        location: "/mapa/draw/js/widgets/viewmodel"
    }]
};

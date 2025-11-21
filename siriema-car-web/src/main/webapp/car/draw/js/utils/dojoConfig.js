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
        location: "/car/draw/js/libs"
    },
    {
        name: "utils",
        location: "/car/draw/js/utils"
    },
    {
        name: "widgets",
        location: "/car/draw/js/widgets"
    },
    {
        name: "vm",
        location: "/car/draw/js/widgets/viewmodel"
    }]
};

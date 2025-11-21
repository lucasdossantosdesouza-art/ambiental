function onToggleClass(origin){
    var value = origin.source;
    var target;
    var aux;
    if(/aceitarDoc/.test(value)){
        aux = value.replace("aceitarDoc","recusarDoc");
        target = $("[id='"+aux+"']");
    } else {
        aux = value.replace("recusarDoc","aceitarDoc");
        target = $("[id='"+aux+"']");
    }
    value = $("[id='"+value+"']");
    value.toggleClass("doc-nao-selecionado", false);
    target.toggleClass("doc-nao-selecionado", true);
}


function onToggleAllClass(origin){
    var aceitar = $("[id*='aceitarDoc']");;
    var recusar = $("[id*='recusarDoc']");;
    if(origin == "aceitar"){
        aceitar.toggleClass("doc-nao-selecionado", false);
        recusar.toggleClass("doc-nao-selecionado", true);
    } else {
        aceitar.toggleClass("doc-nao-selecionado", true);
        recusar.toggleClass("doc-nao-selecionado", false);
    }
}
//RECUPERA OS VALORES DO COOKIE E SETA NA SELECT-MUTIPLE

var centro_informacao_id = "";
var centro_informacao_text = "";
var dCentroInformacao;
var div_CentroInformacao;

window.onload = function () {
    putdCentroInformacao();
};


function putdCentroInformacao() {
    if ((sessionStorage.getItem('dCentroInformacao') == undefined) || (sessionStorage.getItem('dCentroInformacao') == null) || (sessionStorage.getItem('dCentroInformacao') == '')) {
        var obj = document.getElementById('centroInformacao');
        sessionStorage.setItem('dCentroInformacao', obj.outerHTML );
    }

    if ((sessionStorage.getItem('div_centroInformacao') == undefined) || (sessionStorage.getItem('div_centroInformacao') == null) || (sessionStorage.getItem('div_centroInformacao') == '')) {
        var obj_div = document.getElementById('div_centroInformacao');
        sessionStorage.setItem('container', obj_div.outerHTML );
    }
}


function putNome(vlr) {
    sessionStorage.setItem('nome_on', vlr);
}
function putTipo(vlr) {
    sessionStorage.setItem('tipo_on', vlr);
}
function putPessoal(vlr) {
    sessionStorage.setItem('pessoal_on', vlr);
}
function putPrazo(vlr) {
    sessionStorage.setItem('prazo_on', vlr);
}
function putDescricao(vlr) {
    sessionStorage.setItem('descricao_on', vlr);
}


function putCentroInformacao(id, text) {
    centro_informacao_id = id;
    centro_informacao_text = text;
}


function recuperaCookie(){
    var a_all_cookies = getCookie("ckcentros").split( '|' );
    if (a_all_cookies != " "){
        var ck = '';
        var ck_name = '';
        var ck_value = '';
        dCentroInformacao = document.getElementById('centroInformacao');
        for ( i = 0; i < a_all_cookies.length; i++ ){
            ck = a_all_cookies[i].split( '#' );
            ck_name = ck[0];
            ck_value = ck[1];
            util.addOptionItem(dCentroInformacao,ck_name,ck_value,false);
        }
    }
}

//ADICIONA OS VALORES SELECIONADOS A SELECT-MUTIPLE E AO COOKIE
function addCentroInformacao(){
    //dCentroInformacao = document.getElementById('centroInformacao');

    var valor = getCookie("ckcentros");
    //inputCentroInformacao = document.getElementById('TreesearchCentroInformacao');
    //oCentroInformacao = document.getElementById('searchCentroInformacao');

    //if (oCentroInformacao.value == ""){
    if (centro_informacao_text == ""){
        util.WindowExclamation("Escolha um centro de informação para inserir.");
        return false;
    }

    //if (pesquisa_centro(oCentroInformacao.value) != false){
    if (pesquisa_centro(centro_informacao_text) != false){
        util.WindowExclamation("O centro de informação já foi inserido.");
        return false;
    }

    if (valor != " "){
        //valor = valor + "|"+inputCentroInformacao.value+"#"+oCentroInformacao.value;
        valor = valor + "|"+centro_informacao_id+"#"+centro_informacao_text;
    }else{
        //valor = inputCentroInformacao.value+"#"+oCentroInformacao.value;
        valor = centro_informacao_id+"#"+centro_informacao_text;
    }

    const htmlSelect = sessionStorage.getItem('dCentroInformacao');
    const temp = document.createElement('div');
    temp.innerHTML = htmlSelect;
    dCentroInformacao = temp.firstElementChild;

    setCookie("ckcentros",valor,1);
    util.addOptionItem(dCentroInformacao,centro_informacao_text,centro_informacao_id,false);

    const htmlContainer = sessionStorage.getItem('container');
    const tempContainer = document.createElement('div');
    tempContainer.innerHTML = htmlContainer;
    div_CentroInformacao = tempContainer.firstElementChild;
    div_CentroInformacao.innerHTML = dCentroInformacao.outerHTML

    sessionStorage.setItem('dCentroInformacao', dCentroInformacao.outerHTML);

    var id = sessionStorage.getItem('OId');
    if ((id != null) && (id != undefined)) {
        window.location.href = "../Etapa/Edit.jsp?OId=" + id;
    }
    else {
        id = sessionStorage.getItem('fluxoOId');
        window.location.href = "../Etapa/New.jsp?fluxoOId=" + id;
    }
    //window.location.href = "../Etapa/Edit.jsp?OId=26";

    atualizaCookie();
}

//REMOVE O CENTRO DE INFORMAÇÃO DO SELECT-MUTIPLE
function removeCentroInformacao(){
    dFonte = document.getElementById('centroInformacao');
    if (dFonte.length>0) {
        if (dFonte.selectedIndex>=0) {
            //xFWeb.openWindow(380,150,'DeleteCentroInformacao.jsp');
            const resposta = confirm("Confima a exclusão do registro?");

            if (resposta) {
                delCentroInformacao();
            }
        }else{
            util.WindowExclamation("Selecione um centro de informação para remover.");
        }
    }else{
        util.WindowExclamation("Não existem centros de informação associados para remover.");
    }
}

//PESQUISA O CENTRO DE INFORMAÇÃO PELO NOME
function pesquisa_centro(nome){
    //dCentroInformacao = document.getElementsByName('centroInformacao');
    const htmlSelect = sessionStorage.getItem('dCentroInformacao');
    const temp = document.createElement('div');
    temp.innerHTML = htmlSelect;
    dCentroInformacao = temp.firstElementChild;

    for (var o=0;o<dCentroInformacao.options.length;o++) {
        itemValue = dCentroInformacao.options.item(o).text;
        if (itemValue==nome) {
            return true;
        }
    }
    return false;
}

//SELECIONA TODOS OS CAMPOS DO SELECT MULTIPLE
function selecionaCentros(){
    const htmlSelect = sessionStorage.getItem('dCentroInformacao');
    const temp = document.createElement('div');
    temp.innerHTML = htmlSelect;
    dCentroInformacao = temp.firstElementChild;

    for (var o=0;o<dCentroInformacao.options.length;o++) {
        dCentroInformacao.options.item(o).selected = true;
    }
    return false;
}

//ATUALIZAÇÃO DO COOKIE
function atualizaCookie(){
    var ck_nome = " ";
    var ck_value = " ";
    var ck = " ";
    var novo_valor = " ";
    var valor = getCookie("ckcentros").split( ',' );

    for ( i = 0; i < valor.length; i++ ){
        ck = valor[i].split( '#' );
        ck_name = ck[0];
        ck_value = ck[1];
        if (pesquisa_centro(ck_name) == false){
            if (novo_valor == " "){
                novo_valor = ck_name+"#"+ck_value;
            }else{
                novo_valor = novo_valor + "|"+ck_name+"#"+ck_value;
            }

        }
    }
    setCookie("ckcentros",novo_valor,1);
}

//REMOVE O CENTRO DE INFORMAÇÃO DO SELECT-MUTIPLE
function delCentroInformacao(){

    dCentroInformacao = document.getElementById('centroInformacao');

    //while(dCentroInformacao.selectedIndex!=-1){
    dCentroInformacao[dCentroInformacao.selectedIndex]=null;
    //}
    atualizaCookie();

    var obj = document.getElementById('centroInformacao');
    sessionStorage.setItem('dCentroInformacao', obj.outerHTML );

    return true;
}

//VERIFICA SE AO MENOS UM ITEM FOI ADICIONADO AO CAMPO CENTRO DE INFORMAÇÃO
function validaCentros(){
    dCentroInformacao = document.getElementById('centroInformacao');
    if (dCentroInformacao.options.length > 0) {
        return true;
    }else{
        util.WindowExclamation("Informe pelo menos um Centro de Informação.");
        return false;
    }
}
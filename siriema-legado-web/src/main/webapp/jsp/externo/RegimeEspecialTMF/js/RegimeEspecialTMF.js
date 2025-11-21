// VALIDA SE OS CAMPOS OBRIGATÓRIOS FORAM PREENCHIDOS E CHAMA A PÁGINA DE CONFIRMAÇÃO
function salvar(){
    var frm = document.all['frmFacadeSolicitarRegimeEspecial'];
    var periodo = document.getElementById('periodoRegimeEspecial').value;
    if(Validation.isValid(frm)){
        xFWeb.openWindow(380,150,'ConfirmarSolicitacao.jsp?periodoRegimeEspecial='+periodo);
    }
}



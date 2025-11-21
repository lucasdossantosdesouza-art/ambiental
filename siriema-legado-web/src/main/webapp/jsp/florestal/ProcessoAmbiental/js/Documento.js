
function changeDataDocumento(valor){

    if (valor == '0') {
        document.getElementById("dataRecebimentoTR").style.display = "none";
        document.getElementById("documentoTR").style.display = "none";

    } else {
        document.getElementById("dataRecebimentoTR").style.display = "table-row";
        document.getElementById("documentoTR").style.display = "table-row";
    }
}

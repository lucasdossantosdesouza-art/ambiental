var wss;
var $urlWebSocket;
var $idDocumento = "DocumentoAssinadoDigitalmente.pdf";
var $cpfCnpj;
var $variosDocs;
var $pdfs;
var $index;
var $totalArquivos;
var countDocs;

var signature_reason = "Assinado digitalmente SGI";
var signature_location = "SGI";

function disconnectServer() {
    if (wss) {
        wss.close();
    }
    $pdfs = undefined;
    wss = undefined;
    $variosDocs = true;
    $index = undefined;
    $totalArquivos = undefined;
    $cpfCnpj = undefined;
    countDocs = undefined;
    PF('ajaxDialogAssinadorDigital').hide();
}

function connectToServer(event) {
    wss = new WebSocket($urlWebSocket);
    wss.onopen = onOpen;
    wss.onmessage = receberMensagem;
    wss.onerror = onError;
    wss.onclose = onClose;
}

function onOpen(e) {
    console.log('siriema.assinaturaDigital.conexaoEstabelecida');
    countDocs = 0;
    enviarDigital();// esta chamada invoca o metodo backend que cria os pdfs, caso os pdfs ja estiverem criados deletar esta linha
}

function onClose(e) {
    if(wss != null && wss.readyState == wss.OPEN) {
        disconnectServer();
    }

    //loga no console o codigo de fechamento da conexão com o websocket
    console.log('Onclose called ' + e);
    console.log('code is ' + e.code);
    console.log('reason is ' + e.reason);
    console.log('wasClean  is ' + e.wasClean);

}

function onError(evt) {
    PF('ajaxDialogAssinadorDigital').hide();
    alert('Não foi possível carregar assinador.');
    //em caso de erro no websocket, exibe mensagem erro na tela
    disconnectServer();
}

function receberArquivosSGIAPI(cpf) {
    var json = "#{statusBean.size}";
    if($('#pdfStr').val()){
        $pdfs = JSON.parse($('#pdfStr').val());
    }

    if (cpf != null && cpf != "") {
        $cpfCnpj = cpf.replace(/[^\d]/g, "");
    } else{
        $cpfCnpj = null;
    }

    if ($pdfs && $pdfs.length > 0) {
        $totalArquivos = $pdfs.length;
        $index = 0;
        $variosDocs = true;
        if (wss == null || (wss != null && wss.readyState != wss.OPEN)) {
            connectToServer();
        } else {
            enviarMensagem();
        }
    } else {
        disconnectServer();
    }
}

//converter byte array em string base 64
function _arrayBufferToBase64(buffer) {
    var binary = '';
    var bytes = new Uint8Array(buffer);
    var len = bytes.byteLength;
    for (var i = 0; i < len; i++) {
        binary += String.fromCharCode(bytes[ i ]);
    }
    return window.btoa(binary);
}

// Enviar mensagem para o programa de assinatura digital através do websocket
//ASSINAR
function enviarMensagem(evt) {
    if (wss != null && wss.readyState == wss.OPEN) {
        countDocs++;

        var assinaturaObject = {};
        var pdfToSign = null;

        if( "PORTARIA" == $pdfs[$index].tipoDocumentoAssinaturaDigital ){
            pdfToSign = $pdfs[$index].assinaturaDigitalPortariaOutorga.arquivoLicenca
        } else {
            pdfToSign = $pdfs[$index].assinaturaDigitalLicenca.arquivoLicenca
        }


        $index++;
        $variosDocs = $pdfs.length > $index;

        // Campos obrigatórios
        assinaturaObject.identificador = $idDocumento;
        assinaturaObject.byteBase64 = _arrayBufferToBase64(pdfToSign);
        assinaturaObject.reason = signature_reason;
        assinaturaObject.location = signature_location;

        // Campos opcionais
        if ($cpfCnpj != null && $cpfCnpj != "") {
            assinaturaObject.cpfCnpj = $cpfCnpj;
        }
        //Trocado de Lugar com o CodAutenticação em RodapeImpressaoOficio.java (só que o posicionamento que o assinador considera é invertida, da direita para esquerda)
        assinaturaObject.posX = "202.5";
        assinaturaObject.posY = "62.9";
        assinaturaObject.angulo = "90.0";

        wss.send(JSON.stringify(assinaturaObject));
        console.log("Message sended!");
    }
}

// Recebe mensagem do programa de assinatura digital através do websocket
function receberMensagem(evt) {
    console.log("Message received!");
    // Obter a msg, objeto JSON com os dados retornados do websocket
    var msg = JSON.parse(evt.data); // native API
    var falhaAoAssinar = validarMensagem(msg);
    if (!falhaAoAssinar) {
        $pdfs[$index - 1].base64 = msg.byteBase64;
        if ($variosDocs) {
            enviarMensagem(evt);
        } else {
            //usado para testar assinador
            // criarLinkPdf();

            $.ajax({
                url:'/rest/assinadordigital/updateDocumento',
                type:'POST',
                contentType: "application/json; charset=utf-8",
                dataType: "json",
                async: false,
                data: JSON.stringify({"pdfs": $pdfs}),
                success: function (data, status, jqXHR) {
                    if (countDocs < $totalArquivos) {
                        // Se countDocs for menor que totalArquivos significa que ainda existem lotes para serem processados.
                        // chama novamente o método que cria os pdfs do proximo lote
                        enviarDigital();
                    } else {
                        // finalizado o processamento dos pdfs
                        PF('ajaxDialogAssinadorDigital').hide();
                        alert('Registros assinados com sucesso.');
                        disconnectServer();
                        atualizaMinhaPauta();
                    }
                },
                error: function (jqXHR, status) {
                    disconnectServer();
                    PF('ajaxDialogAssinadorDigital').hide();
                    alert('Ocorreu um erro inesperado. Favor contactar o administrador do sistema.');
                }
            });
        }

    } else {
        PF('ajaxDialogAssinadorDigital').hide();
        disconnectServer();
        alert(falhaAoAssinar);
    }
}

function criarLinkPdf(){
    var link = document.createElement('a');
    link.innerHTML = 'Download PDF file';
    for (var i = 0; i < $pdfs.length; i++) {
        link.href = 'data:application/octet-stream;base64,' + $pdfs[i].base64;
        link.download = 'file'+ i +'.pdf';
        document.body.appendChild(link);
    }
}

function validarMensagem(msg) {
    if (msg.sucesso) {
        return null;
    } else {
        debugger;
        if (!msg.certificadoSelecionado) {
            return "Selecione um certificado";
        } else if (!msg.cpfCnpjValido) {
            return "Atenção! O token utilizado não corresponde com seus dados. " +
                "Os documentos só poderão ser assinados quando a pessoa do token e a logada forem as mesmas. " +
                "Por favor, faça o login com o mesmo CPF do token";
        } else {
            return "Erro ao conectar token.";
        }
    }
}

jQuery(document).ready(function () {
    $urlWebSocket = "wss://assinadordigital.ms.gov.br:8025/assdigital"
});
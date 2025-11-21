<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<%@ taglib prefix="xfweb" uri="/xFWeb.tld"%>
<%@ taglib prefix="ui" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Ambiental</title>
    <meta http-equiv="X-UA-Compatible" content="IE=edge" />
    <meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
    <meta name="version" content="${initParam.SIRIEMA_VERSION}" />
    <meta name="revision" content="${initParam.SIRIEMA_REVISION}" />
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/resources/960gs/master.css" />
    <link rel="stylesheet" href="http://ajax.googleapis.com/ajax/libs/jqueryui/1.7.2/themes/base/jquery-ui.css" type="text/css" />
    <noscript>
        <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/resources/960gs/mobile.min.css" />
    </noscript>
    <script type="text/javascript" src="https://ajax.googleapis.com/ajax/libs/jquery/1.7.1/jquery.min.js" ></script>
    <script type="text/javascript" src="https://ajax.googleapis.com/ajax/libs/jqueryui/1.8.16/jquery-ui.min.js" ></script>
    <script type="text/javascript" src="${pageContext.request.contextPath}/resources/js/jquery.maskedinput.min.js" ></script>
    <script type="text/javascript">
        var height_main;
        $(document).ready(function() {
            height_main = $('#main').height();
            montaCampos();
            $("#login").focus();

            $("#login").keypress(function(event) {
                if (event.which == 13) {
                    event.preventDefault();
                    $("#password").focus();
                }
            });

            $("#password").keypress(function(event) {
                if (event.which == 13) {
                    event.preventDefault();
                    $("#submit").click();
                }
            });

            $("#tipo").change(function() {
                $('#login').val("");
                montaCampos();
            })

            $("#submit").click(function() {
                xFWeb.formSubmit('UserLogin');
            });

            verifica_browser();
        });

        function montaCampos(){
            $('#login').unmask();
            $("#liTipoIdentificacaoEstrangeira").hide();
            $("#main").height(height_main);
            $("#tipoIdentificacaoEstrangeira").removeAttr("required");
            $("#login").focus();

            if($('#tipo').val() == "0"){ //CPF
                $("#login").mask("999.999.999-99");
                $("#label").text("CPF");
            }
            else if($('#tipo').val() == "1"){ //PASSAPORTE
                $("#label").text("Passaporte");
            }
            else if($('#tipo').val() == "2"){ //CNPJ
                $("#login").mask("99.999.999/9999-99");
                $("#label").text("CNPJ");
            }
            else if($('#tipo').val() == "3"){ //IDENTIFICAÇÃO ESTRANGEIRA
                $("#label").text("Identificação Estrangeira");
                $("#liTipoIdentificacaoEstrangeira").show();
                $("#main").height(height_main + 30);
                $("#tipoIdentificacaoEstrangeira").focus();
                if (navigator.appName == 'Microsoft Internet Explorer'){
                    document.getElementById('tipoIdentificacaoEstrangeira').required = '';
                }else{
                    document.getElementById('tipoIdentificacaoEstrangeira').setAttribute("required","");
                }
            }
        }

        function verifica_browser(){
            if (navigator.appName == 'Microsoft Internet Explorer'){
                var ok = true;
                var msg_erro = null;
                //Verificando Modo de Documento
                if(document.documentMode < 8){
                    msg_erro = "Seu navegador parece estar utilizando um<br />Modo de Documento não suportado.<br />O sistema AMBIENTAL está homologado apenas para o navegador<br />Internet Explorer 8.0 ou superior.<br />Por favor, altere sua configuração.";
                }else{
                    //Verificando Modo do Navegador
                    var versao = getInternetExplorerVersion();
                    if(versao == "IE-compatibility")
                        msg_erro = "Seu navegador parece estar utilizando o modo de compatibilidade.<br/>Por favor, altere sua configuração para o modo de navegação nativo.";

                    if(versao == "IE-earlier")
                        msg_erro = "O sistema está homologado apenas para o navegador<br/>Internet Explorer 8.0 ou superior.";

                }
                //Adicionando mensagem de erro
                if(msg_erro != null){
                    $("#fieldset_login").hide();
                    $("#texto-login").html(msg_erro);
                    $("#texto-login").css('color','red');
                    $("#texto-login").css('text-align','center');
                }
            }
        }

        function getInternetExplorerVersion() {

            var uaString = navigator.userAgent;

            var version = uaString.match(/MSIE (\d+)/) || [""];
            var trident = uaString.match(/Trident\/(\d+)/) || [""];

            if (parseInt(trident[1]) >= 4) {
                if (parseInt(version[1]) >= 8) {
                    mode = "IE"+version;
                } else {
                    mode = "IE-compatibility";
                }
            } else {
                mode = "IE-earlier";
            }

            return mode;
        }
    </script>

    <!-- Global site tag (gtag.js) - Google Analytics -->
    <script async src="https://www.googletagmanager.com/gtag/js?id=UA-137151954-1"></script>
    <script>
        window.dataLayer = window.dataLayer || [];
        function gtag(){dataLayer.push(arguments);}
        gtag('js', new Date());

        gtag('config', 'UA-137151954-1');
    </script>

    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/resources/css/login.css" />
</head>

<body>
<%
    if (!session.isNew() && session.getAttribute("XFWEB_ORIGIN") == null) {
        session.invalidate();

%>
<script type="application/javascript">
    window.close();
</script>
<%
    }
    else {
        if (!session.isNew() && session.getAttribute("XFWEB_MESSAGE") == null) {
            session.invalidate();
        }
    }
%>
<xfweb:template authentication="false" >
    <xfweb:xfaces name="template.script" />
    <%--<div id="paddingB"></div>--%>

    <div id="main" >
        <%--<div id="lateral-e" ></div>--%>

        <div id="box" >
            <img id="logo-siriema" src="${pageContext.request.contextPath}/resources/img/ambiental.png" />
            <p id="texto-login">Utilize as informações de seu usuário para acessar o sistema.</p>

            <xfweb:form model="User" controller="cLogin" facade="UserLogin" destiny="default.xhtml" >
                <fieldset style="margin:0;" id="fieldset_login" >
                    <ul style="margin:0;" >
                        <li>
                            <label>Tipo de Identificação</label>
                            <xfweb:field name="tipoIdentificacao" type="select-one" >
                                <xfweb:attribute name="validationmsg" value="Informe o tipo de identificação." />
                                <xfweb:attribute name="mask" value="SELECTED" />
                                <xfweb:attribute name="required" value="no" />
                                <xfweb:attribute name="id" value="tipo" />
                                <xfweb:attributes-options>
                                    <xfweb:option value="0" text="CPF" />
                                    <xfweb:option value="1" text="PASSAPORTE" />
                                    <xfweb:option value="2" text="CNPJ" />
                                    <xfweb:option value="3" text="ID. ESTRANGEIRA" />
                                </xfweb:attributes-options>
                            </xfweb:field>
                        </li>
                        <li id="liTipoIdentificacaoEstrangeira" style="display:none">
                            <label>Tipo de Identificação Estrangeira</label>
                            <xfweb:field name="tipoIdentificacaoEstrangeira" type="text" >
                                <xfweb:attribute name="validationmsg" value="Informe o tipo de identificação estrangeira de acesso." />
                                <xfweb:attribute name="mask" value="TEXT" />
                                <xfweb:attribute name="required" value="yes" />
                                <xfweb:attribute name="size" value="20" />
                                <xfweb:attribute name="maxlength" value="20" />
                                <xfweb:attribute name="id" value="tipoIdentificacaoEstrangeira" />
                            </xfweb:field>
                        </li>
                        <li>
                            <label id="label">CPF</label>
                            <xfweb:field name="documento" type="text" >
                                <xfweb:attribute name="validationmsg" value="Informe o login de acesso." />
                                <xfweb:attribute name="mask" value="TEXT" />
                                <xfweb:attribute name="required" value="yes" />
                                <xfweb:attribute name="size" value="20" />
                                <xfweb:attribute name="maxlength" value="20" />
                                <xfweb:attribute name="id" value="login" />
                            </xfweb:field>
                        </li>
                        <li>
                            <label>Senha</label>
                            <xfweb:field name="Password" type="password" >
                                <xfweb:attribute name="validationmsg" value="Informe a senha de acesso." />
                                <xfweb:attribute name="mask" value="TEXT" />
                                <xfweb:attribute name="required" value="yes" />
                                <xfweb:attribute name="size" value="20" />
                                <xfweb:attribute name="maxlength" value="20" />
                                <xfweb:attribute name="id" value="password" />
                            </xfweb:field>
                        </li>
                        <li class="btnLogin" >
                            <a id="submit" class="button" ><span>Entrar</span></a>
                        </li>
                    </ul>
                </fieldset>
            </xfweb:form>

        </div><!-- box -->
        <%--<div id="lateral-d" ></div>--%>
    </div><!-- main -->

    <%--<div id="footer" >--%>
        <%--<div id="logo-sgi" ></div>--%>
    <%--</div>--%>
    <div id="loading" style="display:none; text-align:center" title="Carregando..." >
        <img id="progressbar" src="${pageContext.request.contextPath}/resources/img/ajax_bar.gif" />
    </div>
</xfweb:template>
</body>
</html>
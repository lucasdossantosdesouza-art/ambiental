<%@ page import="br.com.nexen.florestal.model.PessoaProcesso" %>
<%@ page import="br.com.nexen.florestal.model.Processo" %>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ taglib prefix="c_rt" uri="http://java.sun.com/jstl/core_rt" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
    <html>
    <%
        Integer pkPessoaProcesso = new Integer(request.getParameter("OId"));
        PessoaProcesso pessoaProcesso = PessoaProcesso.findByPrimaryKey(pkPessoaProcesso);
        Processo processo = pessoaProcesso.getProcesso();
    %>

    <c_rt:set var="processo" scope="page" value="<%=processo %>"/>
    <head>
        <title>Arquivo Processo</title>
        <style>BODY {
            border: 0;
            margin: 0;
            cursor: default;
        }</style>
        <xfweb:xfaces name="template.head"/>
        <script language="JavaScript" type="text/javascript"
                src="${pageContext.request.contextPath }/jsp/js/jquery-1.4.min.js"></script>
        <script language="JavaScript" type="text/javascript"
                src="${pageContext.request.contextPath }/jsp/js/ajaxfileupload.js"></script>
    </head>
    <script language="JavaScript">
        function setFocus() {
            window.focus();
        }

        window.onblur = setFocus;
    </script>
    <body bgcolor="#FFFFFF" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">

    <script>
        function ajaxFileUpload() {
            //dados do envio
            var dados = {
                XFWEB_FACADE: 'FacadeZipProcesso',
                XFWEB_OID: '${processo.pkProcesso}',
                XFWEB_MOD_ID: '${ModId}',
                XFWEB_MODEL: 'DocumentoProcesso',
                XFWEB_DESTINY: 'Etapa4.jsp',
                XFWEB_ORIGIN: 'Etapa3.jsp'
            };

            //upload no modo ajax
            $.ajaxFileUpload
            (
                {
                    url: '/servlet/xuploadcontroller',
                    secureuri: false,
                    dataType: 'json',
                    data: dados,
                    beforeSend: function () {
                        //alert('send');
                    },
                    complete: function () {

                    },
                    success: function (data, status) {
                        window.open(data.content, '_blank', 'scrollbars=false, resizable=true, scrollbars=no, status=no');

                    },
                    error: function (data, status, e) {
                        //alert(data);
                    }
                }
            );
            return false;
        }

    </script>
    <xfweb:form model="Processo" facade="FacadeZipProcesso" destiny="core/CloseWindow.jsp">
        <table class="plainbox" width="100%" border="0" cellspacing="0" cellpadding="0" height="100%" id="tblMain">
            <tr>
                <td colspan="2" height="1" bgcolor="gray"></td>
            </tr>
            <tr>
                <td colspan="2" height="1" bgcolor="white"></td>
            </tr>
            <tr>
                <td width=100>
                    <div align=center><img
                            src="${pageContext.request.contextPath}/jsp/core/theme/Default/sysDialogImages/Question.svg"
                            width='64' height='64'></div>
                </td>
                <td style=" padding-right: 12px;">Deseja baixar o arquivo do Processo: <b>
                    <strong>
                        <c_rt:choose>
                            <c_rt:when test="${processo != null && processo.numero != null}">
                                <c_rt:out value="${processo.numero}"/>
                            </c_rt:when>
                            <c_rt:otherwise>
                                <c_rt:out value="--"/>
                            </c_rt:otherwise>
                        </c_rt:choose>
                    </strong></b>?
                </td>
            </tr>
            <tr valign="middle">
                <td style="border-top:1px gray solid" colspan="2" height="45"
                    >
                    <table border="0" cellspacing="0" cellpadding="0" align="center">
                        <tr>
                            <td>
                                <table border="0" cellspacing="0" cellpadding="0" align="left">
                                    <tr onselectstart="return false" onclick="return ajaxFileUpload();"
                                        onMouseDown="switchpress(event.toElement)"
                                        onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)"
                                        onMouseUp="switchoff(event.toElement)">

                                        <td><img
                                                src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif"
                                                width="12" height="26"></td>
                                        <td class="cursortext"

                                            width="35" align="center"><span><nobr>Sim </nobr></span></td>

                                        <td><img
                                                src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif"
                                                width="18" height="26"></td>
                                    </tr>
                                </table>
                                <table border="0" cellspacing="0" cellpadding="0" align="left">
                                    <tr onselectstart="return false" onClick="javascript:window.close();"
                                        onMouseDown="switchpress(event.toElement)"
                                        onMouseOver="switchon(event.toElement)" onMouseOut="switchoff(event.toElement)"
                                        onMouseUp="switchoff(event.toElement)">

                                        <td><img
                                                src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_left.gif"
                                                width="12" height="26"></td>
                                        <td class="cursortext"

                                            width="35" align="center"><span><nobr>Não </nobr></span></td>

                                        <td><img
                                                src="${pageContext.request.contextPath}/jsp/core/theme/Default/Buttons/button_right.gif"
                                                width="18" height="26"></td>
                                    </tr>
                                </table>
                            </td>
                        </tr>
                    </table>
                </td>
            </tr>
        </table>
    </xfweb:form>
    </body>
    </html>
</xfweb:template>

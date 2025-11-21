<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="java.util.*, br.com.nexen.florestal.model.*,java.util.Date,java.util.Calendar, org.apache.commons.lang.*  " %>
<%@ include file="/jsp/core/theme/Default/themeINI.jsp" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c"%>

<script type="text/javascript">
	function desabilitarCampos(){
		for(i=0; i<document.forms[0].elements.length; i++){
			if(document.forms[0].elements[i].type!="hidden"){
				document.forms[0].elements[i].disabled=true;
			}
		}
	}
	function voltar(){
		if(document.getElementById('XFWEB_MESSAGE')!=null && document.getElementById('XFWEB_MESSAGE').value!=null &&
				document.getElementById('XFWEB_MESSAGE')!=''){
			history.go(-2);
		} else {
            if( window.localStorage && !localStorage.getItem('backEtapa4') ){
                localStorage['backEtapa4'] = true;
            }
            if(${not empty mensagemDeErro && mensagemDeErro == true}){
                window.history.go(-(window.history.length - 3));
            } else{
                history.back();
            }
		}
	}
</script>

<xfweb:template>
<html>
<head>
	<title>Confirmação dos dados</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style> 
	<xfweb:xfaces name="template.head"/>
</head>
<body bgcolor="#FFFFFF" text="#000000" background="<%=request.getContextPath()%>/jsp/core/theme/Default/body_fill.gif" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<xfweb:form model="Processo" facade="FacadeInsertProcesso" destiny="externo/Processo/SolicitacaoDone.jsp">
<!-- MENU -->
<table id=toolbar cellspacing="0">
	<tr>
		<td>
			<table cellspacing="0">
				<tr>
					<td>
					  <xfweb:xfaces name="menu.button">
					  	<xfweb:attribute name="name" value="btnVoltar"/>
						<xfweb:attribute name="caption" value="Voltar"/>
						<xfweb:attribute name="description" value="Voltar 2ª Etapa"/>			
						<xfweb:attribute name="icon" value="icon_circle_triangle_left.svg"/>
						<xfweb:attribute name="action" value="voltar()"/>
					  </xfweb:xfaces>
		  			</td>
		  		</tr>
			</table>
		</td>
	</tr>
</table>
<!-- / MENU -->

<!-- TABs -->
<table width="100%" border="0" cellspacing="0" cellpadding="0">
  <tr> 
    <td colspan="3"><img src="<%=request.getContextPath()%>/jsp/core/theme/Default/pix.gif" height="5"></td>
  </tr>
  <tr> 
    <td width="10">&nbsp;</td>
    <td> 
		<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
			<tr> 
				<td align="left" nowrap background="<%=request.getContextPath()%>/jsp/core/theme/Default/Tabs/tab_top_background_runner.gif"> 
					<table width="194" border="0" align="left" cellpadding="0" cellspacing="0" class="tabData">
						<tr onClick="xFWeb.Tab(this,'tabDados',1)" id="tabAba_1"> 
							<td width="3%"><img src="<%=request.getContextPath()%>/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
							<td width="91%" align="center"> 3ª Etapa </td>
							<td width="3%"><img src="<%=request.getContextPath()%>/jsp/core/theme/Default/pix.gif" height="24" width="16"></td>
						</tr>
					</table>
				</td>
			</tr>
		</table>
      <table class="tabrunner" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <%-- <td background="<%=request.getContextPath()%>/jsp/core/theme/Default/Tabs/tabrunner.gif" height="7" colspan="3"></td> --%>
        </tr>
      </table>
      <table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr> 
          <%-- <td background="<%=request.getContextPath()%>/jsp/core/theme/Default/dg_bottom_shadow.gif" height="4"></td></td> --%>
        </tr>
      </table></td>
    <td width="10">&nbsp;</td>
  </tr>
</table>
<!-- / TABs -->	

<!-- DIV TAB -->
<div id="tabDados_1" class="tabDataDiv">
    <table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr> 
			<td width="10">&nbsp;</td>
			<td><table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td> 
							<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
										<tr> 
											<td width="16%" nowrap> <div align="right">Requerente:&nbsp;</div></td>
											<td style="font-weight:bold" colspan="2">&nbsp;
												<c:out value="${sessionScope.reqProcesso.pessoa.nomePessoa}"></c:out>
											</td>
										</tr>
								
								<tr> 
									<td width="16%" nowrap> <div align="right">Tipo de empreendimento:&nbsp;</div></td>
									<td style="font-weight:bold" colspan="2">&nbsp;
										<c:out value="${sessionScope.processo.empreendimento.tipoEmpreendimento.nome}"></c:out>
									</td>
								</tr>
								
								<tr> 
									<td width="16%" nowrap> <div align="right">Tipo de processo:&nbsp;</div></td>
									<td style="font-weight:bold" colspan="2">&nbsp;
										<c:out value="${sessionScope.processo.tipoProcesso.nome}"></c:out>
									</td>
								</tr>
								
								<tr> 
									<td width="16%" nowrap> <div align="right">Empreendimento:&nbsp;</div></td>
									<td style="font-weight:bold">&nbsp;
										<c:out value="${sessionScope.processo.empreendimento.nome}"></c:out>
									</td>
								</tr>
								
								<c:if test="${not empty sessionScope.participantesProcesso}">
									<tr> 
										<td width="16%" nowrap valign="top"> <div align="right" >Participantes do processo:&nbsp;</div></td>
										<td style="font-weight: bold" colspan="2"><c:forEach items="${sessionScope.participantesProcesso}" var="item" >&nbsp; <c:out value="${item}"></c:out><br></c:forEach></td>
									</tr>
								</c:if>
								<tr> 
									<td width="16%" nowrap> <div align="right">Responsável pelo Cadastro:&nbsp;</div></td>
									<td style="font-weight:bold" colspan="2">&nbsp;
										<c:out value="${sessionScope.processo.pessoa.nomePessoa}"></c:out>
									</td>
								</tr>
								<tr>
								  <td colspan="3">&nbsp;</td>
								</tr>
								<tr>
								  <td colspan="3" align="center">
									<xfweb:xfaces name="menu.submit">
										<xfweb:attribute name="name" value="btnSalvar"/>
										<xfweb:attribute name="caption" value="Confirmar"/>
										<xfweb:attribute name="description" value="Confirmar os dados do processo"/>			
										<xfweb:attribute name="icon"  value="icon_save.svg"/>
									</xfweb:xfaces>
								  </td>
								</tr>
								<tr>
								  <td colspan="3">&nbsp;</td>
								</tr>
							</table>
						</td>
					</tr>	
				</table>
			</td>
			<td width="10">&nbsp;</td>
		</tr>
	</table>
</div>
<!-- / DIV TAB -->
</xfweb:form>
<!-- SELECIONA O PRIMEIRO TAB -->
<script language="JavaScript">
	xFWeb.Tab('tabAba','tabDados',1);
	desabilitarCampos();
</script>
<!-- / SELECIONA O PRIMEIRO TAB -->
</body>
</html>
</xfweb:template>

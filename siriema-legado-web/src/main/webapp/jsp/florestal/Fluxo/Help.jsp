<%@ page contentType="text/html; charset=iso-8859-1" language="java" import="java.sql.*" errorPage="" %>
<%@ page import="br.com.nexen.intranet.model.*,java.util.*,br.com.nexen.xfweb.util.*" %>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
<xfweb:security module="#1077" action="VIEW" notification="yes">
<HTML>
<head>
	<title> Ajuda / Sobre o Workflow Designer </title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style>	
	<xfweb:xfaces name="template.head"/>
</head>
<body background="../../core/theme/Default/body_white.gif" text="#000000"  style="cursor:default;  margin:0px;" scroll=no leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">

<!-- MENU -->
<table id=toolbar cellspacing="0">
	<tr>
		<td>
			<table cellspacing="0">
				<tr>
	
					<td>
					  <xfweb:xfaces name="menu.button">
						<xfweb:attribute name="name" value="btnRefresh"/>
						<xfweb:attribute name="caption" value="Atualizar"/>
						<xfweb:attribute name="description" value="Atualizar Página"/>			
						<xfweb:attribute name="action" value="xFWeb.refreshPage()"/>			
						<xfweb:attribute name="icon"  value="icon_update.svg"/>
					  </xfweb:xfaces>
					</td>					
					<td>
					  <xfweb:xfaces name="menu.button">
					  	<xfweb:attribute name="name" value="btnClose"/>
						<xfweb:attribute name="caption" value="Fechar"/>
						<xfweb:attribute name="description" value="Fechar WorkflowDesigner"/>			
						<xfweb:attribute name="action" value="window.close()"/>			
						<xfweb:attribute name="icon"  value="icon_close.svg"/>
					  </xfweb:xfaces>
					</td>
				</tr>
			</table>
		</td>
	</tr>
</table>
<!-- / MENU -->

<table height="72" cellpadding="0" cellspacing="0" border="0" width="100%" class="tblHeader">
<tr>
<td height="36" background="../../core/theme/Default/bg_title_submodule.gif" valign="middle" width="100%"><span class="titleSubModule">&nbsp;&nbsp;&nbsp;Ajuda / Sobre o Workflow Designer </span></td>
</tr>
</table>
<table width="100%"  border="0" cellspacing="5" cellpadding="5">
  <tr>
    <td><table width="100%" border="0" cellspacing="0" cellpadding="0">
      <tr>
        <td colspan="2" nowrap><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/ModIcons/DiscussionGroups.gif" width="20" height="20" align="absmiddle"> <strong>Dicas para Cria&ccedil;&atilde;o de Fluxo</strong></td>
      </tr>
      <tr>
        <td width="25"> <p>&nbsp;</p>          </td>
        <td><p>Os objetos representam Status do Fluxo. Para fazer associa&ccedil;&otilde;es entre Status clique em um dos vertices do Status de origem e, com bot&atilde;o do mouse pressionado, arraste o cursor at&eacute; o Status de destino. </p>
          <ol>
            <li>A cria&ccedil;&atilde;o ou edi&ccedil;&atilde;o de um status inativam o fluxo. </li>
            <li>Para valid&aacute;-lo clique em Salvar Fluxo. </li>
            <li>Um Fluxo s&oacute; poder&aacute; ser validado quando tiver um In&iacute;cio e pelo menos um Final. </li>
            <li>Para apagar uma associa&ccedil;&atilde;o clique na seta vermelha.</li>
          </ol></td>
      </tr>
      <tr>
        <td colspan="2"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" height="10"></td>
      </tr>
    </table></td>
  </tr>
</table>
</xfweb:security>
</xfweb:template>


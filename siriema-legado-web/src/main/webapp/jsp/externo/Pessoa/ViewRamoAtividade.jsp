<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c_rt" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*" %>

<xfweb:template>
<c_rt:set var="pessoa" scope="page" value="${sessionScope['FLORESTAL.PESSOA']}"/>

<xfweb:method name="items" method="RamoAtividade.findAll" pagesize="10">
	<xfweb:filter name="fkPessoa" value="${pessoa.pkPessoa}"/>
</xfweb:method>

<HTML>
<head>
	<title> Ramo de Atividades </title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style>	
	<xfweb:xfaces name="template.head"/>
</head>
<body background="../../core/theme/Default/body_white.gif" text="#000000"  style="cursor:default;  margin:0px;" scroll=no leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">

<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
	<tr>
		<td height="4"></td>
	</tr>
</table>

<table width="98%" border="0" cellspacing="0" cellpadding="0" align="center">


	<tr>
		<td height="4">
<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr>
            <td><table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
                <tr>
                  <td>

<!-- CABEÇALHO LISTAGEM -->
<table id=ListHeader border=0 cellspacing=0 cellpadding=0 width="100%">
  <tr> 
	<td width="100%" nowrap>
		<xfweb:xfaces name="grid.header">
			<xfweb:attribute name="search" value="items"/>				
			<xfweb:attribute name="caption" value="Nome"/>					
		</xfweb:xfaces>
	</td>
  </tr>

</table>
<!-- / CABEÇALHO LISTAGEM -->

<!-- REGISTROS -->	
  <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
  <xfweb:method-result method="items">
    <tr class="line" height="20" onClick="selectLine(this,'items')" id="LN-<xfweb:objectAttribute name="pkRamoAtividade"/>"> 
      <td width="99%" nowrap><nobr><xfweb:objectAttribute name="nomeCompleto"/></nobr></td>
    </tr>
	<tr>
		<td height="1" width="100%" class="separatorLine"></td>
	</tr>
  </xfweb:method-result> 
  </table>  
<!-- / REGISTROS -->

<!-- SEM REGISTRO -->
    <xfweb:method-no-result method="items">
	  <TABLE border=0 cellpadding=0 cellspacing=0 width=100%>
		<TR>
			<TD align="center" height="50" width="100%">
				N&atilde;o existem itens cadastrados.
			</TD>
		</TR>
	  </table>
    </xfweb:method-no-result>			
<!-- / SEM REGISTRO -->		

<!-- RODAPÉ -->
<xfweb:method-pagination method="items" caption="registro(s)"/>
<!-- / RODAPÉ -->
						</div>
					</td>
                </tr>
              </table></td>
         </tr>
 </table>
 	</td>
	</tr>
</table>
</body>
</HTML>
</xfweb:template>
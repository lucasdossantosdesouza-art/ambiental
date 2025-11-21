<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<%@ page import="br.com.nexen.florestal.model.*,java.util.*,br.com.nexen.xfweb.util.*"%>
<xfweb:template>


<HTML>
<head>
	<title> Pol&iacute;gono Im&oacute;vel</title>
	<style>BODY { border: 0; margin: 0; cursor: default; }</style>	
	<xfweb:xfaces name="template.head"/>
</head>

<%List imoveis = (List) session.getAttribute("imoveis");%>

<script language="JavaScript">
	var OId = "";
	LeftPosition = (screen.width) ? (screen.width-400)/2 : 0;
	TopPosition = (screen.height) ? (screen.height-200)/2 : 0;
	function recuperaIdLinha(campo){
		OId = campo.id;
	}
	function abrePopup(){
		if(OId == ""){
			util.WindowExclamation("Selecione algum item!");
		}else{
			window.open('${pageContext.request.contextPath}/jsp/florestal/EmpreendimentoImovel/Delete.jsp?Indice='+OId, '' ,'scrollbars=no ,width=400, height=200 top='+TopPosition+' left='+LeftPosition+', center=0');
			OId = "";
		}
	}
</script>

<body   text="#000000"  style="cursor:default;  margin:0px;" scroll=no leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">

<table width="97%" border="0" cellspacing="0" cellpadding="0" align="center">
	<tr>
		<td height="4">
<!-- MENU SUB MÓDULO -->
 <table id=toolbar cellspacing=0 style="height:20px">
	<tbody>
		<tr>
			<td><table cellspacing=0 style="height:20px">
				<tbody>
					<tr onselectstart="return false">
						<td><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/pix.gif" width="3" height="1"></td>
						<td><xfweb:xfaces name="menu.button">
							<xfweb:attribute name="name" value="btnNew"/>
							<xfweb:attribute name="caption" value="Adicionar Imóvel"/>
							<xfweb:attribute name="description" value="Novo Imóvel"/>
							<xfweb:attribute name="action" value="xFWeb.openWindow(500,160,'${pageContext.request.contextPath}/jsp/florestal/EmpreendimentoImovel/New.jsp');"/>
							<xfweb:attribute name="icon" value="icon_new.svg"/>
						  </xfweb:xfaces>
						</td>
						<td><xfweb:xfaces name="menu.button">
							<xfweb:attribute name="name" value="btnDelete"/>
							<xfweb:attribute name="caption" value="Excluir"/>
							<xfweb:attribute name="description" value="Excluir Imóvel"/>
							<xfweb:attribute name="action" value="abrePopup()"/>
							<xfweb:attribute name="icon" value="icon_disable.svg"/>
						  </xfweb:xfaces>
						</td>
                    </tr>
                </tbody>
            </table></td>
         </tr>
   </tbody>
</table>
<!-- / MENU SUB MÓDULO -->
	</td>
	</tr>

	<tr>
		<td height="4">
<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr>
            <td><table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
                <tr>
                  <td>
				  
				  <!-- CABEÇALHO LISTAGEM -->
                    <table id=ListHeader border=0 cellspacing=0 cellpadding=0>
					<tr>
					  <td width="68%" nowrap><xfweb:xfaces name="grid.header">
						  <xfweb:attribute name="search" value="items"/>
						  <xfweb:attribute name="caption" value="Im&oacute;vel"/>
						</xfweb:xfaces>
					  </td>
					  <td width="32%" nowrap><xfweb:xfaces name="grid.header">
						  <xfweb:attribute name="search" value="items"/>
						  <xfweb:attribute name="caption" value="Papel"/>
						</xfweb:xfaces>
					  </td>
					</tr>
                    </table>
                    <!-- / CABEÇALHO LISTAGEM -->
					
					
					  
					  <!-- REGISTROS -->
					  <div style="height:230px;overflow-x:auto;background:#FFFFFF;"> 
					  <%if( imoveis != null && !imoveis.isEmpty() ){ %>
					    <div style="height:235px;overflow-y:scroll;background:#FFFFFF;" border="1">
						  <table class="List" border="0" width="100%" cellspacing="0" cellpadding="0">
							<% for (ListIterator iter = imoveis.listIterator(); iter.hasNext();) {
								EmpreendimentoImovel empreendimentoImovel = (EmpreendimentoImovel)iter.next();
							%>
							
							<tr class="line" height="20" onClick="selectLine(this,'<%=iter.nextIndex()%>'); recuperaIdLinha(this);" id="LN-<%=iter.nextIndex()%>"> 
								<td width="70%" nowrap><nobr><%=empreendimentoImovel.getImovel().getNome()%></nobr></td>
								<td width="30%" nowrap><nobr><% 
								if (empreendimentoImovel.getPapelEmpreendimentoImovel() != null){ 
									out.print(empreendimentoImovel.getPapelEmpreendimentoImovel().getNome());
								}else{
									out.print(" -- ");
								}
								%></nobr></td>
							</tr>

							<tr>
								<td height="1" width="100%" colspan="2" class="separatorLine"></td>
							</tr>

						  <%}%> 
						  </table> 
						 </div>
						<!-- / REGISTROS -->

						<!-- SEM REGISTRO -->
						<% }else{%>
						  <table border="0" cellpadding=0 cellspacing=0 width=100% valign="middle">
							<tr height="201">
							  <TD align="center" width="100%"> N&atilde;o existem registros associados. </TD>
							</tr>
						  </table>
						<%}%>
						<!-- / SEM REGISTRO -->
					  </div>

					<!-- RODAPÉ -->
					<table width="100%" height="1" border="0" cellspacing="0" cellpadding="0" style="border-top:1px gray solid">
						<tr> 
							<td> 
								<table id=toolbar cellspacing="0" width="100%" border="0">
									<tr> 
										<td align="center">&nbsp;</td>
									</tr>
								</table>
							</td>
						</tr>
					</table>
					<!-- / RODAPÉ -->	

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


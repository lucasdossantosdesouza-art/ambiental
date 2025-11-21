<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>
<%@ page import="br.com.nexen.florestal.model.*,br.com.nexen.xfweb.util.XContext" %>
<%@ include file="../../core/theme/Default/themeINI.jsp" %>
<xfweb:template>
	<xfweb:xfaces name="template.head"/>
<% 
	Integer pkPais = Pais.findByName("BRASIL").getPkPais();
	Pessoa pessoa = (Pessoa) request.getSession(true).getAttribute("FLORESTAL.PESSOA");

	String estado = "";
	String municipio = "";
	String municipioComarca = "";
	String estadoComarca = "";

	if (request.getParameter("OId") != null){
		Imovel imovel = Imovel.findByPrimaryKey(new Integer(request.getParameter("OId")));
		estado = (imovel.getEstado() != null?imovel.getEstado().getPkEstado().toString():"");
		municipio = (imovel.getMunicipio() != null?imovel.getMunicipio().getPkMunicipio().toString():"");
		municipioComarca = (imovel.getComarca() != null?imovel.getComarca().getPkMunicipio().toString():"");
		estadoComarca = (imovel.getComarca() != null && imovel.getComarca().getEstado() != null?imovel.getComarca().getEstado().getPkEstado().toString():"");
	}
%>

<xfweb:method name="itemsEstado" method="Estado.findAll" sort="nome" pagesize="9999">
	<xfweb:filter name="pais.pkPais" value="<%=pkPais%>" criteria="=="/>		
</xfweb:method>

<html>
<head>
<title></title>
    <style>
BODY { border: 0; margin: 0; cursor: default; }
	</style>
	<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">

	<script>
		//** CARREGA OS COMBOS DE ESTADO E MUNICIPIO
		function carregaCombo(divName,frameName){
			document.getElementById(divName).innerHTML = document.getElementById(frameName).contentWindow.document.getElementById('divCombo').innerHTML;
		}
	</script>

</head>

<body>

<xfweb:form model="Imovel" facade="FacadeGerarTCC" destiny="core/CloseWindow.jsp">

						
		<table style="background:#eeeeee;border-left:1pt gray solid;border-right:1pt gray solid;border-bottom:1pt gray solid;border-top:1pt gray solid;" width="100%" border="0" cellspacing="0" cellpadding="0" align="left">

				<tr> 
					<td width="16%" nowrap colspan="6" style="padding:6px 6px 6px 6px;"> <div align="center"><b>Atualize os dados do Imóvel</b></div></td>
				</tr> 
				<tr> 
					<td width="16%" nowrap> <div align="right">Nome do Imóvel&nbsp;</div></td>
					<td>&nbsp; 	
						<xfweb:field name="nome" type="text"> 
							<xfweb:attribute name="validationmsg" value="Informe a denominação do Imóvel registrada na matrícula."/>
							<xfweb:attribute name="mask" value="TEXT"/>
							<xfweb:attribute name="required" value="yes"/>
							<xfweb:attribute name="maxlength" value="50"/>
							<xfweb:attribute name="size" value="50"/>
							<xfweb:attribute name="id" value="nome"/>
							<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
						</xfweb:field> 
					</td>
				</tr>

				<tr> 
					<td width="16%" nowrap> <div align="right">&Aacute;rea Total Real&nbsp;</div></td>
					<td>&nbsp; 	
						<xfweb:field name="areaTotal" type="text"> 
							<xfweb:attribute name="validationmsg" value="Informe a Área Total levantada do Imóvel (ha)."/>
							<xfweb:attribute name="mask" value="FOURDECIMAL"/>
							<xfweb:attribute name="required" value="yes"/>
							<xfweb:attribute name="maxlength" value="16"/>
							<xfweb:attribute name="size" value="14"/>
							<xfweb:attribute name="id" value="areaTotal"/>
							<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
						</xfweb:field> 
					</td>
				</tr>


				<tr> 
					<td width="16%" nowrap> <div align="right">Pa&iacute;s&nbsp;</div></td>

					<td style="padding: 3px 1px 1px 3px">
						<xfweb:field name="fkPais" type="hidden" load="no"> 
							<xfweb:attribute name="value" value="<%=pkPais.toString()%>"/>
							<xfweb:attribute name="id" value="fkPais"/>
						</xfweb:field>
						<b>&nbsp;BRASIL</b>
					</td>
				</tr>

				<tr id="displayComboEstado" style="display:block;">
					<td width="16%" nowrap ><div align="right">Estado&nbsp;</div></td>
					<td>
						<div id="divEstado" style="padding:2px 5px 1px 6px;"></div>						
					</td>
				</tr>
				
				<tr id="displayComboMun" style="display:block;"> 
					<td width="16%" nowrap> <div align="right">Município&nbsp;</div></td>
					<td>
						<div id="divMunicipio" style="padding:1px 5px 1px 6px;"></div>				
					</td>
				</tr>

				<iframe src="../../florestal/Pais/combo-estado.jsp?fkPais=<%=pkPais.toString()%>"  frameborder="0" width="500" height="100" id="iframeEstado" style="display:none"></iframe>
				<iframe src="../../florestal/Pais/combo-municipio.jsp" frameborder="0" width="500" height="100" id="iframeMunicipio" style="display:none"></iframe>

				<tr> 
					<td width="16%" nowrap> <div align="right">CCIR/INCRA&nbsp;</div></td>
					<td>&nbsp; 	
						<xfweb:field name="ccirIncra" type="text"> 
							<xfweb:attribute name="validationmsg" value="Informe o CCIR/INCRA"/>
							<xfweb:attribute name="mask" value="TEXT"/>
							<xfweb:attribute name="required" value="yes"/>
							<xfweb:attribute name="maxlength" value="25"/>
							<xfweb:attribute name="size" value="14"/>
							<xfweb:attribute name="id" value="ccirIncra"/>
							<xfweb:attribute name="onkeyup" value="upperCase(this);"/>
						</xfweb:field> 
					</td>
				</tr>


				<tr> 
					<td width="16%" nowrap> <div align="right"> Ramo de Atividade Principal&nbsp;</div></td>
					<td>&nbsp;		
					    <xfweb:field name="searchRamoAtividade" type="arvore-ramoatividade" active="no" load="no"> 
							<xfweb:attribute name="validationmsg" value="Informe a principal atividade economica desenvolvida no imóvel."/>
						<%if(request.getParameter("OId")!=null && !request.getParameter("OId").equals("")){%>
							<xfweb:attribute name="text" value="FORM.ramoAtividade.nomeCompleto"/>
							<xfweb:attribute name="value" value="FORM.ramoAtividade.pkRamoAtividade"/>
						<%}%>
							<xfweb:attribute name="id" value="searchRamoAtividade"/>
							<xfweb:attribute name="size" value="70"/>
							<xfweb:attribute name="required" value="yes"/>
                        </xfweb:field>
					</td>
				</tr>

		</table>

</xfweb:form>
<script>
	<%="document.all['iframeEstado'].src='../Pais/combo-estado.jsp?fkPais="+pkPais+"&fkEstado="+estado+"';"%>
	<%="document.all['iframeMunicipio'].src='../Pais/combo-municipio.jsp?fkEstado="+estado+"&fkMunicipio="+municipio+"';"%>
</script>
</body>
</html>
</xfweb:template>
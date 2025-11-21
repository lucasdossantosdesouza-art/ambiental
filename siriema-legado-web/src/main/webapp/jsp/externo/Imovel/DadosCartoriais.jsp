<%
	Integer fkPais = (Pais.findByName("BRASIL")).getPkPais();
%>

<xfweb:method name="itemsEstado" method="Estado.findAll" sort="nome" pagesize="9999">
	<xfweb:filter name="pais.pkPais" value="<%=fkPais %>" criteria="=="/>		
</xfweb:method>


<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr> 
		<td width="10">&nbsp;</td>
		<td>
			<table class="tabbox" width="100%" border="0" cellspacing="0" cellpadding="12" align="center">
				<tr>
					<td> 
						
			<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">		
				
				<tr>
					<td width="16%" nowrap> <div align="right">Tipo do Cartório&nbsp;</div></td>
					<td>&nbsp; 	  	                 		
						<xfweb:field name="tipoCartorio" type="select-one"> 
							<xfweb:attribute name="validationmsg" value="Informe o tipo de cartório em que o imóvel foi registrado"/>
							<xfweb:attribute name="mask" value="SELECTED"/>
							<xfweb:attribute name="required" value="yes"/>
							<xfweb:attribute name="optiontitle" value=""/>
							<xfweb:attributes-options>	
								<xfweb:option value="0" text="CARTÓRIO DE TÍTULOS, NOTAS E DOCUMENTOS"/>
								<xfweb:option value="1" text="CARTÓRIO DE REGISTRO DE IMÓVEIS E HIPOTECAS"/>
							</xfweb:attributes-options>
						</xfweb:field> 
					</td>
				</tr>

				<tr> 
				  <td width="16%" nowrap> <div align="right"> Nome do Cart&oacute;rio&nbsp;</div></td>
				  <td>&nbsp;
						<xfweb:field name="cartorio" type="text"> 
						  <xfweb:attribute name="validationmsg" value="Informe o Cartório da Escritura do Imóvel."/>
						  <xfweb:attribute name="mask" value="TEXT"/>
						  <xfweb:attribute name="required" value="yes"/>
						  <xfweb:attribute name="maxlength" value="50"/>
						  <xfweb:attribute name="size" value="48"/>
						  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
						</xfweb:field> 
				  </td>
				</tr>
				
				<tr>
					<td width="16%" nowrap ><div align="right">Estado da Comarca&nbsp;</div></td>
					<td>&nbsp;
						<xfweb:field name="comarca.estado.pkEstado" type="select-one" active="no" >
							<xfweb:attribute name="validationmsg" value="Informe o estado da comarca"/>
							<xfweb:attribute name="mask" value="SELECTED"/>
							<xfweb:attribute name="required" value="yes"/>
							<xfweb:attribute name="id" value="estadoComarca"/>
							<xfweb:attribute name="value" value="${param.fkComarca}"/>
							<xfweb:attribute name="onchange" value="document.all['iframeComarca'].src='../Imovel/combo-comarca.jsp?fkEstadoComarca='+this[this.selectedIndex].value;"/>
							<xfweb:attribute name="optiontitle" value=""/>
							<xfweb:attributes-method method="itemsEstado" text="nome" value="pkEstado"/>
						</xfweb:field>					
					</td>
				</tr>

				<iframe src="../Imovel/combo-comarca.jsp" frameborder="0" width="500" height="100" id="iframeComarca" style="display:none"></iframe>

				<tr id="displayComboCom" style="display:block;"> 
					<td width="16%" nowrap> <div align="right">Munic&iacute;pio da Comarca&nbsp;</div></td>
					<td>
						<div id="divComarca" style="padding:1px 5px 1px 6px;"></div>				
					</td>
				</tr>

				<tr> 
				  <td width="16%" nowrap> <div align="right">Matr&iacute;cula/Registro&nbsp;</div></td>
				  <td>&nbsp; 				  	                 		
						<xfweb:field name="numero" type="text"> 
						  <xfweb:attribute name="validationmsg" value="Informe o Número da Matrícula/Registro do Imóvel."/>
						  <xfweb:attribute name="mask" value="TEXT"/>
						  <xfweb:attribute name="required" value="yes"/>
						  <xfweb:attribute name="maxlength" value="25"/>
						  <xfweb:attribute name="size" value="14"/>
						  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
						</xfweb:field> 
				  </td>
				</tr>

				<tr> 
				  <td width="16%" nowrap> <div align="right">Livro&nbsp;</div></td>
				  <td>&nbsp; 	
						<xfweb:field name="livro" type="text"> 
						  <xfweb:attribute name="validationmsg" value="Informe o Livro da Matrícula/Registro do Imóvel."/>
						  <xfweb:attribute name="mask" value="TEXT"/>
						  <xfweb:attribute name="required" value="yes"/>
						  <xfweb:attribute name="maxlength" value="15"/>
						  <xfweb:attribute name="size" value="6"/>
						  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
						</xfweb:field> 
				  </td>
				</tr>
			   
			   	<tr> 
				  <td width="16%" nowrap> <div align="right">Folha&nbsp;</div></td>
				  <td>&nbsp; 
						<xfweb:field name="folha" type="text"> 
						  <xfweb:attribute name="validationmsg" value="Informe a Folha do Livro da Matrícula/Registro do Imóvel."/>
						  <xfweb:attribute name="mask" value="TEXT"/>
						  <xfweb:attribute name="required" value="yes"/>
						  <xfweb:attribute name="maxlength" value="15"/>
						  <xfweb:attribute name="size" value="6"/>
						  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
						</xfweb:field> 	   
				  </td>
				</tr>

				<tr> 
				  <td width="16%" nowrap> <div align="right">&Aacute;rea Total Documentada (ha)&nbsp;</div></td>
				  <td>&nbsp; 	
						<xfweb:field name="areaTotalDocumentada" type="text"> 
						  <xfweb:attribute name="validationmsg" value="Informe a Área Total Documentada do Imóvel (ha)."/>
						  <xfweb:attribute name="mask" value="FOURDECIMAL"/>
						  <xfweb:attribute name="required" value="yes"/>
						  <xfweb:attribute name="maxlength" value="16"/>
						  <xfweb:attribute name="size" value="14"/>
						  <xfweb:attribute name="onkeyup" value="upperCase(this);"/>
						</xfweb:field> 
				  </td>
				</tr>

			  </table>
			</td>
		</tr>	
			</table>
			<table class="tabshadow" width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr><%--<td background="../../core/theme/Default/dg_bottom_shadow.gif" height="4"></td>--%></tr>
			</table>
		</td>
		<td width="10">&nbsp;</td>
	</tr>
</table>

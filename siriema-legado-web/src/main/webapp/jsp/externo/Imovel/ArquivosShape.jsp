<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td width="10">&nbsp;</td>
		<td>
		<table class="tabbox" width="100%" border="0" cellspacing="0"
			cellpadding="12" align="center">
			<tr>
				<td>

				<table width="100%" border="0" cellspacing="0" cellpadding="0"
					align="left">
				
		<tr> 
                      <td width="16%" nowrap> <div align="right">Arquivo Shape do Imóvel&nbsp; <font color="#124d80"><b>.shp</font></div></td>
                      <td>&nbsp; 
				  	                 		
						<xfweb:field name="shapeFileSHP" type="file"> 
                          <xfweb:attribute name="validationmsg" value="Informe o Arquivo Shape .shp do Perímetro"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
						  <xfweb:attribute name="id" value="shapeFileSHP" />
                          <xfweb:attribute name="maxlength" value="100"/>
                          <xfweb:attribute name="size" value="50"/>
                          <xfweb:attribute name="class" value="formulario_input"/>
                        </xfweb:field>
                        <c:if test='${not empty  modelForm.shapeFileSHP}'>
							<a href="${modelForm.shapeFileSHP}"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/arrow_down.gif" alt="Baixar Arquivo" height="10" width="10" border="0"/></a>
						</c:if>
					  </td>
                    </tr>
				

                    <tr> 
                      <td width="16%" nowrap> <div align="right">Arquivo Shape do Imóvel&nbsp; <font color="#124d80"><b>.dbf</font></div></td>
                      <td>&nbsp; 
				  	                 		
						<xfweb:field name="shapeFileDBF" type="file"> 
                          <xfweb:attribute name="validationmsg" value="Informe o Arquivo Shape .dbf do Perímetro"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
						  <xfweb:attribute name="id" value="shapeFileDBF" />
                          <xfweb:attribute name="maxlength" value="100"/>
                          <xfweb:attribute name="size" value="50"/>
                          <xfweb:attribute name="class" value="formulario_input"/>
                        </xfweb:field>
                        <c:if test='${not empty  modelForm.shapeFileDBF}'>
							<a href="${modelForm.shapeFileDBF}"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/arrow_down.gif" alt="Baixar Arquivo" height="10" width="10" border="0"/></a>
						</c:if>
					  </td>
                    </tr>
                    
                    <tr> 
                      <td width="16%" nowrap> <div align="right">Arquivo Shape do Imóvel&nbsp; <font color="#124d80"><b>.shx</font></div></td>
                      <td>&nbsp; 
				  	                 		
						<xfweb:field name="shapeFileSHX" type="file"> 
                          <xfweb:attribute name="validationmsg" value="Informe o Arquivo Shape .shx do Perímetro"/>
                          <xfweb:attribute name="mask" value="TEXT"/>
                          <xfweb:attribute name="required" value="no"/>
						  <xfweb:attribute name="id" value="shapeFileDBF" />
                          <xfweb:attribute name="maxlength" value="100"/>
                          <xfweb:attribute name="size" value="50"/>
                          <xfweb:attribute name="showbuttons" value="no"/>
                          <xfweb:attribute name="class" value="formulario_input"/>
                        </xfweb:field>
					    <c:if test='${not empty  modelForm.shapeFileSHX}'>
							<a href="${modelForm.shapeFileSHX}"><img src="${pageContext.request.contextPath}/jsp/core/theme/Default/Icons/arrow_down.gif" alt="Baixar Arquivo" height="10" width="10" border="0"/></a>
						</c:if>
					  </td>
                    </tr>


				<tr> 
				  <td width="16%" nowrap> <div align="right">Proje&ccedil;&atilde;o&nbsp;</div></td>
				  <td>&nbsp; 		
					<xfweb:field name="projecao.pkProjecao" type="select-one"> 
					  <xfweb:attribute name="optiontitle" value=""/>
					  <xfweb:attribute name="validationmsg" value="Informe a Projeção Utilizada nos Arquivos Shape."/>
					  <xfweb:attribute name="mask" value="TEXT"/>
					  <xfweb:attribute name="required" value="no"/>
					  <xfweb:attribute name="id" value="projecao.pkProjecao"/>
					  <xfweb:attributes-model method="Projecao.findAll" text="nome" value="pkProjecao"/>
					</xfweb:field> 
				  </td>
				</tr>
				

				</table>
				</td>
			</tr>
		</table>
		<table class="tabshadow" width="100%" border="0" cellspacing="0"
			cellpadding="0" align="center">
			<tr>
				<%--<td background="${pageContext.request.contextPath}/jsp/core/theme/Default/dg_bottom_shadow.gif"
					height="4"></td>--%>
			</tr>
		</table>
		</td>
		<td width="10">&nbsp;</td>
	</tr>
</table>

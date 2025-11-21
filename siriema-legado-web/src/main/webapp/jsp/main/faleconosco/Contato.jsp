<table width="100%" border="0" align="center" cellpadding="0" cellspacing="0" bordercolor="#333333">
	<xfweb:form controller="cPUBLIC" model="User" facade="FacadeFaleConosco" destiny="main/faleconosco/done.jsp">
    	<xfweb:field name="module" type="hidden">
        	<xfweb:attribute name="value" value="Interface Externa/Fale Conosco"/>
      	</xfweb:field>
		<tr> 
			<td valign="top" width="43%"> <div align="right" nowrap><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Nome:&nbsp;</font></strong></div></td>
            <td width="57%"><font size="2" face="Verdana, Arial, Helvetica, sans-serif"> 
				<xfweb:field name="nome" type="text"> 
				  <xfweb:attribute name="validationmsg" value="Informe o campo Nome."/> 
				  <xfweb:attribute name="mask" value="TEXT"/> 
				  <xfweb:attribute name="required" value="yes"/> 
				  <xfweb:attribute name="displayRequired" value="no"/>
				  <xfweb:attribute name="maxlength" value="80"/> 
				  <xfweb:attribute name="size" value="40"/>
				  <xfweb:attribute name="class" value="nome"/>
				</xfweb:field> 
          </font></td>
        </tr>
		<tr>  
			<td valign="top"> <div align="right" nowrap><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Email:&nbsp;</font></strong></div></td>
            <td><font size="2" face="Verdana, Arial, Helvetica, sans-serif"> 
				<xfweb:field name="fromEmail" type="text"> 
				  <xfweb:attribute name="validationmsg" value="Informe o campo E-mail."/> 
				  <xfweb:attribute name="mask" value="EMAIL"/> 
				  <xfweb:attribute name="required" value="yes"/> 
				  <xfweb:attribute name="displayRequired" value="no"/>
				  <xfweb:attribute name="maxlength" value="80"/> 
				  <xfweb:attribute name="size" value="40"/>
				  <xfweb:attribute name="class" value="email"/>
				</xfweb:field> 
            </font></td>
        </tr>
		<tr>  
			<td valign="top"> <div align="right" nowrap><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Telefone:&nbsp;</font></strong></div></td>
            <td><font size="2" face="Verdana, Arial, Helvetica, sans-serif"> 
				<xfweb:field name="telefone" type="text"> 
				  <xfweb:attribute name="validationmsg" value="Informe o campo Telefone."/> 
				  <xfweb:attribute name="mask" value="TEXT"/> 
				  <xfweb:attribute name="required" value="yes"/> 
				  <xfweb:attribute name="displayRequired" value="no"/>
				  <xfweb:attribute name="maxlength" value="25"/> 
				  <xfweb:attribute name="size" value="30"/>
				  <xfweb:attribute name="class" value="nome"/>
				</xfweb:field> 
            </font></td>
        </tr>
		<tr> 
          <td valign="top"> <div align="right" nowrap><strong><font size="2" face="Verdana, Arial, Helvetica, sans-serif">Descri&ccedil;&atilde;o do erro:&nbsp;</font></strong></div></td>
          <td><font size="2" face="Verdana, Arial, Helvetica, sans-serif"> 
				<xfweb:field name="mensagem" type="textarea"> 
				  <xfweb:attribute name="validationmsg" value="Informe o campo Mensagem."/> 
				  <xfweb:attribute name="mask" value="TEXT"/> 
				  <xfweb:attribute name="required" value="yes"/> 
				  <xfweb:attribute name="displayRequired" value="no"/>
				  <xfweb:attribute name="cols" value="60"/>
				  <xfweb:attribute name="rows" value="10"/>
				  <xfweb:attribute name="class" value="mensagem"/>
				</xfweb:field> 
             </font></td>
         </tr>
         <tr>
         	<td colspan="2"  align="center"><input type="submit" value="Enviar"/></td>
         </tr>
		</table>
	</xfweb:form>


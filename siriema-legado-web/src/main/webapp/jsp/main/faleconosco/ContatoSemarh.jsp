<xfweb:method name="email" method="Contact.findAll" sort="name" pagesize="1">
  <xfweb:filter name="module" value="1041"/>
</xfweb:method>
<table width="100%" border="0" align="center" cellpadding="0" cellspacing="0" bordercolor="#333333">
	<xfweb:form controller="cPUBLIC" model="Contact" facade="ContactSendMail" destiny="main/faleconosco/done.jsp">
    	<xfweb:field name="module" type="hidden">
        	<xfweb:attribute name="value" value="Interface Externa/Fale Conosco"/>
      	</xfweb:field>
		<tr> 
			<td valign="top" width="43%" nowrap> <div align="left">Nome para contato:&nbsp;</div></td>
        </tr>
        <tr>
            <td width="57%" >
				<xfweb:field name="nome" type="text"> 
				  <xfweb:attribute name="validationmsg" value="Informe o campo Nome."/> 
				  <xfweb:attribute name="mask" value="TEXT"/> 
				  <xfweb:attribute name="required" value="yes"/> 
				  <xfweb:attribute name="displayRequired" value="no"/>
				  <xfweb:attribute name="maxlength" value="80"/> 
				  <xfweb:attribute name="size" value="40"/>
				  <xfweb:attribute name="class" value="nome"/>
				</xfweb:field> 
          </td>
        </tr>
		<tr>  
			<td valign="top" nowrap> <div align="left">Email para contato:&nbsp;</div></td>
        </tr>
        <tr>
            <td>
				<xfweb:field name="fromEmail" type="text"> 
				  <xfweb:attribute name="validationmsg" value="Informe o campo E-mail."/> 
				  <xfweb:attribute name="mask" value="EMAIL"/> 
				  <xfweb:attribute name="required" value="yes"/> 
				  <xfweb:attribute name="displayRequired" value="no"/>
				  <xfweb:attribute name="maxlength" value="80"/> 
				  <xfweb:attribute name="size" value="40"/>
				  <xfweb:attribute name="class" value="email"/>
				</xfweb:field> 
            </td>
        </tr>
		<tr>  
			<td valign="top" nowrap> <div align="left">Telefone para contato:&nbsp;</div></td>
        </tr>
        <tr>
            <td>
				<xfweb:field name="telefone" type="text"> 
				  <xfweb:attribute name="validationmsg" value="Informe o campo E-mail."/> 
				  <xfweb:attribute name="mask" value="TEXT"/> 
				  <xfweb:attribute name="required" value="yes"/> 
				  <xfweb:attribute name="displayRequired" value="no"/>
				  <xfweb:attribute name="maxlength" value="25"/> 
				  <xfweb:attribute name="size" value="30"/>
				  <xfweb:attribute name="class" value="nome"/>
				</xfweb:field> 
            </td>
        </tr>
		<tr> 
          <td valign="top" nowrap> <div align="left">Descri&ccedil;&atilde;o do erro encontrado:&nbsp;</div></td>
         </tr>
         <tr>
            <td>
				<xfweb:field name="mensagem" type="textarea"> 
				  <xfweb:attribute name="validationmsg" value="Informe o campo Mensagem."/> 
				  <xfweb:attribute name="mask" value="TEXT"/> 
				  <xfweb:attribute name="required" value="yes"/> 
				  <xfweb:attribute name="displayRequired" value="no"/>
				  <xfweb:attribute name="cols" value="60"/>
				  <xfweb:attribute name="rows" value="10"/>
				  <xfweb:attribute name="class" value="mensagem"/>
				</xfweb:field> 
             </td>
         </tr>
	     <xfweb:method-result method="email">
		      <input type="hidden" value="<xfweb:objectAttribute name="email"/>" name="toEmail_on"/> 
		 </xfweb:method-result>
         <tr>
         	<td colspan="2"  align="center"><input type="submit" value="Enviar"/></td>
         </tr>
		</table>
	</xfweb:form>


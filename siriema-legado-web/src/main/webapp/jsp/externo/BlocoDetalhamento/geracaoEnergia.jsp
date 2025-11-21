<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%@ include file="../../core/theme/Default/themeINI.jsp"%>
<tr>
	<td width="16%" nowrap>
	<div align="right"><h3>Geração de Energia</h3>&nbsp;</div>
	</td>
	<td>&nbsp;
	
	</td>
</tr>
<tr>
	<td width="16%" nowrap>
	<div align="right">Número de empregados:&nbsp;</div>
	</td>
	<td>&nbsp; <xfweb:field name="GeracaoEnergia_numeroEmpregados"
		type="text">
		<xfweb:attribute name="validationmsg"
			value="Informe o número de empregados" />
		<xfweb:attribute name="mask" value="TEXT" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="50" />
		<xfweb:attribute name="size" value="40" />
		<xfweb:attribute name="onkeyup" value="upperCase(this);" />
	</xfweb:field></td>
</tr>

<tr>
	<td width="16%" nowrap>
	<div align="right">Área ocupada prevista:&nbsp;</div>
	</td>
	<td>&nbsp; <xfweb:field name="GeracaoEnergia_areaOcupadaPrevista"
		type="text">
		<xfweb:attribute name="validationmsg"
			value="Informe a área ocupada prevista" />
		<xfweb:attribute name="mask" value="TEXT" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="10" />
		<xfweb:attribute name="size" value="10" />
		<xfweb:attribute name="onkeyup" value="upperCase(this);" />
	</xfweb:field></td>
</tr>

<tr>
	<td width="16%" nowrap>
	<div align="right">Horário início funcionamento:&nbsp;</div>
	</td>
	<td>&nbsp; <xfweb:field
		name="GeracaoEnergia_horarioInicioFuncionamento" type="text">
		<xfweb:attribute name="validationmsg"
			value="Informe o horário de início de funcionamento" />
		<xfweb:attribute name="mask" value="TEXT" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="7" />
		<xfweb:attribute name="size" value="7" />
		<xfweb:attribute name="onkeyup" value="upperCase(this);" />
	</xfweb:field></td>
</tr>

<tr>
	<td width="16%" nowrap>
	<div align="right">Horário final funcionamento:&nbsp;</div>
	</td>
	<td>&nbsp; <xfweb:field
		name="GeracaoEnergia_horarioFimFuncionamento" type="text">
		<xfweb:attribute name="validationmsg"
			value="Informe o horário para fim de funcionamento" />
		<xfweb:attribute name="mask" value="TEXT" />
		<xfweb:attribute name="required" value="no" />
		<xfweb:attribute name="maxlength" value="7" />
		<xfweb:attribute name="size" value="7" />
		<xfweb:attribute name="onkeyup" value="upperCase(this);" />
	</xfweb:field></td>
</tr>

<tr>
	<td colspan="2">
		<table class="tabshadow" width="100%" border="0" cellspacing="0"
			cellpadding="0" align="center">
			<tr>
				<td background="../../core/theme/Default/dg_bottom_shadow.gif"
					height="4"></td>
			</tr>
		</table>
	</td>
<tr>
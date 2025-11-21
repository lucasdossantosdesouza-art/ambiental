<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<xfweb:template authentication="false">
	<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
	<html xmlns="http://www.w3.org/1999/xhtml">
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>Untitled Document</title>
		<style>
			body {
				background-color: #FFFFFF;
				color: #000000;
				font-size: 12px;
				font-family: Arial, Helvetica, sans-serif;
			}

			td {
				color: #000000;
				font-family: Arial, Helvetica, sans-serif;
				font-size: 12px;
			}

			.texto {
				padding: 20px;
				background-color: #e7e7e7;
			}

			.dados {
				padding: 20px;
				background-color: #CBE0C8;
				color: #15442d;
				font-size: 11px;
				text-align: left;
			}

			h1 {
				font-size: 16px;
				color: #15442d
			}
		</style>
	</head>

	<body>
	<table width="533" border="0" align="center" cellpadding="0"
		   cellspacing="0">
		<tr>
			<td><img
					src="<xfweb:getPropertyMail name="SERVER.HOST"/>/florestal/Email/imgs/topo.jpg"
					alt="SEMA" width="533" height="175" /></td>
		</tr>
		<tr>
			<td class="texto">
				<h1>Pend&ecirc;ncia no Processo</h1> Caro(a) <strong><xfweb:getPropertyMail
					name="USER.NAME" /></strong>,<br /> <br /> Foi <strong><xfweb:getPropertyMail
					name="PENDENCIAPROCESSO.STATUS" /></strong> uma pend&ecirc;ncia no seu
				Processo Ambiental. Consulte o seu Processo no Sistema AMBIENTAL para
				maiores esclarecimentos: <br />
				<br /> Processo Numero: <strong><xfweb:getPropertyMail
					name="PROCESSO.NUMERO" /></strong><br />
				<br /> URL: <a style="color: black"
							   href="<xfweb:getPropertyMail name="SERVER.HOST"/>"><xfweb:getPropertyMail
					name="SERVER.HOST" /></a> <br> Login: <strong><xfweb:getPropertyMail
					name="USER.LOGIN" /></strong><br>
		</tr>
		<tr>
			<td class="dados"><strong>Instru&ccedil;&otilde;es:</strong><br />
				<ul>
					<li>A Pend&ecirc;ncia que foi Aberta, Resolvida ou Cancelada
						pode ser Visualizada na "Aba" [Pend&ecirc;ncias do Processo] na
						opção DETALHES DO PROCESSO</li>
					<li>O Oficio de Pend&ecirc;ncia pode ser Visualizado e
						Impresso na "Aba" [Documentos do Processo] na op&ccedil;&atilde;
						DETALHES DO PROCESSO</li>
					<li>Se a pendência foi aberta, após solucionar os itens solicitados
						você deve Selecionar o seu PROCESSO, clicar no botão [Detalhes] e acessando a Aba [Pendências],
						clique no botão [Resolver Pendência]. Resolvendo a Pendência e clicando nesse botão o PROCESSO
						retornará automaticamente para a pauta do técnico que a abriu. Não é necessário entrar em contato com o órgão.
						Aguarde a conclusão da análise do processo.</li>
				</ul></td>
		</tr>
	</table>
	</body>
	</html>
</xfweb:template>
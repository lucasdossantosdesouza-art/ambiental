<%@ page import="br.com.nexen.florestal.model.*,java.util.*,java.util.regex.*, br.com.nexen.xfweb.util.XContext"  contentType="text/xml; charset=ISO-8859-1" %><%@ taglib uri="/xFWeb.tld" prefix="xfweb"%><?xml version="1.0" encoding="iso-8859-1" ?>
<tree><%
	CentroInformacao centroInformacaoPai = CentroInformacao.findByPrimaryKey(new Integer(request.getParameter("OId")));
	Iterator iCentroInformacao = centroInformacaoPai.getSub();
	while(iCentroInformacao.hasNext()) {
		CentroInformacao centroInformacao = (CentroInformacao)iCentroInformacao.next();
		Iterator iExistSub = centroInformacao.getSub();
		String nome = replace(centroInformacao.getNomeCompleto(),"\"","&quot;");
		nome = replace(nome,"'","&#8217;");
		nome = replace(nome,"&","&amp;");
		nome = replace(nome,"-","&#8211;");
		nome = replace(nome,"<","&#60;");
		nome = replace(nome,">","&#62;");
		XContext.logger.debug("NOME :"+nome);
		out.print("\n<tree text=\""+nome+"\"");
		out.print(" elementId=\""+centroInformacao.getPkCentroInformacao()+"\"");


		if (iExistSub.hasNext()) {
			out.print(" src=\"CarregaArvore.jsp?OId="+centroInformacao.getPkCentroInformacao()+"\"");
		}
		out.print("/>");

	}
%>
<%!
String replace( String s, String f, String r )
{
   if (s == null)  return s;
   if (f == null)  return s;
   if (r == null)  r = "";

   int index01 = s.indexOf( f );
   while (index01 != -1)
   {
      s = s.substring(0,index01) + r + s.substring(index01+f.length());
      index01 += r.length();
      index01 = s.indexOf( f, index01 );
   }
   return s;
}

%>
</tree>
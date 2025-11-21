<%@ page import="br.com.nexen.florestal.model.*,java.util.*,java.util.regex.*, br.com.nexen.xfweb.util.XContext"%>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb"%>
<%
response.setContentType("text/xml");
		out.println("<?xml version=\"1.0\"  encoding=\"iso-8859-1\"?>");
%><tree><%
	AtividadePotencialmentePoluidora atividadePotencialmentePoluidoraPai = AtividadePotencialmentePoluidora.findByPrimaryKey(new Integer(request.getParameter("OId")));
	Iterator iAtividadePotencialmentePoluidora = atividadePotencialmentePoluidoraPai.getSub();
	while(iAtividadePotencialmentePoluidora.hasNext()) {
		AtividadePotencialmentePoluidora atividadePotencialmentePoluidora = (AtividadePotencialmentePoluidora)iAtividadePotencialmentePoluidora.next();
		Iterator iExistSub = atividadePotencialmentePoluidora.getSub();
		String nome = replace(atividadePotencialmentePoluidora.getNomeCompleto(),"\"","&quot;");
		nome = replace(nome,"'","&#8217;");
		nome = replace(nome,"&","&amp;");
		nome = replace(nome,"-","&#8211;");
		nome = replace(nome,"<","&#60;");
		nome = replace(nome,">","&#62;");
		XContext.logger.debug("NOME :"+nome);
		out.print("\n<tree text=\""+nome+"\"");
		out.print(" elementId=\""+atividadePotencialmentePoluidora.getPkAtividadePotencialmentePoluidora()+"\"");


		if (iExistSub.hasNext()) {
			out.print(" src=\"CarregaArvore.jsp?OId="+atividadePotencialmentePoluidora.getPkAtividadePotencialmentePoluidora()+"\"");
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
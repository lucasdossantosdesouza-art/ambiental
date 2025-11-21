<%@ page import="br.com.nexen.florestal.model.*,java.util.*,java.util.regex.*, br.com.nexen.xfweb.util.XContext"%><%@ taglib uri="/xFWeb.tld" prefix="xfweb"%><%
response.setContentType("text/xml");
		out.println("<?xml version=\"1.0\"  encoding=\"iso-8859-1\"?>");
%><tree><%
	Atividade atividadePai = Atividade.findByPrimaryKey(new Integer(request.getParameter("OId")));
	Iterator iAtividade = atividadePai.getSub();
	while(iAtividade.hasNext()) {
		Atividade atividade = (Atividade)iAtividade.next();
		Iterator iExistSub = atividade.getSub();
		String nome = replace(atividade.getNome(),"\"","&quot;");
		nome = replace(nome,"'","&#8217;");
		nome = replace(nome,"&","&amp;");
		nome = replace(nome,"-","&#8211;");
		nome = replace(nome,"<","&#60;");
		nome = replace(nome,">","&#62;");
		String codigo = replace(atividade.getCodigo(),"\"","&quot;");
		XContext.logger.debug("NOME :"+nome);
		XContext.logger.debug("CODIGO :"+codigo);
		out.print("\n<tree text=\""+codigo+" - "+nome+"\"");
		out.print(" elementId=\""+atividade.getPkAtividade()+"\"");


		if (iExistSub.hasNext()) {
			out.print(" src=\"CarregaArvore.jsp?OId="+atividade.getPkAtividade()+"\"");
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
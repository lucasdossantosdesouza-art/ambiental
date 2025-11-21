<%@ page import="br.com.nexen.florestal.model.*, br.com.nexen.xfweb.util.*, br.com.nexen.florestal.util.*" %>
<%@ taglib uri="/xFWeb.tld" prefix="xfweb" %>

<xfweb:template>
<%
	TMF tmf = TMF.findByPrimaryKey(Integer.valueOf(request.getParameter("OId")));
	String daemsURL = "";
	if(session.getAttribute("SEFAZ.DAEMS") != null) {
		daemsURL = DAEMSUtil.getURL((DAEMS)session.getAttribute("SEFAZ.DAEMS"));
	} else {
		daemsURL = DAEMSUtil.getURL(tmf);
	}
	response.sendRedirect(daemsURL);
%>
</xfweb:template>

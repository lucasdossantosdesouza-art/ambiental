<%@ page import="br.com.nexen.xfweb.util.*" %>
<script language="JavaScript">
    var returnUrl = "<%= request.getParameter("returnUrl") != null ? request.getParameter("returnUrl") : "" %>";

    if (opener == undefined) {
        if (returnUrl !== "") {
            window.location.href = returnUrl;
        } else {
            window.history.go(-2);
            setTimeout(function reload() {
                location.reload();
            }, 2000);
        }
    } else {
        if (opener.location != undefined) {
            opener.location.replace(opener.location.href);
        }
        window.close();
    }
</script>
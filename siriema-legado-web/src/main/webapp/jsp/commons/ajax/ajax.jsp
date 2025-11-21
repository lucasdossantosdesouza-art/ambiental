<link type="text/css" rel="stylesheet" href="<%=request.getContextPath()%>/jsp/css/ajaxtags.css" ></link>
<link type="text/css" rel="stylesheet" href="<%=request.getContextPath()%>/jsp/css/displaytag.css" ></link>

<script type="text/javascript" src="<%=request.getContextPath()%>/jsp/js/prototype.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/jsp/js/scriptaculous/scriptaculous.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/jsp/js/overlibmws/overlibmws.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/jsp/js/ajaxtags.js"></script>

<script type="text/javascript">
	function postFunction(){
		Effect.Fade('progressMsg');
	}

	/*
     * USER DEFINED FUNCTIONS
     */
     
    window.initProgress = function() {
        Element.show('progressMsg');
    };

    window.resetProgress = function(request) {
        Effect.Fade('progressMsg');
    };

    window.reportError = function() {
        $('errorMsg').innerHTML = "AjaxTag busted!";
        Element.show('errorMsg');
        setTimeout("Effect.DropOut('errorMsg')", 2500);
    };

    function toggle(obj) {
		var el = $(obj);
		el.style.display = (el.style.display != 'none' ? 'none' : '' );
    }
</script>

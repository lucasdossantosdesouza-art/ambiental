
jQuery.extend({
	

    createUploadIframe: function(id, uri)
	{
			//create frame
            var frameId = 'jUploadFrame' + id;
            var iframeHtml = '<iframe id="' + frameId + '" name="' + frameId + '" style="position:absolute; top:-9999px; left:-9999px"';
			if(window.ActiveXObject)
			{
                if(typeof uri== 'boolean'){
					iframeHtml += ' src="' + '/blank.htm' + '"';

                }
                else if(typeof uri== 'string'){
					iframeHtml += ' src="' + uri + '"';

                }	
                
			}
			iframeHtml += '/>';
			$190(iframeHtml).appendTo(document.body);

			var doc = null;
			var iframe = $190('#' + frameId).get(0);
			if(iframe.contentDocument)
			   // Firefox, Opera
			   doc = iframe.contentDocument;
			else if(iframe.contentWindow)
			   // Internet Explorer
			   doc = iframe.contentWindow.document;
			else if(iframe.document)
			   // Others?
			   doc = iframe.document;
			
			if(doc == null)
			   alert("Document not initialized");
			
			doc.open();
			doc.write(" ");
			doc.close();
			return doc;			
    },
    createUploadForm: function(id, fileElementId, frame, data)
	{
		//create form	
		var formId = 'jUploadForm' + id;
		var fileId = 'jUploadFile' + id;
		var form = $190('<form  action="" method="POST" name="' + formId + '" id="' + formId + '" enctype="multipart/form-data"></form>');
		var oldElement = $190('#' + fileElementId);
		var newElement = $190(oldElement).clone();
		$190(oldElement).attr('id', fileId);
		$190(oldElement).before(newElement);
		$190(oldElement).appendTo(form);
		
	
		for(var name in data){
			$190('<input type="hidden" name="'+name+'" value="'+data[name]+'" />').appendTo(form);
		}
		
		//set attributes
		$190(form).css('position', 'absolute');
		$190(form).css('top', '-1200px');
		$190(form).css('left', '-1200px');
		
	//	$190(form).appendTo(frame.body);
		$190(form).appendTo($190('body'));
		return form;
    },

    ajaxFileUpload: function(s) {
        s = $190.extend({}, jQuery.ajaxSettings, s);
        var id = new Date().getTime();        
		var io = $190.createUploadIframe(id, s.secureuri);
		var form = $190.createUploadForm(id, s.fileElementId, io, s.data);
		
		var frameId = 'jUploadFrame' + id;
        // Watch for a new set of requests
        if ( s.global && ! $190.active++ )
		{
			$190.event.trigger( "ajaxStart" );
		}            
        var requestDone = false;
        // Create the request object
        var xml = {};   
        if ( s.global )
            $190.event.trigger("ajaxSend", [xml, s]);
        // Wait for a response to come back
        var uploadCallback = function(isTimeout)
		{			
			var io = document.getElementById(frameId);
            try 
			{				
				if(io.contentWindow)
				{
					 xml.responseText = io.contentWindow.document.body?io.contentWindow.document.body.innerHTML:null;
                	 xml.responseXML = io.contentWindow.document.XMLDocument?io.contentWindow.document.XMLDocument:io.contentWindow.document;
					 
				}else if(io.contentDocument)
				{
					 xml.responseText = io.contentDocument.document.body?io.contentDocument.document.body.innerHTML:null;
                	xml.responseXML = io.contentDocument.document.XMLDocument?io.contentDocument.document.XMLDocument:io.contentDocument.document;
				}	
            }catch(e)
			{
            	alert(e);
				$190.handleError(s, xml, null, e);
			}
            if ( xml || isTimeout == "timeout") 
			{				
                requestDone = true;
                var status;
                try {
                    status = isTimeout != "timeout" ? "success" : "error";
                    // Make sure that the request was successful or notmodified
                    if ( status != "error" )
					{
                        // process the data (runs the xml through httpData regardless of callback)
                        var data = $190.uploadHttpData( xml, s.dataType );
                        // If a local callback was specified, fire it and pass it the data
                        if ( s.success )
                            s.success( data, status );
    
                        // Fire the global callback
                        if( s.global )
                            $190.event.trigger( "ajaxSuccess", [xml, s] );
                    } else
                        $190.handleError(s, xml, status);
                } catch(e) 
				{
                    status = "error";
                    $190.handleError(s, xml, status, e);
                }

                // The request was completed
                if( s.global )
                    $190.event.trigger( "ajaxComplete", [xml, s] );

                // Handle the global AJAX counter
                if ( s.global && ! --$190.active )
                    $190.event.trigger( "ajaxStop" );

                // Process result
                if ( s.complete )
                    s.complete(xml, status);

                $190(io).unbind();

                setTimeout(function()
									{	try 
										{
											$190(io).remove();
											$190(form).remove();
											
										} catch(e) 
										{
											$190.handleError(s, xml, null, e);
										}									

									}, 100);

                xml = null;

            }
        };
        // Timeout checker
        if ( s.timeout > 0 ) 
		{
            setTimeout(function(){
                // Check to see if the request is still happening
                if( !requestDone ) uploadCallback( "timeout" );
            }, s.timeout);
        }
        try 
		{

			//var form = $190('#' + formId);
			$190(form).attr('action', s.url);
			$190(form).attr('method', 'POST');
			$190(form).attr('target', frameId);
            if(form.encoding)
			{
				$190(form).attr('encoding', 'multipart/form-data');
            }
            else
			{	
				$190(form).attr('enctype', 'multipart/form-data');
            }

            $190(form).submit();
        } catch(e) 
		{
            $190.handleError(s, xml, null, e);
        }
		
		$190('#' + frameId).load(uploadCallback);
		
        return {abort: function () {}};	

    },

    uploadHttpData: function( r, type ) {
        var data = !type;
        data = type == "xml" || data ? r.responseXML : r.responseText;
        // If the type is "script", eval it in global context
        if ( type == "script" )
            $190.globalEval( data );
        // Get the JavaScript object, if JSON is used.
        if ( type == "json" )
            eval( "data = " + data );
        // evaluate scripts within html
        if ( type == "html" )
            $190("<div>").html(data).evalScripts();

        return data;
    }
});


function imageExists(url, callback) {
    var img = new Image();
    img.onload = function() { callback(true); };
    img.onerror = function() { callback(false); };
    img.src = url;
}

function openWindowValid(url){
    var target = '_self'

    imageExists(url, function(eImagem) {

        if(eImagem || url.indexOf('pdf') !== -1 || url.indexOf('txt') !== -1){
            target = '_blank';
        }

        window.open(url,target,'scrollbars=false, resizable=true, scrollbars=no, status=no');
    });
}
EJBIapi = function(params) {

	var formId = '';
	var formName = '';
	var iframeId = '';
	var iframeName = '';
	var getTokenUrl = "/API/getToken";
	var getObjectUrl = "/API/getObject";	
	var options = {
		 accessKey : '',
		 objectId :'',
		 url :'',
		 username:'',
		 password:'',
		 toolbar:'',
		 type:'',
		 height:'100%',
		 width:'100%',
		 containerId:document.currentScript.parentNode.id,
		 tokenId:''
	};
	
	if(params){
		merge(options,params);
	}
	function createFromAndIframe(){
		var nm = "";
	    var possible = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

	    for( var i=0; i < 5; i++ ) {
	    	nm += possible.charAt(Math.floor(Math.random() * possible.length));
	    }
	    formId = nm;
	    formName = nm;
	    nm = '';
	    for( var i=0; i < 5; i++ ) {
	    	nm += possible.charAt(Math.floor(Math.random() * possible.length));
	    }
	    iframeId = nm;
	    iframeName = nm;
		var frmName = "<form action="+options.url+getTokenUrl+" name="+formName+" target="+iframeName+" id="+formId+"  method=\"POST\">"
					+"<input type=\"hidden\" name=\"accesskey\" value="+options.accessKey+">"
					+"<input type=\"hidden\" name=\"objectId\"  value="+options.objectId+">"
					+"<input type=\"hidden\" name=\"username\"  value="+options.username+">"
					+"<input type=\"hidden\" name=\"password\"  value="+options.password+">"
					+"<input type=\"hidden\" name=\"toolbar\"  value="+options.toolbar+">"
					+"<input type=\"hidden\" name=\"type\"  value="+options.type+">"
					+"<input type=\"hidden\" name=\"isFromJs\"  value=\"true\">"
					+"</form>";
		
		
		var htmlValue = frmName +"<br>"+createIframe(iframeId,iframeName);
		document.getElementById(options.containerId).innerHTML = htmlValue; 
	}
	function createIframe (id, name){
		var iFrameName = "<iframe id='"+iframeId+"' name='"+iframeName+"' style=\"width:"+options.width+"; height:"+options.height+";\"></iframe>";
		return iFrameName;
	} 
	
	this.loadObject = function(){
		
		if (options.tokenId !=='')
		{
			var nm = "";
		    var possible = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

		    for( var i=0; i < 5; i++ ) {
		    	nm += possible.charAt(Math.floor(Math.random() * possible.length));
		    }
		    formId = nm;
		    formName = nm;
		    nm = '';
		    for( var i=0; i < 5; i++ ) {
		    	nm += possible.charAt(Math.floor(Math.random() * possible.length));
		    }
		    iframeId = nm;
		    iframeName = nm;
			//alert('token found');
			document.getElementById(options.containerId).innerHTML =createIframe(iframeId,iframeName);
			//alert(options.url+getObjectUrl+"?TokenKey="+options.tokenId.trim());
			document.getElementById(iframeId).src = options.url+getObjectUrl+"?TokenKey="+options.tokenId.trim();
		}
		else{
			createFromAndIframe();
			var frmid = options.iframeId;
			document.forms[formId].submit();
		}
	};
	
	function merge(options,params){
	    for(var key in params){
	        if(params.hasOwnProperty(key)){
	        	options[key] = params[key];
	        }
	    }
	    return options;
	}
}




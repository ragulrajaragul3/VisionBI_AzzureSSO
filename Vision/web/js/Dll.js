	var ajx_req1;
	function getDLL(crid){

		if(validate()){
		
		if(crid!='0'){
			$("table#repdisp > tbody > tr").removeAttr('style');
			$("table#repdisp > tbody > tr td a").css('color','#000');
		
		   	$("table#repdisp > tbody > tr#repna"+crid+"").css('background-color','#DFE8F6');
		   	$("table#repdisp > tbody > tr#repna"+crid+" a").css('color','white');
		}
		if(ajx_req1){
 	 	  	ajx_req1.abort();
 	    	}
	    	
 	    $('#center1').html('<img class="ajax-loader" src="images/loading.png"/>');
    	
 	 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'dllVarReports.html',
 	 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 	 		 	 async:false,
 	 		 	  success: function(output) {
 	 	 		 	// var res=document.getElementById('dllresult').value;
 	 	 		 	  var res="Success";
 	 	 			 if(res=="Success"){
 	 			 		var mydata = $("form#frmVarReport").serialize()+"&"+$("form#frmVarReport1").serialize();
 	 				    var repid = crid;
 	 				    var repname='VarReportViewer.jsp';
 	 				    
 	 				    var reptitle = $(".repna"+crid+"").html();
 	 				    
 	 				 	var queryString='';
 	 				 	queryString=queryString+'&repid='+repid;
 	 					queryString=queryString+'&repname='+repname;
 	 					queryString=queryString+'&reptitle='+reptitle;

 	 			 	    $('#center1').html('<img class="ajax-loader" src="images/loading.png"/>');
 	 			 	    	 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
 	 			 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 	 				         data: mydata,
 	 				         url:  repname+'?'+queryString,
 	 			 		 	 async:false,
 	 			 		 	  success: function(output) {
 	 			 			 	 if(output!="" && output!="0"){
 	 			 				    $('#center1').html(output);
 	 				 				    if(document.getElementById('CrystalViewercridcontainer')){
 	 				 				    	var text = 'CrystalViewerCrystalEvent' ;
 	 				 	                	var  context = $("#CrystalViewercridcontainer").html();
 	 				 	                	$("#CrystalViewercridcontainer").html(context.replace(new RegExp("CrystalViewerCrystalEvent","g"),''+text+'1'));
 	 		 	 				 	        $("#CrystalViewerCrystalForm > div").attr("id", "my-element");
 	 		 	 				 	        $("#CrystalViewersearchtext").parent().attr("id", "my-elementtd");
 	 	 				 	                 $("<td width='4.0px' nowrap='' style='padding-left:12px;'><font color='#15428B'><b> Search : </b></font></td>").insertBefore("#my-elementtd");
  	 			 				    }
 	 					 		 }else{
 	 			 			 		$('#center1').html('<p style="padding:5px;color:red;">Error in Crystal Report.</p>');
 	 			 			      }
 	 				 	 		}
 	 				 	});
 	 				
 	 			     }else{
 	 			 		 $('#center1').html('<p style="padding:5px;color:red;">Error in DLL.</p>');
 	 			     }
 	 	 			}
 	 		  });
		}
	}

	
	var newState;
	var newTreeWidths;
	if (typeof CrystalViewerNamesArr == 'undefined'){
		CrystalViewerNamesArr = new Array();
	}
	CrystalViewerNamesArr.push('CrystalViewer');
	function CrystalViewerCrystalEvent1(eventTarget, eventArgument) {
		var theform = document.getElementById('CrystalViewerCrystalForm');
		
		theform.CrystalEventTarget.value = encodeURIComponent( eventTarget );
		theform.CrystalEventArgument.value = encodeURIComponent( eventArgument );

		
		if (theform.CrystalCompositeViewState.value == "") {
			newState = "";
			newTreeWidths = "";
			var formCount = document.forms.length;
			for (var i = 0; i < formCount; i++)
			{
				var formName = new String(document.forms[i].name);
				if(formName.indexOf("CrystalForm") != -1)
				{

					var viewerName = formName.substring(0, formName.indexOf("CrystalForm"));
					newState = newState + formName + "="+ document.forms[i].CrystalViewState.value + ";";
					document.forms[i].CrystalViewState.value = "";

					var treeWidthInput =  document.getElementById(viewerName + "CrystalResizedTreeWidth");
					if (treeWidthInput)
					{
						newTreeWidths = newTreeWidths + viewerName + "=" + treeWidthInput.value + ";";
					}
				}

			}
			theform.CrystalCompositeViewState.value = encodeURIComponent( newState );
	
			theform.CrystalCompositeResizedTreeWidth.value = encodeURIComponent( newTreeWidths );
	
		}

			if(ajx_req1){
 	 	  	ajx_req1.abort();
	    	}		
			var mydata = $("form#CrystalViewerCrystalForm").serialize()+"&"+$("form#frmVarReport").serialize()+"&"+$("form#frmVarReport1").serialize();
			 $('#center1').html('<img class="ajax-loader" src="images/loading.png"/>');

			    var repid = "S15";
			    var crid = "S15";

			    var repname='VarReportViewer.jsp';
			    
			    var reptitle = $(".repna"+crid+"").html();
			    
			 	var queryString='';
			 	queryString=queryString+'&repid='+repid;
				queryString=queryString+'&repname='+repname;
				queryString=queryString+'&reptitle='+reptitle;
			
			 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
		            type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 		 	 async:false,
		            data: mydata,
				   url:  repname+'?'+queryString,
		            success: function(response, textStatus, xhr) {
		              var  result = $(response).find("#CrystalViewercridcontainer");
		              if(result.length=="1"){
		            	  $('#center1').html(response);
						var text = 'CrystalViewerCrystalEvent' ;
					 	var  context = $(response).find("#CrystalViewercridcontainer").html();
						$("#CrystalViewercridcontainer").html(context.replace(new RegExp("CrystalViewerCrystalEvent","g"),''+text+'1'));
					      $("#CrystalViewerCrystalForm > div").attr("id", "my-element");
					      $("#CrystalViewersearchtext").parent().attr("id", "my-elementtd");
					      $("<td width='4.0px' nowrap='' style='padding-left:12px;'><font color='#15428B'><b> Search : </b></font></td>").insertBefore("#my-elementtd");
						}
		         	
						  },
		            error: function(xhr, textStatus, errorThrown) {
		    	 		$('#center1').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		            }
		        });
	}
	
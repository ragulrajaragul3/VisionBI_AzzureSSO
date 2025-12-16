function tabGrid(gridID,templateID){
	var table1=null;
	if(tabCount>0 || templateID=="10"){
		var popH=$('.slidingDivSelection').height();
		var tabH=$('.slidingDivSelection > #tableID').height();
		var tabH1=$('.slidingDivSelection > div > #btnSaveClose').height();;
		var dataH=popH - (tabH + tabH1 + 150);
		 	if($("#tab"+gridID+" >  #gridtableID_wrapper").length>0){
				 tabObj[gridID].fnAdjustColumnSizing(false);
				 var t = setTimeout(function () {
					 tabObj[gridID].fnAdjustColumnSizing(false);
					 }, 10);   
			}else{
				table1= $('#tab'+gridID+' > .x-panel-bwrap > .x-panel-body > #tab'+gridID+' > #gridtableID').dataTable( {
					"scrollY":""+dataH+"px",
					"scrollX":"100%",
					"scrollCollapse": true,
					"paging": false,
					"searching": false,
					"info": false,
					"ordering": false,
					"destroy": false,
		            "bAutoWidth":false 
				  });
			 	tabObj[gridID] = table1;
			  if(templateID=="1" || templateID=="2"){
			 		 new $.fn.dataTable.FixedColumns( tabObj[gridID], {
				       leftColumns: 2
				     }); 
			 		if($('.DTFC_LeftBodyLiner').length>0){
			 			setTimeout(function (){ 
					 		if($('.DTFC_LeftBodyLiner').length>0){
					 			var wid=$('.DTFC_LeftBodyLiner').width();
					 			var item1Width=wid+3;
					 			$('.DTFC_LeftBodyLiner').css('width',''+item1Width+'px');
					 			var wid=$('.DTFC_LeftBodyLiner').width();
					 		}
			  			}, 800);
			 		}
			  }else if(templateID=="4" || templateID=="10"){
			 		 new $.fn.dataTable.FixedColumns( tabObj[gridID], {
				       leftColumns: 1
				     });
			 	}
			 }
	}	
}
$(window).resize(function(){
	var activeTab = tabs.getActiveTab();
	var idx = tabs.items.indexOf(activeTab);
	 if(tabObj[idx]!=null){
	 	 tabObj[idx].fnAdjustColumnSizing(false);
	 	var t = setTimeout(function () { tabObj[idx].fnAdjustColumnSizing(false);}, 10); 
	 }
});
function submitRecord(){
	 $.msgBox({
	       title:"Submit",
	       content:msgSubmit,
	       type: "confirm",
	       buttons: [{ value: msgSubmitYes }, { value: msgSubmitNo }],
	       success: function (result) {
	           if (result == msgSubmitYes) {
	        	 doSubmitApp();
	           }
	       }
	  });
}	
function doSubmitApp(){
	if(ajx_req1){
	  	ajx_req1.abort();
   	 }
   	var operation = "Submit";
   	var planYear ='';
    var planOuc ='';
   	var planDataSource ='';
   	var accountOfficer ='';
   	var visionSbu ='';
    var field1 ='';
   	var oucStatus ='';
   	
	if(document.getElementById('planYear')){
		planYear=document.getElementById('planYear').value;
	}
	if(document.getElementById('planOuc')){
		planOuc=document.getElementById('planOuc').value;
	}
	if(document.getElementById('planOuc')){
		field1=document.getElementById('planOuc').value;
	}
	if(document.getElementById('planDataSource')){
		planDataSource=document.getElementById('planDataSource').value;
	}
	if(document.getElementById('accountOfficer')){
		accountOfficer=document.getElementById('accountOfficer').value;
	}
	if(document.getElementById('visionSbu')){
		visionSbu=document.getElementById('visionSbu').value;
	}
	if(document.getElementById('oucStatus')){
		oucStatus=document.getElementById('oucStatus').value;
	}
	var queryString='';
	queryString=queryString+'planYear='+planYear;
	queryString=queryString+'&planOuc='+planOuc;
	queryString=queryString+'&planDataSource='+planDataSource;
	queryString=queryString+'&accountOfficer='+accountOfficer;
	queryString=queryString+'&visionSbu='+visionSbu;
	queryString=queryString+'&field1='+field1;

    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'submitForecastPlanningModule.html?'+queryString,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend: function (){
       		showProgressBar();
    	  },complete: function (){
          	hideProgressBar();
          	addButtons(operation,oucStatus,1);
   	      },
	 	  success: function(output) {
		 	 if(output!="" && output!="0"){
			 	  var el = document.createElement( 'div' );
	             	  el.innerHTML = output;
                  var suc = $(el).find('#strSResult').val();
	              var fail = $(el).find('#strEResult').val();
	              var date = $(el).find('#tmpDate').val();
	              var mkr = $(el).find('#tmpMaker').val();
	              if(mkr==0)
	            	  mkr='';
	              var vrf = $(el).find('#tmpVerifier').val();
	              if(vrf==0)
	            	  vrf='';
	              var planOuc = document.getElementById('planOuc').value;
	              if (stringHasValue(suc)){
	            		$.msgBox({
	    				    title:msgSuccess,
	    				    content:suc
	    				});
	    				$('.slidingDivSelection >  div > #btnSaveClose > tbody > tr > td').css('display','none'); 
	    					for(var Ctr=0;Ctr<tabCount;Ctr++){
	    							if(document.getElementById('tab'+Ctr+1))
				       				tabs.getItem('tab'+Ctr+1).disable();
	    					}	
	    				addButtons('SUCCESS',oucStatus,1);
	   				 	removeButtons();
		   				$("#frmBudgetForecastModule").find("input,select").attr("disabled", "disabled");
		 	   		 	$('#accountOfficer').trigger("liszt:updated");
		 	   		 	$('#visionSbu').trigger("liszt:updated");
		 	   		 	$('#pillar').trigger("liszt:updated");
						$('.slidingDivSelection >  div > #btnSaveClose > tbody > tr > td#imgClose').css('display','inline-block');
	           	  }else{
	    				showAlert(msgError, fail, "error", '');
	    				addButtons('ERROR',oucStatus,1);
	              }
		      }
 			}
	  });
}  
function rejectRecord(){
 	if(ajx_req1){
	  	ajx_req1.abort();
   	}
   	var operation = "REJECT";
   	var planYear ='';
    var planOuc ='';
   	var planDataSource ='';
   	var accountOfficer ='';
   	var visionSbu ='';
   	var oucStatus ='';
   	var field1 ='';
   	
	if(document.getElementById('planYear')){
		planYear=document.getElementById('planYear').value;
	}
	if(document.getElementById('planOuc')){
		planOuc=document.getElementById('planOuc').value;
	}
	if(document.getElementById('planDataSource')){
		planDataSource=document.getElementById('planDataSource').value;
	}
	if(document.getElementById('accountOfficer')){
		accountOfficer=document.getElementById('accountOfficer').value;
	}
	if(document.getElementById('visionSbu')){
		visionSbu=document.getElementById('visionSbu').value;
	}
	if(document.getElementById('oucStatus')){
		oucStatus=document.getElementById('oucStatus').value;
	}
	if(document.getElementById('planOuc')){
		field1=document.getElementById('planOuc').value;
	}
	var queryString='';
	queryString=queryString+'planYear='+planYear;
	queryString=queryString+'&planOuc='+planOuc;
	queryString=queryString+'&planDataSource='+planDataSource;
	queryString=queryString+'&accountOfficer='+accountOfficer;
	queryString=queryString+'&visionSbu='+visionSbu;
	queryString=queryString+'&field1='+field1;

	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'rejectForecastPlanningModule.html?'+queryString,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend: function (){
      		showProgressBar();
	 	  },complete: function (){
         	hideProgressBar();
         	addButtons(operation,oucStatus,1);
  	      },
	 	  success: function(output) {
		 	 if(output!="" && output!="0"){
			 	  var el = document.createElement( 'div' );
	             	  el.innerHTML = output;
                 var suc = $(el).find('#strSResult').val();
	              var fail = $(el).find('#strEResult').val();
	              var date = $(el).find('#tmpDate').val();
	              var mkr = $(el).find('#tmpMaker').val();
	              if(mkr==0)
	            	  mkr='';
	              var vrf = $(el).find('#tmpVerifier').val();
	              if(vrf==0)
	            	  vrf='';
	              var planOuc = document.getElementById('planOuc').value;
	              if (stringHasValue(suc)){
	            		$.msgBox({
	    				    title:msgSuccess,
	    				    content:suc
	    				});
	    				$('.slidingDivSelection >  div > #btnSaveClose > tbody > tr > td').css('display','none'); 
	    					for(var Ctr=0;Ctr<tabCount;Ctr++){
	    							if(document.getElementById('tab'+Ctr+1))
				       				tabs.getItem('tab'+Ctr+1).disable();
	    					}	
	    				addButtons('SUCCESS',oucStatus,1);
	   				 	removeButtons();
		   				$("#frmBudgetForecastModule").find("input,select").attr("disabled", "disabled");
		 	   		 	$('#accountOfficer').trigger("liszt:updated");
		 	   		 	$('#visionSbu').trigger("liszt:updated");
		 	   		 	$('#pillar').trigger("liszt:updated");
						$('.slidingDivSelection >  div > #btnSaveClose > tbody > tr > td#imgClose').css('display','inline-block');
	           	  }else{
	    				showAlert(msgError, fail, "error", '');
	    				addButtons('ERROR',oucStatus,1);
	              }
		      }
			}
	  });
}
function saveRecord(){
 	if(ajx_req1){
	  	ajx_req1.abort();
   	 }
    var operation = "MODIFY";
   	var planYear ='';
    var planOuc ='';
   	var planDataSource ='';
   	var accountOfficer ='';
   	var visionSbu ='';
   	var oucStatus ='';
    var field1 ='';
   	var monthCount='';
   	var mrlCount='';
    var country='';
   	var leBook='';
    var mrlTemp2Count='';
    var tabSequence ='';
    var capexCount ='';
    var hrCount ='';
	var queryString='';
	var nfiCount='';

    if(document.getElementById('capexCount')){
	    var curTab=document.getElementById('capexTabid').value;
	    var capexEndMonth=visionPlanDataACSize;
		var intidx = $('#tabCapex'+curTab+' > tbody > tr').length;
		if(intidx > 0){
			for (var i=0 ; i < intidx ; i++){
				if(!fnDoValidateCapex(i)){return false;};
			}
			var cpCnt=0;
			for (var i=0 ; i < intidx ; i++){
				for (var j=0 ; j < capexEndMonth; j++){
					if(document.getElementById('month'+j+i)){
						if(stringHasValue(document.getElementById('month'+j+i).value)){
							cpCnt++;
						}
					}
				}
			}
			if(cpCnt==0){
				curTab=curTab-1;
				/*$.msgBox({
				    title:"Error",
				    content:"Please enter value for atleast one month",
				    type:"error",
				    afterClose: function() {
				    	tabs.setActiveTab(curTab);
				    	hideProgressBar();
				    }
				});	
				return false;*/
			/* showAlert(msgError, "Please enter value for atleast one month", "error", '');
				tabs.setActiveTab(curTab);
				return false;
			 }*/
			}
	    }
		if(stringHasValue(document.getElementById('txtCapId0').value) && document.getElementById('capexCount').value == '0'){
	    	document.getElementById('capexCount').value = 1;
	    	capexCount=document.getElementById('capexCount').value;
	    }
		capexCount = document.getElementById('capexCount').value;
	    
		array= new Array();
		for (intidx=0 ; intidx < capexCount ; intidx++){
			array.push(document.getElementById("txtCapId" + intidx).value);
		}
		for(var i=0;i<array.length;i++){
			for(var j=i+1;j<array.length;j++){
				if(array[i]==array[j]){
					$.msgBox({
					    title:msgCapexLedger,
					    content:"CapEx Ledger ID is repeated. Please select different CapEx Ledger ID",
					    type:"error"
					});		
					return false;
				}
			}
		}
    }
    if(document.getElementById('hrCount')){
	   	 if(stringHasValue(document.getElementById('txtJobCode0').value) && document.getElementById('hrCount').value == '0'){
	    	document.getElementById('hrCount').value = 1;
	    }
		var curTab=document.getElementById('hrTabid').value;
		var hrEndMonth=visionPlanDataACSize;
		var intidx = $('#tabHr'+curTab+' > tbody > tr').length;
		if(intidx > 0){
			for (var i=0 ; i < intidx ; i++){
				if(!fnDoValidateHr(i)){return false;};
			}
			var hrCnt=0;
			for (var i=0 ; i < intidx ; i++){
				for (var j=0 ; j < hrEndMonth ; j++){
					if(document.getElementById('monthHr'+j+i)){
						if(stringHasValue(document.getElementById('monthHr'+j+i).value)){
							hrCnt++;
						}
					}
				}
			}
			if(hrCnt==0){
				curTab=curTab-1;
			/*	$.msgBox({
				    title:"Error",
				    content:"Please enter value for atleast one month",
				    type:"error",
				    afterClose: function() {
				    	tabs.setActiveTab(curTab);
				    	hideProgressBar();
				    }
				});	
				showAlert(msgError, "Please enter value for atleast one month", "error", '');
				curTab=curTab-1;
				tabs.setActiveTab(curTab);
				return false;*/
	    }
	   	hrCount = document.getElementById('hrCount').value;
	   	
	   	array= new Array();
		arrayMRL= new Array();
		for (intidx=0 ; intidx < hrCount ; intidx++){
			array.push(document.getElementById("txtJobCode" + intidx).value);
			arrayMRL.push(document.getElementById("txtMrlLine" + intidx).value);
		}
		for(var i=0;i<array.length;i++){
			for(var j=i+1;j<array.length;j++){
				if(array[i]==array[j]){
					if(arrayMRL[i]==arrayMRL[j]){
						$.msgBox({
						    title:msgJobCode,
						    content:"Job Code is repeated. Please select different job code",
						    type:"error"
						});		
						return false;
					}
				}
			}
		}
      }
    }
    if(document.getElementById('nfiCount')){
    	nfiCount=document.getElementById('nfiCount').value;
    	if(nfiCount>0){
        	var k=document.getElementById('nfitabID').value;
  			$("#tab"+k+" > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr").find(":input").attr("disabled",false);
    	}
    }
    var tabSequenceHr ='';
    var pillarVal = '';
    var planDataSourceVal=''; 

	if(document.getElementById('tabSequenceCapex'))
		tabSequence = document.getElementById('tabSequenceCapex').value;

	if(document.getElementById('tabSequenceHr'))
		tabSequenceHr = document.getElementById('tabSequenceHr').value;

	if(document.getElementById('pillar'))
		pillarVal = document.getElementById('pillar').value;
   	
	if(document.getElementById('planYear')){
		planYear=document.getElementById('planYear').value;
	}
	if(document.getElementById('planOuc')){
		planOuc=document.getElementById('planOuc').value;
	}
	if(document.getElementById('planDataSource')){
		planDataSource=document.getElementById('planDataSource').value;
	}
	if(document.getElementById('accountOfficer')){
		accountOfficer=document.getElementById('accountOfficer').value;
	}
	if(document.getElementById('visionSbu')){
		visionSbu=document.getElementById('visionSbu').value;
	}
	if(document.getElementById('oucStatus')){
		oucStatus=document.getElementById('oucStatus').value;
	}
	if(document.getElementById('planOuc')){
		field1=document.getElementById('planOuc').value;
	}
	if(document.getElementById('leBook')){
		leBook=document.getElementById('leBook').value;
	}
	if(document.getElementById('country')){
		country=document.getElementById('country').value;
	}
	if(document.getElementById('planDataSourceVal')){
		planDataSourceVal=document.getElementById('planDataSourceVal').value;
	}
	monthCount=visionPlanDataACSize;
	 
	//queryString=queryString+'planYear='+planYear;
	//queryString=queryString+'&planOuc='+planOuc;
	//queryString=queryString+'&planDataSource='+planDataSource;
	//queryString=queryString+'&accountOfficer='+accountOfficer;
	//queryString=queryString+'&visionSbu='+visionSbu;
	queryString=queryString+'&field1='+field1;
	//queryString=queryString+'&oucStatus='+oucStatus;
	queryString=queryString+'&monthCount='+monthCount;
	//queryString=queryString+'&leBook='+leBook;
	//queryString=queryString+'&country='+country;
	queryString=queryString+'&noOfDaysInYear='+noOfDaysInYear;
	queryString=queryString+'&months='+visionPlanDataACSize;
	queryString=queryString+'&tabsArrayC='+tabsArrayC;
	queryString=queryString+'&pillar='+pillarVal;
	queryString=queryString+'&capexCount='+capexCount;
	queryString=queryString+'&hrCount='+hrCount;
	queryString=queryString+'&nfiCount='+nfiCount;
	queryString=queryString+'&tabSeq='+tabSequence;
	queryString=queryString+'&tabSeqHr='+tabSequenceHr;
	queryString=queryString+'&planDataSourceVal='+planDataSourceVal;
	queryString=queryString+'&'+$("#frmBudgetForecastModule").serialize();
	console.log(queryString);
		
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'modifyForecastPlanningModule.html',
 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 	  data:queryString,
 	  beforeSend: function (){
       	 showProgressBar();
      },complete: function (){
         hideProgressBar();
   	  },success: function(output) {
 		 if(output!="" && output!="0"){
		 	  var el = document.createElement( 'div' );
             	  el.innerHTML = output;
              var suc = $(el).find('#strSResult').val();
              var fail = $(el).find('#strEResult').val();
              var date = $(el).find('#tmpDate').val();
              var mkr = $(el).find('#tmpMaker').val();
              if(mkr==0)
            	  mkr='';
              var vrf = $(el).find('#tmpVerifier').val();
              if(vrf==0)
            	  vrf='';
              var planOuc = document.getElementById('planOuc').value;
              if (stringHasValue(suc)){
           		$.msgBox({
   				    title:msgSuccess,
   				    content:suc
   				});
           		$('.slidingDivSelection >  div > #btnSaveClose > tbody > tr > td').css('display','none'); 
   				 		for(var Ctr=0;Ctr<tabCount;Ctr++){
	    							if(document.getElementById('tab'+Ctr+1))
				       				tabs.getItem('tab'+Ctr+1).disable();
	    					}	
   				addButtons('SUCCESS',oucStatus,1);
   				removeButtons();
   		        $("#frmBudgetForecastModule").find("input,select").attr("disabled", "disabled");
	   		 	$('#accountOfficer').trigger("liszt:updated");
	   		 	$('#visionSbu').trigger("liszt:updated");
	   		 	$('#pillar').trigger("liszt:updated");
				$('.slidingDivSelection >  div > #btnSaveClose > tbody > tr > td#imgClose').css('display','inline-block');
           	  }else if(stringHasValue(fail)){
   				showAlert(msgError, fail, "error", '');
   				addButtons('SUCCESS',oucStatus,1);
              }else{
             	showAlert(msgError, msgSysError, "error", '');
   				addButtons('ERROR',oucStatus,1);
              }
	        }
	      }
	  });
}

function sbuChangeHandler(){

   	var planYear ='';
    var planOuc ='';
   	var planDataSource ='';
   	var accountOfficer ='';
   	var pillar = '';
   	var visionSbu ='';
   	var oucStatus ='';
    var field1 ='';
   	var monthCount='';
   	var mrlCount='';
    var country='';
   	var leBook='';
   	var planDataSourceVal='';
   	var visionId='';
   	var tabSequence ='';
    var capexCount ='';
    var hrCount ='';
	var queryString='';
    var tabSequenceHr ='';
    var nfiCount='';
    var factorCount ='';
    var customerId='';
    var customerName='';

    if(document.getElementById('capexCount')){
		if(stringHasValue(document.getElementById('txtCapId0').value) && document.getElementById('capexCount').value == '0'){
	    	document.getElementById('capexCount').value = 1;
	    }
		capexCount = document.getElementById('capexCount').value;
    }
    if(document.getElementById('hrCount')){
	   	 if(stringHasValue(document.getElementById('txtJobCode0').value) && document.getElementById('hrCount').value == '0'){
	    	document.getElementById('hrCount').value = 1;
	    }
	   	hrCount = document.getElementById('hrCount').value;
    }
    if(document.getElementById('factorCount')){
	   	 if(stringHasValue(document.getElementById('txtFactor0').value) && document.getElementById('factorCount').value == '0'){
	    	document.getElementById('factorCount').value = 1;
	    }
	   	factorCount = document.getElementById('factorCount').value;
   }
	 if(document.getElementById('nfiCount')){
	    	nfiCount=document.getElementById('nfiCount').value;
	    	if(nfiCount>0){
	        	var k=document.getElementById('nfitabID').value;
	  			$("#tab"+k+" > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr").find(":input").attr("disabled",false);
	    	}
	    }
	if(document.getElementById('tabSequenceCapex'))
		tabSequence = document.getElementById('tabSequenceCapex').value;

	if(document.getElementById('tabSequenceHr'))
		tabSequenceHr = document.getElementById('tabSequenceHr').value;

	if(document.getElementById('planYear')){
		planYear=document.getElementById('planYear').value;
	}
	if(document.getElementById('planOuc')){
		planOuc=document.getElementById('planOuc').value;
	}
	if(document.getElementById('planDataSource')){
		planDataSource=document.getElementById('planDataSource').value;
	}
	if(document.getElementById('accountOfficer')){
		accountOfficer=document.getElementById('accountOfficer').value;
	}
	if(document.getElementById('pillar')){
		pillar=document.getElementById('pillar').value;
	}
	if(document.getElementById('visionSbu')){
		visionSbu=document.getElementById('visionSbu').value;
	}
	if(document.getElementById('oucStatus')){
		oucStatus=document.getElementById('oucStatus').value;
	}
	if(document.getElementById('planOuc')){
		field1=document.getElementById('planOuc').value;
	}
	if(document.getElementById('leBook')){
		leBook=document.getElementById('leBook').value;
	}
	if(document.getElementById('country')){
		country=document.getElementById('country').value;
	}
	if(document.getElementById('planDataSourceVal')){
		planDataSourceVal=document.getElementById('planDataSourceVal').value;
	}
	if(document.getElementById('visionId')){
		visionId=document.getElementById('visionId').value;
	}
    var visionOUCDesc= document.getElementById('planOucDesc').value;
    
    if(document.getElementById('txtCustomerId')){
		customerId=document.getElementById('txtCustomerId').value;
	}
    if(document.getElementById('txtCustomerName')){
		customerName=document.getElementById('txtCustomerName').value;
	}
	
	monthCount=visionPlanDataACSize;

	//queryString=queryString+'planYear='+planYear;
	//queryString=queryString+'&planOuc='+planOuc;
	//queryString=queryString+'&planDataSource='+planDataSource;
	//queryString=queryString+'&accountOfficer='+accountOfficer;
	//queryString=queryString+'&visionSbu='+visionSbu;
	queryString=queryString+'&field1='+field1;
	//queryString=queryString+'&oucStatus='+oucStatus;
	queryString=queryString+'&monthCount='+monthCount;
	//queryString=queryString+'&leBook='+leBook;
	//queryString=queryString+'&country='+country;
	queryString=queryString+'&noOfDaysInYear='+noOfDaysInYear;
	queryString=queryString+'&months='+visionPlanDataACSize;
	queryString=queryString+'&tabsArrayC='+tabsArrayC;
	queryString=queryString+'&planDataSourceVal='+planDataSourceVal;
	//queryString=queryString+'&visionId='+visionId;
	queryString=queryString+'&pillar='+pillar;
	queryString=queryString+'&capexCount='+capexCount;
	queryString=queryString+'&nfiCount='+nfiCount;
	queryString=queryString+'&factorCount='+factorCount;
	queryString=queryString+'&tabSeq='+tabSequence;
	queryString=queryString+'&tabSeqHr='+tabSequenceHr;
	/*queryString=queryString+'&customerId='+customerId;
	queryString=queryString+'&customerName='+customerName;*/
	queryString=queryString+'&'+$("#frmBudgetForecastModule").serialize();
	
	var Ouc = document.getElementById('Ouc').value;
    var oucStatus = document.getElementById('oucStatus').value;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'saveRetriveForecastPlanningModule.html',
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  data: queryString,
	 	  beforeSend: function (){
      		 showProgressBar();
      	  },complete: function (){
	         hideProgressBar();
              var suc = document.getElementById('strSResult').value;
              var fail = document.getElementById('strEResult').value;
              if (stringHasValue(suc)){
               	 var cenH=$('#center').parent().height();
			     var dataH=cenH  + (50);
			     $('.slidingDivSelection').css('height',dataH+"px");
			     document.getElementById('Ouc').value=Ouc;
			     document.getElementById('oucStatus').value=oucStatus;
			     document.getElementById('planOucDesc').value=visionOUCDesc;
			     addButtons('CLEAR',oucStatus,1);
				     tabGrid(1,'');
				     if(oucStatus== "40" || oucStatus== "30"){
			    		if($("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr").length>0){
					    	$("#tab1 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr").find("input,checkbox,select,img").attr("disabled", true);
						}
						if($("#tab2 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr").length>0){
					    	$("#tab2 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr").find("input,checkbox,select,img").attr("disabled", true);
						}
						if($("#tab3 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr").length>0){
					    	$("#tab3 > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr").find("input,checkbox,select,img").attr("disabled", true);
						}
				     }
              }
              var config = {
           	      '.chosen-select'           : {},
           	      '.chosen-select-deselect'  : {allow_single_deselect:true},
           	      '.chosen-select-no-single' : {disable_search_threshold:10},
           	      '.chosen-select-no-results': {no_results_text:'Oops, nothing found!'},
           	      '.chosen-select-width'     : {width:"95%"}
           	    }
           	    for (var selector in config) {
           	      $(selector).chosen(config[selector]);
           	    }
  	      },success: function(output) {
		 	 if(output!="" && output!="0"){
		 	 	  var el = document.createElement( 'div' );
	             	  el.innerHTML = output;
	              var suc = $(el).find('#strSResult').val();
	              var fail = $(el).find('#strEResult').val();
	              if (stringHasValue(suc)){
	    				$('#lightcontentSelection').html(output);
	           	  }else{
	    				showAlert(msgError, fail, "error", '');
	              }
			}	
 		}
	  });
}

function isValidYTD(e,vfield){
	var key;
	var keychar;
	if (window.event)
		key = window.event.keyCode;
	else if (e)
		key = e.which;
	else
		return true;
	keychar = String.fromCharCode(key);
	keychar = keychar.toUpperCase();
	if ((key==null) || (key==0) || (key==8) || 
		(key==9) || (key==27) )
		return true;
	else if ((("0123456789.-").indexOf(keychar) > -1))
		return true;
	else
		return false;
}

function isValidData(e,vfield){
	var key;
	var keychar;
	if (window.event)
		key = window.event.keyCode;
	else if (e)
		key = e.which;
	else
		return true;
	keychar = String.fromCharCode(key);
	keychar = keychar.toUpperCase();
	if ((key==null) || (key==0) || (key==8) || 
		(key==9) || (key==27) )
		return true;
	else if ((("0123456789.%<>-").indexOf(keychar) > -1))
		return true;
	else
		return false;
}
function fnCapexRemove(idx){
	if(!stringHasValue(document.getElementById('txtCapId'+idx).value)){
		document.getElementById('txtCapexDesc'+idx).value = "";
		document.getElementById('txtCost'+idx).value = "";
		document.getElementById('txtCapTotalUnit'+idx).value = "";
	}
}
function fnJobCodeRemove(idx){
	if(!stringHasValue(document.getElementById('txtJobCode'+idx).value)){
		document.getElementById('txtJobCodeDesc'+idx).value = "";
		document.getElementById('txtCtc'+idx).value = "";
		document.getElementById('txtHrTotalUnit'+idx).value = "";
	}
}
function fnCapexId(idx){
	if (document.getElementById('lstCategory'+idx).value == -1){
		$.msgBox({
		    title:msgCapexTit,
		    content:msgCapexCat,
		    type:"error",
		    afterClose: function() {
			   $('#lstCategory'+idx).chosen().trigger("liszt:activate");
		       document.getElementById('lstCategory'+idx).focus();
	    	}
		});		
		return false;
    }
	var query = "SELECT CAP_LEDGER_ID,LEDGER_DESC,CATEGORY,TRIM(TO_CHAR(COST,'999,999,999,999,999,990.90')) COST1,CATEGORY as Category1,TRIM(TO_CHAR(COST,'999,999,999,999,999,990.90')) COST FROM CAPEX_LEDGER WHERE CAP_STATUS=0";
	var category = document.getElementById("lstCategory"+idx).value;
	var capId= document.getElementById("txtCapId"+idx).value;
	var year = document.getElementById("planYear").value;
	var dataSource = document.getElementById("planDataSourceVal").value;
	query = query +" AND COUNTRY = '"+$('#country').val()+"'";
	query = query +" AND LE_BOOK = '"+$('#leBook').val()+"'";
	if(category != null && category !='-1'){
		query =  query+" AND CATEGORY LIKE ___"+category+"--- ";
	}
	if(stringHasValue(capId)){
		query =  query+" AND CAP_LEDGER_ID LIKE ___"+capId+"---! ";
	}
	if(stringHasValue(year)){
		query =  query+" AND YEAR LIKE ___"+year+"--- ";
	}
	if(dataSource != null && dataSource !='-1'){
		query =  query+" AND DATA_SOURCE LIKE ___"+dataSource+"--- ";
	}
	query = query + " ORDER BY CAP_LEDGER_ID";
	fnQueryString1('lstCategory'+idx,'txtCost'+idx,'txtCapexDesc'+idx,'txtCapId'+idx,msgCapexLedger,msgDescription, "Capex Ledger", query, 6);
}
function fnHrId(idx){
	
	var query = "SELECT JOB_CODE,(SELECT JOB_CODE_DESCRIPTION FROM JOB_CODES WHERE JOB_CODE=T1.JOB_CODE) JOB_CODE_DESC,YEAR,TRIM(TO_CHAR(COST,'999,999,999,999,999,990.90')) COST,(SELECT MRL_Description FROM MRL_LINES WHERE MRL_LINE=T1.MRL_LINE) MRL_Desc,T1.MRL_LINE FROM HR_LEDGER T1 WHERE CAP_STATUS=0";
	var capId= document.getElementById("txtJobCode"+idx).value;
	var year = document.getElementById("planYear").value;
	var dataSource = document.getElementById("planDataSourceVal").value;

	if(stringHasValue(capId)){
		query =  query+" AND JOB_CODE LIKE ___"+capId+"---! ";
	}
	if(stringHasValue(year)){
		query =  query+" AND YEAR LIKE ___"+year+"--- ";
	}
	if(dataSource != null && dataSource !='-1'){
		query =  query+" AND DATA_SOURCE LIKE ___"+dataSource+"--- ";
	}
	query = query + " ORDER BY JOB_CODE,MRL_LINE";
	fnQueryStringHr('txtJobCode'+idx,'txtJobCodeDesc'+idx,'txtMrlLine'+idx,'txtMrlLineDesc'+idx, 'txtCtc'+idx,msgJobCode,msgDescription,msgDescription, "Job Code", query, 6);
}


function fnQueryStringHr(targetField1, targetFieldDesc, targetField2, targetField3,targetField4,header1, header2, header3, title, query, numberOfCol){
	
	var queryString = '';
	queryString=queryString+'&header1='+header1;
	queryString=queryString+'&header2='+header2;
	queryString=queryString+'&header3='+header3;
	
	if(parseInt(numberOfCol)>0){
		queryString=queryString+'&numberOfCols='+numberOfCol;
	}

	queryString=queryString+'&targetField1='+targetField1;
	queryString=queryString+'&targetFieldDesc='+targetFieldDesc;
	queryString=queryString+'&targetField2='+targetField2;
	queryString=queryString+'&targetField3='+targetField3;
	queryString=queryString+'&targetField4='+targetField4;
	

	
	queryString=queryString+'&makerName='+title;
	queryString=queryString+'&query='+query;
	var c=$('#lightcontent').attr('class');
    if(c=='white_overlaycontent'){
    	$(".slidingDiv").slideToggle();
        $(this).toggleClass("expanded");
       
        if(screen.height<=768){
        	$('.white_overlaycontent').toggleClass("expand1");
        }else{
        	$('.white_overlaycontent').toggleClass("expand");
        }
    }
    document.getElementById('lightcontentreview').style.display = 'none';
	document.getElementById('fadecontentreview').style.display = 'none';
	if(ajx_req1){
		ajx_req1.abort();
	}
    	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'MagWindowBudget.html?'+queryString,
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		beforeSend : function() {
			showProgressBar();
		},
		complete : function() {
			hideProgressBar();
			 $('.slidingDiv1 > .display1').dataTable( {
	 		 		"scrollY":"450px",
	 		 		"scrollCollapse": true,
	 		 		"paging": false,
	 		 		"searching": false,
	 		 		"info": false,
	 		 		"ordering": false,
	 		 		"destroy": false
	 		 	});
		},
		success: function(output) {
			if(output!="" && output!="0"){
		 		$('#lightcontentreview').html(output);
	    	}else{
		 		$('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
	    	}
		}
	  });
}

function VerifyRecord(){
	 $.msgBox({
	       title:"Verify",
	       content:msgVerify,
	       type: "confirm",
	       buttons: [{ value: msgSubmitYes }, { value: msgSubmitNo }],
	       success: function (result) {
	           if (result == msgSubmitYes) {
	        	 doVerifyApp();
	           }
	       }
	  });
}	
function doVerifyApp(){
	if(ajx_req1){
	  	ajx_req1.abort();
	 }
	var operation = "Verify";
	var planYear ='';
 var planOuc ='';
	var planDataSource ='';
	var accountOfficer ='';
	var visionSbu ='';
 var field1 ='';
	var oucStatus ='';
	
	if(document.getElementById('planYear')){
		planYear=document.getElementById('planYear').value;
	}
	if(document.getElementById('planOuc')){
		planOuc=document.getElementById('planOuc').value;
	}
	if(document.getElementById('planOuc')){
		field1=document.getElementById('planOuc').value;
	}
	if(document.getElementById('planDataSource')){
		planDataSource=document.getElementById('planDataSource').value;
	}
	if(document.getElementById('accountOfficer')){
		accountOfficer=document.getElementById('accountOfficer').value;
	}
	if(document.getElementById('visionSbu')){
		visionSbu=document.getElementById('visionSbu').value;
	}
	if(document.getElementById('oucStatus')){
		oucStatus=document.getElementById('oucStatus').value;
	}
	var queryString='';
	queryString=queryString+'planYear='+planYear;
	queryString=queryString+'&planOuc='+planOuc;
	queryString=queryString+'&planDataSource='+planDataSource;
	queryString=queryString+'&accountOfficer='+accountOfficer;
	queryString=queryString+'&visionSbu='+visionSbu;
	queryString=queryString+'&field1='+field1;

 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'VerifyForecastPlanningModule.html?'+queryString,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend: function (){
    		showProgressBar();
 	  },complete: function (){
       	hideProgressBar();
       	addButtons(operation,oucStatus,1);
	      },
	 	  success: function(output) {
		 	 if(output!="" && output!="0"){
			 	  var el = document.createElement( 'div' );
	             	  el.innerHTML = output;
               var suc = $(el).find('#strSResult').val();
	              var fail = $(el).find('#strEResult').val();
	              var date = $(el).find('#tmpDate').val();
	              var mkr = $(el).find('#tmpMaker').val();
	              if(mkr==0)
	            	  mkr='';
	              var vrf = $(el).find('#tmpVerifier').val();
	              if(vrf==0)
	            	  vrf='';
	              var planOuc = document.getElementById('planOuc').value;
	              if (stringHasValue(suc)){
	            		$.msgBox({
	    				    title:msgSuccess,
	    				    content:suc
	    				});
						for(var Ctr=0;Ctr<tabCount;Ctr++){
							if(document.getElementById('tab'+Ctr+1))
		       				tabs.getItem('tab'+Ctr+1).disable();
						}
	    				addButtons('SUCCESS',oucStatus,1);
	   					removeButtons();
		   				$("#frmBudgetForecastModule").find("input,select").attr("disabled", "disabled");
		 	   		 	$('#accountOfficer').trigger("liszt:updated");
		 	   		 	$('#visionSbu').trigger("liszt:updated");
		 	   		 	$('#pillar').trigger("liszt:updated");
					 	$('.slidingDivSelection >  div > #btnSaveClose > tbody > tr > td#imgClose').css('display','inline-block');
	           	  }else{
	    				showAlert(msgError, fail, "error", '');
	    				addButtons('ERROR',oucStatus,1);
	              }
		      }
			}
	  });
}

function approveRecord(){
 	if(ajx_req1){
	  	ajx_req1.abort();
   	}
   	var operation = "APPROVE";
    var planYear ='';
    var planOuc ='';
   	var planDataSource ='';
   	var accountOfficer ='';
   	var visionSbu ='';
   	var oucStatus ='';
   	var field1 ='';
   	
	if(document.getElementById('planYear')){
		planYear=document.getElementById('planYear').value;
	}
	if(document.getElementById('planOuc')){
		planOuc=document.getElementById('planOuc').value;
	}
	if(document.getElementById('planDataSource')){
		planDataSource=document.getElementById('planDataSource').value;
	}
	if(document.getElementById('accountOfficer')){
		accountOfficer=document.getElementById('accountOfficer').value;
	}
	if(document.getElementById('visionSbu')){
		visionSbu=document.getElementById('visionSbu').value;
	}
	if(document.getElementById('oucStatus')){
		oucStatus=document.getElementById('oucStatus').value;
	}
	if(document.getElementById('planOuc')){
		field1=document.getElementById('planOuc').value;
	}
	var queryString='';
	queryString=queryString+'planYear='+planYear;
	queryString=queryString+'&planOuc='+planOuc;
	queryString=queryString+'&planDataSource='+planDataSource;
	queryString=queryString+'&accountOfficer='+accountOfficer;
	queryString=queryString+'&visionSbu='+visionSbu;
	queryString=queryString+'&field1='+field1;

    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'approveForecastPlanningModule.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend: function (){
        	 showProgressBar();
     	  },complete: function (){
	       	hideProgressBar();
	       	addButtons(operation,oucStatus,1);
    	  },success: function(output) {
	 	    if(output!="" && output!="0"){
		 	  var el = document.createElement( 'div' );
             	  el.innerHTML = output;
              var suc = $(el).find('#strSResult').val();
              var fail = $(el).find('#strEResult').val();
              var date = $(el).find('#tmpDate').val();
              var mkr = $(el).find('#tmpMaker').val();
              if(mkr==0)
            	  mkr='';
              var vrf = $(el).find('#tmpVerifier').val();
              if(vrf==0)
            	  vrf='';
              var planOuc = document.getElementById('planOuc').value;
              for(var Ctr=0;Ctr<tabCount;Ctr++){
					if(document.getElementById('tab'+Ctr+1))
     				tabs.getItem('tab'+Ctr+1).disable();
			  }
              if (stringHasValue(suc)){
            		$.msgBox({
    				    title:msgSuccess,
    				    content:suc
    				});
            		addButtons('SUCCESS',oucStatus,1);
   				 	removeButtons();
	   				$("#frmBudgetForecastModule").find("input,select").attr("disabled", "disabled");
	 	   		 	$('#accountOfficer').trigger("liszt:updated");
	 	   		 	$('#visionSbu').trigger("liszt:updated");
	 	   		 	$('#pillar').trigger("liszt:updated");
					$('.slidingDivSelection >  div > #btnSaveClose > tbody > tr > td#imgClose').css('display','inline-block');
           	  }else if(stringHasValue(fail)){
    				showAlert(msgError, fail, "error", '');
              }else{
              	    showAlert(msgError, msgSysError, "error", '');
    				addButtons('ERROR',oucStatus,1);
              }
	      }
		}
	  });
}

//Capex Template
function createControls(intVal, profileAdd,curTab){
    for(intIndex = 0; intIndex < intVal; intIndex++){
        if(intIndex==0){
        	 addControls(intIndex,false,true,curTab);
        	 $('#tabCapex'+curTab+' > tbody > tr').each(function( i) {
            	 if(visionPlanDataACSize>0){
     				for(var k=0;k<visionPlanDataACSize;k++){
     					$(this).append('<td><input type="text" maxlength="8" style="text-align:right;width:74px !important;" onkeypress="return blockNonNumbers(this, event, false, false);" onBlur="fnCalcCapexTotal('+intIndex+')" name="month'+k+intIndex+'" id="month'+k+intIndex+'" value="" ></td>');
     				}
     				$(this).append('<td><input type="text" style="text-align:right;overflow:hidden;width:94px !important;" readonly="readonly" name="txtCapexcomments'+intIndex+'" id="txtCapexcomments'+intIndex+'" onclick="fnCapexComments(\'open\','+intIndex+');"  value="" ></td>');
 					$(this).append('<td><input type="text" style="color:blue;text-align:right;width:90px !important;" readonly="readonly" name="capexTotal'+intIndex+'" id="capexTotal'+intIndex+'" value="" ></td>');
             	 }
        	 });
      
         }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
        } 
    }
}
//HR
function createControlsHr(intVal, profileAdd,curTab){
    for(intIndex = 0; intIndex < intVal; intIndex++){
        if(intIndex==0){
        	 addControlsHr(intIndex,false,true,curTab);
        	 $('#tabHr'+curTab+' > tbody > tr').each(function( i) {
            	 if(visionPlanDataACSize>0){
     				for(var k=0;k<visionPlanDataACSize;k++){
     					$(this).append('<td><input type="text" maxlength="8" style="text-align:right;width:74px !important;" onkeypress="return blockNonNumbers(this, event, false, false);" onBlur="fnCalcHrTotal('+intIndex+');" name="monthHr'+k+intIndex+'" id="monthHr'+k+intIndex+'" value="" ></td>');
     				}
     				$(this).append('<td><input type="text" style="color:blue;text-align:right;width:90px !important;" readonly="readonly" name="hrTotal'+intIndex+'" id="hrTotal'+intIndex+'" value="" ></td>');
     				$(this).append('<td><input type="text" style="text-align:right;overflow:hidden;width:94px !important;" readonly="readonly" name="txtcomments'+intIndex+'" id="txtcomments'+intIndex+'" onclick="fnComments(\'open\','+intIndex+');"  value="" ></td>');
             	 }
        	 });
      
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
        }
    }
}
//Capex
function fnCalcCapexTotal(rowNum){
	var capexTotal = 0;
	if(visionPlanDataACSize>0){
		for(var a = 0;a < visionPlanDataACSize;a++){
			var monthValue = replaceingComma(document.getElementById('month'+a+rowNum).value);
			if (stringHasValue(monthValue)){
				capexTotal += parseFloat(monthValue);
			}
		}
		capexTotal = capexTotal * replaceingComma(document.getElementById('txtCost'+rowNum).value);
		if(capexTotal!=0){
			document.getElementById('capexTotal'+rowNum).value = fnAddComma1(Number(capexTotal).toFixed(2),2);
		} 
	} 
}
//HR
function fnCalcHrTotal(rowNum){
	var hrTotal = 0;
	if(visionPlanDataACSize>0){
		for(var a = 0;a < visionPlanDataACSize;a++){
			var monthValue = replaceingComma(document.getElementById('monthHr'+a+rowNum).value);
			if (stringHasValue(monthValue)){
				hrTotal += parseFloat(monthValue);
			}
		}
		hrTotal = hrTotal * replaceingComma(document.getElementById('txtCtc'+rowNum).value);
		document.getElementById('hrTotal'+rowNum).value = fnAddComma1(Number(hrTotal).toFixed(2),2); 
	}
}
//Capex
var tableDataCapex=null;
function fnExtraRecAdder(Obj,curTab){
	elename = '';
	var intidx = 0
		intidx = $('#tabCapex'+curTab+' > tbody > tr').length;
		for (var i=0 ; i < intidx ; i++){
			if(!fnDoValidateCapex(i)){return false;};
		}
		$('#tabCapex'+curTab).dataTable().fnDestroy();
		addControls(intidx,false,true,curTab);
		for(var k=0;k<visionPlanDataACSize;k++){
			$('#tabCapex'+curTab+' > tbody > tr:last').append('<td><input type="text" maxlength="8" style="text-align:right;width:74px !important;" onkeypress="return blockNonNumbers(this, event, false, false);" onBlur="fnCalcCapexTotal('+intidx+')" name="month'+k+intidx+'" id="month'+k+intidx+'" value="" ></td>');
		} 
		$('#tabCapex'+curTab+' > tbody > tr:last').append('<td><input type="text" style="color:blue;text-align:right;width:90px !important" readonly="readonly" name="capexTotal'+intidx+'" id="capexTotal'+intidx+'" value="" ></td>');
		$('#tabCapex'+curTab+' > tbody > tr:last').append('<td><input type="text" style="color:blue;text-align:right;overflow:hidden;width:94px !important;" readonly="readonly" name="txtCapexcomments'+intidx+'" id="txtCapexcomments'+intidx+'" onclick="fnCapexComments(\'open\','+intidx+');"  value="" ></td>');
	 	var config = {
	  	      '.chosen-select'           : {},
	  	      '.chosen-select-deselect'  : {allow_single_deselect:true},
	  	      '.chosen-select-no-single' : {disable_search_threshold:10},
	  	      '.chosen-select-no-results': {no_results_text:'Oops, nothing found!'},
	  	      '.chosen-select-width'     : {width:"95%"}
	  	    }
  	    for (var selector in config) {
  	      $(selector).chosen(config[selector]);
  	    }
	 	var popH=$('.slidingDivSelection').height();
		var tabH=$('.slidingDivSelection > #tableID').height();
		var tabH1=$('.slidingDivSelection > div > #btnSaveClose').height();;
		var dataH=popH - (tabH + tabH1 + 100);
		var tableData=null;
	 	if($("#tab"+curTab+" >  #tabCapex"+curTab+"_wrapper").length>0){
	 		tableDataCapex.fnAdjustColumnSizing(false);
			 var t = setTimeout(function () {
				 tableDataCapex.fnAdjustColumnSizing(false);
				 }, 10);  
		}else{
		    tableDataCapex= $('#tabCapex'+curTab+'').dataTable( {
		    	"scrollY":""+dataH+"px",
				"scrollX":"100%",
				"scrollCollapse": true,
				"paging": false,
				"searching": false,
				"info": false,
				"ordering": false,
				"destroy": false, 
				"bAutoWidth": false
			});
		   /*new $.fn.dataTable.FixedColumns(tableDataCapex, {
			       leftColumns: 4
			});*/
		}
		document.getElementById('capexCount').value=$('#tabCapex'+curTab+' > tbody > tr').length;
}
//HR
var tableDataHr=null;
function fnExtraRecAdderHr(Obj,curTab){
	elename = '';
	var intidx = 0
	intidx = $('#tabHr'+curTab+' > tbody > tr').length;
	for (var i=0 ; i < intidx ; i++){
		if(!fnDoValidateHr(i)){return false;};
	}
	$('#tabHr'+curTab).dataTable().fnDestroy();
	addControlsHr(intidx,false,true,curTab);
	for(var k=0;k<visionPlanDataACSize;k++){
		$('#tabHr'+curTab+' > tbody > tr:last').append('<td><input type="text" maxlength="8" style="text-align:right;width:74px !important;" onkeypress="return blockNonNumbers(this, event, false, false);" onBlur="fnCalcHrTotal('+intidx+');" name="monthHr'+k+intidx+'" id="monthHr'+k+intidx+'" value="" ></td>');
	} 
	    $('#tabHr'+curTab+' > tbody > tr:last').append('<td><input type="text" style="color:blue;text-align:right;overflow:hidden;width:94px !important;" readonly="readonly" name="txtcomments'+intidx+'" id="txtcomments'+intidx+'" onclick="fnComments(\'open\','+intidx+');"  value="" ></td>');
	
		$('#tabHr'+curTab+' > tbody > tr:last').append('<td><input type="text" style="color:blue;text-align:right;width:90px !important;" readonly="readonly" name="hrTotal'+intidx+'" id="hrTotal'+intidx+'" value="" ></td>');
 	var config = {
  	      '.chosen-select'           : {},
  	      '.chosen-select-deselect'  : {allow_single_deselect:true},
  	      '.chosen-select-no-single' : {disable_search_threshold:10},
  	      '.chosen-select-no-results': {no_results_text:'Oops, nothing found!'},
  	      '.chosen-select-width'     : {width:"95%"}
  	    }
 	    for (var selector in config) {
 	      $(selector).chosen(config[selector]);
 	    }
 	var popH=$('.slidingDivSelection').height();
	var tabH=$('.slidingDivSelection > #tableID').height();
	var tabH1=$('.slidingDivSelection > div > #btnSaveClose').height();;
	var dataH=popH - (tabH + tabH1 + 100);
	var tableData=null;
 	if($("#tab"+curTab+" >  #tabHr"+curTab+"_wrapper").length>0){
 		tableDataHr.fnAdjustColumnSizing(false);
		 var t = setTimeout(function () {
			 tableDataHr.fnAdjustColumnSizing(false);
			 }, 10);  
	}else{
		tableDataHr= $('#tabHr'+curTab+'').dataTable( {
	    	"scrollY":""+dataH+"px",
			"scrollX":"auto",
			"scrollCollapse": true,
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false, 
            "bAutoWidth":false
		});
	   /*   new $.fn.dataTable.FixedColumns(tableData, {
		 	leftColumns: 3
		 }); */
	}    
	document.getElementById('hrCount').value=$('#tabHr'+curTab+' > tbody > tr').length;
}
//Factor
function createControlsFactor(intVal, profileAdd,curTab){
    for(intIndex = 0; intIndex < intVal; intIndex++){
        if(intIndex==0){
        	 addControlsFactor(intIndex,false,true,curTab);
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
        }
    }
}
function fnMrlWithTargetType(txtMrlLine, txtMrlLineDesc,title){
	var query = "SELECT MRL_LINE, MRL_DESCRIPTION FROM MRL_LINES WHERE MRL_STATUS = 0 AND SOURCE_TYPE = 0";
	var mrlLine = document.getElementById(txtMrlLine).value;
	if(stringHasValue(mrlLine)){
		query =  query+" AND MRL_LINE LIKE ___"+mrlLine+"---! ";
	}
	query = query + " ORDER BY MRL_LINE";
	fnQueryString(txtMrlLine, '', txtMrlLineDesc, msgMrlLine, msgDescription, '', title, query, 2);		
}
function fnMrlWithSourceType(txtMrlLine, txtMrlLineDesc,title){
	var query = "SELECT MRL_LINE, MRL_DESCRIPTION FROM MRL_LINES WHERE MRL_STATUS = 0 ";
	var mrlLine = document.getElementById(txtMrlLine).value;
	if(stringHasValue(mrlLine)){
		query =  query+" AND MRL_LINE LIKE ___"+mrlLine+"---! ";
	}
	query = query + " ORDER BY MRL_LINE";
	fnQueryString(txtMrlLine, '', txtMrlLineDesc, msgMrlLine, msgDescription, '', title, query, 2);		
}
function fnQueryString(targetField1, targetField2, targetField3, header1, header3, header2, title, query, numberOfCol){
	queryString = '';
	queryString=queryString+'header1='+header1;
	if(stringHasValue(header2)){
		queryString=queryString+'&header2='+header2;
	}
	queryString=queryString+'&header3='+header3;
	if(parseInt(numberOfCol)>0){
		queryString=queryString+'&numberOfCols='+numberOfCol;
	}
	queryString=queryString+'&targetField1='+targetField1;
	queryString=queryString+'&targetFieldDesc='+targetField3;
	if(stringHasValue(targetField2)){
		queryString=queryString+'&targetField2='+targetField2;
	}
	queryString=queryString+'&makerName='+title;
	if(width1 != '')
		queryString=queryString+'&coumnOneWidth='+width1;

	if(width2 != '')
		queryString=queryString+'&coumnTowWidth='+width2;

	if(width3 != '')
		queryString=queryString+'&coumnThreeWidth='+width3;	

	queryString=queryString+'&query='+query;
	fnMagnifierContent(numberOfCol);
}
var queryString='';
var width1 = '';
var width2 = '';
var width3 = '';
function fnMagnifierContent(numberOfCol){
	var c=$('#lightcontent').attr('class');
	if(c=='white_overlaycontent ui-draggable'){

     	$(".slidingDiv").slideToggle();
         $(this).toggleClass("expanded");

         
         if(screen.height<=768){
         	$('.white_overlaycontent').toggleClass("expand1");
         }else{
         	$('.white_overlaycontent').toggleClass("expand");
         }
         $('#lightcontent').removeAttr('style');
         $('#lightcontent').css('display','block');
         $('#lightcontent').css('cursor','move');
         $('#lightcontent').css('z-index','1002');
         var w=$('#center').parent().width();
	 	 var aw=(w-586)/2;
	 	 $('.white_overlaycontent').css('left',aw);
	 	 $('.white_overlaycontent').css('right',aw);
     }
		if(ajx_req1){
			ajx_req1.abort();
		}
    	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'MagnifierWindow.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		data: queryString,
        beforeSend: function (){
        	document.getElementById('lightcontentreview').style.display='none';
        	document.getElementById('fadecontentreview').style.display='none';
   		    showProgressBar();
	  	},complete: function (){
          	hideProgressBar();
			if(numberOfCol==2 || numberOfCol==0){
          		$('.slidingDiv1 > .display1').dataTable( {
     		 		"scrollY":"450px",
     		 		"scrollCollapse": true,
     		 		"paging": false,
     		 		"searching": false,
     		 		"info": false,
     		 		"ordering": false,
     		 		"destroy": false,
     		 		"bAutoWidth": false,
    	            "columns": [
    					{ width: '20%'},{ width: '80%' }
                          ]
     		 	  }); 
          	}else if(numberOfCol==3){
          		$('.slidingDiv1 > .display1').dataTable( {
     		 		"scrollY":"450px",
     		 		"scrollCollapse": true,
     		 		"paging": false,
     		 		"searching": false,
     		 		"info": false,
     		 		"ordering": false,
     		 		"destroy": false,
     		 		"bAutoWidth": false,
    	            "columns": [
		    					{ width: '15%'},{width: '15%'},{ width: '70%' }
                          ]
     		 	  }); 
          	}else{
          		$('.slidingDiv1 > .display1').dataTable( {
     		 		"scrollY":"450px",
     		 		"scrollCollapse": true,
     		 		"paging": false,
     		 		"searching": false,
     		 		"info": false,
     		 		"ordering": false,
     		 		"destroy": false,
     		 		"bAutoWidth": false,
    	            "columns": [
		    					{ width: '10%'},{width: '10%'},{width: '10%'},{ width: '70%' }
                          ]
     		 	  }); 
          	} 
        },success: function(output) {
        	var el = document.createElement( 'div' );
		    el.innerHTML = output;
		    var errorMsg = $(el).find('#txtErrorMsg').val();
        	if(errorMsg != 'Resend'){
	        	if(output!="" && output!="0"){
			 		$('#lightcontentreview').html(output);
		    	}else{
			 		$('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/>.</p>');
		    	}
        	}else{
        		fnMagnifierContent(numberOfCol);
        	}
		}
	  });
}

//Factor
var tableDataFactor=null;
function fnExtraRecAdderFactor(Obj,curTab){
	elename = '';
	var intidx = 0
	intidx = $('#tabFactor'+curTab+' > tbody > tr').length;
	for (var i=0 ; i < intidx ; i++){
		if(!fnDoValidateFactor(i)){return false;};
	}
	$('#tabFactor'+curTab).dataTable().fnDestroy();
	addControlsFactor(intidx,false,true,curTab);
	var config = {
      '.chosen-select'           : {},
      '.chosen-select-deselect'  : {allow_single_deselect:true},
      '.chosen-select-no-single' : {disable_search_threshold:10},
      '.chosen-select-no-results': {no_results_text:'Oops, nothing found!'},
      '.chosen-select-width'     : {width:"95%"}
    }
    for (var selector in config) {
      $(selector).chosen(config[selector]);
    }
 	var popH=$('.slidingDivSelection').height();
	var tabH=$('.slidingDivSelection > #tableID').height();
	var tabH1=$('.slidingDivSelection > div > #btnSaveClose').height();;
	var dataH=popH - (tabH + tabH1 + 100);
	var tableData=null;
 	if($("#tab"+curTab+" >  #tabFactor"+curTab+"_wrapper").length>0){
 		tableDataFactor.fnAdjustColumnSizing(false);
		 var t = setTimeout(function () {
			 tableDataFactor.fnAdjustColumnSizing(false);
			 }, 10);  
	}else{
		tableDataFactor= $('#tabFactor'+curTab+'').dataTable( {
	    	"scrollY":""+dataH+"px",
			"scrollX":"auto",
			"scrollCollapse": true,
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false, 
            "bAutoWidth":false
		});
	   /*   new $.fn.dataTable.FixedColumns(tableData, {
		 	leftColumns: 3
		 }); */
	}    
	document.getElementById('factorCount').value=$('#tabFactor'+curTab+' > tbody > tr').length;
}

function fnCalcTotalUnitCost(idx){
	var totalCapUnit = 0;
	var costPerUnit = 0;
	var totalCost = 0;
	if(stringHasValue(document.getElementById('txtCapTotalUnit'+idx).value) && document.getElementById('txtCapTotalUnit'+idx).value != 0){
		for(var ct=0;ct < 12;ct++){
			$('#month'+ct+idx).val('');
			$('#month'+ct+idx).attr('disabled','disabled');
		}
		totalCapUnit = replaceingComma(document.getElementById('txtCapTotalUnit'+idx).value);
		costPerUnit = replaceingComma(document.getElementById('txtCost'+idx).value);
		totalCost = totalCapUnit * costPerUnit;  
		document.getElementById('capexTotal'+idx).value = fnAddComma1(Number(totalCost).toFixed(2),2);
	}else{
		for(var ct=0;ct < 12;ct++){
			$('#month'+ct+idx).removeAttr('disabled');
		}
		fnCalcCapexTotal(idx);
	}
}
function fnCalcTotalStaffCost(idx){
	var totalHrUnit = 0;
	var costPerHrUnit = 0;
	var totalCostHr = 0;
	if(stringHasValue(document.getElementById('txtHrTotalUnit'+idx).value) && document.getElementById('txtHrTotalUnit'+idx).value != 0){
		for(var ct=0;ct < 12;ct++){
			$('#monthHr'+ct+idx).val('');
			$('#monthHr'+ct+idx).attr('disabled','disabled');
		}
		totalCapHrUnit = replaceingComma(document.getElementById('txtHrTotalUnit'+idx).value);
		costPerHrUnit = replaceingComma(document.getElementById('txtCtc'+idx).value);
		totalCostHr = totalCapHrUnit * costPerHrUnit;  
		document.getElementById('hrTotal'+idx).value = fnAddComma1(Number(totalCostHr).toFixed(2),2);
	}else{
		for(var ct=0;ct < 12;ct++){
			$('#monthHr'+ct+idx).removeAttr('disabled');
		}
		fnCalcHrTotal(idx);
	}
}
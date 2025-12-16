<%@page import="com.vision.vb.AccountsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.FinDlyEnrichmentsVb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.FinDlyEnrichmentsWb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<script src="js/jquery-ui.js"></script>
<%	/* JSP Variables Initialisation */
  	String strResult       = "";
    ArrayList<FinDlyEnrichmentsVb> arrListMain1  = null;
  	long recordmaker           = 0;
  	long Maker           = 0;
  	int intApproveEnabling = 0;
  	int intRecCount        = 0;
  	int Ctr                = 0;
  	int index=0;
  	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
  	String strSeverity = "";
  	String actionType="Clear";
	ArrayList<NumSubTabVb> statusAC1 = null;
  	int pageSize = 1;
  	VisionUsersVb visionUsersVb = new VisionUsersVb();
  	String strArrFlag[]    = null;
	String strLastMove     = "NEXT";
	int intDisplaySize     = 1;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	FinDlyEnrichmentsVb finDlyEnrichmentsVb = null;
	FinDlyEnrichmentsVb vObjTemp = null;
	HttpSession httpses = request.getSession();
	ExceptionCode exceptionCode = null;
	String currentYearMonthAC1 = null;
	FinDlyEnrichmentsVb  vObjMain = null;
	FinDlyEnrichmentsVb  vObjAdj= new FinDlyEnrichmentsVb();
	if("Clear".equalsIgnoreCase(actionType)){
		finDlyEnrichmentsVb = new FinDlyEnrichmentsVb();
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			statusAC1 = (ArrayList) list.get(5);
			currentYearMonthAC1=(String) list.get(3);
		}		
	}
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		finDlyEnrichmentsVb = (FinDlyEnrichmentsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
		}else{
			strSeverity = "F";
			 if(!"Delete".equalsIgnoreCase(actionType)){
			if(strResult.indexOf("]; ORA-")>0)
			strResult = strResult.substring(0, strResult.indexOf("]; ORA-"));
		}
		else{strResult="";}
		
		}
		arrListMain1 = (ArrayList)exceptionCode.getResponse();
		if(arrListMain1==null)
			arrListMain1 = new ArrayList();
		if(arrListMain1.size()>0){
			intRecCount = arrListMain1.size();
			vObjAdj=(FinDlyEnrichmentsVb)arrListMain1.get(index);
		}
		
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		finDlyEnrichmentsVb = (FinDlyEnrichmentsVb)exceptionCode.getOtherInfo();
	}
 	int index1= (finDlyEnrichmentsVb.getInternalStatus()==0 ? 1: finDlyEnrichmentsVb.getInternalStatus());
 	String displayMessage = (((index1-1) * pageSize) +1)   + " to " + ((index1 * pageSize) > intRecCount ? intRecCount : (index1 * pageSize)) + " of " + intRecCount;
 %>

<script>





$(function(){ // DOM READY shorthand

	$('#show_hide').click(function( e ){
        e.preventDefault();
       	/* if(document.getElementById('lightcontentreview')){
        	document.getElementById('lightcontentreview').style.display='none';
        	document.getElementById('fadecontentreview').style.display='none';
        } */
    	$(".slidingDiv").slideToggle();
        $(this).toggleClass("expanded");
        if(screen.height<=768){
        	$('.white_overlaycontent').toggleClass("expand1");
        }else{
        	$('.white_overlaycontent').toggleClass("expand");
        }
        $('#dialog1').removeAttr('style');
        $('#dialog1').css('display','block');
        $('#dialog1').css('cursor','move');
        $('#dialog1').css('z-index','1002');
        var w=$('#center').parent().width();
		var aw=(w-586)/2;
		$('.white_overlaycontent').css('left',aw);
		$('.white_overlaycontent').css('right',aw);
    });
});

$( "#dialog1" ).draggable({
   	    containment: "body",
   	    cursor: "move",
   	    handle:".wowwindow-controlbar"
});
/* $( "#dialog1" ).draggable({ handle: ".wowwindow-controlbar" });
$( "#mag_winpopup" ).draggable({ handle: ".wowwindow-controlbar" });
 */

actionType = '<%=actionType%>';
verificationReq = '<%=vObjAdj.isVerificationRequired()%>';
Maker = '<%=visionUsersVb.getVisionId()%>';
recordmaker= '<%=vObjAdj.getMaker()%>';
function navPageprev(d){
	 var tab="";
	 $( "#tableIDposting > table" ).each(function(i, selected) {
		  if ($(this).css("display") == "block") {
		      var tableID=$(this).attr('class');
		      tab=tableID.split("tableIDposting");
		   }
		 });
		if(validatePostingStaticFields(tab[1])){
	    $( "#tableIDposting > table" ).each(function(i, selected) {
		  if ($(this).css("display") == "block") {
		      var tableID=$(this).attr('class');
		      tab=tableID.split("tableIDposting");
		   }
		 });
	 	 tab=tab[1]-1;
	 	 var counter1=tab;
	 	 counter1++;
		 if($("#tableIDposting > tableIDposting"+tab+"")){
		   $('#tableIDposting > table').css('display','none');   
	 	   $('#tableIDposting > .tableIDposting'+tab+'').css('display','block'); 
	 	   var c= counter1+" to "+counter1+" of "+$( "#tableIDposting > table" ).length;
	 	  var s='<%=arrListMain1.size()%>';
	 	  if(s >=1 &&  <%=finDlyEnrichmentsVb.getPendingRecordCount()%><=0){
	 	         $('#imgSaveAll1').css('display','inline-block');
	 	         $('#imgSave1').css('display','inline-block');
	 	         $('#tdSaveAll').css('width', '10%');
	 	          $('#tdAuthorize').css('width', '10%');
	 	         $('#btnOnlyClose').css('width', '45%');
		     }else{
		         $('#imgSave1').css('display','inline-block');
		         $('#btnOnlyClose').css('width', '45%');
		     }
		     if(s >=1 &&  <%=finDlyEnrichmentsVb.getPendingRecordCount()%>>0){
	 	         $('#imgSaveAll1').css('display','inline-block');
	 	         $('#imgSave1').css('display','inline-block');
	 	         $('#tdSaveAll').css('width', '10%');
	 	          $('#tdAuthorize').css('width', '10%');
	 	          $('#tdClear').css('width', '10%');
	 	         $('#btnOnlyClose').css('width', '45%');
		     }else{
		         $('#imgSave1').css('display','inline-block');
		         $('#btnOnlyClose').css('width', '55%');
		     }
		     if(actionType=='Authorize' && $('#txtstrSeverity').val()=='S' ){
		         $('#imgSaveAll1').css('display','none');
	 	         $('#imgSave1').css('display','none');
	 	         $('#tdSaveAll').css('width', '10%');
	 	          $('#tdAuthorize').css('width', '10%');
	 	         $('#btnOnlyClose').css('width', '0%');
			     $('#tdClose').css('width', '45%');
		     }
		   <% if(finDlyEnrichmentsVb.getPendingRecordCount()<=0 && arrListMain1.size() > 0 && arrListMain1 != null && "QueryResults".equalsIgnoreCase(actionType)){%>
		          $('#btnOnlyClose').css('width', '55%');
				 <%}%> 
			 
		 	  if(tab==0){
			     $('.pagination').html('<tr class="row1" id="displayadj"> <td  class="rgt" style="visibility:visible;width: 10%;" ><img id = "imgprevious"  src="images/prev_off.gif" ></td><td width="10%" nowrap="" style="visibility: visible;color:#000;font-weight: bold;">'+ c+'</td><td  class="rgt" style="visibility:visible;cursor: pointer;width: 10%;" ><img id = "imgprevious" onclick="navPagenext(-1)" style="cursor:hand;"  src="images/next_on.gif"  ></td>');
			  }else{
				 $('.pagination').html('<tr class="row1" id="displayadj"><td  class="rgt" style="visibility:visible;cursor: pointer;width: 10%;" ><img id = "imgprevious" onclick="navPageprev(-1)" style="cursor:hand;"  src="images/prev_on.gif"  ></td> <td width="10%" nowrap="" style="visibility: visible;color:#000;font-weight: bold;">'+ c+'</td><td  class="left" style="visibility:visible;cursor: pointer;width: 10%;" ><img id = "imgprevious"  onclick="navPagenext(-1)"  src="images/next_on.gif" ></td>');
			   	}
		   }
	   
		 }
}
function navPagenext(d){

	 var tab="";
	 var tablelast="";
	 $( "#tableIDposting > table" ).each(function(i, selected) {
		  if ($(this).css("display") == "block") {
		      var tableID=$(this).attr('class');
		      tab=tableID.split("tableIDposting");
		   }
		 });
		if(validatePostingStaticFields(tab[1])){
	 if($( "#tableIDposting > table" ).length>0){
		 var tablelast=$( "#tableIDposting > table:last" ).attr("class");
		 tablelast=tablelast.split("tableIDposting");
 	}
 	
 	
	 $( "#tableIDposting > table" ).each(function(i, selected) {
		  if ($(this).css("display") == "block") {
		     var tableID=$(this).attr('class');
		      tab=tableID.split("tableIDposting");
		   }
		 });
	 	 tab[1]++;
	 	 tab=tab[1];
	 	 var counter= tab;
	 	 counter++;
		 if($("#tableIDposting > tableIDposting"+tab+"")){
		   $('#tableIDposting > table').css('display','none');   
	 	   $('#tableIDposting > .tableIDposting'+tab+'').css('display','block'); 
			 var c= counter+" to "+counter+" of "+$( "#tableIDposting > table" ).length;
			 var s='<%=arrListMain1.size()%>';
	   		 if(s >=1 &&<%=finDlyEnrichmentsVb.getPendingRecordCount()%><=0 ){
	   		     $('#imgSaveAll1').css('display','inline-block');
	 	         $('#imgSave1').css('display','inline-block');
	 	         $('#tdSaveAll').css('width', '10%');
	 	          $('#tdAuthorize').css('width', '10%');
	             $('#btnOnlyClose').css('width', '45%');
		     }else{
		             $('#imgSave1').css('display','inline-block');
		             $('#btnOnlyClose').css('width', '45%');
		     }
		     
		     if(s >=1 &&<%=finDlyEnrichmentsVb.getPendingRecordCount()%>>0 ){
	   		     $('#imgSaveAll1').css('display','inline-block');
	 	         $('#imgSave1').css('display','inline-block');
	 	         $('#tdSaveAll').css('width', '10%');
	 	          $('#tdAuthorize').css('width', '10%');
	 	          $('#tdClear').css('width', '10%');
	              $('#btnOnlyClose').css('width', '45%');
		     }else{
		             $('#imgSave1').css('display','inline-block');
		             $('#btnOnlyClose').css('width', '55%');
		     }
		     if(actionType=='Authorize' && $('#txtstrSeverity').val()=='S' ){
		            $('#imgSaveAll1').css('display','none');
		             $('#tdSaveAll').css('width', '10%');
	 	            $('#imgSave1').css('display','none');
	 	            $('#tdAuthorize').css('width', '10%');
	 	           
	 	            $('#btnOnlyClose').css('width', '0%');
		          	$('#tdClose').css('width', '49%');
		     }
		     
		     <% if(finDlyEnrichmentsVb.getPendingRecordCount()<=0 && arrListMain1.size() > 0 && arrListMain1 != null && "QueryResults".equalsIgnoreCase(actionType)){%>
		          $('#btnOnlyClose').css('width', '55%');
				 <%}%>  
	 	     if(tab==tablelast[1]){
			     $('.pagination').html('<tr class="row1" id="displayadj"> <td  class="rgt" style="visibility:visible;cursor: pointer;width: 10%;" ><img id = "imgprevious" onclick="navPageprev(-1)" style="cursor:hand;"  src="images/prev_on.gif"  ></td> <td width="10%" nowrap="" style="visibility: visible;color:#000;font-weight: bold;">'+ c+'</td><td  class="left" style="cursor: default;width: 10%;" ><img id = "imgprevious"  src="images/next_off.gif"  ></td>');
			    
	 	     }else{
		       $('.pagination').html('<tr class="row1" id="displayadj"><td  class="rgt" style="visibility:visible;cursor: pointer;width: 10%;" ><img id = "imgprevious" onclick="navPageprev(-1)" style="cursor:hand;"  src="images/prev_on.gif"  ></td> <td width="10%" nowrap="" style="visibility: visible;color:#000;font-weight: bold;">'+ c+'</td><td  class="left" style="visibility:visible;cursor: pointer;width: 10%;" ><img id = "imgprevious"  onclick="navPagenext(-1)"  src="images/next_on.gif" ></td>');
	   		}
		   }
	    
		 }
}

function refreshDataProvider1(start,tab){
    document.getElementById("isPagination").value = "true";
	document.getElementById("txtCurrentPage").value = start;
	document.getElementById("txtInternalStatus").value = start;
	var siz='<%=arrListMain1.size()%>';
	if(siz>1){
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
		document.getElementById('dialog1').style.display='block';
	   	var queryString = '';
	   	document.getElementById("txtInternalStatus").value = start;  
		varRunStatus=document.getElementById('lstRunStatus').value;
		queryString=queryString+'&runStatus='+varRunStatus;
		queryString =queryString+'&'+$("#frmFinDlyEnrichmentsAdj").serialize();
	   	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupFinDlyEnrichments.html?'+queryString,
			 	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			 	beforeSend: function (){
         			showProgressBar();
      			},complete: function (){
		    		hideProgressBar();
     			},
			 	  success: function(output) {
				 	 if(output!=""){
					 	  var el = document.createElement( 'div' );
					      el.innerHTML = output;
						  var out = $(el).find('.pagination').html();
						  $('.pagination').html(out);
						  if(start==0){
							  start='<%=arrListMain1.size()%>';
						  }
	                	  var dispId=start-1;
	                   	  $('#tableIDposting > table').css('display','none'); 
	                	  $('#tableIDposting > .tableIDposting'+dispId+'').css('display','block'); 
				      }else{
				 		$('#dialog1').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
				      }
		 			}
			  });
	}else{
		  $('#tableIDposting > table').css('display','none'); 
 	  	  $('#tableIDposting > .tableIDposting'+tab+'').css('display','block'); 
 	    
		if(tab=="1"){
			tab="0";
			  $('.rgt').html('<img id = "imgprevious" src="images/prev_off.gif"  >');
			  $('.left').html('<img id = "imgprevious" onclick="navPageprev(-1)" src="images/next_on.gif" style="cursor:hand;width:10%" >');
			  var c= <%=arrListMain1.size()+1%>+" to "+<%=arrListMain1.size()+1%>+" of "+<%=arrListMain1.size()+1%>;
			  $('.pagination').html('<tr class="row1" id="displayadj"><td  class="rgt" style="visibility:visible;cursor: pointer;width: 10%;" ><img id = "imgprevious" onclick="navPageprev(-1)" src="images/prev_off.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;"></td><td width="10%" nowrap="" style="visibility: visible;color:#000;font-weight: bold;">'+ c+'</td><td  class="left" style="visibility:visible;" ><img id = "imgprevious" onclick="navPagenext(-1)" src="images/next_on.gif" style="cursor:hand;" ></td>');
			
		}else{
			tab="1";
			  $('.rgt').html('<img id = "imgprevious" onclick="navPagenext(-1)" style="cursor:hand;width:10%"  src="images/prev_on.gif"  >');
			  $('.left').html('<img id = "imgprevious"  src="images/next_off.gif" >');
			  var c= <%=arrListMain1.size()+1%>+" to "+<%=arrListMain1.size()+1%>+" of "+<%=arrListMain1.size()+1%>;
			     $('.pagination').html('<tr class="row1" id="displayadj"><td  class="rgt" style="visibility:visible;cursor: pointer;width: 10%;" ><img id = "imgprevious" onclick="navPagenext(-1)" style="cursor:hand;"  src="images/prev_on.gif"  ></td><td width="10%" nowrap="" style="visibility: visible;color:#000;font-weight: bold;">'+ c+'</td><td  class="left" style="visibility:visible;" ><img id = "imgprevious"  src="images/next_off.gif" ></td>');
		}
	}
}
function validatePostingStaticFields(idx){
	if(!stringHasValue(document.getElementById('txtAdjContractId'+idx+'').value)){
		showAlert("<message:message code='ContractId' javaScriptEscape='true' />", "<message:message code='alertPleaseentervalueforContractId' javaScriptEscape='true' />", "error", 'txtAdjContractId'+idx+'');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtAdjCustomerId'+idx+'').value)){
		showAlert("<message:message code='customerId' javaScriptEscape='true' />", "<message:message code='alertPleaseentervalueforCustomerId' javaScriptEscape='true' />", "error", 'txtAdjCustomerId'+idx+'');
		return false;
	}
	validateContractId(idx); 
	if(!stringHasValue(document.getElementById('txtAdjCostCenter'+idx+'').value) && <%=finDlyEnrichmentsVb.getEnableCostCenter()%>){
	   showAlert("<message:message code='costCenter' javaScriptEscape='true' />", "<message:message code='alertPleaseentervalueforCostCenter' javaScriptEscape='true' />", "error", 'txtAdjCostCenter'+idx+'');
       return false; 
		} 
	if(!stringHasValue(document.getElementById('txtAdjTranAmount'+idx+'').value)|| Number(document.getElementById('txtAdjTranAmount'+idx+'').value) <=0){
		showAlert("<message:message code='tranAmt' javaScriptEscape='true' />", "<message:message code='alertPleaseentervalueforTransactionAmount' javaScriptEscape='true' />", "error", 'txtAdjTranAmount'+idx+'');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtAdjTranParticular'+idx+'').value )){
		document.getElementById('txtAdjTranParticular'+idx+'').value='<%=finDlyEnrichmentsVb.getTranParticular()%>'
	}
	return true;
	
}
function fncreatePostings(){
	var createPost=document.getElementById('createPost').value;
	var offSet=document.getElementById('htxtoffset1').value;
	var lenght=$("#tableIDposting > table").length;
	if(createPost==''){
	  document.getElementById('createPost').value="Post";
	if(actionType == 'QueryResults'|| actionType == 'Delete'|| actionType == 'Authorize'||actionType == 'Save'|| actionType == 'Saveall'||actionType == 'Delete1'){
		var len=$("#tableIDposting > table").length;
		if(len=="0"){
			addControls('0');
    		$('#tableIDposting > .tableIDposting0').css('display','block'); 
	 	 		offSet++;
	 	 		document.getElementById('htxtoffset1').value=offSet;
	 	 	if('<%=vObjAdj%>'!=null){
	  			fnSetValues('0');
	 		}
	 	if($("#tableIDposting > table").length == 1){
	 	    $('#imgDelete1').css('display','inline-block');
	 	    $('#imgSave1').css('display','inline-block');
	 	    $('#btnOnlyClose').css('width', '45%');
	 	    $('#tdClose').css('width', '10%');
	 	    $('#tdClear').css('width', '30%');
		}
		if($("#tableIDposting > table").length > 1){
	 	    $('#imgSaveAll1').css('display','inline-block');
	 	    $('#tdSaveAll').css('width', '10%');
	 	    $('#btnOnlyClose').css('width', '45%');
		}	 
	}else{
 			var count= document.getElementById('htxtoffset1').value;
 			var tab="";
		 	$( "#tableIDposting > table" ).each(function(i, selected) {
				if ($(this).css("display") == "block") {
			    	var tableID=$(this).attr('class');
			     	tab=tableID.split("tableIDposting");
			   	}
			}); 
		 	var leng= $('#tableIDposting > table').length; 
		  	if(leng>0){
				$( "#tableIDposting > table" ).each(function(i, selected) {
					if ($(this).css("display") == "block") {
						var tableID=$(this).attr('class');
						leng=tableID.split("tableIDposting");
				    }
				}); 
	    		var siz=$('#tableIDposting > table').length;
			if(siz>0){ 
				if( validatePostingStaticFields(leng[1])){
			 		addControls('<%=arrListMain1.size()%>');
			 		$('#tableIDposting > table').css('display','none'); 
			 		$('#tableIDposting > .tableIDposting'+siz+'').css('display','block');
		   	 		document.getElementById('txtCurrentPage').value='<%=arrListMain1.size()%>';
		   	 		if(siz=="1"){
				 		var c= <%=arrListMain1.size()+1%>+" to "+<%=arrListMain1.size()+1%>+" of "+<%=arrListMain1.size()+1%>;
			     		$('.pagination').html('<tr class="row1" id="displayadj"><td  style="padding-left:10px; width:10% ;visibility: visible;color:#000;font-weight: bold;" >'+ c+'</td><td  class="rgt" style="visibility:visible;cursor: pointer;" ><img id = "imgprevious" onclick="navPageprev(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;"></td><td  class="left" style="visibility:visible;" ><img id = "imgprevious" onclick="" src="images/next_off.gif" title="" ></td>');
			  		}
	        		var index1 = parseInt(document.getElementById("txtInternalStatus").value);
	        			if(index1 == 0)
		  				index1 = index1 + 1;
			  		document.getElementById("txtCurrentPage").value = index1;
			  		document.getElementById("txtInternalStatus").value = index1;
			  }
			}
 			if('<%=vObjAdj%>'!= null){
 				fnSetValues('<%=arrListMain1.size()%>');
			}
 			sessionStorage.setItem("popup",''); 
       		fnClearPop();
    		}
        	var size1='<%=arrListMain1.size()%>';
    		if(size1 >=1){
    		
    		  $('#imgSave1').css('display','inline-block');
    		   $('#tdSaveAll').css('width', '10%');
    		  $('#imgSaveAll1').css('display','inline-block');
    		  $('#btnOnlyClose').css('width', '45%');
    	 	}
    		document.getElementById("txtInternalStatus").value = siz;
	   	}
	}
 }
 else{
 		var size = new Array();
		var size1= $('#tableIDposting > table').length;
		if(size1>0){
	    	 $("#tableIDposting > table" ).each(function(i, selected) {
	    		 if($(this).css("display") == "block") {
				     var tableID=$(this).attr('class');
				     size=tableID.split("tableIDposting");
				    }
			});
			if(!validatePostingStaticFields(size[1])){return false;}
				var ches=size[1];
	    	 	size[1]++;
	    	 	var tabsize=size[1]++;
 			 	addControls(size1);
 			 	if('<%=vObjAdj%>'!= null){
		 			fnSetValues(size1);
			 	}
 			   var check= $('#tableIDposting > table:last').attr('class');  
 		    	$('#tableIDposting > table').css('display','none'); 
 		    	$('#tableIDposting > .'+check+'').css('display','block'); 
		    	    $('#imgSave1').css('display','inline-block');
   		        $('#imgDelete1').css('display','inline-block');
   		        $('#btnOnlyClose').css('width', '45%');
	  		document.getElementById("txtInternalStatus").value = tabsize;
		}
	}
		var maxsize= $('#tableIDposting > table').length; 
		$( "#tableIDposting > table" ).each(function(i, selected) {
			 if ($(this).css("display") == "block") {
			     var tableID=$(this).attr('class');
			     maxsize=tableID.split("tableIDposting");
			 }
		}); 
		if(maxsize[1]=="0"){
		 	 document.getElementById('txtmaxEnrichSeq'+maxsize[1]+'').value =offSet;
		 	 if(offSet > 1){
		 	 	document.getElementById('txtEnrichSeq'+maxsize[1]+'').value =parseInt($('#txtmaxEnrichSeq').val()) + 1;
		 	 	$('#txtmaxEnrichSeq').val(parseInt($('#txtmaxEnrichSeq').val()) + 1);
		 	 }else if(offSet == 1){
		 	 	document.getElementById('txtEnrichSeq'+maxsize[1]+'').value =offSet;
		 	 }
		     
		}else{
		        $('#imgSaveAll1').css('display','inline-block');
		    	$('#tdSaveAll').css('width', '10%');
		    	$('#tdClear').css('width', '10%');
		    	if(actionType == 'Authorize'){
		        $('#btnOnlyClose').css('width', '55%');
		        }
		        else{
		         $('#btnOnlyClose').css('width', '45%');
		        }
		 	var ches=maxsize[1]-1;
			var tabsize=maxsize[1];
			var chesVal= document.getElementById('txtEnrichSeq'+ches+'').value;
			chesVal++;
			offSet++
		    document.getElementById('txtmaxEnrichSeq'+tabsize+'').value =chesVal;
		    document.getElementById('txtEnrichSeq'+tabsize+'').value =parseInt($('#txtmaxEnrichSeq').val()) + 1;
		    $('#txtmaxEnrichSeq').val(parseInt($('#txtmaxEnrichSeq').val()) + 1);
		    maxsize[1]++;
			var tabsize1=maxsize[1]++;
			var c= tabsize1+" to "+tabsize1+" of "+tabsize1;
			document.getElementById('htxtoffset1').value=tabsize1;
			$('.pagination').html('<tr class="row1" id="displayadj"><td  class="rgt" style="visibility:visible;cursor: pointer;width: 10%;" ><img id = "imgprevious" onclick="navPageprev(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;"></td><td width="10%" nowrap style="visibility: visible;color:#000;font-weight: bold;" >'+ c+'</td><td  class="left" style="visibility:visible;" ><img id = "imgprevious" onclick="" src="images/next_off.gif" title="" ></td>');
		}
	var len= $('#tableIDposting > table').length;  
	if(len>0){
    	var enablecost='<%=finDlyEnrichmentsVb.getEnableCostCenter()%>';
    	 $( "#tableIDposting > table" ).each(function(i, selected) {
    	  	if(($('#txtAdjContractId'+i).val() =='0' && $('#txtAdjCustomerId'+i).val()=='D000')||<%=finDlyEnrichmentsVb.getEnableCostCenter()%>){
		$('.tableIDposting'+i+' > tbody > tr > td > #txtAdjCostCenter'+i+'').removeAttr('readonly');
		$('.tableIDposting'+i+' > tbody > tr > td > #txtAdjCostCenter'+i+'').css('background-color','white');
		$('.tableIDposting'+i+' > tbody > tr > td > #imgAdjCostCenter'+i+'').attr("onClick","fnBlock(); fnCostCenter('txtAdjCostCenter"+ i + "', '', '<message:message code='costCenter'/>')");
		$('.tableIDposting'+i+' > tbody > tr > td > #imgAdjCostCenter'+i+'').css('cursor','pointer');	
	}
	else{
	    $('.tableIDposting'+i+' > tbody > tr > td > #txtAdjCostCenter'+i+'').attr('readonly','readonly');
		$('.tableIDposting'+i+' > tbody > tr > td > #txtAdjCostCenter'+i+'').css('background-color','#eee');
		$('.tableIDposting'+i+' > tbody > tr > td > #imgAdjCostCenter'+i+'').removeAttr('onClick');
		$('.tableIDposting'+i+' > tbody > tr > td > #imgAdjCostCenter'+i+'').css('cursor','default'); 
	}
	if(!stringHasValue($('#txtAdjContractId'+i).val()) || !stringHasValue($('#txtAdjCustomerId'+i).val())){
		$('.tableIDposting'+i+' > tbody > tr > td > #txtAdjCostCenter'+i+'').val("");
		$('.tableIDposting'+i+' > tbody > tr > td > #txtAdjCostCenter'+i+'').attr('readonly','readonly');
		$('.tableIDposting'+i+' > tbody > tr > td > #txtAdjCostCenter'+i+'').css('background-color','#eee');
		$('.tableIDposting'+i+' > tbody > tr > td > #imgAdjCostCenter'+i+'').removeAttr('onClick');
		$('.tableIDposting'+i+' > tbody > tr > td > #imgAdjCostCenter'+i+'').css('cursor','default');
	}
			 
		}); 
	}
   var len= $('#tableIDposting > table').length;  
   document.getElementById('htxtoffset1').value=offSet;
    if(len>0){
	  var minlen=len-1;
    	 if('<%=vObjAdj%>'!= null){
 			fnSetValues(minlen);
	 	}
	    var check= $('#tableIDposting > table:last').attr('class');  
    	$('#tableIDposting > table').css('display','none');
    	$('#tableIDposting > .'+check+'').css('display','block');
    }
    for(var d = 0;d < len ;d++){
    	$('#tableIDposting'+minlen+' > table').css('display','none');
    	$('#tableIDposting > table:last');
    }
    
     
   <% if(finDlyEnrichmentsVb.getPendingRecordCount()<=0 && arrListMain1.size() > 0 && arrListMain1 != null && "QueryResults".equalsIgnoreCase(actionType)){%>
        $('#btnOnlyClose').css('width', '55%');
 <%}%>  
 } 
 function validateContractId(idx){
	if(trim(document.getElementById('txtAdjContractId'+idx+'').value) == '0'){
		document.getElementById('txtAdjCustomerId'+idx+'').value = 'D000';
	}
	else if(!stringHasValue(document.getElementById('txtAdjCustomerId'+idx+'').value) && stringHasValue(document.getElementById('txtAdjContractId'+idx+'').value)){
		fnContractId('txtAdjContractId'+idx+'', 'txtAdjCustomerId'+idx +'', 'txtCountry', 'txtLeBook', '<message:message code='ContractId'/>');
	}
	enableCostCenter(idx);
}
function enableCostCenter(idx){
	if(($('#txtAdjContractId'+idx).val() =='0' && $('#txtAdjCustomerId'+idx).val()=='D000')||<%=finDlyEnrichmentsVb.getEnableCostCenter()%>){
		$('.tableIDposting'+idx+' > tbody > tr > td > #txtAdjCostCenter'+idx+'').removeAttr('readonly');
		$('.tableIDposting'+idx+' > tbody > tr > td > #txtAdjCostCenter'+idx+'').css('background-color','white');
		$('.tableIDposting'+idx+' > tbody > tr > td > #imgAdjCostCenter'+idx+'').attr("onClick","fnBlock();fnCostCenter('txtAdjCostCenter"+ idx + "', '', '<message:message code='costCenter'/>')");
		$('.tableIDposting'+idx+' > tbody > tr > td > #imgAdjCostCenter'+idx+'').css('cursor','pointer');	
	}
	else{
	    $('.tableIDposting'+idx+' > tbody > tr > td > #txtAdjCostCenter'+idx+'').attr('readonly','readonly');
		$('.tableIDposting'+idx+' > tbody > tr > td > #txtAdjCostCenter'+idx+'').css('background-color','#eee');
		$('.tableIDposting'+idx+' > tbody > tr > td > #imgAdjCostCenter'+idx+'').removeAttr('onClick');
		$('.tableIDposting'+idx+' > tbody > tr > td > #imgAdjCostCenter'+idx+'').css('cursor','default'); 
	}
	if(!stringHasValue($('#txtAdjContractId'+idx).val()) || !stringHasValue($('#txtAdjCustomerId'+idx).val())){
		$('.tableIDposting'+idx+' > tbody > tr > td > #txtAdjCostCenter'+idx+'').val("");
		$('.tableIDposting'+idx+' > tbody > tr > td > #txtAdjCostCenter'+idx+'').attr('readonly','readonly');
		$('.tableIDposting'+idx+' > tbody > tr > td > #txtAdjCostCenter'+idx+'').css('background-color','#eee');
		$('.tableIDposting'+idx+' > tbody > tr > td > #imgAdjCostCenter'+idx+'').removeAttr('onClick');
		$('.tableIDposting'+idx+' > tbody > tr > td > #imgAdjCostCenter'+idx+'').css('cursor','default');
	}
	
	
} 
function fnSetValues(idx){
	if('<%=vObjAdj%>'!= 'null'){
		document.getElementById('txtOrgCustomerId'+idx+'').value = '<%=finDlyEnrichmentsVb.getCustomerId()%>';
		document.getElementById('txtOrgContractId'+idx+'').value = '<%=finDlyEnrichmentsVb.getContractId()%>';
		document.getElementById('txtOrgTranAmount'+idx+'').value = '<%=finDlyEnrichmentsVb.getTranAmt()%>';
		document.getElementById('txtOrgTranParticular'+idx+'').value = '<%=finDlyEnrichmentsVb.getTranParticular()%>';
	  }
} 
function fnSetValuesForMain(idx){
	document.getElementById('txtYearMonth1').value='<%=currentYearMonthAC1%>';
	document.getElementById('txtEnrichSeq'+idx+'').value='0';
	document.getElementById('txtAdjCostCenter'+idx+'').value='NA';
	document.getElementById('txtProfitCenter'+idx+'').value='NA';
} 
function  fnClearPop(){ 
	 var tab="";
	 $( "#tableIDposting > table" ).each(function(i, selected) {
		  if ($(this).css("display") == "block") {
		     var tableID=$(this).attr('class');
		      tab=tableID.split("tableIDposting");
		  }
		 }); 
	var leng= $('#tableIDposting > table').length; 
	if(document.getElementById('txtAdjContractId'+tab[1]+'')){
	    document.getElementById('txtAdjContractId'+tab[1]+'').value="";
		document.getElementById('txtAdjCostCenter'+tab[1]+'').value="";
	 	document.getElementById('txtAdjCustomerId'+tab[1]+'').value="";
	 	document.getElementById('txtAdjTranAmount'+tab[1]+'').value="";
	 	document.getElementById('txtAdjTranParticular'+tab[1]+'').value="";
	 	validateContractId(tab[1]);
 	}
 	
 	if($('#txtActionType').val != 'Clear' && leng >1 ){
	      $('#imgSaveAll1').css('display','inline-block');
	      $('#imgSave1').css('display','inline-block');
	      $('#tdSaveAll').css('width', '10%');
	      $('#tdAuthorize').css('width', '10%');
	      $('#btnOnlyClose').css('width', '50%');
	} 
	else if(leng !=0){
	      $('#imgSave1').css('display','inline-block');
	      $('#imgDelete1').css('display','inline-block');
	      $('#btnOnlyClose').css('width', '45%');
	}    
	<% if(finDlyEnrichmentsVb.getPendingRecordCount()<=0 && arrListMain1.size() == 1 && arrListMain1 != null && "QueryResults".equalsIgnoreCase(actionType)){%>
          $('#btnOnlyClose').css('width', '45%');
          $('#tdSaveAll').css('width', '0%');
	 	          
	<%}%>  
	<% if(finDlyEnrichmentsVb.getPendingRecordCount()<=0 && arrListMain1.size() > 0 && arrListMain1 != null && "QueryResults".equalsIgnoreCase(actionType)){%>
		  $('#btnOnlyClose').css('width', '45%');
	<%}%>  			 
}

function  fnClose(){
	document.getElementById('dialog1').style.display='none';
	if($('table.display > tbody > tr#seltr').length){
	  	$('table.display > tbody > tr#seltr td#ch input[type="checkbox"]').prop('checked',false);
	  	$('tr#seltr > td > input').css('background-color','#fff'); // table row ID 
	  	$('tr#seltr > td > input').css('color','#000'); // table row ID 
	  	$('table.display > tbody > tr#seltr').removeAttr('id');
	  	$('#buttonUpdatePostings').attr('disabled','disabled');
		$('#buttonUpdatePostings').css('color', '#CCC');
		$('#buttonUpdatePostings').css('opacity', '0.4');
	}
	$('#txtCountry').removeAttr('disabled');
 	$('#txtLeBook').removeAttr('disabled');
 	$('#lstRunStatus').removeAttr('disabled');
	fnQuery();
	if(document.getElementById('commonOverlay'))
		$('body > #commonOverlay').remove();
	if(document.getElementById('uniqueBlOverlay'))
		$('body > #uniqueBlOverlay').remove();
}
function  fnSaveAll(){
$('#txtTableCount').val($('#tableIDposting > table').length);
	document.getElementById('createPost').value=""; 
	 var queryString='';
		 var tab="";
	     $( "#tableIDposting > table" ).each(function(i, selected) {
			  if ($(this).css("display") == "block") {
			     var tableID=$(this).attr('class');
			     tab=tableID.split("tableIDposting");
			   }
			 }); 
	if(validatePostingStaticFields(tab[1])){ 
		var adjTranAmount=document.getElementById('txtAdjTranAmount'+tab[1]+'').value;
		adjTranAmount = adjTranAmount.replace(/\,/g,''); 
		var z=Math.round(adjTranAmount);
	        var OrgTranAmount=document.getElementById('txtOrgTranAmount'+tab[1]+'').value;
	        OrgTranAmount = OrgTranAmount.replace(/\,/g,''); 
		var w=Math.round(OrgTranAmount);
		if (z > w) {
	    	showAlert("<message:message code='tranAmt' javaScriptEscape='true' />", "<message:message code='alertPostingamountnotallowedmorethanTransactionamount' javaScriptEscape='true' />", "error", 'txtAdjTranAmount'+tab[1]+'');
			return false;
	        }
		 var curRecord=''+tab[1]+'';
		 var currentRecord="0";
		 var maxsize= $('#tableIDposting > table').length; 
 		 document.getElementById('htxtoffset1').value=maxsize;
		 queryString=queryString+'&currentRecord='+currentRecord;
		 queryString =queryString+'&acid='+document.getElementById('txtAcid'+tab[1]+'').value;
		 queryString=queryString+'&runStatus='+document.getElementById('lstRunStatus').value;
		 queryString =queryString+'&enrichSeq='+document.getElementById('txtEnrichSeq'+tab[1]+'').value;
	     queryString=queryString+'&contractId='+document.getElementById('txtOrgContractId'+tab[1]+'').value;
		 queryString=queryString+'&customerId='+document.getElementById('txtOrgCustomerId'+tab[1]+'').value;
		 queryString=queryString+'&tranParticular='+document.getElementById('txtOrgTranParticular'+tab[1]+'').value;
	     queryString =queryString+'&'+$("#frmFinDlyEnrichmentsAdj").serialize();
		 document.getElementById('dialog1').style.display='block';
		 if(ajx_req1){
		  	ajx_req1.abort();
	    	}
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'saveallFinDlyEnrichments.html?'+queryString,
			 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			 	  beforeSend: function (){
						showProgressBar();
				  }, complete: function (){
				        hideProgressBar();
				        if(!document.getElementById('commonOverlay'))
							$('body').append('<div id="commonOverlay"></div>');
				 },			 
				success: function(output) {
				 	 if(output!="" && output!="0"){
					 	  $('#dialog1').html(output);
					 	  sessionStorage.getItem("tab");
					 	  if($('#txtstrSeverity').val()!='F'){
					          $('#imgSaveAll1').css('display','none');
					          $('#imgSave1').css('display','none');
					      }
					       if($('#txtActionType').val != 'Authorize' && $('#txtstrSeverity').val()=='F' ){
		                       $('#imgAuthorize1').css('display','none'); 
		                        $('#btnOnlyClose').css('width', '45%'); }
					 	 sessionStorage.getItem("tab","");
					 	  if($('#txtstrSeverity').val()=='S'){
		                      $('#btnOnlyClose').css('width', '35%');
		                       $('#tdClear').css('width', '24%');	}
						}else{
				 		  $('#dialog1').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
				      }
				
		 			}
			 });
		      $('#tableIDposting > table').css('display','none'); 
		      $('#tableIDposting > .tableIDposting'+curRecord+'').css('display','block'); 
		      curRecord++;
		    if( curRecord>1 && document.getElementById('txtstrSeverity').value== "S"){
			      var c= curRecord+" to "+curRecord+" of "+$( "#tableIDposting > table" ).length;
			 	  if(curRecord==0){
				     $('.pagination').html('<tr class="row1" id="displayadj"> <td  class="rgt" style="visibility:visible;width: 10%;" ><img id = "imgprevious"  src="images/prev_off.gif" ></td><td width="10%" nowrap="" style="visibility: visible;color:#000;font-weight: bold;">'+ c+'</td><td  class="rgt" style="visibility:visible;cursor: pointer;width: 10%;" ><img id = "imgprevious" onclick="navPagenext(-1)" style="cursor:hand;"  src="images/next_on.gif"  ></td>');
				  }else{
					 $('.pagination').html('<tr class="row1" id="displayadj"><td  class="rgt" style="visibility:visible;cursor: pointer;width: 10%;" ><img id = "imgprevious" onclick="navPageprev(-1)" style="cursor:hand;"  src="images/prev_on.gif"  ></td> <td width="10%" nowrap="" style="visibility: visible;color:#000;font-weight: bold;">'+ c+'</td><td  class="left" style="visibility:visible;cursor: pointer;width: 10%;" ><img id = "imgprevious"  onclick="navPagenext(-1)"  src="images/next_off.gif" ></td>');
				   }
			     }
	   }
 }
 
function  fnDelete(){
$('#txtTableCount').val($('#tableIDposting > table').length);
  document.getElementById('createPost').value=""; 
	actionType = '<%=actionType%>';
	if(actionType == 'QueryResults'||actionType == 'Delete'||actionType == 'Save'||actionType == 'Saveall'|| actionType == 'Delete1'){
		$.msgBox({
		      title:"<message:message code='confirm' javaScriptEscape='true' />",
		      content:"<message:message code='alertRecordwillbedeletedPermanentlyClickYestoproceed' javaScriptEscape='true' /> ",
		      type: "confirm",
		      buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
		      success: function (result) {
		          if (result == "<message:message code='yes' javaScriptEscape='true' />") {
		        	  var queryString = ''; 
		        	   queryString = queryString+'&runStatus='+document.getElementById('lstRunStatus').value;
		        	 	 var tab="";
		        		 $( "#tableIDposting > table" ).each(function(i, selected) {
		        			  if ($(this).css("display") == "block") {
		        			      var tableID=$(this).attr('class');
		        			      tab=tableID.split("tableIDposting");
		        			  }
		        			 }); 
		        			 var curRecord=''+tab[1]+'';
							 var currentRecord=tab[1];
							 var maxsize= $('#tableIDposting > table').length; 
					 		 queryString=queryString+'&currentRecord='+currentRecord;
					 	 queryString=queryString+'&contractId='+document.getElementById('txtOrgContractId'+tab[1]+'').value;
		        		 queryString=queryString+'&customerId='+document.getElementById('txtOrgCustomerId'+tab[1]+'').value;
		        		 queryString=queryString+'&tranParticular='+document.getElementById('txtOrgTranParticular'+tab[1]+'').value;	 
 		        	     queryString =queryString+'&enrichSeq='+document.getElementById('txtEnrichSeq'+tab[1]+'').value;
		        	     queryString =queryString+'&'+$("#frmFinDlyEnrichmentsAdj").serialize();
		        	     var currentRecord=''+tab[1]+'';
		        		 queryString=queryString+'&currentRecord='+currentRecord;
		        	     fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'deleteFinDlyEnrichments.html?'+queryString,
		        		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		        		 	  beforeSend: function (){
         						showProgressBar();
      						 },complete: function (){
		    					hideProgressBar();
     						},
		        		 	  success: function(output) {
		        			 	 if(output!="" && output!="0"){
		   					 	  $('#dialog1').html(output);
		   					 	  var offsetval=document.getElementById('htxtoffset1').value;
								  if(offsetval==1 && $('#txtstrSeverity').val() == 'S' && $('#txtActionType').val() == 'Delete1' && $('#tableIDposting > table').length == 1 && $('#txtNewRecord').val() == 'false'){
		   					 	    $('#tableIDposting > table').remove();
									$('#imgSave1').css('display','none'); 
									$('#imgDelete1').css('display','none');
									$('#imgSaveAll1').css('display','none');
									$('#btnOnlyClose').css('width', '18%');
			                           $('#tdClose').css('width', '49%');
								  }
								  if(offsetval==1 && $('#txtstrSeverity').val() == 'S' && $('#txtActionType').val == 'Delete' && $('#tableIDposting > table').length){
									$('#imgSave1').css('display','inline-block'); 
									$('#imgDelete1').css('display','inline-block');
									$('#imgSaveAll1').css('display','none');
									$('#btnOnlyClose').css('width', '45%');
								  } 
								  
								
		        			      }else{
		        			 		  $('#dialog1').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		        			      }
		        	 			}
		        		  });
		        	     if(currentRecord>1){
		        	     var ch=currentRecord-1;
		        	          $('#tableIDposting > table').css('display','none'); 
						      $('#tableIDposting > .tableIDposting'+ch+'').css('display','block'); 
						      var c= currentRecord+" to "+currentRecord+" of "+$("#tableIDposting > table" ).length;
	   					 	  if(currentRecord==0){
	   						     $('.pagination').html('<tr class="row1" id="displayadj"> <td  class="rgt" style="visibility:visible;width: 10%;" ><img id = "imgprevious"  src="images/prev_off.gif" ></td><td width="10%" nowrap="" style="visibility: visible;color:#000;font-weight: bold;">'+ c+'</td><td  class="rgt" style="visibility:visible;cursor: pointer;width: 10%;" ><img id = "imgprevious" onclick="navPagenext(-1)" style="cursor:hand;"  src="images/next_on.gif"  ></td>');
	   						  }else{
	   							 $('.pagination').html('<tr class="row1" id="displayadj"><td  class="rgt" style="visibility:visible;cursor: pointer;width: 10%;" ><img id = "imgprevious" onclick="navPageprev(-1)" style="cursor:hand;"  src="images/prev_on.gif"  ></td> <td width="10%" nowrap="" style="visibility: visible;color:#000;font-weight: bold;">'+ c+'</td><td  class="left" style="visibility:visible;cursor: pointer;width: 10%;" ><img id = "imgprevious"  onclick="navPagenext(-1)"  src="images/next_off.gif" ></td>');
	   						   }
		        	     }
		        	     else{
  					 	  }
		          }else{
  					 	document.getElementById('createPost').value="Post"; 
  					  }
		      }
		  });
	}
}
function  fnSave(){
	$('#txtTableCount').val($('#tableIDposting > table').length);
	document.getElementById('createPost').value=""; 
	 var queryString='';
		 var tab="";
	     $( "#tableIDposting > table" ).each(function(i, selected) {
			  if ($(this).css("display") == "block") {
			     var tableID=$(this).attr('class');
			      tab=tableID.split("tableIDposting");
			   }
			 }); 
	if(validatePostingStaticFields(tab[1])){ 
		var adjTranAmount=document.getElementById('txtAdjTranAmount'+tab[1]+'').value;
		adjTranAmount = adjTranAmount.replace(/\,/g,''); 
		var z=Math.round(adjTranAmount);
	    var OrgTranAmount=document.getElementById('txtOrgTranAmount'+tab[1]+'').value;
	    OrgTranAmount = OrgTranAmount.replace(/\,/g,''); 
		var w=Math.round(OrgTranAmount);
		if (z > w) {
	    	showAlert("<message:message code='tranAmt' javaScriptEscape='true' />", "<message:message code='alertPostingamountnotallowedmorethanTransactionamount' javaScriptEscape='true' />", "error", 'txtAdjTranAmount'+tab[1]+'');
			return false;
	    }
		 var curRecord=''+tab[1]+'';
		 var currentRecord="0";
		 var maxsize= $('#tableIDposting > table').length; 
 		 document.getElementById('htxtoffset1').value=maxsize;
		 queryString=queryString+'&currentRecord='+currentRecord;
		 queryString =queryString+'&acid='+document.getElementById('txtAcid'+tab[1]+'').value;
		 queryString=queryString+'&runStatus='+document.getElementById('lstRunStatus').value;
		 queryString =queryString+'&enrichSeq='+document.getElementById('txtEnrichSeq'+tab[1]+'').value;
	     queryString=queryString+'&contractId='+document.getElementById('txtOrgContractId'+tab[1]+'').value;
		 queryString=queryString+'&customerId='+document.getElementById('txtOrgCustomerId'+tab[1]+'').value;
		 queryString=queryString+'&tranParticular='+document.getElementById('txtOrgTranParticular'+tab[1]+'').value;
	     queryString =queryString+'&'+$("#frmFinDlyEnrichmentsAdj").serialize();
		 document.getElementById('dialog1').style.display='block';
		 if(ajx_req1){
		  	ajx_req1.abort();
	    	}
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'saveFinDlyEnrichments.html?'+queryString,
			 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			 	 beforeSend: function (){
						showProgressBar();
				 }, complete: function (){
					    hideProgressBar();
					    if(!document.getElementById('commonOverlay'))
							$('body').append('<div id="commonOverlay"></div>');
				},		 
				success: function(output) {
				 	 if(output!="" && output!="0"){
					 	  $('#dialog1').html(output);
					 	  sessionStorage.getItem("tab");
					 	  	if($('#txtstrSeverity').val()!='F'){
						      $('#imgSaveAll1').css('display','none');
						      $('#imgSave1').css('display','none');
						    }
					 	 	sessionStorage.getItem("tab","");
					 	  	if($('#txtstrSeverity').val()=='S'){
		                     $('#btnOnlyClose').css('width', '38%');
		                       $('#tdClear').css('width', '32%');		
						 	}
		                    if($('#txtstrSeverity').val()=='S' &&  $('#tableIDposting > table').length==1){
		                       $('#btnOnlyClose').css('width', '45%');
		                       $('#tdClear').css('width', '35%');	
		                    }
		                  if($('#txtActionType').val != 'Authorize' && $('#txtstrSeverity').val()=='F' ){
		                       $('#imgAuthorize1').css('display','none'); 
		                       var offsetval=document.getElementById('htxtoffset1').value;
		                        if(offsetval=='1'){
		                        	$('#btnOnlyClose').css('width', '45%'); 
		                        }else{
		                         	$('#btnOnlyClose').css('width', '45%'); 
		                        }  
		                   }
						}else{
				 		  $('#dialog1').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
				      	}
		 			}
			 });
		      $('#tableIDposting > table').css('display','none'); 
		      $('#tableIDposting > .tableIDposting'+curRecord+'').css('display','block'); 
		      curRecord++;
		    if( curRecord>1 && document.getElementById('txtstrSeverity').value== "S"){
				var c= curRecord+" to "+curRecord+" of "+$( "#tableIDposting > table" ).length;
			 	if(curRecord==0){
					$('.pagination').html('<tr class="row1" id="displayadj"> <td  class="rgt" style="visibility:visible;width: 10%;" ><img id = "imgprevious"  src="images/prev_off.gif" ></td><td width="10%" nowrap="" style="visibility: visible;color:#000;font-weight: bold;">'+ c+'</td><td  class="rgt" style="visibility:visible;cursor: pointer;width: 10%;" ><img id = "imgprevious" onclick="navPagenext(-1)" style="cursor:hand;"  src="images/next_on.gif"  ></td>');
				}else{
					 $('.pagination').html('<tr class="row1" id="displayadj"><td  class="rgt" style="visibility:visible;cursor: pointer;width: 10%;" ><img id = "imgprevious" onclick="navPageprev(-1)" style="cursor:hand;"  src="images/prev_on.gif"  ></td> <td width="10%" nowrap="" style="visibility: visible;color:#000;font-weight: bold;">'+ c+'</td><td  class="left" style="visibility:visible;cursor: pointer;width: 10%;" ><img id = "imgprevious"  onclick="navPagenext(-1)"  src="images/next_off.gif" ></td>');
				}
			}
	   }
 }
function fnAuthorize(){
document.getElementById('createPost').value=""; 
	actionType = '<%=actionType%>';
	 var queryString='';
	if(actionType == 'QueryResults' ||actionType == 'Authorize'){
	 
		$.msgBox({
		      title:"<message:message code='confirm' javaScriptEscape='true' />",
		      content:"<message:message code='alertImbalanceexistsdoyouwanttoauthorizetheAdjustmentsnClickYestoproceed' javaScriptEscape='true' /> ",
		      type: "confirm",
		      buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
		      success: function (result) {
		          if (result == "<message:message code='yes' javaScriptEscape='true' />") {
		        	   $.msgBox({
		    		      title:"<message:message code='confirm' javaScriptEscape='true' />",
		    		      content:"<message:message code='alertOnceAuthorizednofurthermodificationscanbedonenClickYestoproceed' javaScriptEscape='true' /> ",
		    		      type: "confirm",
		    		      buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
		    		      success: function (result) {
		    		    if (result == "<message:message code='yes' javaScriptEscape='true' />") {
		              
		        	 	 var tab="";
		        		 $( "#tableIDposting > table" ).each(function(i, selected) {
		        			  if ($(this).css("display") == "block") {
		        			     var tableID=$(this).attr('class');
		        			      tab=tableID.split("tableIDposting");
		        			  }
		        			 }); 
		        		 var curautRecord=''+tab[1]+'';
		        	 queryString=queryString+'&runStatus='+document.getElementById('lstRunStatus').value;
	        		 queryString=queryString+'&contractId='+document.getElementById('txtOrgContractId'+tab[1]+'').value;
	        		 queryString=queryString+'&customerId='+document.getElementById('txtOrgCustomerId'+tab[1]+'').value;
	        		 queryString=queryString+'&tranParticular='+document.getElementById('txtOrgTranParticular'+tab[1]+'').value;	 
		        	 queryString =queryString+'&enrichSeq='+document.getElementById('txtEnrichSeq'+tab[1]+'').value;
		        	 queryString =queryString+'&'+$("#frmFinDlyEnrichmentsAdj").serialize();
		        	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'AuthorizeFinDlyEnrichments.html?'+queryString,
		        		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		        		 	 beforeSend: function (){
         						showProgressBar();
      						 },complete: function (){
		    					hideProgressBar();
     						 },
		        		 	  success: function(output) {
		        			 	 if(output!="" && output!="0"){
		        				 	 $('#dialog1').html(output);
		        				 	 if($('#txtstrSeverity').val()!='F'){
					     	 	      $('#imgSaveAll1').css('display','none');
		        				 	  $('#imgSave1').css('display','none');
		        				 	  $('#imgClear1').css('display','none');
		        				 	  $('#imgClose1').css('display','none');
		        				 	  $('#imgDelete1').css('display','none');
		        				 	  $('#imgAuthorize1').css('display','none');
		        				 	  $('#btnOnlyClose').css('width', '0%')
		        				 	 }
		        				 	  if($('#txtstrSeverity').val()=='F' && $('#txtActionType').val == 'Authorize' ){
		        				 	  	   $('#imgAuthorize1').css('display','inline-block');
										   }
										   if(actionType=='Authorize' && $('#txtstrSeverity').val()=='S'){
										   $('#btnCreatePosting').removeAttr('onClick');
		                            	  document.getElementById("btnCreatePosting").disabled = true;
	                                  	$('#btnCreatePosting').css('opacity', '0.4');
	                                  	}
		        			      }else{
		        			 		  $('#dialog1').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		        			      }
		        	 			 }
		        		  });
		        		 
		        	    $('#tableIDposting > table').css('display','none'); 
		       	        $('#tableIDposting > .tableIDposting'+curautRecord+'').css('display','block'); 
		      	        curautRecord++;
		      	        if( curautRecord>1 && document.getElementById('txtstrSeverity').value== "S"){
		      		      var c= curautRecord+" to "+curautRecord+" of "+$( "#tableIDposting > table" ).length;
		      		 	  if(curautRecord==0){
		      			     $('.pagination').html('<tr class="row1" id="displayadj"> <td  class="rgt" style="visibility:visible;width: 10%;" ><img id = "imgprevious"  src="images/prev_off.gif" ></td><td width="10%" nowrap="" style="visibility: visible;color:#000;font-weight: bold;">'+ c+'</td><td  class="rgt" style="visibility:visible;cursor: pointer;width: 10%;" ><img id = "imgprevious" onclick="navPagenext(-1)" style="cursor:hand;"  src="images/next_on.gif"  ></td>');
		      			  }else{
		      				 $('.pagination').html('<tr class="row1" id="displayadj"><td  class="rgt" style="visibility:visible;cursor: pointer;width: 10%;" ><img id = "imgprevious" onclick="navPageprev(-1)" style="cursor:hand;"  src="images/prev_on.gif"  ></td> <td width="10%" nowrap="" style="visibility: visible;color:#000;font-weight: bold;">'+ c+'</td><td  class="left" style="visibility:visible;cursor: pointer;width: 10%;" ><img id = "imgprevious"  onclick="navPagenext(-1)"  src="images/next_off.gif" ></td>');
		   				      $('#imgSaveAll1').css('display','none');
		   				      $('#imgSave1').css('display','none');
		      			   } 
		      		     }	 
		              }
		    	    }
		    	});
		       }
		     }
		 });	

	}
}
function fnContractId(txtContractId, txtCustomerId,txtCountry,txtLeBook, title){
	var query1 =" select AD.ACCOUNT_NO as CONTRACT_ID, CD.CUSTOMER_ID, CD.CUSTOMER_NAME FROM ACCOUNTS_DLY AD " + 
	" JOIN CUSTOMERS_DLY CD ON CD.CUSTOMER_ID = AD.CUSTOMER_ID AND CD.COUNTRY = AD.COUNTRY AND CD.LE_BOOK=AD.LE_BOOK " + 
	" JOIN ACCOUNTS_EXTRAS AE ON AE.COUNTRY = AD.COUNTRY AND AE.LE_BOOK=AD.LE_BOOK AND AE.ACCOUNT_NO=AD.ACCOUNT_NO " +
	" JOIN VISION_BUSINESS_DAY VBD ON VBD.COUNTRY = AD.COUNTRY AND VBD.LE_BOOK=AD.LE_BOOK " +
	" WHERE AD.CUSTOMER_ID != 'D000' AND (AD.ACCOUNT_STATUS=0 OR (FORMAT(AE.ACCOUNT_CLOSING_DATE,'yyyyMM') = FORMAT(BUSINESS_DATE,'yyyyMM') AND AD.ACCOUNT_STATUS=2)) ";

    var query2=" UNION SELECT CTRS.CONTRACT_ID , CD.CUSTOMER_ID, CD.CUSTOMER_NAME AS ACCOUNT_NAME FROM CONTRACTS CTRS JOIN CUSTOMERS_DLY CD" + 
	" ON CD.CUSTOMER_ID = CTRS.CUSTOMER_ID AND CD.COUNTRY = CTRS.COUNTRY AND CD.LE_BOOK=CTRS.LE_BOOK " + 
	" WHERE NOT EXISTS (Select 'X' FROM ACCOUNTS_DLY ACD WHERE ACD.COUNTRY=CTRS.COUNTRY AND ACD.LE_BOOK=CTRS.LE_BOOK " + 
	" AND ACD.ACCOUNT_NO=CTRS.CONTRACT_ID)  AND CTRS.CONTRACT_STATUS = 0";
	
	var customerId = document.getElementById(txtCustomerId).value;
	var contractId = document.getElementById(txtContractId).value;
	var country = document.getElementById(txtCountry).value;
	var leBook = document.getElementById(txtLeBook).value;
	if(stringHasValue(leBook)){
		query1 =  query1+" AND AD.LE_BOOK = ___"+leBook+"--- ";
		query2 =  query2+" AND CD.LE_BOOK = ___"+leBook+"--- ";
	} 
	if(stringHasValue(country)){
		query1 =  query1+" AND AD.COUNTRY = ___"+country+"--- "; 
		query2 =  query2+" AND CD.COUNTRY = ___"+country+"--- "; 
	}	
	if(stringHasValue(contractId)){
		query1 =  query1+" AND AD.ACCOUNT_NO LIKE ___"+contractId+"---! ";
		query2 =  query2+" AND CTRS.CONTRACT_ID LIKE ___"+contractId+"---! ";
	}
	  var query =query1 + query2 + " ORDER BY CONTRACT_ID, CUSTOMER_ID";
	  document.getElementById('lightcontentreview').style.display='block';
	  document.getElementById('fadecontentreview').style.display='block';
	  width1='45%';
	  fnQueryString(txtContractId,txtCustomerId,'',"<message:message code='ContractId'/>","<message:message code='name'/>","<message:message code='customerId'/>", title, query, 3);
}
$(document).ready(function(){
	var offsetvalue=document.getElementById('htxtoffset1').value;
	if(actionType=='Authorize' && $('#txtstrSeverity').val()=='S'){
		$('#btnCreatePosting').removeAttr('onClick');
	   document.getElementById("btnCreatePosting").disabled = true;
	   $('#btnCreatePosting').css('opacity', '0.4');
	}
    if(offsetvalue==0 ){
		$('#imgSave1').css('display','none'); 
		$('#imgDelete1').css('display','none');
		$('#imgSaveAll1').css('display','none');
	}
	if(offsetvalue==0){
		$('#btnOnlyClose').css('width', '18%');
		$('#tdClose').css('width', '49%');
	}
	
	if($('#txtstrSeverity').val()=='F' && $('#txtActionType').val == 'Authorize'){
	  $('#tdClose').css('width', '40%');
	}
	if( offsetvalue<=1 &&  $('#txtstrSeverity').val()=='S'){
		$('#imgSaveAll1').css('display','none'); 
	  	$('#tdSaveAll').css('width', '45%');
	}
	if(offsetvalue==1 && $('#txtstrSeverity').val()=='F'){
		$('#btnOnlyClose').css('width', '45%');
		$('#imgSaveAll1').css('display','none'); 
		$('#tdSaveAll').css('width', '0%');
		$('#tdClear').css('width', '30%');
	}
	if(offsetvalue>=1  && $('#txtstrSeverity').val()=='F'){
		$('#btnOnlyClose').css('width', '40%');
		$('#imgSaveAll1').css('display','none'); 
		$('#tdSaveAll').css('width', '0%');
		
	}
	if(offsetvalue==1 &&(<%=finDlyEnrichmentsVb.getPendingRecordCount()%>)<=0 && $ ('#txtstrSeverity').val()=='S'){
		$('#btnOnlyClose').css('width', '45%');
	}else {
		if( offsetvalue>1 && $('#txtActionType').val == 'Authorize'){
		      $('#btnOnlyClose').css('width', '55%');}
		if( offsetvalue==1  && $('#txtActionType').val == 'Authorize'){
		     $('#imgSaveAll1').css('display','none'); 
		  	 $('#tdSaveAll').css('width', '0%');
		  	 $('#btnOnlyClose').css('width', '50%');
		 }
	}
	if($('#txtstrSeverity').val()=='F' && (<%=finDlyEnrichmentsVb.getPendingRecordCount()%>)>0){
		 $('#imgAuthorize1').css('display','none'); 
	}
	<% if(finDlyEnrichmentsVb.getPendingRecordCount()<=0 && arrListMain1.size() > 0 && arrListMain1 != null && "QueryResults".equalsIgnoreCase(actionType)){%>
			$('#btnOnlyClose').css('width', '55%');
	<%}%>  
				 
 	<% if(finDlyEnrichmentsVb.getPendingRecordCount()<=0 && arrListMain1.size() == 1 && arrListMain1 != null && "QueryResults".equalsIgnoreCase(actionType)){%>
          $('#btnOnlyClose').css('width', '45%');
          $('#tdSaveAll').css('width', '0%');
	 	          
 	<%}%>
 	var cen=$('#center').parent().height();
	var divCen=cen;
	$('#innerDiv').css('height',(divCen-75)+"px");				 
});
function addControls(intIndex){
	var strInnerHtml="";
	var  postingtable = document.getElementById("tableIDposting");
	var table = document.createElement('TABLE');
	var tableBody = document.createElement('TBODY');
	table.appendChild(tableBody);
	table.className  = 'tableIDposting'+intIndex+'';
	var e0 = document.createElement('tr');
	var e1 = document.createElement('tr');
	var e2 = document.createElement('tr');
	var e3 = document.createElement('tr');
	var e4 = document.createElement('tr');
	var e5 = document.createElement('tr');
	var e6 = document.createElement('tr');
	var e7 = document.createElement('tr');
	var td01 = document.createElement('td');
	td01.id="tdID";
	var td02 = document.createElement('td');
	td02.id="tdID1";
	var td11 = document.createElement('td');
	td11.id="tdID1";
	var td12 = document.createElement('td');
	td12.id="tdID";
	var td13 = document.createElement('td');
	td13.id="tdID";
	var td21 = document.createElement('td');
	td21.id="tdID";
	var td22 = document.createElement('td');
	td22.id="tdID1";
	var td23 = document.createElement('td');
	td23.id="tdID2";
	var td31 = document.createElement('td');
	td31.id="tdID";
	var td32 = document.createElement('td');
	td32.id="tdID1";
	var td33 = document.createElement('td');
	td33.id="tdID2";
	var td41 = document.createElement('td');
	td41.id="tdID";
	var td42 = document.createElement('td');
	td42.id="tdID1";
	var td43 = document.createElement('td');
	td43.id="tdID";
	var td51 = document.createElement('td');
	td51.id="tdID";
	var td52 = document.createElement('td');
	td52.id="tdID1";
	var td53 = document.createElement('td');
	td53.id="tdID2";
	var td11 = document.createElement('td');
	td11.id="tdID";
	var td12 = document.createElement('td');
	td12.id="tdID1";
	var td13 = document.createElement('td');
	td13.id="tdID";
	var td61 = document.createElement('td');
	td61.id="tdID";
	var td62 = document.createElement('td');
	td62.id="tdID1";
	var td63 = document.createElement('td');
	td63.id="tdID2";
	td01.innerHTML='<message:message code="enrichmentseq"/>';
	strInnerHtml="<input class ='x-form-text x-form-field' type='text' name='txtEnrichSeq"+ intIndex + "' id='txtEnrichSeq"+ intIndex + "' value='' style='width:366px' readonly='readonly'>";
	strInnerHtml = strInnerHtml + " <input type='hidden' name='txtmaxEnrichSeq" + intIndex + "' id='txtmaxEnrichSeq" + intIndex + "' value='' >";
	strInnerHtml = strInnerHtml + "<input type='hidden' name='txtNewRecord" + intIndex + "' id='txtNewRecord" + intIndex + "' value='true'>";
	
	td02.innerHTML=strInnerHtml;
	e0.appendChild(td01);
	e0.appendChild(td02);
	 td12.innerHTML='<div style="background-color:#CCC;width:100%;text-align:center;padding-top: 3px; padding-bottom: 3px;"><message:message code="adjustments"/></div>';
	 td13.innerHTML='<div style="background-color:#CCC;width:100%;text-align:center;padding-top: 3px; padding-bottom: 3px;"><message:message code="original"/></div>';
	 e1.appendChild(td11);
	 e1.appendChild(td12);
	 e1.appendChild(td13);
	td21.innerHTML='<message:message code="ContractId"/>'; 
	strInnerHtml = "<input class ='x-form-text x-form-field' type='text' name='txtAdjContractId"+ intIndex + "' id='txtAdjContractId"+ intIndex + "' value='' style='width:366px ; text-transform: uppercase;' maxlength=20 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this); enableCostCenter("+intIndex+");' >";
	strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgContractId"+intIndex+"' onClick=\"fnBlock();fnContractId('txtAdjContractId"+ intIndex + "', 'txtAdjCustomerId"+ intIndex + "', 'txtCountry', 'txtLeBook', '<message:message code='ContractId'/>')\" style='cursor:pointer;' >";
	td22.innerHTML= strInnerHtml;
	td23.innerHTML= "<input class ='x-form-text x-form-field' type='text' name='txtOrgContractId"+ intIndex + "' id='txtOrgContractId"+ intIndex + "' value='' style='width:366px ; text-transform: uppercase;' maxlength=20 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);' readonly='readonly'>";
	e2.appendChild(td21);
	e2.appendChild(td22);
	e2.appendChild(td23);
	
	td31.innerHTML='<message:message code="customerId"/>'; 
	strInnerHtml= "<input class ='x-form-text x-form-field' type='text' name='txtAdjCustomerId"+ intIndex + "' id='txtAdjCustomerId"+ intIndex + "' value='' style='width:366px ;text-transform: uppercase;'  maxlength=14 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);enableCostCenter("+intIndex+");' >";
	strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgCustomerId"+intIndex+"' onClick=\"fnBlock();fnCustomers('txtAdjCustomerId"+ intIndex + "', '', 'txtCountry', 'txtLeBook', '<message:message code='customerId'/>')\" style='cursor:pointer ;text-transform: uppercase;' size=150 maxlength=14 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);' >";
	td32.innerHTML=strInnerHtml
	td33.innerHTML= "<input class ='x-form-text x-form-field' type='text' name='txtOrgCustomerId"+ intIndex + "' id='txtOrgCustomerId"+ intIndex + "' value='' style='width:366px' size=25 maxlength=14 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this)'  readonly='readonly'>";
	e3.appendChild(td31);
	e3.appendChild(td32);
	e3.appendChild(td33);
	
	td41.innerHTML='<message:message code="costCenter"/>'; 
	strInnerHtml="<input class ='x-form-text x-form-field' type='text' name='txtAdjCostCenter"+ intIndex + "' onfocus='enableCostCenter("+intIndex+")' id='txtAdjCostCenter"+ intIndex + "' value='' style='width:366px; text-transform: uppercase;'  maxlength=10 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);' >";
	strInnerHtml=strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgAdjCostCenter"+intIndex+"' enable='false'   onClick=\"fnBlock();fnCostCenter('txtAdjCostCenter"+ intIndex + "', '', '<message:message code='costCenter'/>')\" style='cursor:pointer;'   >";
	strInnerHtml=strInnerHtml +"<input class ='x-form-text x-form-field' type='hidden' name='txtAcid"+ intIndex + "' id='txtAcid"+ intIndex + "' value='' style='width:366px; text-transform: uppercase;'  maxlength=10 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);' >";
	
	td42.innerHTML= strInnerHtml;
	e4.appendChild(td41);
	e4.appendChild(td42);
	e4.appendChild(td43);
	
	td51.innerHTML='<message:message code="tranAmt"/>'; 
	td52.innerHTML= "<input class ='x-form-text x-form-field' type='text' name='txtAdjTranAmount"+ intIndex + "' id='txtAdjTranAmount"+ intIndex + "' value='' style='width:366px; text-align:right;'  maxlength=24 onfocus='replaceingComma(event)' onKeyPress='return blockNonNumbers(this, event, true, false);' onBlur='extractNumber(this,16,2,false);fnAddComma(this, 2);' onKeyUp='extractNumber(this,16,2,false);blockNonNumbers(this, event, false, false);'>";
	td53.innerHTML= "<input class ='x-form-text x-form-field' type='text' name='txtOrgTranAmount"+ intIndex + "' id='txtOrgTranAmount"+ intIndex + "' value='' style='width:366px;  text-align:right;'  maxlength=24   readonly='readonly'>";
	e5.appendChild(td51);
	e5.appendChild(td52);
	e5.appendChild(td53);
	
	td61.innerHTML='<message:message code="tranParticular"/>'; 
	td62.innerHTML= "<input class ='x-form-text x-form-field' type='text' name='txtAdjTranParticular"+ intIndex + "' id='txtAdjTranParticular"+ intIndex + "' value='' style=' text-transform: uppercase ; width:366px' maxlength=50>";
	td63.innerHTML= "<input class ='x-form-text x-form-field' type='text' name='txtOrgTranParticular"+ intIndex + "' id='txtOrgTranParticular"+ intIndex + "' value='' style='text-transform: uppercase ; width:366px' maxlength=50 readonly='readonly'>";
	e6.appendChild(td61);
	e6.appendChild(td62);
	e6.appendChild(td63);
	
	table.getElementsByTagName('tbody')[0].appendChild(e0);
	table.getElementsByTagName('tbody')[0].appendChild(e1);
	table.getElementsByTagName('tbody')[0].appendChild(e2);
	table.getElementsByTagName('tbody')[0].appendChild(e3);
	table.getElementsByTagName('tbody')[0].appendChild(e4);
	table.getElementsByTagName('tbody')[0].appendChild(e5);
	table.getElementsByTagName('tbody')[0].appendChild(e6);
	postingtable.appendChild(table);
}

function fnBlock(){
    $('body').append('<div id="uniqueBlOverlay"></div>'); 
	$('#dialog1').append('<div id="commonOverlay"></div>');

	
	}
</script>
<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
    <div class="wowwindow-title"><message:message code="findlyenrichments" /></div>
 </div>
<div class="slidingDivdialog1" style="display: block;height: 500px;width: 100% !important;border:none !important;height: 100%;position: 5px;overflow: auto;padding-top:0px !important;">
	<div id="innerDiv"  style="overflow:auto;">
	<form method="POST" name="frmFinDlyEnrichmentsAdj" id="frmFinDlyEnrichmentsAdj">
	<input type= "hidden" name="htxtoffset1" id="htxtoffset1" value="<%=intRecCount%>">
	<input type="hidden" name="newRecord" id="txtNewRecord" value="<%=finDlyEnrichmentsVb.isNewRecord()%>"/>
	<input type="hidden" name="makerName" id="txtTragetField1" value="<%=finDlyEnrichmentsVb.getMakerName()%>"/>
	<input type="hidden" name="verifierName" id="txtTragetField2" value="<%=finDlyEnrichmentsVb.getVerifierName()%>"/>
	<input type="hidden" name="FinDlyEnrichmentAdjpostcurrentPage" id="txtCurrentPage" value="<%=finDlyEnrichmentsVb.getCurrentPage()%>"/>
	<input type="hidden" name="MainPageTotalRows" id="txtTotalRows" value="<%=finDlyEnrichmentsVb.getPostingCount()%>"/>
	<input type="hidden" name="FinDlyEnrichmentAdjinternalStatus" id="txtInternalStatus" value="<%=finDlyEnrichmentsVb.getInternalStatus()%>"/>
	<input type="hidden" name="lstfeedStatus1" id="lstfeedStatus1" value="<%=finDlyEnrichmentsVb.getFdeStatus()%>"/>	
	<input type="hidden" name="yearMonth" id="txtYearMonth1" value="<%=currentYearMonthAC1%>"/>
	<input type="hidden" name="profitCenter" id="txtProfitCenter" value="<%=vObjAdj.getProfitCenter()%>"/>
	<input type="hidden" id="txtcountryadj" value="<%=finDlyEnrichmentsVb.getCountry()%>"/>
	<input type="hidden" id="txtleBookadj" value="<%=finDlyEnrichmentsVb.getLeBook()%>"/>
	<input type="hidden" id="txtActionType" value="<%=actionType%>"/>
	<input type="hidden" name="txtOfficeAccountadj" id="txtOfficeAccountadj" value="<%=finDlyEnrichmentsVb.getOfficeAccount()%>"/>
	<input type="hidden" name="txtvisionGladj" id="txtvisionGladj" value="<%=finDlyEnrichmentsVb.getVisionGl()%>"/>
	<input type="hidden" name="txtTranDateadj" id="txtTranDateadj" value="<%=finDlyEnrichmentsVb.getTranDate()%>"/>
	<input type="hidden" name="visionOuc" id="txtVisionOucadj" value="<%=finDlyEnrichmentsVb.getVisionOuc()%>"/>
	<input type="hidden" name="txtTranCcyadj" id="txtTranCcyadj" value="<%=finDlyEnrichmentsVb.getTranCcy()%>"/>
	<input type="hidden" name="txtMisCurrencyadj" id="txtMisCurrencyadj" value="<%=finDlyEnrichmentsVb.getMisCurrency()%>"/>
	<input type="hidden" name="txtSolIdadj" id="txtSolIdadj" value="<%=finDlyEnrichmentsVb.getSolId()%>"/>
	<input type="hidden" name="product" id="txtProductadj" value="<%=finDlyEnrichmentsVb.getProduct()%>"/>
	<input type="hidden" name="txtAcid" id="txtAcid" value="<%=finDlyEnrichmentsVb.getAcid()%>"/>
	<input type="hidden" name="txtTranIdadj" id="txtTranIdadj" value="<%=finDlyEnrichmentsVb.getTranId()%>"/>
	<input type="hidden" name="txtPartTranSrlNumadj" id="txtPartTranSrlNumadj" value="<%=finDlyEnrichmentsVb.getPartTranSrlNum()%>"/>
	<input type="hidden" name="txtTranTypeadj" id="txtTranTypeadj" value="<%=finDlyEnrichmentsVb.getTranType()%>"/>
	<input type="hidden" name="feedDate" id="txtFeedDate" value="<%=finDlyEnrichmentsVb.getFeedDate()%>"/>
	<input type="hidden" name="txtSchmType" id="txtSchmType" value="<%=finDlyEnrichmentsVb.getSchmType()%>"/>
	<input type="hidden" name="txtAdjTranParticular" id="txtAdjTranParticular" value="<%=finDlyEnrichmentsVb.getTranParticular()%>"/>
	<input type="hidden" name="txtAdjtranAmount" id="txtAdjtranAmount" value="<%=finDlyEnrichmentsVb.getTranAmt()%>"/>
	<input type="hidden" name="txtAdjContractId" id="txtAdjContractId" value="<%=finDlyEnrichmentsVb.getContractId()%>"/>
	<input type="hidden" name="txtAdjCustomerId" id="txtAdjCustomerId" value="<%=finDlyEnrichmentsVb.getCustomerId()%>"/>
	<input type="hidden" name="valueDate" id="txtvaluedate1" value="<%=finDlyEnrichmentsVb.getValueDate()%>"/>
	<input type="hidden" name="txtAdjCostCenter" id="txtAdjCostCenter" value="<%=finDlyEnrichmentsVb.getCostCenter()%>"/>
	<input type="hidden" name="pendingRecordCount" id="txtPendingRecordCount" value="<%=finDlyEnrichmentsVb.getPendingRecordCount()%>"/>
	<input type="hidden" name="txtEnrichSeq" id="txtEnrichSeq" value="<%=finDlyEnrichmentsVb.getEnrichSeq()%>"/>
	<input type="hidden" name="txtAcidValue" id="txtAcidValue" value="<%=finDlyEnrichmentsVb.getAcid()%>"/>
	<input type="hidden" name="txtCostEnable" id="txtCostEnable" value="<%=finDlyEnrichmentsVb.getEnableCostCenter()%>"/>
	<input type="hidden" name="maxEnrichSeq" id="txtmaxEnrichSeq" value="<%=finDlyEnrichmentsVb.getMaxEnrichSeq()== 0 ? 1 : finDlyEnrichmentsVb.getMaxEnrichSeq()%>"/>
	<input type= "hidden" name="createPost" id="createPost" value="">
	<input type="hidden" name="strSeverity" id="txtstrSeverity" value="<%=strSeverity%>"/>
	<input type= "hidden" name="txtTableCount" id="txtTableCount" value="">

<table border="0" id="tableID"  cellpadding="0" cellspacing="1" width="100%" style="padding:0 10px !important;">
	 <tbody>
		  <tr>
			  <td nowrap id="tdID" ><message:message code="status"/>&nbsp;</td>
			   <td id="tdID"> 
				<select  class='chosen-select' name="fdeStatus" id="lstAdjStatus" style="width:189px;" disabled="disabled">
					<option value="-1"><message:message code="select" /></option>
					<% for (Ctr = 0; Ctr < statusAC1.size(); Ctr++){
						   vObjNumTab = (NumSubTabVb) statusAC1.get(Ctr);
						   if ((finDlyEnrichmentsVb.getFdeStatus())== vObjNumTab.getNumSubTab()){%>
								<option Selected value  = "<%=vObjNumTab.getNumSubTab()%>">  <%=vObjNumTab.getDescription().trim()%></option>
						   <%}else{%>
								<option value = "<%=vObjNumTab.getNumSubTab()%>">  <%=vObjNumTab.getDescription().trim()%></option>
						   <%}}%>
		        </select>
		       </td>
			   
		   </tr>
			<tr>
			    <td nowrap id="tdID"><message:message code="country"/><span style="color:red;"> *</span></td>
				<td nowrap id="tdID">
				<input class="x-form-text x-form-field" style="width: 180px;" type="text" id="txtCountry1" readonly=readonly  name="country"  value="<%=finDlyEnrichmentsVb.getCountry()%>"/>
				</td>
				<td nowrap id="tdID"><message:message code="leBook"/><span style="color:red;"> *</span></td>
				<td id="tdID">
				<input class="x-form-text x-form-field" style="width: 180px;" type="text" id="txtLeBook1" readonly=readonly name="leBook" style="text-align:right" value="<%=finDlyEnrichmentsVb.getLeBook()%>"/></td>
	 			<td nowrap id="tdID"><message:message code="solId"/>&nbsp;</td>
				<td nowrap id="tdID">
				<input class="x-form-text x-form-field" style="width: 180px;"  type="text" id="txtSolId1" readonly=readonly name="solId" value="<%=finDlyEnrichmentsVb.getSolId()%>"/>
				</td>
			</tr>
			<tr><td nowrap id="tdID"><message:message code="officeAccount"/>&nbsp;</td>
				<td nowrap id="tdID">
				<input class="x-form-text x-form-field" style="width: 180px;" type="text" id="txtOfficeAccount1" readonly=readonly name="officeAccount" value="<%=finDlyEnrichmentsVb.getOfficeAccount()%>"/>
				</td>
				<td nowrap id="tdID"><message:message code="visionGl"/>&nbsp;</td>
				<td nowrap id="tdID">
				<input class="x-form-text x-form-field" style="width: 180px;" type="text" id="txtVisionGl1" readonly=readonly name="visionGl" value="<%=finDlyEnrichmentsVb.getVisionGl()%>"/>
				</td>
			</tr>	
			<tr><td nowrap id="tdID"><message:message code="tranId"/>&nbsp;</td>
				<td nowrap id="tdID">
				<input class="x-form-text x-form-field" style="width: 180px;" type="text" name="tranId" readonly=readonly id="txtTranId1" value="<%=finDlyEnrichmentsVb.getTranId()%>"/></td>
			    <td nowrap id="tdID"><message:message code="partTranSrlNum"/>&nbsp;</td>
				<td nowrap id="tdID">
				<input class="x-form-text x-form-field" style="width: 180px;" type="text" name="partTranSrlNum" readonly=readonly id="txtPartTranSrlNum1" value="<%=finDlyEnrichmentsVb.getPartTranSrlNum()%>"/></td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="product"/>&nbsp;</td>
				<td nowrap id="tdID"> 
				<input class="x-form-text x-form-field" style="width: 180px;" type="text" name="product1" readonly=readonly id="txtProduct" value="<%=finDlyEnrichmentsVb.getProduct()%>"/></td>
				<td nowrap id="tdID"><message:message code="tranDate"/>&nbsp;</td>
				<td nowrap id="tdID">
				<input type="text" class="x-form-text x-form-field" style="width: 180px;" name="tranDate" readonly=readonly id="txtTranDate1" value="<%=finDlyEnrichmentsVb.getTranDate()%>"/></td>
				<td nowrap id="tdID"><message:message code="valueDate"/>&nbsp;</td>
				<td nowrap id="tdID"> 
				<input type="text" class="x-form-text x-form-field" style="width: 180px;" name="valueDate1" readonly=readonly id="txtValueDate" value="<%=finDlyEnrichmentsVb.getValueDate()%>"/></td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="tranccy"/>&nbsp;</td>
				<td nowrap id="tdID">
				<input class="x-form-text x-form-field" type="text" style="width: 180px;" name="tranCcy" readonly=readonly id="txtTranCcy1" value="<%=finDlyEnrichmentsVb.getTranCcy()%>"/></td>
				<td nowrap id="tdID"><message:message code="trantype"/>&nbsp;</td>
				<td nowrap id="tdID"> 
				<input class="x-form-text x-form-field" type="text" style="width: 180px;" name="tranType"  readonly=readonly id="txtTranType1" value="<%=finDlyEnrichmentsVb.getTranType()%>"/></td>
				<td nowrap id="tdID"><message:message code="tranAmt"/>&nbsp;</td>
				<td nowrap id="tdID"> 
				<input class="x-form-text x-form-field" type="text" style="width: 180px; text-align:right;" name="tranAmt" readonly=readonly id="txtTranAmt1" value="<%=finDlyEnrichmentsVb.getTranAmt()%>"/> </td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="misCurrency"/>&nbsp;</td>
				<td nowrap id="tdID"> 
				<input type="text" class="x-form-text x-form-field" style="width: 180px;" name="misCurrency" readonly=readonly id="txtMisCurrency" value="<%=finDlyEnrichmentsVb.getMisCurrency()%>"/></td>
			
	            <td id="tdID"><message:message code="imbalance" /></td>
		    	<td id="tdID">
				<input type="text"  class="x-form-text x-form-field" style="width: 180px;text-align:right;" readonly=readonly  autocomplete="off" name="imbalance" id="txtImBalance"
				 value="<%=finDlyEnrichmentsVb.getImbalance()%>">
			    </td>
			    <td id="tdID"></td>
			    <td id="tdID" >
				<label  href="#" style="margin-left:10px; width: 180px;"  class="msgButton" id="btnCreatePosting"  onclick="fncreatePostings()"><message:message code="CreatePosting" /></label > 
			   </td>
          </tr>
	      <tr>
	        <td colspan="6" id="tdID"><hr id="hrcol"></td>
          </tr>
 </table>
<table border="0"   cellpadding="0" cellspacing="1" width=15% class="pagination">
    <%if(intRecCount>1){%>
    	 <tr class="row1" id="displayadj">
    	 	 <%if(index1 > 1){%>
	    		<td  class="rgt" style="visibility:visible;cursor: pointer;width: 10%;" >
	    		<img id = "imgprevious" onclick="navPageprev(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
	    		</td>
	    	 <%}else{%>
	    		<td  class="rgt" style="visibility:visible;width: 10%;" >
	    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
	    		</td>
	    	 <%}%>
	   	       <td width="10%" nowrap style="visibility: visible;color:#000;font-weight:bold;" >
	   	 	   <%=displayMessage%>
	   	 	   </td>
   	         <%if ((index1 * pageSize) < intRecCount){%>
	    		<td  class="left" style="visibility:visible; cursor: pointer; width:10%" >
	    		<img id = "imgprevious" onclick="navPagenext(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
	    		</td>
    	     <%}else{%>
	    		<td  class="left" style="visibility:visible;width:10%" >
	    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
	    		</td>
    	     <%}%>
    	<%}%>
        </tr>
 </table>
  <div id="tableIDposting" class="tablestyle"  style="margin-top: -8px;margin-bottom: -8px">
  </div>
  <table border="0"   cellpadding="0" cellspacing="1" width=15% class="pagination" >
    <%if(intRecCount>1){%>
    	 <tr class="row1" id="displayadj">
    	 	 <%if(index1 > 1){%>
	    		<td  class="rgt" style="visibility:visible;cursor: pointer;width: 10%;" >
	    		<img id = "imgprevious" onclick="navPageprev(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
	    		</td>
	    	 <%}else{%>
	    		<td  class="rgt" style="visibility:visible;width: 10%;" >
	    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
	    		</td>
	    	 <%}%>
	   	       <td width="10%" nowrap style="visibility: visible;color:#000;font-weight:bold;" >
	   	 	   <%=displayMessage%>
	   	 	   </td>
   	         <%if ((index1 * pageSize) < intRecCount){%>
	    		<td  class="left" style="visibility:visible; cursor: pointer; width:10%" >
	    		<img id = "imgprevious" onclick="navPagenext(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
	    		</td>
    	     <%}else{%>
	    		<td  class="left" style="visibility:visible;width:10%" >
	    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
	    		</td>
    	     <%}%>
    	<%}%>
        </tr>
 </table>
 </form>
</div>
</div>
 <%if ( arrListMain1.size() > 0 && actionType.equals("Delete1") != true){%>
  <%if (actionType.equals("Clear") != true && (strSeverity == "S" || strSeverity == "")) {%>
		<div width="100%" id="divMakerVerifier1">
		<div id="divMakerVerifierInner" style="margin-bottom: 65px">
				<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (vObjAdj.getMaker() != 0){%> <%=vObjAdj.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=vObjAdj.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (vObjAdj.getMaker() != 0){%> <%=vObjAdj.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=vObjAdj.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=vObjAdj.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=vObjAdj.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (vObjAdj.getVerifier() != 0){%> <%=vObjAdj.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=vObjAdj.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (vObjAdj.getVerifier() != 0){%> <%=vObjAdj.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=vObjAdj.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=vObjAdj.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=vObjAdj.getDateLastModified()%>"/>
						</div>
					</td>
					</tr>
			</table>
		</div>
  </div>
<%}%>
<%}%>

<script>
	<%if (actionType.equalsIgnoreCase("Clear") == false && arrListMain1.size() > 0 ){%>
	     document.frmFinDlyEnrichments.htxtoffset.value = <%=arrListMain1.size()%>
	     var len= $('#tableIDposting > table').length;  
		  if(len>0 && actionType=="QueryResults"||actionType=="Save"||actionType=="Saveall"){
		     $('#tableIDposting').text(''); 
		  }
		     <%int intidx = 0;
		  for(FinDlyEnrichmentsVb finDlyEnrichmentsVb1 : arrListMain1){%>
	         addControls(<%=intidx%>);
	         document.getElementById("txtmaxEnrichSeq"+<%=intidx%>).value="<%=finDlyEnrichmentsVb.getMaxEnrichSeq()== 0 ? 1 : finDlyEnrichmentsVb.getMaxEnrichSeq()%>"; 
	         document.getElementById("txtEnrichSeq"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getEnrichSeq()%>";
	         document.getElementById("txtAdjContractId"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getContractId()%>";
	         document.getElementById("txtOrgContractId"+<%=intidx%>).value="<%=finDlyEnrichmentsVb.getContractId()%>";
	         document.getElementById("txtAdjCustomerId"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getCustomerId()%>";
	         document.getElementById("txtOrgCustomerId"+<%=intidx%>).value="<%=finDlyEnrichmentsVb.getCustomerId()%>";
	         document.getElementById("txtAdjCostCenter"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getCostCenter()%>";
	         document.getElementById("txtAdjTranAmount"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getTranAmt()%>";
	         document.getElementById("txtOrgTranAmount"+<%=intidx%>).value="<%=finDlyEnrichmentsVb.getTranAmt()%>";
	         document.getElementById("txtAdjTranParticular"+<%=intidx%>).value="<%=finDlyEnrichmentsVb1.getTranParticular()%>";
	         document.getElementById("txtOrgTranParticular"+<%=intidx%>).value="<%=finDlyEnrichmentsVb.getTranParticular()%>";
	         document.getElementById("txtAcid"+<%=intidx%>).value="<%=finDlyEnrichmentsVb.getAcid()%>";
	         document.getElementById("txtNewRecord" + <%=intidx%>).value="<%=finDlyEnrichmentsVb.isNewRecord()%>";
	         $('#txtmaxEnrichSeq').val(document.getElementById("txtEnrichSeq"+<%=intidx%>).value);
            <%intidx++;%>
       <%}%>
<%}%>
</script>
<div style="background-color: #D4EEF9 !important" >
  <table id="btnOnlyClose" border="0" width="45%" align="center">
	 <%if("QueryResults".equalsIgnoreCase(actionType)||"Authorize".equalsIgnoreCase(actionType)||"Delete".equalsIgnoreCase(actionType)||"Save".equalsIgnoreCase(actionType)||"Saveall".equalsIgnoreCase(actionType) ||"Delete1".equalsIgnoreCase(actionType)){%><tr>
	 <td  id="tdClear" style="width:10%"></td>
    <td  id="imgClear1" > 
      <div align="center" id="imgClear2" >
       <a href="#"  class="button clear" onclick="fnClearPop()" title="<message:message code="clear" />"><message:message code="clear" /></a>
      </div>
    </td>
     <td id="tdClose" style="width:10%"></td>
     <td id="imgClose1" > 
      <div align="center" id="imgClose2" >
       <a href="#"  class="button reject" onclick="fnClose()" title="<message:message code="close" />"><message:message code="close" /></a>
      </div>
     </td>
     
	 <td  id="tdDelete"  style="width:10%"></td>
     <td  id="imgDelete1" > 
      <div align="center" id="imgDelete2" >
       <a href="#"  class="button delete" onclick="fnDelete()" title="<message:message code="delete" />"><message:message code="delete" /></a>
      </div>
     </td>
    
	 	<td id="tdSave" style="width:10%"></td>
     <td  id="imgSave1" > 
      <div align="center" id="imgSave2" >
       <a href="#"  class="button add" onclick="fnSave()" title="<message:message code="save" />"><message:message code="save" /></a>
      </div>
     </td>
   
    
     <td id="tdSaveAll" style="width:10%"></td>
      <td  id="imgSaveAll1" > 
      <div align="center" id="imgSaveAll2" >
       <a href="#" style="width:50px" class="button add" onclick="fnSaveAll()" title="<message:message code="Saveall" />"><message:message code="Saveall" /></a>
      </div>
     </td>
      
	 <%}%> 
	 <%if(finDlyEnrichmentsVb.getPendingRecordCount()<=0 && arrListMain1.size() > 0 && arrListMain1 != null && "QueryResults".equalsIgnoreCase(actionType) ){%>
		
		<td style="width:10%" id="tdAuthorize" ></td>
		 <td  id="imgAuthorize1" > 
	      <div align="center" id="imgAuthorize2" >
	       <a href="#" class="button approve" onclick="fnAuthorize()" title="<message:message code="authorize" />"><message:message code="authorize" /></a>
	      </div>
	     </td> 	
	 <%}else if("Authorize".equalsIgnoreCase(actionType) && "S".equalsIgnoreCase(strSeverity)){%>
	    <td id="tdAuthorize" style="width:10%"></td>
		 <td  id="imgClose1" > 
	      <div align="center" id="imgClose2" >
	       <a href="#"  class="button reject" onclick="fnClose()" title="<message:message code="close" />"><message:message code="close" /></a>
	      </div>
	     </td> 	
	 <%}%>
	 
	 <%if("Authorize".equalsIgnoreCase(actionType) && "F".equalsIgnoreCase(strSeverity)){%>
	    <td id="tdAuthorize" style="width:10%"></td>
		 <td  id="imgAuthorize1"> 
	      <div align="center" id="imgAuthorize2" >
	       <a href="#"  class="button approve" onclick="fnAuthorize()" title="<message:message code="authorize" />"><message:message code="authorize" /></a>
	      </div>
	     </td> 	
	 <%}%>
    <%if("Save".equalsIgnoreCase(actionType) && "Saveall".equalsIgnoreCase(actionType)){%>
       <%if("Delete".equalsIgnoreCase(actionType) && arrListMain1.size() > 0){%>
	     <td  id="tdDelete"  style="width:10%"></td>
	     <td  id="imgDelete1" > 
	      <div align="center" id="imgDelete2" >
	       <a href="#" class="button delete" onclick="fnDelete()" title="<message:message code="delete" />"><message:message code="delete" /></a>
	      </div>
	     </td>
      <%}%>
       <%if(finDlyEnrichmentsVb.getPendingRecordCount()<=0  && arrListMain1.size() > 0){%>
	     <td id="tdAuthorize" style="width:10%"></td>
		 <td  id="imgAuthorize1"> 
	      <div align="center" id="imgAuthorize2" >
	       <a href="#"  class="button approve" onclick="fnAuthorize()" title="<message:message code="authorize" />"><message:message code="authorize" /></a>
	      </div>
	     </td> 
      <%}%>
     <%}%>
</tr>
	</table>
</div>
 <%if( !"Clear".equalsIgnoreCase(actionType) && !"Delete".equalsIgnoreCase(actionType)  && strResult.trim().length() > 0 ){
	 if("F".equalsIgnoreCase(strSeverity)){%>
      <script>
	   $.msgBox({
	       title:"<message:message code='error' javaScriptEscape='true' />",
	       content:"<%=strResult%>",
	       type:"error"
          });
		</script>	
   <%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			$.msgBox({
			    title:"<message:message code='success' javaScriptEscape='true' />",
			    content:"<%=strResult%>",
			    afterClose: function() {
			    	var rep = [];
			  		$('table.display > tbody > tr td#ch input[type="checkbox"]:checked').each(function(i, selected) {
			  		rep[i]=$(this).attr('id');
			  	    });
				  	if('<%=vObjAdj%>'!= 'null'){
				  		 var tab="";
		        		 $("#tableIDposting > table" ).each(function(i, selected) {
	        			    var tableID=$(this).attr('class');
	        			    tab=tableID.split("tableIDposting");
							document.getElementById('txtOrgCustomerId'+tab+'').value = document.getElementById('txtOrgCustomerId'+rep+'').value
							document.getElementById('txtOrgContractId'+tab+'').value = document.getElementById('txtOrgContractId'+rep+'').value
							document.getElementById('txtOrgTranAmount'+tab+'').value = document.getElementById('txtOrgTranAmount'+rep+'').value
							document.getElementById('txtOrgTranParticular'+tab+'').value = document.getElementById('txtOrgTranParticular'+rep+'').value
			             }); 
		        		
					 }
					
				 }
			 
			 });
		</script>
 <%}%>
<%}%>
<script>
    var len= $('#tableIDposting > table').length;  
    if(len>0){
    	$('#tableIDposting > table').css('display','none'); 
    	$('#tableIDposting > .tableIDposting0').css('display','block'); 
    	var enablecost='<%=finDlyEnrichmentsVb.getEnableCostCenter()%>';
    	$( "#tableIDposting > table" ).each(function(i, selected) {
    	
    	if(($('#txtAdjContractId'+i).val() =='0' && $('#txtAdjCustomerId'+i).val()=='D000')||<%=finDlyEnrichmentsVb.getEnableCostCenter()%>){
		$('.tableIDposting'+i+' > tbody > tr > td > #txtAdjCostCenter'+i+'').removeAttr('readonly');
		$('.tableIDposting'+i+' > tbody > tr > td > #txtAdjCostCenter'+i+'').css('background-color','white');
		$('.tableIDposting'+i+' > tbody > tr > td > #imgAdjCostCenter'+i+'').attr("onClick","fnBlock();fnCostCenter('txtAdjCostCenter"+ i + "', '', '<message:message code='costCenter'/>')");
		$('.tableIDposting'+i+' > tbody > tr > td > #imgAdjCostCenter'+i+'').css('cursor','pointer');	
	}
	else{
	    $('.tableIDposting'+i+' > tbody > tr > td > #txtAdjCostCenter'+i+'').attr('readonly','readonly');
		$('.tableIDposting'+i+' > tbody > tr > td > #txtAdjCostCenter'+i+'').css('background-color','#eee');
		$('.tableIDposting'+i+' > tbody > tr > td > #imgAdjCostCenter'+i+'').removeAttr('onClick');
		$('.tableIDposting'+i+' > tbody > tr > td > #imgAdjCostCenter'+i+'').css('cursor','default'); 
	}
	if(!stringHasValue($('#txtAdjContractId'+i).val()) || !stringHasValue($('#txtAdjCustomerId'+i).val())){
		$('.tableIDposting'+i+' > tbody > tr > td > #txtAdjCostCenter'+i+'').val("");
		$('.tableIDposting'+i+' > tbody > tr > td > #txtAdjCostCenter'+i+'').attr('readonly','readonly');
		$('.tableIDposting'+i+' > tbody > tr > td > #txtAdjCostCenter'+i+'').css('background-color','#eee');
		$('.tableIDposting'+i+' > tbody > tr > td > #imgAdjCostCenter'+i+'').removeAttr('onClick');
		$('.tableIDposting'+i+' > tbody > tr > td > #imgAdjCostCenter'+i+'').css('cursor','default');
	}
		}); 
      }
 </script>  
<style type="text/css"> 
 #dragText{
	 position:absolute; 
	 bottom:.5px;
	 width:100%;
	 height:2%;
	 padding-top: 10px;
 }
 #tableIDposting > table{
 	 padding: 0 10px 10px !important;
 	 width:98%;
 }
#tdID1 {
    padding-top: 10px;
    padding-left:25px;
}
#tdID2 {
    padding-top: 10px;
    padding-left:30px;
}
.tablestyle{
  margin: 1px;
  font-weight: bold;
}
.centerheading1 {
   background-color:#CCC; 
} 

 </style>
<script type="text/javascript">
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
    
    var recCount = $('#htxtoffset1').val();
	 var a = 0; 
	 for(a = 0;a < recCount;a++){
	 	if(($('#txtAdjContractId'+a).val() != '0' && $('#txtAdjCustomerId'+a).val() != 'D000') || $('#txtCostEnable').val() == false ||   $('#txtCostEnable').val() == 'false'){
	 		$('#imgAdjCostCenter'+a).removeAttr('onClick');
	 		$('#imgAdjCostCenter'+a).css('cursor','default');
	 	}
	 }
	  $("#tableIDposting > table" ).each(function(i, selected) {
	    		$(this).css("display","none");
				   
			});
	 $('#tableIDposting > table:first').css('display','block');
</script>
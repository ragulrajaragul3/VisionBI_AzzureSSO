<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.DBPFinDlyTransCountVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script type="text/javascript" src="js/StringUtils.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int intRecCount        = 0;
	String strCategory        = "";
  	String actionType         = "Clear";
  	String strResult          = "";
  	String strSeverity        = "";
  	int Ctr                   = 0;
  	int Ctr2                  = 0;
  	int pageSize = 20;
  	HttpSession httpses       = request.getSession();
  	ArrayList<DBPFinDlyTransCountVb> dbpFinDlyTransCountList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	DBPFinDlyTransCountVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	ArrayList<AlphaSubTabVb> arrListChannel = null;
	ArrayList<NumSubTabVb> arrListSourceId = null;
		ArrayList<AlphaSubTabVb> dbpStatusAC = null;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
		     arrListSourceId= (ArrayList) list.get(0);
			 dbpStatusAC= (ArrayList) list.get(1);
			 arrListChannel= (ArrayList) list.get(2);
		}
		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		dbpFinDlyTransCountList = new ArrayList();
		vObjMain = new DBPFinDlyTransCountVb();
		dbpFinDlyTransCountList.add(vObjMain);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (DBPFinDlyTransCountVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			dbpFinDlyTransCountList = (ArrayList)exceptionCode.getResponse(); 
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = dbpFinDlyTransCountList.size();
	}
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();		
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
		}else{
			strSeverity = "F";
			if(strResult.indexOf("]; ORA-")>0)
				strResult = strResult.substring(0, strResult.indexOf("]; ORA-"));			
		}
		vObjMain = (DBPFinDlyTransCountVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		dbpFinDlyTransCountList = (ArrayList)exceptionCode.getResponse();
		intRecCount = dbpFinDlyTransCountList.size();
	}
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = vObjMain.getTotalRows();
	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
	String displayMessage = (((index-1) * pageSize) +1)   + " to " + ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) + " of " + vObjMain.getTotalRows();
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script type="text/javascript">
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
actionType = '<%=actionType%>';
isReadOnlyScreen = true;
var intInitIndex = <%if(dbpFinDlyTransCountList.size()<=0){%>0<%}else{%><%=dbpFinDlyTransCountList.size() > intDisplaySize ? intDisplaySize : dbpFinDlyTransCountList.size()-1 %><%}%>;
window.history.forward(-1);
function disableKeyFields(booleanValue){
	document.frmDBPFinDlyTransCount.txtCountry.disabled = booleanValue;
	document.frmDBPFinDlyTransCount.txtLeBook.disabled = booleanValue;
	document.frmDBPFinDlyTransCount.txtCustomerId.disabled = booleanValue;
	document.frmDBPFinDlyTransCount.txtContractId.disabled = booleanValue;
	document.frmDBPFinDlyTransCount.txtErrorCodes.disabled = booleanValue;
	for( i=0;i <= intInitIndex; i++){
		document.getElementById("lstFinDlyTransCountStatus"+i).disabled = booleanValue;
		document.getElementById("txtOriginalValue"+i).disabled = booleanValue;
	}
}
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmLeBookVariables.txtCountry.value = updateRestCountry;
			document.frmLeBookVariables.txtCountry.disabled = true;
			document.frmLeBookVariables.imgCountry.disabled = true;
			document.getElementById("imgCountry").style.cursor="";
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmLeBookVariables.txtLeBook.value = updateRestLeBook;
			document.frmLeBookVariables.txtLeBook.disabled = true;
			document.frmLeBookVariables.imgLeBook.disabled = true;
			document.getElementById("imgLeBook").style.cursor="";
		}		
		if(stringHasValue(updateRestOucAttribute)){
			for( i=0;i <= intInitIndex; i++){
				document.getElementById("txtProcessOuc"+i).value = updateRestOucAttribute;
				document.getElementById("txtProcessOuc"+i).disabled = true;
				document.getElementById("imgProcessOuc"+i).disabled = true;
				document.getElementById("imgProcessOuc"+i).style.cursor="";
			}
		}		
	}
}
function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	document.frmDBPFinDlyTransCount.txtMainPageTotalRows.value = 0;
	document.frmDBPFinDlyTransCount.txtMainPageInternalStatus.value = 0;
	fnSubmitFormLocal("queryDBPFinDlyTransCount.html","frmDBPFinDlyTransCount");
}
var ajx_req1;
function fnQuery(){
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		document.frmDBPFinDlyTransCount.lstFinDlyTransCountStatus.value = document.getElementById('lstFinDlyTransCountStatus0').value;
		document.frmDBPFinDlyTransCount.txtOriginalValue.value = document.getElementById('txtOriginalValue0').value;
		fnSubmitFormLocal("queryDBPFinDlyTransCount.html","frmDBPFinDlyTransCount");
	<%}else{%>
		if(stringHasValue(sessionStorage.getItem("popup"))){
			$.msgBox({
			    title:"<message:message code='confirm' javaScriptEscape='true' />",
			    content:"<message:message code='alertDoyouwanttorefreshthepopup' javaScriptEscape='true' />",
			    type: "confirm",
			    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
			    success: function (result) {
			        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
			        	fnClickYes();
			        }else{
			        	fnClickNo();
			        }
			    }
			});
			return;
		}else{
			fnClickYes();
		}
    <%}%>
}
function fnClickYes(){
	var c=$('#lightcontent').attr('class');
    if(c=='white_overlaycontent ui-draggable expand' || c=='white_overlaycontent ui-draggable expand1' || c=='white_overlaycontent expand' || c=='white_overlaycontent expand1'){

    	$(".slidingDiv").slideToggle();
        $(this).toggleClass("expanded");
       
        if(screen.height<=768){
        	$('.white_overlaycontent').toggleClass("expand1");
        }else{
        	$('.white_overlaycontent').toggleClass("expand");
        }
        $('#lightcontent').removeAttr('style');
    	 $('#lightcontent').css('border','none');
        $('#lightcontent').css('display','block');
        $('#lightcontent').css('cursor','move');
        $('#lightcontent').css('z-index','1002');
        var w=$('#center').parent().width();
		 $('.white_overlaycontent').removeAttr('style');
	 	 var aw=(w-665)/2;
	 	 $('.white_overlaycontent').css('left',aw);
	 	 $('.white_overlaycontent').css('right',aw);
	 	 var c=$('#lightcontent').attr('class');
	     if(c=='white_overlaycontent ui-draggable expand' || c=='white_overlaycontent ui-draggable expand1' || c=='white_overlaycontent expand' || c=='white_overlaycontent expand1'){
	 		$('#lightcontent').css('border','none');
	     }else{
		    $('#lightcontent').css('border','3px solid #34549A');
	     }
    }
	     var w=$('#center').parent().width();
		 $('.white_overlaycontent').removeAttr('style');
		 var aw=(w-665)/2;
		 $('.white_overlaycontent').css('left',aw);
		 $('.white_overlaycontent').css('right',aw);
		 $('#lightcontent').css('width','665px');

	var queryString='';
	queryString=queryString+'dbpStatus='+document.getElementById('lstFinDlyTransCountStatus0').value;
	queryString=queryString+'&originalValue='+document.getElementById('txtOriginalValue0').value;
	document.frmDBPFinDlyTransCount.lstFinDlyTransCountStatus.value = document.getElementById('lstFinDlyTransCountStatus0').value;
	document.frmDBPFinDlyTransCount.txtOriginalValue.value = document.getElementById('txtOriginalValue0').value;
   if(ajx_req1){
	  	ajx_req1.abort();
  	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupDBPFinDlyTransCount.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend: function (){
		 		document.getElementById('lightcontent').style.display='none';
		 		document.getElementById('fadecontent').style.display='none';	
				showProgressBar();
		  }, complete: function (){
	          	hideProgressBar();
	        	document.getElementById('lightcontent').style.display='block';
				document.getElementById('fadecontent').style.display='block';
		  },
	 	  success: function(output) {
		 	 if(output!="" && output!="0"){
		 		   sessionStorage.setItem("popup",output);
			 	   $('#lightcontent').html(output);
		      }else{
		    	  $('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
		      }
 			}
	  });
}
function fnClear(){
	fnSubmitFormLocal("clearDBPFinDlyTransCount.html","frmDBPFinDlyTransCount");
}
function fnReviewView(intIndex){
	var queryString='';
	queryString=queryString+'&transactionCode='+document.getElementById('txtTransactionCode'+intIndex).value;
	queryString=queryString+'&country='+document.getElementById('txtCountry').value;
	queryString=queryString+'&leBook='+document.getElementById('txtLeBook').value; 
	queryString=queryString+'&channel='+document.getElementById('lstChannel'+intIndex).value;
	queryString=queryString+'&sourceId='+document.getElementById('lstSourceId'+intIndex).value;
	queryString=queryString+'&businessDate='+document.getElementById('txtBusinessDate'+intIndex).value;
	queryString=queryString+'&valueDate='+document.getElementById('txtValueDate'+intIndex).value;
	queryString=queryString+'&contractId='+document.getElementById('txtContractId').value;
	queryString=queryString+'&customerId='+document.getElementById('txtCustomerId').value;
	if(document.getElementById('lightcontent')){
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
    }
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewDBPFinDlyTransCount.html?'+queryString,
	    	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 beforeSend: function (){
		 	  		document.getElementById('lightcontentSelection').style.display='none';
					document.getElementById('fadecontentreview').style.display='none';	
     		        showProgressBar();
  	 	    },complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontentSelection').style.display='block';
					document.getElementById('fadecontentreview').style.display='block';
					$('#lightcontentSelection').css('width','95%');
					$('#lightcontentSelection').css('margin','auto');
					$('#lightcontentSelection').css('left','3%');
					var cenH=$('#center').parent().height();
					var tabH=120;
					var dataH=cenH - (tabH);
					$('.slidingDivSelection').css('height',dataH+"px");
					 $('.slidingDiv1 > .display1').dataTable( {
				 		"scrollY":dataH+"px",
				 		"scrollCollapse": true,
				 		"paging": false,
				 		"searching": false,
				 		"info": false,
				 		"ordering": false,
				 		"destroy": false
				 	     });	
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
				      $('body').append('<div id="commonOverlay"></div>');
 	        },
		 	  success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 $('#lightcontentSelection').html(output);
			      }
	 			}
		  });

}
function createControls(intVal){
    for(intIndex = 0; intIndex < intVal; intIndex++){
       
        if(intIndex==0){
        	 addControls(intIndex, 'N');
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
}

function addControls(intIndex, query){
    var strInnerHtml = "";
	var tableObj = document.getElementById("gridtableID");
	var e1 = document.createElement('tr');
    var td1 = document.createElement('td');
    var td2 = document.createElement('td');
    var td3 = document.createElement('td');
    var td4 = document.createElement('td');
    var td5 = document.createElement('td');
    var td6 = document.createElement('td');
    var td7 = document.createElement('td');
    var td8 = document.createElement('td');
    var td9 = document.createElement('td');
    var td10 = document.createElement('td');
    var td11 = document.createElement('td');
    var td12 = document.createElement('td');
    var td13 = document.createElement('td');
    var td14 = document.createElement('td');
    var td15 = document.createElement('td');
    var td16 = document.createElement('td');
    var td17 = document.createElement('td');
    var td18 = document.createElement('td');
    var td19 = document.createElement('td');
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
    td1.align='center';
    td2.align='center';
    td3.align='center';
    td4.align='center';
    td5.align='center';
    td6.align='center';
    td7.align='center';
    td8.align='center';
    td9.align='center';
    td10.align='center';
    td11.align='center';
    td12.align='center';
    td13.align='center';
    td14.align='center';
    td15.align='center';
    td16.align='center';
    td17.align='center';
    td18.align='center';
    td19.align='center';
    
    td1.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtOfficeAccount"+ intIndex + "' id='txtOfficeAccount"+ intIndex + "' value='' style='width:95%;text-transform:uppercase;'  maxlength=20 readonly='readonly'>";
    
    strInnerHtml = strInnerHtml+"<input class='x-form-text x-form-field' type='text' name='txtVisionGl"+ intIndex + "' id='txtVisionGl"+ intIndex + "' value='' style='width:85%;text-transform:uppercase;'  maxlength=12 readonly='readonly'>";
    td2.innerHTML= strInnerHtml;
    
    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtGlEnrichId"+ intIndex + "' id='txtGlEnrichId"+ intIndex + "' value='' style='width:85%;text-transform:uppercase;' maxlength=4 readonly='readonly'>";
    td3.innerHTML= strInnerHtml;
    
    strInnerHtml = " <select class='chosen-select' disabled='true' style='width:100%' name='lstChannel"+ intIndex + "' id='lstChannel"+ intIndex + "' size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < arrListChannel.size(); intidx++){%>
    	<%AlphaSubTabVb alphaSubTabVb = (AlphaSubTabVb) arrListChannel.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=alphaSubTabVb.getAlphaSubTab()%>' ><%=alphaSubTabVb.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td4.innerHTML= strInnerHtml;

	td5.innerHTML= " <input class='businessDate' type='text' readonly='readonly' name='txtBusinessDate"+ intIndex + "' id='txtBusinessDate"+ intIndex + "' value='' style='width:95%'  maxlength=25 readonly='readonly'>";

	td6.innerHTML= " <input class='valueDate' type='text' readonly='readonly' name='txtValueDate"+ intIndex + "' id='txtValueDate"+ intIndex + "' value='' style='width:95.5%' maxlength=25 readonly='readonly'>";

    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtTransactionCode"+ intIndex + "' id='txtTransactionCode"+ intIndex + "' value='' style='width:85%;text-transform:uppercase;' maxlength=10 readonly='readonly'>";
    td7.innerHTML= strInnerHtml;
    	
    strInnerHtml = " <select class='chosen-select' disabled='true'  style='width:100%' name='lstSourceId"+ intIndex + "' id='lstSourceId"+ intIndex + "' >";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < arrListSourceId.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListSourceId.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td8.innerHTML= strInnerHtml;

	strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtProcessOuc"+ intIndex + "' id='txtProcessOuc"+ intIndex + "' value='' style='width:75%;text-transform:uppercase;' maxlength=10 readonly='readonly'>";
    td9.innerHTML= strInnerHtml;

    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtCurrency"+ intIndex + "' id='txtCurrency"+ intIndex + "' value='' style='width:70%;text-transform:uppercase;' maxlength=3 readonly='readonly'>";
    td10.innerHTML= strInnerHtml;    
    
    td11.innerHTML=  " <input class=' x-form-text x-form-field' type='text' name='txtTransVolumeCr"+ intIndex + "' id='txtTransVolumeCr"+ intIndex + "' value='' style='text-align:right;width:150px;'  maxlength=24 readonly='readonly'>";
    
	td12.innerHTML=  " <input class=' x-form-text x-form-field' type='text' name='txtTransVolumeDr"+ intIndex + "' id='txtTransVolumeDr"+ intIndex + "' value='' style='text-align:right;width:150px;'  maxlength=24 readonly='readonly'>";

	td13.innerHTML=  " <input class=' x-form-text x-form-field' type='text' name='txtTransCountCr"+ intIndex + "' id='txtTransCountCr"+ intIndex + "' value='' style='text-align:right;width:100px;' maxlength=8 readonly='readonly'>";

	td14.innerHTML=  " <input class=' x-form-text x-form-field' type='text' name='txtTransCountDr"+ intIndex + "' id='txtTransCountDr"+ intIndex + "' value='' style='text-align:right;width:100px;'  maxlength=8 readonly='readonly'>";

	td15.innerHTML=  " <input class=' x-form-text x-form-field' type='text' name='txtTransFailure"+ intIndex + "' id='txtTransFailure"+ intIndex + "' value='' style='text-align:right;width:100px;'  maxlength=8 readonly='readonly'>";

    strInnerHtml = "<select class='chosen-select' style='width:200px !important;' name='lstFinDlyTransCountStatus"+ intIndex + "'  id='lstFinDlyTransCountStatus"+ intIndex + "' size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' /></option>";
    <% for (int intidx = 0; intidx < dbpStatusAC.size(); intidx++){%>
    	<%AlphaSubTabVb alphaSubTabVb = (AlphaSubTabVb) dbpStatusAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=alphaSubTabVb.getAlphaSubTab()%>' ><%=alphaSubTabVb.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    td16.innerHTML= strInnerHtml;
    
    td17.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtOriginalValue"+ intIndex + "' id='txtOriginalValue"+ intIndex + "' value='' style='width:150px; text-transform: uppercase' size=100 maxlength=10 onblur='fnEnterAlphaNumber(event, this);' onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);'>";
    
    td18.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtOriginalDescription"+ intIndex + "' id='txtOriginalDescription"+ intIndex + "' value='' style='width:95%;' readonly='readonly'>";
	if(query == 'Y' && '<%=strSeverity%>' != 'F')
		td19.innerHTML=" <a  onClick='javascript:fnReviewView("+intIndex+");fnRevDrag();' style='width:150px;cursor:hand;color:#4D6096;' href='#' name='Details"+intIndex+"'><message:message code='view' /></a>";
	else
		td19.innerHTML=" <a  style='color: gray;width:150px;'><message:message code='view' /></a>";
	
    e1.appendChild(td1);
	e1.appendChild(td2);
	e1.appendChild(td3);
	e1.appendChild(td4);
	e1.appendChild(td5);
	e1.appendChild(td6);
	e1.appendChild(td7);
	e1.appendChild(td8);
	e1.appendChild(td9);
	e1.appendChild(td10);
	e1.appendChild(td11);
	e1.appendChild(td12);
	e1.appendChild(td13);
	e1.appendChild(td14);
	e1.appendChild(td15);
	e1.appendChild(td16);
	e1.appendChild(td17);
	e1.appendChild(td18);
	e1.appendChild(td19);
	if(intIndex==0){
		tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}else{
		if($('#gridtableID > tbody > tr#'+intIndex+'').length > 0){
			$('#gridtableID > tbody > tr#'+intIndex+'').html(td1);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td2);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td3);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td4);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td5);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td6);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td7);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td8);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td9);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td10);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td11);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td12);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td13);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td14);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td15);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td16);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td17);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td18);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td19);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
 }
function navPage(d){
	var index = parseInt(document.getElementById("txtMainPageInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider1(index);	
}
function refreshDataProvider1(start){
	disableKeyFields(false);
	document.getElementById("isPagination").value = "true";
	document.getElementById("txtMainPageCurrentPage").value = start;
	document.getElementById("txtMainPageInternalStatus").value = start;
	fnSubmitFormLocal("queryDBPFinDlyTransCount.html","frmDBPFinDlyTransCount");
}
function enableFormItems(booleanValue){
	var limit = document.frmDBPFinDlyTransCount.elements.length;
	for (i=0;i<limit;i++) {
		document.frmDBPFinDlyTransCount.elements[i].disabled = booleanValue;
	}
}

$(document).ready(function(){
	var cenH=$('#center').parent().height();
	var mvH=0;
	var pagH=0;
	var disTabH=0;
	var tabH=0;
	var actH=0;
	
	if($('#tableID').length>0){
		tabH=$('#tableID').height()+22;
	}
	if($('#divMakerVerifierInner').length>0){
		mvH=$('#divMakerVerifierInner').height();
	}
	if($('#divMakerVerifier')){
		pagH=$('#divMakerVerifier').height();
	}
	if($('.display > thead > tr').length>0){
		disTabH=$('.display > thead > tr').height();
	}
	
	var dataH=cenH - (tabH + pagH + mvH + disTabH); 
	var maxH=(dataH/cenH)*100;
	var maxDataH=(maxH/100)*cenH;
	table=$('.display').dataTable( {
		"scrollY":""+dataH+"px",
		"scrollCollapse": true,
		"paging": false,
		"searching": false,
		"info": false,
		"ordering": false,
		"destroy": false,
		"bAutoWidth": false,
		"sScrollX": "99%",
	    "sScrollXInner": "180%",
        "columns": [
				{width:"8%"},
				{width:"8%"},
				{width:"8%"},
				{width:"8%"},
				{width:"8%" },
				{width:"8%" },
				{width:"8%" },
				{width:"8%" },
				{width:"8%" },
				{width:"8%" },
				{width:"8%" },
				{width:"8%"},
				{width:"8%"},
				{width:"8%"},
				{width:"8%"},
				{width:"15%"},
				{width:"20%"},
				{width:"20%"},
				{width:"8%" }
              ]
	     });
		if($('.dataTables_scrollBody').length>0){
	    	$('.dataTables_scrollBody').css('max-height',maxDataH + "px");
	    }
		$(window).resize( function () {
			table.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
        });
});
function fnContractIdLocal(txtCustomerId, txtContractId, title){
	var query = "SELECT CUSTOMER_ID, ACCOUNT_NO, ACCOUNT_NAME AS DESCRIPTION FROM ACCOUNTS WHERE ACCOUNT_STATUS =0 ";
	var customerId = document.getElementById("txtCustomerId").value;
	var contractId = document.getElementById("txtContractId").value;
	var country = document.getElementById("txtCountry").value;
	var leBook = document.getElementById("txtLeBook").value;
	if(stringHasValue(leBook)){
		query =  query+" AND LE_BOOK = ___"+leBook+"--- ";
	} 
	if(stringHasValue(country)){
		query =  query+" AND COUNTRY = ___"+country+"--- "; 
	}	
	if(stringHasValue(customerId)){
		query =  query+" AND CUSTOMER_ID LIKE ___"+customerId+"---! ";
	}
	if(stringHasValue(contractId)){
		query =  query+" AND ACCOUNT_NO LIKE ___"+contractId+"---! ";
	}
	query = query + " ORDER BY ACCOUNT_NO";
	fnQueryString(txtCustomerId, txtContractId , '', "<message:message code='customerId'/>","<message:message code='name'/>", "<message:message code='accountNo'/>", title, query, 3,"ACCOUNT_NAME");		
}
</script>
<form method="POST" name="frmDBPFinDlyTransCount" id="frmDBPFinDlyTransCount">
		<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
	<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=vObjMain.getCurrentPage() %>"/>
	<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=vObjMain.getTotalRows() %>"/>
	<input type="hidden" name="updateAll" id="updateAll" value="false"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type="hidden" name="lstFinDlyTransCountStatus" id="lstFinDlyTransCountStatus" value="<%=vObjMain.getDbpStatus()%>"/>
	<input type="hidden" name="txtOriginalValue" id="txtOriginalValue" value="<%=vObjMain.getOriginalValue()%>"/>
	<input type= "hidden" name="htxtoffset" value="<%=dbpFinDlyTransCountList.size()%>">
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>	
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID">
		<tr>
			<td><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
			<td> 
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="country" style="width: 150px; text-transform: uppercase" 
				maxlength="2" id="txtCountry" value="<%=vObjMain.getCountry()%>" onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);">
				<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" id='imgCountry' onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
			</td>
			<td><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
			<td>
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="leBook" style="width:  375px;"
				maxlength="2" id="txtLeBook" value="<%=vObjMain.getLeBook()%>"onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);">
				<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" id='imgLeBook' onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
			</td>
		</tr>
		<tr>
			<td id="tdID"><message:message code="customerId" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="customerId" style="width: 150px;text-align: left; text-transform: uppercase"
				maxlength="14" id="txtCustomerId" value="<%=vObjMain.getCustomerId()%>"  onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);">
				<img src="images/nav_screen_23.png" class="magimg" class='magimg' id='imgCustomerId' onclick="fnContractIdLocal('txtCustomerId', 'txtContractId', '<message:message code='customerId' />')"/>
			</td>
			<td id="tdID"><message:message code="ContractId" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="contractId" style="width:  375px;text-align: left; text-transform: uppercase"
				maxlength="20" id="txtContractId" value="<%=vObjMain.getContractId()%>"  onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);">
				<img src="images/nav_screen_23.png" class='magimg' id='imgContractId' onclick="fnContractIdLocal('txtCustomerId', 'txtContractId', '<message:message code='ContractId' />')"/>
			</td>			
		</tr>	
		<tr>
			<td id="tdID"><message:message code="errorCodes" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" name="errorCode" id="txtErrorCodes" value="<%=vObjMain.getErrorCode()%>"
				onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" maxlength=10 onKeyPress="fnEnterAlphaNumberSpecialChars(event, this,'_');"
				type="text" size="25" autocomplete="off" style="width: 150px; text-transform: uppercase">
			</td>
			<td id="tdID"><message:message code="description" /></td>
			<td id="tdID">
				<input type="text" style="width: 375px;" autocomplete="off" readonly="readonly" value="" id="txtErrorDescription" 
				name="errorDescription" class=" x-form-text x-form-field">
			</td>			
		</tr>
	</table>
	   <table class="display" id="gridtableID">
            <thead>
                <tr>
				<th style="width:8%;white-space:nowrap;" class="ui-state-default" nowrap><message:message code="officeAccount"/>&nbsp;<font color="#FF0000">*</font></th>
				<th style="width:8%;white-space:nowrap;" class="ui-state-default" nowrap><message:message code="visionGL"/>&nbsp;<font color="#FF0000">*</font></th>
				<th style="width:8%;white-space:nowrap;" class="ui-state-default" nowrap><message:message code="glEnrichId"/>&nbsp;<font color="#FF0000">*</font></th>
				<th style="width:8%;white-space:nowrap;" class="ui-state-default" nowrap><message:message code="channel"/>&nbsp;<font color="#FF0000">*</font></th>
				<th style="width:8%;white-space:nowrap;" class="ui-state-default" nowrap><message:message code="businessDate"/>&nbsp;<font color="#FF0000">*</font></th>
				<th style="width:8%;white-space:nowrap;" class="ui-state-default" nowrap><message:message code="valueDate"/>&nbsp;<font color="#FF0000">*</font></th>
				<th style="width:8%;white-space:nowrap;" class="ui-state-default" nowrap><message:message code="transCode"/>&nbsp;<font color="#FF0000">*</font></th>
		        <th style="width:8%;white-space:nowrap;" class="ui-state-default" nowrap><message:message code="sourceId" /></th>
		        <th style="width:8%;white-space:nowrap;" class="ui-state-default" nowrap><message:message code="ProcessOuc" />&nbsp;<font color="#FF0000">*</font></th>
		        <th style="width:8%;white-space:nowrap;" class="ui-state-default" nowrap><message:message code="currency" /></th>
		        <th style="width:8%;white-space:nowrap;" class="ui-state-default" nowrap><message:message code="CrVolume" /></th>
		        <th style="width:8%;white-space:nowrap;" class="ui-state-default" nowrap><message:message code="DrVolume" /></th>  
		        <th style="width:8%;white-space:nowrap;" class="ui-state-default" nowrap><message:message code="cr.Count" /></th>
		        <th style="width:8%;white-space:nowrap;" class="ui-state-default" nowrap><message:message code="dr.Count" /></th>
		        <th style="width:8%;white-space:nowrap;" class="ui-state-default" nowrap><message:message code="transFailure" /></th>
		        <th style="width:15%;white-space:nowrap;" class="ui-state-default" nowrap><message:message code="status" /></th>
		        <th style="width:20%;white-space:nowrap;" class="ui-state-default" nowrap><message:message code="originalValue" /></th>
		        <th style="width:20%;white-space:nowrap;" class="ui-state-default" nowrap><message:message code="description" /></th>
		        <th style="width:8%;white-space:nowrap;" class="ui-state-default" nowrap><message:message code="details"/></th>
                </tr>
            </thead>
			<tbody></tbody>
		</table>
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && dbpFinDlyTransCountList.size() > 0 ){%>
	document.frmDBPFinDlyTransCount.htxtoffset.value = <%=dbpFinDlyTransCountList.size()%>
	<%int intidx = 0;
	for(DBPFinDlyTransCountVb dbpFinDlyTransCountVb : dbpFinDlyTransCountList){%>
		addControls(<%=intidx%>, 'Y');
         document.getElementById("lstChannel"+<%=intidx%>).value="<%=dbpFinDlyTransCountVb.getChannel()%>";
         document.getElementById("txtBusinessDate"+<%=intidx%>).value="<%=dbpFinDlyTransCountVb.getBusinessDate()%>";
         document.getElementById("txtTransactionCode"+<%=intidx%>).value="<%=dbpFinDlyTransCountVb.getTransactionCode()%>";
         document.getElementById("lstSourceId"+<%=intidx%>).value="<%=dbpFinDlyTransCountVb.getSourceId()%>";
         document.getElementById("txtCurrency"+<%=intidx%>).value="<%=dbpFinDlyTransCountVb.getCurrency()%>";
         document.getElementById("txtTransCountDr"+<%=intidx%>).value="<%=dbpFinDlyTransCountVb.getTransCountDr()%>";
         document.getElementById("txtTransCountCr"+<%=intidx%>).value="<%=dbpFinDlyTransCountVb.getTransCountCr()%>";
         document.getElementById("txtTransFailure"+<%=intidx%>).value="<%=dbpFinDlyTransCountVb.getTransFailure()%>";
         document.getElementById("txtTransVolumeDr"+<%=intidx%>).value="<%=dbpFinDlyTransCountVb.getTransVolumeDr()%>";
         document.getElementById("txtTransVolumeCr"+<%=intidx%>).value="<%=dbpFinDlyTransCountVb.getTransVolumeCr()%>";
         document.getElementById("txtProcessOuc"+<%=intidx%>).value="<%=dbpFinDlyTransCountVb.getProcessOuc()%>";
         document.getElementById("txtOfficeAccount"+<%=intidx%>).value="<%=dbpFinDlyTransCountVb.getOfficeAccount()%>";
         document.getElementById("txtVisionGl"+<%=intidx%>).value="<%=dbpFinDlyTransCountVb.getVisionGl()%>";
         document.getElementById("txtGlEnrichId"+<%=intidx%>).value="<%=dbpFinDlyTransCountVb.getGlEnrichId()%>";
         document.getElementById("txtValueDate"+<%=intidx%>).value="<%=dbpFinDlyTransCountVb.getValueDate()%>";
         document.getElementById("lstFinDlyTransCountStatus"+<%=intidx%>).value="<%=dbpFinDlyTransCountVb.getDbpStatus()%>";
         document.getElementById("txtOriginalValue"+<%=intidx%>).value="<%=dbpFinDlyTransCountVb.getOriginalValue()%>";
         document.getElementById("txtOriginalDescription"+<%=intidx%>).value="<%=dbpFinDlyTransCountVb.getOriginalValueDescription()%>";         
	<%intidx++;
	}
	if(intRecCount < 20){
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
}else {%>
	createControls(20);
<%}%>
document.getElementById('idPreviousActionType').value = actionType;
fnUpdateRestrication();
$(function() {
	var intCount = document.frmDBPFinDlyTransCount.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		$('.businessDate').datepick();
		$('.valueDate').datepick();
		table.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
	}		
});
</script>
<div width="100%" id="divMakerVerifier">

<%if (intRecCount >= 1  && "S".equalsIgnoreCase(strSeverity)){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;" border="0" width="100%" cellspacing=0 >
   	<tr>
    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=displayMessage%>
    	</td>
    	<%if(index > 1){%>
    		<td width="100" class="rgt" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((index * pageSize) < totalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}if (intRecCount > intDisplaySize)
		intRecCount = intDisplaySize ;%>
   </tr>
 </table>
<%}%>
</div>
</form>
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			actionType = '<%=vObjMain.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			document.frmDBPFinDlyTransCount.txtMainPageTotalRows.value = 0;
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}}
if(vObjMain.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)){ %>
<script type="text/JavaScript">
	disableKeyFields(true);
</script>
<%}%>
	<div id="lightcontentreview" class="white_overlaycontentreview">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code="review" /></span>
	</div>
	<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="dbpFinDlyTransCount" />&nbsp;&nbsp; <message:message code="query" /></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
<div id="lightcontentSelection" class="white_overlaycontentreviewselection" style="border:3px solid #006599;">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code="dbpFinDlyTransCountDetails" /></span>
	</div>
	<div class="slidingDivSelection"
		style="display: block; background-color: #000; height: 500px; width: 560px;">
	</div>
</div>
<div id="fadecontentSelection" class="black_overlaycontentreviewselection"></div>
<%if (queryPopupLength>2) { %>
<script>
if( sessionStorage.getItem("popup")!=''){
	document.getElementById('lightcontent').style.display='block';
	document.getElementById('fadecontent').style.display='block';
	$("#lightcontent").html(sessionStorage.getItem("popup"));
	
	$(".slidingDiv").slideToggle();
    $(this).toggleClass("expanded");
    if(screen.height<=768){
    	$('.white_overlaycontent').toggleClass("expand1");
    }else{
    	$('.white_overlaycontent').toggleClass("expand");
    }
}
</script>
<%}%>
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
    }function fnSubmitFormLocal(action, formId){
    	disableKeyFields(false);
    	var queryString='';
    	queryString = $("#"+formId).serialize();
    	if(ajx_req1){
    		ajx_req1.abort();
    	}
        fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: action,
    	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
    	 	 data:queryString,
    	 	 beforeSend: function (){
    		     showProgressBar();
    	 	 },complete: function (){
        	 	 if(document.getElementById('lightcontentSelection')){
	    	 		document.getElementById('lightcontentSelection').style.display='none';
	    	 		document.getElementById('fadecontentSelection').style.display='none';
        	 	 }
    	 		if($('#gridtableID_wrapper').length>0){
     	 			if(table){
     	 				if(table.length>0){
     	 					table.fnAdjustColumnSizing(false);
     	 					var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
     	 				}
     	 			}
     	 			if(buildScheduleDetailsDataT){
     	 				if(buildScheduleDetailsDataT.length>0){
     	 					buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
     	 					var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
     	 				}
     	 			}
     	 		}
     	 		if(!Ext.getCmp('west-panel').collapsed){
	 				Ext.getCmp('west-panel').toggleCollapse();
	 			}
          		hideProgressBar();
    		 },success: function(output) {
    		 	 if(output!="" && output!="0"){
    			 	 var el = document.createElement( 'div' );
    	             el.innerHTML = output;
    	             var out1 = $(el).find('#center').html();
    	             var out2 = $(el).find('#footer').html();
    	             var out3 = $(el).find('#getScript').html();
    	   	      	 $('#getScript').html(out3);
    	             document.getElementById('partfooter').style.display='block';
    	   	      	 $('#center').html(out1);
    	   	    	 testScript(); 
    	   	      	 document.getElementById('north').style.display='block';
    	   	      	 document.getElementById('partitle').style.display='block';
    		      }
    			} 
    	  });
    }
</script>

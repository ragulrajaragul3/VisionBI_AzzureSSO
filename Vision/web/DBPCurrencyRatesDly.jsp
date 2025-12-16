<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.DBPCurrencyRatesDlyVb"%>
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
  	ArrayList<DBPCurrencyRatesDlyVb> dbpCurrencyRatesDlyList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	DBPCurrencyRatesDlyVb dbpFinDlyHeadersVb = null;
	ExceptionCode exceptionCode = null;
	ArrayList<AlphaSubTabVb> dbpStatusAC = null;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			dbpStatusAC = (ArrayList) list.get(0);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		dbpCurrencyRatesDlyList = new ArrayList();
		dbpFinDlyHeadersVb = new DBPCurrencyRatesDlyVb();
		dbpCurrencyRatesDlyList.add(dbpFinDlyHeadersVb);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		dbpFinDlyHeadersVb = (DBPCurrencyRatesDlyVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			dbpCurrencyRatesDlyList = (ArrayList)exceptionCode.getResponse(); 
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = dbpCurrencyRatesDlyList.size();
	}
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();		
		System.out.println("strResult"+strResult);
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
		}else{
			strSeverity = "F";
			if(strResult.indexOf("]; ORA-")>0)
				strResult = strResult.substring(0, strResult.indexOf("]; ORA-"));			
		}
		dbpFinDlyHeadersVb = (DBPCurrencyRatesDlyVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		dbpCurrencyRatesDlyList = (ArrayList)exceptionCode.getResponse();
		intRecCount = dbpCurrencyRatesDlyList.size();
	}
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = dbpFinDlyHeadersVb.getTotalRows();
	int index = (dbpFinDlyHeadersVb.getCurrentPage()==0 ? 1: dbpFinDlyHeadersVb.getCurrentPage());
	String displayMessage = (((index-1) * pageSize) +1)   + " to " + ((index * pageSize) > dbpFinDlyHeadersVb.getTotalRows() ? dbpFinDlyHeadersVb.getTotalRows() : (index * pageSize)) + " of " + dbpFinDlyHeadersVb.getTotalRows();
%>
<script>
screenVerificationReqd = '<%=dbpFinDlyHeadersVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
isReadOnlyScreen = true;
var intInitIndex = <%if(dbpCurrencyRatesDlyList.size()<=0){%>0<%}else{%><%=dbpCurrencyRatesDlyList.size() > intDisplaySize ? intDisplaySize : dbpCurrencyRatesDlyList.size()-1 %><%}%>;
window.history.forward(-1);
function disableKeyFields(booleanValue){
	document.frmDBPCurrencyRatesDly.txtCountry.disabled = booleanValue;
	document.frmDBPCurrencyRatesDly.txtLeBook.disabled= booleanValue;
	document.frmDBPCurrencyRatesDly.txtErrorCodes.disabled = booleanValue;

	for( i=0;i <= intInitIndex; i++){
		document.getElementById("lstCurrencyRatesDlyStatus"+i).disabled = booleanValue;
		document.getElementById("txtOriginalValue"+i).disabled = booleanValue;
	}
	if(booleanValue){
		$("#imgCountry").removeAttr('onclick');
		$("#imgCountry").css('cursor','default');
		$("#imgLeBook").removeAttr('onclick');
		$("#imgLeBook").css('cursor','default');
	}
}
function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	document.frmDBPCurrencyRatesDly.txtMainPageTotalRows.value = 0;
	document.frmDBPCurrencyRatesDly.txtMainPageInternalStatus.value = 0;
	fnSubmitFormLocal("queryCurrencyRatesDly.html","frmDBPCurrencyRatesDly");
}
var ajx_req1;
function fnQuery(){
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		document.frmDBPCurrencyRatesDly.lstCurrencyRatesDlyStatus.value = document.getElementById('lstCurrencyRatesDlyStatus0').value;
		document.frmDBPCurrencyRatesDly.txtOriginalValue.value = document.getElementById('txtOriginalValue0').value;
		fnSubmitFormLocal("queryCurrencyRatesDly.html","frmDBPCurrencyRatesDly");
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
	        $('#lightcontent').css('display','block');
	        $('#lightcontent').css('cursor','move');
	        $('#lightcontent').css('z-index','1002');
	        var w=$('#center').parent().width();
		 	 var aw=(w-586)/2;
		 	 $('.white_overlaycontent').css('left',aw);
		 	 $('.white_overlaycontent').css('right',aw);
	}
	var queryString='';
	queryString=queryString+'dbpStatus='+document.getElementById('lstCurrencyRatesDlyStatus0').value;
	queryString=queryString+'&originalValue='+document.getElementById('txtOriginalValue0').value;
	queryString=queryString+'&country='+document.getElementById('txtCountry').value;
	queryString=queryString+'&leBook='+document.getElementById('txtLeBook').value;
	queryString=queryString+'&errorCode='+document.getElementById('txtErrorCodes').value;
	queryString=queryString+'&currency='+document.getElementById('txtCurrency').value;
    queryString=queryString+'&yearMonth='+document.getElementById('txtYearMonth').value;
	document.frmDBPCurrencyRatesDly.lstCurrencyRatesDlyStatus.value = document.getElementById('lstCurrencyRatesDlyStatus0').value;
	document.frmDBPCurrencyRatesDly.txtOriginalValue.value = document.getElementById('txtOriginalValue0').value;	
   if(ajx_req1){
	  	ajx_req1.abort();
  	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupCurrencyRatesDly.html?'+queryString,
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
	fnSubmitFormLocal("clearCurrencyRatesDly.html","frmDBPCurrencyRatesDly");
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
}
function createControls(intVal){
	for(intIndex = 0; intIndex < intVal; intIndex++){
        if(intIndex==0){
        	 addControls(intIndex,'N');
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
}
function fnChangedRecord(intRecordno) {
	document.getElementById("chk"+intRecordno).checked = true;
}
function addControls(intIndex, query){
	errorCode = document.getElementById("txtErrorCodes").value;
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
    td1.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtCurrency"+ intIndex + "' id='txtCurrency"+ intIndex + "' value='' style='width:89%;' readonly='readonly'>";
    td2.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtCurrencyDescription"+ intIndex + "' id='txtCurrencyDescription"+ intIndex + "' value='' style='width:96%; ' readonly='readonly' maxlength=20 onblur='fnEnterAlphaNumber(event, this);' onkeypress='fnEnterAlphaNumber(event, this);'>";
    td3.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtYearMonth"+ intIndex + "' id='txtYearMonth"+ intIndex + "' value='' style='width:90%; text-align:right;' readonly='readonly'>";
    strInnerHtml = "<select class='chosen-select' style='width:98%' name='lstCurrencyRatesDlyStatus"+ intIndex + "'  id='lstCurrencyRatesDlyStatus"+ intIndex + "' size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' /></option>";
    <% for (int intidx = 0; intidx < dbpStatusAC.size(); intidx++){%>
    	<%AlphaSubTabVb alphaSubTabVb = (AlphaSubTabVb) dbpStatusAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=alphaSubTabVb.getAlphaSubTab()%>' ><%=alphaSubTabVb.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    td4.innerHTML= strInnerHtml;
   
    td5.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtOriginalValue"+ intIndex + "' id='txtOriginalValue"+ intIndex + "' value='' style='width:93%; text-transform: uppercase'  maxlength=10 onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);'>";
    
    td6.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtOriginalValueDescription"+ intIndex + "' id='txtOriginalValueDescription"+ intIndex + "' value='' style='width:97%'size=65  readonly='readonly'>";
	if(query == 'Y')
		td7.innerHTML=" <a  onClick='javascript:fnReview("+intIndex+");fnRevDrag();' style='cursor:hand;color:#4D6096;' href='#' name='Details"+intIndex+"'><message:message code='view' /></a>";
	else
		td7.innerHTML=" <a  style='color: gray;'><message:message code='view' /></a>";    
    e1.appendChild(td1);
	e1.appendChild(td2);
	e1.appendChild(td3);
	e1.appendChild(td4);
	e1.appendChild(td5);
	e1.appendChild(td6);
	e1.appendChild(td7);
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
	fnSubmitFormLocal("queryCurrencyRatesDly.html","frmDBPCurrencyRatesDly");
}
function enableFormItems(booleanValue){
	var limit = document.frmDBPCurrencyRatesDly.elements.length;
	for (i=0;i<limit;i++) {
		document.frmDBPCurrencyRatesDly.elements[i].disabled = booleanValue;
	}
}
function fnReview(intIndex){
	var queryString='';
	queryString=queryString+'&yearMonth='+document.getElementById('txtYearMonth'+intIndex).value;
	queryString=queryString+'&country='+document.getElementById('txtCountry').value;
	queryString=queryString+'&leBook='+document.getElementById('txtLeBook').value;
	queryString=queryString+'&currency='+document.getElementById('txtCurrency'+intIndex).value;
	queryString=queryString+'&errorCode='+document.getElementById('txtErrorCodes').value;
	queryString=queryString+'&errorDescription='+document.getElementById('txtErrorDescription').value;
	queryString=queryString+'&dbpStatus='+document.getElementById('lstCurrencyRatesDlyStatus'+intIndex).value;
	queryString=queryString+'&originalValue='+document.getElementById('txtOriginalValue'+intIndex).value;
    document.getElementById('lightcontentSelection').style.display='block';
 	document.getElementById('fadecontentreview').style.display='block';
 	if(document.getElementById('lightcontent')){
        var c=$('#lightcontent').attr('class');
    if(c!='white_overlaycontent ui-draggable expand' && c!='white_overlaycontent ui-draggable expand1' && c!='white_overlaycontent expand' && c!='white_overlaycontent expand1'){
        	$(".slidingDiv").slideToggle();
            $(this).toggleClass("expanded");
            if(screen.height<=768){
            	$('.white_overlaycontent').toggleClass("expand1");
            }else{
            	$('.white_overlaycontent').toggleClass("expand");
            }
    	}
    }
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewCurrencyRatesDly.html?'+queryString,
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
	var dataH=cenH - (tabH + pagH + mvH + disTabH+5); 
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
	    "columns": [
	                { width: "8%" },
	                { width: "25%" },
	                { width: "12%" },
	                { width: "13%" },
	                { width: "12%" },
	                { width: "30%" },
	                { width: "12%" }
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
</script>
<form method="POST" name="frmDBPCurrencyRatesDly" id="frmDBPCurrencyRatesDly">
	<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=dbpFinDlyHeadersVb.getInternalStatus() %>"/>
	<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=dbpFinDlyHeadersVb.getCurrentPage() %>"/>
	<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=dbpFinDlyHeadersVb.getTotalRows() %>"/>
	<input type="hidden" name="updateAll" id="updateAll" value="false"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type= "hidden" name="htxtoffset" value="<%=dbpCurrencyRatesDlyList.size()%>">
	<input type="hidden" name="dbpStatus" id="lstCurrencyRatesDlyStatus" value="<%=dbpFinDlyHeadersVb.getDbpStatus()%>"/>
	<input type="hidden" name="originalvalue" id="txtOriginalValue" value="<%=dbpFinDlyHeadersVb.getOriginalvalue()%>"/>
	<input type="hidden" name="currency" id="txtCurrency" value="<%=dbpFinDlyHeadersVb.getCurrency()%>"/>
	<input type="hidden" name="yearMonth" id="txtYearMonth" value="<%=dbpFinDlyHeadersVb.getYearMonth()%>"/>
	<input type="hidden" name="currencyDescription" id="txtCurrencyDescription" value="<%=dbpFinDlyHeadersVb.getYearMonth()%>"/>
     
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>	
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID">
		<tr>
			<td><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
			<td> 
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="country" style="width: 150px; text-transform: uppercase" 
				maxlength="2" id="txtCountry" value="<%=dbpFinDlyHeadersVb.getCountry()%>" onblur="fnEnterOnlyAlpha(event, this);" 
				onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);">
				<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" id='imgCountry' onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
			</td>
			<td><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
			<td>
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="leBook" style="width: 375px;"
				maxlength="2" id="txtLeBook" value="<%=dbpFinDlyHeadersVb.getLeBook()%>" onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);">
				<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" id='imgLeBook' onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
			</td>
		</tr>
		<tr>
			<td id="tdID"><message:message code="errorCodes" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" name="errorCode" id="txtErrorCodes" value="<%=dbpFinDlyHeadersVb.getErrorCode()%>" maxlength=10 onKeyPress="fnEnterAlphaNumberSpecialChars(event, this,'_');"
				type="text" size="25" autocomplete="off" style="width: 150px; text-transform: uppercase">
			</td>
			<td id="tdID"><message:message code="description" /></td>
			<td id="tdID">
				<input type="text" class=" x-form-text x-form-field" style="width: 375px;" autocomplete="off" readonly="readonly" id="txtErrorDescription" 
				name="errorDescription" value=<%=dbpFinDlyHeadersVb.getErrorDescription()!=null?dbpFinDlyHeadersVb.getErrorDescription():""%>>
			</td>			
		</tr>
	</table>
	   <table class="display" id="gridtableID" style="width: 100%;!important;">
            <thead>
                <tr>
                <th style="width:8%" class="ui-state-default" nowrap><message:message code="currency"/>&nbsp;<span style="color:red;">*</span></th>
				<th style="width:25%" class="ui-state-default" nowrap><message:message code="description"/></th>
				<th style="width:12%" class="ui-state-default" nowrap><message:message code="yearmonth"/>&nbsp;<span style="color:red;">*</span></th>
				<th style="width:13%" class="ui-state-default" nowrap><message:message code="status"/></th>
				<th style="width:12%" class="ui-state-default" nowrap><message:message code="originalValue"/></th>
				<th style="width:30%" class="ui-state-default" nowrap><message:message code="description"/></th>
				<th style="width:12%" class="ui-state-default" nowrap><message:message code="details"/></th>
                </tr>
            </thead>
			<tbody></tbody>
		</table>
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && dbpCurrencyRatesDlyList.size() > 0 ){%>
	document.frmDBPCurrencyRatesDly.htxtoffset.value = <%=dbpCurrencyRatesDlyList.size()%>
	<%int intidx = 0;
	for(DBPCurrencyRatesDlyVb dbpCurrencyRatesDlyTempVb : dbpCurrencyRatesDlyList){%>
		addControls(<%=intidx%>, 'Y');
         document.getElementById("txtCurrency"+<%=intidx%>).value="<%=dbpCurrencyRatesDlyTempVb.getCurrency()%>";
         document.getElementById("txtCurrencyDescription"+<%=intidx%>).value="<%=dbpCurrencyRatesDlyTempVb.getCurrencyDescription()%>";
          document.getElementById("txtYearMonth"+<%=intidx%>).value="<%=dbpCurrencyRatesDlyTempVb.getYearMonth()%>";
         document.getElementById("lstCurrencyRatesDlyStatus"+<%=intidx%>).value="<%=dbpCurrencyRatesDlyTempVb.getDbpStatus()%>";
         document.getElementById("txtOriginalValue"+<%=intidx%>).value="<%=dbpCurrencyRatesDlyTempVb.getOriginalvalue()%>";
         document.getElementById("txtOriginalValueDescription"+<%=intidx%>).value="<%=dbpCurrencyRatesDlyTempVb.getOriginalvalueDescription()%>";
	<%intidx++;
	}
	if(intRecCount < 20){
		for(intRecCount=intRecCount+1;intRecCount<20;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
}else {%>
	createControls(20);
<%}%>
document.getElementById('idPreviousActionType').value = actionType;
</script>
<div width="100%" id="divMakerVerifier">
<%if (intRecCount >= 1){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;font-size:12px;" border="0" width="100%" cellspacing=0 >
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
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			actionType = '<%=dbpFinDlyHeadersVb.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			document.frmDBPCurrencyRatesDly.txtMainPageTotalRows.value = 0;
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}}
if(dbpFinDlyHeadersVb.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)){ %>
<script language="JavaScript">
	disableKeyFields(true);
</script>
<%}%>
</form>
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
		<span class="wowwindow-title"><message:message code="dbpCurrencyRatesDly" />&nbsp;&nbsp; <message:message code="query" /></span>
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
		<span class="wowwindow-title"><message:message code="dbpCurrencyRatesDlyDetails" /></span>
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
    }
    function fnSubmitFormLocal(action, formId){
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

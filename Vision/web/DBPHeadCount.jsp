<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.DBPHeadCountVb"%>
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
  	ArrayList<DBPHeadCountVb> dbpAccountsList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	DBPHeadCountVb dbpHeadCountVb = null;
	ExceptionCode exceptionCode = null;
	ArrayList<AlphaSubTabVb> dbpStatusAC = null;
	ArrayList<AlphaSubTabVb> dataSourceAC = null;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			dbpStatusAC = (ArrayList) list.get(0);
			dataSourceAC = (ArrayList) list.get(1);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		dbpAccountsList = new ArrayList();
		dbpHeadCountVb = new DBPHeadCountVb();
		dbpAccountsList.add(dbpHeadCountVb);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		dbpHeadCountVb = (DBPHeadCountVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			dbpAccountsList = (ArrayList)exceptionCode.getResponse(); 
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = dbpAccountsList.size();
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
		dbpHeadCountVb = (DBPHeadCountVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		dbpAccountsList = (ArrayList)exceptionCode.getResponse();
		intRecCount = dbpAccountsList.size();
	}
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = dbpHeadCountVb.getTotalRows();
	int index = (dbpHeadCountVb.getCurrentPage()==0 ? 1: dbpHeadCountVb.getCurrentPage());
	String displayMessage = (((index-1) * pageSize) +1)   + " to " + ((index * pageSize) > dbpHeadCountVb.getTotalRows() ? dbpHeadCountVb.getTotalRows() : (index * pageSize)) + " of " + dbpHeadCountVb.getTotalRows();
%>
<script>
screenVerificationReqd = '<%=dbpHeadCountVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
isReadOnlyScreen = true;
var intInitIndex = <%if(dbpAccountsList.size()<=0){%>0<%}else{%><%=dbpAccountsList.size() > intDisplaySize ? intDisplaySize : dbpAccountsList.size()-1 %><%}%>;
window.history.forward(-1);
function disableKeyFields(booleanValue){
	document.frmDBPHeadCount.txtCountry.disabled = booleanValue;
	document.frmDBPHeadCount.txtLeBook.disabled = booleanValue;
	document.frmDBPHeadCount.txtErrorCodes.disabled = booleanValue;

	for( i=0;i <= intInitIndex; i++){
		document.getElementById("lstHeadCountStatus"+i).disabled = booleanValue;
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
	document.frmDBPHeadCount.txtMainPageTotalRows.value = 0;
	document.frmDBPHeadCount.txtMainPageInternalStatus.value = 0;
	fnSubmitFormLocal("queryDBPHeadCount.html","frmDBPHeadCount");
	
}
var ajx_req1;
function fnQuery(){
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		document.frmDBPHeadCount.lstHeadCountStatus.value = document.getElementById('lstHeadCountStatus0').value;
		document.frmDBPHeadCount.txtOriginalValue.value = document.getElementById('txtOriginalValue0').value;
		fnSubmitFormLocal("queryDBPHeadCount.html","frmDBPHeadCount");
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
	queryString=queryString+'dbpStatus='+document.getElementById('lstHeadCountStatus0').value;
	queryString=queryString+'&originalValue='+document.getElementById('txtOriginalValue0').value;
	document.frmDBPHeadCount.lstHeadCountStatus.value = document.getElementById('lstHeadCountStatus0').value;
	document.frmDBPHeadCount.txtOriginalValue.value = document.getElementById('txtOriginalValue0').value;
   if(ajx_req1){
	  	ajx_req1.abort();
  	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupDBPHeadCount.html?'+queryString,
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
	fnSubmitFormLocal("clearDBPHeadCount.html","frmDBPHeadCount");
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
  			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
          }
    }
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

    td1.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtSequenceHc"+ intIndex + "' id='txtSequenceHc"+ intIndex + "' value='' style='width:95%; text-align:right' readonly='readonly'>";

    strInnerHtml = "<select class='chosen-select' style='width:95%' name='lstDataSource"+ intIndex + "'  id='lstDataSource"+ intIndex + "' disabled='true' size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' /></option>";
    <% for (int intidx = 0; intidx < dataSourceAC.size(); intidx++){%>
    	<%AlphaSubTabVb alphaSubTabVb = (AlphaSubTabVb) dataSourceAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=alphaSubTabVb.getAlphaSubTab()%>' ><%=alphaSubTabVb.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    td2.innerHTML= strInnerHtml;

    td3.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtYear"+ intIndex + "' id='txtYear"+ intIndex + "' value='' style='width:95%; text-align:right' readonly='readonly'>";

    strInnerHtml = "<select class='chosen-select' style='width:98%' name='lstHeadCountStatus"+ intIndex + "'  id='lstHeadCountStatus"+ intIndex + "' size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' /></option>";
    <% for (int intidx = 0; intidx < dbpStatusAC.size(); intidx++){%>
    	<%AlphaSubTabVb alphaSubTabVb = (AlphaSubTabVb) dbpStatusAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=alphaSubTabVb.getAlphaSubTab()%>' ><%=alphaSubTabVb.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    td4.innerHTML= strInnerHtml;
    
    td5.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtOriginalValue"+ intIndex + "' id='txtOriginalValue"+ intIndex + "' value='' style='width:95%; text-transform: uppercase' size=100 maxlength=10 onblur='fnEnterAlphaNumber(event, this);' onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);'>";
    
    td6.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtOriginalDescription"+ intIndex + "' id='txtOriginalDescription"+ intIndex + "' value='' style='width:400px' readonly='readonly'>";
	if(query == 'Y')
		td7.innerHTML=" <a  onClick='javascript:fnReviewView("+intIndex+")' style='cursor:hand;color:#4D6096;' href='#' name='Details"+intIndex+"'><message:message code='view' /></a>";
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
	fnSubmitFormLocal("queryDBPHeadCount.html","frmDBPHeadCount");
}
function fnReviewView(intIndex){
	var queryString='';
	queryString=queryString+'country='+document.getElementById('txtCountry').value;
	queryString=queryString+'&leBook='+document.getElementById('txtLeBook').value;
	queryString=queryString+'&errorCode='+document.getElementById('txtErrorCodes').value;
	queryString=queryString+'&sequenceHc='+document.getElementById('txtSequenceHc'+intIndex).value;
	queryString=queryString+'&dataSource='+document.getElementById('lstDataSource'+intIndex).value;
	queryString=queryString+'&year='+document.getElementById('txtYear'+intIndex).value;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewDBPHeadCount.html?'+queryString,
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
                  { width: "10%" },
                  { width: "15%" },
                  { width: "10%" },
                  { width: "15%" },
                  { width: "15%" },
                  { width: "35%" },
                  { width: "7%" },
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
<form method="POST" name="frmDBPHeadCount" id="frmDBPHeadCount">
	<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=dbpHeadCountVb.getInternalStatus() %>"/>
	<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=dbpHeadCountVb.getCurrentPage() %>"/>
	<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=dbpHeadCountVb.getTotalRows() %>"/>
	<input type="hidden" name="updateAll" id="updateAll" value="false"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type="hidden" name="lstHeadCountStatus" id="lstHeadCountStatus" value="<%=dbpHeadCountVb.getDbpStatus()%>"/>
	<input type="hidden" name="txtOriginalValue" id="txtOriginalValue" value="<%=dbpHeadCountVb.getOriginalValue()%>"/>
	<input type= "hidden" name="htxtoffset" value="<%=dbpAccountsList.size()%>">
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>	
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID">
		<tr>
			<td><message:message code="country" />&nbsp;<font color="#FF0000">*</font></td>
			<td> 
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="country" style="width: 375px; text-transform: uppercase" 
				maxlength="2" id="txtCountry" value="<%=dbpHeadCountVb.getCountry()%>" onblur="fnEnterOnlyAlpha(event, this);" 
				onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);">
				<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" id='imgCountry' onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
			</td>
			<td><message:message code="leBook" />&nbsp;<font color="#FF0000">*</font></td>
			<td>
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="leBook" style="width: 375px;"
				maxlength="2" id="txtLeBook" value="<%=dbpHeadCountVb.getLeBook()%>" onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);">
				<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" id='imgLeBook' onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
			</td>
		</tr>
		<tr>
			<td id="tdID"><message:message code="errorCodes" />&nbsp;<font color="#FF0000">*</font></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" name="errorCode" id="txtErrorCodes" value="<%=dbpHeadCountVb.getErrorCode()%>" maxlength=10 onKeyPress="fnEnterAlphaNumberSpecialChars(event, this,'_');"
				type="text" size="25" autocomplete="off" style="width: 375px; text-transform: uppercase">
			</td>
			<td id="tdID"><message:message code="description" /></td>
			<td id="tdID">
				<input type="text" style="width: 375px;" autocomplete="off" readonly="readonly" value="<%=dbpHeadCountVb.getErrorDescription()%>" id="txtErrorDescription" 
				name="errorDescription" class=" x-form-text x-form-field">
			</td>			
		</tr>
	</table>
	   <table class="display" id="gridtableID">
            <thead>
                <tr>
				<th style="width: 10%" class="ui-state-default" nowrap><message:message code="sequence"/>&nbsp;<font color="#FF0000">*</font></th>
				<th style="width: 15%" class="ui-state-default" nowrap><message:message code="dataSource"/>&nbsp;<font color="#FF0000">*</font></th>
				<th style="width: 10%" class="ui-state-default" nowrap><message:message code="year"/>&nbsp;<font color="#FF0000">*</font></th>
				<th style="width: 15%" class="ui-state-default" nowrap><message:message code="status"/></th>
				<th style="width: 15%" class="ui-state-default" nowrap><message:message code="originalValue"/></th>
				<th style="width: 35%" class="ui-state-default" nowrap><message:message code="description"/></th>
				<th style="width: 7%" class="ui-state-default" nowrap><message:message code="details"/></th>
                </tr>
            </thead>
			<tbody></tbody>
		</table>
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && dbpAccountsList.size() > 0 ){%>
	document.frmDBPHeadCount.htxtoffset.value = <%=dbpAccountsList.size()%>
	<%int intidx = 0;
	for(DBPHeadCountVb dbpAccountsTempVb : dbpAccountsList){%>
		addControls(<%=intidx%>, 'Y');
         document.getElementById("txtSequenceHc"+<%=intidx%>).value="<%=dbpAccountsTempVb.getSequenceHc()%>";
         document.getElementById("lstDataSource"+<%=intidx%>).value="<%=dbpAccountsTempVb.getDataSource()%>";
         document.getElementById("txtYear"+<%=intidx%>).value="<%=dbpAccountsTempVb.getYear()%>";
         document.getElementById("lstHeadCountStatus"+<%=intidx%>).value="<%=dbpAccountsTempVb.getDbpStatus()%>";
         document.getElementById("txtOriginalValue"+<%=intidx%>).value="<%=dbpAccountsTempVb.getOriginalValue()%>";
         document.getElementById("txtOriginalDescription"+<%=intidx%>).value="<%=dbpAccountsTempVb.getOriginalValueDescription()%>";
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
<%if (dbpHeadCountVb.getTotalRows() >= 1){%>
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
			actionType = '<%=dbpHeadCountVb.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			document.frmDBPHeadCount.txtMainPageTotalRows.value = 0;
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}}
if(dbpHeadCountVb.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)){ %>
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
		<span class="wowwindow-title"><message:message code="dbpHeadCount" />&nbsp;&nbsp; <message:message code="query" /></span>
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
		<span class="wowwindow-title"><message:message code="dbpHeadCountDetails" /></span>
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

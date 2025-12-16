<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.TemplateNameVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@include file="MagnifierFunction.jsp"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="StringUtils.jsp"%>
<script src="js/jquery-ui.js"></script>
<%
/* JSP Variables Initialisation*/ 
  	String strResult       = "";
  	/* ArrayList arrListMain  = null; */
  	String actionType         = "Clear";
  	long intMaker           = 0;
  	int intApproveEnabling = 0;
  	int intRecCount        = 0;
  	int Ctr                = 0;
  	String strSeverity = "";
  	int pageSize = 20;
  	int queryResultSize = 0;
  	String strArrFlag[]    = null;
	String strLastMove     = "NEXT";
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	TemplateNameVb vObjMain = null;
	TemplateNameVb vObjMain1 = null;
	ExceptionCode exceptionCode = null;
	ExceptionCode exceptionCode1 = null;
	ArrayList<TemplateNameVb> arrListMain     = new ArrayList();
	ArrayList<NumSubTabVb> arrListStatus = null;
	ArrayList<TemplateNameVb> currVersionListArray = null;
		ArrayList<TemplateNameVb> dataListArray = null;
	
	if(request.getAttribute("queryTemplateScreenPopupList") != null){
		List queryList = (ArrayList)request.getAttribute("queryTemplateScreenPopupList");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		currVersionListArray = (ArrayList)queryList.get(2);
		vObjMain = (TemplateNameVb)exceptionCode.getOtherInfo();
		arrListMain = (ArrayList)exceptionCode.getResponse();
		if(arrListMain!=null){
		queryResultSize = arrListMain.size(); 
		}
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		if(arrListMain!=null)
			intRecCount = arrListMain.size();
	}
	if(request.getAttribute("templateScreenPopupVersionList") != null){
		List queryList = (ArrayList)request.getAttribute("templateScreenPopupVersionList");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		currVersionListArray = (ArrayList)queryList.get(2);
		vObjMain = (TemplateNameVb)exceptionCode.getOtherInfo();
		arrListMain = (ArrayList)exceptionCode.getResponse();
		if(arrListMain!=null){
		queryResultSize = arrListMain.size(); 
		}
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		if(arrListMain!=null)
			intRecCount = arrListMain.size();
	}
	HttpSession httpses = request.getSession();
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			arrListStatus = (ArrayList) list.get(0);
		}		
	}
	if(request.getAttribute("ExceptionCode") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		actionType = (String)exceptionCode.getActionType();
		vObjMain = (TemplateNameVb)exceptionCode.getOtherInfo();
		arrListMain = (ArrayList)exceptionCode.getResponse();
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();		
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
		}else{
			strSeverity = "F";
		}
		intRecCount = arrListMain.size();
	}
	if(request.getAttribute("VersionArrayList") != null){
		List queryList = (ArrayList)request.getAttribute("VersionArrayList");
		currVersionListArray = (ArrayList)queryList.get(0);
	}
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	long totalRows = vObjMain.getTotalRows();
	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
	ResourceBundle rsb = CommonUtils.getResourceManger();
 	/* String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ vObjMain.getTotalRows(); */
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ queryResultSize +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ queryResultSize;
%>
<%if(intRecCount >0){ %>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
window.onerror = function(){
	   //return true;
}  // IGNORE ALL ERROR JAVASCRIPT!
var actionType = '<%=actionType%>';
var intInitIndex = <%if(arrListMain.size()<=0){%>0<%}else{%><%=arrListMain.size() > intDisplaySize ? intDisplaySize : arrListMain.size()-1 %><%}%>;
function disableKeyFieldsPop(booleanValue){
	$("#gridtableIDTempDesign_wrapper table tbody tr").each(function(i){
		if($('#htxtnewflag'+i).val()!="true"){ 
			$(this).find("td #columnName"+i).attr("disabled", booleanValue);
			$(this).find("td #lstTemplateDesignStatus"+i).attr('disabled', booleanValue).trigger("liszt:updated");
		}
	});
}
function fnUncheckRecord(){
	$("#gridtableIDTempDesign_wrapper table tbody tr").each(function(i){
			$(this).find("td #chk"+i).attr("checked",false);
	});
}
function fnReloadTemplateDesignScreen(){
	fnUncheckRecord();
	fnTemplateName('txtTemplateName','','');
}
var table,array;
$(document).ready(function(){
	setTimeout(function(){
		disableKeyFieldsPop(true);
	},100); 
  	var screenHeight = screen.height;
	var DataScrollHgt = (55/100)*screenHeight; 
		     table=$('.display').dataTable( {
				"scrollY":""+DataScrollHgt+"px",
				"scrollCollapse": false,
				"paging": false,
				"searching": false,
				"info": false,
				"ordering": false,
				"destroy": false,
				"bAutoWidth": false,
				"sScrollX": "140%",
				"sScrollXInner": "140%" ,
		     	"columns": [
		                  { width: "2%" },
		                  { width: "40%" },
		                  { width: "50%" },
		                  { width: "2%" },
		                  { width: "3%" },
		                  { width: "3%" },
		                  { width: "3%" },
		                  { width: "3%" },
		                  { width: "3%" },
		                  { width: "3%" },
		                  { width: "5%" },
		                  { width: "5%" },
		                  { width: "5%" },
		                  { width: "5%" },
		                  { width: "5%" },
		                  { width: "10%" }
		              ] 
		 	  }); 
			table.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table.fnAdjustColumnSizing(false);},100);
    $(window).resize( function () {
		table.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
	}); 
});//End Ready Function

$( "#lightcontentSelection" ).draggable({
    containment: "body",
    cursor: "move",
    handle:".wowwindow-controlbar"
});
$( "#lightcontentreviewMapping" ).draggable({
    containment: "body",
    cursor: "move",
    handle:".wowwindow-controlbar"
});
function lightcloseTemplateNameScreenPop(){
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
	/* $( "#lightcontentSelection > #frm_winpopup_TempDesign > .slidingDiv" ).html(''); */
	$('body > #commonOverlay').remove();
}
function navPageTempPopUp(d){
	var index = parseInt(document.getElementById("txtInternalStatus1").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProviderTemp(index);	
}
function refreshDataProviderTemp(start){
	document.getElementById("txtCurrentPage1").value = start;
	document.getElementById("txtInternalStatus1").value = start;
	document.getElementById('lightcontentSelection').style.display='block';
	document.getElementById('fadecontentSelection').style.display='block';
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
   	var queryString = '';
   	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
   	queryString=queryString+'&totalRows='+document.getElementById("txtTotalRows1").value+'&internalStatus='+document.getElementById("txtInternalStatus1").value+'&currentPage='+document.getElementById("txtCurrentPage1").value
   	queryString=queryString+'&templateName='+document.getElementById("txtTemplateName").value;	
   	queryString=queryString+'&csrfPreventionSalt='+saltToken
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'templateNameScreenPop.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
         		 showProgressBar();
      	      },complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontentSelection').style.display='block';
					document.getElementById('fadecontentSelection').style.display='block';		
     	  	  },success: function(output) {
			 	 if(output!=""){
				 	$('#lightcontentSelection').html(output);
			      }else{
			 		$('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			      }
	 		  },error: function (jqXHR, exception) {
	 		        var msg = '';
	 		        if (jqXHR.status === 0) {
	 		            msg = 'Not connect.\n Verify Network.';
	 		        } else if (jqXHR.status == 404) {
	 		            msg = 'Requested page not found. [404]';
	 		        } else if (jqXHR.status == 500) {
	 		            msg = 'Internal Server Error [500].';
	 		        } else if (exception === 'parsererror') {
	 		            msg = 'Requested JSON parse failed.';
	 		        } else if (exception === 'timeout') {
	 		            msg = 'Time out error.';
	 		        } else if (exception === 'abort') {
	 		            msg = 'Ajax request aborted.';
	 		        } else {
	 		            msg = 'Uncaught Error.\n' + jqXHR.responseText;
	 		        }
	 		        console.log("Javascript error : "+error);
	 		   }
		  });
}
function fnRevMappingDrag(){
	var w=$('#center').parent().width();
	var aw=(w-440)/2;
	$('.white_overlaycontentreviewMapping').css('left',aw);
	$('.white_overlaycontentreviewMapping').css('right',aw);
	$('.white_overlaycontentreviewMapping').css('top','');
	$('.white_overlaycontentreviewMapping').removeClass("top");
}	
function lightclosereviewMapping(){
	document.getElementById('lightcontentreviewMapping').style.display='none';
	document.getElementById('fadecontentreviewMapping').style.display='none';
	$('#lightcontentSelection > #commonOverlay').remove();
}
function fnCheckGuideLines(idx){ /** Get Guideline from TAMPLATE_DESIGN table **/ 
	showProgressBar();
	try{
		var temp;
		var t1,t2,t3,t4,t5,t6,t7;
		var guideLines = document.getElementById("txtGuideLines"+idx).value; 
		var popupScrennHeight  = (screen.height/100)*60;
		var sTop  = (screen.height/100)*5;
		var sLeft = (screen.width/100)*15;
		var sWidth = (screen.width/100)*65;
		var refTbl="", refClmn="", refClmnDesc="", refFilter="";
		var ColumnName = $('#columnName'+idx).val();
		$('#lightcontentreviewMapping > div > span > span').html(ColumnName);
		$('#txtRefTable').attr('data-GlnTxtid',"txtGuideLines"+idx);
		if(stringHasValue(guideLines)){
			t1 = guideLines.split("{REF_TABLE:#CONSTANT$@!");
			if(t1 !== undefined && t1 != ""){
			 t2 = t1[1].split("}");
			 	refTbl = t2[0].replace('#','');
				$('#txtRefTable').val(refTbl);
			 }
			 t3 = guideLines.split("{REF_COLUMN:#CONSTANT$@!");
			 if(t3 !== undefined && t3 != ""){
			 t4 = t3[1].split("}"); 
			 	refClmn = t4[0].replace('#','');
				$('#txtRefColumn').val(refClmn);
			 }
			 t5 = guideLines.split("{REF_COLUMNDESC:#CONSTANT$@!");
			 if(t5 !== undefined && t5 != ""){
			 	t6 = t5[1].split("}");
			 	refClmnDesc = t6[0].replace('#','');
			 	$('#txtRefColumnDesc').val(refClmnDesc);
			 }
			 t7 = guideLines.split("{REF_FILTER:#CONSTANT$@!");
			 if(t7 !== undefined && t7 != ""){
				t7[1]=t7[1].replace("}",""); 
				refFilter = t7[1].replace('#','');
				$('#txtRefFilter').val(refFilter);
			 }
				document.getElementById("guidelines" +idx).checked = true; 
				$('#lightcontentSelection').append("<div id='commonOverlay'></div");
				if(document.getElementById('lightcontentreviewMapping')){
					document.getElementById('lightcontentreviewMapping').style.display='block';
					document.getElementById('fadecontentreviewMapping').style.display='block';	
					$('#lightcontentreviewMapping').css('top',-sTop+'px');
					$('#lightcontentreviewMapping').css('left',sLeft+'px');
					$('#lightcontentreviewMapping').css('width',sWidth+'px');
					$('#lightcontentreviewMapping > .slidingDivreviewMapping').css('min-height',popupScrennHeight+'px');
				}
			}else{
				document.getElementById('txtRefTable').value = "" ;
				document.getElementById("guidelines" +idx).checked = true; 
				$('#lightcontentSelection').append("<div id='commonOverlay'></div");
				if(document.getElementById('lightcontentreviewMapping')){
					document.getElementById('lightcontentreviewMapping').style.display='block';
					document.getElementById('fadecontentreviewMapping').style.display='block';
					$('#lightcontentreviewMapping').css('top',-sTop+'px');
					$('#lightcontentreviewMapping').css('left',sLeft+'px');
					$('#lightcontentreviewMapping').css('width',sWidth+'px');
					$('#lightcontentreviewMapping > .slidingDivreviewMapping').css('min-height',popupScrennHeight+'px');
				}
			}	
			if(document.getElementById('txtRefTable').value != "" && document.getElementById('txtRefTable').value != undefined){
				  fnGetRefColumnName('txtRefTable','REF_COLUMN','');
				  fnRevDrag();
			}else{
				$('#txtRefTable').val('TEMPLATE_DESIGN'); // IF Table Name is Null set Default table name "TEMPLATE_DESIGN"
				$('#txtRefColumn').val(''); 
				$('#txtRefColumnDesc').val(''); 
				$('#txtRefFilter').val('');
				$('#htxtDefaultTableNameForGuidelines').val('Y');
				fnGetRefColumnName('txtRefTable','REF_COLUMN','');
				fnRevDrag();
			}
			setTimeout(function(){hideProgressBar()},500);
	}catch(error){
		console.log("Error [fnCheckGuideLines] :"+error);
		hideProgressBar();
	}
} // End fnCheckGuideLines
function fnCallTamplateNameGuideline(){
	fnGetRefColumnName('txtRefTable','REF_COLUMN','');
	fnRevDrag();
}
function fnExtraRecAdder(Obj){
	document.getElementById('txtNewRecord').value ="Y";
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.getElementById('htxtoffset').value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
			check = 0;
			if(!fnDoValidatePop(intidx,'AddRow')){return false;};
	}
	intidx = intidx + 1;
	addControls(intidx-1,false,true);
	document.getElementById('htxtoffset').value = intidx;
	document.getElementById('txtNewRecord').value ="";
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
		table.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { table.fnAdjustColumnSizing(false);},200);
  }
function addControls(intIndex,enableErrorDesc,enableAdd){
    var strInnerHtml = "";
	var tableObj = document.getElementById("gridtableIDTempDesign");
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
    
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';

    td1.align='center';
    td2.align='left';
    td3.align='left';
    td4.align='right';
    td5.align='left';
    td6.align='left';
    td7.align='right';
    td8.align='right';
    td9.align='right';
    td10.align='center';
    td11.align='right';
    td12.align='left';
    td13.align='left';
    td14.align='center';
    td15.align='center';
    td16.align='center';
	if(document.getElementById('txtNewRecord').value !="" && document.getElementById('txtNewRecord').value =="Y"){
		td1.innerHTML=" <input type='checkbox' class='checkbox' data-isNewRec='Yes' name='chk" + intIndex + "' id='chk" + intIndex + "' >";	
	}else{
		td1.innerHTML=" <input type='checkbox' class='checkbox' name='chk" + intIndex + "' id='chk" + intIndex + "' >";
	}
    td2.innerHTML=" <input type='text' class='x-form-text x-form-field' style='white-space:nowrap;text-transform: uppercase; width:97%' name='columnName"+intIndex+"' id='columnName"+intIndex+"' onBlur='fnChangedRecord("+ intIndex +"); javascript:{this.value = this.value.toUpperCase(); }' return blockNonNumbers(this, event, true, true); onCopy='return false' onDrag='return false' onDrop='return false' onPaste='return false' autocomplete=off />";
    td3.innerHTML=" <input type='text' class='x-form-text x-form-field'  style='white-space:nowrap; width:97%;' name='columnDescription"+intIndex+"' id='columnDescription"+intIndex+"'  onBlur='fnChangedRecord("+ intIndex +"); fnAutoColumID(this);'  onCopy='return false' maxlength='2000' onDrag='return false' onDrop='return false' onPaste='return false' autocomplete=off />";
    td4.innerHTML=" <input type='text' class='x-form-text x-form-field'  style='white-space:nowrap;text-align: right;' readonly name='columnId"+intIndex+"' id='columnId"+intIndex+"' onBlur='fnChangedRecord("+ intIndex +");' onCopy='return false' onDrag='return false' onDrop='return false' onPaste='return false' autocomplete=off />";
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='dataType"+ intIndex + "' id='dataType"+ intIndex + "' onChange='fnChangedRecord("+ intIndex +");fnAutoCharUsed(this);' size=1>";
    strInnerHtml = strInnerHtml + "<option value='-1'><message:message code='select' /></option> ";
    strInnerHtml = strInnerHtml + " <option value='BLOB'>BLOB</option>";
    strInnerHtml = strInnerHtml + " <option value='CHAR'>CHAR</option>";
    strInnerHtml = strInnerHtml + " <option value='DATE'>DATE</option>";
    strInnerHtml = strInnerHtml + " <option value='LONG'>LONG</option>";
    strInnerHtml = strInnerHtml + " <option value='NCHAR'>NCHAR</option>";
    strInnerHtml = strInnerHtml + " <option value='NUMBER'>NUMBER</option>";
    strInnerHtml = strInnerHtml + " <option value='VARCHAR2'>VARCHAR2</option>";
    strInnerHtml = strInnerHtml + " <option value='NVARCHAR2'>NVARCHAR2</option>";
    strInnerHtml = strInnerHtml + " </select>";
    td5.innerHTML= strInnerHtml;
    td6.innerHTML=" <input type='text' class='x-form-text x-form-field'  style='white-space:nowrap; text-transform: uppercase;' readonly name='charUsed"+intIndex+"' id='charUsed"+intIndex+"'  onBlur='fnChangedRecord("+ intIndex +");' onCopy='return false' onDrag='return false' onDrop='return false' onPaste='return false' autocomplete=off />";
    td7.innerHTML=" <input type='text' class='x-form-text x-form-field'  style='white-space:nowrap;text-align: right;' name='dataLength"+intIndex+"' id='dataLength"+intIndex+"' onBlur='fnChangedRecord("+ intIndex +");' onkeypress='return isNumberKey(event)' maxlength='5' onCopy='return false' onDrag='return false' onDrop='return false' onPaste='return false' autocomplete=off />";
    td8.innerHTML=" <input type='text' class='x-form-text x-form-field'  style='white-space:nowrap; text-align: right;' readonly name='dataScaling"+intIndex+"' id='dataScaling"+intIndex+"' onBlur='fnChangedRecord("+ intIndex +");' onkeypress='return isNumberKey(event)' maxlength='2' onCopy='return false' onDrag='return false' onDrop='return false' onPaste='return false' autocomplete=off />";
    /* td9.innerHTML=" <input type='text' style='white-space:nowrap;' name='dataIndex"+intIndex+"' id='dataIndex"+intIndex+"' onBlur='fnChangedRecord("+ intIndex +"); fndataIndexValidation(this);' onkeypress='return isNumberKey(event)' maxlength='1' onCopy='return false' onDrag='return false' onDrop='return false' onPaste='return false' autocomplete=off />"; */
    td9.innerHTML=" <input type='text' class='x-form-text x-form-field'  style='white-space:nowrap;' name='dataIndex"+intIndex+"' id='dataIndex"+intIndex+"' onBlur='fnChangedRecord("+ intIndex +");' onkeypress='return isNumberKey(event)' maxlength='1' onCopy='return false' onDrag='return false' onDrop='return false' onPaste='return false' autocomplete=off />";
    td10.innerHTML=" <input type='checkbox' class='checkbox' name='guidelines"+intIndex+"' id='guidelines"+intIndex+"' onClick=\"fnCheckGuideLines('"+intIndex+"');fnChangedRecord("+intIndex+");\" />";
    strInnerHtml=" <select class='chosen-select' style='width:100%' name='mandatoryFlag"+intIndex+"' id='mandatoryFlag"+intIndex+"' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml=strInnerHtml + " 	<option value='-1'><message:message code='select' /></option> ";
    strInnerHtml=strInnerHtml + " 	<option value='1' >Mandatory</option>  ";
    strInnerHtml=strInnerHtml + " 	<option value='2' >Optional</option> ";
    strInnerHtml=strInnerHtml + " </select> ";
    strInnerHtml = strInnerHtml + '<input type="hidden" name="txtGuideLines' + intIndex + '" id="txtGuideLines' + intIndex + '" value="">'; 
    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtnewflag' + intIndex + '" id="htxtnewflag' + intIndex + '" value="true">';
    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtErroDesc' + intIndex + '" id="htxtErroDesc' + intIndex + '" value="true">';
    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtInternalStaus' + intIndex + '" id="htxtInternalStaus' + intIndex + '" value="">';
    td11.innerHTML = strInnerHtml;
    td12.innerHTML=" <input type='text' class='x-form-text x-form-field'  style='white-space:nowrap;' name='defaultValues"+intIndex+"' id='defaultValues"+intIndex+"' onBlur='fnChangedRecord("+ intIndex +");' onCopy='return false' onDrag='return false' onDrop='return false' onPaste='return false' autocomplete=off />";
    td13.innerHTML=" <input type='text' class='x-form-text x-form-field'  style='white-space:nowrap;' maxlength='40' name='dataSample"+intIndex+"' id='dataSample"+intIndex+"' onBlur='fnChangedRecord("+ intIndex +");' onCopy='return false' onDrag='return false' onDrop='return false' onPaste='return false' autocomplete=off />";
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstTemplateDesignStatus"+ intIndex + "'  id='lstTemplateDesignStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    <% for (int intidx = 0; intidx < arrListStatus.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListStatus.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    td14.innerHTML= strInnerHtml;
    td15.innerHTML=" <input type='text' class='clsDatepick x-form-text x-form-field'  style='white-space:nowrap;' maxlength='10' name='effectiveDate"+intIndex+"' id='effectiveDate"+intIndex+"' onBlur='fnChangedRecord("+ intIndex +");' onCopy='return false' onDrag='return false' onDrop='return false' onPaste='return false' autocomplete=off />";
	if(enableErrorDesc == true || enableErrorDesc =="true"){
		td16.innerHTML=" <a onClick='javascript:fnViewErrorLog("+intIndex+");fnRevDrag();' style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='view' /></a>"; 
	}else{
    	td16.innerHTML= " <a style='color: gray;'><message:message code='view' /></a>";
    }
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
	if(intIndex==0){
		tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}else{
		if($('#gridtableIDTempDesign > tbody > tr#'+intIndex+'').length > 0){
			$('#gridtableIDTempDesign > tbody > tr#'+intIndex+'').html(td1);
			$('#gridtableIDTempDesign > tbody > tr#'+intIndex+'').append(td2);
			$('#gridtableIDTempDesign > tbody > tr#'+intIndex+'').append(td3);
			$('#gridtableIDTempDesign > tbody > tr#'+intIndex+'').append(td4);
			$('#gridtableIDTempDesign > tbody > tr#'+intIndex+'').append(td5);
			$('#gridtableIDTempDesign > tbody > tr#'+intIndex+'').append(td6);
			$('#gridtableIDTempDesign > tbody > tr#'+intIndex+'').append(td7);
			$('#gridtableIDTempDesign > tbody > tr#'+intIndex+'').append(td8);
			$('#gridtableIDTempDesign > tbody > tr#'+intIndex+'').append(td9);
			$('#gridtableIDTempDesign > tbody > tr#'+intIndex+'').append(td10);
			$('#gridtableIDTempDesign > tbody > tr#'+intIndex+'').append(td11);
			$('#gridtableIDTempDesign > tbody > tr#'+intIndex+'').append(td12);
			$('#gridtableIDTempDesign > tbody > tr#'+intIndex+'').append(td13);
			$('#gridtableIDTempDesign > tbody > tr#'+intIndex+'').append(td14);
			$('#gridtableIDTempDesign > tbody > tr#'+intIndex+'').append(td15);
			$('#gridtableIDTempDesign > tbody > tr#'+intIndex+'').append(td16);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
 	}
	$('#lstTemplateDesignStatus'+ intIndex).attr('disabled', true).trigger("liszt:updated"); 
	$('.clsDatepick').datepick(); 
}
function fnViewErrorLog(intIndex){
	document.getElementById('lightcontentErrorLog').style.display='block';
	document.getElementById('fadecontentSelectionErrorLog').style.display='block';
	var ErroeDesc = document.getElementById('htxtErroDesc'+intIndex).value;
	$('#lightcontentErrorLog > .slidingDivSelection').html(ErroeDesc);
}
function lightErrorLogcloseReview(){
	document.getElementById('lightcontentErrorLog').style.display='none';
	document.getElementById('fadecontentSelectionErrorLog').style.display='none';
	$('#lightcontentSelection > #commonOverlay').remove();
}
function fnDoValidatePop(intidx,operation){
   if (document.getElementById('lstTemplateDesignStatus'+ intidx).value=="9" && operation == "Modify"){
		$.msgBox({
		    title:"<message:message code='status' />",
		    content:"<message:message code='alertCannotmodifyadeletedrecord' />",
		    type:"error",
		    afterClose: function() { document.getElementById("lstTemplateDesignStatus"+ intidx).focus(); }
		});		
		return false;
    }else if (document.getElementById('lstTemplateDesignStatus'+ intidx).value=="9" && operation == "Delete"){
		$.msgBox({
		    title:"<message:message code='status' />",
		    content:"<message:message code='alertRecordhasalreadybeendeleted' />",
		    type:"error",
		    afterClose: function() { document.getElementById("lstTemplateDesignStatus"+ intidx).focus(); }
		});		
		return false;
    
    }else if (!stringHasValue(document.getElementById('columnName'+ intidx).value)){
		$.msgBox({
		    title:"<message:message code='columnName' />",
		    content:"<message:message code='alertColumnName' />",
		    type:"error",
		    afterClose: function() { document.getElementById("columnName"+ intidx).focus(); }
		});		
		return false;
    }else if (!stringHasValue(document.getElementById('columnDescription'+ intidx).value)){
		$.msgBox({
		    title:"<message:message code='columnDescription' />",
		    content:"<message:message code='alertColumnDescription' />",
		    type:"error",
		    afterClose: function() { document.getElementById("columnDescription"+ intidx).focus(); }
		});		
		return false;
    }else if(document.getElementById('dataType'+ intidx).value == "-1" ){
		$.msgBox({
		    title:"<message:message code='dataType' />",
		    content:"<message:message code='alertDataType' />",
		    type:"error",
		    afterClose: function() { 
			  $('#dataType'+intidx).chosen().trigger("liszt:activate");
			  document.getElementById('dataType'+intidx).focus(); }
			});	
		return false;
    }else if (document.getElementById('dataLength'+ intidx).value =="" && document.getElementById('dataType'+ intidx).value != "DATE" && document.getElementById('dataType'+ intidx).value != "BLOB"){
        	$.msgBox({ 
    		    title:"<message:message code='dataLength' />",
    		    content:"<message:message code='alertDataLength' />",
    		    type:"error",
    		    afterClose: function() { document.getElementById("dataLength"+ intidx).focus(); }
    		});		
    		return false;
    }else if(document.getElementById('mandatoryFlag'+ intidx).value == "-1"){
		$.msgBox({
			title:"<message:message code='mandatoryFlag' />",
			content:"<message:message code='alertMandatoryFlag' />",
		    type:"error",
		    afterClose: function() { 
		 	   $('#mandatoryFlag'+intidx).chosen().trigger("liszt:activate");
		   	   	document.getElementById('mandatoryFlag'+ intidx).focus(); 
		   	   }
		});
		return false;
	}else if(document.getElementById('effectiveDate'+ intidx).value =="" ){
		$.msgBox({ 
		    title:"<message:message code='effectiveDate' />",
		    content:"<message:message code='alertEffectiveDate' />",
		    type:"error",
		    afterClose: function() { document.getElementById("effectiveDate"+ intidx).focus(); }
		});		
		return false;
    }else if(document.getElementById('effectiveDate'+ intidx).value != "" && operation !="AddRow"){
    	//if(document.getElementById("chk"+intidx).getAttribute("data-isNewRec") == 'Yes'){
    		 if(document.getElementById('effectiveDate'+ intidx).value){
   			   var returns = fnCompareDate(document.getElementById('effectiveDate'+ intidx));
   			   return returns;
   		  	 }
		//}  
    } 
	return true;
}
function fnCompareDate(myDate){
	var EffectiveDateId = myDate.id;
	var today = new Date();
	var dd = today.getDate();
	var mm = today.getMonth()+1; //January is 0!
	var yyyy = today.getFullYear();
	var returnval = true;
	if(dd<10){
	    dd='0'+dd;
	} 
	if(mm<10){
	    mm='0'+mm;
	} 
	var today = dd+'-'+mm+'-'+yyyy;
	var effDate = myDate.value; 
		var t1 = today.substr(11,5);
		var t2 = effDate.substr(11,5); 
		var Sdd,Smm,Syy,Edd,Emm,Eyy;
		Syy= today.substr(6,4);
		Smm= today.substr(3,2);
		Sdd= today.substr(0,2);
		Eyy= effDate.substr(6,4);
		Emm= effDate.substr(3,2);
		Edd= effDate.substr(0,2);
		if(Syy > Eyy){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertEffectiveDatemustbeGreaterThanorequaltocurrentdate' javaScriptEscape='true' />", "error", ''+EffectiveDateId+'');
			returnval = false;
		}else if(Syy == Eyy && Smm > Emm){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertEffectiveDatemustbeGreaterThanorequaltocurrentdate' javaScriptEscape='true' />", "error", ''+EffectiveDateId+'');
			returnval = false;
		}else if(Smm > Emm && Sdd > Edd){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertEffectiveDatemustbeGreaterThanorequaltocurrentdate' javaScriptEscape='true' />", "error", ''+EffectiveDateId+'');
			returnval = false;
		}else if(Smm == Emm && Sdd > Edd){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertEffectiveDatemustbeGreaterThanorequaltocurrentdate' javaScriptEscape='true' />", "error", ''+EffectiveDateId+'');
			returnval = false;
		}else if(Syy == Eyy && Smm == Emm && Sdd > Edd){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertEffectiveDatemustbeGreaterThanorequaltocurrentdate' javaScriptEscape='true' />", "error", ''+EffectiveDateId+'');
			returnval = false;
		}
	return returnval; 
} 
function fnChangedRecord(intRecordno) {
	document.getElementById("chk"+intRecordno).checked = true;
}
function fnModifyPop(){
	var intidx;
	var isNew;
	var intCount = document.getElementById('htxtoffset').value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			if(document.getElementById("chk"+intidx).getAttribute("data-isNewRec") == 'Yes'){
				isNew = document.getElementById("chk"+intidx).getAttribute("data-isNewRec");
			}
		}
	}
	if(fnValidatePop('Modify')){
		disableKeyFieldsPop(false);
	    $.msgBox({
	    title:"<message:message code='confirm' javaScriptEscape='true' />",
	    content:"<message:message code='alertVersionNoChange' javaScriptEscape='true' />",
	    type: "confirm",
	    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
	    success: function (result) {
	        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
		        $.msgBox({
			    title:"<message:message code='confirm' javaScriptEscape='true' />",
			    content:"<message:message code='alertTemplateStructureLocation' javaScriptEscape='true' />",
			    type: "confirm",
			    buttons: [{ value: "Major" }, { value: "Minor" }],
			    success: function (result) {
			        if (result == "Major") {
			        document.getElementById('txtVersionType').value = "Major";
			        document.getElementById('txtPreviousAction').value = "Modify";
				        fnSubmitPop("Modify");
				        disableKeyFieldsPop(true);
			        }else{
			        document.getElementById('txtVersionType').value = "Minor";
			        document.getElementById('txtPreviousAction').value = "Modify";
				        fnSubmitPop("Modify");
				        disableKeyFieldsPop(true);
			        }
			     }
			   });	
	        }
	    }
	});	
	}
}
	
function fnDeletePop(){
	if(fnValidatePop('Delete')){
		disableKeyFieldsPop(false);
		   $.msgBox({
		    title:"<message:message code='confirm' javaScriptEscape='true' />",
		    content:"<message:message code='alertVersionNoChange' javaScriptEscape='true' />",
		    type: "confirm",
		    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
		    success: function (result) {
		        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
			        $.msgBox({
				    title:"<message:message code='confirm' javaScriptEscape='true' />",
				    content:"<message:message code='alertTemplateStructureLocation' javaScriptEscape='true' />",
				    type: "confirm",
				    buttons: [{ value: "Major" }, { value: "Minor" }],
				    success: function (result) {
				        if (result == "Major") {
				        document.getElementById('txtVersionType').value = "Major";
				        document.getElementById('txtPreviousAction').value = "Delete";
					        fnSubmitPop("Delete");
					        disableKeyFieldsPop(true);
				        }else{
				        document.getElementById('txtVersionType').value = "Minor";
				        document.getElementById('txtPreviousAction').value = "Delete";
					        fnSubmitPop("Delete");
					        disableKeyFieldsPop(true);
				        }
				     }
				   });	
		        }
		     }
		   });	
	}
}
		   
function fnSubmitPop(strcategoryvalue){
	document.getElementById('lightcontentSelection').style.display='block';
	document.getElementById('fadecontentSelection').style.display='block';		
	 if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	  var mydata = $("form#frm_winpopup_TempDesign").serialize();
	  var act;
	  if (strcategoryvalue == "Modify")
  		act="modifyTemplateNameScreenPopup.html";
  	  else
  	   act="deleteTemplateNameScreenPopup.html";
 	   
		 $('.slidingDiv1').html('<img class="ajax-loader" src="images/loading.png"/>');
		 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
	            type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	            url: act,
	            data: mydata,
	            beforeSend: function (){
            		 showProgressBar();
         	  }, complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontentSelection').style.display='block';
					document.getElementById('fadecontentSelection').style.display='block';		
        	  },
	            success: function(response, textStatus, xhr) {
	               $('#lightcontentSelection').html(response);
	            },
	            error: function(xhr, textStatus, errorThrown) {
	    	 		$('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
	            }
	        });
}
function fnValidatePop(operation){
	var flag = false;
	array= new Array();
	var intCount = document.getElementById('htxtoffset').value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidatePop(intidx,operation)){return false;};
		}
		array.push(document.getElementById("columnName" + intidx).value);
	}
	if(flag == false){
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"<message:message code='alertatleastonerow' javaScriptEscape='true' />",
		    type:"error"
		});
		return false;
	}
	return true;
}
function isNumberKey(evt)
{
   var charCode = (evt.which) ? evt.which : evt.keyCode; 
   return charCode >= 48 && charCode <= 57;
}
function fnAutoColumID(obj){
	if($(obj).closest('tr').find('td:eq(3) input')){
		if($(obj).closest('tr').find('td:eq(3) input').val() == "" || $(obj).closest('tr').find('td:eq(3) input').val() === undefined){
			var prevColumnID = parseInt($(obj).closest('tr').prev().find('td:eq(3) input').val());
			$(obj).closest('tr').find('td:eq(3) input').val(prevColumnID+1);
		}
	}
}
function fnAutoCharUsed(obj){
	var prevVal = $(obj).val(); 
	$(obj).parent().next().next().children().removeAttr('readonly');
	if(prevVal == "BLOB"){
		$(obj).parent().next().next().children().val('');  //For BLOB DataType default value of "Data Length" is ''.
		$(obj).parent().next().next().children().attr('readonly','true');
	}else if(prevVal == "VARCHAR2"){
		$(obj).parent().next().children().val('BYTE');  //For VARCHAR2 DataType default value of "CharUsed" is 'BYTE'.
		$(obj).closest('tr').find('td:eq(7) input').val("");
		$(obj).parent().next().next().children().removeAttr('readonly');
	}else if(prevVal == "NUMBER"){
		$(obj).closest('tr').find('td:eq(7) input').val(5); //For Number DataType default value of "Scaling" is '5'.
		$(obj).parent().next().children().val('');
		$(obj).parent().next().next().children().removeAttr('readonly');
	}else if(prevVal == "DATE"){
		$(obj).closest('tr').find('td:eq(7) input').val(''); 
		$(obj).parent().next().children().val('');
		$(obj).parent().next().next().children().val('');
		$(obj).parent().next().next().children().attr('readonly','true');
	}else{
		$(obj).closest('tr').find('td:eq(7) input').val("");
		$(obj).parent().next().children().val('');
		$(obj).parent().next().next().children().removeAttr('readonly');
	}
}
function fndataIndexValidation(obj){
	var DataIndexArray = []; 
	var DataIndexMaxValue = 0;
	if($(obj).val() != "" && $(obj).val() != undefined){
		$(obj).closest('table').find('tr').each(function(e){
			if($(this).find('td:eq(8) input').attr('readonly') != "readonly" && $(this).find('td:eq(8) input').val() != "" && $(this).find('td:eq(8) input').val() !== undefined && $(this).find('td:eq(0) input').attr('data-isnewrec') != "Yes"){
				DataIndexArray.push(parseInt($(this).find('td:eq(8) input').val()));
			}
		});
		if(DataIndexArray.length > 0){
			DataIndexMaxValue = parseInt(DataIndexArray.max());
			if(parseInt($(obj).val()) !== parseInt(DataIndexMaxValue+1)){
				$.msgBox({
					title:"<message:message code='dataIndex' javaScriptEscape='true' />",
				    content:"<message:message code='alertDataIndexvalueshouldbe' javaScriptEscape='true' /> '"+parseInt(DataIndexMaxValue+1)+"'",
				    type:"error",
				    afterClose: function() { $(obj).val(""); $(obj).focus();}
				});
				return false;	
			}
		}
	} 
}
// For Max value from Array
Array.prototype.max = function() {
	  return Math.max.apply(null, this);
};
var selectedTable;
function fnGetRefColumnName(txtRefTable,title,dynIndex){
	var tableName = document.getElementById('txtRefTable').value;
	var queryString = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	 queryString=queryString+'tableName='+tableName;
	 queryString=queryString+'&csrfPreventionSalt='+saltToken;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupGuidelineDynamic.html',
 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 	  data:queryString,
 	  data:queryString,
 	  beforeSend: function (){ 	
      	//showProgressBar();
     },complete: function (){
	       //	hideProgressBar(); 
			if(document.getElementById('dynIndex')){
				document.getElementById('dynIndex').value=dynIndex;
			}
			var w=$('#center').parent().width();
		 	var aw=(w-845)/2;
			$('#lightcontentreviewTmpDesign').css('width','90%');
			$('#lightcontentreviewTmpDesign').css('max-width','90%');
			$('#lightcontentreviewTmpDesign').css('margin','0 auto');
			$('#lightcontentreviewTmpDesign').css('left','');
			$('#lightcontentreviewTmpDesign').css('right','');
			$('#lightcontentreviewTmpDesign').css('border','3px solid #34549A');
			$('.slidingDivOne').css('width','100%');
			var LayerWidth = $('.slidingDivOne').width();
			var w1=(LayerWidth/2) - 10;
			var w2= 32;
			$('#frmMagColumnName .slidingDivOne #Column:nth-child(1)').css('width',(w1-12)+'px');
			$('#frmMagColumnName .slidingDivOne #Column:nth-child(2)').css('width',w2+'px');
			$('#frmMagColumnName .slidingDivOne #Column:nth-child(3)').css('width',(w1-12)+'px');
			$('#frmMagColumnName .slidingDivOne > #Column > .display1').dataTable({
		 		"scrollY":"150px",
		 		"scrollCollapse": true,
		 		"paging": false,
		 		"searching": false,
		 		"info": false,
		 		"ordering": false,
		 		"destroy": false,
		 		"bAutoWidth": false 
			});
			selectedTable=$('#frmMagColumnName .slidingDivOne > #Column:last > .display1').dataTable({
		 		"scrollY":"150px",
		 		"scrollCollapse": true,
		 		"paging": false,
		 		"searching": false,
		 		"info": false,
		 		"ordering": false,
		 		"destroy": false,
		 		"bAutoWidth": false 
			});
			if($('#frmMagColumnName .dataTables_scrollBody').length>0){
		    	$('#frmMagColumnName .slidingDivOne > #Column:last > #gridtableIDColumn_wrapper .dataTables_scroll .dataTables_scrollBody').css('height',"150px");
		    	$('#frmMagColumnName .slidingDivOne > #Column:last > #gridtableIDColumn_wrapper .dataTables_scroll .dataTables_scrollBody').css('max-height',"150px");
		    }  
			var refColumnsData = document.getElementById('txtRefColumn').value;
			var refColumns = refColumnsData.split(",");
			for(var sam=0;sam <refColumns.length;sam++){
				if(stringHasValue(refColumns[sam])){
					$('#frmMagColumnName #test').append("<tr data-name='' id='remove"+sam+"'><td id='t' style='color:#000;' class='balchk3'>"+refColumns[sam]+"</td></tr>");
				}
			}
			$('#frmMagColumnName tbody#test > tr').each(function(i) {
				  $(this).attr('onClick',"fnRemoveSelect('remove"+i+"')");
			});
			$( "#frmMagColumnName tbody#test > tr:odd" ).attr( "class", "row1");
			$( "#frmMagColumnName tbody#test > tr:even" ).attr( "class", "row2");
	     },success: function(output){
		 	 if(output!="" && output!="0"){ 
			 	 $('#refeDataColumnContainer').html(output);
		     }else{
		 		 $('#refeDataColumnContainer').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
		     }
		 	setTimeout(function(){
		 		fnGetRefColumnDesc('txtRefTable','REF_COLUMN',''); // For REF_COLUMN_DESC
			},100);
		 }
	});
}
function fnGetRefColumnDesc(txtRefTable,title,dynIndex){
	var tableName=document.getElementById('txtRefTable').value;
	var queryString = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	 queryString=queryString+'tableName='+tableName;
	 queryString=queryString+'&csrfPreventionSalt='+saltToken;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupGuidelineDynamicDesc.html',
 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 	  data:queryString,
 	  beforeSend: function (){ 	
      	//showProgressBar();
     },complete: function (){
	       	//hideProgressBar(); 
			if(document.getElementById('dynIndex')){
				document.getElementById('dynIndex').value=dynIndex;
			}
			var w=$('#center').parent().width();
		 	var aw=(w-845)/2;
			$('#lightcontentreviewTmpDesign').css('width','90%');
			$('#lightcontentreviewTmpDesign').css('max-width','90%');
			$('#lightcontentreviewTmpDesign').css('margin','0 auto');
			$('#lightcontentreviewTmpDesign').css('left','');
			$('#lightcontentreviewTmpDesign').css('right','');
			$('#lightcontentreviewTmpDesign').css('border','3px solid #34549A');
			$('.slidingDivOne').css('width','100%');
			var LayerWidth = $('.slidingDivOne').width();
			var w1=(LayerWidth/2) - 10;
			var w2= 32;
			$('#frmMagColumnDesc .slidingDivOne #Column:nth-child(1)').css('width',(w1-12)+'px');
			$('#frmMagColumnDesc .slidingDivOne #Column:nth-child(2)').css('width',w2+'px');
			$('#frmMagColumnDesc .slidingDivOne #Column:nth-child(3)').css('width',(w1-12)+'px');
			$('#frmMagColumnDesc .slidingDivOne > #Column > .display1').dataTable({
		 		"scrollY":"150px",
		 		"scrollCollapse": true,
		 		"paging": false,
		 		"searching": false,
		 		"info": false,
		 		"ordering": false,
		 		"destroy": false,
		 		"bAutoWidth": false 
			});
			selectedTable=$('#frmMagColumnDesc .slidingDivOne > #Column:last > .display1').dataTable({
		 		"scrollY":"150px",
		 		"scrollCollapse": true,
		 		"paging": false,
		 		"searching": false,
		 		"info": false,
		 		"ordering": false,
		 		"destroy": false,
		 		"bAutoWidth": false 
			});
			if($('#frmMagColumnDesc .dataTables_scrollBody').length>0){
		    	$('#frmMagColumnDesc .slidingDivOne > #Column:last > #gridtableIDColumnDesc_wrapper .dataTables_scroll .dataTables_scrollBody').css('height',"150px");
		    	$('#frmMagColumnDesc .slidingDivOne > #Column:last > #gridtableIDColumnDesc_wrapper .dataTables_scroll .dataTables_scrollBody').css('max-height',"150px");
		    }  
			var refColumnsData = document.getElementById('txtRefColumnDesc').value;
			var refColumns = refColumnsData.split(",");
			for(var sam=0;sam <refColumns.length;sam++){
				if(stringHasValue(refColumns[sam])){
					$('#frmMagColumnDesc #testDesc').append("<tr data-name='' id='remove"+sam+"'><td id='t' style='color:#000;' class='balchk3'>"+refColumns[sam]+"</td></tr>");
				}
			}
			$('#frmMagColumnDesc tbody#testDesc > tr').each(function(i) {
				  $(this).attr('onClick',"fnRemoveSelectDesc('remove"+i+"')");
			});
			$( "#frmMagColumnDesc tbody#testDesc > tr:odd" ).attr( "class", "row1");
			$( "#frmMagColumnDesc tbody#testDesc > tr:even" ).attr( "class", "row2"); 
			if(document.getElementById('htxtDefaultTableNameForGuidelines').value =="Y"){
				 document.getElementById('htxtDefaultTableNameForGuidelines').value ="";
		    	 fnClearGuidelines();
			}
	     },success: function(output){
		 	 if(output!="" && output!="0"){ 
			 	 $('#refeDataColumnContainerDesc').html(output);
		     }else{
		 		 $('#refeDataColumnContainerDesc').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
		     }
		 }
	});
}

function fnVersionChange(){
 if(document.getElementById('txtVersionNo').value!="-1"){
	disableKeyFieldsPop(false);
		var templateName = document.getElementById('txtTemplateName').value;
		var versionNo = document.getElementById('txtVersionNo').value;
		var mainVersionNo = document.getElementById('txtCurrVersionNo').value;
		var queryString='';
		var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	    queryString=queryString+'templateName='+templateName;
	    queryString=queryString+'&currVersionNo='+versionNo;
	    queryString=queryString+'&mainVersionNo='+mainVersionNo;
	    queryString=queryString+'&csrfPreventionSalt='+saltToken;
		/* queryString = $("#frmTemplateNamesProgram").serialize(); */
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'currVersionChange.html',
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  data: queryString,
		 	  beforeSend: function (){
  	      			showProgressBar();
		 	  		document.getElementById('lightcontentSelection').style.display='none';
					document.getElementById('fadecontentSelection').style.display='none';	
	   	 	  },complete: function (){
		          	if(document.getElementById('frm_winpopup_TempDesign')){
			      		$('body').append('<div id="commonOverlay"></div>');
				       	hideProgressBar();
				       	document.getElementById('lightcontentSelection').style.display='block';
						document.getElementById('fadecontentSelection').style.display='block';
			 	        var w=$('#center').parent().width();
			 			var Cw=(w*98)/100;
			 			var Lw= (w*2)/100-10;
			 			$('#lightcontentSelection').css('left',Lw);
			 			$('#lightcontentSelection').css('width',Cw);
			 			$('#lightcontentSelection').css('max-width',Cw);
			 			$('#lightcontentSelection').css('top','-10%');
		      		 }		
		      	
	  	  	  },success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 $('#lightcontentSelection').html(output);
				 	 if(document.getElementById('txtVersionNo')){
				 	 	var mainVersionNo = document.getElementById('txtCurrVersionNo').value;
		      			var currVersionNo = document.getElementById('txtVersionNo').value;
						if(mainVersionNo != currVersionNo){
							$('#dragText > div > ul > li#imgMod').css('display', 'none');
							$('#dragText > div > ul > li#imgDel').css('display', 'none');
							$('#addRowGrid').css('display', 'none');
							var limit = document.frm_winpopup_TempDesign.elements.length;
							for (i = 0; i < limit; i++) {
								document.frm_winpopup_TempDesign.elements[i].disabled = true;
							}
							var recCOunt = document.getElementById('htxtoffset').value;
							for (var intRecCountDis = 0; intRecCountDis < recCOunt; intRecCountDis++) {
								$('#dataType'+intRecCountDis).disabled = true;
								$('#dataType'+intRecCountDis).trigger("liszt:updated");
								$('#mandatoryFlag'+intRecCountDis).disabled = true;
								$('#mandatoryFlag'+intRecCountDis).trigger("liszt:updated");
							}
						}
					}
			      }else{
			 		  $('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
	}else{
		 showAlert("<message:message code='version' javaScriptEscape='true' />", "Please select valid Version No.", "error", 'txtVersionNo');
         return false;
	}
  }
function fnClearGuidelines(){
	$('#txtRefTable').val("");
	$('#txtRefColumn').val("");
	$('#txtRefColumnDesc').val("");
	$('#txtRefFilter').val("");
	$('#gridtableIDColumn_wrapper tbody#confirmtest tr').remove();
	$('#gridtableIDColumn_wrapper tbody#test tr').remove();
	$('#gridtableIDColumnDesc_wrapper tbody#confirmtestDesc tr').remove();
	$('#gridtableIDColumnDesc_wrapper tbody#testDesc tr').remove();
	
}
function fnMagRefTable(txtRefTable, title){
	var tableName = document.getElementById(txtRefTable).value;
	var query = "SELECT TABLE_NAME, TABLE_DESCRIPTION FROM VISION_TABLES WHERE TABLE_STATUS = 0 ";
	if(stringHasValue(tableName)){
		query =  query+" AND TABLE_NAME LIKE ___" + tableName + "---! ";
	}
	query = query + " ORDER BY TABLE_NAME";
	fnQueryString(txtRefTable, '', '', "<message:message code='tableName'/>", '', '', title, query,1,'TABLE_DESCRIPTION');
	fnClearGuidelines();
}
function fnUpdateGuideline(){
	 var finalGuidelineString = "", refTable="", refFilter="", gln1 = "", gln2 = "", gln3 = "", gln4 = "";
	 var refColumnsAry = new Array();
	 var refColumnsDescAry = new Array();
	 var curGlnTextBoxID = $('#txtRefTable').attr('data-GlnTxtid');
	 try{
		 if(document.getElementById('txtRefFilter').value != "" && document.getElementById('txtRefFilter').value != undefined){
			 refFilter = document.getElementById('txtRefFilter').value;
		 } 
		 if(document.getElementById('txtRefTable').value != "" && document.getElementById('txtRefTable').value != undefined){
			 refTable = document.getElementById('txtRefTable').value;
		 } 
		 $('tbody#test > tr').each(function(){
			  refColumnsAry.push($(this).find('td').text());
		 });
		 $('tbody#testDesc > tr').each(function(){
			 refColumnsDescAry.push($(this).find('td').text());
		 });
		 document.getElementById('txtRefColumn').value=refColumnsAry;
		 document.getElementById('txtRefColumnDesc').value=refColumnsDescAry;
		 gln1 = "{REF_TABLE:#CONSTANT$@!"+document.getElementById('txtRefTable').value+"}";
		 gln2 = "{REF_COLUMN:#CONSTANT$@!"+refColumnsAry+"}";
		 gln3 = "{REF_COLUMNDESC:#CONSTANT$@!"+refColumnsDescAry+"}";
		 gln4 = "{REF_FILTER:#CONSTANT$@!"+refFilter+"}";
		 finalGuidelineString = gln1 + gln2 + gln3 + gln4;
		 document.getElementById(curGlnTextBoxID).value = finalGuidelineString;
		 $.msgBox({
			    title:"<message:message code='success' javaScriptEscape='true'/>",
			    content:"<message:message code='guidelinesUpdateSuccessful' javaScriptEscape='true'/>",
			    afterClose: function() { 
			    	if($('#lightcontentSelection #commonOverlay').length > 0)
			    		 $('#lightcontentSelection #commonOverlay').remove();
			    	if($('#lightcontentreviewMapping').length > 0)
			    		 $('#lightcontentreviewMapping').css('display','none');
			    	if($('#fadecontentreviewMapping').length > 0)
			    		 $('#fadecontentreviewMapping').css('display','none');
			   	  }
		 });
	 }catch(error){
		 $.msgBox({
			title:"<message:message code='guideline' javaScriptEscape='true'/>",
			content:error,
			type:"error" 
		 });		
		 return false;
	 } 
}
function fnDownloadExcelTemplate(){
//$('#btnExl').on('click',function(){	
	disableKeyFieldsPop(false);
	var templateName = document.getElementById('txtTemplateName').value;
	var currVersionNo = document.getElementById('txtVersionNo').value;
	var mainVersionNo = document.getElementById('txtCurrVersionNo').value;
	var maker = document.getElementById('htxtmainmaker').value;
	var verifier = document.getElementById('htxtmainverifier').value;
	var dateLastModified = document.getElementById('dateLastModified').value;
	 var queryStringVal='';
	 	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
		queryStringVal=queryStringVal+'currVersionNo='+currVersionNo;
		queryStringVal=queryStringVal+'&templateName='+templateName;
		queryStringVal=queryStringVal+'&maker='+maker;
		queryStringVal=queryStringVal+'&verifier='+verifier;
		queryStringVal=queryStringVal+'&dateLastModified='+dateLastModified;
		queryStringVal=queryStringVal+'&sheetName='+"Vision BNR";
		queryStringVal=queryStringVal+'&mainVersionNo='+mainVersionNo;
		queryStringVal=queryStringVal+'&csrfPreventionSalt='+saltToken;
		
	var queryString = $("form#frm_winpopup_TempDesign").serialize();
	disableKeyFieldsPop(true);
	 if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
	    url: "downloadTemplateDesignExcelFile.html",
	    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	    data:queryStringVal,
	    cache: false,
	    beforeSend: function (){
	     showProgressBar();
	      },
	    complete: function (){
	     hideProgressBar();
	    },
	    data:queryStringVal,
    success: function (data, textStatus ){
        var fileName = $('#txtTemplateName').val()+".xlsx";
        fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU"); 
        var myWindow =window.open("ExportXlsServlet?fileType=.xlsx&fileName="+encodeURIComponent(fileName)+"&makerId="+currentMaker+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
    },error: function (XMLHttpRequest, textStatus, errorThrown) {
        console.log(XMLHttpRequest)
       $.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"<message:message code='alertUnabletoperformtherequestedoperationpleasetryagainlater' javaScriptEscape='true' />",
		    type:"error"
		});
    }  
	 });	 
} 
</script>
<style>
#dragText{
    position: relative;
    width: 100%;
    color:#005a89;
    font-weight:bold;
}
#column2:after {
    content: ".";
    display: block;
    height: 0;
    clear: both;
    visibility: hidden;
}
#column2:after {
    content: ".";
    display: block;
    height: 0;
    clear: both;
    visibility: hidden;
}
#dragText > #navcontainer > ul > li {
    font-size: 12px;
}
#navcontainer ul li {
    display: inline;
} 
.button{
 margin:5px auto !important;
}
#dragText > #navcontainer > ul {
	background-color :none !important;
}
.datepick-popup {
    z-index: 9999 !important;
}
#lightcontentreview{
    z-index: 99999 !important;
} 
#fadecontentreview{
    z-index: 99998 !important;
}
#refeDataColumnContainer{ 
    display: block;
    /* min-height:150px; */
    height: auto;
    position: relative;
    top: 5%;
    z-index: 9999;
    padding:0px 0px 5px 0px;
    float:left;
    min-width:370px;
    width:99%; 
} 
#tableID > tbody > tr#tdIDGray > td{ 
    border-bottom: 1px solid #D1A6AB; 
    padding-bottom:10px;
}
table.display {
  margin: 0 auto;
  width: 100%;
  clear: both;
  border-collapse: collapse;
  table-layout: inherit;          
  word-wrap:break-word;        
}
.slidingDivOne #Column .dataTables_scroll .dataTables_scrollBody{
	height:150px !important;
	min-height:150px !important;
}
#dialog_overlay{
	z-index:9999;
}
.datepick{
  width:180px !important;
  max-width:180px !important;
}
</style>
<FORM NAME="frm_winpopup_TempDesign" METHOD="POST" id="frm_winpopup_TempDesign">
<!-- Pagination Purpose -->
	<input type="hidden" name="currentPage" id="txtCurrentPage1" value="<%=vObjMain.getCurrentPage()%>"/>
	<input type="hidden" name="totalRows" id="txtTotalRows1" value="<%=vObjMain.getTotalRows()%>"/>
	<input type="hidden" name="internalStatus" id="txtInternalStatus1" value="<%=vObjMain.getInternalStatus()%>"/>
	<input type="hidden" name="maker" id="txtMaker" value="<%=vObjMain.getMaker()%>"/>
	<input type="hidden" name="verifier" id="txtVerifier" value="<%=vObjMain.getVerifier()%>"/>
	<input type="hidden" name="dateLastModified" id="txtDateLastModified" value="<%=vObjMain.getDateLastModified()%>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="txtNewRecord" id="txtNewRecord" value=""/>
	<input type="hidden" name="isPagination" id="isPagination" value="true"/>
	<input type="hidden" name="htxtoffset" id="htxtoffset" value="<%=ValidationUtil.isValid(arrListMain)?arrListMain.size():0%>">
	<input type="hidden" name="recordIndicator" id="lstRecordIndicator" />
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/> 
	<input type="hidden" id="htxtDefaultTableNameForGuidelines" name="htxtDefaultTableNameForGuidelines" value=""/>
	<input type="hidden" id="txtVersionType" name="versionType" value=""/>
	<input type="hidden" id="txtPreviousAction" name="previousAction" value=""/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="lightcloseTemplateNameScreenPop();"></div>
	<div class="wowwindow-title"><message:message code="TemplateDesignQuery" /></div>
 </div>
	<div class="slidingDiv" style=" display: block; padding-top:0px; width:auto !important;">
	 	<table border="0" id="tableID" width="100%" cellpadding="0" cellspacing="1" style="padding-top:0px;padding-bottom:10px;">
			<tbody>
				<tr>
				
				<td nowrap id="tdID"><message:message code="version" /> No&nbsp;</td>
		 		<td id="tdID" nowrap class="clsLeBook">
					<select class='chosen-select' name="currVersionNo" id="txtVersionNo" style="width:275px;" onChange="fnVersionChange();">
						<option value="-1"><message:message code="select"/></option>
						<% for (Ctr = 0; Ctr < currVersionListArray.size(); Ctr++){
							vObjMain1 = (TemplateNameVb) currVersionListArray.get(Ctr);
							if (vObjMain.getCurrVersionNo().equalsIgnoreCase(vObjMain1.getCurrVersionNo())){%>
								<option Selected value = "<%=vObjMain1.getCurrVersionNo()%>" >  <%=vObjMain1.getCurrVersionNo().trim()%></option>
							<%}else{%>
					        	<option value = "<%=vObjMain1.getCurrVersionNo()%>" > <%=vObjMain1.getCurrVersionNo().trim()%></option>
						<%}}%>
					</select>
				</td> 
			
			
				<%--  <td width="10%"  id="tdID" nowrap><message:message code="version" /> No&nbsp;</td>
					<td width="20%"  id="tdID">
						<input class=" x-form-text x-form-field" name="currVersionNo" id="txtVersionNo" value="<%=vObjMain.getCurrVersionNo()%>" type="text" size="25" autocomplete="off" readonly style="width:275px;text-transform: uppercase;"> 
					</td> --%>
					<td width="10%" id="tdID" nowrap> &nbsp; </td> 
					<td width="10%"  id="tdID" nowrap><message:message code="templateName" />&nbsp; </td>
					<td width="20%"  id="tdID">
						<input class=" x-form-text x-form-field" name="templateName" id="txtTemplateName" value="<%=vObjMain.getTemplateName()%>" type="text" size="25" autocomplete="off" readonly style="width:275px;text-transform: uppercase;"> 
					</td> 
					<td width="10%" id="tdID" nowrap> &nbsp; </td>
					<td width="10%"  id="tdID" nowrap> &nbsp; </td>
					<td width="20%"  id="tdID" nowrap> &nbsp; </td>
					<td width="20%"  id="tdID" nowrap> &nbsp; </td>
					<td width="10%"  id="tdID" nowrap> &nbsp; </td>
					<td id="tdID">   
			<img style="padding-left:5px;cursor:pointer;" id="btnExl"  onclick="fnDownloadExcelTemplate();"    "<message:message code="excel"/>" class="excel" src="images/excel_icon.gif" title="<message:message code='excel' />"/>
		</td>
				</tr>
			</tbody>
		</table>
		 <table class="display" id="gridtableIDTempDesign">
		    <thead> 
                <tr>
			 	<th class="ui-state-default" style="width:2%;" ><input class="checkbox" type="checkbox" style="white-space:nowrap;" name="chkAll" id="chkAll" /></th>
			 	<th class="ui-state-default" style="width:40%" ><message:message code="columnName" /></th>
				<th class="ui-state-default" style="width:50%" ><message:message code="columnDescription" /></th>
				<th class="ui-state-default" style="width:2%" ><message:message code="columnId" /></th>
				<th class="ui-state-default" style="width:3%" ><message:message code="dataType" /></th>
				<th class="ui-state-default" style="width:3%" ><message:message code="charUsed" /></th>
				<th class="ui-state-default" style="width:3%" ><message:message code="dataLength" /></th>
		        <th class="ui-state-default" style="width:3%" ><message:message code="dataScaling" /></th>
		        <th class="ui-state-default" style="width:3%" ><message:message code="dataIndex" /></th>
		        <th class="ui-state-default" style="width:3%" ><message:message code="guidelines" /></th>
		        <th class="ui-state-default" style="width:5%" ><message:message code="mandatoryFlag" /></th>
		        <th class="ui-state-default" style="width:5%" ><message:message code="defaultValues" /></th>
		        <th class="ui-state-default" style="width:5%" ><message:message code="dataSample" /></th>
		        <th class="ui-state-default" style="width:5%" ><message:message code="status" /></th>
		        <th class="ui-state-default" style="width:5%" ><message:message code="effectiveDate" /></th>
		        <th class="ui-state-default" style="width:10%" ><message:message code="errorLog" /></th>
               </tr> 
            </thead>
			<tbody></tbody>
		</table>
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && arrListMain!=null && arrListMain.size() > 0 ){%>
document.getElementById('htxtoffset').value=<%=arrListMain.size()%>;
<%int intidx = 0;
for(TemplateNameVb templateNameVb : arrListMain){
	String guideLines = (ValidationUtil.isValid(templateNameVb.getGuidelines())?templateNameVb.getGuidelines().replaceAll("\\r|\\n", "") : "");
	String errorDescription = templateNameVb.getErrorDescription().replaceAll("\\r|\\n", "");
		   errorDescription = errorDescription.replaceAll("\"", "'");
	if(intidx >0){ %> 
		<%-- changeAddImage('<%=intidx-1%>');  --%>
	<%}%>
	<%if(ValidationUtil.isValid(templateNameVb.getErrorDescription())){
		if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
			addControls(<%=intidx%>,false,false);
		<%}else{%>
			addControls(<%=intidx%>,true,true);
		<%}%>
	<%}else{%>
		addControls(<%=intidx%>,false,true);
	<%}
		if (templateNameVb.isChecked()){ %>
    	document.getElementById("chk" + <%=intidx%>).checked = true;
     	<%}%>
 
		document.getElementById("columnName"+<%=intidx%>).value = "<%=templateNameVb.getColumnName()!=null?templateNameVb.getColumnName():"" %>";
		document.getElementById("columnDescription"+<%=intidx%>).value = "<%=templateNameVb.getColumnDescription()!=null?templateNameVb.getColumnDescription().replaceAll("\"", ""):"" %>";
		document.getElementById("columnId"+<%=intidx%>).value = "<%=templateNameVb.getColumnId()%>";
		document.getElementById("dataType"+<%=intidx%>).value = "<%=templateNameVb.getDataType()!=null?templateNameVb.getDataType():""%>";			
		document.getElementById("charUsed"+<%=intidx%>).value = "<%=templateNameVb.getCharUsed()%>";
		document.getElementById("dataLength"+<%=intidx%>).value = "<%=templateNameVb.getDataLength()%>";
		document.getElementById("dataScaling"+<%=intidx%>).value = "<%=templateNameVb.getDataScaling()%>";
		document.getElementById("dataIndex"+<%=intidx%>).value = "<%=templateNameVb.getDataIndex()%>";
		<% if(!"".equalsIgnoreCase(templateNameVb.getDataIndex())){ %>
			document.getElementById("dataIndex"+<%=intidx%>).setAttribute("readonly", true);
		<% }%>
		document.getElementById("guidelines"+<%=intidx%>).checked = <%=guideLines !=null && !"".equalsIgnoreCase(guideLines) ? true :false %>;
		document.getElementById("txtGuideLines"+<%=intidx%>).value = "<%=guideLines%>";
		document.getElementById("mandatoryFlag"+<%=intidx%>).value = "<%=templateNameVb.getMandatoryFlag()%>";		
		document.getElementById("defaultValues"+<%=intidx%>).value = "<%=templateNameVb.getDefaultValues()%>";
		document.getElementById("dataSample"+<%=intidx%>).value = "<%=templateNameVb.getDataSample()%>";
		document.getElementById("effectiveDate"+<%=intidx%>).value = "<%=templateNameVb.getEffectiveDate()%>";
		document.getElementById("lstTemplateDesignStatus"+<%=intidx%>).value = "<%=templateNameVb.getTemplateDesignStatus()%>";
				$('#lstTemplateDesignStatus'+<%=intidx%>).trigger("liszt:updated");
		document.getElementById("htxtErroDesc" + <%=intidx%>).value="<%=errorDescription%>";
		document.getElementById("htxtInternalStaus" + <%=intidx%>).value="<%=templateNameVb.getInternalStatus()%>";
		document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=templateNameVb.isNewRecord()%>"; 
	<%intidx++;
}
	if(intRecCount < 20){
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){%>
			$('#gridtableIDTempDesign > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%	}
	}
}else{%>
createControls(20, addProfile);
<%}%>
</script>
<div width="100%" id="divMakerVerifier">
	<div id="addRowGrid">
		<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdder(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
	</div>
<%if (intRecCount >= 1  && "S".equalsIgnoreCase(strSeverity)){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;" border="0" width="100%" cellspacing=0 >
   	<tr>
    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=displayMessage%>
    	</td>
   </tr>
 </table>
<%}%>
</div>

<% if(strResult.trim().length() > 0){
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
			    afterClose: function() {fnReloadTemplateDesignScreen();}
			});
		</script>
<%}}%>
 <%  if(vObjMain.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)){ %>
<script language="JavaScript">
	disableKeyFieldsPop(true);
</script>
<%}%> 
 <div id="dragText">
	<div id="navcontainer">
		<ul style="background:none !important;">
			<li id="imgMod" style="display:inline-block"><a href="#" title="<message:message code="modify" />" class="button modify" onclick="fnModifyPop()" style="margin-left: 35px !important;" nowrap><message:message code="modify" /></a></li>
			<li id="imgDel" style="display:inline-block"><a href="#" title="<message:message code="delete"/>" class="button delete" onclick="fnDeletePop()" style="margin-left: 35px !important;" nowrap><message:message code="delete"/></a></li>
			<li id="imgClose" style="display:inline-block"><a href="#" title="<message:message code="close"/>" class="button reject" onclick="lightcloseTemplateNameScreenPop()" style="margin-left: 35px !important;" nowrap><message:message code="close"/></a></li>
		 </ul>
	</div>
</div>
<div id="lightcontentErrorLog" class="white_overlaycontentreview" style="left: 6%;">
		<div class="wowwindow-controlbar">
			<div onclick="lightErrorLogcloseReview();" title="<message:message code="clickToClose"/>" 
				style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
				class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="errorLog" /></span>
		</div>
		<div class="slidingDivSelection" style="display: block; padding:10px !important; height:300px; width:auto !important; overflow:auto; border-bottom-width: 3px !important; font-siz:12px;">
		</div>
	</div>
<div id="fadecontentSelectionErrorLog" class="black_overlaycontentreview"></div>

</form>

<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"> </span>
		</div>
		<div class="slidingDivreview" style="display: block;"> </div>
	</div>
<div id="fadecontentreview" class="black_overlaycontentreview"></div>

<script language="JavaScript">
	document.getElementById('idPreviousActionType').value = actionType;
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
	$(function() {
		$('.clsDatepick').datepick(); 
    }); 
</script>
<%}else{%>
<script language="JavaScript">
  $.msgBox({
	    title:"<message:message code='templateName' javaScriptEscape='true' />",
	    content:"<message:message code='sorryNoRecordsFound' javaScriptEscape='true' />",
	    type:"error", afterClose: function() {
	    	$('body > #commonOverlay').remove();
	    	hideProgressBar();
	     	}
	    });
</script>
<%}%>
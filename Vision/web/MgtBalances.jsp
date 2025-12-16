<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.vb.MgtBalancesVb"%>
<%@page import="com.vision.vb.MgtDetailsVb"%>
<%@page import="com.vision.vb.MgtHeadersVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.OucCodesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script src="js/jquery-ui.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int intRecCount        = 0;
	int pageSize = 20;
  	String actionType = "Clear";
  	String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	MgtHeadersVb mgtHeadersVb = null;
	List<List<MgtBalancesVb>> mgtDetails = null;
	String popup  ="";
	if(request.getAttribute("MgtBalancesRequest") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("MgtBalancesRequest");
		mgtHeadersVb = (MgtHeadersVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			mgtDetails = (ArrayList)exceptionCode.getResponse();
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	if(request.getAttribute("MgtBalancesExceptionCode") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("MgtBalancesExceptionCode");
		mgtHeadersVb = (MgtHeadersVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			mgtDetails = (ArrayList)exceptionCode.getResponse();
			strResult = exceptionCode.getErrorMsg();
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
		actionType = exceptionCode.getActionType();
	}
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	if(mgtHeadersVb.getMgtDetails()!=null)
		intRecCount = mgtHeadersVb.getMgtDetails().size();
	long totalRows = mgtHeadersVb.getTotalRows();
	int index = (mgtHeadersVb.getInternalStatus()==0 ? 1: mgtHeadersVb.getInternalStatus());
	int displayMessage = (((index - 1) * pageSize) + 1);
	long dispMsgTot = ((index * pageSize) > mgtHeadersVb.getTotalRows() ? mgtHeadersVb.getTotalRows() : (index * pageSize));
	long rowsCount = mgtHeadersVb.getTotalRows();
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var mgtYear = '<%=mgtHeadersVb.getYear()%>';
var tabs;
$(document).ready(function() {
	tabs = new Ext.TabPanel({
        renderTo: 'tabs1',
        width:'100%',
        activeTab: 0,
        margin:'10 0 0 10',
        frame:true,
        defaults:{autoHeight: true},
        items:[
           	{contentEl:'month1', title: '<message:message code="jan"/>-'+mgtYear,id:'tab1'},
           	{contentEl:'month2', title: '<message:message code="feb"/>-'+mgtYear,id:'tab2'},
           	{contentEl:'month3', title: '<message:message code="mar"/>-'+mgtYear,id:'tab3'},
           	{contentEl:'month4', title: '<message:message code="apr"/>-'+mgtYear,id:'tab4'},
           	{contentEl:'month5', title: '<message:message code="may"/>-'+mgtYear,id:'tab5'},
           	{contentEl:'month6', title: '<message:message code="jun"/>-'+mgtYear,id:'tab6'},
           	{contentEl:'month7', title: '<message:message code="jul"/>-'+mgtYear,id:'tab7'},
           	{contentEl:'month8', title: '<message:message code="aug"/>-'+mgtYear,id:'tab8'},
           	{contentEl:'month9', title: '<message:message code="sep"/>-'+mgtYear,id:'tab9'},
           	{contentEl:'month10', title: '<message:message code="oct"/>-'+mgtYear,id:'tab10'},
           	{contentEl:'month11', title: '<message:message code="nov"/>-'+mgtYear,id:'tab11'},
           	{contentEl:'month12', title: '<message:message code="dec"/>-'+mgtYear,id:'tab12'}
        ]
    });
	var cen=$('#center').parent().height();
	var divCen=cen-(120)+"px";
	//$('.slidingDivdialog1Pop > #innerDiv').css('height',divCen);
	
	tabs.getItem('tab1').on('activate', function(){
		activeGrid(1);
	});
	tabs.getItem('tab2').on('activate', function(){
		activeGrid(2);
	});
	tabs.getItem('tab3').on('activate', function(){
		activeGrid(3);
	});
	tabs.getItem('tab4').on('activate', function(){
		activeGrid(4);
	});
	tabs.getItem('tab5').on('activate', function(){
		activeGrid(5);
	});
	tabs.getItem('tab6').on('activate', function(){
		activeGrid(6);
	});
	tabs.getItem('tab7').on('activate', function(){
		activeGrid(7);
	});
	tabs.getItem('tab8').on('activate', function(){
		activeGrid(8);
	});
	tabs.getItem('tab9').on('activate', function(){
		activeGrid(9);
	});
	tabs.getItem('tab10').on('activate', function(){
		activeGrid(10);
	});
	tabs.getItem('tab11').on('activate', function(){
		activeGrid(11);
	});
	tabs.getItem('tab12').on('activate', function(){
		activeGrid(12);
	});

	$(window).resize( function () {
		buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
    });
});

function activeGrid(gridID){

	var cen=$('#center').parent().height();
	var divCen=cen-(160);
	
	buildScheduleDetailsDataT= $('#month'+gridID+' > #gridtableID1').dataTable( {
		"scrollY":""+divCen+"px",
 		"scrollCollapse": true,
		"paging": false,
		"searching": false,
		"info": false,
		"ordering": false,
		"destroy": false,
		"bAutoWidth": false,
		"sScrollX": "130%",
	    "sScrollXInner": "140%",
        "columns": [
              { width: "6%" },
              { width: "10%" },
              { width: "10%" },
              { width: "10%" },
              { width: "10%" },
              { width: "10%" },
              { width: "6%" },
              { width: "10%" },
              { width: "10%" },
              { width: "10%" },
              { width: "10%" },
              { width: "10%" },
              { width: "10%" },
              { width: "10%" }
              ]
	});
	 buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
	 var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
}

$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
function addControls1(intIdxRow,intIndex,aEnable,enableAddRow,tableName){
    var strInnerHtml = "";
 	 var tableObj = document.getElementById(tableName);
     var month=tableName.replace('tableMonth',"");
  // var tableObj = document.getElementById("gridtableID1");
	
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
	if(intIdxRow % 2==0)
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
    //Sequence
	td1.innerHTML='<input type="text" class="x-form-text x-form-field" name="txtMaSequenceBalances'+ intIndex +'" id="txtMaSequenceBalances'+ intIndex +'" readOnly style="text-align:right;" value="" size="10" maxlength="8" onkeypress="fnOnlyInt(event,this);" onBlur="fnOnlyInt(event,this);" />';
	td2.innerHTML='<input type="text" class="x-form-text x-form-field" name="txtEopAmount'+ intIndex +'"  id="txtEopAmount'+ intIndex +'" style="text-align:right;color:black" value="" size="22" maxlength="22" onfocus="replaceingComma(event);" onblur="extractNumber(this,15,5,false);fnAddComma(this, 5);"  onKeyPress="return blockNonNumbers(this, event, true, true);"  onKeyUp="extractNumber(this,15,5,true);blockNonNumbers(this, event, true, true);"/>';
	td3.innerHTML='<input type="text" class="x-form-text x-form-field" name="txtAvgAmount'+ intIndex +'"  id="txtAvgAmount'+ intIndex +'" style="text-align:right;color:black" value="" size="22" maxlength="22" onfocus="replaceingComma(event);" onblur="extractNumber(this,15,5,false);fnAddComma(this, 5);"  onKeyPress="return blockNonNumbers(this, event, true, true);"  onKeyUp="extractNumber(this,15,5,true);blockNonNumbers(this, event, true, true);"/>';
	td4.innerHTML='<input type="text" class="x-form-text x-form-field" name="txtPlAmount'+ intIndex +'"   id="txtPlAmount'+ intIndex +'" style="text-align:right;color:black" value="" size="22" maxlength="22" onfocus="replaceingComma(event);" onblur="extractNumber(this,15,5,false);fnAddComma(this, 5);"  onKeyPress="return blockNonNumbers(this, event, true, true);"  onKeyUp="extractNumber(this,15,5,true);blockNonNumbers(this, event, true, true);"/>';
	td5.innerHTML='<input type="text" class="x-form-text x-form-field" name="txtPoolAmount'+ intIndex +'" id="txtPoolAmount'+ intIndex +'" style="text-align:right;color:black" value="" size="22" maxlength="22" onfocus="replaceingComma(event);" onblur="extractNumber(this,15,5,false);fnAddComma(this, 5);"  onKeyPress="return blockNonNumbers(this, event, true, true);"  onKeyUp="extractNumber(this,15,5,true);blockNonNumbers(this, event, true, true);" />';
	td6.innerHTML='<input type="text" class="x-form-text x-form-field" name="txtTaxAmount'+ intIndex +'"  id="txtTaxAmount'+ intIndex +'" style="text-align:right;color:black;" value="" size="22" maxlength="22" readonly onBlur="extractNumber(this,16,5,true);"  onKeyUp="extractNumber(this,16,5,true);"  onKeyPress="return blockNonNumbers(this, event, true, true);" />';
	td7.innerHTML='<input type="text" style="text-align:right;" class="x-form-text x-form-field" name="txtOffsetSequenceBalnces'+ intIndex +'" id="txtOffsetSequenceBalnces'+ intIndex +'" value="" size="10" maxlength="8" readonly onkeypress="fnIntDec(event, this);" onBlur="fnIntDec(event, this);" />';
	td14.innerHTML='<input type="text" class="x-form-text x-form-field" name="txtContractIdBalances'+ intIndex +'" id="txtContractIdBalances'+ intIndex +'" value="" size="22"	maxlength="14" readonly onkeypress="fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this);" />';	
	td8.innerHTML='<input type="text" class="x-form-text x-form-field" name="txtCustomerIdBalances'+ intIndex +'" id="txtCustomerIdBalances'+ intIndex +'" value="" size="22"	maxlength="14" readonly onkeypress="fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this);" />';
	td9.innerHTML='<input type="text" class="x-form-text x-form-field" name="txtVisionOucBalances'+ intIndex +'" id="txtVisionOucBalances'+ intIndex +'" value="" size="13" maxlength="10" readonly onkeypress="fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this);" />';
	td10.innerHTML='<input type="text" class="x-form-text x-form-field" name="txtMrlLineBalances'+ intIndex +'" id="txtMrlLineBalances'+ intIndex +'" value="" size="9" maxlength="7" readonly onkeypress="fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this);" />';
	td11.innerHTML='<input type="text" class="x-form-text x-form-field" name="txtProductBalances'+ intIndex +'" id="txtProductBalances'+ intIndex +'" value="" size="10" maxlength="8" readonly onkeypress="fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this);" />';
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtrecordflag" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtstatus" + intIndex + "' value=-1> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateCreatedBalances" + intIndex + "' id = 'htxtDateCreatedBalances" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateLastModifiedBalances" + intIndex + "' id = 'htxtDateLastModifiedBalances" + intIndex + "'> ";
    strInnerHtml = strInnerHtml +" <input type='hidden' name='htxtdatabasestatus" + intIndex + "' value='0' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtaddflagBalances" + intIndex + "' id='htxtaddflagBalances" + intIndex + "' value='-1' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtEopAmount" + intIndex + "' id='htxtEopAmount" + intIndex + "' value='' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtAvgAmount" + intIndex + "' id='htxtAvgAmount" + intIndex + "' value='' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtPlAmount" + intIndex + "' id='htxtPlAmount" + intIndex + "' value='' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtPoolAmount" + intIndex + "' id='htxtPoolAmount" + intIndex + "' value='' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtTaxAmount" + intIndex + "' id='htxtTaxAmount" + intIndex + "' value='' >";

    strInnerHtml = strInnerHtml + " <input type='hidden' name='txtEopAmountLcy" + intIndex + "' id='txtEopAmountLcy" + intIndex + "' value='' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='txtAvgAmountLcy" + intIndex + "' id='txtAvgAmountLcy" + intIndex + "' value='' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='txtPlAmountLcy" + intIndex + "' id='txtPlAmountLcy" + intIndex + "' value='' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='txtPoolAmountLcy" + intIndex + "' id='txtPoolAmountLcy" + intIndex + "' value='' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='txtTaxAmountLcy" + intIndex + "' id='txtTaxAmountLcy" + intIndex + "' value='' >";
        
	//Maker
    strInnerHtml = strInnerHtml +  " <input class='txt' type=text style='border:0px;text-align:center' name='txtmkr" + intIndex + "' id='txtmkr" + intIndex + "' maxlength=6 size=6 readonly>";
    td12.innerHTML= strInnerHtml;
    if(aEnable == true || aEnable == "true")
    	td13.innerHTML= "<a href='#' class='txt' onclick=\"javascript:fnViewApprovedBalances('"+intIndex+"',"+month+");\" style='cursor:hand;color:#4D6096;' name='Review"+intIndex+"'><message:message code='view'/></a>";
   	else
    	td13.innerHTML= "<a class='txt' style='color: gray;'><message:message code='view'/></a>";
    //Verifier
    e1.appendChild(td1);
	e1.appendChild(td2);
	e1.appendChild(td3);
	e1.appendChild(td4);
	e1.appendChild(td5);
	e1.appendChild(td6);
	e1.appendChild(td7);
	e1.appendChild(td14);
	e1.appendChild(td8);
	e1.appendChild(td9);
	e1.appendChild(td10);
	e1.appendChild(td11);
	e1.appendChild(td12);
	e1.appendChild(td13);
	//tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	if($('.tableMonth'+month+' > tbody > tr').length >0){
		$('.tableMonth'+month+' > tbody').append(e1);
	}else{
		$('.tableMonth'+month+' > tbody').html(e1);
		
	}
}
function fnClose(){
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
	$('#commonOverlay').remove();
}
function fnViewApprovedBalances(index,month){
	var varYear = document.getElementById('txtYearBalances').value;
	var varMgtRef = document.getElementById('txtMgtReferenceBalances').value;
	var varMaSequence = document.getElementById('txtMaSequenceBalances'+index).value;
	var queryString='';
	queryString=queryString+'year='+varYear;
	queryString=queryString+'&mgtReference='+varMgtRef;
	queryString=queryString+'&maSequence='+varMaSequence;
	queryString=queryString+'&month='+month;
    document.getElementById('lightcontentreview').style.display='block';
 	document.getElementById('fadecontentreview').style.display='block';
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewMgtBalances.html?'+queryString,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 async:false,
	 	 beforeSend: function (){
		     showProgressBar();
		  	 document.getElementById('lightcontentreview').style.display='none';
			 document.getElementById('fadecontentreview').style.display='none';
	 	  },complete: function (){
             hideProgressBar();
        	 document.getElementById('lightcontentreview').style.display='block';
       		 document.getElementById('fadecontentreview').style.display='block';
	 	  },success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lightcontentreview').html(output);
		      }else{
		 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
		      }
 			}
	  });
}
function navBalancesPage(d){
	var index = parseInt(document.getElementById("txtBalancesInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProviderBalances(index);	
}
function refreshDataProviderBalances(start){
	document.getElementById("isBalancesPagination").value = "true";
	document.getElementById("txtBalancesCurrentPage").value = start;
	document.getElementById("txtBalancesInternalStatus").value = start;

    if(ajx_req1){
	  	ajx_req1.abort();
   	}
   	queryString=queryString+'&currentPage='+start;
   	queryString=queryString+'&totalRows='+document.getElementById("txtBalancesTotalRows").value;
   	queryString=queryString+'&internalStatus='+start;
   	var queryString = '';
   	queryString = $("#frmMgtBalances").serialize();
   	
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'mgtBalances.html',
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  data: queryString,
	 	  beforeSend: function (){
		     showProgressBar();
		  	 document.getElementById('lightcontentSelection').style.display='none';
			 document.getElementById('fadecontentSelection').style.display='none';
	 	  },complete: function (){
             hideProgressBar();
         	 document.getElementById('lightcontentSelection').style.display='block';
        	 document.getElementById('fadecontentSelection').style.display='block';
        	 var cm=document.getElementById('txtCurrentMonth').value;
			 activeGrid(cm);
	 	 }, success: function(output) {
		 	 if(output!=""){
			 	$('#lightcontentSelection').html(output);
			
		      }else{
		 		$('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		      }
 			}
	  });
}
function fnSave(){
	var upadteShowWar1 ='';
	var upadteShowWar2 ='';
	var upadteShowWar3 ='';
	var upadteShowWar4 ='';
	var upadteShowWar5 ='';
	var reccount = document.frmMgtBalances.txtBalancesCount.value;
	var updateShowWar = false;
	for(var i=0;i<parseInt(reccount);i++){
		for(var j=1;j<=12;j++){
			strIndex =i+''+j; 
			upadteShowWar1 = updateWarningStatus('txtEopAmount'+strIndex,j);
			upadteShowWar2 = updateWarningStatus('txtAvgAmount'+strIndex,j);
			upadteShowWar3 = updateWarningStatus('txtPlAmount'+strIndex,j);
			upadteShowWar4 = updateWarningStatus('txtPoolAmount'+strIndex,j);
			upadteShowWar5 = updateWarningStatus('txtTaxAmount'+strIndex,j);
			if(upadteShowWar1 ==true || upadteShowWar2 ==true || upadteShowWar3 ==true || upadteShowWar4 ==true || upadteShowWar5 ==true ){
				updateShowWar = true;
				break;
			}
		}
	}
	if(updateShowWar){
		document.frmMgtHeaders.showPrvMonthWar.value='true';
	}
	var mydata = $("#frmMgtBalances").serialize();
	var act = "mgtSaveBalances.html";
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
          type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
          url: act,
          data: mydata,
          success: function(response, textStatus, xhr) {
             $('#lightcontentSelection').html(response);
          },
          error: function(xhr, textStatus, errorThrown) {
  	 		$('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
          }
	});	
}
function updateWarningStatus(txtName,selMonth){
	var currentMonth=document.getElementById('txtCurrentMonth').value;
	if(parseInt(selMonth) < parseInt(currentMonth)){
		if(((stringHasValue(document.getElementById(txtName).value) || stringHasValue(document.getElementById("h"+txtName).value))&& parseFloat(document.getElementById(txtName).value) != parseFloat(document.getElementById("h"+txtName).value))){
			return true;
		}
	}
	return false;
}
function fnAuthorize(month){
	fnAuthorizeMonth(month);
	fnClose();
}

</script>
<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="mgtBalances" /></div>	
 </div>
<div class="slidingDivSelection" style="display: block;width: 100%;height: 50%;position: 5px;overflow: auto;border:none !important;padding-top:0px !important;padding-bottom:0px !important;">
	<div id="innerDiv" style="height: auto;overflow: auto;">
	<form  action="post" name="frmMgtBalances" id="frmMgtBalances">
		<input type="hidden" name="mgtReference" id="txtMgtReferenceBalances" value="<%= mgtHeadersVb.getMgtReference()%>"/>
		<input type="hidden" name="year" id="txtYearBalances" value="<%= mgtHeadersVb.getYear()%>"/>
		<input type="hidden" name="txtCurrentYear" id="txtCurrentYear"/>
		<input type="hidden" name="txtCurrentMonth" id="txtCurrentMonth"/>
		<input type="hidden" id="popup" name="popup"/>
		<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
		<input type="hidden" name="BalancesInternalStatus" id="txtBalancesInternalStatus" value="<%=mgtHeadersVb.getInternalStatus() %>"/>
		<input type="hidden" name="BalancesCurrentPage" id="txtBalancesCurrentPage" value="<%=mgtHeadersVb.getCurrentPage() %>"/>
		<input type="hidden" name="BalancesTotalRows" id="txtBalancesTotalRows" value="<%=mgtHeadersVb.getTotalRows() %>"/>
		<input type="hidden" name="isBalancesPagination" id="isBalancesPagination" value="false"/>
		<input type= "hidden" name="txtBalancesCount" value="">

		<table border="0"  id="tableID"  width="20%" cellpadding="0" cellspacing="1">
			<tr>
				<td><message:message code="managementReference" />&nbsp;<font color="#FF0000">*</font></td>
				<td><label style="color: #29ABE1 !important"><%=mgtHeadersVb.getMgtReference() %></td>
			</tr>
		</table>
	<div id="tabs1" style="display:block; padding:10px; height: auto;">
	<%for(int loopCount=1;loopCount<=12;loopCount++){%>
		<div id="month<%=loopCount%>" class="x-hide-display">
		<table border="0" cellspacing="1" width="50%" id="tableID">
			<tr>
			<td nowrap="nowrap" width="50px"><message:message code="status" /></td>
			<td nowrap="nowrap"  width="200px" style="color:#29ABE1 !important;font-weight: normal;"> : <b><%=(mgtHeadersVb.getMonthMap()==null|| mgtHeadersVb.getMonthMap().get(String.valueOf(loopCount))==null)?"Unauthorized":"Authorized"%></b></td>
			<td nowrap="nowrap"  width="50px"><message:message code="verifier" /></td>
			<td nowrap="nowrap"  width="150px" style="color:#29ABE1 !important;font-weight: normal;"> : <b><%=(mgtHeadersVb.getMonthMap()==null|| mgtHeadersVb.getMonthMap().get(String.valueOf(loopCount))==null)?"":(((MgtBalancesVb)mgtHeadersVb.getMonthMap().get(String.valueOf(loopCount))).getVerifier())%></b></td>
			<td nowrap="nowrap"  width="150px">
			<%String key = "KEY_"+loopCount;
				if(mgtHeadersVb.getMapCountByMaker()!=null && mgtHeadersVb.getMapCountByMaker().containsKey(key)){
			%>
				<input type="button" name="buttonAuthorize1" id="button<%=loopCount%>" value="Authorize" class="msgButton" onClick="javascript:fnAuthorize(<%=String.valueOf(loopCount)%>);"/>
			<%}%>
			</td>
			</tr>
		</table>
		<table id="gridtableID1"  class="tableMonth<%=loopCount%> display" >
		<thead>
		<tr>
			<th class="ui-state-default" width="6%" nowrap="nowrap"><message:message code="sequence"/> <font color="#FF0000">*</font></th>
			<th class="ui-state-default" width="10%" nowrap="nowrap"><message:message code="eop"/></th>
			<th class="ui-state-default" width="10%" nowrap="nowrap"><message:message code="average"/> </th>
			<th class="ui-state-default" width="10%" nowrap="nowrap" ><message:message code="pl"/></th>
			<th class="ui-state-default" width="10%" nowrap="nowrap" ><message:message code="pool"/></th>
			<th class="ui-state-default" width="10%" nowrap="nowrap" ><message:message code="tax"/></th>
			<th class="ui-state-default" width="6%" nowrap="nowrap"><message:message code="offsetSeq"/></th>
			<th class="ui-state-default" width="10%" nowrap="nowrap"><message:message code="ContractId"/> </th>
			<th class="ui-state-default" width="10%" nowrap="nowrap"><message:message code="CustomerId"/></th>
			<th class="ui-state-default" width="10%" nowrap="nowrap" ><message:message code="visionOUC"/></th>
			<th class="ui-state-default" width="10%" nowrap="nowrap" ><message:message code="mrlLine"/></th>
			<th class="ui-state-default" width="10%" nowrap="nowrap" ><message:message code="product"/></th>
			<th class="ui-state-default" width="5%" nowrap="nowrap"><message:message code="maker"/></th>
			<th class="ui-state-default" width="5%" nowrap="nowrap" ><message:message code="review"/></th>
		</tr>
		</thead>
		<tbody></tbody>
		</table>
	</div>
<%}%>
</div>
	<script type="text/javascript" >
	<% if (mgtHeadersVb.getMgtDetails()!=null && mgtHeadersVb.getMgtDetails().size() > 0 ){
	int RecCount = mgtHeadersVb.getMgtDetails().size() >intDisplaySize ? intDisplaySize: mgtHeadersVb.getMgtDetails().size();
	%>
	document.frmMgtBalances.txtBalancesCount.value = <%=RecCount%>
	<%
	for (int intidx = 0; intidx < RecCount; intidx++){
		MgtDetailsVb frLvOffset = (MgtDetailsVb) mgtHeadersVb.getMgtDetails().get(intidx);
		for(int detailsCnt=0;detailsCnt<12;detailsCnt++){
			MgtBalancesVb mgtBalancesVb12=(MgtBalancesVb)frLvOffset.getMgtBalances().get(detailsCnt);
			//System.out.println("Record Ind : "+mgtBalancesVb12.getRecordIndicator()+" detailsCnt : "+detailsCnt);
			%>
			var strindex = "<%=intidx%><%=detailsCnt+1%>";
			<%
			 if(mgtBalancesVb12.getRecordIndicator() == 1){%>
				addControls1(<%=intidx%>,strindex,true,true,'tableMonth<%=detailsCnt+1%>');
			<%}else{%>
				addControls1(<%=intidx%>,strindex,false,true,'tableMonth<%=detailsCnt+1%>');
			<%}%>
			document.getElementById("txtMaSequenceBalances" + strindex).value = "<%=frLvOffset.getMaSequence()%>";
			document.getElementById("txtEopAmount" +strindex).value = "<%=mgtBalancesVb12.getEopAmount()==null?"":mgtBalancesVb12.getEopAmount()%>";
			document.getElementById("txtAvgAmount" + strindex).value =  "<%=mgtBalancesVb12.getAvgAmount() == null ? "" : mgtBalancesVb12.getAvgAmount() %>";
			document.getElementById("txtPlAmount" + strindex).value =  "<%=mgtBalancesVb12.getPlAmount() == null ? "" : mgtBalancesVb12.getPlAmount()%>";
			document.getElementById("txtPoolAmount" + strindex).value =  "<%=mgtBalancesVb12.getPoolAmount() == null ? "" : mgtBalancesVb12.getPoolAmount()%>";
			document.getElementById("txtTaxAmount" + strindex).value =  "<%=mgtBalancesVb12.getTaxAmount() == null ? "" : mgtBalancesVb12.getTaxAmount()%>";

			document.getElementById("htxtAvgAmount" + strindex).value =  "<%=mgtBalancesVb12.getAvgAmount() == null ? "" : mgtBalancesVb12.getAvgAmount()%>";
			document.getElementById("htxtEopAmount" +strindex).value = "<%=mgtBalancesVb12.getEopAmount() == null ? "" : mgtBalancesVb12.getEopAmount()%>";
			document.getElementById("htxtPlAmount" + strindex).value =  "<%=mgtBalancesVb12.getPlAmount() == null ? "" : mgtBalancesVb12.getPlAmount()%>";
			document.getElementById("htxtPoolAmount" + strindex).value =  "<%=mgtBalancesVb12.getPoolAmount() == null ? "" : mgtBalancesVb12.getPoolAmount()%>";
			document.getElementById("htxtTaxAmount" + strindex).value =  "<%=mgtBalancesVb12.getTaxAmount() == null ? "" : mgtBalancesVb12.getTaxAmount()%>";

			document.getElementById("txtAvgAmountLcy" + strindex).value =  "<%=mgtBalancesVb12.getAvgAmount() == null ? "" : mgtBalancesVb12.getAvgAmountLcy()%>";
			document.getElementById("txtEopAmountLcy" +strindex).value = "<%=mgtBalancesVb12.getEopAmount() == null ? "" : mgtBalancesVb12.getEopAmountLcy()%>";
			document.getElementById("txtPlAmountLcy" + strindex).value =  "<%=mgtBalancesVb12.getPlAmount() == null ? "" : mgtBalancesVb12.getPlAmountLcy()%>";
			document.getElementById("txtPoolAmountLcy" + strindex).value =  "<%=mgtBalancesVb12.getPoolAmount() == null ? "" : mgtBalancesVb12.getPoolAmountLcy()%>";
			document.getElementById("txtTaxAmountLcy" + strindex).value =  "<%=mgtBalancesVb12.getTaxAmount() == null ? "" : mgtBalancesVb12.getTaxAmountLcy()%>";

			
	        document.getElementById("txtContractIdBalances" + strindex).value = "<%=frLvOffset.getContractId()%>";
	        document.getElementById("txtCustomerIdBalances" + strindex).value = "<%=frLvOffset.getCustomerId()%>";
	        document.getElementById("txtVisionOucBalances" + strindex).value = "<%=frLvOffset.getVisionOuc()%>";
	        document.getElementById("txtMrlLineBalances" + strindex).value = "<%=frLvOffset.getMrlLine()%>";
	        document.getElementById("txtProductBalances" + strindex).value = "<%=frLvOffset.getProduct()%>";
			document.getElementById("txtOffsetSequenceBalnces" + strindex).value = "<%=frLvOffset.getOffsetSequence() == null? "": frLvOffset.getOffsetSequence()%>";
			document.getElementById("txtmkr" + strindex).value = "<%=mgtBalancesVb12.getMaker() == 0 ? "" : mgtBalancesVb12.getMaker()%>";
	      	document.getElementById("htxtaddflagBalances" + strindex).value="-1";
	      	document.getElementById("htxtaddflagBalances" + strindex).value="0";
			document.getElementById("htxtDateCreatedBalances"+strindex).value = "<%=mgtBalancesVb12.getDateCreation()%>";
			document.getElementById("htxtDateLastModifiedBalances"+strindex).value = "<%=mgtBalancesVb12.getDateLastModified()%>";
			<%}%>
		<%if(mgtHeadersVb.getOffsetSequences()!=null && mgtHeadersVb.getOffsetSequences().contains(frLvOffset.getMaSequence()+"")){
			//Disabling of all the amounts those offset assigned.
			for(int cnt=1;cnt<=12;cnt++){%>
        	document.getElementById("txtEopAmount" + "<%=intidx%>"+"<%=cnt%>").readOnly = true;
        	document.getElementById("txtAvgAmount" + "<%=intidx%>"+"<%=cnt%>").readOnly =  true;
        	document.getElementById("txtPlAmount" + "<%=intidx%>"+"<%=cnt%>").readOnly =  true;
        	document.getElementById("txtPoolAmount" + "<%=intidx%>"+"<%=cnt%>").readOnly =  true;
        	document.getElementById("txtEopAmount" + "<%=intidx%>"+"<%=cnt%>").style.background='#C9C299';
        	document.getElementById("txtAvgAmount" + "<%=intidx%>"+"<%=cnt%>").style.background='#C9C299';
        	document.getElementById("txtPlAmount" + "<%=intidx%>"+"<%=cnt%>").style.background='#C9C299';
        	document.getElementById("txtPoolAmount" + "<%=intidx%>"+"<%=cnt%>").style.background='#C9C299';
		<%}}%>
<%}%>
<%if(mgtHeadersVb.getMapCurrentYearMonth()!=null && mgtHeadersVb.getMapCurrentYearMonth().size()>0){
	String year=(String)mgtHeadersVb.getMapCurrentYearMonth().get("CURRENT_YEAR");
	String month=(String)mgtHeadersVb.getMapCurrentYearMonth().get("CURRENT_MONTH");
	if(year!=null && month!=null && !"".equals(year) && !"".equals(month)){%>
		document.getElementById('txtCurrentYear').value='<%=year%>';
		document.getElementById('txtCurrentMonth').value='<%=month%>';
		var selectedTab = '<%=(Integer.parseInt(month)-1)%>';
		//tabs.setActiveTab(selectedTab);
<%}}%>
<%if(intRecCount < 15){
	for(intRecCount=intRecCount+1;intRecCount<16;intRecCount++){
	%>
	$('#gridtableID1 > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
<%}%>
	<%}%>

<%}%>
</script>
<%if (intRecCount >= 1  && "S".equalsIgnoreCase(strSeverity)){%>
	<hr id="hrcol">
	<table style="font-family:Arial;font-weight:bold;font-size:12px;" border="0" width="100%" cellspacing=0 >
	<tr>
	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
 	<message:message code="displayingRecords" /> <%=displayMessage%> <message:message code="to" /> <%=dispMsgTot%> <message:message code="of" /> <%=rowsCount%>
	</td>
	<%if(index > 1){%>
		<td width="100" class="rgt" style="visibility:visible; cursor: pointer;" >
		<img id = "imgprevious" onclick="navBalancesPage(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
		</td>
	<%}else{%>
		<td width="100" class="rgt" style="visibility:visible;" >
		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
		</td>
	<%}if ((index * pageSize) < totalRows){%>
		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
		<img id = "imgprevious" onclick="navBalancesPage(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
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
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){%>
	<script>
		fnClose();
	</script>
<%}%>
</form>
</div>
</div>
<div style="background-color: #D4EEF9 !important">
<%if("Clear".equalsIgnoreCase(actionType)){%>
<table id="btnSaveClose" border="0" width="200" align="center">
  <tr>
    <td id="tdApproverec" width="70">
      <div align="center" id="imgSave" >
      	<a href="#" class="button save" id="buttonSave" title="<message:message code="save" />" onclick="fnSave()"><message:message code="save" /></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" class="button reject" title="<message:message code="close" />" onclick="fnClose()"><message:message code="close" /></a>
      </div>
    </td>
</tr>
</table>
<%}%>
</div>

<!-- Review PopUp -->
<div id="lightcontentreview" class="white_overlaycontentreview" style="z-index: 1010 !important;">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code="review" /></span>
	</div>
	<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<style type="text/css">
 	.msgButton{
  background: linear-gradient(#32b3e5, #23a0cc) repeat scroll 0 0 transparent;
  filter: progid:DXImageTransform.Microsoft.Gradient(startColorstr='#32b3e5', endColorstr='#23a0cc');
  border: 1px solid #afafaf;
  border-radius: 5px;
  color: #ffffff !important;
  cursor: pointer;
  font-family: Arial;
  font-size: 12px;
  font-weight: bold;
  margin: 2px;
  padding: 5px 10px;
  background-color: #32b3e5;
}
input:disabled {
	color:#CCC !important
}
ul.x-tab-strip-top{
	background-image:none !important;
	background-color:#FFFFFF !important;
	border-bottom:0px solid #8db2e3;
}
.x-tab-panel-header{
	border:none !important;
}
.bgWhite{
	background:#fff;
	height:100%;
	overflow:auto;
}    
#gridtableID1 > tbody > tr > td > input {
    background: none repeat scroll 0 0 rgba(0, 0, 0, 0);
    border: medium none;
    padding-left: 5px;
}

#gridtableID1 > tbody > tr > td > input[type="text"]:disabled {
    background: none repeat scroll 0 0 rgba(0, 0, 0, 0);
}
#tab3{
	width:100% !important;
}
#tab3 > .x-panel-bwrap > .x-panel-body {
	width:100% !important;
	overflow: auto;
}
#tab3 > .x-panel-bwrap{
	border:1px solid #8db2e3;
}
#tab4 > .x-panel-bwrap{
	border:1px solid #8db2e3;
}
#tab4{
	width:100% !important;
}
#tab4 > .x-panel-bwrap > .x-panel-body {
	width:100% !important;
	overflow: auto;
}
#tab5 > .x-panel-bwrap{
	border:1px solid #8db2e3;
}
#tab5{
	width:100% !important;
}
#tab5 > .x-panel-bwrap > .x-panel-body {
	width:100% !important;
	overflow: auto;
}
#tab6 > .x-panel-bwrap{
	border:1px solid #8db2e3;
}
#tab6{
	width:100% !important;
}
#tab6 > .x-panel-bwrap > .x-panel-body {
	width:100% !important;
	overflow: auto;
}
#tab7 > .x-panel-bwrap{
	border:1px solid #8db2e3;
}
#tab7{
	width:100% !important;
}
#tab7 > .x-panel-bwrap > .x-panel-body {
	width:100% !important;
	overflow: auto;
}
#tab8 > .x-panel-bwrap{
	border:1px solid #8db2e3;
}
#tab8{
	width:100% !important;
}
#tab8 > .x-panel-bwrap > .x-panel-body {
	width:100% !important;
	overflow: auto;
}
#tab9 > .x-panel-bwrap{
	border:1px solid #8db2e3;
}
#tab9{
	width:100% !important;
}
#tab9 > .x-panel-bwrap > .x-panel-body {
	width:100% !important;
	overflow: auto;
}
#tab10 > .x-panel-bwrap{
	border:1px solid #8db2e3;
}
#tab10{
	width:100% !important;
}
#tab10 > .x-panel-bwrap > .x-panel-body {
	width:100% !important;
	overflow: auto;
}
#tab11 > .x-panel-bwrap{
	border:1px solid #8db2e3;
}
#tab11{
	width:100% !important;
}
#tab11 > .x-panel-bwrap > .x-panel-body {
	width:100% !important;
	overflow: auto;
}
#tab12 > .x-panel-bwrap{
	border:1px solid #8db2e3;
}
#tab12{
	width:100% !important;
}
#tab12 > .x-panel-bwrap > .x-panel-body {
	width:100% !important;
	overflow: auto;
}
</style>